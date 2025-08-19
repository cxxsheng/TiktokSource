package com.bytedance.android.xr.xrsdk_api.model;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class MissCallBizType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ MissCallBizType[] $VALUES;
    public static final MissCallBizType CALL;
    public static final MissCallBizType FEED;
    public static final MissCallBizType GAME;
    public final int value;

    public static EnumEntries<MissCallBizType> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static MissCallBizType[] values() {
        return (MissCallBizType[]) $VALUES.clone();
    }

    static {
        MissCallBizType missCallBizType = new MissCallBizType("CALL", 0, 0);
        CALL = missCallBizType;
        MissCallBizType missCallBizType2 = new MissCallBizType("FEED", 1, 1);
        FEED = missCallBizType2;
        MissCallBizType missCallBizType3 = new MissCallBizType("GAME", 2, 2);
        GAME = missCallBizType3;
        MissCallBizType[] missCallBizTypeArr = {missCallBizType, missCallBizType2, missCallBizType3};
        $VALUES = missCallBizTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(missCallBizTypeArr);
    }

    public static MissCallBizType valueOf(String str) {
        return (MissCallBizType) Enum.valueOf(MissCallBizType.class, str);
    }

    public MissCallBizType(String str, int i, int i2) {
        this.value = i2;
    }
}
