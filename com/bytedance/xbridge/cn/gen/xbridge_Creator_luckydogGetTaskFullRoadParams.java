package com.bytedance.xbridge.cn.gen;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.xbridge.XBridgeMethod;
import com.bytedance.ies.xbridge.XBridgePlatformType;
import com.bytedance.ies.xbridge.XCollectionsKt;
import com.bytedance.ies.xbridge.XReadableMap;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ug.sdk.luckydog.api.jsb.BaseLuckyDogXBridgeMethod;
import com.bytedance.ug.sdk.luckydog.api.jsb.LuckyDogXBridgeCallbackProxy;
import com.bytedance.ug.sdk.luckydog.api.log.LuckyDogLogger;
import com.bytedance.ug.sdk.luckydog.api.util.SharePrefHelper;
import java.util.LinkedHashMap;

/* loaded from: classes37.dex */
public class xbridge_Creator_luckydogGetTaskFullRoadParams {
    public static XBridgeMethod create() {
        return new BaseLuckyDogXBridgeMethod() { // from class: X.153f
            public final String a = "luckydogGetTaskFullRoadParams";

            @Override // com.bytedance.ies.xbridge.bridgeInterfaces.XCoreBridgeMethod, com.bytedance.ies.xbridge.XBridgeMethod, com.bytedance.sdk.xbridge.cn.protocol.StatefulMethod
            public final void release() {
            }

            @Override // com.bytedance.ies.xbridge.XBridgeMethod
            public final String getName() {
                return this.a;
            }

            @Override // com.bytedance.ug.sdk.luckydog.api.jsb.BaseLuckyDogXBridgeMethod
            public final void handle(XReadableMap xReadableMap, LuckyDogXBridgeCallbackProxy luckyDogXBridgeCallbackProxy, XBridgePlatformType xBridgePlatformType) {
                boolean zOptBoolean = XCollectionsKt.optBoolean(xReadableMap, "is_begin_event", false);
                String strOptString = XCollectionsKt.optString(xReadableMap, "global_task_id", "");
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                try {
                    SharePrefHelper sharePrefHelper = C150M.LIZ;
                    C409280FuV c409280FuVLJ = C150M.LJ(strOptString, zOptBoolean);
                    if (c409280FuVLJ != null) {
                        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                        linkedHashMap2.putAll(c409280FuVLJ.LIZIZ());
                        linkedHashMap.put("full_road_params", linkedHashMap2);
                        C150M.LIZJ(strOptString, false);
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("前端成功获取全链路参数: ");
                        sb.append(c409280FuVLJ);
                        LuckyDogLogger.i("TaskFullPathManager", StringBuilderCache.release(sb));
                    }
                    onSuccess(luckyDogXBridgeCallbackProxy, linkedHashMap, "success");
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.ug.sd.luc.api.ta.xb.luc67", "h", "java/lang/Throwable", ProfileManager.VERSION);
                    LuckyDogLogger.e("LuckyTaskFullRoadXBridge", th.getLocalizedMessage());
                    onSuccess(luckyDogXBridgeCallbackProxy, linkedHashMap, "occur error");
                }
            }
        };
    }
}
