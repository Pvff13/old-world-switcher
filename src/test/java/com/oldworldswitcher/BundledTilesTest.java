package com.oldworldswitcher;

import static org.junit.Assert.assertEquals;
import java.awt.image.BufferedImage;
import java.util.List;
import org.junit.Test;

public class BundledTilesTest
{
	@Test
	public void everyFrameIsAFullTile()
	{
		List<BufferedImage> tiles = SwitcherSprites.bundledTiles();
		assertEquals(SwitcherSprites.TILE_FRAMES, tiles.size());
		for (BufferedImage tile : tiles)
		{
			assertEquals(88, tile.getWidth());
			assertEquals(19, tile.getHeight());
		}
	}
}
