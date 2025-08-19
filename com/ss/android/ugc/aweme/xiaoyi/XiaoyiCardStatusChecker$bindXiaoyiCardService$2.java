package com.ss.android.ugc.aweme.xiaoyi;

import android.content.ComponentName;
import android.content.Intent;
import android.content.ServiceConnection;
import android.content.pm.ResolveInfo;
import android.content.pm.ServiceInfo;
import android.os.IBinder;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.lego.experiment.LandingPageClientInGroupValue;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;
import java.util.concurrent.atomic.AtomicBoolean;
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
import kotlinx.coroutines.CancellableContinuation;
import kotlinx.coroutines.CancellableContinuationImpl;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.xiaoyi.XiaoyiCardStatusChecker$bindXiaoyiCardService$2", f = "XiaoyiCardStatusChecker.kt", i = {0}, l = {73}, m = "invokeSuspend", n = {"intent"}, s = {"L$0"})
/* loaded from: classes3.dex */
public final class XiaoyiCardStatusChecker$bindXiaoyiCardService$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Boolean>, Object> {
    public Object L$0;
    public int label;

    public XiaoyiCardStatusChecker$bindXiaoyiCardService$2(Continuation<? super XiaoyiCardStatusChecker$bindXiaoyiCardService$2> continuation) {
        super(2, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new XiaoyiCardStatusChecker$bindXiaoyiCardService$2(continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Boolean> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        boolean z;
        ServiceInfo serviceInfo;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        boolean zBooleanValue = true;
        try {
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.xia.XiaoyiCardStatusChecker$bindXiaoyiCardService$2", "invokeSuspend", "java/lang/Exception", ProfileManager.VERSION);
        }
        if (i != 0) {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        } else {
            ResultKt.throwOnFailure(obj);
            Intent intent = new Intent();
            intent.setClassName("com.huawei.ohos.suggestion", "com.huawei.hms.support.api.push.service.HmsMsgService");
            AppContextManager appContextManager = AppContextManager.INSTANCE;
            ResolveInfo resolveInfoResolveService = appContextManager.getApplicationContext().getPackageManager().resolveService(intent, LandingPageClientInGroupValue.MICRO_GAME_IN_GROUP);
            if (resolveInfoResolveService != null && (serviceInfo = resolveInfoResolveService.serviceInfo) != null && serviceInfo.exported) {
                z = true;
            } else {
                z = false;
            }
            if (z && resolveInfoResolveService.serviceInfo.permission == null) {
                this.L$0 = intent;
                this.label = 1;
                final CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(IntrinsicsKt__IntrinsicsJvmKt.intercepted(this), 1);
                cancellableContinuationImpl.initCancellability();
                final AtomicBoolean atomicBoolean = new AtomicBoolean(false);
                if (!GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_StartServiceLancet_bindService(appContextManager.getApplicationContext(), intent, new ServiceConnection() { // from class: X.0I15
                    public AsyncContext _async_context;

                    @Override // android.content.ServiceConnection
                    public final void onServiceDisconnected(ComponentName name) {
                        Intrinsics.checkNotNullParameter(name, "name");
                        if (atomicBoolean.compareAndSet(false, true)) {
                            CancellableContinuation<Boolean> cancellableContinuation = cancellableContinuationImpl;
                            Boolean bool = Boolean.TRUE;
                            Result.m1866constructorimpl(bool);
                            cancellableContinuation.resumeWith(bool);
                        }
                    }

                    @Override // android.content.ServiceConnection
                    public final void onServiceConnected(ComponentName name, IBinder service) {
                        boolean zReplay = CallbackContextCarrier.replay(this._async_context);
                        try {
                            Intrinsics.checkNotNullParameter(name, "name");
                            Intrinsics.checkNotNullParameter(service, "service");
                            if (atomicBoolean.compareAndSet(false, true)) {
                                CancellableContinuation<Boolean> cancellableContinuation = cancellableContinuationImpl;
                                Boolean bool = Boolean.TRUE;
                                Result.m1866constructorimpl(bool);
                                cancellableContinuation.resumeWith(bool);
                            }
                        } finally {
                            CallbackContextCarrier.restore(zReplay);
                        }
                    }
                }, 1) && atomicBoolean.compareAndSet(false, true)) {
                    Boolean boolBoxBoolean = Boxing.boxBoolean(false);
                    Result.m1866constructorimpl(boolBoxBoolean);
                    cancellableContinuationImpl.resumeWith(boolBoxBoolean);
                }
                obj = cancellableContinuationImpl.getResult();
                if (obj == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                    DebugProbesKt.probeCoroutineSuspended(this);
                }
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return Boxing.boxBoolean(zBooleanValue);
        }
        zBooleanValue = ((Boolean) obj).booleanValue();
        return Boxing.boxBoolean(zBooleanValue);
    }
}
