package com.ss.android.ugc.aweme.enterprise.servicerating;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes45.dex */
public final class ServiceRatingDiggRequestBody implements Serializable {

    @SerializedName("action_type")
    public final int actionType;

    @SerializedName("comment_id")
    public final String commentId;

    @SerializedName("service_page_id")
    public final String servicePageId;

    public final ServiceRatingDiggRequestBody copy(int i, String str, String str2) {
        return new ServiceRatingDiggRequestBody(i, str, str2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ServiceRatingDiggRequestBody)) {
            return false;
        }
        ServiceRatingDiggRequestBody serviceRatingDiggRequestBody = (ServiceRatingDiggRequestBody) obj;
        return this.actionType == serviceRatingDiggRequestBody.actionType && Intrinsics.areEqual(this.servicePageId, serviceRatingDiggRequestBody.servicePageId) && Intrinsics.areEqual(this.commentId, serviceRatingDiggRequestBody.commentId);
    }

    public int hashCode() {
        int i = this.actionType * 31;
        String str = this.servicePageId;
        int iHashCode = (i + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.commentId;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ServiceRatingDiggRequestBody(actionType=");
        sb.append(this.actionType);
        sb.append(", servicePageId=");
        sb.append(this.servicePageId);
        sb.append(", commentId=");
        sb.append(this.commentId);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final int getActionType() {
        return this.actionType;
    }

    public final String getCommentId() {
        return this.commentId;
    }

    public final String getServicePageId() {
        return this.servicePageId;
    }

    public ServiceRatingDiggRequestBody() {
        this(0, "", "");
    }

    public ServiceRatingDiggRequestBody(int i, String str, String str2) {
        this.actionType = i;
        this.servicePageId = str;
        this.commentId = str2;
    }
}
