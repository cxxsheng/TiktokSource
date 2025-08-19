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
import java.util.LinkedHashMap;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes19.dex */
public class xbridge_Creator_applog_getBizCommonParam {
    public static XBridgeMethod create() {
        return new XCoreBridgeMethod() { // from class: X.0fyi
            public final String a = "applog.getBizCommonParam";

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
                String strOptString2 = XCollectionsKt.optString(params, "key", "");
                if (strOptString2.length() == 0) {
                    XCoreBridgeMethod.onFailure$default(this, callback, 0, "key cannot be empty!", null, 8, null);
                    return;
                }
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                try {
                    Object obj = AppLog.getCommonParams().LIZ(strOptString).get(strOptString2);
                    if (obj != null) {
                        linkedHashMap.put(strOptString2, obj);
                    }
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.app1.AppLogGetBizCommonParamBridge", "h", "java/lang/Throwable", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
                }
                XCoreBridgeMethod.onSuccess$default(this, callback, linkedHashMap, null, 4, null);
            }
        };
    }
}
