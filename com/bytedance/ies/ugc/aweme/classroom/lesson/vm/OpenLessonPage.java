package com.bytedance.ies.ugc.aweme.classroom.lesson.vm;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.io.Serializable;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public final class OpenLessonPage implements Serializable {
    public final boolean animator;
    public final OrientationType fromOrientation;
    public final boolean open;

    public final Object[] LIZ() {
        return new Object[]{Boolean.valueOf(this.open), this.fromOrientation, Boolean.valueOf(this.animator)};
    }

    public final OpenLessonPage copy(boolean z, OrientationType fromOrientation, boolean z2) {
        Intrinsics.checkNotNullParameter(fromOrientation, "fromOrientation");
        return new OpenLessonPage(z, fromOrientation, z2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof OpenLessonPage) {
            return CheckNpe.checkEqual(((OpenLessonPage) obj).LIZ(), LIZ());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(LIZ());
    }

    public String toString() {
        return CheckNpe.toStringFormat("OpenLessonPage:%s,%s,%s", LIZ());
    }

    public final boolean getAnimator() {
        return this.animator;
    }

    public final OrientationType getFromOrientation() {
        return this.fromOrientation;
    }

    public final boolean getOpen() {
        return this.open;
    }

    public OpenLessonPage(boolean z, OrientationType fromOrientation, boolean z2) {
        Intrinsics.checkNotNullParameter(fromOrientation, "fromOrientation");
        this.open = z;
        this.fromOrientation = fromOrientation;
        this.animator = z2;
    }
}
