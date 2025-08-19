package com.bytedance.ies.ugc.aweme.classroom.lesson.vm;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.io.Serializable;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public final class ScrollToLesson implements Serializable {
    public final ScrollTarget targetState;
    public final long time;
    public final String triggerId;
    public final String uniqueId;

    public final Object[] LIZ() {
        return new Object[]{this.uniqueId, this.triggerId, this.targetState, Long.valueOf(this.time)};
    }

    public final ScrollToLesson copy(String uniqueId, String triggerId, ScrollTarget targetState, long j) {
        Intrinsics.checkNotNullParameter(uniqueId, "uniqueId");
        Intrinsics.checkNotNullParameter(triggerId, "triggerId");
        Intrinsics.checkNotNullParameter(targetState, "targetState");
        return new ScrollToLesson(uniqueId, triggerId, targetState, j);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof ScrollToLesson) {
            return CheckNpe.checkEqual(((ScrollToLesson) obj).LIZ(), LIZ());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(LIZ());
    }

    public String toString() {
        return CheckNpe.toStringFormat("ScrollToLesson:%s,%s,%s,%s", LIZ());
    }

    public final ScrollTarget getTargetState() {
        return this.targetState;
    }

    public final long getTime() {
        return this.time;
    }

    public final String getTriggerId() {
        return this.triggerId;
    }

    public final String getUniqueId() {
        return this.uniqueId;
    }

    public ScrollToLesson(String uniqueId, String triggerId, ScrollTarget targetState, long j) {
        Intrinsics.checkNotNullParameter(uniqueId, "uniqueId");
        Intrinsics.checkNotNullParameter(triggerId, "triggerId");
        Intrinsics.checkNotNullParameter(targetState, "targetState");
        this.uniqueId = uniqueId;
        this.triggerId = triggerId;
        this.targetState = targetState;
        this.time = j;
    }
}
