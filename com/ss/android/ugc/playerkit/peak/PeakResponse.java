package com.ss.android.ugc.playerkit.peak;

import com.bytedance.memoryx.StringBuilderCache;

/* loaded from: classes21.dex */
public class PeakResponse {
    public PeakInfo data;
    public int status_code;
    public String status_msg;

    public PeakInfo getData() {
        return this.data;
    }

    public String getMessage() {
        return this.status_msg;
    }

    public int getStatus() {
        return this.status_code;
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Response{status='");
        sb.append(this.status_code);
        sb.append('\'');
        sb.append(", msg='");
        sb.append(this.status_msg);
        sb.append('\'');
        sb.append(", data='");
        sb.append(this.data);
        sb.append('\'');
        sb.append('}');
        return StringBuilderCache.release(sb);
    }
}
