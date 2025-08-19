package com.bytedance.common.model;

import com.bytedance.memoryx.StringBuilderCache;

/* loaded from: classes3.dex */
public class Result {
    public int mCode;
    public int mDetailCode;
    public String mMessage = "";
    public long mRequestId;

    public int getCode() {
        return this.mCode;
    }

    public int getDetailCode() {
        return this.mDetailCode;
    }

    public String getMessage() {
        return this.mMessage;
    }

    public long getRequestId() {
        return this.mRequestId;
    }

    public boolean allowRequestLocalPush() {
        int i = this.mCode;
        if (i != 0 && i != -1 && (i & 16) != 0) {
            return true;
        }
        return false;
    }

    public boolean allowRequestPull() {
        if (!allowRequestRedBadge() && !allowRequestLocalPush()) {
            return false;
        }
        return true;
    }

    public boolean allowRequestRedBadge() {
        int i = this.mCode;
        if (i != 0 && i != -1 && (i & 1) != 0) {
            return true;
        }
        return false;
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Result{mCode=");
        sb.append(this.mCode);
        sb.append(", mDetailCode=");
        sb.append(this.mDetailCode);
        sb.append(", mMessage='");
        sb.append(this.mMessage);
        sb.append('\'');
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public Result withCode(int i) {
        this.mCode = i;
        return this;
    }

    public Result withDetailCode(int i) {
        this.mDetailCode = i;
        return this;
    }

    public Result withMessage(String str) {
        this.mMessage = str;
        return this;
    }

    public Result withRequestId(long j) {
        this.mRequestId = j;
        return this;
    }
}
