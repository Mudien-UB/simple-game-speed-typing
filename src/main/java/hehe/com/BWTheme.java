package hehe.com;

import com.googlecode.lanterna.SGR;
import com.googlecode.lanterna.TextColor;
import com.googlecode.lanterna.graphics.Theme;
import com.googlecode.lanterna.graphics.ThemeDefinition;
import com.googlecode.lanterna.graphics.ThemeStyle;
import com.googlecode.lanterna.gui2.Component;
import com.googlecode.lanterna.gui2.ComponentRenderer;
import com.googlecode.lanterna.gui2.WindowDecorationRenderer;
import com.googlecode.lanterna.gui2.WindowPostRenderer;

import java.util.EnumSet;

public class BWTheme implements Theme {
	@Override
	public ThemeDefinition getDefaultDefinition() {
		return new ThemeDefinition() {
			private final ThemeStyle normal = new ThemeStyle() {
				@Override
				public TextColor getForeground() {
					return TextColor.ANSI.WHITE; // teks putih
				}

				@Override
				public TextColor getBackground() {
					return TextColor.ANSI.BLACK; // background hitam
				}

				@Override
				public EnumSet<SGR> getSGRs() {
					return EnumSet.noneOf(SGR.class); // tidak ada bold/italic/underline
				}
			};

			@Override
			public ThemeStyle getNormal() {
				return normal;
			}

			@Override
			public ThemeStyle getPreLight() {
				return normal;
			}

			@Override
			public ThemeStyle getSelected() {
				return normal;
			}

			@Override
			public ThemeStyle getActive() {
				return normal;
			}

			@Override
			public ThemeStyle getInsensitive() {
				return normal;
			}

			@Override
			public ThemeStyle getCustom(String s) {
				return normal;
			}

			@Override
			public ThemeStyle getCustom(String s, ThemeStyle themeStyle) {
				return normal;
			}

			@Override
			public boolean getBooleanProperty(String s, boolean b) {
				return b;
			}

			@Override
			public boolean isCursorVisible() {
				return true;
			}

			@Override
			public char getCharacter(String s, char c) {
				return c;
			}

			@Override
			public <T extends Component> ComponentRenderer<T> getRenderer(Class<T> aClass) {
				return null; // pakai renderer bawaan
			}
		};
	}

	@Override
	public ThemeDefinition getDefinition(Class<?> aClass) {
		return getDefaultDefinition();
	}

	@Override
	public WindowPostRenderer getWindowPostRenderer() {
		return null;
	}

	@Override
	public WindowDecorationRenderer getWindowDecorationRenderer() {
		return null;
	}
}
