package com.ss.android.ugc.aweme.commerce.sdk.mall.entrance.helper;

import X.C0NEI;
import X.C0NFQ;
import X.C0NFR;
import X.C1532120prb;
import X.C1532150pre;
import X.C594630NDu;
import X.InterfaceC595830NIk;
import android.app.Application;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.hybrid.card.service.ECLynxAnnieXService;
import com.bytedance.android.ec.hybrid.log.mall.ECMallLogUtil;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.lynx.hybrid.utils.LogLevel;
import com.bytedance.lynx.service.api.ILynxKitService;
import com.bytedance.lynx.service.model.HybridKitServiceConfig;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.deviceregister.DeviceRegisterManager;
import com.ss.android.ugc.aweme.commerce.sdk.mall.ab.FixLynxEnsureInitializeAB;
import com.ss.android.ugc.aweme.commerce.sdk.mall.ab.FixLynxInitReportAB;
import com.ss.android.ugc.aweme.framework.services.ServiceManager;
import com.ss.android.ugc.aweme.framework.services.ServiceProvider;
import com.ss.android.ugc.aweme.legoImp.task.LynxServiceInitTask;
import com.ss.android.ugc.aweme.legou.biz.api.quality.LegouExperimentServiceDefault;
import com.ss.android.ugc.aweme.utils.Logger;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;
import java.lang.reflect.Method;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import kotlin.ExceptionsKt__ExceptionsKt;
import kotlin.Lazy;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS311S0000000_14;
import kotlin.jvm.internal.Intrinsics;
import m.l.lynx.svs.api.ILynxService;
import m.l.lynx.svs.impl.LynxServiceImpl;

/* loaded from: classes7.dex */
public final class EntranceLynxEnvHelper {
    public static volatile boolean LIZIZ;
    public static volatile boolean LIZJ;
    public static final EntranceLynxEnvHelper LIZ = new EntranceLynxEnvHelper();
    public static final CountDownLatch LIZLLL = new CountDownLatch(1);

    /* JADX WARN: Type inference failed for: r0v14, types: [T, kotlin.Unit] */
    public static void LIZIZ() {
        try {
            long jCurrentTimeMillis = System.currentTimeMillis();
            ILynxService iLynxServiceLIZLLL = LynxServiceImpl.LIZLLL();
            Application application = ApplicationHolder.getApplication();
            Intrinsics.checkNotNullExpressionValue(application, "getApplication(...)");
            iLynxServiceLIZLLL.LIZIZ(application, null);
            Lazy lazy = ECMallLogUtil.LIZ;
            C0NFQ c0nfq = C0NFQ.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("puffone-LynxEnvHelper.tryInitLynxEnv() timeDuration: ");
            sb.append(System.currentTimeMillis() - jCurrentTimeMillis);
            ECMallLogUtil.LIZLLL(c0nfq, StringBuilderCache.release(sb));
            CallScope callScope = new CallScope();
            AwemePaasTargetUtilsKt.getCurrentAppTarget();
            if (!callScope.getHasMatched()) {
                callScope.getCallResult().value = Unit.INSTANCE;
            }
            callScope.getCallResult();
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.com2.sd.ma.ent.h.ent9", "trinlyenv", "java/lang/Throwable", ProfileManager.VERSION);
            Lazy lazy2 = ECMallLogUtil.LIZ;
            C0NFQ c0nfq2 = C0NFQ.LIZIZ;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("init lynx env failed: ");
            sb2.append(ExceptionsKt__ExceptionsKt.stackTraceToString(th));
            ECMallLogUtil.LIZIZ(c0nfq2, StringBuilderCache.release(sb2));
            String message = th.getMessage();
            if (message == null) {
                message = "none";
            }
            Logger.d("puffone-LynxEnvHelper.tryInitLynxEnv", message);
        }
    }

