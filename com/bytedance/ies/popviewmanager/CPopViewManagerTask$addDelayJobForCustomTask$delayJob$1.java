package com.bytedance.ies.popviewmanager;

import X.C19820912a4;
import java.util.concurrent.TimeUnit;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.Job;

@DebugMetadata(c = "com.bytedance.ies.popviewmanager.CPopViewManagerTask$addDelayJobForCustomTask$delayJob$1", f = "CPopViewManagerTask.kt", i = {0}, l = {649}, m = "invokeSuspend", n = {"$this$launch"}, s = {"L$0"})
/* loaded from: classes6.dex */
public final class CPopViewManagerTask$addDelayJobForCustomTask$delayJob$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ Ref.ObjectRef<Function4<String, PopViewState, PopViewState, Boolean, Unit>> $cancelCallBack;
    public final /* synthetic */ Function0<Unit> $delayBlock;
    public final /* synthetic */ long $delayTime;
    public final /* synthetic */ boolean $mustRunCancelBlock;
    public final /* synthetic */ C19820912a4 $this_addDelayJobForCustomTask;
    public /* synthetic */ Object L$0;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CPopViewManagerTask$addDelayJobForCustomTask$delayJob$1(long j, Ref.ObjectRef<Function4<String, PopViewState, PopViewState, Boolean, Unit>> objectRef, Function0<Unit> function0, boolean z, C19820912a4 c19820912a4, Continuation<? super CPopViewManagerTask$addDelayJobForCustomTask$delayJob$1> continuation) {
        super(2, continuation);
        this.$delayTime = j;
        this.$cancelCallBack = objectRef;
        this.$delayBlock = function0;
        this.$mustRunCancelBlock = z;
        this.$this_addDelayJobForCustomTask = c19820912a4;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        CPopViewManagerTask$addDelayJobForCustomTask$delayJob$1 cPopViewManagerTask$addDelayJobForCustomTask$delayJob$1 = new CPopViewManagerTask$addDelayJobForCustomTask$delayJob$1(this.$delayTime, this.$cancelCallBack, this.$delayBlock, this.$mustRunCancelBlock, this.$this_addDelayJobForCustomTask, continuation);
        cPopViewManagerTask$addDelayJobForCustomTask$delayJob$1.L$0 = obj;
        return cPopViewManagerTask$addDelayJobForCustomTask$delayJob$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineScope coroutineScope;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i == 1) {
                coroutineScope = (CoroutineScope) this.L$0;
                ResultKt.throwOnFailure(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } else {
            ResultKt.throwOnFailure(obj);
            coroutineScope = (CoroutineScope) this.L$0;
            long millis = TimeUnit.SECONDS.toMillis(this.$delayTime);
            this.L$0 = coroutineScope;
            this.label = 1;
            if (DelayKt.delay(millis, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        Job job = (Job) coroutineScope.getCoroutineContext().get(Job.Key);
        if (job != null && job.isCancelled()) {
            return Unit.INSTANCE;
        }
        Function4<String, PopViewState, PopViewState, Boolean, Unit> function4 = this.$cancelCallBack.element;
        if (function4 != null) {
            boolean z = this.$mustRunCancelBlock;
            C19820912a4 c19820912a4 = this.$this_addDelayJobForCustomTask;
            if (!z) {
                c19820912a4.LJI.getStateWrapper().LJFF(function4);
            }
        }
        Function0<Unit> function0 = this.$delayBlock;
        if (function0 != null) {
            function0.invoke();
        }
        return Unit.INSTANCE;
    }
}
