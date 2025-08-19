package com.ss.android.ugc.aweme.im.streak.fake.common;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.ss.android.ugc.aweme.im.streak.fake.common.CommonFakeStore", f = "CommonFakeStore.kt", i = {0, 0}, l = {61, 68}, m = "remove", n = {"this", "cid"}, s = {"L$0", "L$1"})
/* loaded from: classes38.dex */
public final class CommonFakeStore$remove$1 extends ContinuationImpl {
    public Object L$0;
    public Object L$1;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ CommonFakeStore<T> this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CommonFakeStore$remove$1(CommonFakeStore<T> commonFakeStore, Continuation<? super CommonFakeStore$remove$1> continuation) {
        super(continuation);
        this.this$0 = commonFakeStore;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.LJ(null, this);
    }
}
