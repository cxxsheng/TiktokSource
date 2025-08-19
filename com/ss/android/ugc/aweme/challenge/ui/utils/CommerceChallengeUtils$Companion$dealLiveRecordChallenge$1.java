package com.ss.android.ugc.aweme.challenge.ui.utils;

import com.ss.android.ugc.aweme.challenge.ui.utils.CommerceChallengeUtils;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.ss.android.ugc.aweme.challenge.ui.utils.CommerceChallengeUtils$Companion", f = "CommerceChallengeUtils.kt", i = {0, 0}, l = {93}, m = "dealLiveRecordChallenge", n = {"ameActivity", "challenge"}, s = {"L$0", "L$1"})
/* loaded from: classes22.dex */
public final class CommerceChallengeUtils$Companion$dealLiveRecordChallenge$1 extends ContinuationImpl {
    public Object L$0;
    public Object L$1;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ CommerceChallengeUtils.Companion this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CommerceChallengeUtils$Companion$dealLiveRecordChallenge$1(CommerceChallengeUtils.Companion companion, Continuation<? super CommerceChallengeUtils$Companion$dealLiveRecordChallenge$1> continuation) {
        super(continuation);
        this.this$0 = companion;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.LIZ(null, null, this);
    }
}
