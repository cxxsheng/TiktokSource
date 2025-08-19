package com.bytedance.kmp.shopping.live.pop_card.repository;

import androidx.core.view.MotionEventCompat;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.bytedance.kmp.shopping.live.pop_card.repository.PopCardApi", f = "PopCardApi.kt", i = {}, l = {MotionEventCompat.AXIS_GENERIC_7}, m = "fetchCardData", n = {}, s = {})
/* loaded from: classes54.dex */
public final class PopCardApi$fetchCardData$1 extends ContinuationImpl {
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ PopCardApi this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PopCardApi$fetchCardData$1(PopCardApi popCardApi, Continuation<? super PopCardApi$fetchCardData$1> continuation) {
        super(continuation);
        this.this$0 = popCardApi;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.LIZ(null, null, null, null, null, this);
    }
}
