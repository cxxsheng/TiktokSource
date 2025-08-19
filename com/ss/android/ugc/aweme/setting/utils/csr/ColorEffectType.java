package com.ss.android.ugc.aweme.setting.utils.csr;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes38.dex */
public final class ColorEffectType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ ColorEffectType[] $VALUES;
    public static final ColorEffectType EFFECT_BLUE_WEAK;
    public static final ColorEffectType EFFECT_EYE_PROTECTION;
    public static final ColorEffectType EFFECT_GREEN_WEAK;
    public static final ColorEffectType EFFECT_ORIGIN_COLOR;
    public static final ColorEffectType EFFECT_RED_WEAK;

    public static EnumEntries<ColorEffectType> getEntries() {
        return $ENTRIES;
    }

    public static ColorEffectType[] values() {
        return (ColorEffectType[]) $VALUES.clone();
    }

    static {
        ColorEffectType colorEffectType = new ColorEffectType("EFFECT_ORIGIN_COLOR", 0);
        EFFECT_ORIGIN_COLOR = colorEffectType;
        ColorEffectType colorEffectType2 = new ColorEffectType("EFFECT_RED_WEAK", 1);
        EFFECT_RED_WEAK = colorEffectType2;
        ColorEffectType colorEffectType3 = new ColorEffectType("EFFECT_GREEN_WEAK", 2);
        EFFECT_GREEN_WEAK = colorEffectType3;
        ColorEffectType colorEffectType4 = new ColorEffectType("EFFECT_BLUE_WEAK", 3);
        EFFECT_BLUE_WEAK = colorEffectType4;
        ColorEffectType colorEffectType5 = new ColorEffectType("EFFECT_EYE_PROTECTION", 4);
        EFFECT_EYE_PROTECTION = colorEffectType5;
        ColorEffectType[] colorEffectTypeArr = {colorEffectType, colorEffectType2, colorEffectType3, colorEffectType4, colorEffectType5};
        $VALUES = colorEffectTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(colorEffectTypeArr);
    }

    public static ColorEffectType valueOf(String str) {
        return (ColorEffectType) Enum.valueOf(ColorEffectType.class, str);
    }

    public ColorEffectType(String str, int i) {
    }
}
