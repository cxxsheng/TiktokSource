package com.ss.android.ugc.aweme.im.picker.data.mock;

import X.C1842000xvP;
import androidx.core.view.MotionEventCompat;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.ss.android.ugc.aweme.im.picker.data.mock.TestDataSource1", f = "TestDataSource1.kt", i = {0, 0, 0, 0}, l = {MotionEventCompat.AXIS_GENERIC_6}, m = "onSearch", n = {"this", "keyword", "cursor", "pageSize"}, s = {"L$0", "L$1", "J$0", "I$0"})
/* loaded from: classes31.dex */
public final class TestDataSource1$onSearch$1 extends ContinuationImpl {
    public int I$0;
    public long J$0;
    public Object L$0;
    public Object L$1;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ C1842000xvP this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TestDataSource1$onSearch$1(C1842000xvP c1842000xvP, Continuation<? super TestDataSource1$onSearch$1> continuation) {
        super(continuation);
        this.this$0 = c1842000xvP;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.LIZ(0, null, 0L, this);
    }
}
