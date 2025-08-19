package com.bytedance.xbridge.cn.gen;

import X.AbstractC1497620oxx;
import android.os.Build;
import com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod;

/* loaded from: classes26.dex */
public class xbridge3_Creator_x_getClipboardData {
    public static IDLXBridgeMethod create() {
        return new AbstractC1497620oxx() { // from class: X.0oxw
            @Override // com.bytedance.sdk.xbridge.cn.registry.core.bridgeInterfaces.XCoreIDLBridgeMethod, com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod
            public final boolean canRunInBackground() {
                if (Build.VERSION.SDK_INT < 26) {
                    return false;
                }
                return true;
            }

            {
                C1505900pBJ.LIZ(C1497610oxw.class, new C1505910pBK(InterfaceC1497640oxz.class, InterfaceC1497630oxy.class));
            }

            /* JADX WARN: Removed duplicated region for block: B:21:0x0055  */
            /* JADX WARN: Removed duplicated region for block: B:27:0x006a  */
            /* JADX WARN: Removed duplicated region for block: B:30:0x0076 A[Catch: Exception -> 0x0083, TryCatch #0 {Exception -> 0x0083, blocks: (B:3:0x0010, B:5:0x0016, B:7:0x0020, B:9:0x002a, B:11:0x0032, B:16:0x0041, B:18:0x0047, B:22:0x0057, B:24:0x005e, B:25:0x0062, B:28:0x006b, B:30:0x0076, B:31:0x007a), top: B:36:0x0010 }] */
            @Override // com.bytedance.sdk.xbridge.cn.registry.core.bridgeInterfaces.XCoreIDLBridgeMethod
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void handle(com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext r12, com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel r13, com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock r14) {
                /*
                    r11 = this;
                    java.lang.String r0 = "bridgeContext"
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r12, r0)
                    java.lang.String r0 = "params"
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r13, r0)
                    java.lang.String r0 = "callback"
                    r5 = r14
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
                    android.app.Activity r2 = r12.getOwnerActivity()     // Catch: java.lang.Exception -> L83
                    if (r2 != 0) goto L20
                    r6 = 0
                    java.lang.String r7 = "context is null"
                    r8 = 0
                    r9 = 4
                    r10 = r8
                    com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock.DefaultImpls.onFailure$default(r5, r6, r7, r8, r9, r10)     // Catch: java.lang.Exception -> L83
                    return
                L20:
                    com.bytedance.sdk.xbridge.cn.runtime.depend.XBaseRuntime r0 = com.bytedance.sdk.xbridge.cn.runtime.depend.XBaseRuntime.INSTANCE     // Catch: java.lang.Exception -> L83
                    r0.getClass()     // Catch: java.lang.Exception -> L83
                    com.bytedance.sdk.xbridge.cn.runtime.depend.IHostSystemActionDepend r1 = com.bytedance.sdk.xbridge.cn.runtime.depend.XBaseRuntime.LJIILLIIL     // Catch: java.lang.Exception -> L83
                    r4 = 0
                    if (r1 == 0) goto L3b
                    java.lang.String r0 = r11.a     // Catch: java.lang.Exception -> L83
                    android.content.ClipData r1 = r1.LIZLLL(r2, r12, r0)     // Catch: java.lang.Exception -> L83
                    if (r1 == 0) goto L3c
                    int r0 = r1.getItemCount()     // Catch: java.lang.Exception -> L83
                    java.lang.Integer r0 = java.lang.Integer.valueOf(r0)     // Catch: java.lang.Exception -> L83
                    goto L3d
                L3b:
                    r1 = r4
                L3c:
                    r0 = r4
                L3d:
                    java.lang.String r3 = "success"
                    if (r0 == 0) goto L52
                    int r0 = r0.intValue()     // Catch: java.lang.Exception -> L83
                    if (r0 != 0) goto L52
                    java.lang.Class<X.0oxy> r0 = X.InterfaceC1497630oxy.class
                    com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseModel r0 = com.bytedance.sdk.xbridge.cn.registry.core.utils.XBridgeKTXKt.createXModel(r0)     // Catch: java.lang.Exception -> L83
                    com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseResultModel r0 = (com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseResultModel) r0     // Catch: java.lang.Exception -> L83
                    r5.onSuccess(r0, r3)     // Catch: java.lang.Exception -> L83
                L52:
                    if (r1 == 0) goto L55
                    goto L57
                L55:
                    r2 = r4
                    goto L62
                L57:
                    r0 = 0
                    android.content.ClipData$Item r0 = r1.getItemAt(r0)     // Catch: java.lang.Exception -> L83
                    if (r0 == 0) goto L55
                    java.lang.CharSequence r2 = r0.getText()     // Catch: java.lang.Exception -> L83
                L62:
                    java.lang.String r0 = ""
                    boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r2)     // Catch: java.lang.Exception -> L83
                    if (r0 == 0) goto L6b
                    r2 = r4
                L6b:
                    java.lang.Class<X.0oxy> r0 = X.InterfaceC1497630oxy.class
                    com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseModel r1 = com.bytedance.sdk.xbridge.cn.registry.core.utils.XBridgeKTXKt.createXModel(r0)     // Catch: java.lang.Exception -> L83
                    r0 = r1
                    X.0oxy r0 = (X.InterfaceC1497630oxy) r0     // Catch: java.lang.Exception -> L83
                    if (r2 == 0) goto L7a
                    java.lang.String r4 = r2.toString()     // Catch: java.lang.Exception -> L83
                L7a:
                    r0.setText(r4)     // Catch: java.lang.Exception -> L83
                    com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseResultModel r1 = (com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseResultModel) r1     // Catch: java.lang.Exception -> L83
                    r5.onSuccess(r1, r3)     // Catch: java.lang.Exception -> L83
                    return
                L83:
                    r4 = move-exception
                    java.lang.String r3 = "c.b.sd.xb.cn.pas4.idl2.xge6"
                    java.lang.String r2 = "h"
                    java.lang.String r1 = "java/lang/Exception"
                    java.lang.String r0 = "1"
                    com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
                    r6 = 0
                    java.lang.String r0 = r4.getMessage()
                    java.lang.String r7 = java.lang.String.valueOf(r0)
                    r8 = 0
                    r9 = 4
                    r10 = r8
                    com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock.DefaultImpls.onFailure$default(r5, r6, r7, r8, r9, r10)
                    return
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C1497610oxw.handle(com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext, com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel, com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock):void");
            }
        };
    }
}
