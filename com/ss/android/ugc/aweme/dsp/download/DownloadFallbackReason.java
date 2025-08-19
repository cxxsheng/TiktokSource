package com.ss.android.ugc.aweme.dsp.download;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes11.dex */
public final class DownloadFallbackReason {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ DownloadFallbackReason[] $VALUES;
    public static final DownloadFallbackReason FREQUENT_RETRY;
    public static final DownloadFallbackReason INVALID_DOWNLOAD_INFO;
    public static final DownloadFallbackReason NO_COMPLIANCE;
    public final String value;

    public static EnumEntries<DownloadFallbackReason> getEntries() {
        return $ENTRIES;
    }

    public final String getValue() {
        return this.value;
    }

    public static DownloadFallbackReason[] values() {
        return (DownloadFallbackReason[]) $VALUES.clone();
    }

    static {
        DownloadFallbackReason downloadFallbackReason = new DownloadFallbackReason("NO_COMPLIANCE", 0, "no_compliance");
        NO_COMPLIANCE = downloadFallbackReason;
        DownloadFallbackReason downloadFallbackReason2 = new DownloadFallbackReason("INVALID_DOWNLOAD_INFO", 1, "invalid_download_info");
        INVALID_DOWNLOAD_INFO = downloadFallbackReason2;
        DownloadFallbackReason downloadFallbackReason3 = new DownloadFallbackReason("FREQUENT_RETRY", 2, "frequent_retry");
        FREQUENT_RETRY = downloadFallbackReason3;
        DownloadFallbackReason[] downloadFallbackReasonArr = {downloadFallbackReason, downloadFallbackReason2, downloadFallbackReason3};
        $VALUES = downloadFallbackReasonArr;
        $ENTRIES = EnumEntriesKt.enumEntries(downloadFallbackReasonArr);
    }

    public static DownloadFallbackReason valueOf(String str) {
        return (DownloadFallbackReason) Enum.valueOf(DownloadFallbackReason.class, str);
    }

    public DownloadFallbackReason(String str, int i, String str2) {
        this.value = str2;
    }
}
