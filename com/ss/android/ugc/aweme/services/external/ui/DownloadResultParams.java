package com.ss.android.ugc.aweme.services.external.ui;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public final class DownloadResultParams {
    public final int duration;
    public final String errorMsg;
    public final int hasCache;
    public final String localPath;

    public final DownloadResultParams copy(String str, String str2, int i, int i2) {
        return new DownloadResultParams(str, str2, i, i2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof DownloadResultParams)) {
            return false;
        }
        DownloadResultParams downloadResultParams = (DownloadResultParams) obj;
        return Intrinsics.areEqual(this.localPath, downloadResultParams.localPath) && Intrinsics.areEqual(this.errorMsg, downloadResultParams.errorMsg) && this.duration == downloadResultParams.duration && this.hasCache == downloadResultParams.hasCache;
    }

    public int hashCode() {
        String str = this.localPath;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.errorMsg;
        return ((((iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31) + this.duration) * 31) + this.hasCache;
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("DownloadResultParams(localPath=");
        sb.append(this.localPath);
        sb.append(", errorMsg=");
        sb.append(this.errorMsg);
        sb.append(", duration=");
        sb.append(this.duration);
        sb.append(", hasCache=");
        sb.append(this.hasCache);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final int getDuration() {
        return this.duration;
    }

    public final String getErrorMsg() {
        return this.errorMsg;
    }

    public final int getHasCache() {
        return this.hasCache;
    }

    public final String getLocalPath() {
        return this.localPath;
    }

    public DownloadResultParams(String str, String str2, int i, int i2) {
        this.localPath = str;
        this.errorMsg = str2;
        this.duration = i;
        this.hasCache = i2;
    }
}
