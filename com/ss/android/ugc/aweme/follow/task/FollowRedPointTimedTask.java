package com.ss.android.ugc.aweme.follow.task;

import android.content.Context;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.lego.LegoComponent;
import com.ss.android.ugc.aweme.lego.LegoTask;
import com.ss.android.ugc.aweme.lego.ProcessType;
import com.ss.android.ugc.aweme.lego.TriggerType;
import com.ss.android.ugc.aweme.lego.WorkType;
import com.ss.android.ugc.nimbleworker.Condition;
import com.ss.android.ugc.nimbleworker.ResourceType;
import com.ss.android.ugc.nimbleworker.ScheduleType;
import com.ss.android.ugc.nimbleworker.Worker;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS311S0000000_14;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;

/* loaded from: classes7.dex */
public final class FollowRedPointTimedTask implements LegoTask {
    public final Lazy a = LazyKt__LazyJVMKt.lazy(AFLambdaS311S0000000_14.get$arr$(603));

    @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.nimbleworker.Worker
    public final /* synthetic */ Worker.Result doWork() {
        return LegoTask.CC.$default$doWork(this);
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.aweme.lego.LegoComponent, com.ss.android.ugc.nimbleworker.Task
    public final /* synthetic */ Condition getCondition() {
        return LegoTask.CC.$default$getCondition(this);
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.nimbleworker.Task
    public final /* synthetic */ int getPriority() {
        return LegoTask.CC.$default$getPriority(this);
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.nimbleworker.Task
    public final /* synthetic */ ResourceType getResourceType() {
        return LegoTask.CC.$default$getResourceType(this);
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.nimbleworker.Task
    public final /* synthetic */ ScheduleType getScheduleType() {
        return LegoTask.CC.$default$getScheduleType(this);
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoTask
    public final /* synthetic */ int getState() {
        return LegoTask.CC.$default$getState(this);
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoComponent, com.ss.android.ugc.nimbleworker.Task
    public final /* synthetic */ Worker getWorker() {
        LegoComponent.CC.$default$getWorker(this);
        return this;
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoComponent, com.ss.android.ugc.nimbleworker.Task
    public final /* synthetic */ String key() {
        return getClass().getSimpleName();
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoTask
    public final /* synthetic */ ProcessType process() {
        return ProcessType.MAIN;
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoTask
    public final /* synthetic */ boolean serialExecute() {
        return LegoTask.CC.$default$serialExecute(this);
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoComponent
    public final int targetProcess() {
        return 1;
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoComponent
    public final /* synthetic */ TriggerType triggerType() {
        return TriggerType.TASK_BOOT_FINISH;
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoTask
    public final WorkType type() {
        return WorkType.BOOT_FINISH;
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.aweme.lego.LegoComponent
    public final void run(Context context) {
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO()), null, null, new AnonymousClass1(null), 3, null);
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.follow.task.FollowRedPointTimedTask$run$1", f = "FollowRedPointTimedTask.kt", i = {}, l = {31}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.follow.task.FollowRedPointTimedTask$run$1, reason: invalid class name */
    /* loaded from: classes54.dex */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public int label;

        public AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return FollowRedPointTimedTask.this.new AnonymousClass1(continuation);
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
                if (i == 1) {
                    ResultKt.throwOnFailure(obj);
                } else {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            } else {
                ResultKt.throwOnFailure(obj);
                FollowRedPointTimedTask followRedPointTimedTask = FollowRedPointTimedTask.this;
                this.label = 1;
                if (followRedPointTimedTask.LIZ(this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x004c  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0085  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x008b  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:15:0x0071 -> B:11:0x002c). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LIZ(kotlin.coroutines.Continuation<? super kotlin.Unit> r16) {
        /*
            r15 = this;
            r3 = r16
            boolean r0 = r3 instanceof com.ss.android.ugc.aweme.follow.task.FollowRedPointTimedTask$doTimedTask$1
            if (r0 == 0) goto L85
            r7 = r3
            com.ss.android.ugc.aweme.follow.task.FollowRedPointTimedTask$doTimedTask$1 r7 = (com.ss.android.ugc.aweme.follow.task.FollowRedPointTimedTask$doTimedTask$1) r7
            int r2 = r7.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto L85
            int r2 = r2 - r1
            r7.label = r2
        L14:
            java.lang.Object r1 = r7.result
            java.lang.Object r6 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r7.label
            r5 = 1
            java.lang.String r4 = "last_time"
            if (r0 == 0) goto L74
            if (r0 != r5) goto L8e
            long r2 = r7.J$0
            java.lang.Object r8 = r7.L$0
            com.ss.android.ugc.aweme.follow.task.FollowRedPointTimedTask r8 = (com.ss.android.ugc.aweme.follow.task.FollowRedPointTimedTask) r8
            kotlin.ResultKt.throwOnFailure(r1)
        L2c:
            kotlin.Lazy r0 = r8.a
            java.lang.Object r9 = r0.getValue()
            com.bytedance.keva.Keva r9 = (com.bytedance.keva.Keva) r9
            long r0 = java.lang.System.currentTimeMillis()
            r9.storeLong(r4, r0)
            r9 = 0
            com.ss.android.ugc.aweme.notice.api.count.NoticeCountService r1 = com.ss.android.ugc.aweme.notice.api.NoticeManager.LIZJ()
            r0 = 11
            r1.pullUnReadSocialCountAuto(r9, r0)
        L45:
            r9 = 60000(0xea60, double:2.9644E-319)
            int r0 = (r2 > r9 ? 1 : (r2 == r9 ? 0 : -1))
            if (r0 < 0) goto L8b
            kotlin.Lazy r0 = r8.a
            java.lang.Object r9 = r0.getValue()
            com.bytedance.keva.Keva r9 = (com.bytedance.keva.Keva) r9
            r0 = 0
            long r0 = r9.getLong(r4, r0)
            long r13 = java.lang.System.currentTimeMillis()
            long r11 = r13 - r0
            long r11 = r11 / r2
            r9 = 1
            long r11 = r11 + r9
            long r11 = r11 * r2
            long r0 = r0 + r11
            long r0 = r0 - r13
            r7.L$0 = r8
            r7.J$0 = r2
            r7.label = r5
            java.lang.Object r0 = kotlinx.coroutines.DelayKt.delay(r0, r7)
            if (r0 != r6) goto L2c
            return r6
        L74:
            kotlin.ResultKt.throwOnFailure(r1)
            kotlin.Lazy r0 = com.ss.android.ugc.aweme.experiment.FollowRedPointTimedSettings.LIZ
            java.lang.Object r0 = r0.getValue()
            java.lang.Number r0 = (java.lang.Number) r0
            long r2 = r0.longValue()
            r8 = r15
            goto L45
        L85:
            com.ss.android.ugc.aweme.follow.task.FollowRedPointTimedTask$doTimedTask$1 r7 = new com.ss.android.ugc.aweme.follow.task.FollowRedPointTimedTask$doTimedTask$1
            r7.<init>(r15, r3)
            goto L14
        L8b:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L8e:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.follow.task.FollowRedPointTimedTask.LIZ(kotlin.coroutines.Continuation):java.lang.Object");
    }
}
