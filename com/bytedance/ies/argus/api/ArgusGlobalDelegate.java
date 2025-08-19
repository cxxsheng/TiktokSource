package com.bytedance.ies.argus.api;

import X.C1522490pc4;
import X.C1522580pcD;
import X.C1523650pdw;
import X.C1523790peA;
import X.C1524030peY;
import X.InterfaceC1523750pe6;
import X.InterfaceC1523980peT;
import android.net.Uri;
import com.bytedance.ies.argus.api.params.BaseAspectParams;
import com.bytedance.ies.argus.aspect.eventCenter.BaseEventCenter;
import com.bytedance.ies.argus.bean.ArgusCSRFProtectVerifyReason;
import com.bytedance.ies.argus.bean.ArgusCommonVerifyReason;
import com.bytedance.ies.argus.bean.ArgusGlobalAspect;
import com.bytedance.ies.argus.bean.ArgusPrefetchVerifyReason;
import com.bytedance.ies.argus.bean.ArgusStrategyProviderType;
import com.bytedance.ies.argus.bean.AspectContext;
import com.bytedance.ies.argus.repository.ArgusConfigManager;
import com.bytedance.ies.argus.strategy.StrategyCalculateHandler;
import com.bytedance.ies.argus.strategy.provider.client.CSRFProtectStrategyProvider;
import com.bytedance.ies.argus.util.CommonUtils;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.AFLambdaS329S0000000_31;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes26.dex */
public final class ArgusGlobalDelegate {
    public static final Lazy<ArgusGlobalDelegate> LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS329S0000000_31.get$arr$(139));
    public final StrategyCalculateHandler LIZ = new StrategyCalculateHandler(new InterfaceC1523750pe6() { // from class: X.0pe7
        @Override // X.InterfaceC1523750pe6
        public final List<AbstractC1522550pcA> LIZ() {
            return CollectionsKt__CollectionsKt.listOf((Object[]) new AbstractC1522550pcA[]{new AbstractC1522550pcA() { // from class: X.0pds
                public static final List<String> LIZ = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"snssdk.com", "bytegecko.com", "amemv.com"});

                @Override // X.AbstractC1522550pcA
                public final ArgusStrategyProviderType LIZIZ() {
                    return ArgusStrategyProviderType.PrefetchWhiteList;
                }

                /* JADX WARN: Removed duplicated region for block: B:10:0x0013 A[PHI: r0 r1
                  0x0013: PHI (r0v18 X.0pdu) = (r0v1 X.0pdu), (r0v19 X.0pdu) binds: [B:9:0x0011, B:7:0x000d] A[DONT_GENERATE, DONT_INLINE]
                  0x0013: PHI (r1v7 java.util.List<java.lang.String>) = (r1v0 java.util.List<java.lang.String>), (r1v8 java.util.List<java.lang.String>) binds: [B:9:0x0011, B:7:0x000d] A[DONT_GENERATE, DONT_INLINE]] */
                /* JADX WARN: Removed duplicated region for block: B:12:0x0019 A[PHI: r1
                  0x0019: PHI (r1v6 java.util.List<java.lang.String>) = (r1v0 java.util.List<java.lang.String>), (r1v7 java.util.List<java.lang.String>) binds: [B:9:0x0011, B:11:0x0017] A[DONT_GENERATE, DONT_INLINE]] */
                /* JADX WARN: Removed duplicated region for block: B:23:0x003b  */
                /* JADX WARN: Removed duplicated region for block: B:26:0x0045  */
                /* JADX WARN: Removed duplicated region for block: B:29:0x0057  */
                /* JADX WARN: Removed duplicated region for block: B:32:0x0061  */
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public static boolean LIZJ(X.C1523700pe1 r7, java.lang.String r8) {
                    /*
                        r6 = 0
                        if (r7 == 0) goto L85
                        X.0pdu r0 = r7.LJII()
                        if (r0 == 0) goto Lf
                        java.util.List r1 = r0.LIZ()
                        if (r1 != 0) goto L13
                    Lf:
                        java.util.List<java.lang.String> r1 = X.C1523610pds.LIZ
                        if (r0 == 0) goto L19
                    L13:
                        java.util.List r4 = r0.LIZIZ()
                        if (r4 != 0) goto L1d
                    L19:
                        java.util.List r4 = kotlin.collections.CollectionsKt.emptyList()
                    L1d:
                        boolean r0 = r1 instanceof java.util.Collection
                        r7 = 1
                        r5 = 0
                        if (r0 == 0) goto L57
                        r0 = r1
                        java.util.Collection r0 = (java.util.Collection) r0
                        boolean r0 = r0.isEmpty()
                        if (r0 == 0) goto L57
                    L2c:
                        boolean r0 = r4 instanceof java.util.Collection
                        if (r0 == 0) goto L3b
                        r0 = r4
                        java.util.Collection r0 = (java.util.Collection) r0
                        boolean r0 = r0.isEmpty()
                        if (r0 == 0) goto L3b
                    L39:
                        r7 = 0
                    L3a:
                        return r7
                    L3b:
                        java.util.Iterator r2 = r4.iterator()
                    L3f:
                        boolean r0 = r2.hasNext()
                        if (r0 == 0) goto L39
                        java.lang.Object r1 = r2.next()
                        java.lang.String r1 = (java.lang.String) r1
                        com.bytedance.ies.argus.util.CommonUtils r0 = com.bytedance.ies.argus.util.CommonUtils.LIZ
                        r0.getClass()
                        boolean r0 = com.bytedance.ies.argus.util.CommonUtils.LJ(r8, r1)
                        if (r0 == 0) goto L3f
                        return r7
                    L57:
                        java.util.Iterator r3 = r1.iterator()
                    L5b:
                        boolean r0 = r3.hasNext()
                        if (r0 == 0) goto L2c
                        java.lang.Object r2 = r3.next()
                        java.lang.String r2 = (java.lang.String) r2
                        java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
                        r0 = 46
                        r1.append(r0)
                        r1.append(r2)
                        java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r1)
                        r0 = 2
                        boolean r0 = kotlin.text.StringsKt.endsWith$default(r8, r1, r5, r0, r6)
                        if (r0 != 0) goto L3a
                        boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r8, r2)
                        if (r0 == 0) goto L5b
                        return r7
                    L85:
                        r0 = r6
                        goto Lf
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C1523610pds.LIZJ(X.0pe1, java.lang.String):boolean");
                }

                @Override // X.AbstractC1522550pcA
                public final void LIZ(C1524080ped rule, C1523700pe1 c1523700pe1, AspectContext<? extends BaseAspectParams<?>, ? extends AbstractC1523690pe0>.a context) {
                    Intrinsics.checkNotNullParameter(rule, "rule");
                    Intrinsics.checkNotNullParameter(context, "context");
                    PARAMS params = context.LIZJ.LIZIZ;
                    C1524030peY<REWRITE_PAYLOAD> c1524030peY = context.LIZIZ;
                    if (!(params instanceof C1523650pdw)) {
                        C1524030peY.LJ(c1524030peY, ArgusCommonVerifyReason.MISMATCH_PARAMS_TYPE, null, 6);
                        return;
                    }
                    C1523650pdw c1523650pdw = (C1523650pdw) params;
                    int i = C1523620pdt.LIZ[c1523650pdw.LJ.ordinal()];
                    if (i != 1) {
                        if (i == 2) {
                            CommonUtils commonUtils = CommonUtils.LIZ;
                            String str = c1523650pdw.LIZIZ;
                            commonUtils.getClass();
                            String strLIZIZ = CommonUtils.LIZIZ(str);
                            c1523650pdw.LJFF = strLIZIZ;
                            if (strLIZIZ != null && strLIZIZ.length() != 0) {
                                if (LIZJ(c1523700pe1, strLIZIZ)) {
                                    C1524030peY.LJFF(c1524030peY, ArgusPrefetchVerifyReason.MATCH, null, 6);
                                    return;
                                } else {
                                    C1524030peY.LIZLLL(c1524030peY, ArgusPrefetchVerifyReason.NOT_MATCH, null, null, 6);
                                    return;
                                }
                            }
                            C1524030peY.LJFF(c1524030peY, ArgusPrefetchVerifyReason.EMPTY_HOST, null, 6);
                            return;
                        }
                        return;
                    }
                    String str2 = c1523650pdw.LIZIZ;
                    if (str2 == null) {
                        C1524030peY.LJFF(c1524030peY, ArgusPrefetchVerifyReason.PREFETCH_LOAD_OFFLINE_CONFIG, null, 6);
                        return;
                    }
                    CommonUtils commonUtils2 = CommonUtils.LIZ;
                    Uri uri = Uri.parse(str2);
                    commonUtils2.getClass();
                    String strLIZIZ2 = CommonUtils.LIZIZ(CommonUtils.LIZ(uri));
                    if (strLIZIZ2 != null && strLIZIZ2.length() != 0) {
                        c1523650pdw.LJFF = strLIZIZ2;
                        if (LIZJ(c1523700pe1, strLIZIZ2)) {
                            C1524030peY.LJFF(c1524030peY, ArgusPrefetchVerifyReason.MATCH, null, 6);
                            return;
                        } else {
                            C1524030peY.LIZLLL(c1524030peY, ArgusPrefetchVerifyReason.NOT_MATCH, null, null, 6);
                            return;
                        }
                    }
                    C1524030peY.LIZLLL(c1524030peY, ArgusPrefetchVerifyReason.PREFETCH_HOST_UNPARSEABLE, null, null, 6);
                }
            }, new CSRFProtectStrategyProvider()});
        }
    });
    public final BaseEventCenter LIZIZ = new BaseEventCenter(new InterfaceC1523980peT() { // from class: X.0peD
        @Override // X.InterfaceC1523980peT
        public final C1524000peV getContainerContext() {
            return null;
        }
    });

    public final C1524030peY LIZ(C1523650pdw params) {
        Intrinsics.checkNotNullParameter(params, "params");
        Lazy<ArgusConfigManager> lazy = ArgusConfigManager.LJIIJJI;
        ArgusConfigManager argusConfigManagerLIZ = C1522490pc4.LIZ();
        ArgusGlobalAspect argusGlobalAspect = ArgusGlobalAspect.ABOUT_TO_PREFETCH;
        if (argusConfigManagerLIZ.LIZ(argusGlobalAspect)) {
            C1524030peY c1524030peY = new C1524030peY(null, 3);
            C1524030peY.LJFF(c1524030peY, ArgusPrefetchVerifyReason.RECOVERY_DISABLE_PREFETCH_VERIFY, null, 6);
            return c1524030peY;
        }
        BaseEventCenter.VerifyHandler verifyHandler = new BaseEventCenter.VerifyHandler(this.LIZIZ, argusGlobalAspect, params);
        AspectContext<PARAMS, REWRITE_PAYLOAD> aspectContext = verifyHandler.LIZIZ;
        aspectContext.LJ = false;
        AspectContext.Companion.TraceType traceType = AspectContext.Companion.TraceType.ASPECT_VERIFY;
        aspectContext.LIZJ(traceType, AspectContext.Companion.TraceStage.START, null);
        AspectContext<PARAMS, REWRITE_PAYLOAD> aspectContext2 = verifyHandler.LIZIZ;
        verifyHandler.LIZIZ();
        this.LIZ.LIZ(aspectContext2);
        verifyHandler.LIZIZ.LIZJ(traceType, AspectContext.Companion.TraceStage.END, null);
        verifyHandler.LIZ(null);
        return verifyHandler.LIZIZ();
    }

    public final C1524030peY<C1522580pcD> LIZIZ(C1523790peA params) {
        Intrinsics.checkNotNullParameter(params, "params");
        Lazy<ArgusConfigManager> lazy = ArgusConfigManager.LJIIJJI;
        ArgusConfigManager argusConfigManagerLIZ = C1522490pc4.LIZ();
        ArgusGlobalAspect argusGlobalAspect = ArgusGlobalAspect.LOAD_STATIC_RESOURCE;
        if (argusConfigManagerLIZ.LIZ(argusGlobalAspect)) {
            C1524030peY<C1522580pcD> c1524030peY = new C1524030peY<>(null, 3);
            C1524030peY.LJFF(c1524030peY, ArgusCSRFProtectVerifyReason.RECOVERY_DISABLE_LOAD_STATIC_RESOURCE, null, 6);
            return c1524030peY;
        }
        BaseEventCenter.VerifyHandler verifyHandler = new BaseEventCenter.VerifyHandler(this.LIZIZ, argusGlobalAspect, params);
        AspectContext<PARAMS, REWRITE_PAYLOAD> aspectContext = verifyHandler.LIZIZ;
        aspectContext.LJ = false;
        AspectContext.Companion.TraceType traceType = AspectContext.Companion.TraceType.ASPECT_VERIFY;
        aspectContext.LIZJ(traceType, AspectContext.Companion.TraceStage.START, null);
        AspectContext<PARAMS, REWRITE_PAYLOAD> aspectContext2 = verifyHandler.LIZIZ;
        verifyHandler.LIZIZ();
        this.LIZ.LIZ(aspectContext2);
        verifyHandler.LIZIZ.LIZJ(traceType, AspectContext.Companion.TraceStage.END, null);
        verifyHandler.LIZ(null);
        return verifyHandler.LIZIZ();
    }
}
