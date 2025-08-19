package com.bytedance.ies.ugc.aweme.script.core.exception;

import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public class ScriptException extends Exception {
    public int errorCode;
    public String errorMsg;
    public String location;
    public boolean shouldReport;

    public int code() {
        return this.errorCode;
    }

    public String getLocation() {
        return this.location;
    }

    public boolean isShouldReport() {
        return this.shouldReport;
    }

    @Override // java.lang.Throwable
    public String getMessage() {
        if (!TextUtils.isEmpty(this.errorMsg)) {
            return this.errorMsg;
        }
        return super.getMessage();
    }

    public ScriptException(String str) {
        this.errorCode = -11000;
        this.location = "unknown";
        this.shouldReport = true;
        try {
            JSONObject jSONObject = new JSONObject(str);
            this.errorCode = jSONObject.optInt("code", this.errorCode);
            this.errorMsg = jSONObject.optString("message");
            this.location = jSONObject.optString("location");
            this.shouldReport = jSONObject.optInt("report", 1) != 0;
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.ie.u.aw.scr8.co.exc8.ScriptException", "<i", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            this.errorMsg = str;
        }
    }

    public ScriptException(int i, String str, Throwable th) {
        super(th);
        this.location = "unknown";
        this.shouldReport = true;
        this.errorMsg = str;
        this.errorCode = i;
    }

    public ScriptException(String str, Object obj, Exception exc) {
        super(exc);
        this.errorCode = -11000;
        this.location = "unknown";
        this.shouldReport = true;
        if (exc instanceof ScriptException) {
            ScriptException scriptException = (ScriptException) exc;
            this.errorCode = scriptException.errorCode;
            this.errorMsg = appendContextMessage(str, scriptException.errorMsg, obj, scriptException.location);
            this.location = scriptException.location;
            this.shouldReport = scriptException.shouldReport;
            return;
        }
        this.errorCode = -11000;
        this.errorMsg = appendContextMessage(str, exc.getMessage(), obj, "unknown");
    }

    private String appendContextMessage(String str, String str2, Object obj, String str3) {
        String string;
        StringBuffer stringBuffer = new StringBuffer("script:");
        stringBuffer.append(str);
        stringBuffer.append("code location:");
        stringBuffer.append(str3);
        stringBuffer.append(",errorMsg:");
        stringBuffer.append(str2);
        stringBuffer.append(",scriptContext");
        if (obj != null) {
            string = obj.toString();
        } else {
            string = null;
        }
        stringBuffer.append(string);
        return stringBuffer.toString();
    }
}
