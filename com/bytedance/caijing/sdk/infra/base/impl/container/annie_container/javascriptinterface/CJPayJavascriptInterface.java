package com.bytedance.caijing.sdk.infra.base.impl.container.annie_container.javascriptinterface;

import android.net.Uri;
import android.text.TextUtils;
import android.webkit.JavascriptInterface;
import com.bytedance.caijing.sdk.infra.base.api.container.event.CJEvent;
import com.bytedance.caijing.sdk.infra.base.impl.container.event.CJContainerEventCenter;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlin.text.StringsKt__StringsJVMKt;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes26.dex */
public final class CJPayJavascriptInterface {
    public final String LIZ;

    public CJPayJavascriptInterface(String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        this.LIZ = url;
    }

    @JavascriptInterface
    public final void onCJEvent(String schema) throws JSONException {
        Boolean boolValueOf;
        Intrinsics.checkNotNullParameter(schema, "schema");
        if (StringsKt__StringsJVMKt.startsWith$default(schema, "cjevent://cj_DOMContentLoaded", false, 2, null)) {
            try {
                Uri uri = Uri.parse(schema);
                String host = uri.getHost();
                String queryParameter = uri.getQueryParameter("time");
                if (queryParameter != null && (boolValueOf = Boolean.valueOf(new Regex("\\d+").matches(queryParameter))) != null && boolValueOf.booleanValue() && TextUtils.equals("cj_DOMContentLoaded", host) && !TextUtils.isEmpty(queryParameter)) {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("url", this.LIZ);
                    jSONObject.put("event_name", "cj_DOMContentLoaded");
                    jSONObject.put("event_time", queryParameter);
                    CJContainerEventCenter.LIZ.publishEvent(new CJEvent("cjpay_webview_dom_event", jSONObject, System.currentTimeMillis()));
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.cai.sd.inf1.ba.im.con.ann10.jav4.cjp13", "ocje", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
    }
}
