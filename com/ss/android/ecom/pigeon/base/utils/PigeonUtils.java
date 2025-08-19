package com.ss.android.ecom.pigeon.base.utils;

import com.byted.mgl.merge.local.BuildConfig;
import com.ss.android.ecom.pigeon.message.model.IMessageModel;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes19.dex */
public final class PigeonUtils {
    public static final PigeonUtils INSTANCE = new PigeonUtils();

    public static Map LIZ(long j, String clientMsgId) {
        Intrinsics.checkNotNullParameter(clientMsgId, "clientMsgId");
        HashMap map = new HashMap();
        map.put("src", "android");
        if (j > 0) {
            map.put("receiver_id", String.valueOf(j));
        }
        map.put("eccs_tech_stack", "android_native");
        return map;
    }

    public static int LIZIZ(IMessageModel iMessageModel, Map map) {
        Map map2;
        if (map != null && iMessageModel != null && (map2 = (Map) map.get(String.valueOf(iMessageModel.getServerMessageId()))) != null && !Intrinsics.areEqual(map2.get("is_recalled"), "true") && Intrinsics.areEqual(iMessageModel.getOriginalExtValue("is_recalled"), "true")) {
            return BuildConfig.VERSION_CODE;
        }
        return 0;
    }

    public static void LIZJ(Map map, JSONObject jSONObject) throws JSONException {
        Intrinsics.checkNotNullParameter(jSONObject, "<this>");
        if (map != null) {
            for (Map.Entry entry : map.entrySet()) {
                jSONObject.put((String) entry.getKey(), entry.getValue());
            }
        }
    }

    public final JSONObject putAll(JSONObject jSONObject, JSONObject jsonObject) throws JSONException {
        Intrinsics.checkNotNullParameter(jSONObject, "<this>");
        Intrinsics.checkNotNullParameter(jsonObject, "jsonObject");
        Iterator<String> itKeys = jsonObject.keys();
        Intrinsics.checkNotNullExpressionValue(itKeys, "jsonObject.keys()");
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            jSONObject.put(next, jsonObject.get(next));
        }
        return jSONObject;
    }
}
