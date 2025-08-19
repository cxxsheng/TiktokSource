package com.bytedance.ies.ugc.aweme.hangout.desktopguide.summary;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.bytedance.ies.ugc.aweme.hangout.desktopguide.summary.HangoutWidget42Repository", f = "HangoutWidget42Repository.kt", i = {0, 0, 0}, l = {48}, m = "getContentData", n = {"this", "aweme", "aid"}, s = {"L$0", "L$1", "L$2"})
/* loaded from: classes54.dex */
public final class HangoutWidget42Repository$getContentData$1 extends ContinuationImpl {
    public Object L$0;
    public Object L$1;
    public Object L$2;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ HangoutWidget42Repository this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HangoutWidget42Repository$getContentData$1(HangoutWidget42Repository hangoutWidget42Repository, Continuation<? super HangoutWidget42Repository$getContentData$1> continuation) {
        super(continuation);
        this.this$0 = hangoutWidget42Repository;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.LJIILJJIL(null, this);
    }
}
