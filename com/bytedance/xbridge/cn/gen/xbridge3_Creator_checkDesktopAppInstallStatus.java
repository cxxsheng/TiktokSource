package com.bytedance.xbridge.cn.gen;

import X.AbstractC1118920f79;
import com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod;

/* loaded from: classes19.dex */
public class xbridge3_Creator_checkDesktopAppInstallStatus {
    public static IDLXBridgeMethod create() {
        return new AbstractC1118920f79() { // from class: X.0f78
            /* JADX WARN: Removed duplicated region for block: B:21:0x007b  */
            /* JADX WARN: Removed duplicated region for block: B:9:0x0045  */
            @Override // com.bytedance.sdk.xbridge.cn.registry.core.bridgeInterfaces.XCoreIDLBridgeMethod
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void handle(com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext r6, com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel r7, com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock r8) {
                /*
                    r5 = this;
                    X.0f7C r7 = (X.InterfaceC1118950f7C) r7
                    java.lang.String r0 = "bridgeContext"
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
                    java.lang.String r0 = "params"
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
                    java.lang.String r0 = "callback"
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
                    java.util.LinkedHashMap r3 = new java.util.LinkedHashMap
                    r3.<init>()
                    java.util.List r0 = r7.getInstallNameList()
                    java.util.Iterator r4 = r0.iterator()
                L1e:
                    boolean r0 = r4.hasNext()
                    if (r0 == 0) goto L7d
                    java.lang.Object r0 = r4.next()
                    X.0f7D r0 = (X.InterfaceC1118960f7D) r0
                    java.lang.String r2 = r0.getInstallName()
                    java.lang.String r1 = r0.getType()
                    java.lang.String r0 = "mirco"
                    boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
                    if (r0 == 0) goto L4e
                    X.0HDu r0 = X.C442040HEx.LIZ
                    r0.getClass()
                    boolean r0 = X.C441750HDu.LIZ(r2)
                    if (r0 == 0) goto L7b
                L45:
                    r0 = 1
                L46:
                    java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
                    r3.put(r2, r0)
                    goto L1e
                L4e:
                    java.lang.String r0 = "shortcut"
                    boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
                    if (r0 == 0) goto L62
                    X.0HCe r0 = X.C442040HEx.LIZIZ
                    r0.getClass()
                    boolean r0 = X.C441330HCe.LIZ(r2)
                    if (r0 == 0) goto L7b
                    goto L45
                L62:
                    com.example.ug.explore.api.widget.AppWidgetKey r1 = X.C1117860f5R.LIZIZ(r2)
                    if (r1 == 0) goto L7b
                    com.example.ug.explore.api.widget.utils.AppWidgetUtils r0 = com.example.ug.explore.api.widget.utils.AppWidgetUtils.LIZ
                    r0.getClass()
                    com.example.ug.explore.api.widget.utils.InstallStatusUtil r0 = com.example.ug.explore.api.widget.utils.AppWidgetUtils.LIZIZ()
                    r0.getClass()
                    boolean r0 = com.example.ug.explore.api.widget.utils.InstallStatusUtil.LJIIIIZZ(r1)
                    if (r0 == 0) goto L7b
                    goto L45
                L7b:
                    r0 = 0
                    goto L46
                L7d:
                    java.lang.Class<X.0f7A> r0 = X.InterfaceC1118930f7A.class
                    com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseModel r2 = com.bytedance.sdk.xbridge.cn.registry.core.utils.XBridgeKTXKt.createXModel(r0)
                    r0 = r2
                    X.0f7A r0 = (X.InterfaceC1118930f7A) r0
                    r0.setInstallResult(r3)
                    com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseResultModel r2 = (com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseResultModel) r2
                    r1 = 2
                    r0 = 0
                    com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock.DefaultImpls.onSuccess$default(r8, r2, r0, r1, r0)
                    return
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C1118910f78.handle(com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext, com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel, com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock):void");
            }
        };
    }
}
