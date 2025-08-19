package com.ss.android.ugc.aweme.im.picker.business.datasource;

import androidx.core.view.MotionEventCompat;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.ss.android.ugc.aweme.im.picker.business.datasource.NoSupportPageDataSource", f = "IDataSource.kt", i = {0, 0}, l = {MotionEventCompat.AXIS_GENERIC_12}, m = "getData$suspendImpl", n = {"$this", "count"}, s = {"L$0", "I$0"})
/* loaded from: classes31.dex */
public final class NoSupportPageDataSource$getData$1<T> extends ContinuationImpl {
    public int I$0;
    public Object L$0;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ NoSupportPageDataSource<T> this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NoSupportPageDataSource$getData$1(NoSupportPageDataSource<T> noSupportPageDataSource, Continuation<? super NoSupportPageDataSource$getData$1> continuation) {
        super(continuation);
        this.this$0 = noSupportPageDataSource;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return NoSupportPageDataSource.LJIIJ(this.this$0, 0, this);
    }
}
