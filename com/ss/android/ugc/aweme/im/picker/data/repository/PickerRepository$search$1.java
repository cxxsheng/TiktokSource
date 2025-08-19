package com.ss.android.ugc.aweme.im.picker.data.repository;

import kotlin.Result;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.ss.android.ugc.aweme.im.picker.data.repository.PickerRepository", f = "PickerRepository.kt", i = {}, l = {70}, m = "search-BWLJW6A", n = {}, s = {})
/* loaded from: classes6.dex */
public final class PickerRepository$search$1 extends ContinuationImpl {
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ PickerRepository this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PickerRepository$search$1(PickerRepository pickerRepository, Continuation<? super PickerRepository$search$1> continuation) {
        super(continuation);
        this.this$0 = pickerRepository;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        Object objLJII = this.this$0.LJII(0, false, null, this);
        return objLJII == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objLJII : Result.m1865boximpl(objLJII);
    }
}
