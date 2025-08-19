package com.ss.android.ugc.aweme.servicimpl.aicreation.queue.retry;

import X.InterfaceC679930Qey;
import android.content.Context;
import androidx.core.view.MotionEventCompat;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.MainCoroutineDispatcher;

@DebugMetadata(c = "com.ss.android.ugc.aweme.servicimpl.aicreation.queue.retry.TaskUIHelper$runWithLoading$2", f = "TaskUIHelper.kt", i = {1}, l = {26, MotionEventCompat.AXIS_GENERIC_8}, m = "invokeSuspend", n = {"progressDialog"}, s = {"L$0"})
/* loaded from: classes45.dex */
public final class TaskUIHelper$runWithLoading$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ Function1<Continuation<? super Unit>, Object> $block;
    public final /* synthetic */ Context $context;
    public final /* synthetic */ CoroutineScope $coroutine;
    public Object L$0;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public TaskUIHelper$runWithLoading$2(Function1<? super Continuation<? super Unit>, ? extends Object> function1, Context context, CoroutineScope coroutineScope, Continuation<? super TaskUIHelper$runWithLoading$2> continuation) {
        super(2, continuation);
        this.$block = function1;
        this.$context = context;
        this.$coroutine = coroutineScope;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new TaskUIHelper$runWithLoading$2(this.$block, this.$context, this.$coroutine, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        InterfaceC679930Qey interfaceC679930Qey;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i != 1) {
                if (i == 2) {
                    interfaceC679930Qey = (InterfaceC679930Qey) this.L$0;
                    ResultKt.throwOnFailure(obj);
                    interfaceC679930Qey.dismiss();
                    return Unit.INSTANCE;
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        } else {
            ResultKt.throwOnFailure(obj);
            MainCoroutineDispatcher main = Dispatchers.getMain();
            TaskUIHelper$runWithLoading$2$progressDialog$1 taskUIHelper$runWithLoading$2$progressDialog$1 = new TaskUIHelper$runWithLoading$2$progressDialog$1(this.$context, this.$coroutine, null);
            this.label = 1;
            obj = BuildersKt.withContext(main, taskUIHelper$runWithLoading$2$progressDialog$1, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        InterfaceC679930Qey interfaceC679930Qey2 = (InterfaceC679930Qey) obj;
        Function1<Continuation<? super Unit>, Object> function1 = this.$block;
        this.L$0 = interfaceC679930Qey2;
        this.label = 2;
        if (function1.invoke(this) == coroutine_suspended) {
            return coroutine_suspended;
        }
        interfaceC679930Qey = interfaceC679930Qey2;
        interfaceC679930Qey.dismiss();
        return Unit.INSTANCE;
    }
}
