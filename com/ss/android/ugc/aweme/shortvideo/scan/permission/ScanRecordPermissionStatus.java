package com.ss.android.ugc.aweme.shortvideo.scan.permission;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes9.dex */
public final class ScanRecordPermissionStatus {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ ScanRecordPermissionStatus[] $VALUES;
    public static final ScanRecordPermissionStatus ALL_GRANTED;
    public static final ScanRecordPermissionStatus REQUEST_OVER;
    public static final ScanRecordPermissionStatus REQUEST_PERMISSION;

    public static EnumEntries<ScanRecordPermissionStatus> getEntries() {
        return $ENTRIES;
    }

    public static ScanRecordPermissionStatus[] values() {
        return (ScanRecordPermissionStatus[]) $VALUES.clone();
    }

    static {
        ScanRecordPermissionStatus scanRecordPermissionStatus = new ScanRecordPermissionStatus("ALL_GRANTED", 0);
        ALL_GRANTED = scanRecordPermissionStatus;
        ScanRecordPermissionStatus scanRecordPermissionStatus2 = new ScanRecordPermissionStatus("REQUEST_PERMISSION", 1);
        REQUEST_PERMISSION = scanRecordPermissionStatus2;
        ScanRecordPermissionStatus scanRecordPermissionStatus3 = new ScanRecordPermissionStatus("REQUEST_OVER", 2);
        REQUEST_OVER = scanRecordPermissionStatus3;
        ScanRecordPermissionStatus[] scanRecordPermissionStatusArr = {scanRecordPermissionStatus, scanRecordPermissionStatus2, scanRecordPermissionStatus3};
        $VALUES = scanRecordPermissionStatusArr;
        $ENTRIES = EnumEntriesKt.enumEntries(scanRecordPermissionStatusArr);
    }

    public static ScanRecordPermissionStatus valueOf(String str) {
        return (ScanRecordPermissionStatus) Enum.valueOf(ScanRecordPermissionStatus.class, str);
    }

    public ScanRecordPermissionStatus(String str, int i) {
    }
}
