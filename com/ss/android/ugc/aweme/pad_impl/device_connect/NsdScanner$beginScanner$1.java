package com.ss.android.ugc.aweme.pad_impl.device_connect;

import X.C20577215Xb;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.ss.android.ugc.aweme.pad_impl.device_connect.NsdScanner", f = "NsdScanner.kt", i = {0, 0}, l = {79}, m = "beginScanner", n = {"$this$forEach$iv", "listener"}, s = {"L$0", "L$1"})
/* loaded from: classes38.dex */
public final class NsdScanner$beginScanner$1 extends ContinuationImpl {
    public int I$0;
    public int I$1;
    public Object L$0;
    public Object L$1;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ C20577215Xb this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NsdScanner$beginScanner$1(C20577215Xb c20577215Xb, Continuation<? super NsdScanner$beginScanner$1> continuation) {
        super(continuation);
        this.this$0 = c20577215Xb;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.LIZ(null, this);
    }
}
