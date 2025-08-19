package com.ss.android.ugc.aweme.serviceimpl;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.ss.android.ugc.aweme.serviceimpl.CreativeEditServiceImpl", f = "CreativeEditServiceImpl.kt", i = {0, 0, 0, 0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 1, 1, 1, 2, 2, 2, 2, 2, 2, 2, 3, 3, 3, 3, 3}, l = {648, 662, 722, 734}, m = "getRecommendCoverByServer", n = {"this", "session", "createId", "callback", "realDuration", "mobBean", "timeStamp", "videoWidth", "videoHeight", "this", "session", "createId", "callback", "realDuration", "mobBean", "timeStamp", "videoWidth", "videoHeight", "this", "createId", "callback", "realDuration", "mobBean", "recommendCoverBean", "it", "this", "createId", "callback", "realDuration", "mobBean"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "I$0", "I$1", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "I$0", "I$1", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$0", "L$1", "L$2", "L$3", "L$4"})
/* loaded from: classes11.dex */
public final class CreativeEditServiceImpl$getRecommendCoverByServer$1 extends ContinuationImpl {
    public int I$0;
    public int I$1;
    public Object L$0;
    public Object L$1;
    public Object L$2;
    public Object L$3;
    public Object L$4;
    public Object L$5;
    public Object L$6;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ CreativeEditServiceImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CreativeEditServiceImpl$getRecommendCoverByServer$1(CreativeEditServiceImpl creativeEditServiceImpl, Continuation<? super CreativeEditServiceImpl$getRecommendCoverByServer$1> continuation) {
        super(continuation);
        this.this$0 = creativeEditServiceImpl;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.LJJLIIIJILLIZJL(null, 0, 0, 0, null, null, this);
    }
}
