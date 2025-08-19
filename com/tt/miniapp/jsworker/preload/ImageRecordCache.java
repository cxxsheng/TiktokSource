package com.tt.miniapp.jsworker.preload;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes43.dex */
public final class ImageRecordCache {
    public final String appId;
    public final AtomicBoolean hasRegisterLifecycle;
    public final AtomicBoolean isLcpReached;
    public final ArrayList<ImageReqRecord> loadRecordList;
    public final ArrayList<ImageReqRecord> prefetchRecordList;
    public final HashSet<Integer> reqFinImgCacheUrlCode;

    public ImageRecordCache(String appId) {
        Intrinsics.checkNotNullParameter(appId, "appId");
        this.appId = appId;
        this.isLcpReached = new AtomicBoolean(false);
        this.hasRegisterLifecycle = new AtomicBoolean(false);
        this.loadRecordList = new ArrayList<>();
        this.prefetchRecordList = new ArrayList<>();
        this.reqFinImgCacheUrlCode = new HashSet<>();
    }
}
