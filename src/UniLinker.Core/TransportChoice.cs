namespace UniLinker.Core;

/// <summary>
/// The SINGLE transport-choice vocabulary shared by the PC settings UI,
/// the tablet's decode-mode chips, the /ulp/transport endpoint, and
/// settings.json. Five choices; "tile-hq" is a Tile variant (quality-92
/// ladder) carried as its own choice so it survives restarts (it used to
/// collapse to plain tile and silently lose q92).
///
/// settings.json TransportIndex: 0=auto, 1=sipsorcery, 2=rtx, 3=tile,
/// 4=tile-hq (4 is additive — older builds reading 4 fall back to tile).
/// </summary>
public static class TransportChoice
{
    /// <summary>Raised after a runtime transport change persists (the
    /// tablet's /ulp/transport POST) — the PC settings UI refreshes its
    /// ComboBox from it instead of showing a stale value until restart.</summary>
    public static event Action? Changed;

    public static void NotifyChanged() => Changed?.Invoke();

    public static readonly string[] Names = { "auto", "sipsorcery", "rtx", "tile", "tile-hq" };

    /// <summary>The wire mode a choice maps to ("tile-hq" runs as "tile"
    /// with a raised quality base).</summary>
    public static string ToMode(string choice) => choice == "tile-hq" ? "tile" : choice;

    /// <summary>The Tile quality ladder base for a choice.</summary>
    public static int QualityBase(string choice) => choice == "tile-hq" ? 92 : 82;

    public static int ToIndex(string choice) => choice switch
    {
        "sipsorcery" => 1,
        "rtx" => 2,
        "tile" => 3,
        "tile-hq" => 4,
        _ => 0,
    };

    public static string FromIndex(int index) =>
        index >= 0 && index < Names.Length ? Names[index] : "auto";
}
