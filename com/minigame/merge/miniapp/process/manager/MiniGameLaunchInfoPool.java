package com.minigame.merge.miniapp.process.manager;

import X.C485250Itk;
import X.C485280Itn;
import X.FileObserverC485760IuZ;
import android.app.Activity;
import android.app.Service;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.FileObserver;
import android.os.Process;
import android.os.SystemClock;
import com.GlobalProxyLancet;
import com.byted.mgl.merge.service.api.platform.IHostPreloadMiniAppService;
import com.bytedance.android.live.broadcast.api.model.RoomCreateInfo;
import com.bytedance.bdp.app.miniapp.core.AppContextManager;
import com.bytedance.bdp.appbase.BdpBaseApp;
import com.bytedance.bdp.appbase.base.bdptask.BdpTask;
import com.bytedance.bdp.appbase.base.bdptask.GroupConfig;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.chain.Chain;
import com.bytedance.bdp.appbase.chain.LinkChain;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.debug.DebugUtil;
import com.bytedance.bdp.bdpbase.core.BdpStartUpParam;
import com.bytedance.bdp.bdpbase.event.PreloadEntryType;
import com.bytedance.bdp.bdpbase.ipc.extention.MainDefaultIpcService;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.bdpbase.schema.SchemaInfo;
import com.bytedance.bdp.bdpbase.util.ProcessUtil;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.minigame.merge.app.miniapp.base.helper.StartUpModeHelper;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.minigame.merge.miniapp.process.manager.MiniGameLaunchInfo;
import com.minigame.merge.miniapp.process.manager.MiniGameLaunchInfoPool;
import com.minigame.merge.miniapphost.placeholder.MiniGameActivity0;
import com.minigame.merge.miniapphost.placeholder.MiniGameActivity1;
import com.minigame.merge.miniapphost.placeholder.MiniGameActivity2;
import com.minigame.merge.miniapphost.placeholder.MiniGameActivity3;
import com.minigame.merge.miniapphost.placeholder.MiniGameActivity4;
import com.minigame.merge.miniapphost.placeholder.MiniGameFloatStyleActivity0;
import com.minigame.merge.miniapphost.placeholder.MiniGameFloatStyleActivity1;
import com.minigame.merge.miniapphost.placeholder.MiniGameFloatStyleActivity2;
import com.minigame.merge.miniapphost.placeholder.MiniGameFloatStyleActivity3;
import com.minigame.merge.miniapphost.placeholder.MiniGameFloatStyleActivity4;
import com.minigame.merge.miniapphost.placeholder.MiniGameFloatStyleHostStackActivity0;
import com.minigame.merge.miniapphost.placeholder.MiniGameFloatStyleHostStackActivity1;
import com.minigame.merge.miniapphost.placeholder.MiniGameFloatStyleHostStackActivity2;
import com.minigame.merge.miniapphost.placeholder.MiniGameFloatStyleHostStackActivity3;
import com.minigame.merge.miniapphost.placeholder.MiniGameFloatStyleHostStackActivity4;
import com.minigame.merge.miniapphost.placeholder.MiniGameHostProcessActivity0;
import com.minigame.merge.miniapphost.placeholder.MiniGameHostProcessActivity1;
import com.minigame.merge.miniapphost.placeholder.MiniGameHostProcessFloatStyleActivity0;
import com.minigame.merge.miniapphost.placeholder.MiniGameHostProcessFloatStyleActivity1;
import com.minigame.merge.miniapphost.placeholder.MiniGameHostProcessFloatStyleHostStackActivity0;
import com.minigame.merge.miniapphost.placeholder.MiniGameHostProcessFloatStyleHostStackActivity1;
import com.minigame.merge.miniapphost.placeholder.MiniGameHostProcessHostStackActivity0;
import com.minigame.merge.miniapphost.placeholder.MiniGameHostProcessHostStackActivity1;
import com.minigame.merge.miniapphost.placeholder.MiniGameInHostStackActivity0;
import com.minigame.merge.miniapphost.placeholder.MiniGameInHostStackActivity1;
import com.minigame.merge.miniapphost.placeholder.MiniGameInHostStackActivity2;
import com.minigame.merge.miniapphost.placeholder.MiniGameInHostStackActivity3;
import com.minigame.merge.miniapphost.placeholder.MiniGameInHostStackActivity4;
import com.minigame.merge.miniapphost.placeholder.MiniGameTransparentInHostStackActivity0;
import com.minigame.merge.miniapphost.placeholder.MiniGameTransparentInHostStackActivity1;
import com.minigame.merge.miniapphost.placeholder.MiniGameTransparentInHostStackActivity2;
import com.minigame.merge.miniapphost.placeholder.MiniGameTransparentInHostStackActivity3;
import com.minigame.merge.miniapphost.placeholder.MiniGameTransparentInHostStackActivity4;
import com.minigame.merge.miniapphost.placeholder.MiniGameTransparentLandscapeInHostStackActivity0;
import com.minigame.merge.miniapphost.placeholder.MiniGameTransparentLandscapeInHostStackActivity1;
import com.minigame.merge.miniapphost.placeholder.MiniGameTransparentLandscapeInHostStackActivity2;
import com.minigame.merge.miniapphost.placeholder.MiniGameTransparentLandscapeInHostStackActivity3;
import com.minigame.merge.miniapphost.placeholder.MiniGameTransparentLandscapeInHostStackActivity4;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.tt.miniapp.launch.MiniAppLaunchConfig;
import com.tt.miniapp.process.manager.MiniAppXLaunchInfo;
import com.tt.miniapp.process.manager.base.FileNameInfo;
import com.tt.miniapp.process.manager.base.LaunchActivityInfo;
import com.tt.miniapp.process.manager.base.LaunchBindInfo;
import com.tt.miniapp.process.manager.base.LaunchInfo;
import com.tt.miniapp.process.manager.base.LaunchStatus;
import com.tt.miniapp.process.manager.base.ProcessManager;
import com.tt.miniapp.process.manager.base.ProcessMonitor;
import com.tt.miniapp.process.manager.base.ProcessStatusListener;
import com.tt.miniapp.process.manager.base.ProcessType;
import com.xiaomi.mipush.sdk.Constants;
import java.io.File;
import java.io.FileFilter;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS307S0000000_11;
import kotlin.jvm.internal.ALambdaS587S0200000_11;
import kotlin.jvm.internal.ALambdaS842S0100000_11;
import kotlin.jvm.internal.ALambdaS890S0100000_6;
import kotlin.jvm.internal.ALambdaS895S0100000_11;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* loaded from: classes4.dex */
public final class MiniGameLaunchInfoPool {
    public static final Object LIZ = new Object();
    public static final int LIZIZ;
    public static final Lazy LIZJ;
    public static final Object LIZLLL;
    public static FileObserverC485760IuZ LJ;
    public static final Lazy LJFF;
    public static final CopyOnWriteArrayList<ProcessStatusListener> LJI;
    public static final C485250Itk LJII;
    public static final C485280Itn[] LJIIIIZZ;
    public static final MiniGameLaunchInfo[] LJIIIZ;
    public static final MiniGameViewLaunchInfo[] LJIIJ;
    public static final Lazy LJIIJJI;
    public static final Lazy LJIIL;
    public static final Lazy LJIILIIL;
    public static final Lazy LJIILJJIL;
    public static final Lazy LJIILL;
    public static final Object LJIILLIIL;
    public static final List<Chain<Boolean>> LJIIZILJ;

    public static final File LJII() {
        return (File) LIZJ.getValue();
    }

    public static final int LJIIL() {
        return ((Number) LJIILIIL.getValue()).intValue();
    }

