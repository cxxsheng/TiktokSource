package com.ss.android.ugc.aweme.im.business.sharemergepage.refresh;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.ss.android.ugc.aweme.im.business.sharemergepage.refresh.AwemeCoverRefresher", f = "AwemeCoverRefresher.kt", i = {0, 0, 0}, l = {77}, m = "updateAwemeStatus", n = {"msgAndAwemeIdList", "originMsgMap", "originMsg"}, s = {"L$0", "L$1", "L$2"})
/* loaded from: classes6.dex */
public final class AwemeCoverRefresher$updateAwemeStatus$1 extends ContinuationImpl {
    public Object L$0;
    public Object L$1;
    public Object L$2;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ AwemeCoverRefresher this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AwemeCoverRefresher$updateAwemeStatus$1(AwemeCoverRefresher awemeCoverRefresher, Continuation<? super AwemeCoverRefresher$updateAwemeStatus$1> continuation) {
        super(continuation);
        this.this$0 = awemeCoverRefresher;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.LIZJ(0L, null, null, null, this);
    }
}
