package com.bytedance.ies.ugc.aweme.classroom.course.video.tips;

import X.C843460Ww9;
import com.bytedance.memoryx.StringBuilderCache;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public final class VideoTipsState implements Serializable {
    public final boolean isShowingTip;
    public final C843460Ww9 showTip;

    public final VideoTipsState copy(C843460Ww9 c843460Ww9, boolean z) {
        return new VideoTipsState(c843460Ww9, z);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof VideoTipsState)) {
            return false;
        }
        VideoTipsState videoTipsState = (VideoTipsState) obj;
        return Intrinsics.areEqual(this.showTip, videoTipsState.showTip) && this.isShowingTip == videoTipsState.isShowingTip;
    }

    public int hashCode() {
        C843460Ww9 c843460Ww9 = this.showTip;
        return ((c843460Ww9 == null ? 0 : c843460Ww9.hashCode()) * 31) + (this.isShowingTip ? 1231 : 1237);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("VideoTipsState(showTip=");
        sb.append(this.showTip);
        sb.append(", isShowingTip=");
        sb.append(this.isShowingTip);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final C843460Ww9 getShowTip() {
        return this.showTip;
    }

    public final boolean isShowingTip() {
        return this.isShowingTip;
    }

    public VideoTipsState() {
        this(null, false);
    }

    public VideoTipsState(C843460Ww9 c843460Ww9, boolean z) {
        this.showTip = c843460Ww9;
        this.isShowingTip = z;
    }
}
