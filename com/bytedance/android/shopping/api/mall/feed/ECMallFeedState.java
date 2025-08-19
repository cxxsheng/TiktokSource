package com.bytedance.android.shopping.api.mall.feed;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes7.dex */
public final class ECMallFeedState {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ ECMallFeedState[] $VALUES;
    public static final ECMallFeedState FIRST_SCREEN_LYNX_END;
    public static final ECMallFeedState INITIALIZING;
    public static final ECMallFeedState INIT_DATA_PREPARED;
    public static final ECMallFeedState INIT_FAILED;
    public static final ECMallFeedState INIT_SUCCESS;
    public static final ECMallFeedState INIT_WITH_CACHE_SUCCESS;
    public static final ECMallFeedState LOADING_MORE;
    public static final ECMallFeedState LOAD_BY_USER_BEHAVIOR;
    public static final ECMallFeedState LOAD_BY_USER_BEHAVIOR_FAILED;
    public static final ECMallFeedState LOAD_BY_USER_BEHAVIOR_SUCCESS;
    public static final ECMallFeedState LOAD_MORE_FAILED;
    public static final ECMallFeedState LOAD_MORE_SUCCESS;
    public static final ECMallFeedState NO_MORE;
    public static final ECMallFeedState PREPARE_FAILED;
    public static final ECMallFeedState PREPARE_SUCCESS;
    public static final ECMallFeedState PREPARING;
    public static final ECMallFeedState REFRESHING;
    public static final ECMallFeedState REFRESH_DATA_PREPARED;
    public static final ECMallFeedState REFRESH_FAILED;
    public static final ECMallFeedState REFRESH_SUCCESS;

    public static EnumEntries<ECMallFeedState> getEntries() {
        return $ENTRIES;
    }

    public static ECMallFeedState[] values() {
        return (ECMallFeedState[]) $VALUES.clone();
    }

    static {
        ECMallFeedState eCMallFeedState = new ECMallFeedState("PREPARING", 0);
        PREPARING = eCMallFeedState;
        ECMallFeedState eCMallFeedState2 = new ECMallFeedState("PREPARE_SUCCESS", 1);
        PREPARE_SUCCESS = eCMallFeedState2;
        ECMallFeedState eCMallFeedState3 = new ECMallFeedState("PREPARE_FAILED", 2);
        PREPARE_FAILED = eCMallFeedState3;
        ECMallFeedState eCMallFeedState4 = new ECMallFeedState("INITIALIZING", 3);
        INITIALIZING = eCMallFeedState4;
        ECMallFeedState eCMallFeedState5 = new ECMallFeedState("INIT_WITH_CACHE_SUCCESS", 4);
        INIT_WITH_CACHE_SUCCESS = eCMallFeedState5;
        ECMallFeedState eCMallFeedState6 = new ECMallFeedState("INIT_DATA_PREPARED", 5);
        INIT_DATA_PREPARED = eCMallFeedState6;
        ECMallFeedState eCMallFeedState7 = new ECMallFeedState("FIRST_SCREEN_LYNX_END", 6);
        FIRST_SCREEN_LYNX_END = eCMallFeedState7;
        ECMallFeedState eCMallFeedState8 = new ECMallFeedState("INIT_SUCCESS", 7);
        INIT_SUCCESS = eCMallFeedState8;
        ECMallFeedState eCMallFeedState9 = new ECMallFeedState("INIT_FAILED", 8);
        INIT_FAILED = eCMallFeedState9;
        ECMallFeedState eCMallFeedState10 = new ECMallFeedState("REFRESHING", 9);
        REFRESHING = eCMallFeedState10;
        ECMallFeedState eCMallFeedState11 = new ECMallFeedState("REFRESH_DATA_PREPARED", 10);
        REFRESH_DATA_PREPARED = eCMallFeedState11;
        ECMallFeedState eCMallFeedState12 = new ECMallFeedState("REFRESH_SUCCESS", 11);
        REFRESH_SUCCESS = eCMallFeedState12;
        ECMallFeedState eCMallFeedState13 = new ECMallFeedState("REFRESH_FAILED", 12);
        REFRESH_FAILED = eCMallFeedState13;
        ECMallFeedState eCMallFeedState14 = new ECMallFeedState("LOADING_MORE", 13);
        LOADING_MORE = eCMallFeedState14;
        ECMallFeedState eCMallFeedState15 = new ECMallFeedState("LOAD_MORE_SUCCESS", 14);
        LOAD_MORE_SUCCESS = eCMallFeedState15;
        ECMallFeedState eCMallFeedState16 = new ECMallFeedState("LOAD_MORE_FAILED", 15);
        LOAD_MORE_FAILED = eCMallFeedState16;
        ECMallFeedState eCMallFeedState17 = new ECMallFeedState("NO_MORE", 16);
        NO_MORE = eCMallFeedState17;
        ECMallFeedState eCMallFeedState18 = new ECMallFeedState("LOAD_BY_USER_BEHAVIOR", 17);
        LOAD_BY_USER_BEHAVIOR = eCMallFeedState18;
        ECMallFeedState eCMallFeedState19 = new ECMallFeedState("LOAD_BY_USER_BEHAVIOR_SUCCESS", 18);
        LOAD_BY_USER_BEHAVIOR_SUCCESS = eCMallFeedState19;
        ECMallFeedState eCMallFeedState20 = new ECMallFeedState("LOAD_BY_USER_BEHAVIOR_FAILED", 19);
        LOAD_BY_USER_BEHAVIOR_FAILED = eCMallFeedState20;
        ECMallFeedState[] eCMallFeedStateArr = {eCMallFeedState, eCMallFeedState2, eCMallFeedState3, eCMallFeedState4, eCMallFeedState5, eCMallFeedState6, eCMallFeedState7, eCMallFeedState8, eCMallFeedState9, eCMallFeedState10, eCMallFeedState11, eCMallFeedState12, eCMallFeedState13, eCMallFeedState14, eCMallFeedState15, eCMallFeedState16, eCMallFeedState17, eCMallFeedState18, eCMallFeedState19, eCMallFeedState20};
        $VALUES = eCMallFeedStateArr;
        $ENTRIES = EnumEntriesKt.enumEntries(eCMallFeedStateArr);
    }

    public static ECMallFeedState valueOf(String str) {
        return (ECMallFeedState) Enum.valueOf(ECMallFeedState.class, str);
    }

    public ECMallFeedState(String str, int i) {
    }
}
