package com.bytedance.xbridge.cn.gen;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.xbridge.XBridgeMethod;
import com.bytedance.ies.xbridge.XBridgePlatformType;
import com.bytedance.ies.xbridge.XReadableMap;
import com.bytedance.ies.xbridge.bridgeInterfaces.XCoreBridgeMethod;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public class xbridge_Creator_campaign_isBaseMode {
    public static XBridgeMethod create() {
        return new XCoreBridgeMethod() { // from class: X.0KoZ
            public final String a = "campaign.isBaseMode";

            @Override // com.bytedance.ies.xbridge.bridgeInterfaces.XCoreBridgeMethod, com.bytedance.ies.xbridge.XBridgeMethod, com.bytedance.sdk.xbridge.cn.protocol.StatefulMethod
            public final void release() {
            }

            @Override // com.bytedance.ies.xbridge.XBridgeMethod
            public final String getName() {
                return this.a;
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // com.bytedance.ies.xbridge.XBridgeMethod
            public final void handle(XReadableMap params, XBridgeMethod.Callback callback, XBridgePlatformType type) {
                int iIsGuestMode;
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                Intrinsics.checkNotNullParameter(type, "type");
                C20710515uG.LIZ(this.a);
                try {
                    iIsGuestMode = ComplianceServiceProvider.businessService().isGuestMode();
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.cam2.bri.cam58", "h", "java/lang/Exception", ProfileManager.VERSION);
                    iIsGuestMode = 0;
                }
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                linkedHashMap.put("isBaseMode", Integer.valueOf(iIsGuestMode));
                XCoreBridgeMethod.onSuccess$default(this, callback, linkedHashMap, null, 4, null);
            }
        };
    }
}
