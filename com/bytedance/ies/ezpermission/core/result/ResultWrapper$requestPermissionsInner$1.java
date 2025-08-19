package com.bytedance.ies.ezpermission.core.result;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.bytedance.ies.ezpermission.core.result.ResultWrapper", f = "ResultWrapper.kt", i = {0, 0, 0, 0, 1, 1, 1, 1}, l = {54, 55, 56}, m = "requestPermissionsInner", n = {"this", "permissions", "block", "cert", "this", "permissions", "block", "cert"}, s = {"L$0", "L$1", "L$2", "L$3", "L$0", "L$1", "L$2", "L$3"})
/* loaded from: classes5.dex */
public final class ResultWrapper$requestPermissionsInner$1 extends ContinuationImpl {
    public Object L$0;
    public Object L$1;
    public Object L$2;
    public Object L$3;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ ResultWrapper this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ResultWrapper$requestPermissionsInner$1(ResultWrapper resultWrapper, Continuation<? super ResultWrapper$requestPermissionsInner$1> continuation) {
        super(continuation);
        this.this$0 = resultWrapper;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.LIZ(null, null, null, this);
    }
}
