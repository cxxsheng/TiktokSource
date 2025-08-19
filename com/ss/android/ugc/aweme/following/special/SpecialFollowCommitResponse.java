package com.ss.android.ugc.aweme.following.special;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes45.dex */
public final class SpecialFollowCommitResponse extends BaseResponse {

    @SerializedName("left_count")
    public final Integer a;

    @SerializedName("follow_status")
    public final Integer b;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SpecialFollowCommitResponse)) {
            return false;
        }
        SpecialFollowCommitResponse specialFollowCommitResponse = (SpecialFollowCommitResponse) obj;
        return Intrinsics.areEqual(this.a, specialFollowCommitResponse.a) && Intrinsics.areEqual(this.b, specialFollowCommitResponse.b);
    }

    public final int hashCode() {
        Integer num = this.a;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        Integer num2 = this.b;
        return iHashCode + (num2 != null ? num2.hashCode() : 0);
    }

    @Override // com.ss.android.ugc.aweme.base.api.BaseResponse
    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SpecialFollowCommitResponse(leftCount=");
        sb.append(this.a);
        sb.append(", followStatus=");
        sb.append(this.b);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Integer getFollowStatus() {
        return this.b;
    }

    public SpecialFollowCommitResponse() {
        this(0, 0);
    }

    public SpecialFollowCommitResponse(Integer num, Integer num2) {
        this.a = num;
        this.b = num2;
    }
}
