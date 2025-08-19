package com.ss.android.ugc.aweme.sticker.channel.download;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class DownloadFileInfo {
    public final String path;
    public final int success;

    public final DownloadFileInfo copy(String str, int i) {
        return new DownloadFileInfo(str, i);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof DownloadFileInfo)) {
            return false;
        }
        DownloadFileInfo downloadFileInfo = (DownloadFileInfo) obj;
        return Intrinsics.areEqual(this.path, downloadFileInfo.path) && this.success == downloadFileInfo.success;
    }

    public int hashCode() {
        String str = this.path;
        return ((str == null ? 0 : str.hashCode()) * 31) + this.success;
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("DownloadFileInfo(path=");
        sb.append(this.path);
        sb.append(", success=");
        sb.append(this.success);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getPath() {
        return this.path;
    }

    public final int getSuccess() {
        return this.success;
    }

    public DownloadFileInfo(String str, int i) {
        this.path = str;
        this.success = i;
    }
}
