package com.bytedance.kmp.shopping.live.pop_card.intent;

import androidx.core.view.MotionEventCompat;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.bytedance.kmp.shopping.live.pop_card.intent.LiveIntentHandler", f = "LiveIntentHandler.kt", i = {0}, l = {MotionEventCompat.AXIS_GENERIC_11, 48, 54, 84, 142, 168}, m = "handleIntent", n = {"this"}, s = {"L$0"})
/* loaded from: classes54.dex */
public final class LiveIntentHandler$handleIntent$1 extends ContinuationImpl {
    public Object L$0;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ LiveIntentHandler this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LiveIntentHandler$handleIntent$1(LiveIntentHandler liveIntentHandler, Continuation<? super LiveIntentHandler$handleIntent$1> continuation) {
        super(continuation);
        this.this$0 = liveIntentHandler;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.LIZIZ(null, null, this);
    }
}
