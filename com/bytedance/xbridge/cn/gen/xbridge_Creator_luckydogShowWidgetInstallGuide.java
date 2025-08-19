package com.bytedance.xbridge.cn.gen;

import com.bytedance.ies.xbridge.XBridgeMethod;
import com.bytedance.ies.xbridge.XBridgePlatformType;
import com.bytedance.ies.xbridge.XReadableMap;
import com.bytedance.ies.xbridge.utils.XReadableJSONUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.ug.sdk.luckydog.api.jsb.BaseLuckyDogXBridgeMethod;
import com.bytedance.ug.sdk.luckydog.api.jsb.LuckyCatBaseXBridgeKt;
import com.bytedance.ug.sdk.luckydog.api.jsb.LuckyDogXBridgeCallbackProxy;
import com.bytedance.ug.sdk.luckydog.api.log.LuckyDogALog;
import com.bytedance.ug.sdk.luckydog.api.manager.LuckyDogApiConfigManager;
import java.util.LinkedHashMap;
import org.json.JSONObject;

/* loaded from: classes19.dex */
public class xbridge_Creator_luckydogShowWidgetInstallGuide {
    public static XBridgeMethod create() {
        return new BaseLuckyDogXBridgeMethod() { // from class: X.0g0Y
            @Override // com.bytedance.ies.xbridge.XBridgeMethod
            public final String getName() {
                return "luckydogShowWidgetInstallGuide";
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r1v0, types: [X.0g0V] */
            @Override // com.bytedance.ug.sdk.luckydog.api.jsb.BaseLuckyDogXBridgeMethod
            public final void handle(XReadableMap xReadableMap, final LuckyDogXBridgeCallbackProxy luckyDogXBridgeCallbackProxy, XBridgePlatformType xBridgePlatformType) {
                JSONObject jSONObjectXReadableMapToJSONObject = XReadableJSONUtils.INSTANCE.xReadableMapToJSONObject(xReadableMap);
                if (LuckyDogApiConfigManager.INSTANCE.isDebug()) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("installGuideJson=");
                    sb.append(jSONObjectXReadableMapToJSONObject);
                    LuckyDogALog.i("luckydogShowWidgetInstallGuide", StringBuilderCache.release(sb));
                }
                ?? r1 = new InterfaceC1110000esl() { // from class: X.0g0V
                    @Override // X.InterfaceC1110000esl
                    public final void LIZ(boolean z) {
                        LuckyDogXBridgeCallbackProxy luckyDogXBridgeCallbackProxy2 = luckyDogXBridgeCallbackProxy;
                        LinkedHashMap linkedHashMap = new LinkedHashMap();
                        linkedHashMap.put("is_support_one_click_install", Boolean.TRUE);
                        linkedHashMap.put("is_install_success", Boolean.valueOf(z));
                        luckyDogXBridgeCallbackProxy2.getClass();
                        luckyDogXBridgeCallbackProxy2.invoke(LuckyCatBaseXBridgeKt.LIZ("success", linkedHashMap));
                    }
                };
                InterfaceC1153250g0W interfaceC1153250g0W = LuckyDogApiConfigManager.LJIILL;
                if (interfaceC1153250g0W != 0) {
                    interfaceC1153250g0W.LIZ(jSONObjectXReadableMapToJSONObject, r1);
                }
            }
        };
    }
}
