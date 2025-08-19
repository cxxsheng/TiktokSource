package com.ss.android.ugc.aweme.im.incentive_chat.impl.fake;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.ss.android.ugc.aweme.im.incentive_chat.impl.fake.IncentiveFakeNoticeHelper", f = "IncentiveFakeNoticeHelper.kt", i = {0, 0, 0, 1, 1, 2, 2, 4, 4}, l = {97, 102, 102, 102, 106, 106, 113}, m = "filteredByCondition", n = {"this", "conversation", "noticeType", "this", "conversation", "this", "conversation", "this", "conversation"}, s = {"L$0", "L$1", "I$0", "L$0", "L$1", "L$0", "L$1", "L$0", "L$1"})
/* loaded from: classes31.dex */
public final class IncentiveFakeNoticeHelper$filteredByCondition$1 extends ContinuationImpl {
    public int I$0;
    public Object L$0;
    public Object L$1;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ IncentiveFakeNoticeHelper this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public IncentiveFakeNoticeHelper$filteredByCondition$1(IncentiveFakeNoticeHelper incentiveFakeNoticeHelper, Continuation<? super IncentiveFakeNoticeHelper$filteredByCondition$1> continuation) {
        super(continuation);
        this.this$0 = incentiveFakeNoticeHelper;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.LIZJ(null, 0, null, this);
    }
}
