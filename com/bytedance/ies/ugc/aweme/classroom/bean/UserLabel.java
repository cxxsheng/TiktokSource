package com.bytedance.ies.ugc.aweme.classroom.bean;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class UserLabel implements Serializable {

    @SerializedName("label")
    public final String label;

    public final UserLabel copy(String str) {
        return new UserLabel(str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof UserLabel) && Intrinsics.areEqual(this.label, ((UserLabel) obj).label);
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
        sb.append("UserLabel(label=");
        sb.append(this.label);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getLabel() {
        return this.label;
    }

    public UserLabel() {
        this("");
    }

    public UserLabel(String str) {
        this.label = str;
    }
}
