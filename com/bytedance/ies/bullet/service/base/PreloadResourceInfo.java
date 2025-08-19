package com.bytedance.ies.bullet.service.base;

import android.net.Uri;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes15.dex */
public final class PreloadResourceInfo {
    public String filePath;
    public boolean isCache;
    public final Uri srcUri;

    public final String getFilePath() {
        return this.filePath;
    }

    public final Uri getSrcUri() {
        return this.srcUri;
    }

    public final boolean isCache() {
        return this.isCache;
    }

    public final void setCache(boolean z) {
        this.isCache = z;
    }

    public final void setFilePath(String str) {
        this.filePath = str;
    }

    public PreloadResourceInfo(Uri srcUri, String str, boolean z) {
        Intrinsics.checkNotNullParameter(srcUri, "srcUri");
        this.srcUri = srcUri;
        this.filePath = str;
        this.isCache = z;
    }
}
