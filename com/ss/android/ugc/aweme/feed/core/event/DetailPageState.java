package com.ss.android.ugc.aweme.feed.core.event;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes40.dex */
public final class DetailPageState {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ DetailPageState[] $VALUES;
    public static final DetailPageState CLOSE_EVENT;
    public static final DetailPageState CLOSE_LIFECYCLE;
    public static final DetailPageState OPEN_EVENT;
    public static final DetailPageState OPEN_LIFECYCLE;
    public static final DetailPageState OPEN_LIFECYCLE_CLICK;

    public static EnumEntries<DetailPageState> getEntries() {
        return $ENTRIES;
    }

    public static DetailPageState[] values() {
        return (DetailPageState[]) $VALUES.clone();
    }

    static {
        DetailPageState detailPageState = new DetailPageState("OPEN_EVENT", 0);
        OPEN_EVENT = detailPageState;
        DetailPageState detailPageState2 = new DetailPageState("CLOSE_EVENT", 1);
        CLOSE_EVENT = detailPageState2;
        DetailPageState detailPageState3 = new DetailPageState("OPEN_LIFECYCLE_CLICK", 2);
        OPEN_LIFECYCLE_CLICK = detailPageState3;
        DetailPageState detailPageState4 = new DetailPageState("OPEN_LIFECYCLE", 3);
        OPEN_LIFECYCLE = detailPageState4;
        DetailPageState detailPageState5 = new DetailPageState("CLOSE_LIFECYCLE", 4);
        CLOSE_LIFECYCLE = detailPageState5;
        DetailPageState[] detailPageStateArr = {detailPageState, detailPageState2, detailPageState3, detailPageState4, detailPageState5};
        $VALUES = detailPageStateArr;
        $ENTRIES = EnumEntriesKt.enumEntries(detailPageStateArr);
    }

    public static DetailPageState valueOf(String str) {
        return (DetailPageState) Enum.valueOf(DetailPageState.class, str);
    }

    public DetailPageState(String str, int i) {
    }
}
