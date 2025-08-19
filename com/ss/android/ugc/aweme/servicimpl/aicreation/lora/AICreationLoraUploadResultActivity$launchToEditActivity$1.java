package com.ss.android.ugc.aweme.servicimpl.aicreation.lora;

import com.ss.android.ugc.aweme.aicreation.lora.AICreationLoraImageCheckResult;
import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.servicimpl.aicreation.lora.AICreationLoraUploadResultActivity$launchToEditActivity$1", f = "AICreationLoraUploadResultActivity.kt", i = {}, l = {601}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes2.dex */
public final class AICreationLoraUploadResultActivity$launchToEditActivity$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ List<AICreationLoraImageCheckResult> $validResults;
    public int label;
    public final /* synthetic */ AICreationLoraUploadResultActivity this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AICreationLoraUploadResultActivity$launchToEditActivity$1(List<AICreationLoraImageCheckResult> list, AICreationLoraUploadResultActivity aICreationLoraUploadResultActivity, Continuation<? super AICreationLoraUploadResultActivity$launchToEditActivity$1> continuation) {
        super(2, continuation);
        this.$validResults = list;
        this.this$0 = aICreationLoraUploadResultActivity;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new AICreationLoraUploadResultActivity$launchToEditActivity$1(this.$validResults, this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0049  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r7) {
        /*
            r6 = this;
            java.lang.Object r5 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r6.label
            r4 = 0
            r3 = 1
            if (r0 == 0) goto L51
            if (r0 != r3) goto L85
            kotlin.ResultKt.throwOnFailure(r7)
        Lf:
            java.lang.String r7 = (java.lang.String) r7
        L11:
            boolean r0 = com.ss.android.ugc.aweme.aigc.exper.AIGCRetryConfig.LIZ()
            if (r0 == 0) goto L49
            com.ss.android.ugc.aweme.servicimpl.aicreation.lora.AICreationLoraUploadResultActivity r0 = r6.this$0
            com.ss.android.ugc.aweme.aicreation.lora.model.AICreationLoraBusinessParams r0 = r0.n
            if (r0 == 0) goto L49
            com.ss.android.ugc.aweme.aicreation.lora.model.AICreationLoraCustomBusinessParams r0 = r0.f
            if (r0 == 0) goto L49
            com.ss.android.ugc.aweme.shortvideo.model.AICreationRetryContext r0 = r0.l
            if (r0 == 0) goto L49
            com.ss.android.ugc.aweme.services.IExternalService$Companion r0 = com.ss.android.ugc.aweme.services.IExternalService.Companion
            com.ss.android.ugc.aweme.services.IExternalService r0 = r0.getOrNull()
            if (r0 == 0) goto L46
            com.ss.android.ugc.aweme.aicreation.IAICreationQueueService r0 = r0.aiCreationQueueService()
            if (r0 == 0) goto L46
            X.0GIE r4 = r0.getRetryController()
            if (r4 == 0) goto L46
            com.ss.android.ugc.aweme.servicimpl.aicreation.lora.AICreationLoraUploadResultActivity r3 = r6.this$0
            kotlin.jvm.internal.ALambdaS138S1200000_9 r2 = new kotlin.jvm.internal.ALambdaS138S1200000_9
            java.util.List<com.ss.android.ugc.aweme.aicreation.lora.AICreationLoraImageCheckResult> r1 = r6.$validResults
            r0 = 3
            r2.<init>(r3, r1, r7, r0)
            r4.LJ(r3, r2)
        L46:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L49:
            com.ss.android.ugc.aweme.servicimpl.aicreation.lora.AICreationLoraUploadResultActivity r1 = r6.this$0
            java.util.List<com.ss.android.ugc.aweme.aicreation.lora.AICreationLoraImageCheckResult> r0 = r6.$validResults
            r1.X3(r7, r0)
            goto L46
        L51:
            kotlin.ResultKt.throwOnFailure(r7)
            boolean r0 = com.ss.android.ugc.aweme.aigc.AigcUgcFusionMainConfig.LIZ()
            if (r0 == 0) goto L6e
            kotlinx.coroutines.CoroutineDispatcher r2 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO()
            com.ss.android.ugc.aweme.servicimpl.aicreation.lora.AICreationLoraUploadResultActivity$launchToEditActivity$1$path$1 r1 = new com.ss.android.ugc.aweme.servicimpl.aicreation.lora.AICreationLoraUploadResultActivity$launchToEditActivity$1$path$1
            java.util.List<com.ss.android.ugc.aweme.aicreation.lora.AICreationLoraImageCheckResult> r0 = r6.$validResults
            r1.<init>(r0, r4)
            r6.label = r3
            java.lang.Object r7 = kotlinx.coroutines.BuildersKt.withContext(r2, r1, r6)
            if (r7 != r5) goto Lf
            return r5
        L6e:
            java.util.List<com.ss.android.ugc.aweme.aicreation.lora.AICreationLoraImageCheckResult> r0 = r6.$validResults
            r1 = 0
            java.lang.Object r0 = r0.get(r1)
            com.ss.android.ugc.aweme.aicreation.lora.AICreationLoraImageCheckResult r0 = (com.ss.android.ugc.aweme.aicreation.lora.AICreationLoraImageCheckResult) r0
            java.lang.String r7 = r0.d
            X.0Tsv r0 = X.C2268221DjV.LIZ()
            com.ss.android.ugc.aweme.aigc.IAIGCMobService r0 = r0.LJJLIIIJJIZ()
            r0.LIZ(r1, r1, r3)
            goto L11
        L85:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.servicimpl.aicreation.lora.AICreationLoraUploadResultActivity$launchToEditActivity$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
