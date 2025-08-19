package com.ss.android.ugc.aweme.search.api.spv.model;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes28.dex */
public final class ScaleType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ ScaleType[] $VALUES;
    public static final ScaleType AUTO_MODE;
    public static final ScaleType CENTER_CROP;
    public static final ScaleType FIT_CENTER;

    public static EnumEntries<ScaleType> getEntries() {
        return $ENTRIES;
    }

    public static ScaleType[] values() {
        return (ScaleType[]) $VALUES.clone();
    }

    static {
        ScaleType scaleType = new ScaleType("AUTO_MODE", 0);
        AUTO_MODE = scaleType;
        ScaleType scaleType2 = new ScaleType("CENTER_CROP", 1);
        CENTER_CROP = scaleType2;
        ScaleType scaleType3 = new ScaleType("FIT_CENTER", 2);
        FIT_CENTER = scaleType3;
        ScaleType[] scaleTypeArr = {scaleType, scaleType2, scaleType3};
        $VALUES = scaleTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(scaleTypeArr);
    }

    public static ScaleType valueOf(String str) {
        return (ScaleType) Enum.valueOf(ScaleType.class, str);
    }

    public ScaleType(String str, int i) {
    }
}
