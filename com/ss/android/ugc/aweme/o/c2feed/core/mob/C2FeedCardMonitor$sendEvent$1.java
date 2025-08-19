package com.ss.android.ugc.aweme.o.c2feed.core.mob;

import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import java.util.Map;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.o.c2feed.core.mob.C2FeedCardMonitor$sendEvent$1", f = "C2FeedCardMonitor.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes45.dex */
public final class C2FeedCardMonitor$sendEvent$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ Function0<Map<String, String>> $invokeInWorkThread;
    public final /* synthetic */ Map<String, String> $params;
    public int label;
    public final /* synthetic */ C2FeedCardMonitor this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public C2FeedCardMonitor$sendEvent$1(Function0<? extends Map<String, String>> function0, C2FeedCardMonitor c2FeedCardMonitor, Map<String, String> map, Continuation<? super C2FeedCardMonitor$sendEvent$1> continuation) {
        super(2, continuation);
        this.$invokeInWorkThread = function0;
        this.this$0 = c2FeedCardMonitor;
        this.$params = map;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new C2FeedCardMonitor$sendEvent$1(this.$invokeInWorkThread, this.this$0, this.$params, continuation);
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
            Map<String, String> mapInvoke = this.$invokeInWorkThread.invoke();
            if (mapInvoke != null) {
                this.$params.putAll(mapInvoke);
            }
            TrackerAttributionWrapper.mobClickHelperOnEventV3(this.this$0.LIZ, this.$params, "com.ss.android.ugc.aweme.o.c2feed.core.mob.C2FeedCardMonitor", "com.ss.android.ugc.aweme.o.c2feed.core.mob.C2FeedCardMonitor$sendEvent$1", "invokeSuspend", "(Ljava/lang/Object;)Ljava/lang/Object;", "0");
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
