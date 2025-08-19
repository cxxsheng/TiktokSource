package com.bytedance.timon.network.hook.impl;

import X.C1242750iKs;
import X.C1248890iUm;
import X.InterfaceC1248910iUo;
import X.InterfaceC1248920iUp;
import X.InterfaceC1248930iUq;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.helios.statichook.api.ActionInvoker;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.Result;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.timon.network.hook.api.config.Constant$HookType;
import com.bytedance.timonbase.TimonIgnoreToken;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import kotlin.ResultKt;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.internal.AFLambdaS363S0000000_10;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes21.dex */
public final class NetworkHookInvoker implements ActionInvoker {
    @Override // com.bytedance.helios.statichook.api.ActionInvoker
    public void postInvoke(int i, String str, String str2, Object obj, Object[] objArr, Object obj2, ExtraInfo extraInfo, boolean z) {
    }

    private final String getStackTrace() {
        Thread threadCurrentThread = ThreadMethodProxy.currentThread();
        Intrinsics.checkExpressionValueIsNotNull(threadCurrentThread, "Thread.currentThread()");
        StackTraceElement[] stackTrace = threadCurrentThread.getStackTrace();
        Intrinsics.checkExpressionValueIsNotNull(stackTrace, "Thread.currentThread().stackTrace");
        return ArraysKt___ArraysKt.joinToString$default(stackTrace, "\n", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, AFLambdaS363S0000000_10.get$arr$(21), 30, (Object) null);
    }

    @Override // com.bytedance.helios.statichook.api.ActionInvoker
    public Result preInvoke(int i, String str, String str2, Object obj, Object[] objArr, String str3, ExtraInfo extraInfo) {
        Object objAddInterceptor;
        Object objCreateFailure;
        Object objCreateFailure2;
        if (!C1248890iUm.LJFF) {
            return new Result(false, null);
        }
        if (!C1248890iUm.LIZ) {
            return new Result(false, null);
        }
        switch (i) {
            case 8400100:
                InterfaceC1248930iUq interfaceC1248930iUqLIZIZ = C1248890iUm.LIZIZ(Constant$HookType.TTNET);
                if (interfaceC1248930iUqLIZIZ != null) {
                    interfaceC1248930iUqLIZIZ.addInterceptor(obj, new C1242750iKs());
                    break;
                }
                break;
            case 8400101:
                InterfaceC1248920iUp interfaceC1248920iUp = (InterfaceC1248920iUp) C1248890iUm.LIZIZ(Constant$HookType.TTNET);
                if (interfaceC1248920iUp != null) {
                    interfaceC1248920iUp.handleResponse(obj, objArr, new C1242750iKs());
                    break;
                }
                break;
            case 8400102:
                InterfaceC1248930iUq interfaceC1248930iUqLIZIZ2 = C1248890iUm.LIZIZ(Constant$HookType.OKHTTP);
                if (interfaceC1248930iUqLIZIZ2 != null) {
                    interfaceC1248930iUqLIZIZ2.addInterceptor(obj, new C1242750iKs());
                    break;
                }
                break;
            case 8400103:
                InterfaceC1248930iUq interfaceC1248930iUqLIZIZ3 = C1248890iUm.LIZIZ(Constant$HookType.URL_CONNECTION);
                if (interfaceC1248930iUqLIZIZ3 != null && (objAddInterceptor = interfaceC1248930iUqLIZIZ3.addInterceptor(obj, new C1242750iKs())) != null) {
                    return new Result(true, objAddInterceptor);
                }
                break;
            case 8400104:
                if (TimonIgnoreToken.INSTANCE.get(String.valueOf(8400104)) != null) {
                    return new Result(false, null);
                }
                try {
                    InterfaceC1248910iUo interfaceC1248910iUo = (InterfaceC1248910iUo) C1248890iUm.LIZIZ(Constant$HookType.WEBVIEW);
                    if (interfaceC1248910iUo != null) {
                        objCreateFailure = interfaceC1248910iUo.addHookLoadUrl(obj, objArr, new C1242750iKs());
                    } else {
                        objCreateFailure = null;
                    }
                    kotlin.Result.m1866constructorimpl(objCreateFailure);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.tim.n.hoo.im.NetworkHookInvoker", "preInvoke", "java/lang/Throwable", ProfileManager.VERSION);
                    objCreateFailure = ResultKt.createFailure(th);
                    kotlin.Result.m1866constructorimpl(objCreateFailure);
                }
                kotlin.Result.m1869exceptionOrNullimpl(objCreateFailure);
                kotlin.Result.m1872isFailureimpl(objCreateFailure);
                break;
            case 8400105:
                if (TimonIgnoreToken.INSTANCE.get(String.valueOf(8400105)) != null) {
                    return new Result(false, null);
                }
                try {
                    InterfaceC1248910iUo interfaceC1248910iUo2 = (InterfaceC1248910iUo) C1248890iUm.LIZIZ(Constant$HookType.WEBVIEW);
                    if (interfaceC1248910iUo2 != null) {
                        objCreateFailure2 = interfaceC1248910iUo2.addSetWebViewClient(obj, objArr, new C1242750iKs());
                    } else {
                        objCreateFailure2 = null;
                    }
                    kotlin.Result.m1866constructorimpl(objCreateFailure2);
                } catch (Throwable th2) {
                    CatcherTrace.reportThrowable(th2, "c.b.tim.n.hoo.im.NetworkHookInvoker", "preInvoke", "java/lang/Throwable", ProfileManager.VERSION);
                    objCreateFailure2 = ResultKt.createFailure(th2);
                    kotlin.Result.m1866constructorimpl(objCreateFailure2);
                }
                kotlin.Result.m1869exceptionOrNullimpl(objCreateFailure2);
                kotlin.Result.m1872isFailureimpl(objCreateFailure2);
                break;
        }
        return new Result(false, null);
    }
}
