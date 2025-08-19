package com.bytedance.ies.ugc.aweme.classroom.bean;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class CourseStudentPaperInfo implements Serializable {

    @SerializedName("wait_complete_count")
    public final Long waitCompleteCount;

    public final CourseStudentPaperInfo copy(Long l) {
        return new CourseStudentPaperInfo(l);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof CourseStudentPaperInfo) && Intrinsics.areEqual(this.waitCompleteCount, ((CourseStudentPaperInfo) obj).waitCompleteCount);
    }

    public int hashCode() {
        Long l = this.waitCompleteCount;
        if (l == null) {
            return 0;
        }
        return l.hashCode();
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CourseStudentPaperInfo(waitCompleteCount=");
        sb.append(this.waitCompleteCount);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Long getWaitCompleteCount() {
        return this.waitCompleteCount;
    }

    public CourseStudentPaperInfo() {
        this(0L);
    }

    public CourseStudentPaperInfo(Long l) {
        this.waitCompleteCount = l;
    }
}
