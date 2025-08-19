package com.tt.miniapp.util;

import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.service.protocol.inner.InnerService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.tt.miniapphost.monitor.AppBrandMonitor;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class JsRuntimeErrorReporter {
    public int mCount;

    public static class Holder {
        public static JsRuntimeErrorReporter mInstance = new JsRuntimeErrorReporter();
    }

    public static JsRuntimeErrorReporter getInstance() {
        return Holder.mInstance;
    }

    public void report(BdpAppContext bdpAppContext, InnerService.JsRuntimeError jsRuntimeError) {
        int type;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("\nextend:");
        sb.append(jsRuntimeError.getExtend());
        BdpLogger.e("JsRuntimeErrorReporter", "js runtime error, \nerrorType:", jsRuntimeError.getErrorType(), "\nmessage:", jsRuntimeError.getMessage(), "\nstack:", jsRuntimeError.getStack(), StringBuilderCache.release(sb));
        if (bdpAppContext != null && bdpAppContext.getAppInfo() != null) {
            type = bdpAppContext.getAppInfo().getType();
        } else {
            type = -1;
        }
        int i = this.mCount;
        this.mCount = i + 1;
        if (i <= 0) {
            AppBrandMonitor.statusRate(bdpAppContext, null, null, "mp_js_runtime_error", type, jsRuntimeError.getOriginParam());
            AppBrandMonitor.flush();
        }
    }

    public void report(BdpAppContext bdpAppContext, String str, String str2) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("message", str);
            jSONObject.put("errorType", str2);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.tt.m.uti.jsr5", "r", "org/json/JSONException", ProfileManager.VERSION);
            BdpLogger.e("JsRuntimeErrorReporter", "", e);
        }
        report(bdpAppContext, new InnerService.JsRuntimeError(str, null, str2, null, 0, jSONObject));
    }
}
