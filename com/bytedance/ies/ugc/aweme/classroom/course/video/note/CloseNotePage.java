package com.bytedance.ies.ugc.aweme.classroom.course.video.note;

import com.bytedance.ies.ugc.aweme.classroom.lesson.vm.OrientationType;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public final class CloseNotePage implements Serializable {
    public final boolean animWhenClose;
    public final boolean onlyPopTop;
    public final OrientationType videoOrientation;

    public final boolean getAnimWhenClose() {
        return this.animWhenClose;
    }

    public final boolean getOnlyPopTop() {
        return this.onlyPopTop;
    }

    public final OrientationType getVideoOrientation() {
        return this.videoOrientation;
    }

    public CloseNotePage(boolean z, OrientationType videoOrientation, boolean z2) {
        Intrinsics.checkNotNullParameter(videoOrientation, "videoOrientation");
        this.onlyPopTop = z;
        this.videoOrientation = videoOrientation;
        this.animWhenClose = z2;
    }
}
