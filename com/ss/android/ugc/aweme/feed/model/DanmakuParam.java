package com.ss.android.ugc.aweme.feed.model;

import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public final class DanmakuParam implements Serializable {
    public final String aid;
    public final String danmakuId;
    public final long danmakuOffset;
    public final int danmakuStatus;
    public final DanmakuParam parent;
    public final boolean showDeleteToast;

    public final String getAid() {
        return this.aid;
    }

    public final String getDanmakuId() {
        return this.danmakuId;
    }

    public final long getDanmakuOffset() {
        return this.danmakuOffset;
    }

    public final int getDanmakuStatus() {
        return this.danmakuStatus;
    }

    public final DanmakuParam getParent() {
        return this.parent;
    }

    public final boolean getShowDeleteToast() {
        return this.showDeleteToast;
    }

    public DanmakuParam(String aid, String danmakuId, long j, int i, boolean z, DanmakuParam danmakuParam) {
        Intrinsics.checkNotNullParameter(aid, "aid");
        Intrinsics.checkNotNullParameter(danmakuId, "danmakuId");
        this.aid = aid;
        this.danmakuId = danmakuId;
        this.danmakuOffset = j;
        this.danmakuStatus = i;
        this.showDeleteToast = z;
        this.parent = danmakuParam;
    }
}
