package com.ss.android.ugc.aweme.challenge.ui.utils;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.ss.android.ugc.aweme.challenge.ui.utils.CommerceChallengeUtils$Companion$gotoRecord$result$3", f = "CommerceChallengeUtils.kt", i = {0, 1}, l = {488, 349}, m = "tryAction", n = {"this", "builder"}, s = {"L$0", "L$2"})
/* loaded from: classes22.dex */
public final class CommerceChallengeUtils$Companion$gotoRecord$result$3$tryAction$1 extends ContinuationImpl {
    public Object L$0;
    public Object L$1;
    public Object L$2;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ CommerceChallengeUtils$Companion$gotoRecord$result$3 this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CommerceChallengeUtils$Companion$gotoRecord$result$3$tryAction$1(CommerceChallengeUtils$Companion$gotoRecord$result$3 commerceChallengeUtils$Companion$gotoRecord$result$3, Continuation<? super CommerceChallengeUtils$Companion$gotoRecord$result$3$tryAction$1> continuation) {
        super(continuation);
        this.this$0 = commerceChallengeUtils$Companion$gotoRecord$result$3;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.LIZ(null, this);
    }
}
