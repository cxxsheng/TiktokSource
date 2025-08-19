package com.ss.android.ugc.aweme.tools.infini.applytemplate.async;

import X.C0GHA;
import X.C0GJ4;
import X.C0GK0;
import X.C0GOD;
import X.C0GPW;
import X.C0GQ0;
import X.C0GQE;
import X.C416630GFe;
import X.C417790GJq;
import X.C417830GJu;
import X.C418330GLs;
import X.C418690GNc;
import X.C418870GNu;
import X.C680150QfK;
import X.C680160QfL;
import X.C680170QfM;
import X.C694510R5y;
import X.InterfaceC417940GKf;
import X.InterfaceC418710GNe;
import X.InterfaceC418790GNm;
import X.InterfaceC680210QfQ;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.aicreation.AICreationTaskInfo;
import com.ss.android.ugc.aweme.aigc.loading.AIGCLoadingEnum;
import com.ss.android.ugc.aweme.aigc.loading.UnifyAIGCEditLoadingRetryState;
import com.ss.android.ugc.aweme.aigc.loading.UnifyAIGCLoadingSceneDisplay;
import com.ss.android.ugc.aweme.aigc.model.AigcAsyncProcessResponseJson;
import com.ss.android.ugc.aweme.aigc.model.monitor.AIGCCoreMobParams;
import com.ss.android.ugc.aweme.aigc.model.monitor.AIGCMobParams;
import com.ss.android.ugc.aweme.aigc.model.monitor.AigcClickType;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.AigcProcessResponse;
import com.ss.android.ugc.aweme.feed.mapmode.utils.MapModeKtxKt;
import com.ss.android.ugc.aweme.pixelplastic.aigc.extension.AigcTemplateCommonExtensionKt;
import com.ss.android.ugc.aweme.pixelplastic.aigc.extension.AigcTemplateDownloadExtensionKt;
import com.ss.android.ugc.aweme.setting.AITemplateLoadingConfig;
import com.ss.android.ugc.aweme.setting.SupportUnifyAIGCEditLoadingConfig;
import com.ss.android.ugc.aweme.setting.UnifyLoadingTimeConsumingModel;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS305S0000000_9;
import kotlin.jvm.internal.ALambdaS138S1200000_9;
import kotlin.jvm.internal.ALambdaS7S0410000_9;
import kotlin.jvm.internal.ALambdaS840S0100000_9;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScopeKt;

/* loaded from: classes2.dex */
public final class AIGCTemplateLoadingBusinessImpl implements InterfaceC418710GNe, InterfaceC680210QfQ {
    public static final /* synthetic */ KProperty<Object>[] l;

    /* renamed from: m, reason: collision with root package name */
    public static final List<Integer> f13173m;
    public final ObjectContainer a;
    public final Lazy b;
    public InterfaceC417940GKf c;
    public final C680150QfK d;
    public final C680160QfL e;
    public final C680160QfL f;
    public InterfaceC418790GNm g;
    public final Lazy h;
    public final Lazy i;
    public final UnifyLoadingTimeConsumingModel j;
    public final Lazy k;

    @Override // X.InterfaceC418710GNe
    public final void LIZIZ(String str) {
    }

