package com.bytedance.ies.ugc.aweme.category.utils;

import kotlin.Result;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.bytedance.ies.ugc.aweme.category.utils.CoroutinesUtilsKt", f = "CoroutinesUtils.kt", i = {}, l = {249}, m = "suspendCoroutineSafely", n = {}, s = {})
/* loaded from: classes6.dex */
public final class CoroutinesUtilsKt$suspendCoroutineSafely$1<T> extends ContinuationImpl {
    public int label;
    public /* synthetic */ Object result;

    public CoroutinesUtilsKt$suspendCoroutineSafely$1(Continuation<? super CoroutinesUtilsKt$suspendCoroutineSafely$1> continuation) {
        super(continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        Object objLJIILJJIL = CoroutinesUtilsKt.LJIILJJIL(this, null);
        return objLJIILJJIL == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objLJIILJJIL : Result.m1865boximpl(objLJIILJJIL);
    }
}
