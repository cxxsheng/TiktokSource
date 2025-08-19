package com.bytedance.ies.ugc.aweme.classroom.course.video.playctrl;

import com.bytedance.ies.ugc.aweme.classroom.model.LessonState;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public final class CompleteLayerShow {
    public final boolean isShowCompleteLayer;
    public final boolean isTrialMode;
    public final LessonState lessonState;

    public final CompleteLayerShow copy(boolean z, boolean z2, LessonState lessonState) {
        return new CompleteLayerShow(z, z2, lessonState);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CompleteLayerShow)) {
            return false;
        }
        CompleteLayerShow completeLayerShow = (CompleteLayerShow) obj;
        return this.isShowCompleteLayer == completeLayerShow.isShowCompleteLayer && this.isTrialMode == completeLayerShow.isTrialMode && Intrinsics.areEqual(this.lessonState, completeLayerShow.lessonState);
    }

    public int hashCode() {
        int i = (((this.isShowCompleteLayer ? 1231 : 1237) * 31) + (this.isTrialMode ? 1231 : 1237)) * 31;
        LessonState lessonState = this.lessonState;
        return i + (lessonState == null ? 0 : lessonState.hashCode());
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CompleteLayerShow(isShowCompleteLayer=");
        sb.append(this.isShowCompleteLayer);
        sb.append(", isTrialMode=");
        sb.append(this.isTrialMode);
        sb.append(", lessonState=");
        sb.append(this.lessonState);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final LessonState getLessonState() {
        return this.lessonState;
    }

    public final boolean isShowCompleteLayer() {
        return this.isShowCompleteLayer;
    }

    public final boolean isTrialMode() {
        return this.isTrialMode;
    }

    public CompleteLayerShow() {
        this(false, false, null);
    }

    public CompleteLayerShow(boolean z, boolean z2, LessonState lessonState) {
        this.isShowCompleteLayer = z;
        this.isTrialMode = z2;
        this.lessonState = lessonState;
    }
}
