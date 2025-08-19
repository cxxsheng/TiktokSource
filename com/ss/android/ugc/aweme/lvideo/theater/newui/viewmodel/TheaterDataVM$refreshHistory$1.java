package com.ss.android.ugc.aweme.lvideo.theater.newui.viewmodel;

import kotlin.Result;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.ss.android.ugc.aweme.lvideo.theater.newui.viewmodel.TheaterDataVM", f = "TheaterDataVM.kt", i = {0}, l = {408}, m = "refreshHistory-IoAF18A", n = {"this"}, s = {"L$0"})
/* loaded from: classes45.dex */
public final class TheaterDataVM$refreshHistory$1 extends ContinuationImpl {
    public Object L$0;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ TheaterDataVM this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TheaterDataVM$refreshHistory$1(TheaterDataVM theaterDataVM, Continuation<? super TheaterDataVM$refreshHistory$1> continuation) {
        super(continuation);
        this.this$0 = theaterDataVM;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        Object objHl1 = this.this$0.hl1(this);
        return objHl1 == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objHl1 : Result.m1865boximpl(objHl1);
    }
}
