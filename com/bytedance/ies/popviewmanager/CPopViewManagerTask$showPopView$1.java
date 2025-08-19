package com.bytedance.ies.popviewmanager;

import X.C112J;
import X.C19820912a4;
import X.C548990LYg;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.popviewmanager.monitor.TaskRunningMsgManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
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

@DebugMetadata(c = "com.bytedance.ies.popviewmanager.CPopViewManagerTask$showPopView$1", f = "CPopViewManagerTask.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes6.dex */
public final class CPopViewManagerTask$showPopView$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ C112J $context;
    public final /* synthetic */ C19820912a4 $this_showPopView;
    public int label;
    public final /* synthetic */ CPopViewManagerTask this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CPopViewManagerTask$showPopView$1(CPopViewManagerTask cPopViewManagerTask, C19820912a4 c19820912a4, C112J c112j, Continuation<? super CPopViewManagerTask$showPopView$1> continuation) {
        super(2, continuation);
        this.this$0 = cPopViewManagerTask;
        this.$this_showPopView = c19820912a4;
        this.$context = c112j;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new CPopViewManagerTask$showPopView$1(this.this$0, this.$this_showPopView, this.$context, continuation);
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
            try {
                if (this.this$0.LIZIZ(this.$this_showPopView, this.$context)) {
                    this.this$0.LJIIJJI(this.$this_showPopView, this.$context);
                } else {
                    this.this$0.LJIIIIZZ();
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.ie.popviewmanager.CPopViewManagerTask$showPopView$1", "invokeSuspend", "java/lang/Throwable", ProfileManager.VERSION);
                this.$this_showPopView.LJI.getStateWrapper().LIZJ();
                this.this$0.LJIIIIZZ();
                IExceptionHandlerKt.LIZJ(this.$this_showPopView, th, "popview showPopView failed");
            }
            TaskRunningMsgManager taskRunningMsgManager = this.this$0.r;
            String taskId = this.$this_showPopView.LIZIZ;
            taskRunningMsgManager.getClass();
            Intrinsics.checkNotNullParameter(taskId, "taskId");
            C548990LYg c548990LYg = taskRunningMsgManager.LIZIZ().get(taskId);
            if (c548990LYg != null) {
                c548990LYg.LIZJ = System.currentTimeMillis() - c548990LYg.LIZ;
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
