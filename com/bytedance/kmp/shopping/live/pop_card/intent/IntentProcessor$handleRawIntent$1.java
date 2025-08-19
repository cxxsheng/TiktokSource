package com.bytedance.kmp.shopping.live.pop_card.intent;

import androidx.core.view.MotionEventCompat;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.bytedance.kmp.shopping.live.pop_card.intent.IntentProcessor", f = "IntentProcessor.kt", i = {0, 0}, l = {MotionEventCompat.AXIS_GAS}, m = "handleRawIntent", n = {"rawIntentType", "rawData"}, s = {"L$0", "L$1"})
/* loaded from: classes54.dex */
public final class IntentProcessor$handleRawIntent$1 extends ContinuationImpl {
    public Object L$0;
    public Object L$1;
    public Object L$2;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ IntentProcessor this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public IntentProcessor$handleRawIntent$1(IntentProcessor intentProcessor, Continuation<? super IntentProcessor$handleRawIntent$1> continuation) {
        super(continuation);
        this.this$0 = intentProcessor;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.LIZ(null, null, this);
    }
}
