package com.ss.android.ugc.aweme.im.business.chat.platform.pluspanel;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes6.dex */
public final class PlusPanelAvailableStatus {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ PlusPanelAvailableStatus[] $VALUES;
    public static final PlusPanelAvailableStatus Available;
    public static final PlusPanelAvailableStatus Disable;
    public final int status;

    public static EnumEntries<PlusPanelAvailableStatus> getEntries() {
        return $ENTRIES;
    }

    public final int getStatus() {
        return this.status;
    }

    public static PlusPanelAvailableStatus[] values() {
        return (PlusPanelAvailableStatus[]) $VALUES.clone();
    }

    static {
        PlusPanelAvailableStatus plusPanelAvailableStatus = new PlusPanelAvailableStatus("Available", 0, 0);
        Available = plusPanelAvailableStatus;
        PlusPanelAvailableStatus plusPanelAvailableStatus2 = new PlusPanelAvailableStatus("Disable", 1, 1);
        Disable = plusPanelAvailableStatus2;
        PlusPanelAvailableStatus[] plusPanelAvailableStatusArr = {plusPanelAvailableStatus, plusPanelAvailableStatus2};
        $VALUES = plusPanelAvailableStatusArr;
        $ENTRIES = EnumEntriesKt.enumEntries(plusPanelAvailableStatusArr);
    }

    public static PlusPanelAvailableStatus valueOf(String str) {
        return (PlusPanelAvailableStatus) Enum.valueOf(PlusPanelAvailableStatus.class, str);
    }

    public PlusPanelAvailableStatus(String str, int i, int i2) {
        this.status = i2;
    }
}
