package com.ss.android.ugc.aweme.im.share.sharelist.strategy.filter;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.ss.android.ugc.aweme.im.share.sharelist.strategy.filter.ContactSourceFilter", f = "ContactSourceFilter.kt", i = {0}, l = {10}, m = "filterOut", n = {"contact"}, s = {"L$0"})
/* loaded from: classes54.dex */
public final class ContactSourceFilter$filterOut$1 extends ContinuationImpl {
    public Object L$0;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ ContactSourceFilter this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ContactSourceFilter$filterOut$1(ContactSourceFilter contactSourceFilter, Continuation<? super ContactSourceFilter$filterOut$1> continuation) {
        super(continuation);
        this.this$0 = contactSourceFilter;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.LIZ(null, this);
    }
}
