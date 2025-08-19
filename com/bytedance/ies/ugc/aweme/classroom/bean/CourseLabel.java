package com.bytedance.ies.ugc.aweme.classroom.bean;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class CourseLabel implements Serializable {

    @SerializedName("label")
    public final String label;

    public final CourseLabel copy(String str) {
        return new CourseLabel(str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof CourseLabel) && Intrinsics.areEqual(this.label, ((CourseLabel) obj).label);
    }

    public int hashCode() {
        String str = this.label;
        if (str == null) {
            return 0;
        }
        return str.hashCode();
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CourseLabel(label=");
        sb.append(this.label);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getLabel() {
        return this.label;
    }

    public CourseLabel() {
        this("");
    }

    public CourseLabel(String str) {
        this.label = str;
    }
}
