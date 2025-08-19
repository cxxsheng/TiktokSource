package com.ss.android.ugc.aweme.im.share.sharelist.data;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.ss.android.ugc.aweme.im.share.sharelist.data.UpdateContactHelper", f = "UpdateContactHelper.kt", i = {0, 0, 0, 0}, l = {31}, m = "updateListFromServer", n = {"key", "data", "oldTimeStamp", "newTimeStamp"}, s = {"L$0", "L$1", "J$0", "J$1"})
/* loaded from: classes31.dex */
public final class UpdateContactHelper$updateListFromServer$1 extends ContinuationImpl {
    public long J$0;
    public long J$1;
    public Object L$0;
    public Object L$1;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ UpdateContactHelper this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UpdateContactHelper$updateListFromServer$1(UpdateContactHelper updateContactHelper, Continuation<? super UpdateContactHelper$updateListFromServer$1> continuation) {
        super(continuation);
        this.this$0 = updateContactHelper;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.LIZLLL(null, null, this);
    }
}
