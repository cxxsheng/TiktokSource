package com.ss.android.ugc.aweme.homepage.config;

import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* loaded from: classes40.dex */
public interface ITabColorThemeManagerProxy {
    boolean LIZ(Fragment fragment);

    boolean LIZIZ(Fragment fragment);

    void LIZJ();

    boolean LIZLLL(FragmentActivity fragmentActivity);

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class ColorMode {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ ColorMode[] $VALUES;
        public static final ColorMode Dark;
        public static final ColorMode White;
        public static final ColorMode WithSys;

        public static EnumEntries<ColorMode> getEntries() {
            return $ENTRIES;
        }

        public static ColorMode[] values() {
            return (ColorMode[]) $VALUES.clone();
        }

        static {
            ColorMode colorMode = new ColorMode("Dark", 0);
            Dark = colorMode;
            ColorMode colorMode2 = new ColorMode("White", 1);
            White = colorMode2;
            ColorMode colorMode3 = new ColorMode("WithSys", 2);
            WithSys = colorMode3;
            ColorMode[] colorModeArr = {colorMode, colorMode2, colorMode3};
            $VALUES = colorModeArr;
            $ENTRIES = EnumEntriesKt.enumEntries(colorModeArr);
        }

        public static ColorMode valueOf(String str) {
            return (ColorMode) Enum.valueOf(ColorMode.class, str);
        }

        public ColorMode(String str, int i) {
        }
    }
}
