package com.ss.android.ugc.aweme.goldbooster.taskpage.memory_opt;

import X.C793250UxM;
import com.ss.android.ugc.aweme.util.CountDownTimer;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.goldbooster.taskpage.memory_opt.TaskPageMemoryOptComponent$onCreate$1$1", f = "TaskPageMemoryOptComponent.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes13.dex */
public final class TaskPageMemoryOptComponent$onCreate$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Object>, Object> {
    public final /* synthetic */ Boolean $visible;
    public int label;
    public final /* synthetic */ TaskPageMemoryOptComponent this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TaskPageMemoryOptComponent$onCreate$1$1(Boolean bool, TaskPageMemoryOptComponent taskPageMemoryOptComponent, Continuation<? super TaskPageMemoryOptComponent$onCreate$1$1> continuation) {
        super(2, continuation);
        this.$visible = bool;
        this.this$0 = taskPageMemoryOptComponent;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new TaskPageMemoryOptComponent$onCreate$1$1(this.$visible, this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super Object> continuation) {
        return invoke2(coroutineScope, (Continuation<Object>) continuation);
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Object invoke2(CoroutineScope coroutineScope, Continuation<Object> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            if (this.$visible.booleanValue()) {
                CountDownTimer countDownTimer = this.this$0.a;
                if (countDownTimer == null) {
                    return null;
                }
                countDownTimer.cancel();
                return Unit.INSTANCE;
            }
            C793250UxM.LIZIZ = System.currentTimeMillis();
            TaskPageMemoryOptComponent taskPageMemoryOptComponent = this.this$0;
            taskPageMemoryOptComponent.a = new CountDownTimer(((Number) taskPageMemoryOptComponent.e.getValue()).longValue() * 1000, 1000L, this.this$0);
            CountDownTimer countDownTimer2 = this.this$0.a;
            if (countDownTimer2 == null) {
                return null;
            }
            countDownTimer2.start();
            return countDownTimer2;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
