package com.bytedance.dux.compose.notification;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes54.dex */
public final class PopupState {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ PopupState[] $VALUES;
    public static final PopupState Hide;
    public static final PopupState Init;
    public static final PopupState Show;

    public static EnumEntries<PopupState> getEntries() {
        return $ENTRIES;
    }

    public static PopupState[] values() {
        return (PopupState[]) $VALUES.clone();
    }

    static {
        PopupState popupState = new PopupState("Init", 0);
        Init = popupState;
        PopupState popupState2 = new PopupState("Show", 1);
        Show = popupState2;
        PopupState popupState3 = new PopupState("Hide", 2);
        Hide = popupState3;
        PopupState[] popupStateArr = {popupState, popupState2, popupState3};
        $VALUES = popupStateArr;
        $ENTRIES = EnumEntriesKt.enumEntries(popupStateArr);
    }

    public static PopupState valueOf(String str) {
        return (PopupState) Enum.valueOf(PopupState.class, str);
    }

    public PopupState(String str, int i) {
    }
}
