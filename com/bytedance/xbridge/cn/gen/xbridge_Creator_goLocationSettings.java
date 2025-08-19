package com.bytedance.xbridge.cn.gen;

import android.app.Activity;
import com.bytedance.ies.xbridge.XBridgeMethod;
import com.bytedance.ies.xbridge.XBridgePlatformType;
import com.bytedance.ies.xbridge.XCollectionsKt;
import com.bytedance.ies.xbridge.XReadableMap;
import com.bytedance.ies.xbridge.bridgeInterfaces.XCoreBridgeMethod;
import com.ss.android.ugc.aweme.service.RelationService;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.aweme.utils.FactoryPermissionUtils;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes19.dex */
public class xbridge_Creator_goLocationSettings {
    public static XBridgeMethod create() {
        return new XCoreBridgeMethod() { // from class: X.0fu9
            public final String a = "goLocationSettings";

            @Override // com.bytedance.ies.xbridge.bridgeInterfaces.XCoreBridgeMethod, com.bytedance.ies.xbridge.XBridgeMethod
            public final XBridgeMethod.Access getAccess() {
                return XBridgeMethod.Access.PRIVATE;
            }

            @Override // com.bytedance.ies.xbridge.XBridgeMethod
            public final String getName() {
                return this.a;
            }

            @Override // com.bytedance.ies.xbridge.XBridgeMethod
            public final void handle(XReadableMap params, XBridgeMethod.Callback callback, XBridgePlatformType type) {
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                Intrinsics.checkNotNullParameter(type, "type");
                C1149240fu3.LIZIZ(params, this.a);
                Activity topActivity = ActivityStack.getTopActivity();
                if (topActivity == null) {
                    C1149240fu3.LJ(this.a, "no valid activity");
                    XCoreBridgeMethod.onFailure$default(this, callback, 0, "no valid activity", null, 8, null);
                    return;
                }
                String strOptString = XCollectionsKt.optString(params, "type", "");
                if (Intrinsics.areEqual(strOptString, "permission")) {
                    FactoryPermissionUtils.openSettingActivity(topActivity);
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    C1149240fu3.LIZLLL(this.a, null, linkedHashMap);
                    onSuccess(callback, linkedHashMap, "");
                    return;
                }
                if (Intrinsics.areEqual(strOptString, "gps")) {
                    RelationService.INSTANCE.f2fService().f2fService();
                    C1381840lxD.LIZ.LJ(topActivity);
                    LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                    C1149240fu3.LIZLLL(this.a, null, linkedHashMap2);
                    onSuccess(callback, linkedHashMap2, "");
                    return;
                }
                C1149240fu3.LJ(this.a, "undefine page type");
                XCoreBridgeMethod.onFailure$default(this, callback, 0, "undefine page type", null, 8, null);
            }
        };
    }
}
