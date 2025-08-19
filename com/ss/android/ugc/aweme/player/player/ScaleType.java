package com.ss.android.ugc.aweme.player.player;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes39.dex */
public final class ScaleType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ ScaleType[] $VALUES;
    public static final ScaleType ASPECT_FILL;
    public static final ScaleType ASPECT_FIT;
    public static final ScaleType TO_FILL;

    public static EnumEntries<ScaleType> getEntries() {
        return $ENTRIES;
    }

    public static ScaleType[] values() {
        return (ScaleType[]) $VALUES.clone();
    }

    static {
        ScaleType scaleType = new ScaleType("ASPECT_FIT", 0);
        ASPECT_FIT = scaleType;
        ScaleType scaleType2 = new ScaleType("TO_FILL", 1);
        TO_FILL = scaleType2;
        ScaleType scaleType3 = new ScaleType("ASPECT_FILL", 2);
        ASPECT_FILL = scaleType3;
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
