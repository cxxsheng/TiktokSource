package com.ss.android.socialbase.downloader.exception;

import com.ss.android.socialbase.downloader.utils.DownloadUtils;
import com.xiaomi.clientreport.data.Config;
import java.util.Locale;

/* loaded from: classes35.dex */
public class DownloadOutOfSpaceException extends BaseException {
    public final long avaliableSpaceBytes;
    public final long requiredSpaceBytes;

    public long getAvaliableSpaceBytes() {
        return this.avaliableSpaceBytes;
    }

    public long getRequiredSpaceBytes() {
        return this.requiredSpaceBytes;
    }

    public DownloadOutOfSpaceException(long j, long j2) {
        super(1006, String.format(Locale.US, "space is not enough required space is : %d but available space is :%d", Long.valueOf(j2), Long.valueOf(DownloadUtils.getReportableSpaceMB(j) * Config.DEFAULT_MAX_FILE_LENGTH)));
        this.avaliableSpaceBytes = j;
        this.requiredSpaceBytes = j2;
    }
}
