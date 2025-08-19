package com.bytedance.locallife.aweme.groupon.container.impl.refresh.interceptors;

import X.C370490EXs;
import X.C972460bIv;
import com.bytedance.locallife.aweme.groupon.container.impl.refresh.GrouponRefreshEngine;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.bytedance.locallife.aweme.groupon.container.impl.refresh.interceptors.StartRefreshInterceptor$process$2", f = "StartRefreshInterceptor.kt", i = {0, 0, 0}, l = {60, 65, 69}, m = "invokeSuspend", n = {"$this$async", "notMonitorHandlerDeferredList", "startTime"}, s = {"L$0", "L$1", "J$0"})
/* loaded from: classes17.dex */
public final class StartRefreshInterceptor$process$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super C370490EXs>, Object> {
    public final /* synthetic */ GrouponRefreshEngine $engine;
    public final /* synthetic */ C972460bIv $trace;
    public long J$0;
    public /* synthetic */ Object L$0;
    public Object L$1;
    public int label;
    public final /* synthetic */ StartRefreshInterceptor this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StartRefreshInterceptor$process$2(C972460bIv c972460bIv, GrouponRefreshEngine grouponRefreshEngine, StartRefreshInterceptor startRefreshInterceptor, Continuation<? super StartRefreshInterceptor$process$2> continuation) {
        super(2, continuation);
        this.$trace = c972460bIv;
        this.$engine = grouponRefreshEngine;
        this.this$0 = startRefreshInterceptor;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        StartRefreshInterceptor$process$2 startRefreshInterceptor$process$2 = new StartRefreshInterceptor$process$2(this.$trace, this.$engine, this.this$0, continuation);
        startRefreshInterceptor$process$2.L$0 = obj;
        return startRefreshInterceptor$process$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super C370490EXs> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:55:0x0183 A[RETURN] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r22) {
        /*
            Method dump skipped, instructions count: 492
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.locallife.aweme.groupon.container.impl.refresh.interceptors.StartRefreshInterceptor$process$2.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
