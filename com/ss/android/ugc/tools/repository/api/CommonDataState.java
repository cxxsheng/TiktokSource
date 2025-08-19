package com.ss.android.ugc.tools.repository.api;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes24.dex */
public final class CommonDataState {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ CommonDataState[] $VALUES;
    public static final CommonDataState DOWNLOADING;
    public static final CommonDataState DOWNLOAD_FAILED;
    public static final CommonDataState DOWNLOAD_SUCCESS;
    public static final CommonDataState NOT_DOWNLOAD;
    public static final CommonDataState UNKNOWN;

    public static EnumEntries<CommonDataState> getEntries() {
        return $ENTRIES;
    }

    public static CommonDataState[] values() {
        return (CommonDataState[]) $VALUES.clone();
    }

    static {
        CommonDataState commonDataState = new CommonDataState("UNKNOWN", 0);
        UNKNOWN = commonDataState;
        CommonDataState commonDataState2 = new CommonDataState("NOT_DOWNLOAD", 1);
        NOT_DOWNLOAD = commonDataState2;
        CommonDataState commonDataState3 = new CommonDataState("DOWNLOADING", 2);
        DOWNLOADING = commonDataState3;
        CommonDataState commonDataState4 = new CommonDataState("DOWNLOAD_SUCCESS", 3);
        DOWNLOAD_SUCCESS = commonDataState4;
        CommonDataState commonDataState5 = new CommonDataState("DOWNLOAD_FAILED", 4);
        DOWNLOAD_FAILED = commonDataState5;
        CommonDataState[] commonDataStateArr = {commonDataState, commonDataState2, commonDataState3, commonDataState4, commonDataState5};
        $VALUES = commonDataStateArr;
        $ENTRIES = EnumEntriesKt.enumEntries(commonDataStateArr);
    }

    public static CommonDataState valueOf(String str) {
        return (CommonDataState) Enum.valueOf(CommonDataState.class, str);
    }

    public CommonDataState(String str, int i) {
    }
}
