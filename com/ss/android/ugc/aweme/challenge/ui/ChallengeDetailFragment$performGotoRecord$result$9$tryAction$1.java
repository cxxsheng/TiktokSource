package com.ss.android.ugc.aweme.challenge.ui;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.ss.android.ugc.aweme.challenge.ui.ChallengeDetailFragment$performGotoRecord$result$9", f = "ChallengeDetailFragment.kt", i = {0, 0}, l = {1207}, m = "tryAction", n = {"this", "builder"}, s = {"L$0", "L$1"})
/* loaded from: classes22.dex */
public final class ChallengeDetailFragment$performGotoRecord$result$9$tryAction$1 extends ContinuationImpl {
    public Object L$0;
    public Object L$1;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ ChallengeDetailFragment$performGotoRecord$result$9 this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ChallengeDetailFragment$performGotoRecord$result$9$tryAction$1(ChallengeDetailFragment$performGotoRecord$result$9 challengeDetailFragment$performGotoRecord$result$9, Continuation<? super ChallengeDetailFragment$performGotoRecord$result$9$tryAction$1> continuation) {
        super(continuation);
        this.this$0 = challengeDetailFragment$performGotoRecord$result$9;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.LIZ(null, this);
    }
}
