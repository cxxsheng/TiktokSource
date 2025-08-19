package com.ss.android.ugc.aweme.search.vision.model.data;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class ResultPanelStatus {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ ResultPanelStatus[] $VALUES;
    public static final ResultPanelStatus FULLSCREEN;
    public static final ResultPanelStatus HALFSCREEN;
    public final int value;

    public static EnumEntries<ResultPanelStatus> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static ResultPanelStatus[] values() {
        return (ResultPanelStatus[]) $VALUES.clone();
    }

    static {
        ResultPanelStatus resultPanelStatus = new ResultPanelStatus("FULLSCREEN", 0, 10);
        FULLSCREEN = resultPanelStatus;
        ResultPanelStatus resultPanelStatus2 = new ResultPanelStatus("HALFSCREEN", 1, 7);
        HALFSCREEN = resultPanelStatus2;
        ResultPanelStatus[] resultPanelStatusArr = {resultPanelStatus, resultPanelStatus2};
        $VALUES = resultPanelStatusArr;
        $ENTRIES = EnumEntriesKt.enumEntries(resultPanelStatusArr);
    }

    public static ResultPanelStatus valueOf(String str) {
        return (ResultPanelStatus) Enum.valueOf(ResultPanelStatus.class, str);
    }

    public ResultPanelStatus(String str, int i, int i2) {
        this.value = i2;
    }
}
