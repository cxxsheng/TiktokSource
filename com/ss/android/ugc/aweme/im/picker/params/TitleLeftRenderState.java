package com.ss.android.ugc.aweme.im.picker.params;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class TitleLeftRenderState {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ TitleLeftRenderState[] $VALUES;
    public static final TitleLeftRenderState LEFT_BACK;
    public static final TitleLeftRenderState LEFT_EMPTY;
    public final int state;

    public static EnumEntries<TitleLeftRenderState> getEntries() {
        return $ENTRIES;
    }

    public final int getState() {
        return this.state;
    }

    public static TitleLeftRenderState[] values() {
        return (TitleLeftRenderState[]) $VALUES.clone();
    }

    static {
        TitleLeftRenderState titleLeftRenderState = new TitleLeftRenderState("LEFT_BACK", 0, 0);
        LEFT_BACK = titleLeftRenderState;
        TitleLeftRenderState titleLeftRenderState2 = new TitleLeftRenderState("LEFT_EMPTY", 1, 1);
        LEFT_EMPTY = titleLeftRenderState2;
        TitleLeftRenderState[] titleLeftRenderStateArr = {titleLeftRenderState, titleLeftRenderState2};
        $VALUES = titleLeftRenderStateArr;
        $ENTRIES = EnumEntriesKt.enumEntries(titleLeftRenderStateArr);
    }

    public static TitleLeftRenderState valueOf(String str) {
        return (TitleLeftRenderState) Enum.valueOf(TitleLeftRenderState.class, str);
    }

    public TitleLeftRenderState(String str, int i, int i2) {
        this.state = i2;
    }
}
