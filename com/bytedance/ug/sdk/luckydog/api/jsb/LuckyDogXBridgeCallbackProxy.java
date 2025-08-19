package com.bytedance.ug.sdk.luckydog.api.jsb;

import android.text.TextUtils;
import com.bytedance.ies.xbridge.XBridgeMethod;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.ug.sdk.luckydog.api.log.LuckyDogLogger;
import com.bytedance.ug.sdk.luckydog.api.manager.LuckyDogApiConfigManager;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes19.dex */
public final class LuckyDogXBridgeCallbackProxy implements XBridgeMethod.Callback {
    public final XBridgeMethod.Callback LIZ;

    public LuckyDogXBridgeCallbackProxy(XBridgeMethod.Callback callback) {
        this.LIZ = callback;
    }

    @Override // com.bytedance.ies.xbridge.XBridgeMethod.Callback
    public final void invoke(Map<String, Object> map) {
        String key;
        if (LuckyDogApiConfigManager.INSTANCE.isDebug()) {
            for (Map.Entry<String, Object> entry : map.entrySet()) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("key: ");
                Object value = null;
                if (entry != null) {
                    key = entry.getKey();
                } else {
                    key = null;
                }
                sb.append(key);
                sb.append(" value : ");
                if (entry != null) {
                    value = entry.getValue();
                }
                sb.append(value);
                LuckyDogLogger.d("LuckycatXBridge", StringBuilderCache.release(sb));
            }
        }
        this.LIZ.invoke(map);
    }

    public final void invoke(int i, JSONObject jSONObject, String str) {
        Object objOpt;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Iterator<String> itKeys = jSONObject.keys();
        Intrinsics.checkExpressionValueIsNotNull(itKeys, "data.keys()");
        while (itKeys.hasNext()) {
            String it = itKeys.next();
            if (!TextUtils.isEmpty(it) && (objOpt = jSONObject.opt(it)) != null) {
                Intrinsics.checkExpressionValueIsNotNull(it, "it");
                linkedHashMap.put(it, objOpt);
            }
        }
        invoke(LuckyCatBaseXBridgeKt.LIZ(str, linkedHashMap));
    }
}
