package com.bytedance.ies.ugc.aweme.classroom.lesson.vm;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.io.Serializable;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public final class ChangeVideoHeight implements Serializable {
    public final boolean animator;
    public final VideoHeightType targetHeight;

    public final Object[] LIZ() {
        return new Object[]{this.targetHeight, Boolean.valueOf(this.animator)};
    }

    public final ChangeVideoHeight copy(VideoHeightType targetHeight, boolean z) {
        Intrinsics.checkNotNullParameter(targetHeight, "targetHeight");
        return new ChangeVideoHeight(targetHeight, z);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof ChangeVideoHeight) {
            return CheckNpe.checkEqual(((ChangeVideoHeight) obj).LIZ(), LIZ());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(LIZ());
    }

    public String toString() {
        return CheckNpe.toStringFormat("ChangeVideoHeight:%s,%s", LIZ());
    }

    public final boolean getAnimator() {
        return this.animator;
    }

    public final VideoHeightType getTargetHeight() {
        return this.targetHeight;
    }

    public ChangeVideoHeight(VideoHeightType targetHeight, boolean z) {
        Intrinsics.checkNotNullParameter(targetHeight, "targetHeight");
        this.targetHeight = targetHeight;
        this.animator = z;
    }
}
