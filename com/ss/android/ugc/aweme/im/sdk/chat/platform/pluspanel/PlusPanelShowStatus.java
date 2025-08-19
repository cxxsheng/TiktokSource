package com.ss.android.ugc.aweme.im.sdk.chat.platform.pluspanel;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes54.dex */
public final class PlusPanelShowStatus {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ PlusPanelShowStatus[] $VALUES;
    public static final PlusPanelShowStatus NativeCheck;
    public static final PlusPanelShowStatus NotShow;
    public static final PlusPanelShowStatus Show;
    public final int status;

    public static EnumEntries<PlusPanelShowStatus> getEntries() {
        return $ENTRIES;
    }

    public final int getStatus() {
        return this.status;
    }

    public static PlusPanelShowStatus[] values() {
        return (PlusPanelShowStatus[]) $VALUES.clone();
    }

    static {
        PlusPanelShowStatus plusPanelShowStatus = new PlusPanelShowStatus("Show", 0, 0);
        Show = plusPanelShowStatus;
        PlusPanelShowStatus plusPanelShowStatus2 = new PlusPanelShowStatus("NotShow", 1, 1);
        NotShow = plusPanelShowStatus2;
        PlusPanelShowStatus plusPanelShowStatus3 = new PlusPanelShowStatus("NativeCheck", 2, 2);
        NativeCheck = plusPanelShowStatus3;
        PlusPanelShowStatus[] plusPanelShowStatusArr = {plusPanelShowStatus, plusPanelShowStatus2, plusPanelShowStatus3};
        $VALUES = plusPanelShowStatusArr;
        $ENTRIES = EnumEntriesKt.enumEntries(plusPanelShowStatusArr);
    }

    public static PlusPanelShowStatus valueOf(String str) {
        return (PlusPanelShowStatus) Enum.valueOf(PlusPanelShowStatus.class, str);
    }

    public PlusPanelShowStatus(String str, int i, int i2) {
        this.status = i2;
    }
}
