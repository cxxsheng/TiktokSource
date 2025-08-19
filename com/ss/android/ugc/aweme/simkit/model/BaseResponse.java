package com.ss.android.ugc.aweme.simkit.model;

import com.bytedance.memoryx.StringBuilderCache;

/* loaded from: classes21.dex */
public class BaseResponse {
    public int error_code;
    public ServerTimeExtra extra;
    public String message;
    public String prompts;
    public int status_code;
    public String status_msg;

    /* loaded from: classes54.dex */
    public static class ServerTimeExtra {
        public String logid;
        public long now;

        public String toString() {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("{now=");
            sb.append(this.now);
            sb.append(", logid='");
            sb.append(this.logid);
            sb.append('\'');
            sb.append('}');
            return StringBuilderCache.release(sb);
        }
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("BaseResponse{status_code=");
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
        sb.append(", extra=");
        sb.append(this.extra);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }
}
