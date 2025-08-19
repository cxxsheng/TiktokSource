package com.ss.android.ugc.aweme.dsp.download;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes35.dex */
public final class DownloadCancelClickArea {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ DownloadCancelClickArea[] $VALUES;
    public static final DownloadCancelClickArea CANCEL;
    public static final DownloadCancelClickArea CONTINUE;
    public static final DownloadCancelClickArea MANAGER;
    public static final DownloadCancelClickArea PAUSE;
    public final String value;

    public static EnumEntries<DownloadCancelClickArea> getEntries() {
        return $ENTRIES;
    }

    public final String getValue() {
        return this.value;
    }

    public static DownloadCancelClickArea[] values() {
        return (DownloadCancelClickArea[]) $VALUES.clone();
    }

    static {
        DownloadCancelClickArea downloadCancelClickArea = new DownloadCancelClickArea("CANCEL", 0, "cancel");
        CANCEL = downloadCancelClickArea;
        DownloadCancelClickArea downloadCancelClickArea2 = new DownloadCancelClickArea("CONTINUE", 1, "continue");
        CONTINUE = downloadCancelClickArea2;
        DownloadCancelClickArea downloadCancelClickArea3 = new DownloadCancelClickArea("PAUSE", 2, "pause");
        PAUSE = downloadCancelClickArea3;
        DownloadCancelClickArea downloadCancelClickArea4 = new DownloadCancelClickArea("MANAGER", 3, "download_manage");
        MANAGER = downloadCancelClickArea4;
        DownloadCancelClickArea[] downloadCancelClickAreaArr = {downloadCancelClickArea, downloadCancelClickArea2, downloadCancelClickArea3, downloadCancelClickArea4};
        $VALUES = downloadCancelClickAreaArr;
        $ENTRIES = EnumEntriesKt.enumEntries(downloadCancelClickAreaArr);
    }

    public static DownloadCancelClickArea valueOf(String str) {
        return (DownloadCancelClickArea) Enum.valueOf(DownloadCancelClickArea.class, str);
    }

    public DownloadCancelClickArea(String str, int i, String str2) {
        this.value = str2;
    }
}
