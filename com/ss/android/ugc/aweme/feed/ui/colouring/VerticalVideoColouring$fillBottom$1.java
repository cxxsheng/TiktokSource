package com.ss.android.ugc.aweme.feed.ui.colouring;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.ss.android.ugc.aweme.feed.ui.colouring.VerticalVideoColouring", f = "VerticalVideoColouring.kt", i = {0, 0}, l = {99}, m = "fillBottom", n = {"this", "view"}, s = {"L$0", "L$1"})
/* loaded from: classes5.dex */
public final class VerticalVideoColouring$fillBottom$1 extends ContinuationImpl {
    public Object L$0;
    public Object L$1;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ VerticalVideoColouring this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VerticalVideoColouring$fillBottom$1(VerticalVideoColouring verticalVideoColouring, Continuation<? super VerticalVideoColouring$fillBottom$1> continuation) {
        super(continuation);
        this.this$0 = verticalVideoColouring;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.LIZJ(null, null, this);
    }
}
