package com.bytedance.locallife.aweme.groupon.container.impl;

import X.C990060blJ;
import X.InterfaceC987450bh6;
import androidx.lifecycle.MutableLiveData;
import com.ss.android.ugc.aweme.bizmodule.diamond.api.AtmosphereIntensityStyle;
import com.ss.android.ugc.aweme.setting.TiktokSkinHelper;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public final class NearbyDualThemeManager implements InterfaceC987450bh6 {
    public ThemeMode LIZ = ThemeMode.Light;
    public final MutableLiveData<String> LIZIZ = new MutableLiveData<>("");
    public String LIZJ = "";
    public final MutableLiveData<Pair<Boolean, Integer>> LIZLLL = new MutableLiveData<>(TuplesKt.to(Boolean.FALSE, Integer.valueOf(AtmosphereIntensityStyle.WEAK_ATMOSPHERE.getValue())));

    @Override // X.InterfaceC987450bh6
    public final void LJI() {
    }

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

    @Override // X.InterfaceC987450bh6
    public final String LIZ() {
        return this.LIZJ;
    }

    @Override // X.InterfaceC987450bh6
    public final MutableLiveData<String> LJII() {
        return this.LIZIZ;
    }

    @Override // X.InterfaceC987450bh6
    public final MutableLiveData<Pair<Boolean, Integer>> LJIIIIZZ() {
        return this.LIZLLL;
    }

    @Override // X.InterfaceC987450bh6
    public final boolean LIZLLL() {
        return Intrinsics.areEqual(this.LIZIZ.getValue(), "white");
    }

    @Override // X.InterfaceC987450bh6
    public final boolean LJFF() {
        int i;
        ThemeMode themeMode = this.LIZ;
        if (themeMode == null) {
            i = -1;
        } else {
            i = C990060blJ.LIZ[themeMode.ordinal()];
        }
        if (i != 1) {
            if (i != 2) {
                return true;
            }
            return TiktokSkinHelper.isNightMode();
        }
        return false;
    }

    @Override // X.InterfaceC987450bh6
    public final void LIZJ(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.LIZJ = str;
    }

    @Override // X.InterfaceC987450bh6
    public final void LJ(String str) {
        this.LIZIZ.postValue(str);
    }

    @Override // X.InterfaceC987450bh6
    public final void LIZIZ(Integer num) {
        ThemeMode themeMode = ThemeMode.Light;
        int type = themeMode.getType();
        if (num == null || num.intValue() != type) {
            themeMode = ThemeMode.WithSys;
            int type2 = themeMode.getType();
            if (num == null || num.intValue() != type2) {
                themeMode = ThemeMode.Dark;
            }
        }
        this.LIZ = themeMode;
    }
}
