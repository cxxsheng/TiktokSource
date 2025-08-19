package com.ss.android.ugc.aweme.im.streak.core.model.datasource;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.ss.android.ugc.aweme.im.streak.core.model.datasource.StreakFakeNewDataSource", f = "StreakFakeNewDataSource.kt", i = {0, 0, 0}, l = {132}, m = "buildData", n = {"this", "conversation", "preData"}, s = {"L$0", "L$1", "L$2"})
/* loaded from: classes38.dex */
public final class StreakFakeNewDataSource$buildData$1 extends ContinuationImpl {
    public Object L$0;
    public Object L$1;
    public Object L$2;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ StreakFakeNewDataSource this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StreakFakeNewDataSource$buildData$1(StreakFakeNewDataSource streakFakeNewDataSource, Continuation<? super StreakFakeNewDataSource$buildData$1> continuation) {
        super(continuation);
        this.this$0 = streakFakeNewDataSource;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.LIZ(null, null, this);
    }
}
