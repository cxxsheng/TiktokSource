package com.ss.android.ugc.aweme.im.streak.fake.common;

import androidx.core.view.MotionEventCompat;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.ss.android.ugc.aweme.im.streak.fake.common.CommonFakeStore", f = "CommonFakeStore.kt", i = {0, 0, 0, 2, 2, 2, 3, 3, 3}, l = {MotionEventCompat.AXIS_GENERIC_5, MotionEventCompat.AXIS_GENERIC_8, MotionEventCompat.AXIS_GENERIC_14, MotionEventCompat.AXIS_GENERIC_15, 51}, m = "set", n = {"this", "cid", "value", "this", "cid", "value", "this", "cid", "value"}, s = {"L$0", "L$1", "L$2", "L$0", "L$1", "L$2", "L$0", "L$1", "L$2"})
/* loaded from: classes38.dex */
public final class CommonFakeStore$set$1 extends ContinuationImpl {
    public Object L$0;
    public Object L$1;
    public Object L$2;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ CommonFakeStore<T> this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CommonFakeStore$set$1(CommonFakeStore<T> commonFakeStore, Continuation<? super CommonFakeStore$set$1> continuation) {
        super(continuation);
        this.this$0 = commonFakeStore;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.LJFF(null, null, this);
    }
}