    @Override // X.InterfaceC418710GNe
    public final void LIZJ(String str, boolean z) {
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    @Override // X.InterfaceC418710GNe
    public final C418690GNc LJIIIIZZ() {
        return (C418690GNc) this.h.getValue();
    }

    public final C418870GNu LJIILJJIL() {
        return (C418870GNu) this.i.getValue();
    }

    @Override // X.InterfaceC418710GNe
    public final C0GPW LJFF() {
        C0GPW c0gpw = (C0GPW) CollectionsKt___CollectionsKt.getOrNull(LJIILJJIL().LIZJ, 0);
        if (c0gpw == null) {
            return C0GQ0.LIZIZ;
        }
        return c0gpw;
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(AIGCTemplateLoadingBusinessImpl.class, "creationData", "getCreationData()Lcom/ss/android/ugc/aweme/shortvideo/infini/CreationData;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(AIGCTemplateLoadingBusinessImpl.class, "exitDialogApi", "getExitDialogApi()Lcom/ss/android/ugc/aweme/tools/infini/exit/v2/InfiniExitStateDialogApi;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(AIGCTemplateLoadingBusinessImpl.class, "taskLogicApi", "getTaskLogicApi()Lcom/ss/android/ugc/aweme/tools/infini/effect/ai/UnifyAIGCEditTaskLogicApiComponent;", 0);
        Reflection.property1(propertyReference1Impl3);
        l = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3};
        f13173m = CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{22000, 23001, 23002, 26023003, 26023004, 21003, 201310, 201311, 201312, 26023001, 26023002, 26023005, 26023006, 26023007, 26023008, 3002467});
    }

    @Override // X.InterfaceC418710GNe
    public final void LJII(AIGCMobParams mobParams) {
        Intrinsics.checkNotNullParameter(mobParams, "mobParams");
        AIGCCoreMobParams aIGCCoreMobParams = LJIILJJIL().LJ;
        if (aIGCCoreMobParams != null) {
            mobParams.setCoreMobParams(aIGCCoreMobParams);
        } else {
            LJIILL("setMobParamsOnLoadingShow aigCCoreMobParams is null");
        }
    }

    public final void LJIILL(String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[AIGCTemplateLoadingBusinessImpl] ");
        sb.append(str);
        ToolsUtilKt.LJI(StringBuilderCache.release(sb));
    }

    @Override // X.InterfaceC418710GNe
    public final void LJIIIZ(C416630GFe queryResult) {
        String string;
        Intrinsics.checkNotNullParameter(queryResult, "queryResult");
        AigcProcessResponse aigcProcessResponse = queryResult.LIZLLL;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("connectWsResultCallback ");
        if (aigcProcessResponse != null) {
            string = aigcProcessResponse.toString();
        } else {
            string = null;
        }
        sb.append(string);
        LJIILL(StringBuilderCache.release(sb));
        if (aigcProcessResponse != null) {
            LJIILIIL(aigcProcessResponse, new ALambdaS840S0100000_9(this, 312), new ALambdaS840S0100000_9(this, 313), AigcAsyncTemplateEnterType.LONG_CONNECT, false);
        }
    }

    @Override // X.InterfaceC418710GNe
    public final void LJIIJJI(AigcProcessResponse aigcProcessResponse) {
        if (!((Boolean) ToolAigcTemplateLoadingOptimizeLongConnectCache.LIZ.getValue()).booleanValue() || aigcProcessResponse == null) {
            return;
        }
        LJIILIIL(aigcProcessResponse, new ALambdaS840S0100000_9(this, 314), new ALambdaS840S0100000_9(this, 315), AigcAsyncTemplateEnterType.LONG_CONNECT, true);
    }

    public AIGCTemplateLoadingBusinessImpl(ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = diContainer;
        this.b = LazyKt__LazyJVMKt.lazy(AFLambdaS305S0000000_9.get$arr$(709));
        this.d = C680170QfM.LIZ(diContainer, CreationData.class);
        this.e = C680170QfM.LIZIZ(diContainer, C0GOD.class);
        this.f = C680170QfM.LIZIZ(diContainer, C0GK0.class);
        this.h = LazyKt__LazyJVMKt.lazy(new ALambdaS840S0100000_9(this, 325));
        this.i = LazyKt__LazyJVMKt.lazy(AFLambdaS305S0000000_9.get$arr$(708));
        UnifyLoadingTimeConsumingModel unifyLoadingTimeConsumingModel = SupportUnifyAIGCEditLoadingConfig.INSTANCE.getGetConfig().get(UnifyAIGCLoadingSceneDisplay.TEMPLATE.getValue());
        this.j = unifyLoadingTimeConsumingModel == null ? AITemplateLoadingConfig.INSTANCE.getValue() : unifyLoadingTimeConsumingModel;
        this.k = LazyKt__LazyJVMKt.lazy(new ALambdaS840S0100000_9(this, 326));
    }

