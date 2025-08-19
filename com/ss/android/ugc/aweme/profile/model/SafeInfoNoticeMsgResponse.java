package com.ss.android.ugc.aweme.profile.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class SafeInfoNoticeMsgResponse extends BaseResponse {

    @SerializedName("data")
    public final SafeInfoNoticeMsg data;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof SafeInfoNoticeMsgResponse) && Intrinsics.areEqual(this.data, ((SafeInfoNoticeMsgResponse) obj).data);
    }

    public final int hashCode() {
        SafeInfoNoticeMsg safeInfoNoticeMsg = this.data;
        if (safeInfoNoticeMsg == null) {
            return 0;
        }
        return safeInfoNoticeMsg.hashCode();
    }

    @Override // com.ss.android.ugc.aweme.base.api.BaseResponse
    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SafeInfoNoticeMsgResponse(data=");
        sb.append(this.data);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public SafeInfoNoticeMsgResponse(SafeInfoNoticeMsg safeInfoNoticeMsg) {
        this.data = safeInfoNoticeMsg;
    }
}
