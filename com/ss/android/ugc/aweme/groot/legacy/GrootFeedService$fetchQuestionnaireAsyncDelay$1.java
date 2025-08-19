package com.ss.android.ugc.aweme.groot.legacy;

import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.groot.legacy.GrootFeedService;
import com.ss.android.ugc.aweme.groot.model.QuestionCache;
import kotlin.Result;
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
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;

@DebugMetadata(c = "com.ss.android.ugc.aweme.groot.legacy.GrootFeedService$fetchQuestionnaireAsyncDelay$1", f = "GrootFeedService.kt", i = {}, l = {48, 50}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes54.dex */
public final class GrootFeedService$fetchQuestionnaireAsyncDelay$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ long $delayMs;
    public final /* synthetic */ Function0<Unit> $failed;
    public final /* synthetic */ int $scene;
    public final /* synthetic */ Integer $subScene;
    public final /* synthetic */ Function0<Unit> $success;
    public int label;
    public final /* synthetic */ GrootFeedService this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GrootFeedService$fetchQuestionnaireAsyncDelay$1(long j, GrootFeedService grootFeedService, int i, Integer num, Function0<Unit> function0, Function0<Unit> function02, Continuation<? super GrootFeedService$fetchQuestionnaireAsyncDelay$1> continuation) {
        super(2, continuation);
        this.$delayMs = j;
        this.this$0 = grootFeedService;
        this.$scene = i;
        this.$subScene = num;
        this.$failed = function0;
        this.$success = function02;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new GrootFeedService$fetchQuestionnaireAsyncDelay$1(this.$delayMs, this.this$0, this.$scene, this.$subScene, this.$failed, this.$success, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i != 1) {
                if (i == 2) {
                    ResultKt.throwOnFailure(obj);
                    return Unit.INSTANCE;
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        } else {
            ResultKt.throwOnFailure(obj);
            long j = this.$delayMs;
            this.label = 1;
            if (DelayKt.delay(j, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        GrootFeedService grootFeedService = this.this$0;
        int i2 = this.$scene;
        Integer num = this.$subScene;
        grootFeedService.getClass();
        Flow flowFlowOn = FlowKt.flowOn(FlowKt.flow(new GrootFeedService$fetchQuestionnaire$1(grootFeedService, i2, num, null)), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO());
        final int i3 = this.$scene;
        final Integer num2 = this.$subScene;
        final long j2 = this.$delayMs;
        final GrootFeedService grootFeedService2 = this.this$0;
        final Function0<Unit> function0 = this.$failed;
        final Function0<Unit> function02 = this.$success;
        FlowCollector flowCollector = new FlowCollector() { // from class: X.0Eel
            @Override // kotlinx.coroutines.flow.FlowCollector
            public final Object emit(Object obj2, Continuation<? super Unit> continuation) {
                String taskId;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("fetchQuestionnaireAsyncDelay scene:");
                sb.append(i3);
                sb.append(" subScene:");
                sb.append(num2);
                sb.append(" delayMs:");
                sb.append(j2);
                sb.append(" result:");
                Result result = (Result) obj2;
                sb.append(Result.m1873isSuccessimpl(result.m1875unboximpl()));
                sb.append(" taskId:");
                Object objM1875unboximpl = result.m1875unboximpl();
                Object obj3 = null;
                if (Result.m1872isFailureimpl(objM1875unboximpl)) {
                    objM1875unboximpl = null;
                }
                QuestionCache questionCache = (QuestionCache) objM1875unboximpl;
                if (questionCache != null) {
                    taskId = questionCache.getTaskId();
                } else {
                    taskId = null;
                }
                sb.append(taskId);
                StringBuilderCache.release(sb);
                if (Result.m1873isSuccessimpl(result.m1875unboximpl())) {
                    Object objM1875unboximpl2 = result.m1875unboximpl();
                    if (!Result.m1872isFailureimpl(objM1875unboximpl2)) {
                        obj3 = objM1875unboximpl2;
                    }
                    QuestionCache questionCache2 = (QuestionCache) obj3;
                    if (questionCache2 != null && !TextUtils.isEmpty(questionCache2.getTaskId())) {
                        GrootFeedService grootFeedService3 = grootFeedService2;
                        int i4 = i3;
                        Integer num3 = num2;
                        grootFeedService3.getClass();
                        C374380EfJ.LIZ.put(GrootFeedService.LJIIIZ(i4, num3), questionCache2);
                        GrootFeedService grootFeedService4 = grootFeedService2;
                        int i5 = i3;
                        Integer num4 = num2;
                        String taskId2 = questionCache2.getTaskId();
                        grootFeedService4.getClass();
                        GrootFeedService.LJIIJ(i5, 1, num4, taskId2);
                        function02.invoke();
                    } else {
                        GrootFeedService grootFeedService5 = grootFeedService2;
                        int i6 = i3;
                        Integer num5 = num2;
                        grootFeedService5.getClass();
                        GrootFeedService.LJIIJ(i6, 2, num5, "");
                        function0.invoke();
                    }
                } else {
                    GrootFeedService grootFeedService6 = grootFeedService2;
                    int i7 = i3;
                    Integer num6 = num2;
                    grootFeedService6.getClass();
                    GrootFeedService.LJIIJ(i7, 3, num6, "");
                    function0.invoke();
                }
                return Unit.INSTANCE;
            }
        };
        this.label = 2;
        if (flowFlowOn.collect(flowCollector, this) == coroutine_suspended) {
            return coroutine_suspended;
        }
        return Unit.INSTANCE;
    }
}
