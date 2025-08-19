package com.bytedance.ies.ugc.aweme.classroom.player;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes30.dex */
public final class ScaleType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ ScaleType[] $VALUES;
    public static final ScaleType CENTER_CROP;
    public static final ScaleType CENTER_INSIDE;
    public static final ScaleType MATCH_PARENT;
    public static final ScaleType UNKNOWN;

    public static EnumEntries<ScaleType> getEntries() {
        return $ENTRIES;
    }

    public static ScaleType[] values() {
        return (ScaleType[]) $VALUES.clone();
    }

    static {
        ScaleType scaleType = new ScaleType("UNKNOWN", 0);
        UNKNOWN = scaleType;
        ScaleType scaleType2 = new ScaleType("CENTER_INSIDE", 1);
        CENTER_INSIDE = scaleType2;
        ScaleType scaleType3 = new ScaleType("MATCH_PARENT", 2);
        MATCH_PARENT = scaleType3;
        ScaleType scaleType4 = new ScaleType("CENTER_CROP", 3);
        CENTER_CROP = scaleType4;
        ScaleType[] scaleTypeArr = {scaleType, scaleType2, scaleType3, scaleType4};
        $VALUES = scaleTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(scaleTypeArr);
    }

    public static ScaleType valueOf(String str) {
        return (ScaleType) Enum.valueOf(ScaleType.class, str);
    }

    public ScaleType(String str, int i) {
    }
}
