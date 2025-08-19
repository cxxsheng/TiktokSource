package com.bytedance.xbridge.cn.gen;

import X.AbstractC1139000fdX;
import com.bytedance.ies.xbridge.IDLXBridgeMethod;

/* loaded from: classes19.dex */
public class xbridge2_Creator_luckycatSetPendantType {
    public static IDLXBridgeMethod create() {
        return new AbstractC1139000fdX() { // from class: X.0fdW
            /* JADX WARN: Removed duplicated region for block: B:22:0x008f  */
            @Override // com.bytedance.ies.xbridge.bridgeInterfaces.XCoreIDLBridgeMethod
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void handle(com.bytedance.ies.xbridge.model.idl.XBaseParamModel r14, com.bytedance.ies.xbridge.model.idl.CompletionBlock r15, com.bytedance.ies.xbridge.XBridgePlatformType r16) {
                /*
                    r13 = this;
                    X.0fdY r14 = (X.InterfaceC1139010fdY) r14
                    java.lang.String r0 = "params"
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r14, r0)
                    java.lang.String r0 = "callback"
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r15, r0)
                    java.lang.String r0 = "type"
                    r1 = r16
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r1, r0)
                    java.lang.Number r0 = r14.getPendantType()
                    int r8 = r0.intValue()
                    java.lang.String r11 = r14.getEnterFrom()
                    if (r11 != 0) goto L23
                    java.lang.String r11 = ""
                L23:
                    java.util.Map r6 = r14.getPendant()
                    java.lang.Number r3 = r14.getNextLoopDuration()
                    java.lang.Boolean r0 = r14.isBottomHomeTab()
                    if (r0 == 0) goto L39
                    boolean r12 = r0.booleanValue()
                L35:
                    r2 = 0
                    if (r6 == 0) goto L3b
                    goto L3d
                L39:
                    r12 = 0
                    goto L35
                L3b:
                    r1 = r2
                    goto L41
                L3d:
                    java.lang.String r1 = com.ss.android.ugc.aweme.utils.FormatExtensionKtKt.toJSONString(r6)     // Catch: java.lang.Throwable -> L4d
                L41:
                    java.lang.Class<X.0fTq> r0 = X.C1132990fTq.class
                    java.lang.Object r9 = com.ss.android.ugc.aweme.utils.GsonUtil.fromJson(r1, r0)     // Catch: java.lang.Throwable -> L4d
                    kotlin.Unit r0 = kotlin.Unit.INSTANCE     // Catch: java.lang.Throwable -> L50
                    kotlin.Result.m1866constructorimpl(r0)     // Catch: java.lang.Throwable -> L50
                    goto L63
                L4d:
                    r7 = move-exception
                    r9 = r2
                    goto L51
                L50:
                    r7 = move-exception
                L51:
                    java.lang.String r5 = "java/lang/Throwable"
                    java.lang.String r4 = "1"
                    java.lang.String r1 = "c.s.a.u.aw.js.br.luc64"
                    java.lang.String r0 = "h"
                    com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r7, r1, r0, r5, r4)
                    java.lang.Object r0 = kotlin.ResultKt.createFailure(r7)
                    kotlin.Result.m1866constructorimpl(r0)
                L63:
                    kotlin.Result.m1872isFailureimpl(r0)
                    java.lang.StringBuilder r1 = new java.lang.StringBuilder
                    java.lang.String r0 = "pendantType="
                    r1.<init>(r0)
                    r1.append(r8)
                    java.lang.String r0 = ", pendantParam="
                    r1.append(r0)
                    r1.append(r6)
                    java.lang.String r0 = ", nextLoopDuration="
                    r1.append(r0)
                    r1.append(r3)
                    java.lang.String r1 = r1.toString()
                    java.lang.String r0 = "luckycatSetPendantType"
                    com.ss.android.agilelogger.ALog.i(r0, r1)
                    com.ss.android.ugc.pendant.new_pendant_frame.factory.IPendantTypeService r7 = com.ss.android.ugc.pendant_base.impl.PendantTypeService.LJIIJ()
                    if (r7 == 0) goto L9e
                    X.0fTq r9 = (X.C1132990fTq) r9
                    if (r3 == 0) goto Lab
                    int r0 = r3.intValue()
                L97:
                    java.lang.Integer r10 = java.lang.Integer.valueOf(r0)
                    r7.LIZIZ(r8, r9, r10, r11, r12)
                L9e:
                    java.lang.Class<X.0fdZ> r0 = X.InterfaceC1139020fdZ.class
                    com.bytedance.ies.xbridge.model.idl.XBaseModel r1 = com.bytedance.ies.xbridge.utils.XBridgeKTXKt.createXModel(r0)
                    com.bytedance.ies.xbridge.model.idl.XBaseResultModel r1 = (com.bytedance.ies.xbridge.model.idl.XBaseResultModel) r1
                    r0 = 2
                    com.bytedance.ies.xbridge.model.idl.CompletionBlock.DefaultImpls.onSuccess$default(r15, r1, r2, r0, r2)
                    return
                Lab:
                    r0 = 30
                    goto L97
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C1138990fdW.handle(com.bytedance.ies.xbridge.model.idl.XBaseParamModel, com.bytedance.ies.xbridge.model.idl.CompletionBlock, com.bytedance.ies.xbridge.XBridgePlatformType):void");
            }
        };
    }
}
