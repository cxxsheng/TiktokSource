package com.ss.android.ugc.aweme.tools.infini.exit.v2.exitactiondescriptorproducer;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.tools.infini.exit.v2.exitactiondescriptorproducer.UnifyAIGCLoadingActionDescriptorProducer$deleteAITask$1$1", f = "UnifyAIGCLoadingActionDescriptorProducer.kt", i = {}, l = {309, 314}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes2.dex */
public final class UnifyAIGCLoadingActionDescriptorProducer$deleteAITask$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ String $taskId;
    public int label;
    public final /* synthetic */ UnifyAIGCLoadingActionDescriptorProducer this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UnifyAIGCLoadingActionDescriptorProducer$deleteAITask$1$1(String str, UnifyAIGCLoadingActionDescriptorProducer unifyAIGCLoadingActionDescriptorProducer, Continuation<? super UnifyAIGCLoadingActionDescriptorProducer$deleteAITask$1$1> continuation) {
        super(2, continuation);
        this.$taskId = str;
        this.this$0 = unifyAIGCLoadingActionDescriptorProducer;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new UnifyAIGCLoadingActionDescriptorProducer$deleteAITask$1$1(this.$taskId, this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0069  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x007d  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r7) {
        /*
            r6 = this;
            java.lang.Object r3 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r6.label
            r4 = 2
            r5 = 1
            if (r0 == 0) goto L7f
            if (r0 == r5) goto L9f
            if (r0 != r4) goto Lcd
            kotlin.ResultKt.throwOnFailure(r7)
        L11:
            X.0Tsv r0 = X.C2268221DjV.LIZ()
            com.ss.android.ugc.aweme.servicimpl.aicreation.queue.AICreationQueueServiceImpl r3 = r0.LJJLIL()
            java.lang.String r1 = r6.$taskId
            com.ss.android.ugc.aweme.tools.infini.exit.v2.exitactiondescriptorproducer.UnifyAIGCLoadingActionDescriptorProducer r0 = r6.this$0
            X.0Tfu r0 = r0.g
            java.util.List r0 = r0.LJJIJLIJ()
            java.lang.Object r0 = kotlin.collections.CollectionsKt.firstOrNull(r0)
            X.0SwN r0 = (X.InterfaceC741680SwN) r0
            if (r0 == 0) goto L7d
            com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackData r0 = r0.getData()
            if (r0 == 0) goto L7d
            com.ss.android.ugc.aweme.shortvideo.infini.InfiniEditEffectData r0 = r0.getEditPageEffectData()
            if (r0 == 0) goto L7d
            com.ss.android.ugc.aweme.shortvideo.editmodel.EditPageSlideEffectMobModel r0 = r0.getEditPageSlideEffectMobModel()
            if (r0 == 0) goto L7d
            com.ss.android.ugc.effectmanager.effect.model.Effect r0 = r0.getEffect()
            if (r0 == 0) goto L7d
            java.lang.String r0 = X.C418540GMn.LJIIJ(r0)
            if (r0 == 0) goto L7d
            int r0 = com.ss.android.ugc.aweme.shortvideo.editmodel.EditReportModelKt.aigcType(r0)
        L4d:
            java.lang.Integer r0 = kotlin.coroutines.jvm.internal.Boxing.boxInt(r0)
            kotlin.Pair r0 = kotlin.TuplesKt.to(r1, r0)
            java.util.Map r2 = kotlin.collections.MapsKt.mapOf(r0)
            com.ss.android.ugc.aweme.tools.infini.exit.v2.exitactiondescriptorproducer.UnifyAIGCLoadingActionDescriptorProducer r0 = r6.this$0
            com.ss.android.ugc.aweme.shortvideo.infini.CreationData r0 = r0.LJ()
            com.ss.android.ugc.aweme.shortvideo.editmodel.EditContextModel r0 = r0.getEditContextModel()
            java.lang.String r1 = r0.getCreationId()
            if (r1 != 0) goto L6d
            java.lang.String r1 = X.C500380Jd3.LIZ()
        L6d:
            java.lang.String r0 = ""
            kotlin.Pair r0 = kotlin.TuplesKt.to(r1, r0)
            java.util.Map r0 = kotlin.collections.MapsKt.mapOf(r0)
            r3.cancelRunningTasks(r2, r0)
        L7a:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L7d:
            r0 = -1
            goto L4d
        L7f:
            kotlin.ResultKt.throwOnFailure(r7)
            X.0Tsv r0 = X.C2268221DjV.LIZ()
            X.0GDy r0 = r0.LJJJI()
            X.0GFI r2 = r0.LIZ()
            java.lang.String r0 = r6.$taskId
            java.util.List r1 = kotlin.collections.CollectionsKt.listOf(r0)
            com.ss.android.ugc.aweme.aicreation.lora.AITaskDeleteScene r0 = com.ss.android.ugc.aweme.aicreation.lora.AITaskDeleteScene.Loading
            r6.label = r5
            java.lang.Object r7 = r2.LIZJ(r1, r0, r6)
            if (r7 != r3) goto La2
            return r3
        L9f:
            kotlin.ResultKt.throwOnFailure(r7)
        La2:
            java.lang.Boolean r7 = (java.lang.Boolean) r7
            boolean r1 = r7.booleanValue()
            boolean r0 = com.ss.android.ugc.aweme.property.AICreationCancelInProgressTask.LIZIZ()
            if (r0 == 0) goto L7a
            if (r1 == 0) goto L7a
            X.0Tsv r0 = X.C2268221DjV.LIZ()
            X.0GDy r0 = r0.LJJJI()
            X.0GFI r2 = r0.LIZ()
            java.lang.String r0 = r6.$taskId
            java.util.List r1 = kotlin.collections.CollectionsKt.listOf(r0)
            com.ss.android.ugc.aweme.draft.model.DraftDeleteFrom r0 = com.ss.android.ugc.aweme.draft.model.DraftDeleteFrom.AI_LOADING
            r6.label = r4
            java.lang.Object r0 = r2.LJFF(r1, r0)
            if (r0 != r3) goto L11
            return r3
        Lcd:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.tools.infini.exit.v2.exitactiondescriptorproducer.UnifyAIGCLoadingActionDescriptorProducer$deleteAITask$1$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
