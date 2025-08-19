package com.ss.android.ugc.gamora.recorder.inspire.search;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes2.dex */
public final class InspireSearchPageStatus {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ InspireSearchPageStatus[] $VALUES;
    public static final InspireSearchPageStatus SEARCH_LOADING_PAGE;
    public static final InspireSearchPageStatus SEARCH_MIDDLE_PAGE;
    public static final InspireSearchPageStatus SEARCH_RESULT_PAGE;

    public static EnumEntries<InspireSearchPageStatus> getEntries() {
        return $ENTRIES;
    }

    public static InspireSearchPageStatus[] values() {
        return (InspireSearchPageStatus[]) $VALUES.clone();
    }

    static {
        InspireSearchPageStatus inspireSearchPageStatus = new InspireSearchPageStatus("SEARCH_MIDDLE_PAGE", 0);
        SEARCH_MIDDLE_PAGE = inspireSearchPageStatus;
        InspireSearchPageStatus inspireSearchPageStatus2 = new InspireSearchPageStatus("SEARCH_LOADING_PAGE", 1);
        SEARCH_LOADING_PAGE = inspireSearchPageStatus2;
        InspireSearchPageStatus inspireSearchPageStatus3 = new InspireSearchPageStatus("SEARCH_RESULT_PAGE", 2);
        SEARCH_RESULT_PAGE = inspireSearchPageStatus3;
        InspireSearchPageStatus[] inspireSearchPageStatusArr = {inspireSearchPageStatus, inspireSearchPageStatus2, inspireSearchPageStatus3};
        $VALUES = inspireSearchPageStatusArr;
        $ENTRIES = EnumEntriesKt.enumEntries(inspireSearchPageStatusArr);
    }

    public static InspireSearchPageStatus valueOf(String str) {
        return (InspireSearchPageStatus) Enum.valueOf(InspireSearchPageStatus.class, str);
    }

    public InspireSearchPageStatus(String str, int i) {
    }
}
