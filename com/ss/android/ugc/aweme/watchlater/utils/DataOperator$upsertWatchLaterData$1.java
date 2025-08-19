package com.ss.android.ugc.aweme.watchlater.utils;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.ss.android.ugc.aweme.watchlater.utils.DataOperator", f = "DataOperatorExt.kt", i = {0, 0, 0, 0, 0, 0, 0, 0, 0}, l = {75}, m = "upsertWatchLaterData", n = {"this", "context", "aweme", "params", "loopCount", "needShowEntranceGuide", "needShowSnackBar", "upsertSuccess", "isFromPanel"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "Z$0", "Z$1", "I$0", "Z$2"})
/* loaded from: classes6.dex */
public final class DataOperator$upsertWatchLaterData$1 extends ContinuationImpl {
    public int I$0;
    public Object L$0;
    public Object L$1;
    public Object L$2;
    public Object L$3;
    public Object L$4;
    public boolean Z$0;
    public boolean Z$1;
    public boolean Z$2;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ DataOperator this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DataOperator$upsertWatchLaterData$1(DataOperator dataOperator, Continuation<? super DataOperator$upsertWatchLaterData$1> continuation) {
        super(continuation);
        this.this$0 = dataOperator;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.LIZIZ(null, null, false, false, null, this);
    }
}
