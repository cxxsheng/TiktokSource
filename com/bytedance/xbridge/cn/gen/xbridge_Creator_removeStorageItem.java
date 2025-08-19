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
import org.json.JSONObject;

/* loaded from: classes19.dex */
public class xbridge_Creator_removeStorageItem {
    public static XBridgeMethod create() {
        return new XCoreBridgeMethod() { // from class: X.0emV
            @Override // com.bytedance.ies.xbridge.XBridgeMethod
            public final String getName() {
                return "removeStorageItem";
            }

            @Override // com.bytedance.ies.xbridge.XBridgeMethod
            public final void handle(XReadableMap params, XBridgeMethod.Callback callback, XBridgePlatformType type) {
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                Intrinsics.checkNotNullParameter(type, "type");
                C1106130emW.LIZ.getClass();
                String strOptString = XCollectionsKt.optString(params, "key", "");
                if (strOptString == null) {
                    strOptString = "storage_key";
                }
                Keva repo = Keva.getRepo("crossPlatformStorageItem");
                Intrinsics.checkNotNullExpressionValue(repo, "getRepo(...)");
                repo.erase(strOptString);
                StringBuilder sb = StringBuilderCache.get();
                sb.append(strOptString);
                sb.append("_expired");
                repo.erase(StringBuilderCache.release(sb));
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                linkedHashMap.put("code", 1);
                linkedHashMap.put("msg", "success");
                linkedHashMap.put("data", new JSONObject());
                callback.invoke(linkedHashMap);
            }
        };
    }
}
