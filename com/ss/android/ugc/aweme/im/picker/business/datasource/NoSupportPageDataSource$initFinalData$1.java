package com.ss.android.ugc.aweme.im.picker.business.datasource;

import androidx.core.view.MotionEventCompat;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.ss.android.ugc.aweme.im.picker.business.datasource.NoSupportPageDataSource", f = "IDataSource.kt", i = {}, l = {MotionEventCompat.AXIS_GENERIC_5}, m = "initFinalData", n = {}, s = {})
/* loaded from: classes31.dex */
public final class NoSupportPageDataSource$initFinalData$1 extends ContinuationImpl {
    public Object L$0;
    public Object L$1;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ NoSupportPageDataSource<T> this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NoSupportPageDataSource$initFinalData$1(NoSupportPageDataSource<T> noSupportPageDataSource, Continuation<? super NoSupportPageDataSource$initFinalData$1> continuation) {
        super(continuation);
        this.this$0 = noSupportPageDataSource;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.LJIIL(this);
    }
}
