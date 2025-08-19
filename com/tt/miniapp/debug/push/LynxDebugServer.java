package com.tt.miniapp.debug.push;

import android.content.Context;
import android.net.Uri;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.tt.miniapphost.AppbrandSupport;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class LynxDebugServer extends AbsPushDebugServer {
    public static final LynxDebugServer INSTANCE = new LynxDebugServer();

    @Override // com.tt.miniapp.debug.push.AbsPushDebugServer
    public boolean handleTmaTest(Context context, Uri uri) {
        String queryParameter;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(uri, "uri");
        if (!Intrinsics.areEqual("debugServer", uri.getQueryParameter("action")) || (queryParameter = uri.getQueryParameter("server")) == null || queryParameter.length() <= 0) {
            return false;
        }
        connect(context, queryParameter);
        return true;
    }

    @Override // com.tt.miniapp.debug.push.AbsPushDebugServer
    public void onReceiveMessage(Context context, String str) {
        String strOptString;
        Intrinsics.checkNotNullParameter(context, "context");
        try {
            JSONObject jSONObject = new JSONObject(str);
            String strOptString2 = jSONObject.optString("type");
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("body");
            if (Intrinsics.areEqual(strOptString2, "cmd")) {
                String strOptString3 = null;
                if (jSONObjectOptJSONObject == null) {
                    strOptString = null;
                } else {
                    strOptString = jSONObjectOptJSONObject.optString("cmd");
                }
                if (Intrinsics.areEqual("open", strOptString)) {
                    JSONObject jSONObjectOptJSONObject2 = jSONObjectOptJSONObject.optJSONObject("params");
                    if (jSONObjectOptJSONObject2 != null) {
                        strOptString3 = jSONObjectOptJSONObject2.optString("schema");
                    }
                    AppbrandSupport.inst().openAppbrand(strOptString3);
                }
            }
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.tt.m.deb.pus.lyn66", "orec1me", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }
}
