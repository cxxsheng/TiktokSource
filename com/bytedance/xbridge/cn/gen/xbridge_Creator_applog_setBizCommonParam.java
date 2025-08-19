package com.bytedance.xbridge.cn.gen;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.xbridge.XBridgeMethod;
import com.bytedance.ies.xbridge.XBridgePlatformType;
import com.bytedance.ies.xbridge.XCollectionsKt;
import com.bytedance.ies.xbridge.XReadableMap;
import com.bytedance.ies.xbridge.bridgeInterfaces.XCoreBridgeMethod;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.common.applog.AppLog;
import java.util.HashMap;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes19.dex */
public class xbridge_Creator_applog_setBizCommonParam {
    public static XBridgeMethod create() {
        return new XCoreBridgeMethod() { // from class: X.0fye
            public final String a = "applog.setBizCommonParam";

            @Override // com.bytedance.ies.xbridge.XBridgeMethod
            public final String getName() {
                return this.a;
            }

            @Override // com.bytedance.ies.xbridge.XBridgeMethod
            public final void handle(XReadableMap params, XBridgeMethod.Callback callback, XBridgePlatformType type) {
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                Intrinsics.checkNotNullParameter(type, "type");
                String strOptString = XCollectionsKt.optString(params, "biz", "");
                if (strOptString.length() == 0) {
                    XCoreBridgeMethod.onFailure$default(this, callback, 0, "biz cannot be empty!", null, 8, null);
                    return;
                }
                HashMap<String, Object> mapLIZ = C1150860fwf.LIZ(params, "params");
                if (mapLIZ != null && !mapLIZ.isEmpty()) {
                    InterfaceC1152120fyh interfaceC1152120fyhLIZ = AppLog.getCommonParams().LIZ(strOptString);
                    try {
                        for (String str : mapLIZ.keySet()) {
                            Intrinsics.checkNotNullExpressionValue(str, "next(...)");
                            String str2 = str;
                            Object obj = mapLIZ.get(str2);
                            if (obj != null) {
                                interfaceC1152120fyhLIZ.LIZ(str2, obj);
                            }
                        }
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.s.a.u.aw.app1.AppLogSetBizCommonParamBridge", "h", "java/lang/Throwable", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
                    }
                    XCoreBridgeMethod.onSuccess$default(this, callback, new LinkedHashMap(), null, 4, null);
                    return;
                }
                XCoreBridgeMethod.onFailure$default(this, callback, 0, "params cannot be empty!", null, 8, null);
            }
        };
    }
}
