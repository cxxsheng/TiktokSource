package com.ss.android.ugc.aweme.tools.infini.effect.ai;

import X.C084C;
import X.C0GHA;
import X.C1G59;
import X.C2268221DjV;
import X.C416320GDz;
import X.C418330GLs;
import androidx.core.view.MotionEventCompat;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.aicreation.AICreationTaskInfo;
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

@DebugMetadata(c = "com.ss.android.ugc.aweme.tools.infini.effect.ai.AIUgcFusionMarkPointLogicComponent$onCreate$1$1$1", f = "AIUgcFusionMarkPointComponent.kt", i = {0}, l = {MotionEventCompat.AXIS_GENERIC_16}, m = "invokeSuspend", n = {"taskId"}, s = {"L$0"})
/* loaded from: classes2.dex */
public final class AIUgcFusionMarkPointLogicComponent$onCreate$1$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ C418330GLs $unifyAigcLoadingState;
    public Object L$0;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AIUgcFusionMarkPointLogicComponent$onCreate$1$1$1(C418330GLs c418330GLs, Continuation<? super AIUgcFusionMarkPointLogicComponent$onCreate$1$1$1> continuation) {
        super(2, continuation);
        this.$unifyAigcLoadingState = c418330GLs;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new AIUgcFusionMarkPointLogicComponent$onCreate$1$1$1(this.$unifyAigcLoadingState, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        String taskId;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        String strLIZIZ = null;
        if (i != 0) {
            if (i == 1) {
                taskId = (String) this.L$0;
                ResultKt.throwOnFailure(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } else {
            ResultKt.throwOnFailure(obj);
            AICreationTaskInfo aICreationTaskInfo = this.$unifyAigcLoadingState.LJII;
            if (aICreationTaskInfo != null) {
                taskId = aICreationTaskInfo.getTaskId();
            } else {
                taskId = null;
            }
            C0GHA c0ghaLIZIZ = C2268221DjV.LIZ().LJJJI().LIZIZ();
            Intrinsics.checkNotNull(taskId);
            this.L$0 = taskId;
            this.label = 1;
            obj = c0ghaLIZIZ.LJIILIIL(taskId, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        C084C c084c = (C084C) obj;
        if (c084c == null || c084c.LIZ() != 0) {
            C416320GDz c416320GDz = C416320GDz.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("[aigc_ugc_fusion] tag:AIUgcFusionMarkPointLogicComponent msg:report failed, taskId:");
            sb.append(taskId);
            sb.append(' ');
            if (c084c != null) {
                strLIZIZ = c084c.LIZIZ();
            }
            sb.append(strLIZIZ);
            C1G59.LJI(c416320GDz, StringBuilderCache.release(sb));
        }
        return Unit.INSTANCE;
    }
}
