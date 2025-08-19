package com.ss.android.ugc.aweme.challenge.record.actions;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.ss.android.ugc.aweme.challenge.record.actions.ChallengeRecordLiveRecord$action$1", f = "ChallengeRecordLiveRecord.kt", i = {0}, l = {13}, m = "tryAction", n = {"$this$Action"}, s = {"L$0"})
/* loaded from: classes22.dex */
public final class ChallengeRecordLiveRecord$action$1$tryAction$1 extends ContinuationImpl {
    public Object L$0;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ ChallengeRecordLiveRecord$action$1 this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ChallengeRecordLiveRecord$action$1$tryAction$1(ChallengeRecordLiveRecord$action$1 challengeRecordLiveRecord$action$1, Continuation<? super ChallengeRecordLiveRecord$action$1$tryAction$1> continuation) {
        super(continuation);
        this.this$0 = challengeRecordLiveRecord$action$1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.LIZ(null, this);
    }
}
