package com.ss.android.ugc.aweme.challenge.record.actions;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.ss.android.ugc.aweme.challenge.record.actions.ChallengeRecordCusSame$action$2", f = "ChallengeRecordCusSame.kt", i = {}, l = {21}, m = "tryAction", n = {}, s = {})
/* loaded from: classes22.dex */
public final class ChallengeRecordCusSame$action$2$tryAction$1 extends ContinuationImpl {
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ ChallengeRecordCusSame$action$2 this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ChallengeRecordCusSame$action$2$tryAction$1(ChallengeRecordCusSame$action$2 challengeRecordCusSame$action$2, Continuation<? super ChallengeRecordCusSame$action$2$tryAction$1> continuation) {
        super(continuation);
        this.this$0 = challengeRecordCusSame$action$2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.LIZ(null, this);
    }
}
