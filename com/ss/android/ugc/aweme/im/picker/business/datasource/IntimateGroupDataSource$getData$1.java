package com.ss.android.ugc.aweme.im.picker.business.datasource;

import androidx.core.view.MotionEventCompat;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.ss.android.ugc.aweme.im.picker.business.datasource.IntimateGroupDataSource", f = "IntimateGroupDataSource.kt", i = {0, 0}, l = {MotionEventCompat.AXIS_BRAKE}, m = "getData", n = {"this", "count"}, s = {"L$0", "I$0"})
/* loaded from: classes31.dex */
public final class IntimateGroupDataSource$getData$1 extends ContinuationImpl {
    public int I$0;
    public Object L$0;
    public Object L$1;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ IntimateGroupDataSource this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public IntimateGroupDataSource$getData$1(IntimateGroupDataSource intimateGroupDataSource, Continuation<? super IntimateGroupDataSource$getData$1> continuation) {
        super(continuation);
        this.this$0 = intimateGroupDataSource;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.LIZLLL(0, this);
    }
}
