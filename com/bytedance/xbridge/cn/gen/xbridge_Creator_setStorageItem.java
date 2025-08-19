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
public class xbridge_Creator_setStorageItem {
    public static XBridgeMethod create() {
        return new XCoreBridgeMethod() { // from class: X.0emU
            @Override // com.bytedance.ies.xbridge.XBridgeMethod
            public final String getName() {
                return "setStorageItem";
            }

            @Override // com.bytedance.ies.xbridge.XBridgeMethod
            public final void handle(XReadableMap params, XBridgeMethod.Callback callback, XBridgePlatformType type) {
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                Intrinsics.checkNotNullParameter(type, "type");
                C1106100emT.LIZ.getClass();
                String strOptString = XCollectionsKt.optString(params, "key", "");
                String strOptString2 = XCollectionsKt.optString(params, "value", "");
                int iOptInt = XCollectionsKt.optInt(params, "expired", 0);
                Keva repo = Keva.getRepo("crossPlatformStorageItem");
                Intrinsics.checkNotNullExpressionValue(repo, "getRepo(...)");
                repo.storeString(strOptString, strOptString2);
                StringBuilder sb = StringBuilderCache.get();
                sb.append(strOptString);
                sb.append("_expired");
                repo.storeInt(StringBuilderCache.release(sb), iOptInt);
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                linkedHashMap.put("code", 1);
                linkedHashMap.put("msg", "success");
                linkedHashMap.put("data", new JSONObject());
                callback.invoke(linkedHashMap);
            }
        };
    }
}
