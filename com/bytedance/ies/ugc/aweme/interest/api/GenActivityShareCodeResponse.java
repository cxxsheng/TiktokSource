package com.bytedance.ies.ugc.aweme.interest.api;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class GenActivityShareCodeResponse extends BaseResponse implements Serializable {

    @SerializedName("share_code")
    public final TokenCmdDetail shareCode;

    public final GenActivityShareCodeResponse copy(TokenCmdDetail tokenCmdDetail) {
        return new GenActivityShareCodeResponse(tokenCmdDetail);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof GenActivityShareCodeResponse) && Intrinsics.areEqual(this.shareCode, ((GenActivityShareCodeResponse) obj).shareCode);
    }

    public int hashCode() {
        TokenCmdDetail tokenCmdDetail = this.shareCode;
        if (tokenCmdDetail == null) {
            return 0;
        }
        return tokenCmdDetail.hashCode();
    }

    @Override // com.ss.android.ugc.aweme.base.api.BaseResponse
    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("GenActivityShareCodeResponse(shareCode=");
        sb.append(this.shareCode);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final TokenCmdDetail getShareCode() {
        return this.shareCode;
    }

    public GenActivityShareCodeResponse() {
        this(null);
    }

    public GenActivityShareCodeResponse(TokenCmdDetail tokenCmdDetail) {
        this.shareCode = tokenCmdDetail;
    }
}
