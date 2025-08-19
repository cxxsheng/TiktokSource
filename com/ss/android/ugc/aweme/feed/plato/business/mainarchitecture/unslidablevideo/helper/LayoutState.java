package com.ss.android.ugc.aweme.feed.plato.business.mainarchitecture.unslidablevideo.helper;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class LayoutState {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ LayoutState[] $VALUES;
    public static final LayoutState FADE_IN;
    public static final LayoutState FADE_OUT;
    public static final LayoutState HIDE;
    public static final LayoutState SHOW;

    public static EnumEntries<LayoutState> getEntries() {
        return $ENTRIES;
    }

    public static LayoutState[] values() {
        return (LayoutState[]) $VALUES.clone();
    }

    static {
        LayoutState layoutState = new LayoutState("HIDE", 0);
        HIDE = layoutState;
        LayoutState layoutState2 = new LayoutState("FADE_IN", 1);
        FADE_IN = layoutState2;
        LayoutState layoutState3 = new LayoutState("SHOW", 2);
        SHOW = layoutState3;
        LayoutState layoutState4 = new LayoutState("FADE_OUT", 3);
        FADE_OUT = layoutState4;
        LayoutState[] layoutStateArr = {layoutState, layoutState2, layoutState3, layoutState4};
        $VALUES = layoutStateArr;
        $ENTRIES = EnumEntriesKt.enumEntries(layoutStateArr);
    }

    public static LayoutState valueOf(String str) {
        return (LayoutState) Enum.valueOf(LayoutState.class, str);
    }

    public LayoutState(String str, int i) {
    }
}
