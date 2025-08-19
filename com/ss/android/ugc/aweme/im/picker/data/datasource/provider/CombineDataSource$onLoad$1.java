package com.ss.android.ugc.aweme.im.picker.data.datasource.provider;

import androidx.core.view.MotionEventCompat;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.ss.android.ugc.aweme.im.picker.data.datasource.provider.CombineDataSource", f = "CombineDataSource.kt", i = {0}, l = {MotionEventCompat.AXIS_GENERIC_14}, m = "onLoad", n = {"this"}, s = {"L$0"})
/* loaded from: classes6.dex */
public final class CombineDataSource$onLoad$1 extends ContinuationImpl {
    public Object L$0;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ CombineDataSource this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CombineDataSource$onLoad$1(CombineDataSource combineDataSource, Continuation<? super CombineDataSource$onLoad$1> continuation) {
        super(continuation);
        this.this$0 = combineDataSource;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.LJFF(0, 0L, this);
    }
}
