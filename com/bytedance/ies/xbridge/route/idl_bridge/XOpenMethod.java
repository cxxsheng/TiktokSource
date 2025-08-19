package com.bytedance.ies.xbridge.route.idl_bridge;

import X.AbstractC1498560ozT;
import X.InterfaceC1498570ozU;
import X.InterfaceC1498580ozV;
import com.bytedance.ies.xbridge.XBridgePlatformType;
import com.bytedance.ies.xbridge.base.runtime.depend.IHostRouterDepend;
import com.bytedance.ies.xbridge.base.runtime.depend.XBaseRuntime;
import com.bytedance.ies.xbridge.model.idl.CompletionBlock;
import com.bytedance.ies.xbridge.model.idl.XBaseParamModel;

/* loaded from: classes26.dex */
public final class XOpenMethod extends AbstractC1498560ozT {
    private final IHostRouterDepend getRouterDependInstance() {
        IHostRouterDepend iHostRouterDepend;
        XBaseRuntime xBaseRuntime = (XBaseRuntime) provideContext(XBaseRuntime.class);
        if (xBaseRuntime == null || (iHostRouterDepend = xBaseRuntime.LJI) == null) {
            XBaseRuntime instance = XBaseRuntime.Companion.getINSTANCE();
            if (instance != null) {
                return instance.LJI;
            }
            return null;
        }
        return iHostRouterDepend;
    }

    @Override // com.bytedance.ies.xbridge.bridgeInterfaces.XCoreIDLBridgeMethod
    public /* bridge */ /* synthetic */ void handle(XBaseParamModel xBaseParamModel, CompletionBlock completionBlock, XBridgePlatformType xBridgePlatformType) {
        handle((InterfaceC1498570ozU) xBaseParamModel, (CompletionBlock<InterfaceC1498580ozV>) completionBlock, xBridgePlatformType);
    }

    /* JADX WARN: Code restructure failed: missing block: B:33:0x00d6, code lost:
    
        if (r10 == false) goto L54;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void handle(X.InterfaceC1498570ozU r20, com.bytedance.ies.xbridge.model.idl.CompletionBlock<X.InterfaceC1498580ozV> r21, com.bytedance.ies.xbridge.XBridgePlatformType r22) {
        /*
            Method dump skipped, instructions count: 331
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.ies.xbridge.route.idl_bridge.XOpenMethod.handle(X.0ozU, com.bytedance.ies.xbridge.model.idl.CompletionBlock, com.bytedance.ies.xbridge.XBridgePlatformType):void");
    }
}
