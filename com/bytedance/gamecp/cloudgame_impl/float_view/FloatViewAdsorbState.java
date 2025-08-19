package com.bytedance.gamecp.cloudgame_impl.float_view;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class FloatViewAdsorbState {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ FloatViewAdsorbState[] $VALUES;
    public static final FloatViewAdsorbState ADSORB_BOTTOM;
    public static final FloatViewAdsorbState ADSORB_LEFT;
    public static final FloatViewAdsorbState ADSORB_RIGHT;
    public static final FloatViewAdsorbState ADSORB_TOP;
    public static final FloatViewAdsorbState INIT;

    public static EnumEntries<FloatViewAdsorbState> getEntries() {
        return $ENTRIES;
    }

    public static FloatViewAdsorbState[] values() {
        return (FloatViewAdsorbState[]) $VALUES.clone();
    }

    static {
        FloatViewAdsorbState floatViewAdsorbState = new FloatViewAdsorbState("INIT", 0);
        INIT = floatViewAdsorbState;
        FloatViewAdsorbState floatViewAdsorbState2 = new FloatViewAdsorbState("ADSORB_LEFT", 1);
        ADSORB_LEFT = floatViewAdsorbState2;
        FloatViewAdsorbState floatViewAdsorbState3 = new FloatViewAdsorbState("ADSORB_TOP", 2);
        ADSORB_TOP = floatViewAdsorbState3;
        FloatViewAdsorbState floatViewAdsorbState4 = new FloatViewAdsorbState("ADSORB_RIGHT", 3);
        ADSORB_RIGHT = floatViewAdsorbState4;
        FloatViewAdsorbState floatViewAdsorbState5 = new FloatViewAdsorbState("ADSORB_BOTTOM", 4);
        ADSORB_BOTTOM = floatViewAdsorbState5;
        FloatViewAdsorbState[] floatViewAdsorbStateArr = {floatViewAdsorbState, floatViewAdsorbState2, floatViewAdsorbState3, floatViewAdsorbState4, floatViewAdsorbState5};
        $VALUES = floatViewAdsorbStateArr;
        $ENTRIES = EnumEntriesKt.enumEntries(floatViewAdsorbStateArr);
    }

    public static FloatViewAdsorbState valueOf(String str) {
        return (FloatViewAdsorbState) Enum.valueOf(FloatViewAdsorbState.class, str);
    }

    public FloatViewAdsorbState(String str, int i) {
    }
}
