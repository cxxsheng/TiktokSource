package com.bytedance.xbridge.cn.gen;

import com.bytedance.ies.xbridge.XBridgeMethod;
import com.bytedance.ies.xbridge.XBridgePlatformType;
import com.bytedance.ies.xbridge.XReadableMap;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.ug.sdk.luckydog.api.jsb.BaseLuckyDogXBridgeMethod;
import com.bytedance.ug.sdk.luckydog.api.jsb.LuckyDogXBridgeCallbackProxy;
import com.bytedance.ug.sdk.luckydog.api.log.LuckyDogLogger;
import com.bytedance.ug.sdk.luckydog.api.time.TimeManager;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes19.dex */
public class xbridge_Creator_luckycatGetCurrentTime {
    public static XBridgeMethod create() {
        return new BaseLuckyDogXBridgeMethod() { // from class: X.0g1E
            public final String a = "luckycatGetCurrentTime";

            @Override // com.bytedance.ies.xbridge.XBridgeMethod
            public final String getName() {
                return this.a;
            }

            @Override // com.bytedance.ug.sdk.luckydog.api.jsb.BaseLuckyDogXBridgeMethod
            public final void handle(XReadableMap xReadableMap, LuckyDogXBridgeCallbackProxy luckyDogXBridgeCallbackProxy, XBridgePlatformType xBridgePlatformType) throws JSONException {
                TimeManager timeManagerInst = TimeManager.inst();
                Intrinsics.checkExpressionValueIsNotNull(timeManagerInst, "TimeManager.inst()");
                long currentTimeStamp = timeManagerInst.getCurrentTimeStamp();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("luckycatGetCurrentTime on call. current ts = ");
                sb.append(currentTimeStamp);
                LuckyDogLogger.i("LuckyDogXBridge", StringBuilderCache.release(sb));
                if (currentTimeStamp <= 0) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("get server timestamp failed. ret = ");
                    sb2.append(currentTimeStamp);
                    luckyDogXBridgeCallbackProxy.invoke(0, new JSONObject(), StringBuilderCache.release(sb2));
                    return;
                }
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("ts", MathKt__MathJVMKt.roundToInt(currentTimeStamp / 1000.0d));
                luckyDogXBridgeCallbackProxy.invoke(1, jSONObject, "success");
            }
        };
    }
}
