package com.ss.android.ugc.aweme.filter.repository.internal.downloader;

/* loaded from: classes24.dex */
public final class FilterDownloadException extends Exception {
    public final Integer errorCode;
    public final Long failDuration;

    public final Integer getErrorCode() {
        return this.errorCode;
    }

    public final Long getFailDuration() {
        return this.failDuration;
    }

    public FilterDownloadException(String str, Exception exc, Integer num, Long l) {
        super(str, exc);
        this.errorCode = num;
        this.failDuration = l;
    }
}
