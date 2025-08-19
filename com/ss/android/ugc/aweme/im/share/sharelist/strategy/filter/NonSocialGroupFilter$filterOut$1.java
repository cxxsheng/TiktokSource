package com.ss.android.ugc.aweme.im.share.sharelist.strategy.filter;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.ss.android.ugc.aweme.im.share.sharelist.strategy.filter.NonSocialGroupFilter", f = "NonSocialGroupFilter.kt", i = {}, l = {11}, m = "filterOut", n = {}, s = {})
/* loaded from: classes54.dex */
public final class NonSocialGroupFilter$filterOut$1 extends ContinuationImpl {
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ NonSocialGroupFilter this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NonSocialGroupFilter$filterOut$1(NonSocialGroupFilter nonSocialGroupFilter, Continuation<? super NonSocialGroupFilter$filterOut$1> continuation) {
        super(continuation);
        this.this$0 = nonSocialGroupFilter;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.LIZ(null, this);
    }
}
