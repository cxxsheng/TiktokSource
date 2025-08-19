package com.ss.android.ugc.aweme.discover.helper;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes15.dex */
public final class SearchUpdateItemEvent {
    public final String LIZ;
    public final String LIZIZ;
    public final Object LIZJ;
    public final Object LIZLLL;
    public final Object LJ;

    public final String getContainerId() {
        return this.LIZIZ;
    }

    public final String getDocId() {
        return this.LIZ;
    }

    public final Object getRawData() {
        return this.LIZJ;
    }

    public SearchUpdateItemEvent(String docId, String containerId, Object obj, Object obj2, Object obj3) {
        Intrinsics.checkNotNullParameter(docId, "docId");
        Intrinsics.checkNotNullParameter(containerId, "containerId");
        this.LIZ = docId;
        this.LIZIZ = containerId;
        this.LIZJ = obj;
        this.LIZLLL = obj2;
        this.LJ = obj3;
    }
}
