package com.ss.android.ugc.aweme.generalpost.loading;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes5.dex */
public final class GeneralPostLoadingStatus {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ GeneralPostLoadingStatus[] $VALUES;
    public static final GeneralPostLoadingStatus FAIL_AND_RETRY;
    public static final GeneralPostLoadingStatus LOADING;
    public static final GeneralPostLoadingStatus LOADING_TO_SUCCESS;

    public static EnumEntries<GeneralPostLoadingStatus> getEntries() {
        return $ENTRIES;
    }

    public static GeneralPostLoadingStatus[] values() {
        return (GeneralPostLoadingStatus[]) $VALUES.clone();
    }

    static {
        GeneralPostLoadingStatus generalPostLoadingStatus = new GeneralPostLoadingStatus("LOADING", 0);
        LOADING = generalPostLoadingStatus;
        GeneralPostLoadingStatus generalPostLoadingStatus2 = new GeneralPostLoadingStatus("LOADING_TO_SUCCESS", 1);
        LOADING_TO_SUCCESS = generalPostLoadingStatus2;
        GeneralPostLoadingStatus generalPostLoadingStatus3 = new GeneralPostLoadingStatus("FAIL_AND_RETRY", 2);
        FAIL_AND_RETRY = generalPostLoadingStatus3;
        GeneralPostLoadingStatus[] generalPostLoadingStatusArr = {generalPostLoadingStatus, generalPostLoadingStatus2, generalPostLoadingStatus3};
        $VALUES = generalPostLoadingStatusArr;
        $ENTRIES = EnumEntriesKt.enumEntries(generalPostLoadingStatusArr);
    }

    public static GeneralPostLoadingStatus valueOf(String str) {
        return (GeneralPostLoadingStatus) Enum.valueOf(GeneralPostLoadingStatus.class, str);
    }

    public GeneralPostLoadingStatus(String str, int i) {
    }
}
