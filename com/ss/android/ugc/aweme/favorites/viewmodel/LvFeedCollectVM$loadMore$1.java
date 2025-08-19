package com.ss.android.ugc.aweme.favorites.viewmodel;

import androidx.core.view.MotionEventCompat;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.ss.android.ugc.aweme.favorites.viewmodel.LvFeedCollectVM", f = "LvFeedCollectVM.kt", i = {0}, l = {MotionEventCompat.AXIS_GENERIC_6}, m = "loadMore", n = {"this"}, s = {"L$0"})
/* loaded from: classes33.dex */
public final class LvFeedCollectVM$loadMore$1 extends ContinuationImpl {
    public Object L$0;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ LvFeedCollectVM this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LvFeedCollectVM$loadMore$1(LvFeedCollectVM lvFeedCollectVM, Continuation<? super LvFeedCollectVM$loadMore$1> continuation) {
        super(continuation);
        this.this$0 = lvFeedCollectVM;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.Yk1(null, null, this);
    }
}
