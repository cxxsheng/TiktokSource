package com.ss.android.ugc.aweme.challenge.utils;

import X.C415140G9l;
import androidx.core.view.MotionEventCompat;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.ss.android.ugc.aweme.challenge.utils.ChallengeRecordUtils", f = "ChallengeRecordUtils.kt", i = {0, 0}, l = {MotionEventCompat.AXIS_GENERIC_15, 56}, m = "performOpenRecordWithChallenge", n = {"activity", "enterFrom"}, s = {"L$0", "L$1"})
/* loaded from: classes2.dex */
public final class ChallengeRecordUtils$performOpenRecordWithChallenge$1 extends ContinuationImpl {
    public Object L$0;
    public Object L$1;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ C415140G9l this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ChallengeRecordUtils$performOpenRecordWithChallenge$1(C415140G9l c415140G9l, Continuation<? super ChallengeRecordUtils$performOpenRecordWithChallenge$1> continuation) {
        super(continuation);
        this.this$0 = c415140G9l;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.LIZIZ(null, null, null, this);
    }
}
