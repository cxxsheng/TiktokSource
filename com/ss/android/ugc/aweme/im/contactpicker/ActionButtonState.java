package com.ss.android.ugc.aweme.im.contactpicker;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes54.dex */
public final class ActionButtonState {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ ActionButtonState[] $VALUES;
    public static final ActionButtonState CUSTOM;
    public static final ActionButtonState DISABLE;
    public static final ActionButtonState ENABLE;
    public static final ActionButtonState REQUESTING;

    public static EnumEntries<ActionButtonState> getEntries() {
        return $ENTRIES;
    }

    public static ActionButtonState[] values() {
        return (ActionButtonState[]) $VALUES.clone();
    }

    static {
        ActionButtonState actionButtonState = new ActionButtonState("ENABLE", 0);
        ENABLE = actionButtonState;
        ActionButtonState actionButtonState2 = new ActionButtonState("REQUESTING", 1);
        REQUESTING = actionButtonState2;
        ActionButtonState actionButtonState3 = new ActionButtonState("DISABLE", 2);
        DISABLE = actionButtonState3;
        ActionButtonState actionButtonState4 = new ActionButtonState("CUSTOM", 3);
        CUSTOM = actionButtonState4;
        ActionButtonState[] actionButtonStateArr = {actionButtonState, actionButtonState2, actionButtonState3, actionButtonState4};
        $VALUES = actionButtonStateArr;
        $ENTRIES = EnumEntriesKt.enumEntries(actionButtonStateArr);
    }

    public static ActionButtonState valueOf(String str) {
        return (ActionButtonState) Enum.valueOf(ActionButtonState.class, str);
    }

    public ActionButtonState(String str, int i) {
    }
}
