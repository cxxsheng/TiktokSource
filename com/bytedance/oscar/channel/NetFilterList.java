package com.bytedance.oscar.channel;

import com.bytedance.memoryx.StringBuilderCache;

/* loaded from: classes.dex */
public final class NetFilterList {
    public int code;
    public NetFilterData data;
    public boolean success;

    public final int getCode() {
        return this.code;
    }

    public final NetFilterData getData() {
        return this.data;
    }

    public final boolean getSuccess() {
        return this.success;
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("NetFilterList(data=");
        sb.append(this.data);
        sb.append(", success=");
        sb.append(this.success);
        sb.append(", code=");
        sb.append(this.code);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final void setCode(int i) {
        this.code = i;
    }

    public final void setData(NetFilterData netFilterData) {
        this.data = netFilterData;
    }

    public final void setSuccess(boolean z) {
        this.success = z;
    }
}
