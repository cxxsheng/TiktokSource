package com.ss.ugc.android.editor.preview.editor.helper;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes52.dex */
public final class RotationAdsorptionState {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ RotationAdsorptionState[] $VALUES;
    public static final RotationAdsorptionState ADSORBED;
    public static final RotationAdsorptionState NONE;
    public final int value;

    public static EnumEntries<RotationAdsorptionState> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static RotationAdsorptionState[] values() {
        return (RotationAdsorptionState[]) $VALUES.clone();
    }

    static {
        RotationAdsorptionState rotationAdsorptionState = new RotationAdsorptionState("NONE", 0, 0);
        NONE = rotationAdsorptionState;
        RotationAdsorptionState rotationAdsorptionState2 = new RotationAdsorptionState("ADSORBED", 1, 1);
        ADSORBED = rotationAdsorptionState2;
        RotationAdsorptionState[] rotationAdsorptionStateArr = {rotationAdsorptionState, rotationAdsorptionState2};
        $VALUES = rotationAdsorptionStateArr;
        $ENTRIES = EnumEntriesKt.enumEntries(rotationAdsorptionStateArr);
    }

    public static RotationAdsorptionState valueOf(String str) {
        return (RotationAdsorptionState) Enum.valueOf(RotationAdsorptionState.class, str);
    }

    public RotationAdsorptionState(String str, int i, int i2) {
        this.value = i2;
    }
}
