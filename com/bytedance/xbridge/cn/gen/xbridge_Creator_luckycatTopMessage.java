package com.bytedance.xbridge.cn.gen;

import android.content.Context;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.xbridge.XBridgeMethod;
import com.bytedance.ies.xbridge.XBridgePlatformType;
import com.bytedance.ies.xbridge.XReadableMap;
import com.bytedance.ies.xbridge.bridgeInterfaces.XCoreBridgeMethod;
import com.bytedance.ies.xbridge.model.context.XContextProviderFactory;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.ss.android.ugc.aweme.goldbooster.GoldBoosterDowngradeImpl;
import com.ss.android.ugc.aweme.goldbooster_api.IGoldBoosterService;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes5.dex */
public class xbridge_Creator_luckycatTopMessage {
    public static XBridgeMethod create() {
        return new XCoreBridgeMethod() { // from class: X.0Kxq
            @Override // com.bytedance.ies.xbridge.XBridgeMethod
            public final String getName() {
                return "luckycatTopMessage";
            }

            @Override // com.bytedance.ies.xbridge.bridgeInterfaces.XCoreBridgeMethod, com.bytedance.ies.xbridge.XBridgeMethod, com.bytedance.sdk.xbridge.cn.protocol.StatefulMethod
            public final void release() {
            }

            @Override // com.bytedance.ies.xbridge.bridgeInterfaces.XCoreBridgeMethod, com.bytedance.ies.xbridge.XBridgeMethod
            public final void setProviderFactory(XContextProviderFactory xContextProviderFactory) {
                setContextProviderFactory(xContextProviderFactory);
                if (xContextProviderFactory != null) {
                    xContextProviderFactory.provideInstance(Context.class);
                }
            }

            @Override // com.bytedance.ies.xbridge.XBridgeMethod
            public final void handle(XReadableMap params, XBridgeMethod.Callback callback, XBridgePlatformType type) {
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                Intrinsics.checkNotNullParameter(type, "type");
                try {
                    String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(new JSONObject(params.toMap()));
                    Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
                    C1142560fjH c1142560fjH = (C1142560fjH) new Gson().fromJson(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, C1142560fjH.class);
                    Intrinsics.checkNotNull(c1142560fjH);
                    IGoldBoosterService iGoldBoosterServiceLIZ = GoldBoosterDowngradeImpl.LIZ();
                    if (iGoldBoosterServiceLIZ != null) {
                        iGoldBoosterServiceLIZ.showStationLetterNotification(c1142560fjH);
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.js.xb.luc62", "h", "java/lang/Exception", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                    C639802Uv.LIZ(callback, 0, "fail", new JSONObject());
                }
                C639802Uv.LIZ(callback, 1, "success", new JSONObject());
            }
        };
    }
}
