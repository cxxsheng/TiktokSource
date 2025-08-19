package com.bytedance.android.livesdkapi.feed;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes52.dex */
public final class LoadMoreTrigger {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ LoadMoreTrigger[] $VALUES;
    public static final LoadMoreTrigger DATA_NOTIFY_TRIGGER;
    public static final LoadMoreTrigger DO_RETRY_LOAD_TRIGGER;
    public static final LoadMoreTrigger MERGE_DRAWER_AUTO_TRIGGER;
    public static final LoadMoreTrigger OVER_SCROLL_LOAD_TRIGGER;
    public static final LoadMoreTrigger PAGE_CHANGE_TRIGGER;
    public static final LoadMoreTrigger PAGE_END_STRATEGY_TRIGGER;
    public static final LoadMoreTrigger RECOMMEND_LOAD_RETRY_TRIGGER;
    public static final LoadMoreTrigger START_FIRST_ROOM_TRIGGER;
    public final String source;

    public static EnumEntries<LoadMoreTrigger> getEntries() {
        return $ENTRIES;
    }

    public final String getSource() {
        return this.source;
    }

    public static LoadMoreTrigger[] values() {
        return (LoadMoreTrigger[]) $VALUES.clone();
    }

    static {
        LoadMoreTrigger loadMoreTrigger = new LoadMoreTrigger("RECOMMEND_LOAD_RETRY_TRIGGER", 0, "recommend_load_retry");
        RECOMMEND_LOAD_RETRY_TRIGGER = loadMoreTrigger;
        LoadMoreTrigger loadMoreTrigger2 = new LoadMoreTrigger("DATA_NOTIFY_TRIGGER", 1, "data_notify");
        DATA_NOTIFY_TRIGGER = loadMoreTrigger2;
        LoadMoreTrigger loadMoreTrigger3 = new LoadMoreTrigger("START_FIRST_ROOM_TRIGGER", 2, "first_room_start");
        START_FIRST_ROOM_TRIGGER = loadMoreTrigger3;
        LoadMoreTrigger loadMoreTrigger4 = new LoadMoreTrigger("DO_RETRY_LOAD_TRIGGER", 3, "do_retry_load");
        DO_RETRY_LOAD_TRIGGER = loadMoreTrigger4;
        LoadMoreTrigger loadMoreTrigger5 = new LoadMoreTrigger("PAGE_CHANGE_TRIGGER", 4, "page_change");
        PAGE_CHANGE_TRIGGER = loadMoreTrigger5;
        LoadMoreTrigger loadMoreTrigger6 = new LoadMoreTrigger("MERGE_DRAWER_AUTO_TRIGGER", 5, "merge_drawer");
        MERGE_DRAWER_AUTO_TRIGGER = loadMoreTrigger6;
        LoadMoreTrigger loadMoreTrigger7 = new LoadMoreTrigger("OVER_SCROLL_LOAD_TRIGGER", 6, "over_scroll");
        OVER_SCROLL_LOAD_TRIGGER = loadMoreTrigger7;
        LoadMoreTrigger loadMoreTrigger8 = new LoadMoreTrigger("PAGE_END_STRATEGY_TRIGGER", 7, "strategy_trigger");
        PAGE_END_STRATEGY_TRIGGER = loadMoreTrigger8;
        LoadMoreTrigger[] loadMoreTriggerArr = {loadMoreTrigger, loadMoreTrigger2, loadMoreTrigger3, loadMoreTrigger4, loadMoreTrigger5, loadMoreTrigger6, loadMoreTrigger7, loadMoreTrigger8};
        $VALUES = loadMoreTriggerArr;
        $ENTRIES = EnumEntriesKt.enumEntries(loadMoreTriggerArr);
    }

    public static LoadMoreTrigger valueOf(String str) {
        return (LoadMoreTrigger) Enum.valueOf(LoadMoreTrigger.class, str);
    }

    public LoadMoreTrigger(String str, int i, String str2) {
        this.source = str2;
    }
}
