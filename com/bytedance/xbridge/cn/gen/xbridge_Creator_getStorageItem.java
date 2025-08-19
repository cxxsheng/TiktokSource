package com.bytedance.xbridge.cn.gen;

import com.bytedance.ies.xbridge.XBridgeMethod;
import com.bytedance.ies.xbridge.XBridgePlatformType;
import com.bytedance.ies.xbridge.XCollectionsKt;
import com.bytedance.ies.xbridge.XReadableMap;
import com.bytedance.ies.xbridge.bridgeInterfaces.XCoreBridgeMethod;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes19.dex */
public class xbridge_Creator_getStorageItem {
    public static XBridgeMethod create() {
        return new XCoreBridgeMethod() { // from class: X.0emQ
            @Override // com.bytedance.ies.xbridge.XBridgeMethod
            public final String getName() {
                return "getStorageItem";
            }

            @Override // com.bytedance.ies.xbridge.XBridgeMethod
            public final void handle(XReadableMap params, XBridgeMethod.Callback callback, XBridgePlatformType type) throws JSONException {
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                Intrinsics.checkNotNullParameter(type, "type");
                C1106080emR.LIZ.getClass();
                String strOptString = XCollectionsKt.optString(params, "key", "");
                Keva repo = Keva.getRepo("crossPlatformStorageItem");
                Intrinsics.checkNotNullExpressionValue(repo, "getRepo(...)");
                String string = repo.getString(strOptString, "0");
                StringBuilder sb = StringBuilderCache.get();
                sb.append(strOptString);
                sb.append("_expired");
                long j = repo.getLong(StringBuilderCache.release(sb), -1L);
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                linkedHashMap.put("code", 1);
                linkedHashMap.put("msg", "success");
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("storage_value", string);
                jSONObject.put("expired", j);
                linkedHashMap.put("data", jSONObject);
                callback.invoke(linkedHashMap);
            }
        };
    }
}
