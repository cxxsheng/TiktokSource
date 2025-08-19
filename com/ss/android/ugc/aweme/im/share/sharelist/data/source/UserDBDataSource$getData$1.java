package com.ss.android.ugc.aweme.im.share.sharelist.data.source;

import X.AbstractC1853510yDy;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.ss.android.ugc.aweme.im.share.sharelist.data.source.UserDBDataSource", f = "UserDBDataSource.kt", i = {0, 0, 0, 0, 0, 0, 0, 0}, l = {49, 54}, m = "getData", n = {"this", "filterList", "excludeContacts", "list", "list$iv", "contact$iv", "count", "offset"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$6", "I$0", "I$1"})
/* loaded from: classes31.dex */
public final class UserDBDataSource$getData$1 extends ContinuationImpl {
    public int I$0;
    public int I$1;
    public Object L$0;
    public Object L$1;
    public Object L$2;
    public Object L$3;
    public Object L$4;
    public Object L$5;
    public Object L$6;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ AbstractC1853510yDy this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UserDBDataSource$getData$1(AbstractC1853510yDy abstractC1853510yDy, Continuation<? super UserDBDataSource$getData$1> continuation) {
        super(continuation);
        this.this$0 = abstractC1853510yDy;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.LIZIZ(0, 0, null, null, this);
    }
}
