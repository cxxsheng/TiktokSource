package com.bytedance.ies.ugc.aweme.classroom.api;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.Serializable;

/* loaded from: classes14.dex */
public class BaseResponse {

    @SerializedName("error_code")
    public final int errorCode;

    @SerializedName(MiPushMessage.KEY_EXTRA)
    public ServerTimeExtra extra;

    @SerializedName("message")
    public final String message;

    @SerializedName("prompts")
    public final String prompts;

    @SerializedName("status_code")
    public final int statusCode;

    @SerializedName("status_msg")
    public final String statusMsg;

    public static final class ServerTimeExtra implements Serializable {
        public String logid;
        public long now;

        public final String getLogid() {
            return this.logid;
        }

        public final long getNow() {
            return this.now;
        }

        public String toString() {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("{now=");
            sb.append(this.now);
            sb.append(", logid='");
            sb.append(this.logid);
            sb.append("'}");
            return StringBuilderCache.release(sb);
        }

        public final void setLogid(String str) {
            this.logid = str;
        }

        public final void setNow(long j) {
            this.now = j;
        }
    }

    public final int getErrorCode() {
        return this.errorCode;
    }

    public final ServerTimeExtra getExtra() {
        return this.extra;
    }

    public final String getMessage() {
        return this.message;
    }

    public final String getPrompts() {
        return this.prompts;
    }

    public final int getStatusCode() {
        return this.statusCode;
    }

    public final String getStatusMsg() {
        return this.statusMsg;
    }

    public final void setExtra(ServerTimeExtra serverTimeExtra) {
        this.extra = serverTimeExtra;
    }
}
