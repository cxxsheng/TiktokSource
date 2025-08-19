package com.ss.android.ugc.aweme.im.share.sharelist.data.source;

import X.C1856550yIs;
import androidx.core.view.MotionEventCompat;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.ss.android.ugc.aweme.im.share.sharelist.data.source.AggregateRecentShareDataSource", f = "AggregateRecentShareDataSource.kt", i = {0, 0, 0, 1, 1, 1, 2, 2, 2, 2}, l = {MotionEventCompat.AXIS_BRAKE, 24, 29}, m = "loadData", n = {"filterList", "excludeContacts", "destination$iv", "filterList", "excludeContacts", "destination$iv", "filterList", "excludeContacts", "destination$iv$iv", "element$iv$iv"}, s = {"L$0", "L$1", "L$2", "L$0", "L$1", "L$2", "L$0", "L$1", "L$2", "L$4"})
/* loaded from: classes31.dex */
public final class AggregateRecentShareDataSource$loadData$1 extends ContinuationImpl {
    public Object L$0;
    public Object L$1;
    public Object L$2;
    public Object L$3;
    public Object L$4;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ C1856550yIs this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AggregateRecentShareDataSource$loadData$1(C1856550yIs c1856550yIs, Continuation<? super AggregateRecentShareDataSource$loadData$1> continuation) {
        super(continuation);
        this.this$0 = c1856550yIs;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.LIZ(0, null, null, this);
    }
}
