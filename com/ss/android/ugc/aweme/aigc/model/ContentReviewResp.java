package com.ss.android.ugc.aweme.aigc.model;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* loaded from: classes51.dex */
public final class ContentReviewResp {

    @SerializedName("is_pass")
    public final boolean is_pass;

    private Object[] getObjects() {
        return new Object[]{Boolean.valueOf(this.is_pass)};
    }

    public final ContentReviewResp copy(boolean z) {
        return new ContentReviewResp(z);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof ContentReviewResp) {
            return CheckNpe.checkEqual(((ContentReviewResp) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("ContentReviewResp:%s", getObjects());
    }

    public final boolean is_pass() {
        return this.is_pass;
    }

    public ContentReviewResp(boolean z) {
        this.is_pass = z;
    }
}
