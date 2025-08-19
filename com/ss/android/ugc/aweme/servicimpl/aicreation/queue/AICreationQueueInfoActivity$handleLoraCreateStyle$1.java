package com.ss.android.ugc.aweme.servicimpl.aicreation.queue;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.servicimpl.aicreation.queue.AICreationQueueInfoActivity$handleLoraCreateStyle$1", f = "AICreationQueueInfoActivity.kt", i = {1, 1}, l = {348, 350, 355}, m = "invokeSuspend", n = {"effect", "startTime"}, s = {"L$0", "J$0"})
/* loaded from: classes2.dex */
public final class AICreationQueueInfoActivity$handleLoraCreateStyle$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ Float $deviceScore;
    public final /* synthetic */ String $stickerId;
    public long J$0;
    public Object L$0;
    public int label;
    public final /* synthetic */ AICreationQueueInfoActivity this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AICreationQueueInfoActivity$handleLoraCreateStyle$1(AICreationQueueInfoActivity aICreationQueueInfoActivity, String str, Float f, Continuation<? super AICreationQueueInfoActivity$handleLoraCreateStyle$1> continuation) {
        super(2, continuation);
        this.this$0 = aICreationQueueInfoActivity;
        this.$stickerId = str;
        this.$deviceScore = f;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new AICreationQueueInfoActivity$handleLoraCreateStyle$1(this.this$0, this.$stickerId, this.$deviceScore, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x003e  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x004c  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0068 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0069  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x006b  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x007a  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0086  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00a8  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00c5 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00c8  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00cb  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00ce  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r27) {
        /*
            r26 = this;
            r7 = r27
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            r2 = r26
            int r0 = r2.label
            r5 = 3
            r8 = 2
            r3 = 1
            r15 = 0
            if (r0 == 0) goto L1c
            if (r0 == r3) goto L30
            if (r0 == r8) goto L6d
            if (r0 != r5) goto Ld1
            kotlin.ResultKt.throwOnFailure(r7)
        L19:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L1c:
            kotlin.ResultKt.throwOnFailure(r7)
            com.ss.android.ugc.aweme.servicimpl.aicreation.queue.AICreationQueueInfoActivity r0 = r2.this$0
            com.ss.android.ugc.effectmanager.effect.model.Effect r7 = r0.d
            if (r7 != 0) goto L35
            java.lang.String r0 = r2.$stickerId
            r2.label = r3
            java.lang.Object r7 = com.ss.android.ugc.aweme.servicimpl.aicreation.queue.AICreationQueueInfoActivity.a4(r0, r2)
            if (r7 != r1) goto L33
            return r1
        L30:
            kotlin.ResultKt.throwOnFailure(r7)
        L33:
            com.ss.android.ugc.effectmanager.effect.model.Effect r7 = (com.ss.android.ugc.effectmanager.effect.model.Effect) r7
        L35:
            r0 = r7
            long r3 = java.lang.System.currentTimeMillis()
            com.ss.android.ugc.aweme.aicreation.lora.AICreationLoraRequestApi$Companion r9 = com.ss.android.ugc.aweme.aicreation.lora.AICreationLoraRequestApi.LIZ
            if (r0 == 0) goto L6b
            java.lang.String r10 = X.C418540GMn.LJIJ(r0)
        L42:
            java.lang.String r11 = r2.$stickerId
            java.lang.Float r6 = r2.$deviceScore
            java.lang.String r12 = java.lang.String.valueOf(r6)
            if (r0 == 0) goto L69
            boolean r6 = X.C418540GMn.LJJJIL(r0)
            java.lang.Boolean r13 = kotlin.coroutines.jvm.internal.Boxing.boxBoolean(r6)
        L54:
            r2.L$0 = r0
            r2.J$0 = r3
            r2.label = r8
            java.lang.Boolean r14 = java.lang.Boolean.FALSE
            r16 = r14
            r17 = r15
            r18 = r2
            java.lang.Object r7 = r9.LIZIZ(r10, r11, r12, r13, r14, r15, r16, r17, r18)
            if (r7 != r1) goto L76
            return r1
        L69:
            r13 = r15
            goto L54
        L6b:
            r10 = r15
            goto L42
        L6d:
            long r3 = r2.J$0
            java.lang.Object r0 = r2.L$0
            com.ss.android.ugc.effectmanager.effect.model.Effect r0 = (com.ss.android.ugc.effectmanager.effect.model.Effect) r0
            kotlin.ResultKt.throwOnFailure(r7)
        L76:
            com.ss.android.ugc.aweme.aigc_kmp.server.model.AiProfileTaskResponse r7 = (com.ss.android.ugc.aweme.aigc_kmp.server.model.AiProfileTaskResponse) r7
            if (r7 == 0) goto Lce
            int r6 = r7.getStatusCodeImpl()
            java.lang.Integer r18 = kotlin.coroutines.jvm.internal.Boxing.boxInt(r6)
        L82:
            java.lang.String r8 = r2.$stickerId
            if (r7 == 0) goto Lcb
            com.ss.android.ugc.aweme.aigc_kmp.server.model.AiPortraitTaskStruct r6 = r7.getTaskImpl()
            if (r6 == 0) goto Lcb
            java.lang.Integer r20 = r6.getTaskStatusImpl()
        L90:
            r22 = 0
            if (r7 == 0) goto Lc8
            com.ss.android.ugc.aweme.aigc_kmp.server.model.AiPortraitTaskStruct r6 = r7.getTaskImpl()
            if (r6 == 0) goto Lc8
            int r21 = r6.getWaitingMinutesImpl()
        L9e:
            java.lang.Boolean r23 = kotlin.coroutines.jvm.internal.Boxing.boxBoolean(r22)
            com.ss.android.ugc.aweme.servicimpl.aicreation.queue.AICreationQueueInfoActivity r6 = r2.this$0
            java.lang.String r6 = r6.j
            if (r6 != 0) goto Lae
            if (r0 == 0) goto Lc6
            java.lang.String r6 = X.C418540GMn.LJIIJ(r0)
        Lae:
            r19 = r8
            r24 = r22
            r25 = r6
            r16 = r3
            X.C0GH7.LIZ(r16, r18, r19, r20, r21, r22, r23, r24, r25)
            com.ss.android.ugc.aweme.servicimpl.aicreation.queue.AICreationQueueInfoActivity r3 = r2.this$0
            r2.L$0 = r15
            r2.label = r5
            java.lang.Object r0 = r3.c4(r7, r0, r15, r2)
            if (r0 != r1) goto L19
            return r1
        Lc6:
            r6 = r15
            goto Lae
        Lc8:
            r21 = -1
            goto L9e
        Lcb:
            r20 = r15
            goto L90
        Lce:
            r18 = r15
            goto L82
        Ld1:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.servicimpl.aicreation.queue.AICreationQueueInfoActivity$handleLoraCreateStyle$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
