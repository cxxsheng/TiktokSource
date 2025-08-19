package com.ss.android.ugc.aweme.challenge.record.actions;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.ss.android.ugc.aweme.challenge.record.actions.ChallengeRecordOpenMvDetail$action$1", f = "ChallengeRecordOpenMvDetail.kt", i = {0}, l = {24}, m = "tryAction", n = {"$this$Action"}, s = {"L$0"})
/* loaded from: classes22.dex */
public final class ChallengeRecordOpenMvDetail$action$1$tryAction$1 extends ContinuationImpl {
    public Object L$0;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ ChallengeRecordOpenMvDetail$action$1 this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ChallengeRecordOpenMvDetail$action$1$tryAction$1(ChallengeRecordOpenMvDetail$action$1 challengeRecordOpenMvDetail$action$1, Continuation<? super ChallengeRecordOpenMvDetail$action$1$tryAction$1> continuation) {
        super(continuation);
        this.this$0 = challengeRecordOpenMvDetail$action$1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.LIZ(null, this);
    }
}
