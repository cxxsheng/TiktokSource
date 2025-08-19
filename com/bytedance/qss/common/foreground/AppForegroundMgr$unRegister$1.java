package com.bytedance.qss.common.foreground;

import X.C0WT1;
import X.C0WT3;
import android.app.Application;
import android.content.Context;
import com.bytedance.qss.logger.LLog;
import java.util.Set;
import kotlin.Lazy;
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

@DebugMetadata(c = "com.bytedance.qss.common.foreground.AppForegroundMgr$unRegister$1", f = "AppForegroundMgr.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes14.dex */
public final class AppForegroundMgr$unRegister$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ C0WT3 $listener;
    public int label;
    public CoroutineScope p$;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AppForegroundMgr$unRegister$1(C0WT3 c0wt3, Continuation continuation) {
        super(2, continuation);
        this.$listener = c0wt3;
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
            LLog.LIZ("AppForegroundMgr", "unRegisterForegroundListener", new Object[0]);
            AppForegroundMgr appForegroundMgr = AppForegroundMgr.e;
            Lazy lazy = AppForegroundMgr.a;
            ((Set) lazy.getValue()).remove(this.$listener);
            if ((C0WT1.LIZIZ instanceof Application) && ((Set) lazy.getValue()).size() == 0 && AppForegroundMgr.c) {
                LLog.LJ.getClass();
                LLog.LIZJ("AppForegroundMgr", "member size is 0", new Object[0]);
                Context context = C0WT1.LIZIZ;
                if (context != null) {
                    ((Application) context).unregisterActivityLifecycleCallbacks(appForegroundMgr);
                    AppForegroundMgr.c = false;
                } else {
                    throw new TypeCastException("null cannot be cast to non-null type android.app.Application");
                }
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
