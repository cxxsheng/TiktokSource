package com.bytedance.novel.open_novel_impl.feed;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class VisibleState {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ VisibleState[] $VALUES;
    public static final VisibleState INVISIBLE;
    public static final VisibleState NOT_INITED;
    public static final VisibleState VISIBLE;

    public static EnumEntries<VisibleState> getEntries() {
        return $ENTRIES;
    }

    public static VisibleState[] values() {
        return (VisibleState[]) $VALUES.clone();
    }

    static {
        VisibleState visibleState = new VisibleState("NOT_INITED", 0);
        NOT_INITED = visibleState;
        VisibleState visibleState2 = new VisibleState("VISIBLE", 1);
        VISIBLE = visibleState2;
        VisibleState visibleState3 = new VisibleState("INVISIBLE", 2);
        INVISIBLE = visibleState3;
        VisibleState[] visibleStateArr = {visibleState, visibleState2, visibleState3};
        $VALUES = visibleStateArr;
        $ENTRIES = EnumEntriesKt.enumEntries(visibleStateArr);
    }

    public static VisibleState valueOf(String str) {
        return (VisibleState) Enum.valueOf(VisibleState.class, str);
    }

    public VisibleState(String str, int i) {
    }
}
