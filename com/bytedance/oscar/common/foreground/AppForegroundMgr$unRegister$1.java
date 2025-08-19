package com.bytedance.oscar.common.foreground;

import X.C0WE2;
import X.InterfaceC827660WSb;
import android.app.Application;
import android.content.Context;
import com.bytedance.oscar.logger.LLog;
import kotlin.ResultKt;
import kotlin.TypeCastException;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.bytedance.oscar.common.foreground.AppForegroundMgr$unRegister$1", f = "AppForegroundMgr.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes14.dex */
public final class AppForegroundMgr$unRegister$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ InterfaceC827660WSb $listener;
    public int label;
    public CoroutineScope p$;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AppForegroundMgr$unRegister$1(InterfaceC827660WSb interfaceC827660WSb, Continuation continuation) {
        super(2, continuation);
        this.$listener = interfaceC827660WSb;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        AppForegroundMgr$unRegister$1 appForegroundMgr$unRegister$1 = new AppForegroundMgr$unRegister$1(this.$listener, continuation);
        appForegroundMgr$unRegister$1.p$ = (CoroutineScope) obj;
        return appForegroundMgr$unRegister$1;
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
            LLog.LIZIZ("AppForegroundMgr", "unRegisterForegroundListener", new Object[0]);
            AppForegroundMgr appForegroundMgr = AppForegroundMgr.f;
            appForegroundMgr.getClass();
            AppForegroundMgr.LIZIZ().remove(this.$listener);
            if ((C0WE2.LIZIZ instanceof Application) && AppForegroundMgr.LIZIZ().size() == 0 && AppForegroundMgr.d) {
                LLog.LJIIIZ.getClass();
                LLog.LJ("AppForegroundMgr", "member size is 0", new Object[0]);
                Context context = C0WE2.LIZIZ;
                if (context != null) {
                    ((Application) context).unregisterActivityLifecycleCallbacks(appForegroundMgr);
                    AppForegroundMgr.d = false;
                } else {
                    throw new TypeCastException("null cannot be cast to non-null type android.app.Application");
                }
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
