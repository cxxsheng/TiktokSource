package com.ss.android.ugc.tools.sticker.state;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes10.dex */
public final class BoundingViewState {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ BoundingViewState[] $VALUES;
    public static final BoundingViewState HIDE_BOUNDING_BOX;
    public static final BoundingViewState HIDE_BUBBLE;
    public static final BoundingViewState HIDE_BUBBLE_AND_BOUNDING_BOX;
    public static final BoundingViewState HIDE_BUBBLE_AND_UPDATE_BOUNDING_BOX;
    public static final BoundingViewState NONE;
    public static final BoundingViewState SHOW_BOUNDING_BOX;
    public static final BoundingViewState SHOW_BUBBLE;
    public static final BoundingViewState SHOW_BUBBLE_AND_BOUNDING_BOX;
    public final int state;

    public static EnumEntries<BoundingViewState> getEntries() {
        return $ENTRIES;
    }

    public final int getState() {
        return this.state;
    }

    public static BoundingViewState[] values() {
        return (BoundingViewState[]) $VALUES.clone();
    }

    public final boolean isBoundingBoxShown() {
        if ((this.state & 2) != 0) {
            return true;
        }
        return false;
    }

    public final boolean isBoundingBoxUpdate() {
        if ((this.state & 4) != 0) {
            return true;
        }
        return false;
    }

    public final boolean isBubbleShown() {
        if ((this.state & 1) != 0) {
            return true;
        }
        return false;
    }

    static {
        BoundingViewState boundingViewState = new BoundingViewState("NONE", 0, 0);
        NONE = boundingViewState;
        BoundingViewState boundingViewState2 = new BoundingViewState("SHOW_BOUNDING_BOX", 1, 2);
        SHOW_BOUNDING_BOX = boundingViewState2;
        BoundingViewState boundingViewState3 = new BoundingViewState("SHOW_BUBBLE", 2, 1);
        SHOW_BUBBLE = boundingViewState3;
        BoundingViewState boundingViewState4 = new BoundingViewState("SHOW_BUBBLE_AND_BOUNDING_BOX", 3, 3);
        SHOW_BUBBLE_AND_BOUNDING_BOX = boundingViewState4;
        BoundingViewState boundingViewState5 = new BoundingViewState("HIDE_BUBBLE_AND_UPDATE_BOUNDING_BOX", 4, 6);
        HIDE_BUBBLE_AND_UPDATE_BOUNDING_BOX = boundingViewState5;
        BoundingViewState boundingViewState6 = new BoundingViewState("HIDE_BOUNDING_BOX", 5, 0);
        HIDE_BOUNDING_BOX = boundingViewState6;
        BoundingViewState boundingViewState7 = new BoundingViewState("HIDE_BUBBLE", 6, 0);
        HIDE_BUBBLE = boundingViewState7;
        BoundingViewState boundingViewState8 = new BoundingViewState("HIDE_BUBBLE_AND_BOUNDING_BOX", 7, 0);
        HIDE_BUBBLE_AND_BOUNDING_BOX = boundingViewState8;
        BoundingViewState[] boundingViewStateArr = {boundingViewState, boundingViewState2, boundingViewState3, boundingViewState4, boundingViewState5, boundingViewState6, boundingViewState7, boundingViewState8};
        $VALUES = boundingViewStateArr;
        $ENTRIES = EnumEntriesKt.enumEntries(boundingViewStateArr);
    }

    public static BoundingViewState valueOf(String str) {
        return (BoundingViewState) Enum.valueOf(BoundingViewState.class, str);
    }

    public BoundingViewState(String str, int i, int i2) {
        this.state = i2;
    }
}
