package com.tt.miniapp.jsworker.preload;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes43.dex */
public final class ImageReqRecord {
    public final String baseUrl;
    public long finishTime;
    public boolean hitCache;
    public boolean hitCacheTTOkHttp;
    public Boolean reqSuccess;
    public final long startTime;

    public ImageReqRecord(String baseUrl, long j) {
        Intrinsics.checkNotNullParameter(baseUrl, "baseUrl");
        this.baseUrl = baseUrl;
        this.startTime = j;
        this.finishTime = Long.MAX_VALUE;
    }
}