    @JvmStatic
    public static final void LJI() {
        synchronized (LIZ) {
            for (MiniGameLaunchInfo miniGameLaunchInfo : LJIIIZ) {
                miniGameLaunchInfo.forceRelease();
            }
        }
        BdpLogger.i("MiniGameLaunchInfoPool", "finishAllApp");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v16, types: [X.0Itk, com.tt.miniapp.process.manager.base.ProcessStatusListener] */
    /* JADX WARN: Type inference failed for: r0v45, types: [X.0IuZ, android.os.FileObserver] */
    static {
        int iNanoTime;
        final int i = 0;
        if (ProcessUtil.isMainProcess(BdpBaseApp.getApplication())) {
            iNanoTime = (int) (System.nanoTime() % 100000);
        } else {
            iNanoTime = 0;
        }
        LIZIZ = iNanoTime;
        LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS307S0000000_11.get$arr$(355));
        LIZLLL = new Object();
        LJFF = LazyKt__LazyJVMKt.lazy(AFLambdaS307S0000000_11.get$arr$(357));
        LJI = new CopyOnWriteArrayList<>();
        ?? r0 = new ProcessStatusListener() { // from class: X.0Itk
            @Override // com.tt.miniapp.process.manager.base.ProcessStatusListener
            public final void onAlive(ProcessMonitor monitor) {
                Intrinsics.checkNotNullParameter(monitor, "monitor");
                Iterator<ProcessStatusListener> it = MiniGameLaunchInfoPool.LJI.iterator();
                while (it.hasNext()) {
                    it.next().onAlive(monitor);
                }
            }

            @Override // com.tt.miniapp.process.manager.base.ProcessStatusListener
            public final void onDied(List<String> lastAppIds, ProcessMonitor monitor) {
                Intrinsics.checkNotNullParameter(lastAppIds, "lastAppIds");
                Intrinsics.checkNotNullParameter(monitor, "monitor");
                Iterator<ProcessStatusListener> it = MiniGameLaunchInfoPool.LJI.iterator();
                while (it.hasNext()) {
                    it.next().onDied(lastAppIds, monitor);
                }
            }
        };
        LJII = r0;
        final Class<MiniGameHostProcessActivity0> cls = MiniGameHostProcessActivity0.class;
        final Class<MiniGameHostProcessFloatStyleActivity0> cls2 = MiniGameHostProcessFloatStyleActivity0.class;
        final Class<MiniGameHostProcessHostStackActivity0> cls3 = MiniGameHostProcessHostStackActivity0.class;
        final Class<MiniGameHostProcessFloatStyleHostStackActivity0> cls4 = MiniGameHostProcessFloatStyleHostStackActivity0.class;
        LaunchInfo launchInfo = new LaunchInfo(i, cls, cls2, cls3, cls4) { // from class: X.0Itn
            public final int LIZ;
            public final Class<? extends Activity> LIZIZ;
            public final Class<? extends Activity> LIZJ;
            public final Class<? extends Activity> LIZLLL;
            public final Class<? extends Activity> LJ;
            public final String LJFF;
            public LaunchStatus LJI;
            public long LJII;
            public Class<? extends Activity> LJIIIIZZ;
            public String LJIIIZ;
            public boolean LJIIJ;
            public long LJIIJJI;

            @Override // com.tt.miniapp.process.manager.base.LaunchInfo
            public final int getIndex() {
                return this.LIZ;
            }

            @Override // com.tt.miniapp.process.manager.base.LaunchInfo
            public final long getLastActiveTime() {
                return this.LJIIJJI;
            }

            @Override // com.tt.miniapp.process.manager.base.LaunchInfo
            public final ProcessType getProcessType() {
                return ProcessType.Host;
            }

            @Override // com.tt.miniapp.process.manager.base.LaunchInfo
            public final Class<? extends Service> getServiceClass() {
                return MainDefaultIpcService.class;
            }

            @Override // com.tt.miniapp.process.manager.base.LaunchInfo
            public final LaunchStatus curStatus() {
                LaunchStatus launchStatus;
                synchronized (this) {
                    launchStatus = this.LJI;
                }
                return launchStatus;
            }

            @Override // com.tt.miniapp.process.manager.base.LaunchInfo
            public final ProcessMonitor getProcessMonitor() {
                return ProcessManager.getHostProcessMonitor();
            }

            @Override // com.tt.miniapp.process.manager.base.LaunchInfo
            public final String getBindAppId() {
                LaunchBindInfo curBindInfo = getCurBindInfo();
                if (curBindInfo != null) {
                    return curBindInfo.appId;
                }
                return null;
            }

            @Override // com.tt.miniapp.process.manager.base.LaunchInfo
            public final void release() {
                synchronized (this) {
                    setMSchema(null);
                    setMLaunchConfig(null);
                    this.LJI = LaunchStatus.Idle.INSTANCE;
                }
            }

            @Override // com.tt.miniapp.process.manager.base.LaunchInfo
            public final void releaseContextAndRestStatus() {
                synchronized (this) {
                    this.LJI = LaunchStatus.Idle.INSTANCE;
                    this.LJII = 0L;
                    this.LJIIIZ = null;
                    this.LJIIJ = false;
                }
            }

            @Override // com.tt.miniapp.process.manager.base.LaunchInfo
            public final void forceRelease() {
                LaunchBindInfo curBindInfo = getCurBindInfo();
                if (curBindInfo == null) {
                    return;
                }
                BdpAppContext appContextByAppId = AppContextManager.getAppContextByAppId(curBindInfo.appId);
                if (appContextByAppId != null) {
                    AppContextManager.finishAppContext(appContextByAppId, 1);
                }
                Class<? extends Activity> cls5 = curBindInfo.bindActivityClass;
                if (cls5 != null) {
                    ProcessUtil.finishAppTaskForProcess(ProcessManager.getApplication(), cls5);
                }
                String str = this.LJFF;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("forceRelease:");
                sb.append(this.LIZ);
                BdpLogger.i(str, StringBuilderCache.release(sb));
                release();
            }

            @Override // com.tt.miniapp.process.manager.base.LaunchInfo
            public final LaunchBindInfo getCurBindInfo() {
                String appId;
                synchronized (this) {
                    SchemaInfo mSchema = getMSchema();
                    if (mSchema != null && (appId = mSchema.getAppId()) != null) {
                        return new LaunchBindInfo(this, appId, this.LJI, this.LJIIJ, this.LJII, this.LJIIJJI, Integer.valueOf(Process.myPid()), this.LJIIIIZZ, this.LJIIIZ);
                    }
                    return null;
                }
            }

            @Override // com.tt.miniapp.process.manager.base.LaunchInfo
            public final LaunchActivityInfo getLaunchActivity() {
                if (StartUpModeHelper.INSTANCE.getStartUpLaunchMode(getMSchema()) == SchemaInfo.LaunchMode.HOST_STACK) {
                    MiniAppLaunchConfig mLaunchConfig = getMLaunchConfig();
                    if (mLaunchConfig != null && mLaunchConfig.isLaunchWithFloatStyle()) {
                        return new LaunchActivityInfo(true, this.LJ);
                    }
                    return new LaunchActivityInfo(true, this.LIZLLL);
                }
                MiniAppLaunchConfig mLaunchConfig2 = getMLaunchConfig();
                if (mLaunchConfig2 != null && mLaunchConfig2.isLaunchWithFloatStyle()) {
                    return new LaunchActivityInfo(false, this.LIZJ);
                }
                return new LaunchActivityInfo(false, this.LIZIZ);
            }

            @Override // com.tt.miniapp.process.manager.base.LaunchInfo
            public final boolean envReady(long j) {
                synchronized (this) {
                    this.LJI = LaunchStatus.Ready.INSTANCE;
                    this.LJII = j;
                }
                return true;
            }

            @Override // com.tt.miniapp.process.manager.base.LaunchInfo
            public final boolean bindActivity(Class<? extends Activity> cls5) {
                synchronized (this) {
                    this.LJIIIIZZ = cls5;
                    LaunchStatus launchStatus = this.LJI;
                    LaunchStatus launchStatus2 = LaunchStatus.Env.INSTANCE;
                    if (launchStatus.compareTo(launchStatus2) >= 0) {
                        launchStatus2 = this.LJI;
                    }
                    this.LJI = launchStatus2;
                }
                return true;
            }

            @Override // com.tt.miniapp.process.manager.base.LaunchInfo
            public final boolean bindContext(String uniqueId) {
                Intrinsics.checkNotNullParameter(uniqueId, "uniqueId");
                synchronized (this) {
                    this.LJIIIZ = uniqueId;
                    LaunchStatus launchStatus = this.LJI;
                    LaunchStatus launchStatus2 = LaunchStatus.Env.INSTANCE;
                    if (launchStatus.compareTo(launchStatus2) >= 0) {
                        launchStatus2 = this.LJI;
                    }
                    this.LJI = launchStatus2;
                }
                return true;
            }

            @Override // com.tt.miniapp.process.manager.base.LaunchInfo
            public final boolean setForeBackground(boolean z) {
                synchronized (this) {
                    this.LJIIJ = z;
                    if (z) {
                        this.LJIIJJI = SystemClock.elapsedRealtime();
                    }
                }
                return true;
            }

            @Override // com.tt.miniapp.process.manager.base.LaunchInfo
            public final void bindSchema(MiniAppLaunchConfig launchConfig, SchemaInfo schema) {
                Intrinsics.checkNotNullParameter(launchConfig, "launchConfig");
                Intrinsics.checkNotNullParameter(schema, "schema");
                synchronized (this) {
                    String bindAppId = getBindAppId();
                    if (bindAppId != null && !Intrinsics.areEqual(bindAppId, schema.getAppId())) {
                        throw new Exception("can not reBind");
                    }
                    this.LJIIJJI = SystemClock.elapsedRealtime();
                    setMSchema(schema);
                    setMLaunchConfig(launchConfig);
                    if (Intrinsics.areEqual(this.LJI, LaunchStatus.Idle.INSTANCE)) {
                        this.LJI = LaunchStatus.Bind.INSTANCE;
                    }
                }
            }

            @Override // com.tt.miniapp.process.manager.base.LaunchInfo
            public final void updateRestartLaunchConfig(String routeId, long j, long j2) {
                Intrinsics.checkNotNullParameter(routeId, "routeId");
                synchronized (this) {
                    SchemaInfo mSchema = getMSchema();
                    if (mSchema == null) {
                        return;
                    }
                    SchemaInfo.Builder builder = new SchemaInfo.Builder(mSchema);
                    builder.customField("bdp_launch_type", "restart");
                    SchemaInfo schemaInfoBuild = builder.build();
                    if (schemaInfoBuild == null) {
                        return;
                    }
                    setMSchema(schemaInfoBuild);
                    MiniAppLaunchConfig mLaunchConfig = getMLaunchConfig();
                    if (mLaunchConfig != null) {
                        mLaunchConfig.setSchemaInfo(schemaInfoBuild);
                        BdpStartUpParam startUpParam = mLaunchConfig.getStartUpParam();
                        if (startUpParam != null) {
                            startUpParam.setRouteId(routeId);
                            startUpParam.setStartTime(j, j2);
                            startUpParam.setStartActivityTime(j, j2);
                        }
                    }
                }
            }

            {
                Intrinsics.checkNotNullParameter(cls, "activity");
                Intrinsics.checkNotNullParameter(cls2, "floatActivity");
                Intrinsics.checkNotNullParameter(cls3, "stackActivity");
                Intrinsics.checkNotNullParameter(cls4, "floatStackActivity");
                this.LIZ = i;
                this.LIZIZ = cls;
                this.LIZJ = cls2;
                this.LIZLLL = cls3;
                this.LJ = cls4;
                this.LJFF = "MiniGameHostLaunchInfo";
                this.LJI = LaunchStatus.Idle.INSTANCE;
                this.LJIIJJI = SystemClock.elapsedRealtime();
            }
        };
        ProcessManager.getHostProcessMonitor().addStatusListener(r0);
        final int i2 = 1;
        final Class<MiniGameHostProcessActivity1> cls5 = MiniGameHostProcessActivity1.class;
        final Class<MiniGameHostProcessFloatStyleActivity1> cls6 = MiniGameHostProcessFloatStyleActivity1.class;
        final Class<MiniGameHostProcessHostStackActivity1> cls7 = MiniGameHostProcessHostStackActivity1.class;
        final Class<MiniGameHostProcessFloatStyleHostStackActivity1> cls8 = MiniGameHostProcessFloatStyleHostStackActivity1.class;
        LaunchInfo launchInfo2 = new LaunchInfo(i2, cls5, cls6, cls7, cls8) { // from class: X.0Itn
            public final int LIZ;
            public final Class<? extends Activity> LIZIZ;
            public final Class<? extends Activity> LIZJ;
            public final Class<? extends Activity> LIZLLL;
            public final Class<? extends Activity> LJ;
            public final String LJFF;
            public LaunchStatus LJI;
            public long LJII;
            public Class<? extends Activity> LJIIIIZZ;
            public String LJIIIZ;
            public boolean LJIIJ;
            public long LJIIJJI;

            @Override // com.tt.miniapp.process.manager.base.LaunchInfo
            public final int getIndex() {
                return this.LIZ;
            }

            @Override // com.tt.miniapp.process.manager.base.LaunchInfo
            public final long getLastActiveTime() {
                return this.LJIIJJI;
            }

            @Override // com.tt.miniapp.process.manager.base.LaunchInfo
            public final ProcessType getProcessType() {
                return ProcessType.Host;
            }

            @Override // com.tt.miniapp.process.manager.base.LaunchInfo
            public final Class<? extends Service> getServiceClass() {
                return MainDefaultIpcService.class;
            }

            @Override // com.tt.miniapp.process.manager.base.LaunchInfo
            public final LaunchStatus curStatus() {
                LaunchStatus launchStatus;
                synchronized (this) {
                    launchStatus = this.LJI;
                }
                return launchStatus;
            }

            @Override // com.tt.miniapp.process.manager.base.LaunchInfo
            public final ProcessMonitor getProcessMonitor() {
                return ProcessManager.getHostProcessMonitor();
            }

            @Override // com.tt.miniapp.process.manager.base.LaunchInfo
            public final String getBindAppId() {
                LaunchBindInfo curBindInfo = getCurBindInfo();
                if (curBindInfo != null) {
                    return curBindInfo.appId;
                }
                return null;
            }

            @Override // com.tt.miniapp.process.manager.base.LaunchInfo
            public final void release() {
                synchronized (this) {
                    setMSchema(null);
                    setMLaunchConfig(null);
                    this.LJI = LaunchStatus.Idle.INSTANCE;
                }
            }

            @Override // com.tt.miniapp.process.manager.base.LaunchInfo
            public final void releaseContextAndRestStatus() {
                synchronized (this) {
                    this.LJI = LaunchStatus.Idle.INSTANCE;
                    this.LJII = 0L;
                    this.LJIIIZ = null;
                    this.LJIIJ = false;
                }
            }

            @Override // com.tt.miniapp.process.manager.base.LaunchInfo
            public final void forceRelease() {
                LaunchBindInfo curBindInfo = getCurBindInfo();
                if (curBindInfo == null) {
                    return;
                }
                BdpAppContext appContextByAppId = AppContextManager.getAppContextByAppId(curBindInfo.appId);
                if (appContextByAppId != null) {
                    AppContextManager.finishAppContext(appContextByAppId, 1);
                }
                Class<? extends Activity> cls52 = curBindInfo.bindActivityClass;
                if (cls52 != null) {
                    ProcessUtil.finishAppTaskForProcess(ProcessManager.getApplication(), cls52);
                }
                String str = this.LJFF;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("forceRelease:");
                sb.append(this.LIZ);
                BdpLogger.i(str, StringBuilderCache.release(sb));
                release();
            }

            @Override // com.tt.miniapp.process.manager.base.LaunchInfo
            public final LaunchBindInfo getCurBindInfo() {
                String appId;
                synchronized (this) {
                    SchemaInfo mSchema = getMSchema();
                    if (mSchema != null && (appId = mSchema.getAppId()) != null) {
                        return new LaunchBindInfo(this, appId, this.LJI, this.LJIIJ, this.LJII, this.LJIIJJI, Integer.valueOf(Process.myPid()), this.LJIIIIZZ, this.LJIIIZ);
                    }
                    return null;
                }
            }

            @Override // com.tt.miniapp.process.manager.base.LaunchInfo
            public final LaunchActivityInfo getLaunchActivity() {
                if (StartUpModeHelper.INSTANCE.getStartUpLaunchMode(getMSchema()) == SchemaInfo.LaunchMode.HOST_STACK) {
                    MiniAppLaunchConfig mLaunchConfig = getMLaunchConfig();
                    if (mLaunchConfig != null && mLaunchConfig.isLaunchWithFloatStyle()) {
                        return new LaunchActivityInfo(true, this.LJ);
                    }
                    return new LaunchActivityInfo(true, this.LIZLLL);
                }
                MiniAppLaunchConfig mLaunchConfig2 = getMLaunchConfig();
                if (mLaunchConfig2 != null && mLaunchConfig2.isLaunchWithFloatStyle()) {
                    return new LaunchActivityInfo(false, this.LIZJ);
                }
                return new LaunchActivityInfo(false, this.LIZIZ);
            }

            @Override // com.tt.miniapp.process.manager.base.LaunchInfo
            public final boolean envReady(long j) {
                synchronized (this) {
                    this.LJI = LaunchStatus.Ready.INSTANCE;
                    this.LJII = j;
                }
                return true;
            }

            @Override // com.tt.miniapp.process.manager.base.LaunchInfo
            public final boolean bindActivity(Class<? extends Activity> cls52) {
                synchronized (this) {
                    this.LJIIIIZZ = cls52;
                    LaunchStatus launchStatus = this.LJI;
                    LaunchStatus launchStatus2 = LaunchStatus.Env.INSTANCE;
                    if (launchStatus.compareTo(launchStatus2) >= 0) {
                        launchStatus2 = this.LJI;
                    }
                    this.LJI = launchStatus2;
                }
                return true;
            }

            @Override // com.tt.miniapp.process.manager.base.LaunchInfo
            public final boolean bindContext(String uniqueId) {
                Intrinsics.checkNotNullParameter(uniqueId, "uniqueId");
                synchronized (this) {
                    this.LJIIIZ = uniqueId;
                    LaunchStatus launchStatus = this.LJI;
                    LaunchStatus launchStatus2 = LaunchStatus.Env.INSTANCE;
                    if (launchStatus.compareTo(launchStatus2) >= 0) {
                        launchStatus2 = this.LJI;
                    }
                    this.LJI = launchStatus2;
                }
                return true;
            }

            @Override // com.tt.miniapp.process.manager.base.LaunchInfo
            public final boolean setForeBackground(boolean z) {
                synchronized (this) {
                    this.LJIIJ = z;
                    if (z) {
                        this.LJIIJJI = SystemClock.elapsedRealtime();
                    }
                }
                return true;
            }

            @Override // com.tt.miniapp.process.manager.base.LaunchInfo
            public final void bindSchema(MiniAppLaunchConfig launchConfig, SchemaInfo schema) {
                Intrinsics.checkNotNullParameter(launchConfig, "launchConfig");
                Intrinsics.checkNotNullParameter(schema, "schema");
                synchronized (this) {
                    String bindAppId = getBindAppId();
                    if (bindAppId != null && !Intrinsics.areEqual(bindAppId, schema.getAppId())) {
                        throw new Exception("can not reBind");
                    }
                    this.LJIIJJI = SystemClock.elapsedRealtime();
                    setMSchema(schema);
                    setMLaunchConfig(launchConfig);
                    if (Intrinsics.areEqual(this.LJI, LaunchStatus.Idle.INSTANCE)) {
                        this.LJI = LaunchStatus.Bind.INSTANCE;
                    }
                }
            }

            @Override // com.tt.miniapp.process.manager.base.LaunchInfo
            public final void updateRestartLaunchConfig(String routeId, long j, long j2) {
                Intrinsics.checkNotNullParameter(routeId, "routeId");
                synchronized (this) {
                    SchemaInfo mSchema = getMSchema();
                    if (mSchema == null) {
                        return;
                    }
                    SchemaInfo.Builder builder = new SchemaInfo.Builder(mSchema);
                    builder.customField("bdp_launch_type", "restart");
                    SchemaInfo schemaInfoBuild = builder.build();
                    if (schemaInfoBuild == null) {
                        return;
                    }
                    setMSchema(schemaInfoBuild);
                    MiniAppLaunchConfig mLaunchConfig = getMLaunchConfig();
                    if (mLaunchConfig != null) {
                        mLaunchConfig.setSchemaInfo(schemaInfoBuild);
                        BdpStartUpParam startUpParam = mLaunchConfig.getStartUpParam();
                        if (startUpParam != null) {
                            startUpParam.setRouteId(routeId);
                            startUpParam.setStartTime(j, j2);
                            startUpParam.setStartActivityTime(j, j2);
                        }
                    }
                }
            }

            {
                Intrinsics.checkNotNullParameter(cls5, "activity");
                Intrinsics.checkNotNullParameter(cls6, "floatActivity");
                Intrinsics.checkNotNullParameter(cls7, "stackActivity");
                Intrinsics.checkNotNullParameter(cls8, "floatStackActivity");
                this.LIZ = i2;
                this.LIZIZ = cls5;
                this.LIZJ = cls6;
                this.LIZLLL = cls7;
                this.LJ = cls8;
                this.LJFF = "MiniGameHostLaunchInfo";
                this.LJI = LaunchStatus.Idle.INSTANCE;
                this.LJIIJJI = SystemClock.elapsedRealtime();
            }
        };
        ProcessManager.getHostProcessMonitor().addStatusListener(r0);
        LJIIIIZZ = new C485280Itn[]{launchInfo, launchInfo2};
        MiniGameLaunchInfo miniGameLaunchInfo = new MiniGameLaunchInfo(0, MiniGameActivity0.class, MiniGameFloatStyleActivity0.class, MiniGameInHostStackActivity0.class, MiniGameTransparentInHostStackActivity0.class, MiniGameTransparentLandscapeInHostStackActivity0.class, MiniGameFloatStyleHostStackActivity0.class);
        miniGameLaunchInfo.LIZ().addStatusListener(r0);
        MiniGameLaunchInfo miniGameLaunchInfo2 = new MiniGameLaunchInfo(1, MiniGameActivity1.class, MiniGameFloatStyleActivity1.class, MiniGameInHostStackActivity1.class, MiniGameTransparentInHostStackActivity1.class, MiniGameTransparentLandscapeInHostStackActivity1.class, MiniGameFloatStyleHostStackActivity1.class);
        miniGameLaunchInfo2.LIZ().addStatusListener(r0);
        MiniGameLaunchInfo miniGameLaunchInfo3 = new MiniGameLaunchInfo(2, MiniGameActivity2.class, MiniGameFloatStyleActivity2.class, MiniGameInHostStackActivity2.class, MiniGameTransparentInHostStackActivity2.class, MiniGameTransparentLandscapeInHostStackActivity2.class, MiniGameFloatStyleHostStackActivity2.class);
        miniGameLaunchInfo3.LIZ().addStatusListener(r0);
        MiniGameLaunchInfo miniGameLaunchInfo4 = new MiniGameLaunchInfo(3, MiniGameActivity3.class, MiniGameFloatStyleActivity3.class, MiniGameInHostStackActivity3.class, MiniGameTransparentInHostStackActivity3.class, MiniGameTransparentLandscapeInHostStackActivity3.class, MiniGameFloatStyleHostStackActivity3.class);
        miniGameLaunchInfo4.LIZ().addStatusListener(r0);
        MiniGameLaunchInfo miniGameLaunchInfo5 = new MiniGameLaunchInfo(4, MiniGameActivity4.class, MiniGameFloatStyleActivity4.class, MiniGameInHostStackActivity4.class, MiniGameTransparentInHostStackActivity4.class, MiniGameTransparentLandscapeInHostStackActivity4.class, MiniGameFloatStyleHostStackActivity4.class);
        miniGameLaunchInfo5.LIZ().addStatusListener(r0);
        LJIIIZ = new MiniGameLaunchInfo[]{miniGameLaunchInfo, miniGameLaunchInfo2, miniGameLaunchInfo3, miniGameLaunchInfo4, miniGameLaunchInfo5};
        MiniGameViewLaunchInfo miniGameViewLaunchInfo = new MiniGameViewLaunchInfo(5, MiniGameActivity0.class);
        miniGameViewLaunchInfo.LIZ().addStatusListener(r0);
        MiniGameViewLaunchInfo miniGameViewLaunchInfo2 = new MiniGameViewLaunchInfo(6, MiniGameActivity1.class);
        miniGameViewLaunchInfo2.LIZ().addStatusListener(r0);
        MiniGameViewLaunchInfo miniGameViewLaunchInfo3 = new MiniGameViewLaunchInfo(7, MiniGameActivity2.class);
        miniGameViewLaunchInfo3.LIZ().addStatusListener(r0);
        MiniGameViewLaunchInfo miniGameViewLaunchInfo4 = new MiniGameViewLaunchInfo(8, MiniGameActivity3.class);
        miniGameViewLaunchInfo4.LIZ().addStatusListener(r0);
        MiniGameViewLaunchInfo miniGameViewLaunchInfo5 = new MiniGameViewLaunchInfo(9, MiniGameActivity4.class);
        miniGameViewLaunchInfo5.LIZ().addStatusListener(r0);
        LJIIJ = new MiniGameViewLaunchInfo[]{miniGameViewLaunchInfo, miniGameViewLaunchInfo2, miniGameViewLaunchInfo3, miniGameViewLaunchInfo4, miniGameViewLaunchInfo5};
        LJIIJJI = LazyKt__LazyJVMKt.lazy(AFLambdaS307S0000000_11.get$arr$(358));
        LJIIL = LazyKt__LazyJVMKt.lazy(AFLambdaS307S0000000_11.get$arr$(360));
        LJIILIIL = LazyKt__LazyJVMKt.lazy(AFLambdaS307S0000000_11.get$arr$(356));
        LJIILJJIL = LazyKt__LazyJVMKt.lazy(AFLambdaS307S0000000_11.get$arr$(359));
        LJIILL = LazyKt__LazyJVMKt.lazy(AFLambdaS307S0000000_11.get$arr$(361));
        if (ProcessUtil.isMainProcess(ProcessManager.getApplication())) {
            LJIIIIZZ("xxxxxxx");
        }
        if (ProcessUtil.isMainProcess(BdpBaseApp.getApplication()) && LJ == null) {
            final String absolutePath = LJII().getAbsolutePath();
            ?? r02 = new FileObserver(absolutePath) { // from class: X.0IuZ
                @Override // android.os.FileObserver
                public void onEvent(int i3, String str) {
                    FileNameInfo fileName;
                    int i4;
                    if (str != null && (fileName = FileNameInfo.Companion.toFileName(str)) != null && (i4 = fileName.indexId) >= 0) {
                        MiniGameLaunchInfo[] miniGameLaunchInfoArr = MiniGameLaunchInfoPool.LJIIIZ;
                        if (i4 < miniGameLaunchInfoArr.length) {
                            miniGameLaunchInfoArr[i4].checkAndReleaseCache();
                            BdpLogger.i("MiniGameLaunchInfoPool", "mFileObserver event:", Integer.valueOf(i3), "path:", str);
                        }
                    }
                }
            };
            r02.startWatching();
            LJ = r02;
        }
        LJIILLIIL = new Object();
        LJIIZILJ = new ArrayList();
    }

