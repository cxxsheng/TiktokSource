package com.bytedance.android.livesdk.livecommerce.eventcenter.ability;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class LiveListAtomicRefreshType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ LiveListAtomicRefreshType[] $VALUES;
    public static final LiveListAtomicRefreshType LOADING_RESET;
    public static final LiveListAtomicRefreshType SILENCE;
    public static final LiveListAtomicRefreshType SILENCE_RESET_TO_ALL_TAB;
    public static final LiveListAtomicRefreshType SILENCE_RESET_TO_TOP;
    public static final LiveListAtomicRefreshType UNKNOWN;
    public final int value;

    public static EnumEntries<LiveListAtomicRefreshType> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static LiveListAtomicRefreshType[] values() {
        return (LiveListAtomicRefreshType[]) $VALUES.clone();
    }

    static {
        LiveListAtomicRefreshType liveListAtomicRefreshType = new LiveListAtomicRefreshType("UNKNOWN", 0, 0);
        UNKNOWN = liveListAtomicRefreshType;
        LiveListAtomicRefreshType liveListAtomicRefreshType2 = new LiveListAtomicRefreshType("SILENCE", 1, 1);
        SILENCE = liveListAtomicRefreshType2;
        LiveListAtomicRefreshType liveListAtomicRefreshType3 = new LiveListAtomicRefreshType("LOADING_RESET", 2, 2);
        LOADING_RESET = liveListAtomicRefreshType3;
        LiveListAtomicRefreshType liveListAtomicRefreshType4 = new LiveListAtomicRefreshType("SILENCE_RESET_TO_ALL_TAB", 3, 3);
        SILENCE_RESET_TO_ALL_TAB = liveListAtomicRefreshType4;
        LiveListAtomicRefreshType liveListAtomicRefreshType5 = new LiveListAtomicRefreshType("SILENCE_RESET_TO_TOP", 4, 4);
        SILENCE_RESET_TO_TOP = liveListAtomicRefreshType5;
        LiveListAtomicRefreshType[] liveListAtomicRefreshTypeArr = {liveListAtomicRefreshType, liveListAtomicRefreshType2, liveListAtomicRefreshType3, liveListAtomicRefreshType4, liveListAtomicRefreshType5};
        $VALUES = liveListAtomicRefreshTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(liveListAtomicRefreshTypeArr);
    }

    public static LiveListAtomicRefreshType valueOf(String str) {
        return (LiveListAtomicRefreshType) Enum.valueOf(LiveListAtomicRefreshType.class, str);
    }

    public LiveListAtomicRefreshType(String str, int i, int i2) {
        this.value = i2;
    }
}
