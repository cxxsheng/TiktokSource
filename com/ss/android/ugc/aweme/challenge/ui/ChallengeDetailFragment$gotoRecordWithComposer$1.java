package com.ss.android.ugc.aweme.challenge.ui;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.ss.android.ugc.aweme.challenge.ui.ChallengeDetailFragment", f = "ChallengeDetailFragment.kt", i = {0, 0}, l = {1048}, m = "gotoRecordWithComposer", n = {"ameActivity", "creation"}, s = {"L$0", "L$1"})
/* loaded from: classes22.dex */
public final class ChallengeDetailFragment$gotoRecordWithComposer$1 extends ContinuationImpl {
    public Object L$0;
    public Object L$1;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ ChallengeDetailFragment this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ChallengeDetailFragment$gotoRecordWithComposer$1(ChallengeDetailFragment challengeDetailFragment, Continuation<? super ChallengeDetailFragment$gotoRecordWithComposer$1> continuation) {
        super(continuation);
        this.this$0 = challengeDetailFragment;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.GV(null, this);
    }
}
