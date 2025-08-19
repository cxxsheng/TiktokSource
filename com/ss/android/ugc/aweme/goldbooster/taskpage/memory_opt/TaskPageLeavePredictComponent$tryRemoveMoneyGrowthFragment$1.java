package com.ss.android.ugc.aweme.goldbooster.taskpage.memory_opt;

import com.ss.android.ugc.aweme.goldbooster_api.IGoldBoosterService;
import com.ss.android.ugc.aweme.goldbooster_api.taskpage.ITaskPage;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.goldbooster.taskpage.memory_opt.TaskPageLeavePredictComponent$tryRemoveMoneyGrowthFragment$1", f = "TaskPageLeavePredictComponent.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes13.dex */
public final class TaskPageLeavePredictComponent$tryRemoveMoneyGrowthFragment$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Boolean>, Object> {
    public int label;
    public final /* synthetic */ TaskPageLeavePredictComponent this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TaskPageLeavePredictComponent$tryRemoveMoneyGrowthFragment$1(TaskPageLeavePredictComponent taskPageLeavePredictComponent, Continuation<? super TaskPageLeavePredictComponent$tryRemoveMoneyGrowthFragment$1> continuation) {
        super(2, continuation);
        this.this$0 = taskPageLeavePredictComponent;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new TaskPageLeavePredictComponent$tryRemoveMoneyGrowthFragment$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Boolean> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        boolean zTryRemoveMoneyGrowthFragment;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            ITaskPage taskPage = ((IGoldBoosterService) this.this$0.a.getValue()).getTaskPage();
            if (taskPage != null) {
                zTryRemoveMoneyGrowthFragment = taskPage.tryRemoveMoneyGrowthFragment();
            } else {
                zTryRemoveMoneyGrowthFragment = false;
            }
            return Boxing.boxBoolean(zTryRemoveMoneyGrowthFragment);
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
