package com.ss.android.ugc.aweme.im.sdk.imcontacts;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.ss.android.ugc.aweme.im.sdk.imcontacts.IMContactAdaptDataLayer", f = "IMContactAdaptDataLayer.kt", i = {}, l = {132}, m = "fetchFromNetCore", n = {}, s = {})
/* loaded from: classes45.dex */
public final class IMContactAdaptDataLayer$fetchFromNetCore$1 extends ContinuationImpl {
    public Object L$0;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ IMContactAdaptDataLayer this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public IMContactAdaptDataLayer$fetchFromNetCore$1(IMContactAdaptDataLayer iMContactAdaptDataLayer, Continuation<? super IMContactAdaptDataLayer$fetchFromNetCore$1> continuation) {
        super(continuation);
        this.this$0 = iMContactAdaptDataLayer;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.LIZJ(null, this);
    }
}
