package com.ss.android.ugc.aweme.container.full;

import X.C999410c0O;
import androidx.lifecycle.MutableLiveData;
import com.ss.android.ugc.aweme.setting.TiktokSkinHelper;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* loaded from: classes17.dex */
public final class NearbyFullThemeManager {
    public static ThemeMode LIZ = ThemeMode.Dark;
    public static final MutableLiveData<String> LIZIZ = new MutableLiveData<>("");

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class ThemeMode {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ ThemeMode[] $VALUES;
        public static final ThemeMode Dark;
        public static final ThemeMode Light;
        public static final ThemeMode WithSys;
        public final int type;

        public static EnumEntries<ThemeMode> getEntries() {
            return $ENTRIES;
        }

        public final int getType() {
            return this.type;
        }

        public static ThemeMode[] values() {
            return (ThemeMode[]) $VALUES.clone();
        }

        static {
            ThemeMode themeMode = new ThemeMode("Dark", 0, 0);
            Dark = themeMode;
            ThemeMode themeMode2 = new ThemeMode("Light", 1, 1);
            Light = themeMode2;
            ThemeMode themeMode3 = new ThemeMode("WithSys", 2, 2);
            WithSys = themeMode3;
            ThemeMode[] themeModeArr = {themeMode, themeMode2, themeMode3};
            $VALUES = themeModeArr;
            $ENTRIES = EnumEntriesKt.enumEntries(themeModeArr);
        }

        public static ThemeMode valueOf(String str) {
            return (ThemeMode) Enum.valueOf(ThemeMode.class, str);
        }

        public ThemeMode(String str, int i, int i2) {
            this.type = i2;
        }
    }

    public static boolean LIZ() {
        int i;
        ThemeMode themeMode = LIZ;
        if (themeMode == null) {
            i = -1;
        } else {
            i = C999410c0O.LIZ[themeMode.ordinal()];
        }
        if (i != 1) {
            if (i != 2) {
                return true;
            }
            return TiktokSkinHelper.isNightMode();
        }
        return false;
    }
}
