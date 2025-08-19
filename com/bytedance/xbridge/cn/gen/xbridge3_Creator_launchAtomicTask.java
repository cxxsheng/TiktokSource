package com.bytedance.xbridge.cn.gen;

import X.AbstractC1497120ox9;
import com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext;
import com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseResultModel;
import com.bytedance.sdk.xbridge.cn.registry.core.utils.XBridgeKTXKt;
import com.ss.android.ugc.aweme.basic.experiment.manage.GrouponContainerSaasExperiment;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;

/* loaded from: classes26.dex */
public class xbridge3_Creator_launchAtomicTask {
    public static IDLXBridgeMethod create() {
        return new AbstractC1497120ox9() { // from class: X.0oxD
            @Override // com.bytedance.sdk.xbridge.cn.registry.core.bridgeInterfaces.XCoreIDLBridgeMethod
            public final void handle(IBDXBridgeContext bridgeContext, XBaseParamModel xBaseParamModel, CompletionBlock callback) {
                InterfaceC1497140oxB params = (InterfaceC1497140oxB) xBaseParamModel;
                Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                if (GrouponContainerSaasExperiment.LIZ()) {
                    new AbstractC1497120ox9() { // from class: X.0oxC
                        /* JADX WARN: Removed duplicated region for block: B:13:0x0056  */
                        @Override // com.bytedance.sdk.xbridge.cn.registry.core.bridgeInterfaces.XCoreIDLBridgeMethod
                        /* renamed from: LIZ, reason: merged with bridge method [inline-methods] */
                        /*
                            Code decompiled incorrectly, please refer to instructions dump.
                            To view partially-correct add '--show-bad-code' argument
                        */
                        public final void handle(com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext r11, X.InterfaceC1497140oxB r12, com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock<X.InterfaceC1497110ox8> r13) {
                            /*
                                r10 = this;
                                java.lang.String r0 = "bridgeContext"
                                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r11, r0)
                                java.lang.String r0 = "params"
                                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r12, r0)
                                java.lang.String r0 = "callback"
                                r4 = r13
                                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0)
                                java.lang.String r0 = r12.getEnterFrom()
                                r7 = 0
                                if (r0 == 0) goto L4c
                                java.lang.Class<X.0cBg> r0 = X.InterfaceC1006410cBg.class
                                java.lang.Object r0 = X.C1014820cPF.LIZ(r0)
                                X.0cBg r0 = (X.InterfaceC1006410cBg) r0
                                r3 = 1
                                if (r0 == 0) goto L56
                                r12.getEnterFrom()
                                r12.getTaskConfig()
                                boolean r0 = r0.LJ()
                                if (r0 != r3) goto L56
                                java.lang.Class<X.0ox8> r0 = X.InterfaceC1497110ox8.class
                                kotlin.reflect.KClass r0 = kotlin.jvm.internal.Reflection.getOrCreateKotlinClass(r0)
                                com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseModel r2 = com.bytedance.sdk.xbridge.cn.registry.core.utils.XBridgeKTXKt.createXModel(r0)
                                r1 = r2
                                X.0ox8 r1 = (X.InterfaceC1497110ox8) r1
                                java.lang.Integer r0 = java.lang.Integer.valueOf(r3)
                                r1.setCode(r0)
                                com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseResultModel r2 = (com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseResultModel) r2
                                r0 = 2
                                com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock.DefaultImpls.onSuccess$default(r4, r2, r7, r0, r7)
                            L48:
                                kotlin.Unit r0 = kotlin.Unit.INSTANCE
                                if (r0 != 0) goto L55
                            L4c:
                                r5 = 0
                                java.lang.String r6 = "enter_from is null"
                                r7 = 0
                                r8 = 4
                                r9 = r7
                                com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock.DefaultImpls.onFailure$default(r4, r5, r6, r7, r8, r9)
                            L55:
                                return
                            L56:
                                r5 = 0
                                java.lang.String r6 = "atomicTaskManager is null"
                                r8 = 4
                                r9 = r7
                                com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock.DefaultImpls.onFailure$default(r4, r5, r6, r7, r8, r9)
                                goto L48
                            */
                            throw new UnsupportedOperationException("Method not decompiled: X.C1497150oxC.handle(com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext, X.0oxB, com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock):void");
                        }
                    }.handle(bridgeContext, params, callback);
                    return;
                }
                String enterFrom = params.getEnterFrom();
                if (enterFrom != null) {
                    C979050bTY c979050bTYLIZ = C979170bTk.LIZ(enterFrom);
                    if (c979050bTYLIZ != null) {
                        c979050bTYLIZ.bl1(params.getTaskConfig());
                        XBaseModel xBaseModelCreateXModel = XBridgeKTXKt.createXModel((KClass<XBaseModel>) Reflection.getOrCreateKotlinClass(InterfaceC1497110ox8.class));
                        ((InterfaceC1497110ox8) xBaseModelCreateXModel).setCode(1);
                        CompletionBlock.DefaultImpls.onSuccess$default(callback, (XBaseResultModel) xBaseModelCreateXModel, null, 2, null);
                        return;
                    }
                    CompletionBlock.DefaultImpls.onFailure$default(callback, 0, "atomicTaskManager is null", null, 4, null);
                    return;
                }
                CompletionBlock.DefaultImpls.onFailure$default(callback, 0, "enter_from is null", null, 4, null);
            }
        };
    }
}
