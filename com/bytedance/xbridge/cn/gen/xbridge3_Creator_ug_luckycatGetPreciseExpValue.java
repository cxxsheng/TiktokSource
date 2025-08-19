package com.bytedance.xbridge.cn.gen;

import X.C14WO;
import com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod;

/* loaded from: classes37.dex */
public class xbridge3_Creator_ug_luckycatGetPreciseExpValue {
    public static IDLXBridgeMethod create() {
        return new C14WO() { // from class: X.14WF
            /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
            /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
            java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value of "jadx.core.dex.visitors.regions.SwitchOverStringVisitor$SwitchData.getNewCases()" is null
            	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:109)
            	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:66)
            	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:77)
            	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:82)
            	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterative(DepthRegionTraversal.java:31)
            	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visit(SwitchOverStringVisitor.java:60)
             */
            /* JADX WARN: Removed duplicated region for block: B:4:0x001d  */
            @Override // com.bytedance.sdk.xbridge.cn.registry.core.bridgeInterfaces.XCoreIDLBridgeMethod
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void handle(com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext r6, com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel r7, com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock r8) {
                /*
                    r5 = this;
                    X.14WR r7 = (X.C14WR) r7
                    java.lang.String r0 = "bridgeContext"
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
                    java.lang.String r0 = "params"
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
                    java.lang.String r0 = "callback"
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
                    java.lang.String r1 = r7.getPreciseExpKey()
                    int r0 = r1.hashCode()
                    r2 = 1
                    switch(r0) {
                        case -629415774: goto L67;
                        case -629415773: goto L7c;
                        case -629415772: goto L91;
                        default: goto L1d;
                    }
                L1d:
                    r2 = 0
                    r4 = 0
                L1f:
                    java.lang.StringBuilder r3 = com.bytedance.memoryx.StringBuilderCache.get()
                    java.lang.String r0 = "expKey = "
                    r3.append(r0)
                    r3.append(r1)
                    java.lang.String r0 = ", expValue = "
                    r3.append(r0)
                    r3.append(r4)
                    java.lang.String r0 = ", isGetValueSuc = "
                    r3.append(r0)
                    r3.append(r2)
                    java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r3)
                    java.lang.String r0 = "UgLuckycatGetPreciseExpValueMethod"
                    com.ss.android.agilelogger.ALog.i(r0, r1)
                    java.lang.Class<X.14WP> r0 = X.C14WP.class
                    kotlin.reflect.KClass r0 = kotlin.jvm.internal.Reflection.getOrCreateKotlinClass(r0)
                    com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseModel r3 = com.bytedance.sdk.xbridge.cn.registry.core.utils.XBridgeKTXKt.createXModel(r0)
                    r1 = r3
                    X.14WP r1 = (X.C14WP) r1
                    java.lang.Integer r0 = java.lang.Integer.valueOf(r4)
                    r1.setPreciseExpValue(r0)
                    java.lang.Boolean r0 = java.lang.Boolean.valueOf(r2)
                    r1.setSuc(r0)
                    com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseResultModel r3 = (com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseResultModel) r3
                    r1 = 2
                    r0 = 0
                    com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock.DefaultImpls.onSuccess$default(r8, r3, r0, r1, r0)
                    return
                L67:
                    java.lang.String r0 = "ug_incentive_precise_exp_v1"
                    boolean r0 = r1.equals(r0)
                    if (r0 == 0) goto L1d
                    kotlin.Lazy r0 = com.ss.android.ugc.aweme.experiment.UgIncentivePreciseExpV1.LIZ
                    java.lang.Object r0 = r0.getValue()
                    java.lang.Number r0 = (java.lang.Number) r0
                    int r4 = r0.intValue()
                    goto L1f
                L7c:
                    java.lang.String r0 = "ug_incentive_precise_exp_v2"
                    boolean r0 = r1.equals(r0)
                    if (r0 == 0) goto L1d
                    kotlin.Lazy r0 = com.ss.android.ugc.aweme.experiment.UgIncentivePreciseExpV2.LIZ
                    java.lang.Object r0 = r0.getValue()
                    java.lang.Number r0 = (java.lang.Number) r0
                    int r4 = r0.intValue()
                    goto L1f
                L91:
                    java.lang.String r0 = "ug_incentive_precise_exp_v3"
                    boolean r0 = r1.equals(r0)
                    if (r0 == 0) goto L1d
                    kotlin.Lazy r0 = com.ss.android.ugc.aweme.experiment.UgIncentivePreciseExpV3.LIZ
                    java.lang.Object r0 = r0.getValue()
                    java.lang.Number r0 = (java.lang.Number) r0
                    int r4 = r0.intValue()
                    goto L1f
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C14WF.handle(com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext, com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel, com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock):void");
            }
        };
    }
}
