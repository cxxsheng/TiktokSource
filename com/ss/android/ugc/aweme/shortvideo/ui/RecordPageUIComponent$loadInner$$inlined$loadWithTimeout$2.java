package com.ss.android.ugc.aweme.shortvideo.ui;

import X.C1339120kqJ;
import X.C1G59;
import X.C690140QvR;
import X.InterfaceC690160QvT;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.services.composer.performance.ScheduleType;
import com.ss.android.ugc.aweme.shortvideo.config.RecordPageComponentDelayTimingTimeout;
import com.ss.android.ugc.aweme.shortvideo.config.RecordPageComponentDelayTimingTimeoutTime;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.CancellableContinuation;
import kotlinx.coroutines.CancellableContinuationImpl;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.TimeoutKt;

@DebugMetadata(c = "com.ss.android.ugc.aweme.shortvideo.ui.RecordPageUIComponent$loadInner$$inlined$loadWithTimeout$2", f = "RecordPageUIComponent.kt", i = {0}, l = {166}, m = "invokeSuspend", n = {"scheduleListener"}, s = {"L$0"})
/* loaded from: classes9.dex */
public final class RecordPageUIComponent$loadInner$$inlined$loadWithTimeout$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ ScheduleType $scheduleType;
    public final /* synthetic */ ScheduleType $scheduleType$inlined;
    public final /* synthetic */ long $time;
    public Object L$0;
    public int label;
    public final /* synthetic */ RecordPageUIComponent this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RecordPageUIComponent$loadInner$$inlined$loadWithTimeout$2(long j, ScheduleType scheduleType, Continuation continuation, ScheduleType scheduleType2, RecordPageUIComponent recordPageUIComponent) {
        super(2, continuation);
        this.$time = j;
        this.$scheduleType = scheduleType;
        this.$scheduleType$inlined = scheduleType2;
        this.this$0 = recordPageUIComponent;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new RecordPageUIComponent$loadInner$$inlined$loadWithTimeout$2(this.$time, this.$scheduleType, continuation, this.$scheduleType$inlined, this.this$0);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.shortvideo.ui.RecordPageUIComponent$loadInner$$inlined$loadWithTimeout$2$1", f = "RecordPageUIComponent.kt", i = {}, l = {184}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.shortvideo.ui.RecordPageUIComponent$loadInner$$inlined$loadWithTimeout$2$1, reason: invalid class name */
    /* loaded from: classes6.dex */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Boolean>, Object> {
        public final /* synthetic */ Ref.ObjectRef $scheduleListener;
        public final /* synthetic */ ScheduleType $scheduleType;
        public final /* synthetic */ ScheduleType $scheduleType$inlined;
        public Object L$0;
        public Object L$1;
        public Object L$2;
        public int label;
        public final /* synthetic */ RecordPageUIComponent this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(Ref.ObjectRef objectRef, ScheduleType scheduleType, Continuation continuation, ScheduleType scheduleType2, RecordPageUIComponent recordPageUIComponent) {
            super(2, continuation);
            this.$scheduleListener = objectRef;
            this.$scheduleType = scheduleType;
            this.$scheduleType$inlined = scheduleType2;
            this.this$0 = recordPageUIComponent;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.$scheduleListener, this.$scheduleType, continuation, this.$scheduleType$inlined, this.this$0);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Boolean> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r2v0, types: [T, X.0QuZ, java.lang.Object] */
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
                Ref.ObjectRef objectRef = this.$scheduleListener;
                final ScheduleType scheduleType = this.$scheduleType;
                this.L$0 = objectRef;
                this.L$1 = scheduleType;
                this.label = 1;
                final CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(IntrinsicsKt__IntrinsicsJvmKt.intercepted(this), 1);
                cancellableContinuationImpl.initCancellability();
                final ScheduleType scheduleType2 = this.$scheduleType$inlined;
                final RecordPageUIComponent recordPageUIComponent = this.this$0;
                ?? r2 = new InterfaceC690160QvT() { // from class: X.0QuZ
                    @Override // X.InterfaceC690160QvT
                    public final void LIZ(ScheduleType state) {
                        Intrinsics.checkNotNullParameter(state, "state");
                        if (scheduleType == state) {
                            CancellableContinuation cancellableContinuation = cancellableContinuationImpl;
                            Boolean bool = Boolean.TRUE;
                            Result.m1866constructorimpl(bool);
                            cancellableContinuation.resumeWith(bool);
                            C1339120kqJ c1339120kqJ = C1339120kqJ.LIZIZ;
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("trigger lazy load component, scheduleType ");
                            sb.append(scheduleType2);
                            sb.append(", timeoutEnable=");
                            sb.append(RecordPageComponentDelayTimingTimeout.LIZ());
                            sb.append(", time=");
                            sb.append(RecordPageComponentDelayTimingTimeoutTime.LIZ());
                            C1G59.LJIILIIL(c1339120kqJ, StringBuilderCache.release(sb));
                            recordPageUIComponent.s0().LLJJIJIIJIL();
                        }
                    }
                };
                C690140QvR.LIZ.add(r2);
                objectRef.element = r2;
                obj = cancellableContinuationImpl.getResult();
                if (obj == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                    DebugProbesKt.probeCoroutineSuspended(this);
                }
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return obj;
        }
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Ref.ObjectRef objectRef;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i == 1) {
                objectRef = (Ref.ObjectRef) this.L$0;
                ResultKt.throwOnFailure(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } else {
            ResultKt.throwOnFailure(obj);
            objectRef = new Ref.ObjectRef();
            long j = this.$time;
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(objectRef, this.$scheduleType, null, this.$scheduleType$inlined, this.this$0);
            this.L$0 = objectRef;
            this.label = 1;
            obj = TimeoutKt.withTimeoutOrNull(j, anonymousClass1, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        if (obj == null) {
            T t2 = objectRef.element;
            if (t2 != 0) {
                Boxing.boxBoolean(C690140QvR.LIZ.remove(t2));
            }
            C1339120kqJ c1339120kqJ = C1339120kqJ.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("trigger lazy load component, scheduleType ");
            sb.append(this.$scheduleType$inlined);
            sb.append(", timeoutEnable=");
            sb.append(RecordPageComponentDelayTimingTimeout.LIZ());
            sb.append(", time=");
            sb.append(RecordPageComponentDelayTimingTimeoutTime.LIZ());
            C1G59.LJIILIIL(c1339120kqJ, StringBuilderCache.release(sb));
            this.this$0.s0().LLJJIJIIJIL();
        }
        return Unit.INSTANCE;
    }
}
