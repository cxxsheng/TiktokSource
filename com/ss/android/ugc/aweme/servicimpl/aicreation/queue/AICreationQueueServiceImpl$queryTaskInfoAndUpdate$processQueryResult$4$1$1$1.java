package com.ss.android.ugc.aweme.servicimpl.aicreation.queue;

import X.C0GNG;
import X.C0GNS;
import com.ss.android.ugc.aweme.services.IExternalService;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS482S0200000_9;
import kotlin.jvm.internal.ALambdaS893S0100000_9;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.servicimpl.aicreation.queue.AICreationQueueServiceImpl$queryTaskInfoAndUpdate$processQueryResult$4$1$1$1", f = "AICreationQueueServiceImpl.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes54.dex */
public final class AICreationQueueServiceImpl$queryTaskInfoAndUpdate$processQueryResult$4$1$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ Ref.ObjectRef<List<Throwable>> $error;
    public final /* synthetic */ Function2<Integer, String, Unit> $onFailed;
    public final /* synthetic */ Function0<Unit> $onSuccess;
    public final /* synthetic */ C0GNG $procedure;
    public final /* synthetic */ Ref.IntRef $successSize;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public AICreationQueueServiceImpl$queryTaskInfoAndUpdate$processQueryResult$4$1$1$1(Ref.IntRef intRef, C0GNG c0gng, Function0<Unit> function0, Function2<? super Integer, ? super String, Unit> function2, Ref.ObjectRef<List<Throwable>> objectRef, Continuation<? super AICreationQueueServiceImpl$queryTaskInfoAndUpdate$processQueryResult$4$1$1$1> continuation) {
        super(2, continuation);
        this.$successSize = intRef;
        this.$procedure = c0gng;
        this.$onSuccess = function0;
        this.$onFailed = function2;
        this.$error = objectRef;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new AICreationQueueServiceImpl$queryTaskInfoAndUpdate$processQueryResult$4$1$1$1(this.$successSize, this.$procedure, this.$onSuccess, this.$onFailed, this.$error, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        String message;
        Throwable th;
        C0GNS c0gnsAigcPerfMonitorService;
        C0GNS c0gnsAigcPerfMonitorService2;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            if (this.$successSize.element > 0) {
                IExternalService orNull = IExternalService.Companion.getOrNull();
                if (orNull != null && (c0gnsAigcPerfMonitorService2 = orNull.aigcPerfMonitorService()) != null) {
                    C0GNG c0gng = this.$procedure;
                    c0gnsAigcPerfMonitorService2.stepConcurrentEndAndReport("tools_aigc_core_ai_post_process_all", "download", c0gng, null, new ALambdaS893S0100000_9(c0gng, 451));
                }
                Function0<Unit> function0 = this.$onSuccess;
                if (function0 != null) {
                    function0.invoke();
                    return Unit.INSTANCE;
                }
                return null;
            }
            IExternalService orNull2 = IExternalService.Companion.getOrNull();
            if (orNull2 != null && (c0gnsAigcPerfMonitorService = orNull2.aigcPerfMonitorService()) != null) {
                C0GNG c0gng2 = this.$procedure;
                c0gnsAigcPerfMonitorService.stepConcurrentEndAndReport("tools_aigc_core_ai_post_process_all", "download", c0gng2, null, new ALambdaS482S0200000_9(c0gng2, (C0GNG) this.$error, (Ref.ObjectRef<List<Throwable>>) 79));
            }
            Function2<Integer, String, Unit> function2 = this.$onFailed;
            if (function2 != null) {
                Integer numBoxInt = Boxing.boxInt(-1);
                List<Throwable> list = this.$error.element;
                if (list == null || (th = (Throwable) CollectionsKt___CollectionsKt.firstOrNull((List) list)) == null || (message = th.getMessage()) == null) {
                    message = "no success";
                }
                function2.invoke(numBoxInt, message);
                return Unit.INSTANCE;
            }
            return null;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
