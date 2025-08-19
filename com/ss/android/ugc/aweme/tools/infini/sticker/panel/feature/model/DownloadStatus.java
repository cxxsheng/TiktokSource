package com.ss.android.ugc.aweme.tools.infini.sticker.panel.feature.model;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes24.dex */
public final class DownloadStatus {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ DownloadStatus[] $VALUES;
    public static final DownloadStatus DOWNLOADED;
    public static final DownloadStatus DOWNLOADING;
    public static final DownloadStatus DOWNLOAD_FAIL;
    public static final DownloadStatus NULL;

    public static EnumEntries<DownloadStatus> getEntries() {
        return $ENTRIES;
    }

    public static DownloadStatus[] values() {
        return (DownloadStatus[]) $VALUES.clone();
    }

    static {
        DownloadStatus downloadStatus = new DownloadStatus("DOWNLOADING", 0);
        DOWNLOADING = downloadStatus;
        DownloadStatus downloadStatus2 = new DownloadStatus("DOWNLOADED", 1);
        DOWNLOADED = downloadStatus2;
        DownloadStatus downloadStatus3 = new DownloadStatus("DOWNLOAD_FAIL", 2);
        DOWNLOAD_FAIL = downloadStatus3;
        DownloadStatus downloadStatus4 = new DownloadStatus("NULL", 3);
        NULL = downloadStatus4;
        DownloadStatus[] downloadStatusArr = {downloadStatus, downloadStatus2, downloadStatus3, downloadStatus4};
        $VALUES = downloadStatusArr;
        $ENTRIES = EnumEntriesKt.enumEntries(downloadStatusArr);
    }

    public static DownloadStatus valueOf(String str) {
        return (DownloadStatus) Enum.valueOf(DownloadStatus.class, str);
    }

    public DownloadStatus(String str, int i) {
    }
}
