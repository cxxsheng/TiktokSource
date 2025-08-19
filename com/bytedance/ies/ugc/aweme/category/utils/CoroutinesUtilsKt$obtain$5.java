package com.bytedance.ies.ugc.aweme.category.utils;

import kotlin.Result;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.bytedance.ies.ugc.aweme.category.utils.CoroutinesUtilsKt", f = "CoroutinesUtils.kt", i = {0}, l = {336}, m = "obtain", n = {"disposable$delegate"}, s = {"L$0"})
/* loaded from: classes6.dex */
public final class CoroutinesUtilsKt$obtain$5<T> extends ContinuationImpl {
    public Object L$0;
    public int label;
    public /* synthetic */ Object result;

    public CoroutinesUtilsKt$obtain$5(Continuation<? super CoroutinesUtilsKt$obtain$5> continuation) {
        super(continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        Object objLJI = CoroutinesUtilsKt.LJI(null, this);
        return objLJI == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objLJI : Result.m1865boximpl(objLJI);
    }
}
