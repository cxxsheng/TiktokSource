package com.ss.android.ugc.tools.view.widget.state;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes6.dex */
public final class CommonUiState {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ CommonUiState[] $VALUES;
    public static final CommonUiState EMPTY;
    public static final CommonUiState ERROR;
    public static final CommonUiState LOADING;
    public static final CommonUiState NONE;

    public static EnumEntries<CommonUiState> getEntries() {
        return $ENTRIES;
    }

    public static CommonUiState[] values() {
        return (CommonUiState[]) $VALUES.clone();
    }

    static {
        CommonUiState commonUiState = new CommonUiState("NONE", 0);
        NONE = commonUiState;
        CommonUiState commonUiState2 = new CommonUiState("LOADING", 1);
        LOADING = commonUiState2;
        CommonUiState commonUiState3 = new CommonUiState("EMPTY", 2);
        EMPTY = commonUiState3;
        CommonUiState commonUiState4 = new CommonUiState("ERROR", 3);
        ERROR = commonUiState4;
        CommonUiState[] commonUiStateArr = {commonUiState, commonUiState2, commonUiState3, commonUiState4};
        $VALUES = commonUiStateArr;
        $ENTRIES = EnumEntriesKt.enumEntries(commonUiStateArr);
    }

    public static CommonUiState valueOf(String str) {
        return (CommonUiState) Enum.valueOf(CommonUiState.class, str);
    }

    public CommonUiState(String str, int i) {
    }
}
