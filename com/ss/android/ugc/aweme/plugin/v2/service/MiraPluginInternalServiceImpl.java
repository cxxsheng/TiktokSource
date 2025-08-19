package com.ss.android.ugc.aweme.plugin.v2.service;

import X.AbstractC21320118Ou;
import X.C1276930jE0;
import X.C2213251Bd2;
import X.C2319491Fk0;
import X.C2319721FkN;
import X.C2319841FkZ;
import X.C457650HqK;
import X.C457700HqP;
import android.app.Application;
import android.util.Log;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.aweme.plugin.v2.service.IPluginInternalService;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mira.Mira;
import com.bytedance.mira.hook.delegate.DyMiraClassLoader;
import com.bytedance.mira.hook.delegate.MiraClassLoader;
import com.bytedance.mira.hook.delegate.MiraInstrumentation;
import com.bytedance.mira.plugin.core.func.soloader.SoLoader;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.common.util.ToolUtils;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.lego.Lego;
import com.ss.android.ugc.aweme.lego.LegoTask;
import com.ss.android.ugc.aweme.plugin.autodownload.v2.control.FetchPluginsConfigTask;
import com.ss.android.ugc.aweme.plugin.common.util.PluginLogger;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallResult;
import com.ss.aweme.paas.CallScope;
import java.util.concurrent.TimeUnit;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* loaded from: classes47.dex */
public final class MiraPluginInternalServiceImpl extends AbstractC21320118Ou {
    public static volatile MiraPluginInternalServiceImpl LIZ;

    public static MiraPluginInternalServiceImpl LJIILIIL() {
        if (LIZ == null) {
            synchronized (MiraPluginInternalServiceImpl.class) {
                if (LIZ == null) {
                    LIZ = new MiraPluginInternalServiceImpl();
                }
            }
        }
        return LIZ;
    }

    @Override // com.bytedance.ies.ugc.aweme.plugin.v2.service.IPluginInternalService
    public final void LIZIZ() {
    }

    @Override // com.bytedance.ies.ugc.aweme.plugin.v2.service.IPluginInternalService
    public final boolean LJII() {
        return C2319841FkZ.LJ();
    }