    @Override // X.InterfaceC418710GNe
    public final void LJIIL(C416630GFe queryResult) {
        String string;
        Intrinsics.checkNotNullParameter(queryResult, "queryResult");
        AICreationTaskInfo aICreationTaskInfo = queryResult.LIZJ;
        AigcProcessResponse aigcProcessResponse = queryResult.LIZLLL;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("queryResultCallbackWhenSuccess taskInfo");
        if (aICreationTaskInfo != null) {
            string = aICreationTaskInfo.toString();
        } else {
            string = null;
        }
        sb.append(string);
        sb.append(" aigcProcessResponse:");
        sb.append(aigcProcessResponse);
        LJIILL(StringBuilderCache.release(sb));
        if (aigcProcessResponse != null) {
            LJIILIIL(aigcProcessResponse, new ALambdaS840S0100000_9(this, 323), new ALambdaS840S0100000_9(this, 324), AigcAsyncTemplateEnterType.QUERY, false);
        }
    }

    public final void LJIILLIIL(C418330GLs c418330GLs) {
        C418330GLs c418330GLsLIZLLL;
        C694510R5y<C418330GLs> c694510R5yLLLLJI;
        C694510R5y<C418330GLs> c694510R5yLLLLJI2;
        InterfaceC417940GKf interfaceC417940GKf = this.c;
        if (interfaceC417940GKf == null || (c694510R5yLLLLJI2 = interfaceC417940GKf.LLLLJI()) == null || (c418330GLsLIZLLL = c694510R5yLLLLJI2.LIZLLL()) == null) {
            c418330GLsLIZLLL = c418330GLs;
        }
        InterfaceC417940GKf interfaceC417940GKf2 = this.c;
        if (interfaceC417940GKf2 != null && (c694510R5yLLLLJI = interfaceC417940GKf2.LLLLJI()) != null) {
            UnifyAIGCLoadingSceneDisplay unifyAIGCLoadingSceneDisplay = c418330GLs.LIZ;
            if (unifyAIGCLoadingSceneDisplay == null) {
                unifyAIGCLoadingSceneDisplay = c418330GLsLIZLLL.LIZ;
            }
            AIGCLoadingEnum aIGCLoadingEnum = c418330GLs.LIZIZ;
            if (aIGCLoadingEnum == null) {
                aIGCLoadingEnum = c418330GLsLIZLLL.LIZIZ;
            }
            String str = c418330GLs.LIZJ;
            if (str == null) {
                str = c418330GLsLIZLLL.LIZJ;
            }
            UnifyAIGCEditLoadingRetryState unifyAIGCEditLoadingRetryState = c418330GLs.LJFF;
            if (unifyAIGCEditLoadingRetryState == null) {
                unifyAIGCEditLoadingRetryState = c418330GLsLIZLLL.LJFF;
            }
            AigcClickType aigcClickType = c418330GLs.LJI;
            if (aigcClickType == null) {
                aigcClickType = c418330GLsLIZLLL.LJI;
            }
            AICreationTaskInfo aICreationTaskInfo = c418330GLs.LJII;
            if (aICreationTaskInfo == null) {
                aICreationTaskInfo = c418330GLsLIZLLL.LJII;
            }
            Function0<Unit> function0 = c418330GLs.LJIIIIZZ;
            if (function0 == null) {
                function0 = c418330GLsLIZLLL.LJIIIIZZ;
            }
            C417830GJu.LIZ(c694510R5yLLLLJI, C418330GLs.LIZ(c418330GLsLIZLLL, unifyAIGCLoadingSceneDisplay, aIGCLoadingEnum, str, unifyAIGCEditLoadingRetryState, aigcClickType, aICreationTaskInfo, function0, null, 1560));
        }
    }

