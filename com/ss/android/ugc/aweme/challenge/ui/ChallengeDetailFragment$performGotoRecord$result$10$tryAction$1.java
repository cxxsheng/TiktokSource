package com.ss.android.ugc.aweme.challenge.ui;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.ss.android.ugc.aweme.challenge.ui.ChallengeDetailFragment$performGotoRecord$result$10", f = "ChallengeDetailFragment.kt", i = {}, l = {1216}, m = "tryAction", n = {}, s = {})
/* loaded from: classes22.dex */
public final class ChallengeDetailFragment$performGotoRecord$result$10$tryAction$1 extends ContinuationImpl {
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ ChallengeDetailFragment$performGotoRecord$result$10 this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ChallengeDetailFragment$performGotoRecord$result$10$tryAction$1(ChallengeDetailFragment$performGotoRecord$result$10 challengeDetailFragment$performGotoRecord$result$10, Continuation<? super ChallengeDetailFragment$performGotoRecord$result$10$tryAction$1> continuation) {
        super(continuation);
        this.this$0 = challengeDetailFragment$performGotoRecord$result$10;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.LIZ(null, this);
    }
}
