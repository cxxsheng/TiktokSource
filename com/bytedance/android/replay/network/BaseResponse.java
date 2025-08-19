package com.bytedance.android.replay.network;

import X.AbstractC1291140jav;
import com.bytedance.android.replay.network.exception.ApiServerException;
import com.bytedance.android.replay.network.model.VerifyCaptchaData;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes21.dex */
public class BaseResponse extends AbstractC1291140jav {
    public int error_code;
    public ServerTimeExtra extra;
    public volatile Map<String, Object> mLocalExtra;
    public String message;
    public String prompts;
    public int status_code;
    public String status_msg;

    @SerializedName("verify_captcha_data")
    public VerifyCaptchaData verify_data;

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.AbstractC1291140jav
    public <T> T checkValid() {
        checkStatusCode();
        super.checkValid();
        return this;
    }

    private void checkStatusCode() {
        if (this.status_code == 0) {
            return;
        }
        ApiServerException apiServerException = new ApiServerException(this.status_code);
        apiServerException.setErrorMsg(this.status_msg);
        apiServerException.setPrompt(this.prompts);
        apiServerException.setResponse(this);
        throw apiServerException;
    }

    public Map<String, Object> getLocalExtra() {
        if (this.mLocalExtra != null) {
            return this.mLocalExtra;
        }
        synchronized (this) {
            if (this.mLocalExtra == null) {
                this.mLocalExtra = new ConcurrentHashMap(4);
            }
        }
        return this.mLocalExtra;
    }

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
