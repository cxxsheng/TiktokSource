package com.tt.frontendapiinterface;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.debug.DebugUtil;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.tt.miniapp.audio.background.BgAudioManagerClient;
import com.xiaomi.mipush.sdk.Constants;
import java.util.HashMap;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class ApiCallResult implements Parcelable {
    public static final Parcelable.Creator<ApiCallResult> CREATOR = new Parcelable.Creator<ApiCallResult>() { // from class: com.tt.frontendapiinterface.ApiCallResult.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public ApiCallResult[] newArray(int i) {
            return new ApiCallResult[i];
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public ApiCallResult createFromParcel(Parcel parcel) {
            return new ApiCallResult(parcel);
        }
    };
    public final String mResult;
    public final JSONObject mResultJson;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public JSONObject getJson() {
        return this.mResultJson;
    }

    public String toString() {
        return this.mResult;
    }

    public static class Builder {
        public final String mApiName;
        public int mErrorCode;
        public String mErrorType = "";
        public String mExtraInfo;
        public final boolean mIsFail;
        public JSONObject mResponseData;
        public final String mResult;

        public String toString() {
            BdpLogger.e("ApiCallResult", "Please avoid using Builder Of toString");
            return build().toString();
        }

        public ApiCallResult build() throws JSONException {
            JSONObject jSONObject = this.mResponseData;
            if (jSONObject == null) {
                jSONObject = new JSONObject();
            }
            try {
                jSONObject.put(BgAudioManagerClient.API_CALLBACK_ERRMSG, buildErrMsg(this.mApiName, this.mResult, this.mExtraInfo));
                int i = this.mErrorCode;
                if (i != 0) {
                    jSONObject.put("errorCode", i);
                    jSONObject.put("errorType", this.mErrorType);
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.tt.fro1.api16", "bu", "java/lang/Exception", ProfileManager.VERSION);
                BdpLogger.e("ApiCallResult", "build", e);
            }
            return new ApiCallResult(jSONObject, this.mIsFail);
        }

        private Builder errorCode(int i) {
            this.mErrorCode = i;
            return this;
        }

        private Builder errorType(String str) {
            this.mErrorType = str;
            return this;
        }

        public Builder extraInfo(String str) {
            this.mExtraInfo = str;
            return this;
        }

        public Builder responseData(JSONObject jSONObject) {
            this.mResponseData = jSONObject;
            return this;
        }

        public static Builder createCancel(String str) {
            return new Builder(str, "cancel");
        }

        public static Builder createFail(String str) {
            return new Builder(str, "fail");
        }

        public static Builder createOk(String str) {
            return new Builder(str, "ok");
        }

        public Builder extraInfo(Throwable th) {
            this.mExtraInfo = ApiCallResultHelper.generateThrowableExtraInfo(th);
            return this;
        }

        public Builder responseData(HashMap<String, Object> map) {
            this.mResponseData = ApiCallResultHelper.generateJsonObjectResponseData(map);
            return this;
        }

        public static Builder createOk(String str, JSONObject jSONObject) {
            Builder builder = new Builder(str, "ok");
            builder.responseData(jSONObject);
            return builder;
        }

        public Builder(String str, String str2) {
            boolean z;
            this.mApiName = str;
            this.mResult = str2;
            if (str2 == "fail") {
                z = true;
            } else {
                z = false;
            }
            this.mIsFail = z;
        }

        public Builder appendResponseData(String str, Object obj) throws JSONException {
            if (this.mResponseData == null) {
                this.mResponseData = new JSONObject();
            }
            try {
                this.mResponseData.put(str, obj);
                return this;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.tt.fro1.api16", "apres1d", "java/lang/Exception", ProfileManager.VERSION);
                BdpLogger.e("ApiCallResult", "append", e);
                return this;
            }
        }

        public static Builder createFail(String str, String str2, int i) {
            Builder builder = new Builder(str, "fail");
            builder.extraInfo(str2);
            builder.errorCode(i);
            return builder;
        }

        public static String buildErrMsg(String str, String str2, String str3) {
            if (TextUtils.isEmpty(str3)) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(str);
                sb.append(Constants.COLON_SEPARATOR);
                sb.append(str2);
                return StringBuilderCache.release(sb);
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(str);
            sb2.append(Constants.COLON_SEPARATOR);
            sb2.append(str2);
            sb2.append(" ");
            sb2.append(str3);
            return StringBuilderCache.release(sb2);
        }

        public static Builder createFail(String str, String str2, int i, String str3) {
            Builder builder = new Builder(str, "fail");
            builder.extraInfo(str2);
            builder.errorCode(i);
            builder.errorType(str3);
            return builder;
        }
    }

    public ApiCallResult(Parcel parcel) {
        JSONObject jSONObject;
        String string = parcel.readString();
        if (string == null) {
            DebugUtil.outputError("ApiCallResult", "Read to null Api Execution results");
            string = "";
        }
        try {
            jSONObject = new JSONObject(string);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.tt.fro1.api30", "<i", "org/json/JSONException", ProfileManager.VERSION);
            jSONObject = new JSONObject();
            DebugUtil.outputError("ApiCallResult", "Resolve from execution result to JsonObject Time anomaly result：", string, e);
        }
        this.mResult = string;
        this.mResultJson = jSONObject;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.mResult);
    }

    public ApiCallResult(JSONObject jSONObject, boolean z) {
        this.mResultJson = jSONObject;
        this.mResult = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
    }
}
