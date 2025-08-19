package com.bytedance.xbridge.cn.gen;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.xbridge.XBridgeMethod;
import com.bytedance.ies.xbridge.XBridgePlatformType;
import com.bytedance.ies.xbridge.XCollectionsKt;
import com.bytedance.ies.xbridge.XReadableMap;
import com.bytedance.ies.xbridge.bridgeInterfaces.XCoreBridgeMethod;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.external.IEffectFetchService;
import com.ss.android.ugc.campaign.log.CampaignLogger;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes5.dex */
public class xbridge_Creator_campaign_preloadResource {
    public static XBridgeMethod create() {
        return new XCoreBridgeMethod() { // from class: X.0KTv
            public final String a = "campaign.preloadResource";
            public final String b = "campaign.preloadResource";

            @Override // com.bytedance.ies.xbridge.XBridgeMethod
            public final String getName() {
                return this.b;
            }

            /* JADX WARN: Not initialized variable reg: 6, insn: 0x00ae: INVOKE 
              (r6 I:com.bytedance.ies.xbridge.bridgeInterfaces.XCoreBridgeMethod)
              (r7 I:com.bytedance.ies.xbridge.XBridgeMethod$Callback)
              (r8 I:int)
              (r9 I:java.lang.String)
              (r10 I:java.util.Map)
              (r11 I:int)
              (r12 I:java.lang.Object)
             STATIC call: com.bytedance.ies.xbridge.bridgeInterfaces.XCoreBridgeMethod.onFailure$default(com.bytedance.ies.xbridge.bridgeInterfaces.XCoreBridgeMethod, com.bytedance.ies.xbridge.XBridgeMethod$Callback, int, java.lang.String, java.util.Map, int, java.lang.Object):void A[MD:(com.bytedance.ies.xbridge.bridgeInterfaces.XCoreBridgeMethod, com.bytedance.ies.xbridge.XBridgeMethod$Callback, int, java.lang.String, java.util.Map, int, java.lang.Object):void (m)] (LINE:50725038), block:B:19:0x008a */
            /* JADX WARN: Type inference failed for: r6v0, types: [X.0KTv, com.bytedance.ies.xbridge.bridgeInterfaces.XCoreBridgeMethod] */
            @Override // com.bytedance.ies.xbridge.XBridgeMethod
            public final void handle(XReadableMap params, XBridgeMethod.Callback callback, XBridgePlatformType type) {
                ?? OnFailure$default;
                IEffectFetchService effectFetchService;
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                Intrinsics.checkNotNullParameter(type, "type");
                try {
                    C20710515uG.LIZ(this.b);
                    IExternalService orNull = IExternalService.Companion.getOrNull();
                    Map<String, Object> map = null;
                    if (orNull != null && (effectFetchService = orNull.getEffectFetchService()) != null) {
                        int iOptInt = XCollectionsKt.optInt(params, "businessID", 0);
                        String strOptString = XCollectionsKt.optString(params, "businessKey", "");
                        XReadableMap xReadableMapOptMap = XCollectionsKt.optMap(params, "extraParameters", null);
                        if (xReadableMapOptMap != null) {
                            map = xReadableMapOptMap.toMap();
                        }
                        if (StringsKt__StringsKt.isBlank(strOptString)) {
                            XCoreBridgeMethod.onFailure$default(this, callback, -3, "param  is  null", null, 8, null);
                            CampaignLogger.INSTANCE.i(this.a, "param  is  null");
                            return;
                        } else {
                            effectFetchService.preloadSticker(iOptInt, strOptString, map);
                            onSuccess(callback, new LinkedHashMap(), "success");
                            CampaignLogger.INSTANCE.i(this.a, "success");
                            return;
                        }
                    }
                    XCoreBridgeMethod.onFailure$default(this, callback, 0, "getService null", null, 8, null);
                    CampaignLogger.INSTANCE.i(this.a, "getService null");
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.cam2.bri.cam39", "h", "java/lang/Throwable", ProfileManager.VERSION);
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("unknow error ");
                    sb.append(th.getMessage());
                    XCoreBridgeMethod.onFailure$default(OnFailure$default, callback, 0, StringBuilderCache.release(sb), null, 8, null);
                    CampaignLogger.INSTANCE.i(OnFailure$default.a, "unknow error ${t.message");
                }
            }
        };
    }
}
