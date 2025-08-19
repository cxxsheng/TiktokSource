package com.bytedance.ies.xbridge.route.base;

import X.C1498540ozR;
import X.InterfaceC1498530ozQ;
import com.bytedance.ies.xbridge.XBridgeMethod;
import com.bytedance.ies.xbridge.XBridgePlatformType;
import com.bytedance.ies.xbridge.XCollectionsKt;
import com.bytedance.ies.xbridge.XReadableMap;
import com.bytedance.ies.xbridge.bridgeInterfaces.XCoreBridgeMethod;
import com.bytedance.ies.xbridge.model.results.XDefaultResultModel;
import com.xiaomi.mipush.sdk.MiPushMessage;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes26.dex */
public abstract class AbsXOpenMethod extends XCoreBridgeMethod {
    public final String name = "x.open";
    public final XBridgeMethod.Access access = XBridgeMethod.Access.PROTECT;

    public abstract void handle(C1498540ozR c1498540ozR, InterfaceC1498530ozQ interfaceC1498530ozQ, XBridgePlatformType xBridgePlatformType);

    @Override // com.bytedance.ies.xbridge.bridgeInterfaces.XCoreBridgeMethod, com.bytedance.ies.xbridge.XBridgeMethod
    public XBridgeMethod.Access getAccess() {
        return this.access;
    }

    @Override // com.bytedance.ies.xbridge.XBridgeMethod
    public String getName() {
        return this.name;
    }

    @Override // com.bytedance.ies.xbridge.bridgeInterfaces.XCoreBridgeMethod, com.bytedance.ies.xbridge.XBridgeMethod
    public Class<C1498540ozR> provideParamModel() {
        return C1498540ozR.class;
    }

    @Override // com.bytedance.ies.xbridge.bridgeInterfaces.XCoreBridgeMethod, com.bytedance.ies.xbridge.XBridgeMethod
    public Class<XDefaultResultModel> provideResultModel() {
        return XDefaultResultModel.class;
    }

    @Override // com.bytedance.ies.xbridge.XBridgeMethod
    public void handle(XReadableMap params, final XBridgeMethod.Callback callback, XBridgePlatformType type) {
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(callback, "callback");
        Intrinsics.checkNotNullParameter(type, "type");
        String strOptString = XCollectionsKt.optString(params, "schema", "");
        if (strOptString.length() == 0) {
            XCoreBridgeMethod.onFailure$default(this, callback, -3, null, null, 12, null);
            return;
        }
        C1498540ozR c1498540ozR = new C1498540ozR();
        c1498540ozR.LIZ = strOptString;
        c1498540ozR.LIZIZ = XCollectionsKt.optBoolean(params, "replace", false);
        c1498540ozR.LIZJ = XCollectionsKt.optBoolean(params, "useSysBrowser", false);
        c1498540ozR.LIZLLL = XCollectionsKt.optMap(params, MiPushMessage.KEY_EXTRA, null);
        handle(c1498540ozR, new InterfaceC1498530ozQ() { // from class: X.0ozP
            @Override // X.InterfaceC1498530ozQ
            public final void onFailure() {
                XCoreBridgeMethod.onFailure$default(this.LIZ, callback, 0, "Context not provided in host", null, 8, null);
            }

            @Override // X.InterfaceC1498530ozQ
            public final void onSuccess(XDefaultResultModel result, String msg) {
                Intrinsics.checkNotNullParameter(result, "result");
                Intrinsics.checkNotNullParameter(msg, "msg");
                XDefaultResultModel.Companion.getClass();
                this.LIZ.onSuccess(callback, C0KZH.LIZ(result), msg);
            }
        }, type);
    }
}
