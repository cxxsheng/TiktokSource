package com.bytedance.ies.popviewmanager;

import X.C112J;
import X.C19527511Li;
import X.C19820912a4;
import X.C549160LYx;
import X.InterfaceC549150LYw;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.concurrent.CopyOnWriteArraySet;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS844S0100000_13;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.channels.Channel;

@DebugMetadata(c = "com.bytedance.ies.popviewmanager.CPopViewManagerTask$getAsyncResult$result$1", f = "CPopViewManagerTask.kt", i = {}, l = {399}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes6.dex */
public final class CPopViewManagerTask$getAsyncResult$result$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Boolean>, Object> {
    public final /* synthetic */ InterfaceC549150LYw $asyncTask;
    public final /* synthetic */ C112J $context;
    public final /* synthetic */ C19820912a4 $this_getAsyncResult;
    public /* synthetic */ Object L$0;
    public int label;
    public final /* synthetic */ CPopViewManagerTask this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CPopViewManagerTask$getAsyncResult$result$1(InterfaceC549150LYw interfaceC549150LYw, CPopViewManagerTask cPopViewManagerTask, C19820912a4 c19820912a4, C112J c112j, Continuation<? super CPopViewManagerTask$getAsyncResult$result$1> continuation) {
        super(2, continuation);
        this.$asyncTask = interfaceC549150LYw;
        this.this$0 = cPopViewManagerTask;
        this.$this_getAsyncResult = c19820912a4;
        this.$context = c112j;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        CPopViewManagerTask$getAsyncResult$result$1 cPopViewManagerTask$getAsyncResult$result$1 = new CPopViewManagerTask$getAsyncResult$result$1(this.$asyncTask, this.this$0, this.$this_getAsyncResult, this.$context, continuation);
        cPopViewManagerTask$getAsyncResult$result$1.L$0 = obj;
        return cPopViewManagerTask$getAsyncResult$result$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Boolean> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @DebugMetadata(c = "com.bytedance.ies.popviewmanager.CPopViewManagerTask$getAsyncResult$result$1$1", f = "CPopViewManagerTask.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.bytedance.ies.popviewmanager.CPopViewManagerTask$getAsyncResult$result$1$1, reason: invalid class name */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ InterfaceC549150LYw $asyncTask;
        public final /* synthetic */ C112J $context;
        public final /* synthetic */ C19820912a4 $this_getAsyncResult;
        public int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(InterfaceC549150LYw interfaceC549150LYw, C112J c112j, C19820912a4 c19820912a4, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$asyncTask = interfaceC549150LYw;
            this.$context = c112j;
            this.$this_getAsyncResult = c19820912a4;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.$asyncTask, this.$context, this.$this_getAsyncResult, continuation);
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
                    this.$asyncTask.runAsyncTask(this.$context);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.ie.popviewmanager.CPopViewManagerTask$getAsyncResult$result$1$1", "invokeSuspend", "java/lang/Throwable", ProfileManager.VERSION);
                    IExceptionHandlerKt.LIZJ(this.$this_getAsyncResult, th, "runAsyncTask");
                    C549160LYx.LIZ(this.$asyncTask, false);
                }
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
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
            BuildersKt__Builders_commonKt.launch$default((CoroutineScope) this.L$0, null, null, new AnonymousClass1(this.$asyncTask, this.$context, this.$this_getAsyncResult, null), 3, null);
            Channel<Boolean> asyncChannel = this.$asyncTask.getAsyncChannel();
            this.label = 1;
            obj = asyncChannel.receive(this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        if (!zBooleanValue) {
            C19527511Li.LIZ(new ALambdaS844S0100000_13(this.$this_getAsyncResult, 33));
            MobHelper mobHelper = MobHelper.LIZ;
            CopyOnWriteArraySet<String> copyOnWriteArraySet = this.this$0.j;
            C19820912a4 c19820912a4 = this.$this_getAsyncResult;
            mobHelper.getClass();
            MobHelper.LJIIIIZZ(copyOnWriteArraySet, c19820912a4);
            if (this.this$0.f) {
                C19527511Li.LIZIZ(this.$context.LIZ, "该弹窗因 asyncResult() 返回 false 未能成功展示。");
            }
            this.$this_getAsyncResult.LJI.getStateWrapper().LIZJ();
        }
        return Boxing.boxBoolean(zBooleanValue);
    }
}
