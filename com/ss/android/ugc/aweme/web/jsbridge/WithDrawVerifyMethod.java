package com.ss.android.ugc.aweme.web.jsbridge;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import com.bytedance.ies.web.jsbridge.IJavaMethod;
import com.bytedance.ies.web.jsbridge.JsMsg;
import com.ss.android.sdk.webview.DMTJsBridge;
import com.ss.android.ugc.aweme.live.LiveOuterService;
import io.reactivex.functions.Consumer;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes13.dex */
public class WithDrawVerifyMethod implements IJavaMethod {
    public DMTJsBridge dmtJsBridge;
    public WeakReference<Context> weakReference;

    public Activity contextToActivity(Context context) {
        if (context == null) {
            return null;
        }
        if (context instanceof Activity) {
            return (Activity) context;
        }
        if (!(context instanceof ContextWrapper)) {
            return null;
        }
        return contextToActivity(((ContextWrapper) context).getBaseContext());
    }

    public WithDrawVerifyMethod(WeakReference<Context> weakReference, DMTJsBridge dMTJsBridge) {
        this.dmtJsBridge = dMTJsBridge;
        this.weakReference = weakReference;
    }

    @Override // com.bytedance.ies.web.jsbridge.IJavaMethod
    public void call(JsMsg jsMsg, JSONObject jSONObject) throws JSONException {
        String strOptString;
        jsMsg.needCallback = false;
        final String str = jsMsg.callback_id;
        ArrayList arrayList = new ArrayList();
        JSONObject jSONObject2 = jsMsg.params;
        if (jSONObject2 != null) {
            strOptString = jSONObject2.optString("tag");
            JSONArray jSONArrayOptJSONArray = jsMsg.params.optJSONArray("type");
            for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                arrayList.add(jSONArrayOptJSONArray.optString(i));
            }
        } else {
            strOptString = "";
        }
        final JSONObject jSONObject3 = new JSONObject();
        jSONObject3.put("code", 0);
        Activity activityContextToActivity = contextToActivity(this.weakReference.get());
        if (activityContextToActivity == null) {
            this.dmtJsBridge.invokeJsCallback(str, jSONObject3);
        } else {
            LiveOuterService.LLLLLLIL().getLive().verifyWithDrawCertification(activityContextToActivity, strOptString, arrayList).subscribe(new Consumer<Map<String, Boolean>>() { // from class: X.01kU
                @Override // io.reactivex.functions.Consumer
                public final void accept(Map<String, Boolean> map) throws JSONException {
                    Map<String, Boolean> map2 = map;
                    if (map2 == null) {
                        this.c.dmtJsBridge.invokeJsCallback(str, jSONObject3);
                        return;
                    }
                    jSONObject3.put("code", 1);
                    JSONObject jSONObject4 = new JSONObject();
                    for (Map.Entry<String, Boolean> entry : map2.entrySet()) {
                        jSONObject4.put(entry.getKey(), entry.getValue());
                    }
                    jSONObject3.put("result", jSONObject4);
                    this.c.dmtJsBridge.invokeJsCallback(str, jSONObject3);
                }
            }, new Consumer<Throwable>() { // from class: X.01kV
                @Override // io.reactivex.functions.Consumer
                public final void accept(Throwable th) throws JSONException {
                    this.c.dmtJsBridge.invokeJsCallback(str, jSONObject3);
                }
            });
        }
    }
}
