package com.ss.android.ugc.aweme.dsp.playerservice.controller.plugin.risk;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes3.dex */
public final class ReportActionType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ ReportActionType[] $VALUES;
    public static final ReportActionType PLAY;
    public final String value = "play";

    public static EnumEntries<ReportActionType> getEntries() {
        return $ENTRIES;
    }

    public final String getValue() {
        return this.value;
    }

    public static ReportActionType[] values() {
        return (ReportActionType[]) $VALUES.clone();
    }

    static {
        ReportActionType reportActionType = new ReportActionType();
        PLAY = reportActionType;
        ReportActionType[] reportActionTypeArr = {reportActionType};
        $VALUES = reportActionTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(reportActionTypeArr);
    }

    public static ReportActionType valueOf(String str) {
        return (ReportActionType) Enum.valueOf(ReportActionType.class, str);
    }
}
