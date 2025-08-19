package com.ss.android.ugc.aweme.cjpay.preload.nfc.processor;

import androidx.core.view.MotionEventCompat;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.ss.android.ugc.aweme.cjpay.preload.nfc.processor.AbsNfcPreloadProcessor", f = "AbsNfcPreloadProcessor.kt", i = {0, 0, 4, 4, 4}, l = {MotionEventCompat.AXIS_BRAKE, 28, MotionEventCompat.AXIS_GENERIC_3, MotionEventCompat.AXIS_GENERIC_10, MotionEventCompat.AXIS_GENERIC_14}, m = "preload$suspendImpl", n = {"$this", "sendState", "$this", "sendState", "preloadReqBean"}, s = {"L$0", "L$1", "L$0", "L$1", "L$2"})
/* loaded from: classes6.dex */
public final class AbsNfcPreloadProcessor$preload$1 extends ContinuationImpl {
    public Object L$0;
    public Object L$1;
    public Object L$2;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ AbsNfcPreloadProcessor this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbsNfcPreloadProcessor$preload$1(AbsNfcPreloadProcessor absNfcPreloadProcessor, Continuation<? super AbsNfcPreloadProcessor$preload$1> continuation) {
        super(continuation);
        this.this$0 = absNfcPreloadProcessor;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return AbsNfcPreloadProcessor.LJIIIIZZ(this.this$0, null, this);
    }
}
