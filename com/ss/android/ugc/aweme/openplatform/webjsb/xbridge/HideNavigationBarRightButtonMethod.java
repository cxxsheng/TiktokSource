package com.ss.android.ugc.aweme.openplatform.webjsb.xbridge;

import defpackage.v;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS843S0100000_12;

/* loaded from: classes5.dex */
public final class HideNavigationBarRightButtonMethod extends v {
    public final Lazy d = LazyKt__LazyJVMKt.lazy(new ALambdaS843S0100000_12(this, 269));

    /* JADX WARN: Removed duplicated region for block: B:12:0x0039 A[PHI: r4
      0x0039: PHI (r4v1 com.bytedance.sdk.xbridge.cn.runtime.depend.IHostStyleUIDepend) = 
      (r4v0 com.bytedance.sdk.xbridge.cn.runtime.depend.IHostStyleUIDepend)
      (r4v2 com.bytedance.sdk.xbridge.cn.runtime.depend.IHostStyleUIDepend)
     binds: [B:11:0x0037, B:9:0x002e] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // com.bytedance.ies.xbridge.bridgeInterfaces.XCoreIDLBridgeMethod
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void handle(com.bytedance.ies.xbridge.model.idl.XBaseParamModel r12, com.bytedance.ies.xbridge.model.idl.CompletionBlock r13, com.bytedance.ies.xbridge.XBridgePlatformType r14) {
        /*
            r11 = this;
            java.lang.String r0 = "params"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r12, r0)
            java.lang.String r0 = "callback"
            r5 = r13
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
            java.lang.String r0 = "type"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r14, r0)
            kotlin.Lazy r0 = r11.d
            java.lang.Object r0 = r0.getValue()
            boolean r0 = r0 instanceof com.bytedance.ies.bullet.ui.common.AbsBulletContainerActivity
            if (r0 != 0) goto L24
            r6 = 0
            java.lang.String r7 = "is not bullet activity"
            r8 = 0
            r9 = 4
            r10 = r8
            com.bytedance.ies.xbridge.model.idl.CompletionBlock.DefaultImpls.onFailure$default(r5, r6, r7, r8, r9, r10)
            return
        L24:
            java.lang.Class<com.bytedance.sdk.xbridge.cn.runtime.depend.XBaseRuntime> r0 = com.bytedance.sdk.xbridge.cn.runtime.depend.XBaseRuntime.class
            java.lang.Object r0 = r11.provideContext(r0)
            if (r0 == 0) goto L30
            com.bytedance.sdk.xbridge.cn.runtime.depend.IHostStyleUIDepend r4 = com.bytedance.sdk.xbridge.cn.runtime.depend.XBaseRuntime.LJI
            if (r4 != 0) goto L39
        L30:
            com.bytedance.sdk.xbridge.cn.runtime.depend.XBaseRuntime r0 = com.bytedance.sdk.xbridge.cn.runtime.depend.XBaseRuntime.INSTANCE
            r0.getClass()
            com.bytedance.sdk.xbridge.cn.runtime.depend.IHostStyleUIDepend r4 = com.bytedance.sdk.xbridge.cn.runtime.depend.XBaseRuntime.LJI
            if (r4 == 0) goto L4c
        L39:
            kotlin.Lazy r0 = r11.d
            java.lang.Object r3 = r0.getValue()
            android.app.Activity r3 = (android.app.Activity) r3
            com.bytedance.sdk.xbridge.cn.runtime.depend.PageTitleBar r2 = new com.bytedance.sdk.xbridge.cn.runtime.depend.PageTitleBar
            r1 = 0
            java.lang.String r0 = "none"
            r2.<init>(r1, r1, r1, r0)
            r4.setPageNaviStyle(r1, r3, r2)
        L4c:
            java.lang.Class<X.0LIU> r0 = X.C0LIU.class
            com.bytedance.ies.xbridge.model.idl.XBaseModel r2 = com.bytedance.ies.xbridge.utils.XBridgeKTXKt.createXModel(r0)
            r1 = r2
            X.0LIU r1 = (X.C0LIU) r1
            r0 = 1
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            r1.setCode(r0)
            com.bytedance.ies.xbridge.model.idl.XBaseResultModel r2 = (com.bytedance.ies.xbridge.model.idl.XBaseResultModel) r2
            java.lang.String r0 = ""
            r5.onSuccess(r2, r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.openplatform.webjsb.xbridge.HideNavigationBarRightButtonMethod.handle(com.bytedance.ies.xbridge.model.idl.XBaseParamModel, com.bytedance.ies.xbridge.model.idl.CompletionBlock, com.bytedance.ies.xbridge.XBridgePlatformType):void");
    }
}
