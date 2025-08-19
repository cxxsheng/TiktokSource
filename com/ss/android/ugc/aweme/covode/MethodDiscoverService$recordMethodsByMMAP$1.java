package com.ss.android.ugc.aweme.covode;

import android.os.Debug;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.method_discover.MethodDiscover;
import com.ss.android.ugc.aweme.covode.CovodeMonitor;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.covode.MethodDiscoverService$recordMethodsByMMAP$1", f = "MethodDiscoverService.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes6.dex */
public final class MethodDiscoverService$recordMethodsByMMAP$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public int label;

    public MethodDiscoverService$recordMethodsByMMAP$1(Continuation<? super MethodDiscoverService$recordMethodsByMMAP$1> continuation) {
        super(2, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new MethodDiscoverService$recordMethodsByMMAP$1(continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            long jCurrentTimeMillis = System.currentTimeMillis();
            long jThreadCpuTimeNanos = Debug.threadCpuTimeNanos();
            MethodDiscover methodDiscover = MethodDiscoverService.LIZIZ;
            Intrinsics.checkNotNull(methodDiscover);
            methodDiscover.recordAllExecutedMethodsJavaLock();
            long jThreadCpuTimeNanos2 = Debug.threadCpuTimeNanos();
            long jCurrentTimeMillis2 = System.currentTimeMillis();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("recordMethodsByMMAP, cost time: ");
            sb.append((jCurrentTimeMillis2 - jCurrentTimeMillis) / 1000);
            sb.append(" ms, cost cpu time: ");
            sb.append((jThreadCpuTimeNanos2 - jThreadCpuTimeNanos) / 1000000);
            sb.append(" ms");
            String msg = StringBuilderCache.release(sb);
            Intrinsics.checkNotNullParameter(msg, "msg");
            CovodeMonitor.LIZ(CovodeMonitor.ReportType.INFO, CovodeMonitor.ReportEvent.NATIVE_COLLECT_SUCCESS, "collect success");
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
