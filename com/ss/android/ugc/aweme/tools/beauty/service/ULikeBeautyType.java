package com.ss.android.ugc.aweme.tools.beauty.service;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class ULikeBeautyType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ ULikeBeautyType[] $VALUES;
    public static final ULikeBeautyType BIG_EYE;
    public static final ULikeBeautyType BLUSH;
    public static final ULikeBeautyType LIP;
    public static final ULikeBeautyType RESHAPE;
    public static final ULikeBeautyType SMOOTH;

    public static EnumEntries<ULikeBeautyType> getEntries() {
        return $ENTRIES;
    }

    public static ULikeBeautyType[] values() {
        return (ULikeBeautyType[]) $VALUES.clone();
    }

    static {
        ULikeBeautyType uLikeBeautyType = new ULikeBeautyType("SMOOTH", 0);
        SMOOTH = uLikeBeautyType;
        ULikeBeautyType uLikeBeautyType2 = new ULikeBeautyType("RESHAPE", 1);
        RESHAPE = uLikeBeautyType2;
        ULikeBeautyType uLikeBeautyType3 = new ULikeBeautyType("BIG_EYE", 2);
        BIG_EYE = uLikeBeautyType3;
        ULikeBeautyType uLikeBeautyType4 = new ULikeBeautyType("LIP", 3);
        LIP = uLikeBeautyType4;
        ULikeBeautyType uLikeBeautyType5 = new ULikeBeautyType("BLUSH", 4);
        BLUSH = uLikeBeautyType5;
        ULikeBeautyType[] uLikeBeautyTypeArr = {uLikeBeautyType, uLikeBeautyType2, uLikeBeautyType3, uLikeBeautyType4, uLikeBeautyType5};
        $VALUES = uLikeBeautyTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(uLikeBeautyTypeArr);
    }

    public static ULikeBeautyType valueOf(String str) {
        return (ULikeBeautyType) Enum.valueOf(ULikeBeautyType.class, str);
    }

    public ULikeBeautyType(String str, int i) {
    }
}
