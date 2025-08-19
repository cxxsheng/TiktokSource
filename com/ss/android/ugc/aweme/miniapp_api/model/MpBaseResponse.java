package com.ss.android.ugc.aweme.miniapp_api.model;

import com.bytedance.memoryx.StringBuilderCache;

/* loaded from: classes21.dex */
public class MpBaseResponse {
    public int error_code;
    public String message;
    public String prompts;
    public int status_code;
    public String status_msg;

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MpBaseResponse{status_code=");
        sb.append(this.status_code);
        sb.append(", message='");
        sb.append(this.message);
        sb.append('\'');
        sb.append(", status_msg='");
        sb.append(this.status_msg);
        sb.append('\'');
        sb.append(", prompts='");
        sb.append(this.prompts);
        sb.append('\'');
        sb.append('}');
        return StringBuilderCache.release(sb);
    }
}
