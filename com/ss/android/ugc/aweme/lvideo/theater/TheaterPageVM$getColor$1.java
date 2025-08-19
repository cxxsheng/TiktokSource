package com.ss.android.ugc.aweme.lvideo.theater;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.ss.android.ugc.aweme.lvideo.theater.TheaterPageVM", f = "TheaterPageVM.kt", i = {0, 0, 1, 1}, l = {66, 68}, m = "getColor", n = {"this", "urlModel", "this", "urlModel"}, s = {"L$0", "L$1", "L$0", "L$1"})
/* loaded from: classes45.dex */
public final class TheaterPageVM$getColor$1 extends ContinuationImpl {
    public Object L$0;
    public Object L$1;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ TheaterPageVM this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TheaterPageVM$getColor$1(TheaterPageVM theaterPageVM, Continuation<? super TheaterPageVM$getColor$1> continuation) {
        super(continuation);
        this.this$0 = theaterPageVM;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.Yk1(null, this);
    }
}
