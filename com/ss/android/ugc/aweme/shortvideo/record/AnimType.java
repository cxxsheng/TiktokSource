package com.ss.android.ugc.aweme.shortvideo.record;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes9.dex */
public final class AnimType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ AnimType[] $VALUES;
    public static final AnimType EXPAND;
    public static final AnimType NONE;
    public static final AnimType RADIUS_CHANGE;
    public static final AnimType SHRINK;

    public static EnumEntries<AnimType> getEntries() {
        return $ENTRIES;
    }

    public static AnimType[] values() {
        return (AnimType[]) $VALUES.clone();
    }

    static {
        AnimType animType = new AnimType("SHRINK", 0);
        SHRINK = animType;
        AnimType animType2 = new AnimType("EXPAND", 1);
        EXPAND = animType2;
        AnimType animType3 = new AnimType("RADIUS_CHANGE", 2);
        RADIUS_CHANGE = animType3;
        AnimType animType4 = new AnimType("NONE", 3);
        NONE = animType4;
        AnimType[] animTypeArr = {animType, animType2, animType3, animType4};
        $VALUES = animTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(animTypeArr);
    }

    public static AnimType valueOf(String str) {
        return (AnimType) Enum.valueOf(AnimType.class, str);
    }

    public AnimType(String str, int i) {
    }
}
