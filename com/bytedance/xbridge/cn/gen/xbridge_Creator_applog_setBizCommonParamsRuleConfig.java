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
import kotlin.text.StringsKt__StringsJVMKt;

/* loaded from: classes19.dex */
public class xbridge_Creator_applog_setBizCommonParamsRuleConfig {
    public static XBridgeMethod create() {
        return new XCoreBridgeMethod() { // from class: X.0fyg
            public final String a = "applog.setBizCommonParamsRuleConfig";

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
                String strOptString2 = XCollectionsKt.optString(params, "rule", "");
                if (strOptString2.length() != 0 && StringsKt__StringsJVMKt.startsWith$default(strOptString2, "[", false, 2, null) && StringsKt__StringsJVMKt.endsWith$default(strOptString2, "]", false, 2, null)) {
                    try {
                        AppLog.getCommonParams().LIZ(strOptString).LIZIZ(strOptString2);
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.s.a.u.aw.app1.AppLogSetBizCommonParamsRuleConfigBridge", "h", "java/lang/Throwable", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
                    }
                    XCoreBridgeMethod.onSuccess$default(this, callback, new LinkedHashMap(), null, 4, null);
                    return;
                }
                XCoreBridgeMethod.onFailure$default(this, callback, 0, "rule must be array json string!", null, 8, null);
            }
        };
    }
}
