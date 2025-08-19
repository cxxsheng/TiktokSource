package com.bytedance.ies.ezpermission.core.result;

import com.ss.android.ugc.aweme.socialnotice.bean.BaseNotice;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.bytedance.ies.ezpermission.core.result.ResultWrapper", f = "ResultWrapper.kt", i = {0, 0, 0, 1, 1, 1}, l = {60, 61, BaseNotice.CREATOR}, m = "requestPermissionsInner", n = {"this", "permissions", "block", "this", "permissions", "block"}, s = {"L$0", "L$1", "L$2", "L$0", "L$1", "L$2"})
/* loaded from: classes5.dex */
public final class ResultWrapper$requestPermissionsInner$2 extends ContinuationImpl {
    public Object L$0;
    public Object L$1;
    public Object L$2;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ ResultWrapper this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ResultWrapper$requestPermissionsInner$2(ResultWrapper resultWrapper, Continuation<? super ResultWrapper$requestPermissionsInner$2> continuation) {
        super(continuation);
        this.this$0 = resultWrapper;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.LIZIZ(null, null, this);
    }
}
