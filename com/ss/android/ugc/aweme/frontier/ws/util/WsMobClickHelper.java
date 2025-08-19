package com.ss.android.ugc.aweme.frontier.ws.util;

import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class WsMobClickHelper {
    public static final WsMobClickHelper INSTANCE = new WsMobClickHelper();

    private final void merge(JSONObject jSONObject, JSONObject jSONObject2) throws JSONException {
        Iterator<String> itKeys;
        if (jSONObject2 != null && (itKeys = jSONObject2.keys()) != null) {
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                jSONObject.putOpt(next, jSONObject2.opt(next));
            }
        }
    }

    public final void reportAppLog(String serviceName, int i, JSONObject jSONObject, JSONObject jSONObject2, JSONObject jSONObject3) throws JSONException {
        Intrinsics.checkNotNullParameter(serviceName, "serviceName");
        JSONObject jSONObject4 = new JSONObject();
        jSONObject4.put("status_tea", i);
        WsMobClickHelper wsMobClickHelper = INSTANCE;
        wsMobClickHelper.merge(jSONObject4, jSONObject);
        wsMobClickHelper.merge(jSONObject4, jSONObject2);
        wsMobClickHelper.merge(jSONObject4, jSONObject3);
        TrackerAttributionWrapper.mobClickHelperOnEventV3(serviceName, jSONObject4, "com.ss.android.ugc.aweme.frontier.ws.util.WsMobClickHelper", "com.ss.android.ugc.aweme.frontier.ws.util.WsMobClickHelper", "reportAppLog", "(Ljava/lang/String;ILorg/json/JSONObject;Lorg/json/JSONObject;Lorg/json/JSONObject;)V", "0");
    }
}