    public static void LIZJ() {
        if (ECLynxAnnieXService.LIZJ()) {
            return;
        }
        try {
            Object objNewInstance = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.bytedance.lynx.service.impl.HybridKitServiceImpl").newInstance();
            Intrinsics.checkNotNull(objNewInstance, "null cannot be cast to non-null type com.bytedance.lynx.service.api.ILynxKitService");
            if (((ILynxKitService) objNewInstance) == null || ServiceManager.get().getServiceForReal(ILynxKitService.class) != null) {
                return;
            }
            ServiceManager.get().bind(ILynxKitService.class, C594630NDu.LIZ);
            Application application = ApplicationHolder.getApplication();
            Intrinsics.checkNotNullExpressionValue(application, "getApplication(...)");
            HybridKitServiceConfig.Builder builder = new HybridKitServiceConfig.Builder(application);
            AppContextManager appContextManager = AppContextManager.INSTANCE;
            builder.LIZIZ = String.valueOf(appContextManager.getAppId());
            builder.LIZJ = appContextManager.getVersionName();
            String deviceId = DeviceRegisterManager.getDeviceId();
            Intrinsics.checkNotNullExpressionValue(deviceId, "getDeviceId(...)");
            builder.LIZIZ(deviceId);
            builder.LJ = String.valueOf(appContextManager.getUpdateVersionCode());
            builder.LIZLLL = appContextManager.getChannel();
            builder.LJI = false;
            builder.LJIIIIZZ = true;
            C1532150pre c1532150pre = C1532150pre.LJ;
            c1532150pre.getClass();
            String str = C1532120prb.LIZ;
            builder.LIZ = "gecko.zijieapi.com";
            String strLIZ = c1532150pre.LIZ();
            Intrinsics.checkNotNullExpressionValue(strLIZ, "getGeckoAccessKey(...)");
            builder.LJII = strLIZ;
            builder.LJIIIZ = new C0NEI(new InterfaceC595830NIk() { // from class: X.0NEp
                @Override // X.InterfaceC595830NIk
                public final void LIZIZ(String extraMsg, String tag, Throwable e) {
                    Intrinsics.checkNotNullParameter(e, "e");
                    Intrinsics.checkNotNullParameter(extraMsg, "extraMsg");
                    Intrinsics.checkNotNullParameter(tag, "tag");
                    Lazy lazy = ECMallLogUtil.LIZ;
                    C0NFR c0nfr = C0NFR.LIZIZ;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("lynx service on reject, onLog: ");
                    sb.append(extraMsg);
                    sb.append(", error is ");
                    sb.append(e.getMessage());
                    ECMallLogUtil.LIZIZ(c0nfr, StringBuilderCache.release(sb));
                }

                @Override // X.InterfaceC595830NIk
                public final void LIZ(LogLevel logLevel, String msg, String tag) {
                    Intrinsics.checkNotNullParameter(msg, "msg");
                    Intrinsics.checkNotNullParameter(logLevel, "logLevel");
                    Intrinsics.checkNotNullParameter(tag, "tag");
                    int i = C594860NEr.LIZ[logLevel.ordinal()];
                    if (i != 1) {
                        if (i != 2) {
                            if (i != 3) {
                                Lazy lazy = ECMallLogUtil.LIZ;
                                C589380MxJ c589380MxJ = C589380MxJ.LIZIZ;
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append(tag);
                                sb.append(" :: onLog: ");
                                sb.append(msg);
                                ECMallLogUtil.LIZLLL(c589380MxJ, StringBuilderCache.release(sb));
                                return;
                            }
                            Lazy lazy2 = ECMallLogUtil.LIZ;
                            C589380MxJ c589380MxJ2 = C589380MxJ.LIZIZ;
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append(tag);
                            sb2.append(" :: onLog: ");
                            sb2.append(msg);
                            ECMallLogUtil.LJIIIIZZ(c589380MxJ2, StringBuilderCache.release(sb2));
                            return;
                        }
                        Lazy lazy3 = ECMallLogUtil.LIZ;
                        C589380MxJ c589380MxJ3 = C589380MxJ.LIZIZ;
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append(tag);
                        sb3.append(" :: onLog: ");
                        sb3.append(msg);
                        ECMallLogUtil.LIZIZ(c589380MxJ3, StringBuilderCache.release(sb3));
                        return;
                    }
                    Lazy lazy4 = ECMallLogUtil.LIZ;
                    C589380MxJ c589380MxJ4 = C589380MxJ.LIZIZ;
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append(tag);
                    sb4.append(" :: onLog: ");
                    sb4.append(msg);
                    ECMallLogUtil.LIZ(c589380MxJ4, StringBuilderCache.release(sb4));
                }
            });
            builder.LJIIJ = (EntranceLynxEnvHelper$tryInitLynxService$lynxServiceConfig$1$2) new Function0<Unit>() { // from class: com.ss.android.ugc.aweme.commerce.sdk.mall.entrance.helper.EntranceLynxEnvHelper$tryInitLynxService$lynxServiceConfig$1$2
                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Unit invoke() {
                    try {
                        Method declaredMethod = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.ss.android.ugc.aweme.xbridge.depend.runtime.BDXBridgeServiceInitializer").getDeclaredMethod("initialize", new Class[0]);
                        declaredMethod.setAccessible(true);
                        Result.m1866constructorimpl(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(declaredMethod, null, new Object[0]));
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.s.a.u.aw.com2.sd.ma.ent.h.EntranceLynxEnvHelper$tryInitLynxService$lynxServiceConfig$1$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                        Result.m1866constructorimpl(ResultKt.createFailure(th));
                    }
                    return Unit.INSTANCE;
                }
            };
            try {
                ((ILynxKitService) ServiceManager.get().getService(ILynxKitService.class)).LIZ(builder.LIZ());
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com2.sd.ma.ent.h.ent9", "trinlyser", "java/lang/Exception", ProfileManager.VERSION);
            }
        } catch (Exception e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.com2.sd.ma.ent.h.ent9", "trinlyser", "java/lang/Exception", ProfileManager.VERSION);
            Lazy lazy = ECMallLogUtil.LIZ;
            ECMallLogUtil.LIZIZ(C0NFR.LIZIZ, "lynx service get error");
        }
    }

