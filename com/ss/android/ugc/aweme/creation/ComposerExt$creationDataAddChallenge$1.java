package com.ss.android.ugc.aweme.creation;

import com.ss.android.ugc.aweme.shortvideo.AVChallenge;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.ugc.aweme.creation.publish.PublishComposer;
import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.creation.ComposerExt$creationDataAddChallenge$1", f = "ComposerExt.kt", i = {0, 1}, l = {268, 278}, m = "invokeSuspend", n = {"$this$launch", "fetchChallenge"}, s = {"L$0", "L$0"})
/* loaded from: classes5.dex */
public final class ComposerExt$creationDataAddChallenge$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ Function2<AVChallenge, List<? extends AVChallenge>, Unit> $callback;
    public final /* synthetic */ CreationData $creationData;
    public final /* synthetic */ PublishComposer $this_creationDataAddChallenge;
    public /* synthetic */ Object L$0;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ComposerExt$creationDataAddChallenge$1(PublishComposer publishComposer, CreationData creationData, Function2<? super AVChallenge, ? super List<? extends AVChallenge>, Unit> function2, Continuation<? super ComposerExt$creationDataAddChallenge$1> continuation) {
        super(2, continuation);
        this.$this_creationDataAddChallenge = publishComposer;
        this.$creationData = creationData;
        this.$callback = function2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        ComposerExt$creationDataAddChallenge$1 composerExt$creationDataAddChallenge$1 = new ComposerExt$creationDataAddChallenge$1(this.$this_creationDataAddChallenge, this.$creationData, this.$callback, continuation);
        composerExt$creationDataAddChallenge$1.L$0 = obj;
        return composerExt$creationDataAddChallenge$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0090 A[LOOP:0: B:26:0x008a->B:28:0x0090, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00af A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00b0  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r9) {
        /*
            r8 = this;
            java.lang.Object r6 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r8.label
            r7 = 2
            r3 = 1
            if (r0 == 0) goto L2a
            if (r0 == r3) goto L5a
            if (r0 != r7) goto Lb4
            java.lang.Object r1 = r8.L$0
            kotlin.ResultKt.throwOnFailure(r9)
        L13:
            java.util.List r9 = (java.util.List) r9
            com.ss.android.ugc.aweme.shortvideo.infini.CreationData r0 = r8.$creationData
            com.ss.android.ugc.aweme.shortvideo.editmodel.EditChallengeModel r0 = r0.getEditChallengeModel()
            java.util.List r0 = r0.getChallengeList()
            r0.addAll(r9)
            kotlin.jvm.functions.Function2<com.ss.android.ugc.aweme.shortvideo.AVChallenge, java.util.List<? extends com.ss.android.ugc.aweme.shortvideo.AVChallenge>, kotlin.Unit> r0 = r8.$callback
            r0.invoke(r1, r9)
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L2a:
            kotlin.ResultKt.throwOnFailure(r9)
            java.lang.Object r5 = r8.L$0
            kotlinx.coroutines.CoroutineScope r5 = (kotlinx.coroutines.CoroutineScope) r5
            com.ss.ugc.aweme.creation.publish.PublishComposer r0 = r8.$this_creationDataAddChallenge
            com.ss.ugc.aweme.creation.publish.Challenge r0 = r0.getChallenge()
            r9 = 0
            if (r0 == 0) goto L70
            java.lang.String r0 = r0.getChallengeId()
            if (r0 == 0) goto L70
            kotlin.jvm.internal.ALambdaS896S0100000_12 r2 = new kotlin.jvm.internal.ALambdaS896S0100000_12
            com.ss.ugc.aweme.creation.publish.PublishComposer r1 = r8.$this_creationDataAddChallenge
            r0 = 204(0xcc, float:2.86E-43)
            r2.<init>(r1, r0)
            kotlinx.coroutines.Deferred r0 = com.ss.android.ugc.aweme.creation.ComposerExt.LIZJ(r2, r5)
            if (r0 == 0) goto L70
            r8.L$0 = r5
            r8.label = r3
            java.lang.Object r9 = r0.await(r8)
            if (r9 != r6) goto L61
            return r6
        L5a:
            java.lang.Object r5 = r8.L$0
            kotlinx.coroutines.CoroutineScope r5 = (kotlinx.coroutines.CoroutineScope) r5
            kotlin.ResultKt.throwOnFailure(r9)
        L61:
            if (r9 == 0) goto L70
            com.ss.android.ugc.aweme.shortvideo.infini.CreationData r0 = r8.$creationData
            com.ss.android.ugc.aweme.shortvideo.editmodel.EditChallengeModel r0 = r0.getEditChallengeModel()
            java.util.List r0 = r0.getChallengeList()
            r0.add(r9)
        L70:
            java.util.List r0 = kotlin.collections.CollectionsKt.emptyList()
            java.util.List r4 = kotlin.collections.CollectionsKt.toMutableList(r0)
            com.ss.ugc.aweme.creation.publish.PublishComposer r0 = r8.$this_creationDataAddChallenge
            com.ss.ugc.aweme.creation.publish.Challenge r0 = r0.getChallenge()
            if (r0 == 0) goto La5
            java.util.List r0 = r0.getChallengeIdList()
            if (r0 == 0) goto La5
            java.util.Iterator r3 = r0.iterator()
        L8a:
            boolean r0 = r3.hasNext()
            if (r0 == 0) goto La5
            java.lang.Object r2 = r3.next()
            java.lang.String r2 = (java.lang.String) r2
            kotlin.jvm.internal.ALambdaS63S1000000_12 r1 = new kotlin.jvm.internal.ALambdaS63S1000000_12
            r0 = 33
            r1.<init>(r2, r0)
            kotlinx.coroutines.Deferred r0 = com.ss.android.ugc.aweme.creation.ComposerExt.LIZJ(r1, r5)
            r4.add(r0)
            goto L8a
        La5:
            r8.L$0 = r9
            r8.label = r7
            java.lang.Object r0 = kotlinx.coroutines.AwaitKt.awaitAll(r4, r8)
            if (r0 != r6) goto Lb0
            return r6
        Lb0:
            r1 = r9
            r9 = r0
            goto L13
        Lb4:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.creation.ComposerExt$creationDataAddChallenge$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
