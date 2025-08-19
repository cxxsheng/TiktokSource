package com.bytedance.sdk.account.api.call;

import X.C0V2F;
import X.C0VTE;
import android.os.Bundle;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;
import org.json.JSONObject;

/* loaded from: classes13.dex */
public class BaseApiResponse {
    public final int api;
    public Bundle dataTip;
    public int error;
    public String errorMsg;
    public List<C0VTE> headers;
    public String logId;
    public int mDetailErrorCode;
    public String mDetailErrorMsg;
    public C0V2F mErrorCodeTask;
    public String mRequestUrl;
    public List<Integer> rawErrorCodeList;
    public JSONObject result;
    public String secondaryDecisionConf;
    public boolean success;
    public String url;

    public boolean isBindExist() {
        int i = this.error;
        if (i != 1030 && i != 1041) {
            return false;
        }
        return true;
    }

    public boolean needCaptcha() {
        int i = this.error;
        if (i > 1100 && i < 1199) {
            return true;
        }
        return false;
    }

    public boolean needSecureCaptcha() {
        int i = this.error;
        if (i != 1104 && i != 1105) {
            return false;
        }
        return true;
    }

    public boolean needPicCaptcha() {
        int i = this.error;
        if (i != 1101 && i != 1102 && i != 1103) {
            return false;
        }
        return true;
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("BaseApiResponse{logId='");
        sb.append(this.logId);
        sb.append('\'');
        sb.append(", secondaryDecisionConf='");
        sb.append(this.secondaryDecisionConf);
        sb.append('\'');
        sb.append(", success=");
        sb.append(this.success);
        sb.append(", mRequestUrl='");
        sb.append(this.mRequestUrl);
        sb.append('\'');
        sb.append(", dataTip=");
        sb.append(this.dataTip);
        sb.append(", error=");
        sb.append(this.error);
        sb.append(", mDetailErrorCode=");
        sb.append(this.mDetailErrorCode);
        sb.append(", errorMsg='");
        sb.append(this.errorMsg);
        sb.append('\'');
        sb.append(", mDetailErrorMsg='");
        sb.append(this.mDetailErrorMsg);
        sb.append('\'');
        sb.append(", url='");
        sb.append(this.url);
        sb.append('\'');
        sb.append(", headers=");
        sb.append(this.headers);
        sb.append(", result=");
        sb.append(this.result);
        sb.append(", api=");
        sb.append(this.api);
        sb.append(", mErrorCodeTask=");
        sb.append(this.mErrorCodeTask);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public void copyFromBase(BaseApiResponse baseApiResponse) {
        this.logId = baseApiResponse.logId;
        this.secondaryDecisionConf = baseApiResponse.secondaryDecisionConf;
        this.mRequestUrl = baseApiResponse.mRequestUrl;
        this.dataTip = baseApiResponse.dataTip;
        this.error = baseApiResponse.error;
        this.mDetailErrorCode = baseApiResponse.mDetailErrorCode;
        this.errorMsg = baseApiResponse.errorMsg;
        this.mDetailErrorMsg = baseApiResponse.mDetailErrorMsg;
        this.url = baseApiResponse.url;
        this.headers = baseApiResponse.headers;
        this.result = baseApiResponse.result;
    }

    public BaseApiResponse(boolean z, int i) {
        this.success = z;
        this.api = i;
    }
}
