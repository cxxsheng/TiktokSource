package com.ss.android.ugc.aweme.closefriends.feed.service;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.ugc.aweme.CFGroupStruct;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class MomentFeedResponse extends BaseResponse {

    @SerializedName("cf_group")
    public final CFGroupStruct a;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof MomentFeedResponse) && Intrinsics.areEqual(this.a, ((MomentFeedResponse) obj).a);
    }

    public final int hashCode() {
        CFGroupStruct cFGroupStruct = this.a;
        if (cFGroupStruct == null) {
            return 0;
        }
        return cFGroupStruct.hashCode();
    }

    @Override // com.ss.android.ugc.aweme.base.api.BaseResponse
    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MomentFeedResponse(cfGroup=");
        sb.append(this.a);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final CFGroupStruct LJJLIIIJLJLI() {
        return this.a;
    }

    public MomentFeedResponse() {
        this(null);
    }

    public MomentFeedResponse(CFGroupStruct cFGroupStruct) {
        this.a = cFGroupStruct;
    }
}
