package com.bytedance.ies.ugc.aweme.classroom.outline;

import X.C844440Wxj;
import X.C844490Wxo;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.io.Serializable;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public final class OutlineLoadState implements Serializable {
    public final C844440Wxj courseAndLessonLoadState;
    public final LoadState recommendListLoadState;

    public final Object[] LIZ() {
        return new Object[]{this.courseAndLessonLoadState, this.recommendListLoadState};
    }

    public final OutlineLoadState copy(C844440Wxj courseAndLessonLoadState, LoadState recommendListLoadState) {
        Intrinsics.checkNotNullParameter(courseAndLessonLoadState, "courseAndLessonLoadState");
        Intrinsics.checkNotNullParameter(recommendListLoadState, "recommendListLoadState");
        return new OutlineLoadState(courseAndLessonLoadState, recommendListLoadState);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof OutlineLoadState) {
            return CheckNpe.checkEqual(((OutlineLoadState) obj).LIZ(), LIZ());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(LIZ());
    }

    public String toString() {
        return CheckNpe.toStringFormat("OutlineLoadState:%s,%s", LIZ());
    }

    public final C844440Wxj getCourseAndLessonLoadState() {
        return this.courseAndLessonLoadState;
    }

    public final LoadState getRecommendListLoadState() {
        return this.recommendListLoadState;
    }

    public OutlineLoadState() {
        this(new C844440Wxj(LoadState.Loading, new C844490Wxo(0L, false)), LoadState.Loading);
    }

    public OutlineLoadState(C844440Wxj courseAndLessonLoadState, LoadState recommendListLoadState) {
        Intrinsics.checkNotNullParameter(courseAndLessonLoadState, "courseAndLessonLoadState");
        Intrinsics.checkNotNullParameter(recommendListLoadState, "recommendListLoadState");
        this.courseAndLessonLoadState = courseAndLessonLoadState;
        this.recommendListLoadState = recommendListLoadState;
    }
}
