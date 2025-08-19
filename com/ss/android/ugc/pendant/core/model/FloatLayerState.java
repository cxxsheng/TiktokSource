package com.ss.android.ugc.pendant.core.model;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes19.dex */
public final class FloatLayerState {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ FloatLayerState[] $VALUES;
    public static final FloatLayerState ON_DESTROY;
    public static final FloatLayerState ON_HIDE;
    public static final FloatLayerState ON_PENDING;
    public static final FloatLayerState ON_SHOWED;

    public static EnumEntries<FloatLayerState> getEntries() {
        return $ENTRIES;
    }

    public static FloatLayerState[] values() {
        return (FloatLayerState[]) $VALUES.clone();
    }

    static {
        FloatLayerState floatLayerState = new FloatLayerState("ON_PENDING", 0);
        ON_PENDING = floatLayerState;
        FloatLayerState floatLayerState2 = new FloatLayerState("ON_DESTROY", 1);
        ON_DESTROY = floatLayerState2;
        FloatLayerState floatLayerState3 = new FloatLayerState("ON_SHOWED", 2);
        ON_SHOWED = floatLayerState3;
        FloatLayerState floatLayerState4 = new FloatLayerState("ON_HIDE", 3);
        ON_HIDE = floatLayerState4;
        FloatLayerState[] floatLayerStateArr = {floatLayerState, floatLayerState2, floatLayerState3, floatLayerState4};
        $VALUES = floatLayerStateArr;
        $ENTRIES = EnumEntriesKt.enumEntries(floatLayerStateArr);
    }

    public static FloatLayerState valueOf(String str) {
        return (FloatLayerState) Enum.valueOf(FloatLayerState.class, str);
    }

    public FloatLayerState(String str, int i) {
    }
}
