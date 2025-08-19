package com.ss.android.ugc.aweme.goldbooster.taskpage.memory_opt;

import X.C793250UxM;
import com.ss.android.ugc.aweme.goldbooster_api.IGoldBoosterService;
import com.ss.android.ugc.aweme.goldbooster_api.taskpage.ITaskPage;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.goldbooster.taskpage.memory_opt.TaskPageMemoryOptComponent$tryRemoveMoneyGrowthFragment$1", f = "TaskPageMemoryOptComponent.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes13.dex */
public final class TaskPageMemoryOptComponent$tryRemoveMoneyGrowthFragment$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ int $level;
    public int label;
    public final /* synthetic */ TaskPageMemoryOptComponent this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TaskPageMemoryOptComponent$tryRemoveMoneyGrowthFragment$1(TaskPageMemoryOptComponent taskPageMemoryOptComponent, int i, Continuation<? super TaskPageMemoryOptComponent$tryRemoveMoneyGrowthFragment$1> continuation) {
        super(2, continuation);
        this.this$0 = taskPageMemoryOptComponent;
        this.$level = i;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new TaskPageMemoryOptComponent$tryRemoveMoneyGrowthFragment$1(this.this$0, this.$level, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        boolean zTryRemoveMoneyGrowthFragment;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            ITaskPage taskPage = ((IGoldBoosterService) this.this$0.b.getValue()).getTaskPage();
            if (taskPage != null) {
                zTryRemoveMoneyGrowthFragment = taskPage.tryRemoveMoneyGrowthFragment();
            } else {
                zTryRemoveMoneyGrowthFragment = false;
            }
            int i = this.$level;
            if (i == 1) {
                C793250UxM.LIZIZ("time_strategy", String.valueOf(i), zTryRemoveMoneyGrowthFragment);
            } else {
                C793250UxM.LIZIZ("system_strategy", String.valueOf(i), zTryRemoveMoneyGrowthFragment);
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
