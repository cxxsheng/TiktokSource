package com.bytedance.oscar.common.lifecircle;

import X.C0WE2;
import X.C0WSS;
import android.app.Application;
import android.content.Context;
import com.bytedance.oscar.logger.LLog;
import kotlin.ResultKt;
import kotlin.TypeCastException;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.bytedance.oscar.common.lifecircle.AppLifeCircleMgr$unRegister$1", f = "AppLifeCircleMgr.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes14.dex */
public final class AppLifeCircleMgr$unRegister$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ C0WSS $callback;
    public int label;
    public CoroutineScope p$;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AppLifeCircleMgr$unRegister$1(C0WSS c0wss, Continuation continuation) {
        super(2, continuation);
        this.$callback = c0wss;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        AppLifeCircleMgr$unRegister$1 appLifeCircleMgr$unRegister$1 = new AppLifeCircleMgr$unRegister$1(this.$callback, continuation);
        appLifeCircleMgr$unRegister$1.p$ = (CoroutineScope) obj;
        return appLifeCircleMgr$unRegister$1;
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
            AppLifeCircleMgr appLifeCircleMgr = AppLifeCircleMgr.g;
            appLifeCircleMgr.getClass();
            synchronized (AppLifeCircleMgr.LIZ()) {
                Boxing.boxBoolean(AppLifeCircleMgr.LIZ().remove(this.$callback));
            }
            if ((C0WE2.LIZIZ instanceof Application) && AppLifeCircleMgr.LIZ().size() == 0 && AppLifeCircleMgr.d) {
                LLog.LIZIZ("AppLifeCircleMgr", "member size is 0", new Object[0]);
                Context context = C0WE2.LIZIZ;
                if (context != null) {
                    ((Application) context).unregisterActivityLifecycleCallbacks(appLifeCircleMgr);
                    AppLifeCircleMgr.d = false;
                } else {
                    throw new TypeCastException("null cannot be cast to non-null type android.app.Application");
                }
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
