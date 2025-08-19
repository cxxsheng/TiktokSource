package com.ss.android.ugc.aweme.homepage.touch;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.ss.android.ugc.aweme.homepage.touch.MsgReachFetcher", f = "MsgReachFetcher.kt", i = {0, 0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 1}, l = {592, 593}, m = "buildRequestBody", n = {"this", "trigger", "uid", "data", "excludedScenes", "recallScenes", "mrContext", "this", "trigger", "uid", "data", "excludedScenes", "recallScenes", "mrContext"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6"})
/* loaded from: classes17.dex */
public final class MsgReachFetcher$buildRequestBody$1 extends ContinuationImpl {
    public Object L$0;
    public Object L$1;
    public Object L$2;
    public Object L$3;
    public Object L$4;
    public Object L$5;
    public Object L$6;
    public Object L$7;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ MsgReachFetcher this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MsgReachFetcher$buildRequestBody$1(MsgReachFetcher msgReachFetcher, Continuation<? super MsgReachFetcher$buildRequestBody$1> continuation) {
        super(continuation);
        this.this$0 = msgReachFetcher;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.LIZIZ(null, null, null, null, null, null, this);
    }
}
