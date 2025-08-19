package com.bytedance.android.window.shop.innerflow.widget;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes7.dex */
public final class ControllerState {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ ControllerState[] $VALUES;
    public static final ControllerState DISABLED;
    public static final ControllerState ENABLED;

    public static EnumEntries<ControllerState> getEntries() {
        return $ENTRIES;
    }

    public static ControllerState[] values() {
        return (ControllerState[]) $VALUES.clone();
    }

    static {
        ControllerState controllerState = new ControllerState("ENABLED", 0);
        ENABLED = controllerState;
        ControllerState controllerState2 = new ControllerState("DISABLED", 1);
        DISABLED = controllerState2;
        ControllerState[] controllerStateArr = {controllerState, controllerState2};
        $VALUES = controllerStateArr;
        $ENTRIES = EnumEntriesKt.enumEntries(controllerStateArr);
    }

    public static ControllerState valueOf(String str) {
        return (ControllerState) Enum.valueOf(ControllerState.class, str);
    }

    public ControllerState(String str, int i) {
    }
}
