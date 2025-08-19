package com.ss.android.ugc.aweme.tools.infini.slotedit;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes11.dex */
public final class SlotEditEvent {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ SlotEditEvent[] $VALUES;
    public static final SlotEditEvent CANCEL_EDIT_PAGE;
    public static final SlotEditEvent CANCEL_POPUP_CLICK_CANCEL;
    public static final SlotEditEvent CANCEL_POPUP_CLICK_SURE;
    public static final SlotEditEvent CANCEL_POPUP_SHOW;
    public static final SlotEditEvent ENTER_EDIT_PAGE;

    public static EnumEntries<SlotEditEvent> getEntries() {
        return $ENTRIES;
    }

    public static SlotEditEvent[] values() {
        return (SlotEditEvent[]) $VALUES.clone();
    }

    static {
        SlotEditEvent slotEditEvent = new SlotEditEvent("ENTER_EDIT_PAGE", 0);
        ENTER_EDIT_PAGE = slotEditEvent;
        SlotEditEvent slotEditEvent2 = new SlotEditEvent("CANCEL_EDIT_PAGE", 1);
        CANCEL_EDIT_PAGE = slotEditEvent2;
        SlotEditEvent slotEditEvent3 = new SlotEditEvent("CANCEL_POPUP_SHOW", 2);
        CANCEL_POPUP_SHOW = slotEditEvent3;
        SlotEditEvent slotEditEvent4 = new SlotEditEvent("CANCEL_POPUP_CLICK_SURE", 3);
        CANCEL_POPUP_CLICK_SURE = slotEditEvent4;
        SlotEditEvent slotEditEvent5 = new SlotEditEvent("CANCEL_POPUP_CLICK_CANCEL", 4);
        CANCEL_POPUP_CLICK_CANCEL = slotEditEvent5;
        SlotEditEvent[] slotEditEventArr = {slotEditEvent, slotEditEvent2, slotEditEvent3, slotEditEvent4, slotEditEvent5};
        $VALUES = slotEditEventArr;
        $ENTRIES = EnumEntriesKt.enumEntries(slotEditEventArr);
    }

    public static SlotEditEvent valueOf(String str) {
        return (SlotEditEvent) Enum.valueOf(SlotEditEvent.class, str);
    }

    public SlotEditEvent(String str, int i) {
    }
}
