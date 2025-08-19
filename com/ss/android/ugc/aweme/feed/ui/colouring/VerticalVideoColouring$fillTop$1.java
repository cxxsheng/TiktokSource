package com.ss.android.ugc.aweme.feed.ui.colouring;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.ss.android.ugc.aweme.feed.ui.colouring.VerticalVideoColouring", f = "VerticalVideoColouring.kt", i = {0, 0}, l = {55}, m = "fillTop", n = {"this", "view"}, s = {"L$0", "L$1"})
/* loaded from: classes5.dex */
public final class VerticalVideoColouring$fillTop$1 extends ContinuationImpl {
    public Object L$0;
    public Object L$1;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ VerticalVideoColouring this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VerticalVideoColouring$fillTop$1(VerticalVideoColouring verticalVideoColouring, Continuation<? super VerticalVideoColouring$fillTop$1> continuation) {
        super(continuation);
        this.this$0 = verticalVideoColouring;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.LIZLLL(null, null, this);
    }
}
