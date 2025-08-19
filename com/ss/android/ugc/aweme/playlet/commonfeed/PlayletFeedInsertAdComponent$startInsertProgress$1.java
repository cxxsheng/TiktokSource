package com.ss.android.ugc.aweme.playlet.commonfeed;

import com.ss.android.ugc.aweme.feed.model.Aweme;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.playlet.commonfeed.PlayletFeedInsertAdComponent$startInsertProgress$1", f = "PlayletFeedInsertAdComponent.kt", i = {0}, l = {321, 337}, m = "invokeSuspend", n = {"$this$launch"}, s = {"L$0"})
/* loaded from: classes6.dex */
public final class PlayletFeedInsertAdComponent$startInsertProgress$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ Aweme $anchorAweme;
    public final /* synthetic */ int $targetProgress;
    public /* synthetic */ Object L$0;
    public int label;
    public final /* synthetic */ PlayletFeedInsertAdComponent this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PlayletFeedInsertAdComponent$startInsertProgress$1(PlayletFeedInsertAdComponent playletFeedInsertAdComponent, int i, Aweme aweme, Continuation<? super PlayletFeedInsertAdComponent$startInsertProgress$1> continuation) {
        super(2, continuation);
        this.this$0 = playletFeedInsertAdComponent;
        this.$targetProgress = i;
        this.$anchorAweme = aweme;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        PlayletFeedInsertAdComponent$startInsertProgress$1 playletFeedInsertAdComponent$startInsertProgress$1 = new PlayletFeedInsertAdComponent$startInsertProgress$1(this.this$0, this.$targetProgress, this.$anchorAweme, continuation);
        playletFeedInsertAdComponent$startInsertProgress$1.L$0 = obj;
        return playletFeedInsertAdComponent$startInsertProgress$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x00bb  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00d2  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00da  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0052  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r19) {
        /*
            r18 = this;
            r6 = r19
            java.lang.Object r4 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            r5 = r18
            int r0 = r5.label
            java.lang.String r3 = "feipan"
            java.lang.String r2 = "PlayletFeedInsertAdComponent"
            r7 = 2
            r1 = 1
            if (r0 == 0) goto L55
            if (r0 == r1) goto Lcb
            if (r0 != r7) goto Lc3
            kotlin.ResultKt.throwOnFailure(r6)
        L19:
            X.0uAn r6 = (X.C1697780uAn) r6
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "startInsertProgress() --> predictResult: insert:"
            r1.append(r0)
            boolean r0 = r6.LIZIZ
            r1.append(r0)
            java.lang.String r0 = ", source:"
            r1.append(r0)
            java.lang.String r0 = r6.LIZ
            r1.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            com.bytedance.android.ug.Log.i(r2, r0)
            com.ss.android.ugc.aweme.playlet.commonfeed.PlayletFeedInsertAdComponent r2 = r5.this$0
            boolean r0 = r6.LIZIZ
            java.lang.String r1 = java.lang.String.valueOf(r0)
            java.lang.String r0 = "is_insert"
            kotlin.Pair r0 = kotlin.TuplesKt.to(r0, r1)
            kotlin.collections.MapsKt.mapOf(r0)
            r2.getClass()
            boolean r0 = r6.LIZIZ
            if (r0 != 0) goto Lbb
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L55:
            kotlin.ResultKt.throwOnFailure(r6)
            java.lang.Object r6 = r5.L$0
            com.ss.android.ugc.aweme.playlet.commonfeed.PlayletFeedInsertAdComponent r0 = r5.this$0
            boolean r0 = r0.LJLL()
            if (r0 == 0) goto Lae
            com.ss.android.ugc.aweme.payment.insert.PlayletInsertAdUnionHelper r0 = com.ss.android.ugc.aweme.payment.insert.PlayletInsertAdUnionHelper.LIZ
            X.13Ic r8 = new X.13Ic
            com.ss.android.ugc.aweme.playlet.commonfeed.PlayletFeedInsertAdComponent r7 = r5.this$0
            kotlin.Lazy r7 = r7.k
            java.lang.Object r7 = r7.getValue()
            java.lang.Boolean r7 = (java.lang.Boolean) r7
            boolean r9 = r7.booleanValue()
            com.ss.android.ugc.aweme.playlet.commonfeed.PlayletFeedInsertAdComponent r7 = r5.this$0
            kotlin.Lazy r7 = r7.l
            java.lang.Object r7 = r7.getValue()
            java.lang.Number r7 = (java.lang.Number) r7
            int r10 = r7.intValue()
            int r11 = r5.$targetProgress
            com.ss.android.ugc.aweme.playlet.commonfeed.PlayletFeedInsertAdComponent r7 = r5.this$0
            float r12 = r7.v
            com.ss.android.ugc.aweme.feed.model.Aweme r13 = r5.$anchorAweme
            java.lang.String r14 = r7.getEventType()
            com.ss.android.ugc.aweme.playlet.commonfeed.PlayletFeedInsertAdComponent r7 = r5.this$0
            java.lang.String r15 = r7.LJLJJLL()
            com.ss.android.ugc.aweme.playlet.commonfeed.PlayletFeedInsertAdComponent r7 = r5.this$0
            java.lang.String r16 = r7.LJLJI()
            if (r16 != 0) goto L9e
            java.lang.String r16 = ""
        L9e:
            java.lang.String r17 = ""
            r8.<init>(r9, r10, r11, r12, r13, r14, r15, r16, r17)
            r5.L$0 = r6
            r5.label = r1
            java.lang.Object r6 = r0.LJ(r8, r5)
            if (r6 != r4) goto Lce
            return r4
        Lae:
            com.ss.android.ugc.aweme.playlet.commonfeed.PlayletFeedInsertAdComponent r1 = r5.this$0
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r5.$anchorAweme
            r5.label = r7
            java.lang.Object r6 = r1.LJLLJ(r0, r5)
            if (r6 != r4) goto L19
            return r4
        Lbb:
            com.ss.android.ugc.aweme.playlet.commonfeed.PlayletFeedInsertAdComponent r0 = r5.this$0
            r0.LJZ(r3)
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        Lc3:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        Lcb:
            kotlin.ResultKt.throwOnFailure(r6)
        Lce:
            com.ss.android.ugc.aweme.feed.model.Aweme r6 = (com.ss.android.ugc.aweme.feed.model.Aweme) r6
            if (r6 == 0) goto Lda
            com.ss.android.ugc.aweme.playlet.commonfeed.PlayletFeedInsertAdComponent r0 = r5.this$0
            r0.LJLLI(r6, r3)
        Ld7:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        Lda:
            java.lang.String r0 = "startInsertProgress() --> union request ad null, return"
            com.bytedance.android.ug.Log.i(r2, r0)
            goto Ld7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.playlet.commonfeed.PlayletFeedInsertAdComponent$startInsertProgress$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
