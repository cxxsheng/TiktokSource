package com.bytedance.ies.popviewmanager;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes14.dex */
public final class PopViewState {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ PopViewState[] $VALUES;
    public static final PopViewState ON_DISMISSED;
    public static final PopViewState ON_FAILED;
    public static final PopViewState ON_IGNORED;
    public static final PopViewState ON_PENDING;
    public static final PopViewState ON_SHOWED;

    public static EnumEntries<PopViewState> getEntries() {
        return $ENTRIES;
    }

    public static PopViewState[] values() {
        return (PopViewState[]) $VALUES.clone();
    }

    static {
        PopViewState popViewState = new PopViewState("ON_PENDING", 0);
        ON_PENDING = popViewState;
        PopViewState popViewState2 = new PopViewState("ON_IGNORED", 1);
        ON_IGNORED = popViewState2;
        PopViewState popViewState3 = new PopViewState("ON_FAILED", 2);
        ON_FAILED = popViewState3;
        PopViewState popViewState4 = new PopViewState("ON_SHOWED", 3);
        ON_SHOWED = popViewState4;
        PopViewState popViewState5 = new PopViewState("ON_DISMISSED", 4);
        ON_DISMISSED = popViewState5;
        PopViewState[] popViewStateArr = {popViewState, popViewState2, popViewState3, popViewState4, popViewState5};
        $VALUES = popViewStateArr;
        $ENTRIES = EnumEntriesKt.enumEntries(popViewStateArr);
    }

    public static PopViewState valueOf(String str) {
        return (PopViewState) Enum.valueOf(PopViewState.class, str);
    }

    public PopViewState(String str, int i) {
    }
}
