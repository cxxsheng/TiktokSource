package com.ss.android.ugc.aweme.im.picker.data.repository;

import androidx.core.view.MotionEventCompat;
import kotlin.Result;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.ss.android.ugc.aweme.im.picker.data.repository.PickerRepository", f = "PickerRepository.kt", i = {}, l = {MotionEventCompat.AXIS_GENERIC_6}, m = "load-0E7RQCE", n = {}, s = {})
/* loaded from: classes6.dex */
public final class PickerRepository$load$1 extends ContinuationImpl {
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ PickerRepository this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PickerRepository$load$1(PickerRepository pickerRepository, Continuation<? super PickerRepository$load$1> continuation) {
        super(continuation);
        this.this$0 = pickerRepository;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        Object objLJFF = this.this$0.LJFF(0, false, this);
        return objLJFF == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objLJFF : Result.m1865boximpl(objLJFF);
    }
}