    public static IPluginInternalService LJIIL() {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IPluginInternalService.class, false);
        if (serviceFromMap != null) {
            return (IPluginInternalService) serviceFromMap;
        }
        return LJIILIIL();
    }

    @Override // com.bytedance.ies.ugc.aweme.plugin.v2.service.IPluginInternalService
    public final void LJI() {
        Lego.Transaction transaction = Lego.INSTANCE.transaction();
        transaction.add((LegoTask) new FetchPluginsConfigTask());
        transaction.commit();
    }

    @Override // com.bytedance.ies.ugc.aweme.plugin.v2.service.IPluginInternalService
    public final void LJIIIIZZ() {
        PluginLogger.LIZLLL("mira/hook", "hook Instrumentation");
        boolean z = C2319841FkZ.LIZ;
        try {
            PluginLogger.LIZLLL("mira/init", "hookInstrumentation");
            C457650HqK c457650HqKLIZ = C457650HqK.LIZ();
            c457650HqKLIZ.getClass();
            c457650HqKLIZ.LIZJ(new MiraInstrumentation());
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.plu.mir.mir4", "hoins5", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    @Override // com.bytedance.ies.ugc.aweme.plugin.v2.service.IPluginInternalService
    public final void LJIIJ(boolean z) {
        C2319491Fk0.LIZ(z);
    }

    @Override // com.bytedance.ies.ugc.aweme.plugin.v2.service.IPluginInternalService
    public final boolean LIZJ(String pathOrName) {
        Intrinsics.checkNotNullParameter(pathOrName, "pathOrName");
        return C2213251Bd2.LIZIZ(pathOrName);
    }

    @Override // com.bytedance.ies.ugc.aweme.plugin.v2.service.IPluginInternalService
    public final boolean loadSo(String pathOrName) {
        Intrinsics.checkNotNullParameter(pathOrName, "pathOrName");
        return SoLoader.callOnSystemLoadOrLoadLibrary(pathOrName);
    }

    @Override // com.bytedance.ies.ugc.aweme.plugin.v2.service.IPluginInternalService
    public final void LJ(long j) throws InterruptedException {
        if (C2319841FkZ.LJ()) {
            return;
        }
        if (j > 0) {
            C2319841FkZ.LIZJ.await(j, TimeUnit.MILLISECONDS);
        } else {
            C2319841FkZ.LIZJ.await();
        }
    }

    @Override // com.bytedance.ies.ugc.aweme.plugin.v2.service.IPluginInternalService
    public final void LJIIJJI(final C1276930jE0 config) {
        Intrinsics.checkNotNullParameter(config, "config");
        final Application application = config.LIZ;
        boolean z = C2319841FkZ.LIZ;
        Mira.LIZ = application;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("init isSyncInit");
        sb.append(false);
        sb.append(" isSyncStart:");
        sb.append(false);
        sb.append(" stacktrace: ");
        sb.append(Log.getStackTraceString(new RuntimeException()));
        PluginLogger.LIZLLL("mira/init", StringBuilderCache.release(sb));
        boolean zIsMainProcess = ToolUtils.isMainProcess(application);
        if (zIsMainProcess) {
            ThreadPoolHelper.getIOExecutor().execute(new Runnable() { // from class: X.1Fka
                public CallbackRunnable _d_p;

                /* JADX WARN: Type inference failed for: r0v3, types: [T, kotlin.Unit] */
                @Override // java.lang.Runnable
                public final void run() {
                    PluginLogger.LIZLLL("mira/init", "[async] init isMainProcess");
                    Application application2 = application;
                    C1276930jE0 c1276930jE0 = config;
                    CallScope callScope = new CallScope();
                    AwemePaasTargetUtilsKt.getCurrentAppTarget();
                    if (!callScope.getHasMatched()) {
                        CallResult callResult = callScope.getCallResult();
                        C2319841FkZ.LIZJ(application2, true, c1276930jE0);
                        callResult.value = Unit.INSTANCE;
                    }
                    callScope.getCallResult();
                }
            });
        } else {
            C2319841FkZ.LIZJ(application, zIsMainProcess, config);
        }
    }

    @Override // com.bytedance.ies.ugc.aweme.plugin.v2.service.IPluginInternalService
    public final void LIZLLL(final C1276930jE0 config) {
        Intrinsics.checkNotNullParameter(config, "config");
        final Application application = config.LIZ;
        boolean zIsMainProcess = ToolUtils.isMainProcess(application);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("start isSyncStart: ");
        sb.append(false);
        sb.append(" isOptimizeInit: ");
        sb.append(false);
        sb.append("  isMainProcess: ");
        sb.append(zIsMainProcess);
        sb.append(" stacktrace: ");
        sb.append(Log.getStackTraceString(new RuntimeException()));
        PluginLogger.LIZLLL("mira/start", StringBuilderCache.release(sb));
        if (zIsMainProcess) {
            PluginLogger.LIZLLL("mira/start", "sync init");
            C2319841FkZ.LIZJ(application, true, config);
            PluginLogger.LIZLLL("mira/start", "sync injectClassLoader");
            PluginLogger.LIZLLL("mira/init", "[main-thread] injectClassLoader");
            try {
                if (C457700HqP.LIZ().LIZLLL.LJIIL) {
                    DyMiraClassLoader.installHook((Application) Mira.LIZ);
                } else {
                    MiraClassLoader.installHook();
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.plu.mir.mir4", "injclaloa1", "java/lang/Exception", ProfileManager.VERSION);
            }
            ThreadPoolHelper.getIOExecutor().execute(new Runnable() { // from class: X.1Fkd
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    PluginLogger.LIZLLL("mira/start", "[async] start isMainProcess: true");
                    C2319841FkZ.LIZJ(application, true, config);
                    C2319841FkZ.LJFF();
                }
            });
            return;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("[sync] start isMainProcess: ");
        sb2.append(zIsMainProcess);
        PluginLogger.LIZLLL("mira/start", StringBuilderCache.release(sb2));
        C2319841FkZ.LJFF();
    }

    @Override // com.bytedance.ies.ugc.aweme.plugin.v2.service.IPluginInternalService
    public final void LJIIIZ(int i, String packageName, int i2, long j, Throwable th, long j2) throws JSONException {
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        C2319721FkN.LJIIIZ(i, packageName, i2, j, -1, th, j2, -1, null, null);
    }
}
