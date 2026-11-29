using FluentAssertions;
using UniLinker.Core;
using Xunit;

namespace UniLinker.Core.Tests;

/// <summary>The single transport vocabulary (PC settings UI, tablet
/// decode chips, /ulp/transport, settings.json). Index 4 (tile-hq) is
/// additive — old builds reading it fall back to tile.</summary>
public class TransportChoiceTests
{
    [Theory]
    [InlineData("auto", 0)]
    [InlineData("sipsorcery", 1)]
    [InlineData("rtx", 2)]
    [InlineData("tile", 3)]
    [InlineData("tile-hq", 4)]
    public void ToIndex_maps_all_five_choices(string choice, int expected) =>
        TransportChoice.ToIndex(choice).Should().Be(expected);

    [Fact]
    public void FromIndex_round_trips_every_name()
    {
        for (var i = 0; i < TransportChoice.Names.Length; i++)
            TransportChoice.FromIndex(i).Should().Be(TransportChoice.Names[i]);
        TransportChoice.FromIndex(99).Should().Be("auto", "out-of-range falls back to auto");
    }

    [Theory]
    [InlineData("tile-hq", "tile", 92)]
    [InlineData("tile", "tile", 82)]
    [InlineData("sipsorcery", "sipsorcery", 82)]
    public void Tile_hq_runs_as_tile_with_quality_92(string choice, string mode, int quality)
    {
        TransportChoice.ToMode(choice).Should().Be(mode);
        TransportChoice.QualityBase(choice).Should().Be(quality);
    }
}
