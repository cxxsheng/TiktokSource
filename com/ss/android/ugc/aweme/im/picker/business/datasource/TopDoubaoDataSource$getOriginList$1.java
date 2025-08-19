package com.ss.android.ugc.aweme.im.picker.business.datasource;

import androidx.core.view.MotionEventCompat;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.ss.android.ugc.aweme.im.picker.business.datasource.TopDoubaoDataSource", f = "DoubaoDataSource.kt", i = {}, l = {MotionEventCompat.AXIS_GENERIC_2}, m = "getOriginList", n = {}, s = {})
/* loaded from: classes31.dex */
public final class TopDoubaoDataSource$getOriginList$1 extends ContinuationImpl {
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ TopDoubaoDataSource this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TopDoubaoDataSource$getOriginList$1(TopDoubaoDataSource topDoubaoDataSource, Continuation<? super TopDoubaoDataSource$getOriginList$1> continuation) {
        super(continuation);
        this.this$0 = topDoubaoDataSource;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.LJIIJJI(this);
    }
}