    @JvmStatic
    public static final void LIZ(ProcessStatusListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        LJI.add(listener);
    }

    @JvmStatic
    public static final MiniGameLaunchInfo LJIIJ(String ProcessIdentify) {
        Intrinsics.checkNotNullParameter(ProcessIdentify, "ProcessIdentify");
        for (MiniGameLaunchInfo miniGameLaunchInfo : LJIIIZ) {
            if (Intrinsics.areEqual(miniGameLaunchInfo.LIZ().processIdentity, ProcessIdentify)) {
                return miniGameLaunchInfo;
            }
        }
        return null;
    }

    @JvmStatic
    public static final MiniGameLaunchInfo LJIIJJI(String processName) {
        Intrinsics.checkNotNullParameter(processName, "processName");
        for (MiniGameLaunchInfo miniGameLaunchInfo : LJIIIZ) {
            if (Intrinsics.areEqual(miniGameLaunchInfo.LIZ().processName, processName)) {
                return miniGameLaunchInfo;
            }
        }
        return null;
    }

    @JvmStatic
    public static final LaunchInfo LJIIIIZZ(String str) {
        if (str == null) {
            return null;
        }
        for (C485280Itn c485280Itn : LJIIIIZZ) {
            if (Intrinsics.areEqual(c485280Itn.getBindAppId(), str)) {
                return c485280Itn;
            }
        }
        for (MiniGameLaunchInfo miniGameLaunchInfo : LJIIIZ) {
            if (Intrinsics.areEqual(miniGameLaunchInfo.getBindAppId(), str)) {
                return miniGameLaunchInfo;
            }
        }
        for (MiniGameViewLaunchInfo miniGameViewLaunchInfo : LJIIJ) {
            if (Intrinsics.areEqual(miniGameViewLaunchInfo.getBindAppId(), str)) {
                return miniGameViewLaunchInfo;
            }
        }
        for (MiniGameViewAppXLaunchInfo miniGameViewAppXLaunchInfo : (MiniGameViewAppXLaunchInfo[]) LJIIL.getValue()) {
            if (Intrinsics.areEqual(miniGameViewAppXLaunchInfo.getBindAppId(), str)) {
                return miniGameViewAppXLaunchInfo;
            }
        }
        return null;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0027 A[RETURN] */
    @kotlin.jvm.JvmStatic
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final int LJIIIZ(java.lang.String r3) {
        /*
            java.lang.String r0 = "name"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r0)
            int r1 = r3.length()
            r2 = -1
            r0 = 1
            if (r1 >= r0) goto Le
            return r2
        Le:
            int r1 = r3.length()
            int r1 = r1 - r0
            int r0 = r3.length()
            java.lang.String r1 = r3.substring(r1, r0)
            java.lang.String r0 = "substring(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            int r0 = r1.hashCode()
            switch(r0) {
                case 48: goto L50;
                case 49: goto L46;
                case 50: goto L3c;
                case 51: goto L32;
                case 52: goto L28;
                default: goto L27;
            }
        L27:
            return r2
        L28:
            java.lang.String r0 = "4"
            boolean r0 = r1.equals(r0)
            if (r0 == 0) goto L27
            r2 = 4
            return r2
        L32:
            java.lang.String r0 = "3"
            boolean r0 = r1.equals(r0)
            if (r0 == 0) goto L27
            r2 = 3
            return r2
        L3c:
            java.lang.String r0 = "2"
            boolean r0 = r1.equals(r0)
            if (r0 == 0) goto L27
            r2 = 2
            return r2
        L46:
            java.lang.String r0 = "1"
            boolean r0 = r1.equals(r0)
            if (r0 == 0) goto L27
            r2 = 1
            return r2
        L50:
            java.lang.String r0 = "0"
            boolean r0 = r1.equals(r0)
            if (r0 == 0) goto L27
            r2 = 0
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.minigame.merge.miniapp.process.manager.MiniGameLaunchInfoPool.LJIIIZ(java.lang.String):int");
    }

    @JvmStatic
    public static final LaunchInfo LJIILIIL(LaunchInfo[] launchInfoArr) {
        LaunchInfo launchInfo = null;
        LaunchInfo launchInfo2 = null;
        for (LaunchInfo launchInfo3 : launchInfoArr) {
            LaunchBindInfo curBindInfo = launchInfo3.getCurBindInfo();
            if (curBindInfo == null) {
                if (launchInfo3.getProcessMonitor().isProcessExist()) {
                    return launchInfo3;
                }
                if (launchInfo == null) {
                    launchInfo = launchInfo3;
                }
            } else if (!curBindInfo.isForeground && (launchInfo2 == null || launchInfo3.getLastActiveTime() < launchInfo2.getLastActiveTime())) {
                launchInfo2 = launchInfo3;
            }
        }
        if (launchInfo != null) {
            return launchInfo;
        }
        if (launchInfo2 == null) {
            launchInfo2 = launchInfoArr[0];
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getOrReleaseForIdle release:");
        sb.append(launchInfo2.getIndex());
        sb.append(" processType:");
        sb.append(launchInfo2.getProcessType());
        BdpLogger.i("MiniGameLaunchInfoPool", StringBuilderCache.release(sb));
        launchInfo2.forceRelease();
        return launchInfo2;
    }

    public static File LJIILJJIL(int i) {
        File[] fileArrListFiles = LJII().listFiles(new FileFilter() { // from class: X.0HQB
            @Override // java.io.FileFilter
            public final boolean accept(File file) {
                if (!file.isFile()) {
                    return false;
                }
                String name = file.getName();
                Intrinsics.checkNotNullExpressionValue(name, "file.name");
                if (!StringsKt__StringsJVMKt.startsWith$default(name, "process", false, 2, null)) {
                    return false;
                }
                return true;
            }
        });
        if (fileArrListFiles != null) {
            if (fileArrListFiles.length != 0 && fileArrListFiles.length > 1) {
                StringBuilder sb = new StringBuilder("[");
                for (File file : fileArrListFiles) {
                    sb.append(file.getName());
                    sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
                }
                sb.append("]");
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("getProcessCreateInfoFile file list is ");
                sb2.append(fileArrListFiles.length);
                sb2.append(':');
                sb2.append((Object) sb);
                BdpLogger.e("MiniGameLaunchInfoPool", StringBuilderCache.release(sb2));
            }
            if (fileArrListFiles.length != 0) {
                if (fileArrListFiles.length == i + 1) {
                    return fileArrListFiles[i];
                }
                return fileArrListFiles[0];
            }
            return null;
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0138  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0153  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean LJ(com.bytedance.bdp.bdpbase.schema.SchemaInfo r7) {
        /*
            Method dump skipped, instructions count: 343
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.minigame.merge.miniapp.process.manager.MiniGameLaunchInfoPool.LJ(com.bytedance.bdp.bdpbase.schema.SchemaInfo):boolean");
    }

    public static void LIZLLL(ProcessType processType, MiniAppLaunchConfig launchConfig, SchemaInfo schema) {
        Intrinsics.checkNotNullParameter(processType, "processType");
        Intrinsics.checkNotNullParameter(launchConfig, "launchConfig");
        Intrinsics.checkNotNullParameter(schema, "schema");
        if (processType == ProcessType.Host) {
            synchronized (LIZ) {
                C485280Itn[] c485280ItnArr = LJIIIIZZ;
                int length = c485280ItnArr.length;
                int i = 0;
                while (true) {
                    if (i >= length) {
                        break;
                    }
                    C485280Itn c485280Itn = c485280ItnArr[i];
                    if (Intrinsics.areEqual(c485280Itn.getBindAppId(), schema.getAppId())) {
                        if (LJIIZILJ(processType, schema, c485280Itn)) {
                            c485280Itn.bindSchema(launchConfig, schema);
                            return;
                        }
                        c485280Itn.forceRelease();
                    } else {
                        i++;
                    }
                }
                LJIILIIL(c485280ItnArr).bindSchema(launchConfig, schema);
                BdpTask.Builder builder = new BdpTask.Builder();
                builder.group((GroupConfig) LJFF.getValue());
                builder.runnable(new ALambdaS842S0100000_11((LaunchInfo[]) c485280ItnArr, 449));
                builder.start();
                return;
            }
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("interaction game can not support processType:");
        sb.append(processType);
        throw new IllegalArgumentException(StringBuilderCache.release(sb));
    }

    public static SchemaInfo LJFF(MiniGameLaunchInfo miniGameLaunchInfo, MiniAppLaunchConfig miniAppLaunchConfig, SchemaInfo schemaInfo) {
        BdpStartUpParam startUpParam;
        Bundle extras;
        BdpStartUpParam startUpParam2;
        Bundle extras2;
        MiniAppLaunchConfig bindLaunchConfig = miniGameLaunchInfo.getBindLaunchConfig();
        if (bindLaunchConfig != null && (startUpParam = bindLaunchConfig.getStartUpParam()) != null && (extras = startUpParam.getExtras()) != null && extras.getBoolean("launch_from_feed_direct_play", false)) {
            BdpStartUpParam startUpParam3 = miniAppLaunchConfig.getStartUpParam();
            if (startUpParam3 != null) {
                Bundle extras3 = startUpParam3.getExtras();
                if (extras3 == null) {
                    extras3 = new Bundle();
                }
                extras3.putBoolean("launch_from_feed_direct_play", true);
                MiniAppLaunchConfig bindLaunchConfig2 = miniGameLaunchInfo.getBindLaunchConfig();
                if (bindLaunchConfig2 != null && (startUpParam2 = bindLaunchConfig2.getStartUpParam()) != null && (extras2 = startUpParam2.getExtras()) != null) {
                    extras3.putBoolean("launch_with_landscape_style", extras2.getBoolean("launch_with_landscape_style", false));
                }
                startUpParam3.setExtras(extras3);
            }
            SchemaInfo.Builder builder = new SchemaInfo.Builder(schemaInfo);
            builder.launchMode(SchemaInfo.LaunchMode.HOST_STACK);
            SchemaInfo schemaInfoBuild = builder.build();
            if (schemaInfoBuild != null) {
                return schemaInfoBuild;
            }
        }
        return schemaInfo;
    }

    @JvmStatic
    public static final void LJIILL(Context context, final ProcessMonitor processMonitor, PreloadEntryType preloadEntryType) {
        try {
            if (DebugUtil.DEBUG) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(" preloadEmptyProcessInternal ");
                sb.append(processMonitor.processName);
                BdpLogger.d("MiniGameLaunchInfoPool", StringBuilderCache.release(sb));
            }
            Intent intent = new Intent(context, processMonitor.service);
            final ALambdaS895S0100000_11 aLambdaS895S0100000_11 = new ALambdaS895S0100000_11(preloadEntryType, 72);
            aLambdaS895S0100000_11.invoke(intent);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_StartServiceLancet_startService(context, intent);
            BdpTask.Builder builder = new BdpTask.Builder();
            builder.delayedMillis(100L);
            builder.runnable(new Runnable() { // from class: com.minigame.merge.miniapp.process.manager.MiniGameLaunchInfoPool$preloadEmptyProcess$1
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    Object obj = MiniGameLaunchInfoPool.LIZ;
                    BdpLogger.i("MiniGameLaunchInfoPool", "startMonitor...");
                    processMonitor.startMonitor(new ALambdaS890S0100000_6(aLambdaS895S0100000_11, (Function1<? super RoomCreateInfo, Unit>) 665));
                }
            });
            builder.start();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.mi.me.m.pro3.man.min33", "preemppr", "java/lang/Exception", ProfileManager.VERSION);
            BdpLogger.e("MiniGameLaunchInfoPool", e);
        }
    }

    @JvmStatic
    public static final void LJIILLIIL(Context context, int i, PreloadEntryType entryType) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(entryType, "entryType");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("preloadProcessOrContext:");
        sb.append(i);
        BdpLogger.i("MiniGameLaunchInfoPool", StringBuilderCache.release(sb));
        Chain<Object> chainCreate = Chain.Companion.create();
        chainCreate.postOnCPU(Math.max(0L, i));
        LinkChain linkChainJoin = chainCreate.join(new ALambdaS587S0200000_11(context, entryType, 199));
        if (((IHostPreloadMiniAppService) BdpManager.getInst().getService(IHostPreloadMiniAppService.class)).disablePreloadWhenAnrComing()) {
            synchronized (LJIILLIIL) {
                ((ArrayList) LJIIZILJ).add(linkChainJoin);
            }
            return;
        }
        linkChainJoin.start();
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x003c  */
    @kotlin.jvm.JvmStatic
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void LJIJ(int r11, int r12, long r13) throws java.io.IOException {
        /*
            java.io.File r3 = LJIILJJIL(r12)
            r6 = 1
            r8 = r11
            if (r3 == 0) goto L3c
            com.tt.miniapp.process.manager.base.ProcessCreateInfo$Companion r2 = com.tt.miniapp.process.manager.base.ProcessCreateInfo.Companion
            java.lang.String r1 = r3.getName()
            java.lang.String r0 = "localFile.name"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            com.tt.miniapp.process.manager.base.ProcessCreateInfo r1 = r2.toFileName(r1)
            if (r1 == 0) goto L3c
            int r0 = r1.mainId
            if (r0 != r8) goto L3c
            int r0 = r1.childCount
            int r12 = r0 + 1
        L21:
            com.tt.miniapp.process.manager.base.ProcessCreateInfo$Companion r7 = com.tt.miniapp.process.manager.base.ProcessCreateInfo.Companion
            int r11 = android.os.Process.myPid()
            r9 = r13
            com.tt.miniapp.process.manager.base.ProcessCreateInfo r0 = r7.create(r8, r9, r11, r12)
            java.io.File r5 = new java.io.File
            java.io.File r1 = LJII()
            java.lang.String r0 = r0.toFileName()
            r5.<init>(r1, r0)
            if (r3 == 0) goto L42
            goto L3e
        L3c:
            r12 = 1
            goto L21
        L3e:
            r3.renameTo(r5)     // Catch: java.lang.Exception -> L46
            return
        L42:
            r5.createNewFile()     // Catch: java.lang.Exception -> L46
            goto L73
        L46:
            r4 = move-exception
            java.lang.String r3 = "c.mi.me.m.pro3.man.min33"
            java.lang.String r2 = "uprci"
            java.lang.String r1 = "java/lang/Exception"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
            java.lang.Object[] r2 = new java.lang.Object[r6]
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "updateProcessCreateInfo rename error! targetFile:"
            r1.append(r0)
            java.lang.String r0 = r5.getName()
            r1.append(r0)
            java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            r0 = 0
            r2[r0] = r1
            java.lang.String r0 = "MiniGameLaunchInfoPool"
            com.bytedance.bdp.appbase.base.log.BdpLogger.e(r0, r2)
            return
        L73:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.minigame.merge.miniapp.process.manager.MiniGameLaunchInfoPool.LJIJ(int, int, long):void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    @JvmStatic
    public static final LaunchInfo LIZJ(ProcessType processType, MiniAppLaunchConfig launchConfig, SchemaInfo schema) {
        LaunchInfo[] launchInfoArr;
        String bindAppId;
        Intrinsics.checkNotNullParameter(processType, "processType");
        Intrinsics.checkNotNullParameter(launchConfig, "launchConfig");
        Intrinsics.checkNotNullParameter(schema, "schema");
        synchronized (LIZ) {
            int i = 0;
            if (processType == ProcessType.MiniGame) {
                launchInfoArr = LJIIIZ;
                int length = launchInfoArr.length;
                int i2 = 0;
                while (true) {
                    if (i2 < length) {
                        MiniGameLaunchInfo miniGameLaunchInfo = launchInfoArr[i2];
                        if (Intrinsics.areEqual(miniGameLaunchInfo.getBindAppId(), schema.getAppId())) {
                            if (LJIIZILJ(processType, schema, miniGameLaunchInfo)) {
                                miniGameLaunchInfo.bindSchema(launchConfig, LJFF(miniGameLaunchInfo, launchConfig, schema));
                                return miniGameLaunchInfo;
                            }
                            miniGameLaunchInfo.forceRelease();
                        } else {
                            i2++;
                        }
                    } else {
                        for (C485280Itn c485280Itn : LJIIIIZZ) {
                            if (Intrinsics.areEqual(c485280Itn.getBindAppId(), schema.getAppId()) || (bindAppId = c485280Itn.getBindAppId()) == null || bindAppId.length() == 0) {
                                String bindAppId2 = c485280Itn.getBindAppId();
                                if (bindAppId2 != null && bindAppId2.length() != 0) {
                                    if (LJIIZILJ(processType, schema, c485280Itn)) {
                                        c485280Itn.bindSchema(launchConfig, schema);
                                        return c485280Itn;
                                    }
                                    c485280Itn.forceRelease();
                                } else if (LJ(schema)) {
                                    c485280Itn.bindSchema(launchConfig, schema);
                                    return c485280Itn;
                                }
                            }
                        }
                    }
                }
            } else if (processType == ProcessType.Host) {
                launchInfoArr = LJIIIIZZ;
                int length2 = launchInfoArr.length;
                while (true) {
                    if (i >= length2) {
                        break;
                    }
                    MiniAppXLaunchInfo miniAppXLaunchInfo = launchInfoArr[i];
                    if (Intrinsics.areEqual(miniAppXLaunchInfo.getBindAppId(), schema.getAppId())) {
                        if (LJIIZILJ(processType, schema, miniAppXLaunchInfo)) {
                            miniAppXLaunchInfo.bindSchema(launchConfig, schema);
                            return miniAppXLaunchInfo;
                        }
                        miniAppXLaunchInfo.forceRelease();
                    } else {
                        i++;
                    }
                }
            } else {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("minigame can not support processType:");
                sb.append(processType);
                throw new IllegalArgumentException(StringBuilderCache.release(sb));
            }
            LaunchInfo launchInfoLJIILIIL = LJIILIIL(launchInfoArr);
            launchInfoLJIILIIL.bindSchema(launchConfig, schema);
            BdpTask.Builder builder = new BdpTask.Builder();
            builder.group((GroupConfig) LJFF.getValue());
            builder.runnable(new ALambdaS842S0100000_11(launchInfoArr, 448));
            builder.start();
            return launchInfoLJIILIIL;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x0094  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean LJIIZILJ(com.tt.miniapp.process.manager.base.ProcessType r9, com.bytedance.bdp.bdpbase.schema.SchemaInfo r10, com.tt.miniapp.process.manager.base.LaunchInfo r11) {
        /*
            com.bytedance.bdp.bdpbase.schema.SchemaInfo r1 = r11.getBindSchema()
            r3 = 0
            if (r1 != 0) goto L8
            return r3
        L8:
            com.bytedance.bdp.bdpbase.schema.SchemaInfo$VersionType r0 = r10.getVersionType()
            java.lang.String r4 = r0.name()
            com.bytedance.bdp.bdpbase.schema.SchemaInfo$VersionType r0 = r1.getVersionType()
            java.lang.String r5 = r0.name()
            java.lang.String r0 = "hot_restart_version"
            java.lang.String r7 = r10.getCustomField(r0)
            java.lang.String r6 = r1.getCustomField(r0)
            com.tt.miniapp.process.manager.base.ProcessType r2 = com.tt.miniapp.process.manager.base.ProcessType.Host
            r8 = 1
            if (r9 != r2) goto L31
            r1 = 1
        L28:
            java.lang.String r0 = "forceColdBoot"
            boolean r0 = r10.getBooleanCustomField(r0)
            if (r0 == 0) goto L33
            return r3
        L31:
            r1 = 0
            goto L28
        L33:
            if (r1 == 0) goto L3c
            com.tt.miniapp.process.manager.base.ProcessType r0 = r11.getProcessType()
            if (r0 == r2) goto L3c
            return r3
        L3c:
            int r0 = r5.length()
            if (r0 != 0) goto L43
            return r3
        L43:
            int r0 = r4.length()
            if (r0 <= 0) goto L50
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r4, r5)
            if (r0 != 0) goto L50
            return r3
        L50:
            com.bytedance.minigame.merge.app.miniapp.base.helper.StartUpModeHelper r1 = com.bytedance.minigame.merge.app.miniapp.base.helper.StartUpModeHelper.INSTANCE
            com.bytedance.bdp.bdpbase.schema.SchemaInfo$LaunchMode r5 = r1.getStartUpLaunchMode(r10)
            com.bytedance.bdp.bdpbase.schema.SchemaInfo r0 = r11.getBindSchema()
            com.bytedance.bdp.bdpbase.schema.SchemaInfo$LaunchMode r2 = r1.getStartUpLaunchMode(r0)
            com.tt.miniapp.launch.MiniAppLaunchConfig r0 = r11.getBindLaunchConfig()
            if (r0 == 0) goto L7b
            com.bytedance.bdp.bdpbase.core.BdpStartUpParam r0 = r0.getStartUpParam()
            if (r0 == 0) goto L7b
            android.os.Bundle r1 = r0.getExtras()
            if (r1 == 0) goto L7b
            java.lang.String r0 = "launch_from_feed_direct_play"
            boolean r0 = r1.getBoolean(r0, r3)
        L76:
            if (r5 == r2) goto L7d
            if (r0 != 0) goto L7f
            return r3
        L7b:
            r0 = 0
            goto L76
        L7d:
            if (r0 == 0) goto L8c
        L7f:
            com.tt.miniapp.process.manager.base.LaunchStatus r1 = r11.curStatus()
            com.tt.miniapp.process.manager.base.LaunchStatus$Ready r0 = com.tt.miniapp.process.manager.base.LaunchStatus.Ready.INSTANCE
            int r0 = r1.compareTo(r0)
            if (r0 >= 0) goto L8c
            return r3
        L8c:
            java.lang.String r0 = "preview"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r4, r0)
            if (r0 == 0) goto Ld9
            com.bytedance.bdp.bdpbase.manager.BdpManager r1 = com.bytedance.bdp.bdpbase.manager.BdpManager.getInst()
            java.lang.Class<com.bytedance.bdp.serviceapi.hostimpl.info.BdpContextService> r0 = com.bytedance.bdp.serviceapi.hostimpl.info.BdpContextService.class
            com.bytedance.bdp.bdpbase.service.IBdpService r0 = r1.getService(r0)
            com.bytedance.bdp.serviceapi.hostimpl.info.BdpContextService r0 = (com.bytedance.bdp.serviceapi.hostimpl.info.BdpContextService) r0
            android.app.Application r2 = r0.getHostApplication()
            com.bytedance.bdp.bdpbase.manager.BdpManager r1 = com.bytedance.bdp.bdpbase.manager.BdpManager.getInst()
            java.lang.Class<com.bytedance.bdp.serviceapi.hostimpl.developmode.BdpDevelopModeService> r0 = com.bytedance.bdp.serviceapi.hostimpl.developmode.BdpDevelopModeService.class
            com.bytedance.bdp.bdpbase.service.IBdpService r0 = r1.getService(r0)
            com.bytedance.bdp.serviceapi.hostimpl.developmode.BdpDevelopModeService r0 = (com.bytedance.bdp.serviceapi.hostimpl.developmode.BdpDevelopModeService) r0
            boolean r5 = r0.isDevelopMode()
            java.lang.String r0 = "context"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r2, r0)
            android.content.SharedPreferences r2 = X.C481380InV.LIZ(r2)
            java.lang.String r1 = r10.getAppId()
            r0 = 0
            java.lang.String r1 = r2.getString(r1, r0)
            if (r7 == 0) goto Ld4
            int r0 = r7.length()
            if (r0 == 0) goto Ld4
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r7, r6)
            if (r0 != 0) goto Ld8
        Ld4:
            if (r5 == 0) goto Ld9
            if (r1 == 0) goto Ld9
        Ld8:
            return r8
        Ld9:
            java.lang.String r0 = "current"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r4, r0)
            if (r0 != 0) goto Lf1
            java.lang.String r0 = "audit"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r4, r0)
            if (r0 != 0) goto Lf1
            java.lang.String r0 = "latest"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r4, r0)
            if (r0 == 0) goto Lf2
        Lf1:
            r3 = 1
        Lf2:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.minigame.merge.miniapp.process.manager.MiniGameLaunchInfoPool.LJIIZILJ(com.tt.miniapp.process.manager.base.ProcessType, com.bytedance.bdp.bdpbase.schema.SchemaInfo, com.tt.miniapp.process.manager.base.LaunchInfo):boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x0176 A[Catch: all -> 0x01a7, TryCatch #3 {all -> 0x01a7, blocks: (B:34:0x013e, B:36:0x0176), top: B:54:0x013e }] */
    /* JADX WARN: Removed duplicated region for block: B:38:0x017b A[Catch: all -> 0x01d9, TRY_ENTER, TryCatch #5 {, blocks: (B:4:0x000f, B:6:0x005b, B:8:0x0061, B:14:0x00c4, B:16:0x00ca, B:13:0x0090, B:24:0x0106, B:25:0x0109, B:38:0x017b, B:39:0x017e, B:46:0x01ac, B:47:0x01af, B:48:0x01d8, B:9:0x0064, B:11:0x006a), top: B:57:0x000f, inners: #7 }] */
    /* JADX WARN: Removed duplicated region for block: B:46:0x01ac A[Catch: all -> 0x01d9, TRY_ENTER, TryCatch #5 {, blocks: (B:4:0x000f, B:6:0x005b, B:8:0x0061, B:14:0x00c4, B:16:0x00ca, B:13:0x0090, B:24:0x0106, B:25:0x0109, B:38:0x017b, B:39:0x017e, B:46:0x01ac, B:47:0x01af, B:48:0x01d8, B:9:0x0064, B:11:0x006a), top: B:57:0x000f, inners: #7 }] */
    @kotlin.jvm.JvmStatic
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void LIZIZ(java.lang.Runnable r11, int r12, java.lang.String r13) {
        /*
            Method dump skipped, instructions count: 476
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.minigame.merge.miniapp.process.manager.MiniGameLaunchInfoPool.LIZIZ(java.lang.Runnable, int, java.lang.String):void");
    }
}
