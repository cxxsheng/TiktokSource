package com.bytedance.ies.ugc.aweme.classroom.lesson.vm;

import com.bytedance.ies.ugc.aweme.classroom.model.LessonCategoryState;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.io.Serializable;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public final class FilterCategory implements Serializable {
    public final LessonCategoryState category;
    public final OrientationType fromOrientation;
    public final LessonListSourceType nextSource;
    public final long time;

    public final Object[] LIZ() {
        return new Object[]{this.category, this.fromOrientation, this.nextSource, Long.valueOf(this.time)};
    }

    public final FilterCategory copy(LessonCategoryState category, OrientationType fromOrientation, LessonListSourceType nextSource, long j) {
        Intrinsics.checkNotNullParameter(category, "category");
        Intrinsics.checkNotNullParameter(fromOrientation, "fromOrientation");
        Intrinsics.checkNotNullParameter(nextSource, "nextSource");
        return new FilterCategory(category, fromOrientation, nextSource, j);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof FilterCategory) {
            return CheckNpe.checkEqual(((FilterCategory) obj).LIZ(), LIZ());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(LIZ());
    }

    public String toString() {
        return CheckNpe.toStringFormat("FilterCategory:%s,%s,%s,%s", LIZ());
    }

    public final LessonCategoryState getCategory() {
        return this.category;
    }

    public final OrientationType getFromOrientation() {
        return this.fromOrientation;
    }

    public final LessonListSourceType getNextSource() {
        return this.nextSource;
    }

    public final long getTime() {
        return this.time;
    }

    public FilterCategory(LessonCategoryState category, OrientationType fromOrientation, LessonListSourceType nextSource, long j) {
        Intrinsics.checkNotNullParameter(category, "category");
        Intrinsics.checkNotNullParameter(fromOrientation, "fromOrientation");
        Intrinsics.checkNotNullParameter(nextSource, "nextSource");
        this.category = category;
        this.fromOrientation = fromOrientation;
        this.nextSource = nextSource;
        this.time = j;
    }
}
