package com.ss.android.ugc.aweme.miniluna.idl.base;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.ModelChecker;
import com.ss.android.ugc.aweme.base.api.exceptions.server.ApiServerException;
import com.ss.android.ugc.aweme.base.model.VerifyCaptchaData;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes21.dex */
public class LunaSpecialBaseResponse extends ModelChecker {
    public int error_code;
    public volatile Map<String, Object> mLocalExtra;
    public String message;
    public String prompts;
    public int status_code;
    public String status_msg;

    @SerializedName("verify_captcha_data")
    public VerifyCaptchaData verify_data;

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.base.api.ModelChecker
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
        sb.append('}');
        return StringBuilderCache.release(sb);
    }
}
