package com.ss.android.ugc.aweme.playlet.feed.leftabove.entrancebutton;

import X.C1101460eez;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

@DebugMetadata(c = "com.ss.android.ugc.aweme.playlet.feed.leftabove.entrancebutton.FeedPlayletInnerEntrancePresenter$onAsyncBind$1$1", f = "FeedPlayletInnerEntrancePresenter.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes19.dex */
public final class FeedPlayletInnerEntrancePresenter$onAsyncBind$1$1 extends SuspendLambda implements Function2<C1101460eez, Continuation<? super Unit>, Object> {
    public /* synthetic */ Object L$0;
    public int label;
    public final /* synthetic */ FeedPlayletInnerEntrancePresenter this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FeedPlayletInnerEntrancePresenter$onAsyncBind$1$1(FeedPlayletInnerEntrancePresenter feedPlayletInnerEntrancePresenter, Continuation<? super FeedPlayletInnerEntrancePresenter$onAsyncBind$1$1> continuation) {
        super(2, continuation);
        this.this$0 = feedPlayletInnerEntrancePresenter;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        FeedPlayletInnerEntrancePresenter$onAsyncBind$1$1 feedPlayletInnerEntrancePresenter$onAsyncBind$1$1 = new FeedPlayletInnerEntrancePresenter$onAsyncBind$1$1(this.this$0, continuation);
        feedPlayletInnerEntrancePresenter$onAsyncBind$1$1.L$0 = obj;
        return feedPlayletInnerEntrancePresenter$onAsyncBind$1$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(C1101460eez c1101460eez, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(c1101460eez, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x003e A[PHI: r1
      0x003e: PHI (r1v13 java.lang.String) = (r1v1 java.lang.String), (r1v14 java.lang.String) binds: [B:19:0x003c, B:17:0x0039] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0042 A[PHI: r1
      0x0042: PHI (r1v12 java.lang.String) = (r1v1 java.lang.String), (r1v13 java.lang.String) binds: [B:19:0x003c, B:21:0x0040] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r12) {
        /*
            Method dump skipped, instructions count: 285
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.playlet.feed.leftabove.entrancebutton.FeedPlayletInnerEntrancePresenter$onAsyncBind$1$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
