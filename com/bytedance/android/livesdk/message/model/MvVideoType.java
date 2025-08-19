package com.bytedance.android.livesdk.message.model;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes12.dex */
public final class MvVideoType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ MvVideoType[] $VALUES;
    public static final MvVideoType VIDEO_TYPE_MV;
    public static final MvVideoType VIDEO_TYPE_NORMAL_MATERIAL;
    public final int value;

    public static EnumEntries<MvVideoType> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static MvVideoType[] values() {
        return (MvVideoType[]) $VALUES.clone();
    }

    static {
        MvVideoType mvVideoType = new MvVideoType("VIDEO_TYPE_NORMAL_MATERIAL", 0, 0);
        VIDEO_TYPE_NORMAL_MATERIAL = mvVideoType;
        MvVideoType mvVideoType2 = new MvVideoType("VIDEO_TYPE_MV", 1, 1);
        VIDEO_TYPE_MV = mvVideoType2;
        MvVideoType[] mvVideoTypeArr = {mvVideoType, mvVideoType2};
        $VALUES = mvVideoTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(mvVideoTypeArr);
    }

    public static MvVideoType valueOf(String str) {
        return (MvVideoType) Enum.valueOf(MvVideoType.class, str);
    }

    public MvVideoType(String str, int i, int i2) {
        this.value = i2;
    }
}
