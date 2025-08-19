package com.ss.android.ugc.aweme.creation;

import com.ss.android.ugc.aweme.shortvideo.AVChallenge;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.ugc.aweme.creation.publish.PublishComposer;
import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.creation.ComposerExt$editModelAddChallenge$1", f = "ComposerExt.kt", i = {0, 1}, l = {228, 238}, m = "invokeSuspend", n = {"$this$launch", "fetchChallenge"}, s = {"L$0", "L$0"})
/* loaded from: classes5.dex */
public final class ComposerExt$editModelAddChallenge$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ Function2<AVChallenge, List<? extends AVChallenge>, Unit> $callback;
    public final /* synthetic */ VideoPublishEditModel $model;
    public final /* synthetic */ PublishComposer $this_editModelAddChallenge;
    public /* synthetic */ Object L$0;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ComposerExt$editModelAddChallenge$1(PublishComposer publishComposer, VideoPublishEditModel videoPublishEditModel, Function2<? super AVChallenge, ? super List<? extends AVChallenge>, Unit> function2, Continuation<? super ComposerExt$editModelAddChallenge$1> continuation) {
        super(2, continuation);
        this.$this_editModelAddChallenge = publishComposer;
        this.$model = videoPublishEditModel;
        this.$callback = function2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        ComposerExt$editModelAddChallenge$1 composerExt$editModelAddChallenge$1 = new ComposerExt$editModelAddChallenge$1(this.$this_editModelAddChallenge, this.$model, this.$callback, continuation);
        composerExt$editModelAddChallenge$1.L$0 = obj;
        return composerExt$editModelAddChallenge$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0088 A[LOOP:0: B:26:0x0082->B:28:0x0088, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00a7 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00a8  */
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
            if (r0 == 0) goto L26
            if (r0 == r3) goto L56
            if (r0 != r7) goto Lac
            java.lang.Object r1 = r8.L$0
            kotlin.ResultKt.throwOnFailure(r9)
        L13:
            java.util.List r9 = (java.util.List) r9
            com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel r0 = r8.$model
            java.util.List r0 = r0.getChallenges()
            r0.addAll(r9)
            kotlin.jvm.functions.Function2<com.ss.android.ugc.aweme.shortvideo.AVChallenge, java.util.List<? extends com.ss.android.ugc.aweme.shortvideo.AVChallenge>, kotlin.Unit> r0 = r8.$callback
            r0.invoke(r1, r9)
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L26:
            kotlin.ResultKt.throwOnFailure(r9)
            java.lang.Object r5 = r8.L$0
            kotlinx.coroutines.CoroutineScope r5 = (kotlinx.coroutines.CoroutineScope) r5
            com.ss.ugc.aweme.creation.publish.PublishComposer r0 = r8.$this_editModelAddChallenge
            com.ss.ugc.aweme.creation.publish.Challenge r0 = r0.getChallenge()
            r9 = 0
            if (r0 == 0) goto L68
            java.lang.String r0 = r0.getChallengeId()
            if (r0 == 0) goto L68
            kotlin.jvm.internal.ALambdaS896S0100000_12 r2 = new kotlin.jvm.internal.ALambdaS896S0100000_12
            com.ss.ugc.aweme.creation.publish.PublishComposer r1 = r8.$this_editModelAddChallenge
            r0 = 205(0xcd, float:2.87E-43)
            r2.<init>(r1, r0)
            kotlinx.coroutines.Deferred r0 = com.ss.android.ugc.aweme.creation.ComposerExt.LIZJ(r2, r5)
            if (r0 == 0) goto L68
            r8.L$0 = r5
            r8.label = r3
            java.lang.Object r9 = r0.await(r8)
            if (r9 != r6) goto L5d
            return r6
        L56:
            java.lang.Object r5 = r8.L$0
            kotlinx.coroutines.CoroutineScope r5 = (kotlinx.coroutines.CoroutineScope) r5
            kotlin.ResultKt.throwOnFailure(r9)
        L5d:
            if (r9 == 0) goto L68
            com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel r0 = r8.$model
            java.util.List r0 = r0.getChallenges()
            r0.add(r9)
        L68:
            java.util.List r0 = kotlin.collections.CollectionsKt.emptyList()
            java.util.List r4 = kotlin.collections.CollectionsKt.toMutableList(r0)
            com.ss.ugc.aweme.creation.publish.PublishComposer r0 = r8.$this_editModelAddChallenge
            com.ss.ugc.aweme.creation.publish.Challenge r0 = r0.getChallenge()
            if (r0 == 0) goto L9d
            java.util.List r0 = r0.getChallengeIdList()
            if (r0 == 0) goto L9d
            java.util.Iterator r3 = r0.iterator()
        L82:
            boolean r0 = r3.hasNext()
            if (r0 == 0) goto L9d
            java.lang.Object r2 = r3.next()
            java.lang.String r2 = (java.lang.String) r2
            kotlin.jvm.internal.ALambdaS63S1000000_12 r1 = new kotlin.jvm.internal.ALambdaS63S1000000_12
            r0 = 34
            r1.<init>(r2, r0)
            kotlinx.coroutines.Deferred r0 = com.ss.android.ugc.aweme.creation.ComposerExt.LIZJ(r1, r5)
            r4.add(r0)
            goto L82
        L9d:
            r8.L$0 = r9
            r8.label = r7
            java.lang.Object r0 = kotlinx.coroutines.AwaitKt.awaitAll(r4, r8)
            if (r0 != r6) goto La8
            return r6
        La8:
            r1 = r9
            r9 = r0
            goto L13
        Lac:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.creation.ComposerExt$editModelAddChallenge$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
