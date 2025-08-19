package com.bytedance.ies.argus.base;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.argus.base.ArgusInitializer;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Deferred;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.TimeoutKt;

@DebugMetadata(c = "com.bytedance.ies.argus.base.ArgusInitializer$innerEnsureExecuteSetupTask$time$1$1", f = "ArgusInitializer.kt", i = {}, l = {116}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes45.dex */
public final class ArgusInitializer$innerEnsureExecuteSetupTask$time$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ Ref.BooleanRef $asyncTimeout;
    public final /* synthetic */ Ref.ObjectRef<String> $setupMsg;
    public final /* synthetic */ long $timeWaiting;
    public int label;
    public final /* synthetic */ ArgusInitializer this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ArgusInitializer$innerEnsureExecuteSetupTask$time$1$1(long j, ArgusInitializer argusInitializer, Ref.ObjectRef<String> objectRef, Ref.BooleanRef booleanRef, Continuation<? super ArgusInitializer$innerEnsureExecuteSetupTask$time$1$1> continuation) {
        super(2, continuation);
        this.$timeWaiting = j;
        this.this$0 = argusInitializer;
        this.$setupMsg = objectRef;
        this.$asyncTimeout = booleanRef;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ArgusInitializer$innerEnsureExecuteSetupTask$time$1$1(this.$timeWaiting, this.this$0, this.$setupMsg, this.$asyncTimeout, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @DebugMetadata(c = "com.bytedance.ies.argus.base.ArgusInitializer$innerEnsureExecuteSetupTask$time$1$1$1", f = "ArgusInitializer.kt", i = {}, l = {119}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.bytedance.ies.argus.base.ArgusInitializer$innerEnsureExecuteSetupTask$time$1$1$1, reason: invalid class name */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ Ref.ObjectRef<String> $setupMsg;
        public Object L$0;
        public int label;
        public final /* synthetic */ ArgusInitializer this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(ArgusInitializer argusInitializer, Ref.ObjectRef<String> objectRef, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.this$0 = argusInitializer;
            this.$setupMsg = objectRef;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.this$0, this.$setupMsg, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Iterator it;
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i != 0) {
                if (i == 1) {
                    it = (Iterator) this.L$0;
                    ResultKt.throwOnFailure(obj);
                } else {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            } else {
                ResultKt.throwOnFailure(obj);
                List<? extends Pair<? extends ArgusInitializer.TaskPriority, ? extends Deferred<Unit>>> list = this.this$0.LIZIZ;
                if (list != null) {
                    it = list.iterator();
                }
                this.$setupMsg.element = "await async setup task";
                return Unit.INSTANCE;
            }
            while (it.hasNext()) {
                Pair pair = (Pair) it.next();
                Object first = pair.getFirst();
                Job job = (Job) pair.getSecond();
                if (first == ArgusInitializer.TaskPriority.HIGH) {
                    this.L$0 = it;
                    this.label = 1;
                    if (job.join(this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
            }
            this.$setupMsg.element = "await async setup task";
            return Unit.INSTANCE;
        }
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        try {
            if (i != 0) {
                if (i == 1) {
                    ResultKt.throwOnFailure(obj);
                } else {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            } else {
                ResultKt.throwOnFailure(obj);
                long j = this.$timeWaiting;
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.this$0, this.$setupMsg, null);
                this.label = 1;
                if (TimeoutKt.withTimeout(j, anonymousClass1, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.ie.ar.ba.ArgusInitializer$innerEnsureExecuteSetupTask$time$1$1", "invokeSuspend", "java/lang/Exception", ProfileManager.VERSION);
            this.this$0.LIZLLL();
            this.$setupMsg.element = "use sync setup task, await async timeout";
            this.$asyncTimeout.element = true;
        }
        return Unit.INSTANCE;
    }
}
