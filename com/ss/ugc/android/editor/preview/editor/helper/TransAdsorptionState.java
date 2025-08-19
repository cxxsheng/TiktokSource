package com.ss.ugc.android.editor.preview.editor.helper;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes30.dex */
public final class TransAdsorptionState {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ TransAdsorptionState[] $VALUES;
    public static final TransAdsorptionState ALL;
    public static final TransAdsorptionState NONE;

    /* renamed from: X, reason: collision with root package name */
    public static final TransAdsorptionState f14142X;

    /* renamed from: Y, reason: collision with root package name */
    public static final TransAdsorptionState f14143Y;
    public final int value;

    public static EnumEntries<TransAdsorptionState> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static TransAdsorptionState[] values() {
        return (TransAdsorptionState[]) $VALUES.clone();
    }

    static {
        TransAdsorptionState transAdsorptionState = new TransAdsorptionState("NONE", 0, 0);
        NONE = transAdsorptionState;
        TransAdsorptionState transAdsorptionState2 = new TransAdsorptionState("X", 1, 1);
        f14142X = transAdsorptionState2;
        TransAdsorptionState transAdsorptionState3 = new TransAdsorptionState("Y", 2, 1);
        f14143Y = transAdsorptionState3;
        TransAdsorptionState transAdsorptionState4 = new TransAdsorptionState("ALL", 3, 2);
        ALL = transAdsorptionState4;
        TransAdsorptionState[] transAdsorptionStateArr = {transAdsorptionState, transAdsorptionState2, transAdsorptionState3, transAdsorptionState4};
        $VALUES = transAdsorptionStateArr;
        $ENTRIES = EnumEntriesKt.enumEntries(transAdsorptionStateArr);
    }

    public static TransAdsorptionState valueOf(String str) {
        return (TransAdsorptionState) Enum.valueOf(TransAdsorptionState.class, str);
    }

    public TransAdsorptionState(String str, int i, int i2) {
        this.value = i2;
    }
}
