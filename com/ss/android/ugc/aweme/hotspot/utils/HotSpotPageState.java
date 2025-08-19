package com.ss.android.ugc.aweme.hotspot.utils;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes18.dex */
public final class HotSpotPageState {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ HotSpotPageState[] $VALUES;
    public static final HotSpotPageState ACTIVITY_CREATE;
    public static final HotSpotPageState CALL_START_ACTIVITY;
    public static final HotSpotPageState DATA_BACK;
    public static final HotSpotPageState DATA_REQUEST;
    public static final HotSpotPageState DATA_SET;
    public static final HotSpotPageState FIRST_FRAME;
    public static final HotSpotPageState FRAGMENT_VIEW_CREATED;
    public static final HotSpotPageState INTERCEPTOR_START;
    public final String state;

    public static EnumEntries<HotSpotPageState> getEntries() {
        return $ENTRIES;
    }

    public final String getState() {
        return this.state;
    }

    public static HotSpotPageState[] values() {
        return (HotSpotPageState[]) $VALUES.clone();
    }

    static {
        HotSpotPageState hotSpotPageState = new HotSpotPageState("INTERCEPTOR_START", 0, "interceptorStart");
        INTERCEPTOR_START = hotSpotPageState;
        HotSpotPageState hotSpotPageState2 = new HotSpotPageState("CALL_START_ACTIVITY", 1, "callStartActivity");
        CALL_START_ACTIVITY = hotSpotPageState2;
        HotSpotPageState hotSpotPageState3 = new HotSpotPageState("ACTIVITY_CREATE", 2, "activityCreate");
        ACTIVITY_CREATE = hotSpotPageState3;
        HotSpotPageState hotSpotPageState4 = new HotSpotPageState("FRAGMENT_VIEW_CREATED", 3, "fragmentViewCreated");
        FRAGMENT_VIEW_CREATED = hotSpotPageState4;
        HotSpotPageState hotSpotPageState5 = new HotSpotPageState("DATA_REQUEST", 4, "dataRequest");
        DATA_REQUEST = hotSpotPageState5;
        HotSpotPageState hotSpotPageState6 = new HotSpotPageState("DATA_BACK", 5, "dataBack");
        DATA_BACK = hotSpotPageState6;
        HotSpotPageState hotSpotPageState7 = new HotSpotPageState("DATA_SET", 6, "dataSet");
        DATA_SET = hotSpotPageState7;
        HotSpotPageState hotSpotPageState8 = new HotSpotPageState("FIRST_FRAME", 7, "firstFrame");
        FIRST_FRAME = hotSpotPageState8;
        HotSpotPageState[] hotSpotPageStateArr = {hotSpotPageState, hotSpotPageState2, hotSpotPageState3, hotSpotPageState4, hotSpotPageState5, hotSpotPageState6, hotSpotPageState7, hotSpotPageState8};
        $VALUES = hotSpotPageStateArr;
        $ENTRIES = EnumEntriesKt.enumEntries(hotSpotPageStateArr);
    }

    public static HotSpotPageState valueOf(String str) {
        return (HotSpotPageState) Enum.valueOf(HotSpotPageState.class, str);
    }

    public HotSpotPageState(String str, int i, String str2) {
        this.state = str2;
    }
}