    public final void LIZ() {
        Object objCreateFailure;
        LegouExperimentServiceDefault.LJIJJ().LIZIZ();
        if (LIZIZ) {
            Lazy lazy = ECMallLogUtil.LIZ;
            ECMallLogUtil.LJ(C0NFQ.LIZIZ, (EntranceLynxEnvHelper$ensureLynxAvailable$1) new Function0<String>() { // from class: com.ss.android.ugc.aweme.commerce.sdk.mall.entrance.helper.EntranceLynxEnvHelper$ensureLynxAvailable$1
                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ String invoke() {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("EntranceLynxEnvHelper#ensureLynxAvailable(), alreadyEnsureLynxAvailable is true , return in thread ");
                    sb.append(ThreadMethodProxy.currentThread());
                    return StringBuilderCache.release(sb);
                }
            });
            return;
        }
        try {
            if (!FixLynxInitReportAB.LIZ()) {
                Lazy lazy2 = ECMallLogUtil.LIZ;
                ECMallLogUtil.LJ(C0NFQ.LIZIZ, (EntranceLynxEnvHelper$ensureLynxAvailable$2$1) new Function0<String>() { // from class: com.ss.android.ugc.aweme.commerce.sdk.mall.entrance.helper.EntranceLynxEnvHelper$ensureLynxAvailable$2$1
                    @Override // kotlin.jvm.functions.Function0
                    public /* bridge */ /* synthetic */ String invoke() {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("EntranceLynxEnvHelper#ensureLynxAvailable(), FixLynxInitReportAB is false  , start init lynxEnv in thread ");
                        sb.append(ThreadMethodProxy.currentThread());
                        return StringBuilderCache.release(sb);
                    }
                });
                LIZIZ();
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.com2.sd.ma.ent.h.ent9", "enslyava", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (ECLynxAnnieXService.LIZJ()) {
            if (FixLynxInitReportAB.LIZ()) {
                LIZIZ();
            }
            LIZIZ = true;
            Lazy lazy3 = ECMallLogUtil.LIZ;
            ECMallLogUtil.LJ(C0NFQ.LIZIZ, AFLambdaS311S0000000_14.get$arr$(546));
            return;
        }
        Runnable runnable = new Runnable() { // from class: com.ss.android.ugc.aweme.commerce.sdk.mall.entrance.helper.EntranceLynxEnvHelper$ensureLynxAvailable$2$initLynxKitServiceRunnable$1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                Lazy lazy4 = ECMallLogUtil.LIZ;
                C0NFQ c0nfq = C0NFQ.LIZIZ;
                ECMallLogUtil.LJ(c0nfq, AFLambdaS311S0000000_14.get$arr$(547));
                LynxServiceInitTask.Companion.LIZ();
                Object serviceForReal = ServiceManager.get().getServiceForReal(ILynxKitService.class);
                EntranceLynxEnvHelper entranceLynxEnvHelper = this.a;
                ILynxKitService iLynxKitService = (ILynxKitService) serviceForReal;
                if (FixLynxInitReportAB.LIZ()) {
                    entranceLynxEnvHelper.getClass();
                    EntranceLynxEnvHelper.LIZIZ();
                }
                iLynxKitService.ensureInitializeLynxService();
                ECMallLogUtil.LIZLLL(c0nfq, "EntranceLynxEnvHelper#ensureLynxAvailable(), init LynxKitService done");
                this.a.getClass();
                EntranceLynxEnvHelper.LIZJ = true;
                EntranceLynxEnvHelper.LIZLLL.countDown();
            }
        };
        ILynxKitService iLynxKitService = (ILynxKitService) ServiceManager.get().getServiceForReal(ILynxKitService.class);
        if (iLynxKitService != null && !LIZJ) {
            try {
                Lazy lazy4 = ECMallLogUtil.LIZ;
                C0NFQ c0nfq = C0NFQ.LIZIZ;
                ECMallLogUtil.LIZLLL(c0nfq, "EntranceLynxEnvHelper#ensureLynxAvailable(), start ensureInitializeLynxService in thread " + ThreadMethodProxy.currentThread());
                iLynxKitService.ensureInitializeLynxService();
                if (FixLynxInitReportAB.LIZ()) {
                    LIZIZ();
                }
                ECMallLogUtil.LIZLLL(c0nfq, "EntranceLynxEnvHelper#ensureLynxAvailable(), LynxKitService is ready");
                if (((Number) FixLynxEnsureInitializeAB.LIZ.getValue()).intValue() == 1 && !LIZJ) {
                    LIZLLL.await(5L, TimeUnit.SECONDS);
                    return;
                }
                return;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com2.sd.ma.ent.h.ent9", "enslyava", "java/lang/Exception", ProfileManager.VERSION);
                Lazy lazy5 = ECMallLogUtil.LIZ;
                ECMallLogUtil.LIZLLL(C0NFQ.LIZIZ, "EntranceLynxEnvHelper#ensureLynxAvailable(), LynxKitService ensureInitializeLynxService error :" + ExceptionsKt__ExceptionsKt.stackTraceToString(e));
                runnable.run();
                LIZIZ = true;
                return;
            }
        }
        ServiceManager.get().bind(ILynxKitService.class, new ServiceProvider() { // from class: X.0NE3
            @Override // com.ss.android.ugc.aweme.framework.services.ServiceProvider
            public final Object get() {
                return new C1562710qew();
            }
        });
        runnable.run();
        objCreateFailure = Unit.INSTANCE;
        Result.m1866constructorimpl(objCreateFailure);
        Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
        if (thM1869exceptionOrNullimpl != null) {
            Lazy lazy6 = ECMallLogUtil.LIZ;
            ECMallLogUtil.LIZIZ(C0NFQ.LIZIZ, "EntranceLynxEnvHelper#ensureLynxAvailable(), init LynxKitService failed, error = " + ExceptionsKt__ExceptionsKt.stackTraceToString(thM1869exceptionOrNullimpl));
        }
        LIZIZ = true;
    }
}
