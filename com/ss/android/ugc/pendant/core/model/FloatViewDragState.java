package com.ss.android.ugc.pendant.core.model;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes45.dex */
public final class FloatViewDragState {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ FloatViewDragState[] $VALUES;
    public static final FloatViewDragState IDLE;
    public static final FloatViewDragState ON_DRAG;
    public static final FloatViewDragState ON_DRAG_END;
    public static final FloatViewDragState ON_DRAG_IN_RECYCLE;

    public static EnumEntries<FloatViewDragState> getEntries() {
        return $ENTRIES;
    }

    public static FloatViewDragState[] values() {
        return (FloatViewDragState[]) $VALUES.clone();
    }

    static {
        FloatViewDragState floatViewDragState = new FloatViewDragState("IDLE", 0);
        IDLE = floatViewDragState;
        FloatViewDragState floatViewDragState2 = new FloatViewDragState("ON_DRAG", 1);
        ON_DRAG = floatViewDragState2;
        FloatViewDragState floatViewDragState3 = new FloatViewDragState("ON_DRAG_END", 2);
        ON_DRAG_END = floatViewDragState3;
        FloatViewDragState floatViewDragState4 = new FloatViewDragState("ON_DRAG_IN_RECYCLE", 3);
        ON_DRAG_IN_RECYCLE = floatViewDragState4;
        FloatViewDragState[] floatViewDragStateArr = {floatViewDragState, floatViewDragState2, floatViewDragState3, floatViewDragState4};
        $VALUES = floatViewDragStateArr;
        $ENTRIES = EnumEntriesKt.enumEntries(floatViewDragStateArr);
    }

    public static FloatViewDragState valueOf(String str) {
        return (FloatViewDragState) Enum.valueOf(FloatViewDragState.class, str);
    }

    public FloatViewDragState(String str, int i) {
    }
}
