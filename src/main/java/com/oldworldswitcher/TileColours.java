package com.oldworldswitcher;

import java.awt.Color;
import java.awt.image.BufferedImage;

/** Recolours world tiles, keeping their shading, the dark player-count inset and the icon. */
class TileColours
{
	// the star, skull etc. at the right of a tile
	private static final int ICON_LEFT = 70;
	private static final int ICON_RIGHT = 84;
	private static final int ICON_TOP = 3;
	private static final int ICON_BOTTOM = 15;
	// darker than this is outline or inset, and stays as it is
	private static final int DARK = 40;

	private TileColours()
	{
	}

	/** The colour picked for a tile frame, or null to leave it alone. */
	static Color forFrame(OldWorldSwitcherConfig config, int frame)
	{
		switch (TileType.ofFrame(frame))
		{
			case PVP:
				return config.pvpColour();
			case DEADMAN:
				return config.deadmanColour();
			case NO_SAVE:
				return config.noSaveColour();
			case TOURNAMENT:
				return config.tournamentColour();
			case SPEEDRUNNING:
				return config.speedrunningColour();
			case FRESH_START:
				return config.freshStartColour();
			case BETA:
				return config.betaColour();
			case HARDCORE:
				return config.hardcoreColour();
			default:
				return (frame & 1) == 1 ? config.membersColour() : config.freeColour();
		}
	}

	static BufferedImage recolour(BufferedImage src, Color colour)
	{
		int w = src.getWidth();
		int h = src.getHeight();
		long sum = 0;
		int count = 0;
		for (int y = 0; y < h; y++)
		{
			for (int x = 0; x < w; x++)
			{
				if (tinted(src.getRGB(x, y), x, y))
				{
					sum += brightness(src.getRGB(x, y));
					count++;
				}
			}
		}
		double average = count == 0 ? 1 : sum / (double) count;

		BufferedImage out = new BufferedImage(w, h, BufferedImage.TYPE_INT_ARGB);
		for (int y = 0; y < h; y++)
		{
			for (int x = 0; x < w; x++)
			{
				int argb = src.getRGB(x, y);
				if (tinted(argb, x, y))
				{
					double shade = brightness(argb) / average;
					argb = (argb & 0xff000000)
						| channel(colour.getRed(), shade) << 16
						| channel(colour.getGreen(), shade) << 8
						| channel(colour.getBlue(), shade);
				}
				out.setRGB(x, y, argb);
			}
		}
		return out;
	}

	/** Black or white, whichever the world number reads better in on this colour. */
	static Color textOn(Color c)
	{
		return 0.299 * c.getRed() + 0.587 * c.getGreen() + 0.114 * c.getBlue() < 90 ? Color.WHITE : Color.BLACK;
	}

	private static boolean tinted(int argb, int x, int y)
	{
		boolean icon = x >= ICON_LEFT && x <= ICON_RIGHT && y >= ICON_TOP && y <= ICON_BOTTOM;
		return !icon && (argb >>> 24) != 0 && brightness(argb) > DARK;
	}

	private static int brightness(int argb)
	{
		return Math.max((argb >> 16) & 0xff, Math.max((argb >> 8) & 0xff, argb & 0xff));
	}

	// below average darkens the colour, above average lightens it towards white
	private static int channel(int c, double shade)
	{
		double v = shade <= 1 ? c * shade : c + (255 - c) * Math.min(1, (shade - 1) * 0.6);
		return (int) Math.round(v);
	}
}
