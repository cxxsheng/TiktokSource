package com.bytedance.oscar.channel.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.oscar.channel.adbmodel.GetAccountData;

/* loaded from: classes13.dex */
public final class GetAccountResponse {
    public final Integer code;
    public final GetAccountData data;
    public final String error;
    public final boolean success = true;

    public final Integer getCode() {
        return this.code;
    }

    public final GetAccountData getData() {
        return this.data;
    }

    public final String getError() {
        return this.error;
    }

    public final boolean getSuccess() {
        return this.success;
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("GetAccountResponse(code=");
        sb.append(this.code);
        sb.append(", data=");
        sb.append(this.data);
        sb.append(", error=");
        sb.append(this.error);
        sb.append(", success=");
        sb.append(this.success);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }
}
