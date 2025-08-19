package com.ss.android.ugc.aweme.forward.editdialog.quick.common;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class DialogState {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ DialogState[] $VALUES;
    public static final DialogState FOCUS_GET;
    public static final DialogState FOCUS_LOSS;
    public static final DialogState HIDE;
    public static final DialogState SHOW;

    public static EnumEntries<DialogState> getEntries() {
        return $ENTRIES;
    }

    public static DialogState[] values() {
        return (DialogState[]) $VALUES.clone();
    }

    static {
        DialogState dialogState = new DialogState("SHOW", 0);
        SHOW = dialogState;
        DialogState dialogState2 = new DialogState("FOCUS_GET", 1);
        FOCUS_GET = dialogState2;
        DialogState dialogState3 = new DialogState("FOCUS_LOSS", 2);
        FOCUS_LOSS = dialogState3;
        DialogState dialogState4 = new DialogState("HIDE", 3);
        HIDE = dialogState4;
        DialogState[] dialogStateArr = {dialogState, dialogState2, dialogState3, dialogState4};
        $VALUES = dialogStateArr;
        $ENTRIES = EnumEntriesKt.enumEntries(dialogStateArr);
    }

    public static DialogState valueOf(String str) {
        return (DialogState) Enum.valueOf(DialogState.class, str);
    }

    public DialogState(String str, int i) {
    }
}
