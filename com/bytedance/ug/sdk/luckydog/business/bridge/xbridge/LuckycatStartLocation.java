package com.bytedance.ug.sdk.luckydog.business.bridge.xbridge;

import X.C1146870fqE;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.xbridge.XBridgePlatformType;
import com.bytedance.ies.xbridge.XCollectionsKt;
import com.bytedance.ies.xbridge.XReadableMap;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ug.sdk.luckydog.api.callback.ILocationCallback;
import com.bytedance.ug.sdk.luckydog.api.depend.ILuckyDogShakeConfig;
import com.bytedance.ug.sdk.luckydog.api.jsb.BaseLuckyDogXBridgeMethod;
import com.bytedance.ug.sdk.luckydog.api.jsb.LuckyDogXBridgeCallbackProxy;
import com.bytedance.ug.sdk.luckydog.api.log.LuckyDogLogger;
import com.bytedance.ug.sdk.luckydog.base.manager.LuckyDogSDKConfigManager;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS323S0000000_25;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import org.json.JSONObject;

/* loaded from: classes19.dex */
public final class LuckycatStartLocation extends BaseLuckyDogXBridgeMethod {
    public static final /* synthetic */ KProperty[] c;
    public final Lazy a = LazyKt__LazyJVMKt.lazy(AFLambdaS323S0000000_25.get$arr$(134));
    public final String b = "luckycatStartLocation";

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(LuckycatStartLocation.class), "mGson", "getMGson()Lcom/google/gson/Gson;");
        Reflection.property1(propertyReference1Impl);
        c = new KProperty[]{propertyReference1Impl};
    }

    @Override // com.bytedance.ies.xbridge.XBridgeMethod
    public final String getName() {
        return this.b;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v5, types: [X.0g0m] */
    @Override // com.bytedance.ug.sdk.luckydog.api.jsb.BaseLuckyDogXBridgeMethod
    public final void handle(XReadableMap xReadableMap, final LuckyDogXBridgeCallbackProxy luckyDogXBridgeCallbackProxy, XBridgePlatformType xBridgePlatformType) {
        LuckyDogLogger.i("LuckyXBridge", "luckycatStartLocation on call");
        JSONObject jSONObject = null;
        final String strOptString = XCollectionsKt.optString(xReadableMap, "business_id", "");
        final long jCurrentTimeMillis = System.currentTimeMillis();
        String strOptString2 = XCollectionsKt.optString(xReadableMap, "extra_params", "");
        try {
            if (strOptString2.length() > 0) {
                jSONObject = new JSONObject(strOptString2);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.ug.sd.luc.bu.br.xb.luc37", "h", "java/lang/Exception", ProfileManager.VERSION);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("luckycatStartLocation parse extraParams error:");
            sb.append(e.getMessage());
            LuckyDogLogger.e("LuckyXBridge", StringBuilderCache.release(sb));
        }
        LuckyDogSDKConfigManager luckyDogSDKConfigManager = C1146870fqE.LIZ;
        ?? r1 = new ILocationCallback() { // from class: X.0g0m
            @Override // com.bytedance.ug.sdk.luckydog.api.callback.ILocationCallback
            public final void onSuccess() {
                C1153300g0b.onShakeEvent(strOptString, "success", System.currentTimeMillis() - jCurrentTimeMillis);
                luckyDogXBridgeCallbackProxy.invoke(1, new JSONObject(), "success");
            }

            @Override // com.bytedance.ug.sdk.luckydog.api.callback.ILocationCallback
            public final void onFail(String str, String str2) {
                C1153300g0b.onShakeEvent(strOptString, "fail", System.currentTimeMillis() - jCurrentTimeMillis);
                LuckyDogXBridgeCallbackProxy luckyDogXBridgeCallbackProxy2 = luckyDogXBridgeCallbackProxy;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("");
                sb2.append(str2);
                luckyDogXBridgeCallbackProxy2.invoke(0, new JSONObject(), StringBuilderCache.release(sb2));
            }
        };
        ILuckyDogShakeConfig iLuckyDogShakeConfig = luckyDogSDKConfigManager.LIZIZ;
        if (iLuckyDogShakeConfig != 0) {
            iLuckyDogShakeConfig.LIZ(strOptString, jSONObject, r1);
        }
    }
}
