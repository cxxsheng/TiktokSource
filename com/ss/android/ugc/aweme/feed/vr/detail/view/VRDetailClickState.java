package com.ss.android.ugc.aweme.feed.vr.detail.view;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes45.dex */
public final class VRDetailClickState {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ VRDetailClickState[] $VALUES;
    public static final VRDetailClickState FIRST_DOWN;
    public static final VRDetailClickState INITIAL;
    public static final VRDetailClickState PERFORM_DOUBLE_CLICK;
    public static final VRDetailClickState PERFORM_SINGLE_CLICK;
    public static final VRDetailClickState WAITING_DOUBLE_CHECK;

    public static EnumEntries<VRDetailClickState> getEntries() {
        return $ENTRIES;
    }

    public static VRDetailClickState[] values() {
        return (VRDetailClickState[]) $VALUES.clone();
    }

    static {
        VRDetailClickState vRDetailClickState = new VRDetailClickState("INITIAL", 0);
        INITIAL = vRDetailClickState;
        VRDetailClickState vRDetailClickState2 = new VRDetailClickState("FIRST_DOWN", 1);
        FIRST_DOWN = vRDetailClickState2;
        VRDetailClickState vRDetailClickState3 = new VRDetailClickState("WAITING_DOUBLE_CHECK", 2);
        WAITING_DOUBLE_CHECK = vRDetailClickState3;
        VRDetailClickState vRDetailClickState4 = new VRDetailClickState("PERFORM_DOUBLE_CLICK", 3);
        PERFORM_DOUBLE_CLICK = vRDetailClickState4;
        VRDetailClickState vRDetailClickState5 = new VRDetailClickState("PERFORM_SINGLE_CLICK", 4);
        PERFORM_SINGLE_CLICK = vRDetailClickState5;
        VRDetailClickState[] vRDetailClickStateArr = {vRDetailClickState, vRDetailClickState2, vRDetailClickState3, vRDetailClickState4, vRDetailClickState5};
        $VALUES = vRDetailClickStateArr;
        $ENTRIES = EnumEntriesKt.enumEntries(vRDetailClickStateArr);
    }

    public static VRDetailClickState valueOf(String str) {
        return (VRDetailClickState) Enum.valueOf(VRDetailClickState.class, str);
    }

    public VRDetailClickState(String str, int i) {
    }
}
