package com.ss.android.ugc.aweme.tools.infini.effect.ai;

import com.ss.android.ugc.aweme.draft.model.DraftDeleteFrom;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.tools.infini.effect.ai.UnifyAIGCEditTaskLogicComponent$clearPendingDeletionATTask$1", f = "UnifyAIGCEditTaskLogicComponent.kt", i = {0, 1}, l = {1218, 484}, m = "invokeSuspend", n = {"$this$withLock_u24default$iv", "$this$withLock_u24default$iv"}, s = {"L$0", "L$0"})
/* loaded from: classes2.dex */
public final class UnifyAIGCEditTaskLogicComponent$clearPendingDeletionATTask$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ DraftDeleteFrom $draftDeleteFrom;
    public final /* synthetic */ String $taskId;
    public Object L$0;
    public Object L$1;
    public Object L$2;
    public Object L$3;
    public int label;
    public final /* synthetic */ UnifyAIGCEditTaskLogicComponent this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UnifyAIGCEditTaskLogicComponent$clearPendingDeletionATTask$1(UnifyAIGCEditTaskLogicComponent unifyAIGCEditTaskLogicComponent, String str, DraftDeleteFrom draftDeleteFrom, Continuation<? super UnifyAIGCEditTaskLogicComponent$clearPendingDeletionATTask$1> continuation) {
        super(2, continuation);
        this.this$0 = unifyAIGCEditTaskLogicComponent;
        this.$taskId = str;
        this.$draftDeleteFrom = draftDeleteFrom;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new UnifyAIGCEditTaskLogicComponent$clearPendingDeletionATTask$1(this.this$0, this.$taskId, this.$draftDeleteFrom, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x009e  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r10) {
        /*
            r9 = this;
            java.lang.Object r8 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r9.label
            r0 = 1
            r7 = 2
            r3 = 0
            if (r1 == 0) goto L34
            if (r1 == r0) goto L22
            if (r1 != r7) goto L1a
            java.lang.Object r6 = r9.L$2
            com.ss.android.ugc.aweme.tools.infini.effect.ai.UnifyAIGCEditTaskLogicComponent r6 = (com.ss.android.ugc.aweme.tools.infini.effect.ai.UnifyAIGCEditTaskLogicComponent) r6
            java.lang.Object r4 = r9.L$1
            java.lang.Object r2 = r9.L$0
            kotlinx.coroutines.sync.Mutex r2 = (kotlinx.coroutines.sync.Mutex) r2
            goto L71
        L1a:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        L22:
            java.lang.Object r6 = r9.L$3
            com.ss.android.ugc.aweme.tools.infini.effect.ai.UnifyAIGCEditTaskLogicComponent r6 = (com.ss.android.ugc.aweme.tools.infini.effect.ai.UnifyAIGCEditTaskLogicComponent) r6
            java.lang.Object r5 = r9.L$2
            com.ss.android.ugc.aweme.draft.model.DraftDeleteFrom r5 = (com.ss.android.ugc.aweme.draft.model.DraftDeleteFrom) r5
            java.lang.Object r4 = r9.L$1
            java.lang.Object r2 = r9.L$0
            kotlinx.coroutines.sync.Mutex r2 = (kotlinx.coroutines.sync.Mutex) r2
            kotlin.ResultKt.throwOnFailure(r10)
            goto L50
        L34:
            kotlin.ResultKt.throwOnFailure(r10)
            com.ss.android.ugc.aweme.tools.infini.effect.ai.UnifyAIGCEditTaskLogicComponent r6 = r9.this$0
            kotlinx.coroutines.sync.Mutex r2 = r6.o
            java.lang.String r4 = r9.$taskId
            com.ss.android.ugc.aweme.draft.model.DraftDeleteFrom r5 = r9.$draftDeleteFrom
            r9.L$0 = r2
            r9.L$1 = r4
            r9.L$2 = r5
            r9.L$3 = r6
            r9.label = r0
            java.lang.Object r0 = r2.lock(r3, r9)
            if (r0 != r8) goto L50
            return r8
        L50:
            X.0Tsv r0 = X.C2268221DjV.LIZ()     // Catch: java.lang.Throwable -> La6
            X.0GDy r0 = r0.LJJJI()     // Catch: java.lang.Throwable -> La6
            X.0GFI r1 = r0.LIZ()     // Catch: java.lang.Throwable -> La6
            java.util.List r0 = kotlin.collections.CollectionsKt.listOf(r4)     // Catch: java.lang.Throwable -> La6
            r9.L$0 = r2     // Catch: java.lang.Throwable -> La6
            r9.L$1 = r4     // Catch: java.lang.Throwable -> La6
            r9.L$2 = r6     // Catch: java.lang.Throwable -> La6
            r9.L$3 = r3     // Catch: java.lang.Throwable -> La6
            r9.label = r7     // Catch: java.lang.Throwable -> La6
            java.lang.Object r0 = r1.LJFF(r0, r5)     // Catch: java.lang.Throwable -> La6
            if (r0 != r8) goto L74
            return r8
        L71:
            kotlin.ResultKt.throwOnFailure(r10)     // Catch: java.lang.Throwable -> La6
        L74:
            X.0Tsv r0 = X.C2268221DjV.LIZ()     // Catch: java.lang.Throwable -> La6
            com.ss.android.ugc.aweme.servicimpl.aicreation.queue.AICreationQueueServiceImpl r1 = r0.LJJLIL()     // Catch: java.lang.Throwable -> La6
            com.ss.android.ugc.aweme.shortvideo.editmodel.EditPageSlideEffectMobModel r0 = r6.d     // Catch: java.lang.Throwable -> La6
            com.ss.android.ugc.effectmanager.effect.model.Effect r0 = r0.getEffect()     // Catch: java.lang.Throwable -> La6
            if (r0 == 0) goto L9e
            java.lang.String r0 = X.C418540GMn.LJIIJ(r0)     // Catch: java.lang.Throwable -> La6
            if (r0 == 0) goto L9e
            int r0 = com.ss.android.ugc.aweme.shortvideo.editmodel.EditReportModelKt.aigcType(r0)     // Catch: java.lang.Throwable -> La6
        L8e:
            java.lang.Integer r0 = kotlin.coroutines.jvm.internal.Boxing.boxInt(r0)     // Catch: java.lang.Throwable -> La6
            kotlin.Pair r0 = kotlin.TuplesKt.to(r4, r0)     // Catch: java.lang.Throwable -> La6
            java.util.Map r0 = kotlin.collections.MapsKt.mapOf(r0)     // Catch: java.lang.Throwable -> La6
            r1.cancelRunningTasks(r0, r3)     // Catch: java.lang.Throwable -> La6
            goto La0
        L9e:
            r0 = -1
            goto L8e
        La0:
            r2.unlock(r3)
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        La6:
            r0 = move-exception
            r2.unlock(r3)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.tools.infini.effect.ai.UnifyAIGCEditTaskLogicComponent$clearPendingDeletionATTask$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
