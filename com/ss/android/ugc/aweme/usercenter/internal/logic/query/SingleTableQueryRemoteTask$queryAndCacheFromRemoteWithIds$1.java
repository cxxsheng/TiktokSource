package com.ss.android.ugc.aweme.usercenter.internal.logic.query;

import androidx.core.view.MotionEventCompat;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.ss.android.ugc.aweme.usercenter.internal.logic.query.SingleTableQueryRemoteTask", f = "SingleTableQueryRemoteTask.kt", i = {0}, l = {MotionEventCompat.AXIS_GENERIC_8}, m = "queryAndCacheFromRemoteWithIds", n = {"this"}, s = {"L$0"})
/* loaded from: classes54.dex */
public final class SingleTableQueryRemoteTask$queryAndCacheFromRemoteWithIds$1 extends ContinuationImpl {
    public Object L$0;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ SingleTableQueryRemoteTask this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SingleTableQueryRemoteTask$queryAndCacheFromRemoteWithIds$1(SingleTableQueryRemoteTask singleTableQueryRemoteTask, Continuation<? super SingleTableQueryRemoteTask$queryAndCacheFromRemoteWithIds$1> continuation) {
        super(continuation);
        this.this$0 = singleTableQueryRemoteTask;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.LIZIZ(null, null, this);
    }
}
