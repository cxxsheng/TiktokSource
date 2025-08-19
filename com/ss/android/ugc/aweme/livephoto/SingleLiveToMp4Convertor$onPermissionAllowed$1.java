package com.ss.android.ugc.aweme.livephoto;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.ss.android.ugc.aweme.livephoto.SingleLiveToMp4Convertor", f = "SingleLiveToMp4Convertor.kt", i = {0}, l = {140, 161}, m = "onPermissionAllowed", n = {"this"}, s = {"L$0"})
/* loaded from: classes2.dex */
public final class SingleLiveToMp4Convertor$onPermissionAllowed$1 extends ContinuationImpl {
    public Object L$0;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ SingleLiveToMp4Convertor this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SingleLiveToMp4Convertor$onPermissionAllowed$1(SingleLiveToMp4Convertor singleLiveToMp4Convertor, Continuation<? super SingleLiveToMp4Convertor$onPermissionAllowed$1> continuation) {
        super(continuation);
        this.this$0 = singleLiveToMp4Convertor;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.LIZLLL(this);
    }
}
