package com.ss.android.ugc.aweme.challenge.record.actions;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.ss.android.ugc.aweme.challenge.record.actions.ChallengeRecordOldMv$action$1", f = "ChallengeRecordOldMv.kt", i = {0, 0, 1, 2, 2}, l = {21, 29, 31}, m = "tryAction", n = {"this", "$this$Action", "$this$Action", "$this$Action", "builder"}, s = {"L$0", "L$1", "L$0", "L$0", "L$1"})
/* loaded from: classes22.dex */
public final class ChallengeRecordOldMv$action$1$tryAction$1 extends ContinuationImpl {
    public Object L$0;
    public Object L$1;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ ChallengeRecordOldMv$action$1 this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ChallengeRecordOldMv$action$1$tryAction$1(ChallengeRecordOldMv$action$1 challengeRecordOldMv$action$1, Continuation<? super ChallengeRecordOldMv$action$1$tryAction$1> continuation) {
        super(continuation);
        this.this$0 = challengeRecordOldMv$action$1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.LIZ(null, this);
    }
}
