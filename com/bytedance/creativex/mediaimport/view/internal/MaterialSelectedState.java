package com.bytedance.creativex.mediaimport.view.internal;

import X.C0LQ6;
import kotlin.NoWhenBranchMatchedException;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes6.dex */
public final class MaterialSelectedState {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ MaterialSelectedState[] $VALUES;
    public static final MaterialSelectedState NON_SELECTED;
    public static final MaterialSelectedState SELECTED;

    public static EnumEntries<MaterialSelectedState> getEntries() {
        return $ENTRIES;
    }

    public final boolean isSelected() {
        if (this == SELECTED) {
            return true;
        }
        return false;
    }

    public static MaterialSelectedState[] values() {
        return (MaterialSelectedState[]) $VALUES.clone();
    }

    public final MaterialSelectedState toggle() {
        int i = C0LQ6.LIZ[ordinal()];
        if (i != 1) {
            if (i == 2) {
                return SELECTED;
            }
            throw new NoWhenBranchMatchedException();
        }
        return NON_SELECTED;
    }

    static {
        MaterialSelectedState materialSelectedState = new MaterialSelectedState("SELECTED", 0);
        SELECTED = materialSelectedState;
        MaterialSelectedState materialSelectedState2 = new MaterialSelectedState("NON_SELECTED", 1);
        NON_SELECTED = materialSelectedState2;
        MaterialSelectedState[] materialSelectedStateArr = {materialSelectedState, materialSelectedState2};
        $VALUES = materialSelectedStateArr;
        $ENTRIES = EnumEntriesKt.enumEntries(materialSelectedStateArr);
    }

    public static MaterialSelectedState valueOf(String str) {
        return (MaterialSelectedState) Enum.valueOf(MaterialSelectedState.class, str);
    }

    public MaterialSelectedState(String str, int i) {
    }
}
