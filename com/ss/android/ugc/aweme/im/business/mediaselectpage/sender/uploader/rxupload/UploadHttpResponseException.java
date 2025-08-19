package com.ss.android.ugc.aweme.im.business.mediaselectpage.sender.uploader.rxupload;

import com.bytedance.memoryx.StringBuilderCache;

/* loaded from: classes35.dex */
public class UploadHttpResponseException extends Exception {
    public final String logId;
    public final String message;
    public final int statusCode;

    public String getLogId() {
        return this.logId;
    }

    @Override // java.lang.Throwable
    public String getMessage() {
        return this.message;
    }

    public int getStatusCode() {
        return this.statusCode;
    }

    @Override // java.lang.Throwable
    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("UploadHttpResponseException{statusCode='");
        sb.append(this.statusCode);
        sb.append('\'');
        sb.append(", message='");
        sb.append(this.message);
        sb.append('\'');
        sb.append(", logId='");
        sb.append(this.logId);
        sb.append('\'');
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public UploadHttpResponseException(int i, String str, String str2) {
        this.statusCode = i;
        this.message = str;
        this.logId = str2;
    }
}
