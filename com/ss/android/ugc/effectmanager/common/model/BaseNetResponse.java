package com.ss.android.ugc.effectmanager.common.model;

import com.bytedance.memoryx.StringBuilderCache;

/* loaded from: classes24.dex */
public class BaseNetResponse {
    public String message;
    public int status_code;

    public boolean checkValue() {
        return true;
    }

    public final String getMessage() {
        return this.message;
    }

    public final int getStatus_code() {
        return this.status_code;
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("BaseNetResponse{status_code=");
        sb.append(this.status_code);
        sb.append(", message='");
        sb.append((Object) this.message);
        sb.append("'}");
        return StringBuilderCache.release(sb);
    }

    public final void setMessage(String str) {
        this.message = str;
    }

    public final void setStatus_code(int i) {
        this.status_code = i;
    }
}
