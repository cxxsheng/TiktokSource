package com.ss.android.ugc.aweme.feed.model;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes18.dex */
public final class LongPressPanelClickEvent {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ LongPressPanelClickEvent[] $VALUES;
    public static final LongPressPanelClickEvent CLICK_IM_SHARE;
    public static final LongPressPanelClickEvent CLICK_LOADING_STATUS;
    public static final LongPressPanelClickEvent CLICK_PUBLISH_PRIVATE;
    public static final LongPressPanelClickEvent CLICK_SAVE_DRAFT;
    public static final LongPressPanelClickEvent CLICK_SAVE_LOCAL;
    public static final LongPressPanelClickEvent CLICK_SAVE_LOCAL_AFTER_PUBLISH;
    public static final LongPressPanelClickEvent DISMISS_DIALOG;
    public static final LongPressPanelClickEvent ON_DIALOG_SHOW;

    public static EnumEntries<LongPressPanelClickEvent> getEntries() {
        return $ENTRIES;
    }

    public static LongPressPanelClickEvent[] values() {
        return (LongPressPanelClickEvent[]) $VALUES.clone();
    }

    static {
        LongPressPanelClickEvent longPressPanelClickEvent = new LongPressPanelClickEvent("CLICK_IM_SHARE", 0);
        CLICK_IM_SHARE = longPressPanelClickEvent;
        LongPressPanelClickEvent longPressPanelClickEvent2 = new LongPressPanelClickEvent("CLICK_SAVE_LOCAL", 1);
        CLICK_SAVE_LOCAL = longPressPanelClickEvent2;
        LongPressPanelClickEvent longPressPanelClickEvent3 = new LongPressPanelClickEvent("CLICK_SAVE_LOCAL_AFTER_PUBLISH", 2);
        CLICK_SAVE_LOCAL_AFTER_PUBLISH = longPressPanelClickEvent3;
        LongPressPanelClickEvent longPressPanelClickEvent4 = new LongPressPanelClickEvent("CLICK_SAVE_DRAFT", 3);
        CLICK_SAVE_DRAFT = longPressPanelClickEvent4;
        LongPressPanelClickEvent longPressPanelClickEvent5 = new LongPressPanelClickEvent("CLICK_PUBLISH_PRIVATE", 4);
        CLICK_PUBLISH_PRIVATE = longPressPanelClickEvent5;
        LongPressPanelClickEvent longPressPanelClickEvent6 = new LongPressPanelClickEvent("DISMISS_DIALOG", 5);
        DISMISS_DIALOG = longPressPanelClickEvent6;
        LongPressPanelClickEvent longPressPanelClickEvent7 = new LongPressPanelClickEvent("ON_DIALOG_SHOW", 6);
        ON_DIALOG_SHOW = longPressPanelClickEvent7;
        LongPressPanelClickEvent longPressPanelClickEvent8 = new LongPressPanelClickEvent("CLICK_LOADING_STATUS", 7);
        CLICK_LOADING_STATUS = longPressPanelClickEvent8;
        LongPressPanelClickEvent[] longPressPanelClickEventArr = {longPressPanelClickEvent, longPressPanelClickEvent2, longPressPanelClickEvent3, longPressPanelClickEvent4, longPressPanelClickEvent5, longPressPanelClickEvent6, longPressPanelClickEvent7, longPressPanelClickEvent8};
        $VALUES = longPressPanelClickEventArr;
        $ENTRIES = EnumEntriesKt.enumEntries(longPressPanelClickEventArr);
    }

    public static LongPressPanelClickEvent valueOf(String str) {
        return (LongPressPanelClickEvent) Enum.valueOf(LongPressPanelClickEvent.class, str);
    }

    public LongPressPanelClickEvent(String str, int i) {
    }
}