    @Override // X.InterfaceC418710GNe
    public final void LJ(AIGCMobParams aIGCMobParams, AigcProcessResponse aigcProcessResponse) {
        C417790GJq.LIZ(aIGCMobParams, aigcProcessResponse);
    }

    @Override // X.InterfaceC418710GNe
    public final void LJI(UnifyAIGCEditLoadingRetryState unifyAIGCEditLoadingRetryState, Function1<? super UnifyAIGCEditLoadingRetryState, Unit> callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        callback.invoke(unifyAIGCEditLoadingRetryState);
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x004b A[PHI: r2
      0x004b: PHI (r2v4 java.lang.String) = (r2v1 java.lang.String), (r2v5 java.lang.String) binds: [B:23:0x0049, B:21:0x0043] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0051 A[PHI: r2
      0x0051: PHI (r2v3 java.lang.String) = (r2v1 java.lang.String), (r2v4 java.lang.String) binds: [B:23:0x0049, B:25:0x004f] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // X.InterfaceC418710GNe
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZ(com.ss.android.ugc.aweme.aicreation.AICreationTaskInfo r7, com.ss.android.ugc.aweme.aigc_kmp.server.model.AigcProcessResponse r8) {
        /*
            r6 = this;
            X.0GNm r0 = r6.g
            java.lang.String r3 = "aigcAsyncBridge"
            r4 = 0
            if (r0 != 0) goto Lb
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r3)
            r0 = r4
        Lb:
            java.util.List r0 = r0.LIZJ()
            java.util.Iterator r2 = r0.iterator()
        L13:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto L6c
            java.lang.Object r5 = r2.next()
            r0 = r5
            X.0GQE r0 = (X.C0GQE) r0
            java.lang.String r1 = r0.LJ()
            if (r7 == 0) goto L6a
            java.lang.String r0 = r7.getTaskId()
        L2a:
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto L13
        L30:
            X.0GQE r5 = (X.C0GQE) r5
            if (r5 == 0) goto L67
            X.0GNm r0 = r6.g
            if (r0 != 0) goto L68
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r3)
        L3b:
            X.0Ger r3 = new X.0Ger
            if (r8 == 0) goto L45
            java.lang.String r2 = r8.getStatusMsgImpl()
            if (r2 != 0) goto L4b
        L45:
            java.lang.String r2 = java.lang.String.valueOf(r8)
            if (r8 == 0) goto L51
        L4b:
            java.lang.String r1 = r8.getStatusMsgImpl()
            if (r1 != 0) goto L53
        L51:
            java.lang.String r1 = ""
        L53:
            X.0GYJ r0 = r5.LIZ()
            java.lang.String r0 = com.ss.android.ugc.aweme.pixelplastic.aigc.extension.AigcTemplateCommonExtensionKt.LIZIZ(r1, r0)
            r3.<init>(r2, r0)
            java.lang.String r1 = r5.LJFF()
            com.ss.android.ugc.aweme.tools.infini.applytemplate.async.AigcAsyncTemplateEnterType r0 = com.ss.android.ugc.aweme.tools.infini.applytemplate.async.AigcAsyncTemplateEnterType.QUERY
            r4.LIZ(r3, r1, r0)
        L67:
            return
        L68:
            r4 = r0
            goto L3b
        L6a:
            r0 = r4
            goto L2a
        L6c:
            r5 = r4
            goto L30
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.tools.infini.applytemplate.async.AIGCTemplateLoadingBusinessImpl.LIZ(com.ss.android.ugc.aweme.aicreation.AICreationTaskInfo, com.ss.android.ugc.aweme.aigc_kmp.server.model.AigcProcessResponse):void");
    }

    @Override // X.InterfaceC418710GNe
    public final void LIZLLL(AIGCMobParams mobParams, AICreationTaskInfo aICreationTaskInfo, String exitClickType) {
        Intrinsics.checkNotNullParameter(mobParams, "mobParams");
        Intrinsics.checkNotNullParameter(exitClickType, "exitClickType");
    }

    @Override // X.InterfaceC418710GNe
    public final Object LJIIJ(AigcProcessResponse aigcProcessResponse, AigcAsyncProcessResponseJson aigcAsyncProcessResponseJson, Effect effect, Function1<? super Continuation<? super Unit>, ? extends Object> function1, Continuation<? super Unit> continuation) {
        boolean z;
        UnifyAIGCEditLoadingRetryState unifyAIGCEditLoadingRetryState;
        if (aigcProcessResponse.getStatusCodeImpl() == 0) {
            z = true;
        } else {
            z = false;
        }
        int statusCodeImpl = aigcProcessResponse.getStatusCodeImpl();
        String statusMsgImpl = aigcProcessResponse.getStatusMsgImpl();
        if (!StringExtKt.isNotNullOrEmpty(aigcProcessResponse.getTaskIdImpl()) || !z) {
            if (f13173m.contains(Boxing.boxInt(statusCodeImpl))) {
                unifyAIGCEditLoadingRetryState = UnifyAIGCEditLoadingRetryState.NULL;
            } else if (statusCodeImpl == 3002419) {
                unifyAIGCEditLoadingRetryState = UnifyAIGCEditLoadingRetryState.PROGRESSING;
            } else {
                unifyAIGCEditLoadingRetryState = UnifyAIGCEditLoadingRetryState.RETRY;
            }
            MapModeKtxKt.runOnUiThread(this, 300L, new ALambdaS138S1200000_9(this, statusMsgImpl, unifyAIGCEditLoadingRetryState, 9));
            return Unit.INSTANCE;
        }
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO()), null, null, new AIGCTemplateLoadingBusinessImpl$onAIGCProcessCallback$2(function1, null), 3, null);
        return Unit.INSTANCE;
    }

    public final void LJIILIIL(AigcProcessResponse aigcProcessResponse, Function0<Unit> function0, Function0<Unit> function02, AigcAsyncTemplateEnterType aigcAsyncTemplateEnterType, boolean z) {
        InterfaceC418790GNm interfaceC418790GNm = this.g;
        if (interfaceC418790GNm == null) {
            Intrinsics.throwUninitializedPropertyAccessException("aigcAsyncBridge");
            interfaceC418790GNm = null;
        }
        List<C0GQE> listLIZJ = interfaceC418790GNm.LIZJ();
        for (C0GQE c0gqe : listLIZJ) {
            List<C0GJ4> listLIZJ2 = AigcTemplateCommonExtensionKt.LIZJ(aigcProcessResponse, c0gqe.LIZIZ());
            if (!((ArrayList) listLIZJ2).isEmpty()) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("dealAigcProcessResponse begin aigcDownload cache:");
                sb.append(z);
                sb.append("...");
                LJIILL(StringBuilderCache.release(sb));
                AigcTemplateDownloadExtensionKt.LIZ(c0gqe.LIZ(), listLIZJ2, (C0GHA) this.b.getValue(), new LinkedHashMap(), null, new ALambdaS7S0410000_9((Function0) function0, (Function0<Unit>) z, (boolean) this, (AIGCTemplateLoadingBusinessImpl) c0gqe, (C0GQE) aigcAsyncTemplateEnterType, (AigcAsyncTemplateEnterType) 2), new ALambdaS7S0410000_9((Function0) function02, (Function0<Unit>) z, (boolean) this, (AIGCTemplateLoadingBusinessImpl) c0gqe, (C0GQE) aigcAsyncTemplateEnterType, (AigcAsyncTemplateEnterType) 3));
                return;
            }
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("dealAigcProcessResponse 【WTF】 requestModel:");
        sb2.append(listLIZJ);
        LJIILL(StringBuilderCache.release(sb2));
    }
}
