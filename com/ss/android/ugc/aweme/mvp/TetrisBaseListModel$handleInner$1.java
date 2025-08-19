package com.ss.android.ugc.aweme.mvp;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.ss.android.ugc.aweme.mvp.TetrisBaseListModel", f = "TetrisBaseListModel.kt", i = {0, 0}, l = {170}, m = "handleInner", n = {"this", "logger"}, s = {"L$0", "L$1"})
/* loaded from: classes17.dex */
public final class TetrisBaseListModel$handleInner$1 extends ContinuationImpl {
    public Object L$0;
    public Object L$1;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ TetrisBaseListModel<PARAM, DATA, ITEM, MODEL> this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TetrisBaseListModel$handleInner$1(TetrisBaseListModel<PARAM, DATA, ITEM, MODEL> tetrisBaseListModel, Continuation<? super TetrisBaseListModel$handleInner$1> continuation) {
        super(continuation);
        this.this$0 = tetrisBaseListModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.LJJ(null, this);
    }
}
