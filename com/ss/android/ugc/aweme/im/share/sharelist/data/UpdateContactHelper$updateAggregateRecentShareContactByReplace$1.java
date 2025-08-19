package com.ss.android.ugc.aweme.im.share.sharelist.data;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.ss.android.ugc.aweme.im.share.sharelist.data.UpdateContactHelper", f = "UpdateContactHelper.kt", i = {1}, l = {94, 97}, m = "updateAggregateRecentShareContactByReplace", n = {"list"}, s = {"L$0"})
/* loaded from: classes31.dex */
public final class UpdateContactHelper$updateAggregateRecentShareContactByReplace$1 extends ContinuationImpl {
    public Object L$0;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ UpdateContactHelper this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UpdateContactHelper$updateAggregateRecentShareContactByReplace$1(UpdateContactHelper updateContactHelper, Continuation<? super UpdateContactHelper$updateAggregateRecentShareContactByReplace$1> continuation) {
        super(continuation);
        this.this$0 = updateContactHelper;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.LIZIZ(null, this);
    }
}
