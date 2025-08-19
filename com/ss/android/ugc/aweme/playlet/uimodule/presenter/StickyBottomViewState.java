package com.ss.android.ugc.aweme.playlet.uimodule.presenter;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes12.dex */
public final class StickyBottomViewState {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ StickyBottomViewState[] $VALUES;
    public static final StickyBottomViewState CLOSE;
    public static final StickyBottomViewState SHOW;

    public static EnumEntries<StickyBottomViewState> getEntries() {
        return $ENTRIES;
    }

    public static StickyBottomViewState[] values() {
        return (StickyBottomViewState[]) $VALUES.clone();
    }

    static {
        StickyBottomViewState stickyBottomViewState = new StickyBottomViewState("SHOW", 0);
        SHOW = stickyBottomViewState;
        StickyBottomViewState stickyBottomViewState2 = new StickyBottomViewState("CLOSE", 1);
        CLOSE = stickyBottomViewState2;
        StickyBottomViewState[] stickyBottomViewStateArr = {stickyBottomViewState, stickyBottomViewState2};
        $VALUES = stickyBottomViewStateArr;
        $ENTRIES = EnumEntriesKt.enumEntries(stickyBottomViewStateArr);
    }

    public static StickyBottomViewState valueOf(String str) {
        return (StickyBottomViewState) Enum.valueOf(StickyBottomViewState.class, str);
    }

    public StickyBottomViewState(String str, int i) {
    }
}
