package com.relax.relaxframework;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class ScrollViewEventContentSizeChanged {
    public long currentTarget;
    public ScrollViewEventContentSizeChangedDetail detail;
    public long target;
    public long timestamp;
    public String type;

    public final long getCurrentTarget() {
        return this.currentTarget;
    }

    public final ScrollViewEventContentSizeChangedDetail getDetail() {
        return this.detail;
    }

    public final long getTarget() {
        return this.target;
    }

    public final long getTimestamp() {
        return this.timestamp;
    }

    public final String getType() {
        return this.type;
    }

    public final void setCurrentTarget(long j) {
        this.currentTarget = j;
    }

    public final void setTarget(long j) {
        this.target = j;
    }

    public final void setTimestamp(long j) {
        this.timestamp = j;
    }

    public final void setDetail(ScrollViewEventContentSizeChangedDetail scrollViewEventContentSizeChangedDetail) {
        Intrinsics.checkNotNullParameter(scrollViewEventContentSizeChangedDetail, "<set-?>");
        this.detail = scrollViewEventContentSizeChangedDetail;
    }

    public final void setType(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.type = str;
    }

    public ScrollViewEventContentSizeChanged(ScrollViewEventContentSizeChangedDetail detail, String type, long j, long j2, long j3) {
        Intrinsics.checkNotNullParameter(detail, "detail");
        Intrinsics.checkNotNullParameter(type, "type");
        this.detail = detail;
        this.type = type;
        this.timestamp = j;
        this.target = j2;
        this.currentTarget = j3;
    }
}
