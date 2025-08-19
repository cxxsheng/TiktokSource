package com.bytedance.qss.common.manager;

import X.C827710WSg;
import X.C827900WSz;
import X.InterfaceC856650XcK;
import android.os.Looper;
import android.os.MessageQueue;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.logger.LLog;
import com.bytedance.qss.threads.DispatchType;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.GlobalScope;

@DebugMetadata(c = "com.bytedance.qss.common.manager.TaskManager$dispatchIdle$1", f = "TaskManager.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes53.dex */
public final class TaskManager$dispatchIdle$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ List $factories;
    public int label;
    public CoroutineScope p$;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TaskManager$dispatchIdle$1(List list, Continuation continuation) {
        super(2, continuation);
        this.$factories = list;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        TaskManager$dispatchIdle$1 taskManager$dispatchIdle$1 = new TaskManager$dispatchIdle$1(this.$factories, continuation);
        taskManager$dispatchIdle$1.p$ = (CoroutineScope) obj;
        return taskManager$dispatchIdle$1;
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
            final Ref.IntRef intRef = new Ref.IntRef();
            intRef.element = 0;
            Looper.myQueue().addIdleHandler(new MessageQueue.IdleHandler() { // from class: com.bytedance.qss.common.manager.TaskManager$dispatchIdle$1$idleHandler$1
                @Override // android.os.MessageQueue.IdleHandler
                public final boolean queueIdle() {
                    String str;
                    C827900WSz property;
                    Ref.IntRef intRef2 = intRef;
                    int i = intRef2.element;
                    intRef2.element = i + 1;
                    InterfaceC856650XcK interfaceC856650XcK = (InterfaceC856650XcK) CollectionsKt___CollectionsKt.getOrNull(this.LIZ.$factories, i);
                    LLog lLog = LLog.LJ;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("idle:");
                    if (interfaceC856650XcK != null && (property = interfaceC856650XcK.getProperty()) != null) {
                        str = property.LIZIZ;
                    } else {
                        str = null;
                    }
                    sb.append(str);
                    lLog.getClass();
                    LLog.LIZJ("TaskManager", StringBuilderCache.release(sb), new Object[0]);
                    if (interfaceC856650XcK != null) {
                        TaskManager.LIZJ.put(interfaceC856650XcK.getProperty().LIZIZ, BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, C827710WSg.LIZ((DispatchType) interfaceC856650XcK.getProperty().LIZ.getValue()), null, new AnonymousClass1(interfaceC856650XcK, null), 2, null));
                    }
                    if (i >= this.LIZ.$factories.size() - 1) {
                        return false;
                    }
                    return true;
                }

                @DebugMetadata(c = "com.bytedance.qss.common.manager.TaskManager$dispatchIdle$1$idleHandler$1$1", f = "TaskManager.kt", i = {0}, l = {140}, m = "invokeSuspend", n = {"$this$launch"}, s = {"L$0"})
                /* renamed from: com.bytedance.qss.common.manager.TaskManager$dispatchIdle$1$idleHandler$1$1, reason: invalid class name */
                /* loaded from: classes6.dex */
                public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
                    public final /* synthetic */ InterfaceC856650XcK $factory;
                    public Object L$0;
                    public int label;
                    public CoroutineScope p$;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    public AnonymousClass1(InterfaceC856650XcK interfaceC856650XcK, Continuation continuation) {
                        super(2, continuation);
                        this.$factory = interfaceC856650XcK;
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                        AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$factory, continuation);
                        anonymousClass1.p$ = (CoroutineScope) obj;
                        return anonymousClass1;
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
                            CoroutineScope coroutineScope = this.p$;
                            TaskManager taskManager = TaskManager.LJ;
                            InterfaceC856650XcK interfaceC856650XcK = this.$factory;
                            this.L$0 = coroutineScope;
                            this.label = 1;
                            if (taskManager.LIZIZ(interfaceC856650XcK, this) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                        }
                        return Unit.INSTANCE;
                    }
                }
            });
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
