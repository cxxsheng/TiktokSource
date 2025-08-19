package com.ss.android.ugc.aweme.tools.infini.effect.ai.task.service;

import X.C0GJG;
import X.C0GJK;
import X.C0GK4;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.aigc.loading.UnifyAIGCEffectConfig;
import com.ss.android.ugc.aweme.property.AICreationCancelInProgressTask;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.external.bl.IBenchmarkService;
import com.ss.android.ugc.aweme.shortvideo.editmodel.AICreationEditModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.AIGCUGCLORAData;
import com.ss.android.ugc.aweme.shortvideo.editmodel.LoraAigcResource;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CancellableContinuationImpl;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;

@DebugMetadata(c = "com.ss.android.ugc.aweme.tools.infini.effect.ai.task.service.AIGCLoraServiceTaskBizImpl$submitLoraAiProcessAfterCheckPortraitModel$2", f = "AIGCLoraServiceTaskBizImpl.kt", i = {}, l = {479}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes2.dex */
public final class AIGCLoraServiceTaskBizImpl$submitLoraAiProcessAfterCheckPortraitModel$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super C0GK4>, Object> {
    public final /* synthetic */ C0GJK $bizCallback;
    public final /* synthetic */ Function1<String, Unit> $serviceCallBack;
    public Object L$0;
    public Object L$1;
    public Object L$2;
    public int label;
    public final /* synthetic */ AIGCLoraServiceTaskBizImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public AIGCLoraServiceTaskBizImpl$submitLoraAiProcessAfterCheckPortraitModel$2(AIGCLoraServiceTaskBizImpl aIGCLoraServiceTaskBizImpl, Function1<? super String, Unit> function1, C0GJK c0gjk, Continuation<? super AIGCLoraServiceTaskBizImpl$submitLoraAiProcessAfterCheckPortraitModel$2> continuation) {
        super(2, continuation);
        this.this$0 = aIGCLoraServiceTaskBizImpl;
        this.$serviceCallBack = function1;
        this.$bizCallback = c0gjk;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new AIGCLoraServiceTaskBizImpl$submitLoraAiProcessAfterCheckPortraitModel$2(this.this$0, this.$serviceCallBack, this.$bizCallback, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super C0GK4> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        String effectId;
        String string;
        String effectListString;
        boolean zBooleanValue;
        final boolean z;
        List<LoraAigcResource> listLIZLLL;
        AIGCUGCLORAData ugcLoraData;
        Boolean needGenerateSticker;
        IBenchmarkService iBenchmarkServiceBenchmarkService;
        Object result = obj;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i == 1) {
                ResultKt.throwOnFailure(result);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } else {
            ResultKt.throwOnFailure(result);
            final AIGCLoraServiceTaskBizImpl aIGCLoraServiceTaskBizImpl = this.this$0;
            Function1<String, Unit> function1 = this.$serviceCallBack;
            final C0GJK c0gjk = this.$bizCallback;
            this.L$0 = aIGCLoraServiceTaskBizImpl;
            this.L$1 = function1;
            this.L$2 = c0gjk;
            this.label = 1;
            CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(IntrinsicsKt__IntrinsicsJvmKt.intercepted(this), 1);
            cancellableContinuationImpl.initCancellability();
            boolean zLJIIL = UnifyAIGCEffectConfig.LIZ.LJIIL(aIGCLoraServiceTaskBizImpl.LIZJ());
            Effect effect = aIGCLoraServiceTaskBizImpl.LIZJ().getEffect();
            if (effect != null) {
                effectId = effect.getEffectId();
            } else {
                effectId = null;
            }
            UnifyAIGCEffectConfig.LJIJJLI(effectId);
            IExternalService orNull = IExternalService.Companion.getOrNull();
            String str = "";
            if (orNull == null || (iBenchmarkServiceBenchmarkService = orNull.benchmarkService()) == null || (string = Boxing.boxFloat(iBenchmarkServiceBenchmarkService.getByteBenchDeviceScore()).toString()) == null) {
                string = "";
            }
            List<LoraAigcResource> listLIZLLL2 = aIGCLoraServiceTaskBizImpl.LIZLLL();
            Effect effect2 = aIGCLoraServiceTaskBizImpl.LIZJ().getEffect();
            if ((effect2 != null && (effectListString = effect2.getEffectId()) != null) || (effectListString = aIGCLoraServiceTaskBizImpl.LIZJ().getEffectListString()) != null) {
                str = effectListString;
            }
            AICreationEditModel aiCreationEditModel = aIGCLoraServiceTaskBizImpl.LIZJ().getAiCreationEditModel();
            if (aiCreationEditModel != null && (ugcLoraData = aiCreationEditModel.getUgcLoraData()) != null && (needGenerateSticker = ugcLoraData.getNeedGenerateSticker()) != null) {
                zBooleanValue = needGenerateSticker.booleanValue();
            } else {
                zBooleanValue = false;
            }
            if (listLIZLLL2 != null) {
                z = true;
            } else {
                z = false;
            }
            C0GJG c0gjg = new C0GJG() { // from class: X.0GJF
                /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
                java.lang.NullPointerException
                 */
                /* JADX WARN: Removed duplicated region for block: B:26:0x008c  */
                /* JADX WARN: Removed duplicated region for block: B:32:0x00a0  */
                @Override // X.C0GJG
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final void LIZ(int r8) {
                    /*
                        r7 = this;
                        if (r8 != 0) goto L77
                        boolean r0 = r2
                        if (r0 == 0) goto L77
                        org.greenrobot.eventbus.EventBus r2 = org.greenrobot.eventbus.EventBus.getDefault()
                        com.ss.android.ugc.aweme.aigc.LoraPortraitChangeEvent$PortraitReCreateEvent r1 = new com.ss.android.ugc.aweme.aigc.LoraPortraitChangeEvent$PortraitReCreateEvent
                        java.lang.String r0 = ""
                        r1.<init>(r0)
                        r2.post(r1)
                        X.0Tsv r0 = X.C2268221DjV.LIZ()
                        com.ss.android.ugc.aweme.aigc.IAIGCMobService r1 = r0.LJJLIIIJJIZ()
                        com.ss.android.ugc.aweme.tools.infini.effect.ai.task.service.AIGCLoraServiceTaskBizImpl r0 = r3
                        com.ss.android.ugc.aweme.shortvideo.editmodel.EditPageSlideEffectMobModel r0 = r0.LIZJ()
                        java.lang.String r4 = r0.getAiEntrance()
                        com.ss.android.ugc.aweme.tools.infini.effect.ai.task.service.AIGCLoraServiceTaskBizImpl r0 = r3
                        com.ss.android.ugc.aweme.shortvideo.infini.CreationData r0 = r0.LIZIZ()
                        com.ss.android.ugc.aweme.shortvideo.editmodel.EditReportModel r0 = r0.getEditReportModel()
                        java.lang.String r5 = r0.getEnterFrom()
                        if (r5 == 0) goto L3d
                        int r0 = r5.hashCode()
                        switch(r0) {
                            case -1470459908: goto L7a;
                            case -562830579: goto L98;
                            case -76884800: goto L83;
                            case 354796537: goto L8f;
                            default: goto L3d;
                        }
                    L3d:
                        java.lang.String r6 = "create_effect"
                        com.ss.android.ugc.aweme.tools.infini.effect.ai.task.service.AIGCLoraServiceTaskBizImpl r0 = r3
                        com.ss.android.ugc.aweme.shortvideo.editmodel.EditPageSlideEffectMobModel r0 = r0.LIZJ()
                        com.ss.android.ugc.aweme.shortvideo.editmodel.AICreationEditModel r0 = r0.getAiCreationEditModel()
                        r3 = -1
                        if (r0 == 0) goto L78
                        java.util.List r0 = r0.getLoraPortraitPic()
                        if (r0 == 0) goto L78
                        int r2 = r0.size()
                    L56:
                        java.lang.Integer r0 = X.C0GJP.LIZJ()
                        if (r0 == 0) goto L60
                        int r3 = r0.intValue()
                    L60:
                        r1.LJFF(r2, r3, r4, r5, r6)
                        kotlinx.coroutines.CoroutineDispatcher r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO()
                        kotlinx.coroutines.CoroutineScope r0 = kotlinx.coroutines.CoroutineScopeKt.CoroutineScope(r0)
                        r1 = 0
                        com.ss.android.ugc.aweme.tools.infini.effect.ai.task.service.AIGCLoraServiceTaskBizImpl$submitLoraAiProcessAfterCheckPortraitModel$2$1$aigcSyncLoraAiProcessListener$1$onLoraModelCreated$1 r3 = new com.ss.android.ugc.aweme.tools.infini.effect.ai.task.service.AIGCLoraServiceTaskBizImpl$submitLoraAiProcessAfterCheckPortraitModel$2$1$aigcSyncLoraAiProcessListener$1$onLoraModelCreated$1
                        r3.<init>(r1)
                        r4 = 3
                        r2 = r1
                        r5 = r1
                        kotlinx.coroutines.BuildersKt.launch$default(r0, r1, r2, r3, r4, r5)
                    L77:
                        return
                    L78:
                        r2 = -1
                        goto L56
                    L7a:
                        java.lang.String r0 = "aigc_create_edit_page"
                        boolean r0 = r5.equals(r0)
                        if (r0 != 0) goto L8c
                        goto L3d
                    L83:
                        java.lang.String r0 = "inspiration_tab"
                        boolean r0 = r5.equals(r0)
                        if (r0 != 0) goto L8c
                        goto L3d
                    L8c:
                        java.lang.String r5 = "aigc_create_page"
                        goto L3d
                    L8f:
                        java.lang.String r0 = "lora_ai_page"
                        boolean r0 = r5.equals(r0)
                        if (r0 != 0) goto La0
                        goto L3d
                    L98:
                        java.lang.String r0 = "personal_homepage"
                        boolean r0 = r5.equals(r0)
                        if (r0 == 0) goto L3d
                    La0:
                        java.lang.String r5 = "lora_ai_main_page"
                        goto L3d
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C0GJF.LIZ(int):void");
                }
            };
            if (!AICreationCancelInProgressTask.LIZIZ() || (listLIZLLL = aIGCLoraServiceTaskBizImpl.LIZLLL()) == null || listLIZLLL.isEmpty()) {
                function1.invoke(null);
            } else {
                BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(cancellableContinuationImpl.getContext().plus(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO())), null, null, new AIGCLoraServiceTaskBizImpl$submitLoraAiProcessAfterCheckPortraitModel$2$1$1(cancellableContinuationImpl, aIGCLoraServiceTaskBizImpl, listLIZLLL2, string, zLJIIL, str, zBooleanValue, c0gjg, function1, c0gjk, null), 3, null);
            }
            result = cancellableContinuationImpl.getResult();
            if (result == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                DebugProbesKt.probeCoroutineSuspended(this);
            }
            if (result == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return result;
    }
}
