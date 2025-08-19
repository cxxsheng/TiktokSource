package com.ss.android.ugc.aweme.im.picker.data.repository;

import X.C0LU7;
import kotlin.Result;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.ss.android.ugc.aweme.im.picker.data.repository.BasePickerRepository", f = "BasePickerRepository.kt", i = {}, l = {83}, m = "checkAndRun-gIAlu-s", n = {}, s = {})
/* loaded from: classes6.dex */
public final class BasePickerRepository$checkAndRun$1<T> extends ContinuationImpl {
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ C0LU7<Object, Object> this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BasePickerRepository$checkAndRun$1(C0LU7<Object, Object> c0lu7, Continuation<? super BasePickerRepository$checkAndRun$1> continuation) {
        super(continuation);
        this.this$0 = c0lu7;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        Object objLIZ = this.this$0.LIZ(this, null);
        return objLIZ == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objLIZ : Result.m1865boximpl(objLIZ);
    }
}
