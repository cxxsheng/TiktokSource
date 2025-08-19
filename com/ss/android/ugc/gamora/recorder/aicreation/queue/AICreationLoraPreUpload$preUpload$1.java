package com.ss.android.ugc.gamora.recorder.aicreation.queue;

import com.ss.android.ugc.aweme.aicreation.lora.AICreationLoraImageCheckResult;
import com.ss.android.ugc.aweme.im.service.experiment.IMOptSubThreadExperiment;
import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.gamora.recorder.aicreation.queue.AICreationLoraPreUpload$preUpload$1", f = "AICreationLoraPreUpload.kt", i = {}, l = {60, IMOptSubThreadExperiment.ALL_OPEN}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes2.dex */
public final class AICreationLoraPreUpload$preUpload$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ List<AICreationLoraImageCheckResult> $willUpload;
    public Object L$0;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AICreationLoraPreUpload$preUpload$1(List<AICreationLoraImageCheckResult> list, Continuation<? super AICreationLoraPreUpload$preUpload$1> continuation) {
        super(2, continuation);
        this.$willUpload = list;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new AICreationLoraPreUpload$preUpload$1(this.$willUpload, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x006f  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r9) {
        /*
            r8 = this;
            java.lang.Object r4 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r8.label
            r5 = 2
            r6 = 1
            if (r0 == 0) goto L14
            if (r0 == r6) goto L5a
            if (r0 != r5) goto Ld4
            kotlin.ResultKt.throwOnFailure(r9)
        L11:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L14:
            kotlin.ResultKt.throwOnFailure(r9)
            kotlin.Lazy r0 = com.ss.android.ugc.aweme.property.AICreationLoraUploadShortLength.LIZJ
            java.lang.Object r0 = r0.getValue()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 == 0) goto L46
            java.util.List<com.ss.android.ugc.aweme.aicreation.lora.AICreationLoraImageCheckResult> r3 = r8.$willUpload
            r0 = 608(0x260, float:8.52E-43)
            kotlin.jvm.internal.AFLambdaS362S0000000_9 r2 = kotlin.jvm.internal.AFLambdaS362S0000000_9.get$arr$(r0)
            kotlin.jvm.internal.AFLambdaS362S0000000_9 r2 = (kotlin.jvm.internal.AFLambdaS362S0000000_9) r2
            r0 = 79
            kotlin.jvm.internal.AFLambdaS422S0000000_9 r1 = kotlin.jvm.internal.AFLambdaS422S0000000_9.get$arr$(r0)
            kotlin.jvm.internal.AFLambdaS422S0000000_9 r1 = (kotlin.jvm.internal.AFLambdaS422S0000000_9) r1
            kotlin.Lazy r0 = com.ss.android.ugc.aweme.property.AICreationLoraUploadShortLength.LIZLLL
            java.lang.Object r0 = r0.getValue()
            java.lang.Number r0 = (java.lang.Number) r0
            int r0 = r0.intValue()
            X.C0GHY.LIZ(r3, r2, r1, r0)
        L46:
            com.ss.android.ugc.gamora.recorder.aicreation.queue.AICreationLoraPreUpload r1 = com.ss.android.ugc.gamora.recorder.aicreation.queue.AICreationLoraPreUpload.LIZ
            r1.getClass()
            com.ss.android.ugc.aweme.shortvideo.UploadAIGCConfig r0 = com.ss.android.ugc.gamora.recorder.aicreation.queue.AICreationLoraPreUpload.LJ
            if (r0 != 0) goto L66
            r8.L$0 = r1
            r8.label = r6
            java.lang.Object r9 = com.ss.android.ugc.gamora.recorder.aicreation.queue.AICreationLoraPreUploadKt.LIZ(r8)
            if (r9 != r4) goto L5f
            return r4
        L5a:
            java.lang.Object r1 = r8.L$0
            kotlin.ResultKt.throwOnFailure(r9)
        L5f:
            com.ss.android.ugc.aweme.shortvideo.UploadAIGCConfig r9 = (com.ss.android.ugc.aweme.shortvideo.UploadAIGCConfig) r9
            r1.getClass()
            com.ss.android.ugc.gamora.recorder.aicreation.queue.AICreationLoraPreUpload.LJ = r9
        L66:
            com.ss.android.ugc.gamora.recorder.aicreation.queue.AICreationLoraPreUpload r0 = com.ss.android.ugc.gamora.recorder.aicreation.queue.AICreationLoraPreUpload.LIZ
            r0.getClass()
            com.ss.android.ugc.aweme.shortvideo.UploadAIGCConfig r7 = com.ss.android.ugc.gamora.recorder.aicreation.queue.AICreationLoraPreUpload.LJ
            if (r7 == 0) goto L11
            java.util.List<com.ss.android.ugc.aweme.aicreation.lora.AICreationLoraImageCheckResult> r3 = r8.$willUpload
            r0 = 0
            r8.L$0 = r0
            r8.label = r5
            kotlin.coroutines.SafeContinuation r6 = new kotlin.coroutines.SafeContinuation
            kotlin.coroutines.Continuation r0 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt.intercepted(r8)
            r6.<init>(r0)
            X.0wDM r2 = X.C1776250wDM.LIZIZ
            java.lang.String r1 = "ai_creation_async"
            java.lang.String r0 = "lora queue preupload start..."
            X.C1G59.LJIILJJIL(r2, r1, r0)
            java.util.ArrayList r5 = new java.util.ArrayList
            r0 = 10
            int r0 = kotlin.collections.CollectionsKt.collectionSizeOrDefault(r3, r0)
            r5.<init>(r0)
            java.util.Iterator r1 = r3.iterator()
        L97:
            boolean r0 = r1.hasNext()
            if (r0 == 0) goto La9
            java.lang.Object r0 = r1.next()
            com.ss.android.ugc.aweme.aicreation.lora.AICreationLoraImageCheckResult r0 = (com.ss.android.ugc.aweme.aicreation.lora.AICreationLoraImageCheckResult) r0
            java.lang.String r0 = r0.d
            r5.add(r0)
            goto L97
        La9:
            long r1 = java.lang.System.currentTimeMillis()
            X.0Knz r3 = new X.0Knz
            r3.<init>()
            java.util.ArrayList<X.0Knz> r0 = com.ss.android.ugc.gamora.recorder.aicreation.queue.AICreationLoraPreUpload.LIZLLL
            r0.add(r3)
            java.util.ArrayList<java.lang.String> r0 = com.ss.android.ugc.gamora.recorder.aicreation.queue.AICreationLoraPreUpload.LIZJ
            r0.addAll(r5)
            com.ss.android.ugc.gamora.recorder.aicreation.queue.AICreationLoraPreUpload$uploadImages$2$1 r0 = new com.ss.android.ugc.gamora.recorder.aicreation.queue.AICreationLoraPreUpload$uploadImages$2$1
            r0.<init>()
            r3.LIZIZ(r5, r7, r0)
            java.lang.Object r1 = r6.getOrThrow()
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            if (r1 != r0) goto Ld1
            kotlin.coroutines.jvm.internal.DebugProbesKt.probeCoroutineSuspended(r8)
        Ld1:
            if (r1 != r4) goto L11
            return r4
        Ld4:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.gamora.recorder.aicreation.queue.AICreationLoraPreUpload$preUpload$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
