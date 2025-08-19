package com.ss.android.ugc.aweme.services.external.poi.content;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class ImageGroupEditMob {
    public final String commentEnterFrom;
    public final String commentEnterMethod;
    public final String enterFrom;
    public final String enterMethod;
    public final String poiBackendType;
    public final String poiId;
    public final long startTime;

    public final String getCommentEnterFrom() {
        return this.commentEnterFrom;
    }

    public final String getCommentEnterMethod() {
        return this.commentEnterMethod;
    }

    public final String getEnterFrom() {
        return this.enterFrom;
    }

    public final String getEnterMethod() {
        return this.enterMethod;
    }

    public final String getPoiBackendType() {
        return this.poiBackendType;
    }

    public final String getPoiId() {
        return this.poiId;
    }

    public final long getStartTime() {
        return this.startTime;
    }

    public ImageGroupEditMob(String enterFrom, String enterMethod, String commentEnterFrom, String commentEnterMethod, String str, String str2, long j) {
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        Intrinsics.checkNotNullParameter(commentEnterFrom, "commentEnterFrom");
        Intrinsics.checkNotNullParameter(commentEnterMethod, "commentEnterMethod");
        this.enterFrom = enterFrom;
        this.enterMethod = enterMethod;
        this.commentEnterFrom = commentEnterFrom;
        this.commentEnterMethod = commentEnterMethod;
        this.poiId = str;
        this.poiBackendType = str2;
        this.startTime = j;
    }
}
