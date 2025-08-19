package com.ss.android.cert.manager.utils.net;

import android.text.TextUtils;
import android.util.Pair;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.cert.manager.constants.ErrorConstant;
import com.xiaomi.mipush.sdk.MiPushMessage;
import org.json.JSONObject;

/* loaded from: classes43.dex */
public class CertResponse {
    public BCResponse bcResponse;
    public int detailErrorCode;
    public String detailErrorMsg;
    public int errorCode;
    public String errorMsg;
    public JSONObject jsonBody;
    public JSONObject jsonData;
    public String logId;
    public boolean success;

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CertResponse{bcResponse=");
        sb.append(this.bcResponse);
        sb.append(", success=");
        sb.append(this.success);
        sb.append(", errorCode=");
        sb.append(this.errorCode);
        sb.append(", errorMsg='");
        sb.append(this.errorMsg);
        sb.append('\'');
        sb.append(", detailErrorCode=");
        sb.append(this.detailErrorCode);
        sb.append(", detailErrorMsg='");
        sb.append(this.detailErrorMsg);
        sb.append('\'');
        sb.append(", logId='");
        sb.append(this.logId);
        sb.append('\'');
        sb.append(", jsonBody=");
        sb.append(this.jsonBody);
        sb.append(", jsonData=");
        sb.append(this.jsonData);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public CertResponse(boolean z) {
        this.errorMsg = "";
        this.success = z;
    }

    public CertResponse(CertResponse certResponse) {
        this.errorMsg = "";
        this.bcResponse = certResponse.bcResponse;
        this.success = certResponse.success;
        this.errorCode = certResponse.errorCode;
        this.errorMsg = certResponse.errorMsg;
        this.detailErrorCode = certResponse.detailErrorCode;
        this.detailErrorMsg = certResponse.detailErrorMsg;
        this.logId = certResponse.logId;
        this.jsonBody = certResponse.jsonBody;
        this.jsonData = certResponse.jsonData;
    }

    public CertResponse(Pair<Integer, String> pair) {
        this.errorMsg = "";
        if (pair == null) {
            this.errorCode = ((Integer) ErrorConstant.Client.ERROR_UNKNOWN.first).intValue();
            this.errorMsg = (String) ErrorConstant.Client.ERROR_UNKNOWN.second;
        } else {
            this.errorCode = ((Integer) pair.first).intValue();
            this.errorMsg = (String) pair.second;
        }
        this.detailErrorCode = this.errorCode;
        this.detailErrorMsg = this.errorMsg;
    }

    public CertResponse(BCResponse bCResponse) {
        this.errorMsg = "";
        this.bcResponse = bCResponse;
        if (bCResponse != null) {
            String body = bCResponse.getBody();
            try {
                if (!TextUtils.isEmpty(body)) {
                    JSONObject jSONObject = new JSONObject(body);
                    this.jsonBody = jSONObject;
                    this.errorCode = jSONObject.optInt("status_code");
                    this.errorMsg = this.jsonBody.optString(MiPushMessage.KEY_DESC);
                    this.jsonData = this.jsonBody.optJSONObject("data");
                    this.logId = this.jsonBody.optString("log_id");
                    if (this.errorCode == 0) {
                        this.success = true;
                    }
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.cer.man.ut.ne.CertResponse", "<i", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                this.errorCode = ((Integer) ErrorConstant.Client.ERROR_JSON_PARSING.first).intValue();
                this.errorMsg = (String) ErrorConstant.Client.ERROR_JSON_PARSING.second;
            }
        } else {
            this.errorCode = ((Integer) ErrorConstant.Client.ERROR_UNKNOWN.first).intValue();
            this.errorMsg = (String) ErrorConstant.Client.ERROR_UNKNOWN.second;
        }
        this.detailErrorCode = this.errorCode;
        this.detailErrorMsg = this.errorMsg;
    }

    public CertResponse(boolean z, JSONObject jSONObject) {
        this.errorMsg = "";
        this.success = z;
        this.jsonData = jSONObject;
    }

    public CertResponse(int i, String str) {
        this.errorMsg = "";
        this.errorCode = ((Integer) ErrorConstant.Client.ERROR_NETWORK_ERROR.first).intValue();
        this.errorMsg = (String) ErrorConstant.Client.ERROR_NETWORK_ERROR.second;
        this.detailErrorCode = i;
        this.detailErrorMsg = str;
    }
}
