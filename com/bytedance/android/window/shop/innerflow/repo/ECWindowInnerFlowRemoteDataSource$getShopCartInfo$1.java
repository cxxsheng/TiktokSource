package com.bytedance.android.window.shop.innerflow.repo;

import androidx.core.view.MotionEventCompat;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.bytedance.android.window.shop.innerflow.repo.ECWindowInnerFlowRemoteDataSource", f = "ECWindowInnerFlowRemoteDataSource.kt", i = {}, l = {MotionEventCompat.AXIS_TILT}, m = "getShopCartInfo", n = {}, s = {})
/* loaded from: classes6.dex */
public final class ECWindowInnerFlowRemoteDataSource$getShopCartInfo$1 extends ContinuationImpl {
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ ECWindowInnerFlowRemoteDataSource this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ECWindowInnerFlowRemoteDataSource$getShopCartInfo$1(ECWindowInnerFlowRemoteDataSource eCWindowInnerFlowRemoteDataSource, Continuation<? super ECWindowInnerFlowRemoteDataSource$getShopCartInfo$1> continuation) {
        super(continuation);
        this.this$0 = eCWindowInnerFlowRemoteDataSource;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.LIZIZ(this);
    }
}
