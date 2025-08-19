package com.ss.android.ugc.aweme.forward.editdialog.quick.common;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes44.dex */
public final class DialogEvent {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ DialogEvent[] $VALUES;
    public static final DialogEvent HIDE_CANCEL;
    public static final DialogEvent HIDE_CONFIRM;
    public static final DialogEvent SHOW;

    public static EnumEntries<DialogEvent> getEntries() {
        return $ENTRIES;
    }

    public static DialogEvent[] values() {
        return (DialogEvent[]) $VALUES.clone();
    }

    static {
        DialogEvent dialogEvent = new DialogEvent("SHOW", 0);
        SHOW = dialogEvent;
        DialogEvent dialogEvent2 = new DialogEvent("HIDE_CONFIRM", 1);
        HIDE_CONFIRM = dialogEvent2;
        DialogEvent dialogEvent3 = new DialogEvent("HIDE_CANCEL", 2);
        HIDE_CANCEL = dialogEvent3;
        DialogEvent[] dialogEventArr = {dialogEvent, dialogEvent2, dialogEvent3};
        $VALUES = dialogEventArr;
        $ENTRIES = EnumEntriesKt.enumEntries(dialogEventArr);
    }

    public static DialogEvent valueOf(String str) {
        return (DialogEvent) Enum.valueOf(DialogEvent.class, str);
    }

    public DialogEvent(String str, int i) {
    }
}
