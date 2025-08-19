package com.ss.android.ugc.aweme.qrcode.handler;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes9.dex */
public final class ScanFrom {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ ScanFrom[] $VALUES;
    public static final ScanFrom SCAN_ALBUM;
    public static final ScanFrom SCAN_CAMERA;
    public static final ScanFrom SCAN_COLD_START;
    public static final ScanFrom SCAN_UNKNOWN;
    public final String sourceType;

    public static EnumEntries<ScanFrom> getEntries() {
        return $ENTRIES;
    }

    public final String getSourceType() {
        return this.sourceType;
    }

    public static ScanFrom[] values() {
        return (ScanFrom[]) $VALUES.clone();
    }

    static {
        ScanFrom scanFrom = new ScanFrom("SCAN_ALBUM", 0, "scan_album");
        SCAN_ALBUM = scanFrom;
        ScanFrom scanFrom2 = new ScanFrom("SCAN_CAMERA", 1, "scan_cam");
        SCAN_CAMERA = scanFrom2;
        ScanFrom scanFrom3 = new ScanFrom("SCAN_COLD_START", 2, "code_start");
        SCAN_COLD_START = scanFrom3;
        ScanFrom scanFrom4 = new ScanFrom("SCAN_UNKNOWN", 3, "scan_unknown");
        SCAN_UNKNOWN = scanFrom4;
        ScanFrom[] scanFromArr = {scanFrom, scanFrom2, scanFrom3, scanFrom4};
        $VALUES = scanFromArr;
        $ENTRIES = EnumEntriesKt.enumEntries(scanFromArr);
    }

    public static ScanFrom valueOf(String str) {
        return (ScanFrom) Enum.valueOf(ScanFrom.class, str);
    }

    public ScanFrom(String str, int i, String str2) {
        this.sourceType = str2;
    }
}
