package com.ss.android.ugc.aweme.shortvideo;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.io.Serializable;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes52.dex */
public final class PostResult implements Serializable {

    @SerializedName("fail_reason")
    public String failReason;

    @SerializedName("is_post")
    public boolean isPost;

    public final Object[] LIZ() {
        return new Object[]{Boolean.valueOf(this.isPost), this.failReason};
    }

    public final PostResult copy(boolean z, String failReason) {
        Intrinsics.checkNotNullParameter(failReason, "failReason");
        return new PostResult(z, failReason);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof PostResult) {
            return CheckNpe.checkEqual(((PostResult) obj).LIZ(), LIZ());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(LIZ());
    }

    public String toString() {
        return CheckNpe.toStringFormat("PostResult:%s,%s", LIZ());
    }

    public final String getFailReason() {
        return this.failReason;
    }

    public final boolean isPost() {
        return this.isPost;
    }

    public PostResult() {
        this(false, "");
    }

    public final void setPost(boolean z) {
        this.isPost = z;
    }

    public final void setFailReason(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.failReason = str;
    }

    public PostResult(boolean z, String failReason) {
        Intrinsics.checkNotNullParameter(failReason, "failReason");
        this.isPost = z;
        this.failReason = failReason;
    }
}
