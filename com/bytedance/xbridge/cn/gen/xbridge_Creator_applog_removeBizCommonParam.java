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
public class xbridge_Creator_applog_removeBizCommonParam {
    public static XBridgeMethod create() {
        return new XCoreBridgeMethod() { // from class: X.0fyj
            public final String a = "applog.removeBizCommonParam";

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
                try {
                    AppLog.getCommonParams().LIZ(strOptString).remove(strOptString2);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.app1.AppLogRemoveBizCommonParamBridge", "h", "java/lang/Throwable", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
                }
                XCoreBridgeMethod.onSuccess$default(this, callback, new LinkedHashMap(), null, 4, null);
            }
        };
    }
}
