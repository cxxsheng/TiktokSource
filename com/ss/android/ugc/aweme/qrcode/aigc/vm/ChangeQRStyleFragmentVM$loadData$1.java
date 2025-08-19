package com.ss.android.ugc.aweme.qrcode.aigc.vm;

import kotlin.Result;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.ss.android.ugc.aweme.qrcode.aigc.vm.ChangeQRStyleFragmentVM", f = "ChangeQRStyleFragmentVM.kt", i = {}, l = {128}, m = "loadData-gIAlu-s", n = {}, s = {})
/* loaded from: classes6.dex */
public final class ChangeQRStyleFragmentVM$loadData$1 extends ContinuationImpl {
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ ChangeQRStyleFragmentVM this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ChangeQRStyleFragmentVM$loadData$1(ChangeQRStyleFragmentVM changeQRStyleFragmentVM, Continuation<? super ChangeQRStyleFragmentVM$loadData$1> continuation) {
        super(continuation);
        this.this$0 = changeQRStyleFragmentVM;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        Object objBl1 = this.this$0.bl1(null, this);
        return objBl1 == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objBl1 : Result.m1865boximpl(objBl1);
    }
}
