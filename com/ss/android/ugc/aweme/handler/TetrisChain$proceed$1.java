package com.ss.android.ugc.aweme.handler;

import androidx.core.view.MotionEventCompat;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.ss.android.ugc.aweme.handler.TetrisChain", f = "TetrisChain.kt", i = {0, 0, 0}, l = {MotionEventCompat.AXIS_GENERIC_7, MotionEventCompat.AXIS_GENERIC_11}, m = "proceed", n = {"this", "nextChain", "it"}, s = {"L$0", "L$1", "L$2"})
/* loaded from: classes17.dex */
public final class TetrisChain$proceed$1 extends ContinuationImpl {
    public Object L$0;
    public Object L$1;
    public Object L$2;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ TetrisChain<PARAM, MODEL> this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TetrisChain$proceed$1(TetrisChain<PARAM, MODEL> tetrisChain, Continuation<? super TetrisChain$proceed$1> continuation) {
        super(continuation);
        this.this$0 = tetrisChain;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.LIZ(null, this);
    }
}
