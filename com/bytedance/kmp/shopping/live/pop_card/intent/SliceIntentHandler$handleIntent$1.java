package com.bytedance.kmp.shopping.live.pop_card.intent;

import androidx.core.view.MotionEventCompat;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.bytedance.kmp.shopping.live.pop_card.intent.SliceIntentHandler", f = "SliceIntentHandler.kt", i = {1, 1, 1}, l = {29, MotionEventCompat.AXIS_GENERIC_13, MotionEventCompat.AXIS_GENERIC_16}, m = "handleIntent", n = {"this", "card", "it"}, s = {"L$0", "L$1", "L$3"})
/* loaded from: classes54.dex */
public final class SliceIntentHandler$handleIntent$1 extends ContinuationImpl {
    public Object L$0;
    public Object L$1;
    public Object L$2;
    public Object L$3;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ SliceIntentHandler this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SliceIntentHandler$handleIntent$1(SliceIntentHandler sliceIntentHandler, Continuation<? super SliceIntentHandler$handleIntent$1> continuation) {
        super(continuation);
        this.this$0 = sliceIntentHandler;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.LIZIZ(null, null, this);
    }
}
