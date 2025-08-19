package com.ss.android.ugc.aweme.im.streak.fake.process;

import X.C20582915Zg;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.ss.android.ugc.aweme.im.streak.fake.process.FakeValidChecker", f = "FakeValidChecker.kt", i = {0, 0, 0, 1, 1, 1, 1, 1}, l = {52, 55}, m = "serverControlEnabled", n = {"cid", "clearStore", "updateListener", "cid", "clearStore", "updateListener", "lastRequestInfo", "currentTime"}, s = {"L$0", "L$1", "L$2", "L$0", "L$1", "L$2", "L$3", "J$0"})
/* loaded from: classes38.dex */
public final class FakeValidChecker$serverControlEnabled$1<T> extends ContinuationImpl {
    public long J$0;
    public Object L$0;
    public Object L$1;
    public Object L$2;
    public Object L$3;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ C20582915Zg this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FakeValidChecker$serverControlEnabled$1(C20582915Zg c20582915Zg, Continuation<? super FakeValidChecker$serverControlEnabled$1> continuation) {
        super(continuation);
        this.this$0 = c20582915Zg;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.LIZIZ(null, null, null, this);
    }
}
