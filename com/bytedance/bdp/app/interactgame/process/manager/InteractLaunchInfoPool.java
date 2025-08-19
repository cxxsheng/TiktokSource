package com.bytedance.bdp.app.interactgame.process.manager;

import X.C482880Ipv;
import X.C485290Ito;
import X.C485770Iua;
import X.FileObserverC485750IuY;
import android.app.Activity;
import android.app.Service;
import android.content.Context;
import android.content.Intent;
import android.os.FileObserver;
import android.os.Process;
import android.os.SystemClock;
import com.GlobalProxyLancet;
import com.bytedance.bdp.app.interactgame.placeholder.InteractHostProcessActivity0;
import com.bytedance.bdp.app.interactgame.placeholder.InteractHostProcessActivity1;
import com.bytedance.bdp.app.interactgame.placeholder.InteractHostProcessFloatActivity0;
import com.bytedance.bdp.app.interactgame.placeholder.InteractHostProcessFloatActivity1;
import com.bytedance.bdp.app.interactgame.placeholder.InteractHostStackProcessActivity0;
import com.bytedance.bdp.app.interactgame.placeholder.InteractHostStackProcessActivity1;
import com.bytedance.bdp.app.interactgame.placeholder.InteractHostStackProcessFloatActivity0;
import com.bytedance.bdp.app.interactgame.placeholder.InteractHostStackProcessFloatActivity1;
import com.bytedance.bdp.app.interactgame.placeholder.InteractProcessXActivity0;
import com.bytedance.bdp.app.interactgame.placeholder.InteractProcessXActivity1;
import com.bytedance.bdp.app.interactgame.placeholder.InteractProcessXFloatStyleActivity0;
import com.bytedance.bdp.app.interactgame.placeholder.InteractProcessXFloatStyleActivity1;
import com.bytedance.bdp.app.interactgame.placeholder.InteractProcessXHostStackActivity0;
import com.bytedance.bdp.app.interactgame.placeholder.InteractProcessXHostStackActivity1;
import com.bytedance.bdp.app.interactgame.placeholder.InteractProcessXHostStackFloatActivity0;
import com.bytedance.bdp.app.interactgame.placeholder.InteractProcessXHostStackFloatActivity1;
import com.bytedance.bdp.app.interactgame.process.manager.InteractLaunchInfoPool;
import com.bytedance.bdp.app.interactgame.util.InteractStartUpModeHelper;
import com.bytedance.bdp.app.miniapp.core.AppContextManager;
import com.bytedance.bdp.appbase.BdpBaseApp;
import com.bytedance.bdp.appbase.base.bdptask.BdpTask;
import com.bytedance.bdp.appbase.base.bdptask.GroupConfig;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.debug.DebugUtil;
import com.bytedance.bdp.bdpbase.core.BdpStartUpParam;
import com.bytedance.bdp.bdpbase.ipc.extention.MainDefaultIpcService;
import com.bytedance.bdp.bdpbase.schema.SchemaInfo;
import com.bytedance.bdp.bdpbase.util.ProcessUtil;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.tt.miniapp.launch.MiniAppLaunchConfig;
import com.tt.miniapp.process.manager.base.FileNameInfo;
import com.tt.miniapp.process.manager.base.LaunchActivityInfo;
import com.tt.miniapp.process.manager.base.LaunchBindInfo;
import com.tt.miniapp.process.manager.base.LaunchInfo;
import com.tt.miniapp.process.manager.base.LaunchStatus;
import com.tt.miniapp.process.manager.base.ProcessManager;
import com.tt.miniapp.process.manager.base.ProcessMonitor;
import com.tt.miniapp.process.manager.base.ProcessType;
import java.io.File;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.AFLambdaS307S0000000_11;
import kotlin.jvm.internal.ALambdaS842S0100000_11;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class InteractLaunchInfoPool {
    public static final InteractLaunchInfoPool LIZ = new InteractLaunchInfoPool();
    public static final Object LIZIZ = new Object();
    public static final int LIZJ;
    public static final Lazy LIZLLL;
    public static final Object LJ;
    public static FileObserverC485750IuY LJFF;
    public static final Lazy LJI;
    public static final C485290Ito[] LJII;
    public static final C485770Iua[] LJIIIIZZ;
    public static final Lazy LJIIIZ;
    public static final Lazy LJIIJ;

    public static final ProcessMonitor LIZJ() {
        return (ProcessMonitor) LJIIJ.getValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v31, types: [X.0IuY, android.os.FileObserver] */
    static {
        int iNanoTime;
        final int i = 0;
        if (ProcessUtil.isMainProcess(BdpBaseApp.getApplication())) {
            iNanoTime = (int) (System.nanoTime() % 100000);
        } else {
            iNanoTime = 0;
        }
        LIZJ = iNanoTime;
        Lazy lazy = LazyKt__LazyJVMKt.lazy(AFLambdaS307S0000000_11.get$arr$(27));
        LIZLLL = lazy;
        LJ = new Object();
        LJI = LazyKt__LazyJVMKt.lazy(AFLambdaS307S0000000_11.get$arr$(30));
        final Class<InteractHostProcessActivity0> cls = InteractHostProcessActivity0.class;
        final Class<InteractHostProcessFloatActivity0> cls2 = InteractHostProcessFloatActivity0.class;
        final Class<InteractHostStackProcessActivity0> cls3 = InteractHostStackProcessActivity0.class;
        final Class<InteractHostStackProcessFloatActivity0> cls4 = InteractHostStackProcessFloatActivity0.class;
        final int i2 = 1;
        final Class<InteractHostProcessActivity1> cls5 = InteractHostProcessActivity1.class;
        final Class<InteractHostProcessFloatActivity1> cls6 = InteractHostProcessFloatActivity1.class;
        final Class<InteractHostStackProcessActivity1> cls7 = InteractHostStackProcessActivity1.class;
        final Class<InteractHostStackProcessFloatActivity1> cls8 = InteractHostStackProcessFloatActivity1.class;
        LJII = new C485290Ito[]{new LaunchInfo(i, cls, cls2, cls3, cls4) { // from class: X.0Ito
            public final int LIZ;
            public final Class<? extends Activity> LIZIZ;
            public final Class<? extends Activity> LIZJ;
            public final Class<? extends Activity> LIZLLL;
            public final Class<? extends Activity> LJ;
            public LaunchStatus LJFF;
            public long LJI;
            public Class<? extends Activity> LJII;
            public String LJIIIIZZ;
            public boolean LJIIIZ;
            public long LJIIJ;

            @Override // com.tt.miniapp.process.manager.base.LaunchInfo
            public final int getIndex() {
                return this.LIZ;
            }

            @Override // com.tt.miniapp.process.manager.base.LaunchInfo
            public final long getLastActiveTime() {
                return this.LJIIJ;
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
                    launchStatus = this.LJFF;
                }
                return launchStatus;
            }

            @Override // com.tt.miniapp.process.manager.base.LaunchInfo
            public final ProcessMonitor getProcessMonitor() {
                return ProcessManager.getHostProcessMonitor();
            }

            @Override // com.tt.miniapp.process.manager.base.LaunchInfo
            public final void forceRelease() {
                String bindAppId = getBindAppId();
                if (bindAppId == null) {
                    return;
                }
                BdpAppContext appContextByAppId = AppContextManager.getAppContextByAppId(bindAppId);
                if (appContextByAppId != null) {
                    AppContextManager.finishAppContext(appContextByAppId, 1);
                }
                release();
            }

            @Override // com.tt.miniapp.process.manager.base.LaunchInfo
            public final String getBindAppId() {
                String appId;
                synchronized (this) {
                    SchemaInfo mSchema = getMSchema();
                    if (mSchema != null) {
                        appId = mSchema.getAppId();
                    } else {
                        appId = null;
                    }
                }
                return appId;
            }

            @Override // com.tt.miniapp.process.manager.base.LaunchInfo
            public final void release() {
                synchronized (this) {
                    setMSchema(null);
                    setMLaunchConfig(null);
                    this.LJFF = LaunchStatus.Idle.INSTANCE;
                }
            }

            @Override // com.tt.miniapp.process.manager.base.LaunchInfo
            public final LaunchBindInfo getCurBindInfo() {
                String appId;
                synchronized (this) {
                    SchemaInfo mSchema = getMSchema();
                    if (mSchema != null && (appId = mSchema.getAppId()) != null) {
                        return new LaunchBindInfo(this, appId, this.LJFF, this.LJIIIZ, this.LJI, this.LJIIJ, Integer.valueOf(Process.myPid()), this.LJII, this.LJIIIIZZ);
                    }
                    return null;
                }
            }

            @Override // com.tt.miniapp.process.manager.base.LaunchInfo
            public final LaunchActivityInfo getLaunchActivity() {
                SchemaInfo.LaunchMode launchMode;
                Lazy lazy2 = InteractStartUpModeHelper.LIZ;
                SchemaInfo mSchema = getMSchema();
                if (mSchema == null || (launchMode = mSchema.getLaunchMode()) == null) {
                    launchMode = InteractStartUpModeHelper.LIZ(mSchema).launchMode;
                }
                if (launchMode == SchemaInfo.LaunchMode.HOST_STACK) {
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
                    this.LJFF = LaunchStatus.Ready.INSTANCE;
                    this.LJI = j;
                }
                return true;
            }

            @Override // com.tt.miniapp.process.manager.base.LaunchInfo
            public final boolean bindActivity(Class<? extends Activity> cls9) {
                synchronized (this) {
                    this.LJII = cls9;
                    LaunchStatus launchStatus = this.LJFF;
                    LaunchStatus launchStatus2 = LaunchStatus.Env.INSTANCE;
                    if (launchStatus.compareTo(launchStatus2) >= 0) {
                        launchStatus2 = this.LJFF;
                    }
                    this.LJFF = launchStatus2;
                }
                return true;
            }

            @Override // com.tt.miniapp.process.manager.base.LaunchInfo
            public final boolean bindContext(String uniqueId) {
                Intrinsics.checkNotNullParameter(uniqueId, "uniqueId");
                synchronized (this) {
                    this.LJIIIIZZ = uniqueId;
                    LaunchStatus launchStatus = this.LJFF;
                    LaunchStatus launchStatus2 = LaunchStatus.Env.INSTANCE;
                    if (launchStatus.compareTo(launchStatus2) >= 0) {
                        launchStatus2 = this.LJFF;
                    }
                    this.LJFF = launchStatus2;
                }
                return true;
            }

            @Override // com.tt.miniapp.process.manager.base.LaunchInfo
            public final boolean setForeBackground(boolean z) {
                synchronized (this) {
                    this.LJIIIZ = z;
                    if (z) {
                        this.LJIIJ = SystemClock.elapsedRealtime();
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
                    this.LJIIJ = SystemClock.elapsedRealtime();
                    setMSchema(schema);
                    setMLaunchConfig(launchConfig);
                    if (Intrinsics.areEqual(this.LJFF, LaunchStatus.Idle.INSTANCE)) {
                        this.LJFF = LaunchStatus.Bind.INSTANCE;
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
                this.LJFF = LaunchStatus.Idle.INSTANCE;
                this.LJIIJ = SystemClock.elapsedRealtime();
            }
        }, new LaunchInfo(i2, cls5, cls6, cls7, cls8) { // from class: X.0Ito
            public final int LIZ;
            public final Class<? extends Activity> LIZIZ;
            public final Class<? extends Activity> LIZJ;
            public final Class<? extends Activity> LIZLLL;
            public final Class<? extends Activity> LJ;
            public LaunchStatus LJFF;
            public long LJI;
            public Class<? extends Activity> LJII;
            public String LJIIIIZZ;
            public boolean LJIIIZ;
            public long LJIIJ;

            @Override // com.tt.miniapp.process.manager.base.LaunchInfo
            public final int getIndex() {
                return this.LIZ;
            }

            @Override // com.tt.miniapp.process.manager.base.LaunchInfo
            public final long getLastActiveTime() {
                return this.LJIIJ;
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
                    launchStatus = this.LJFF;
                }
                return launchStatus;
            }

            @Override // com.tt.miniapp.process.manager.base.LaunchInfo
            public final ProcessMonitor getProcessMonitor() {
                return ProcessManager.getHostProcessMonitor();
            }

            @Override // com.tt.miniapp.process.manager.base.LaunchInfo
            public final void forceRelease() {
                String bindAppId = getBindAppId();
                if (bindAppId == null) {
                    return;
                }
                BdpAppContext appContextByAppId = AppContextManager.getAppContextByAppId(bindAppId);
                if (appContextByAppId != null) {
                    AppContextManager.finishAppContext(appContextByAppId, 1);
                }
                release();
            }

            @Override // com.tt.miniapp.process.manager.base.LaunchInfo
            public final String getBindAppId() {
                String appId;
                synchronized (this) {
                    SchemaInfo mSchema = getMSchema();
                    if (mSchema != null) {
                        appId = mSchema.getAppId();
                    } else {
                        appId = null;
                    }
                }
                return appId;
            }

            @Override // com.tt.miniapp.process.manager.base.LaunchInfo
            public final void release() {
                synchronized (this) {
                    setMSchema(null);
                    setMLaunchConfig(null);
                    this.LJFF = LaunchStatus.Idle.INSTANCE;
                }
            }

            @Override // com.tt.miniapp.process.manager.base.LaunchInfo
            public final LaunchBindInfo getCurBindInfo() {
                String appId;
                synchronized (this) {
                    SchemaInfo mSchema = getMSchema();
                    if (mSchema != null && (appId = mSchema.getAppId()) != null) {
                        return new LaunchBindInfo(this, appId, this.LJFF, this.LJIIIZ, this.LJI, this.LJIIJ, Integer.valueOf(Process.myPid()), this.LJII, this.LJIIIIZZ);
                    }
                    return null;
                }
            }

            @Override // com.tt.miniapp.process.manager.base.LaunchInfo
            public final LaunchActivityInfo getLaunchActivity() {
                SchemaInfo.LaunchMode launchMode;
                Lazy lazy2 = InteractStartUpModeHelper.LIZ;
                SchemaInfo mSchema = getMSchema();
                if (mSchema == null || (launchMode = mSchema.getLaunchMode()) == null) {
                    launchMode = InteractStartUpModeHelper.LIZ(mSchema).launchMode;
                }
                if (launchMode == SchemaInfo.LaunchMode.HOST_STACK) {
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
                    this.LJFF = LaunchStatus.Ready.INSTANCE;
                    this.LJI = j;
                }
                return true;
            }

            @Override // com.tt.miniapp.process.manager.base.LaunchInfo
            public final boolean bindActivity(Class<? extends Activity> cls9) {
                synchronized (this) {
                    this.LJII = cls9;
                    LaunchStatus launchStatus = this.LJFF;
                    LaunchStatus launchStatus2 = LaunchStatus.Env.INSTANCE;
                    if (launchStatus.compareTo(launchStatus2) >= 0) {
                        launchStatus2 = this.LJFF;
                    }
                    this.LJFF = launchStatus2;
                }
                return true;
            }

            @Override // com.tt.miniapp.process.manager.base.LaunchInfo
            public final boolean bindContext(String uniqueId) {
                Intrinsics.checkNotNullParameter(uniqueId, "uniqueId");
                synchronized (this) {
                    this.LJIIIIZZ = uniqueId;
                    LaunchStatus launchStatus = this.LJFF;
                    LaunchStatus launchStatus2 = LaunchStatus.Env.INSTANCE;
                    if (launchStatus.compareTo(launchStatus2) >= 0) {
                        launchStatus2 = this.LJFF;
                    }
                    this.LJFF = launchStatus2;
                }
                return true;
            }

            @Override // com.tt.miniapp.process.manager.base.LaunchInfo
            public final boolean setForeBackground(boolean z) {
                synchronized (this) {
                    this.LJIIIZ = z;
                    if (z) {
                        this.LJIIJ = SystemClock.elapsedRealtime();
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
                    this.LJIIJ = SystemClock.elapsedRealtime();
                    setMSchema(schema);
                    setMLaunchConfig(launchConfig);
                    if (Intrinsics.areEqual(this.LJFF, LaunchStatus.Idle.INSTANCE)) {
                        this.LJFF = LaunchStatus.Bind.INSTANCE;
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
                this.LJFF = LaunchStatus.Idle.INSTANCE;
                this.LJIIJ = SystemClock.elapsedRealtime();
            }
        }};
        LJIIIIZZ = new C485770Iua[]{new C485770Iua(0, InteractProcessXActivity0.class, InteractProcessXFloatStyleActivity0.class, InteractProcessXHostStackActivity0.class, InteractProcessXHostStackFloatActivity0.class), new C485770Iua(1, InteractProcessXActivity1.class, InteractProcessXFloatStyleActivity1.class, InteractProcessXHostStackActivity1.class, InteractProcessXHostStackFloatActivity1.class)};
        LJIIIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS307S0000000_11.get$arr$(29));
        LJIIJ = LazyKt__LazyJVMKt.lazy(AFLambdaS307S0000000_11.get$arr$(28));
        if (ProcessUtil.isMainProcess(BdpBaseApp.getApplication())) {
            LIZLLL("xxxxxxx");
        }
        if (ProcessUtil.isMainProcess(BdpBaseApp.getApplication()) && LJFF == null) {
            final String absolutePath = ((File) lazy.getValue()).getAbsolutePath();
            ?? r0 = new FileObserver(absolutePath) { // from class: X.0IuY
                @Override // android.os.FileObserver
                public void onEvent(int i3, String str) {
                    FileNameInfo fileName;
                    int i4;
                    if (str != null && (fileName = FileNameInfo.Companion.toFileName(str)) != null && (i4 = fileName.indexId) >= 0) {
                        C485770Iua[] c485770IuaArr = InteractLaunchInfoPool.LJIIIIZZ;
                        if (i4 < c485770IuaArr.length) {
                            c485770IuaArr[i4].checkAndReleaseCache();
                            BdpLogger.i("InteractLaunchInfoPool", "mFileObserver event:", Integer.valueOf(i3), "path:", str);
                        }
                    }
                }
            };
            r0.startWatching();
            LJFF = r0;
        }
    }

    @JvmStatic
    public static final LaunchInfo LIZLLL(String appId) {
        Intrinsics.checkNotNullParameter(appId, "appId");
        for (C485290Ito c485290Ito : LJII) {
            if (Intrinsics.areEqual(c485290Ito.getBindAppId(), appId)) {
                return c485290Ito;
            }
        }
        for (C485770Iua c485770Iua : LJIIIIZZ) {
            if (Intrinsics.areEqual(c485770Iua.getBindAppId(), appId)) {
                return c485770Iua;
            }
        }
        return null;
    }

    @JvmStatic
    public static final LaunchInfo LJ(LaunchInfo[] launchInfoArr) {
        LaunchInfo launchInfo = null;
        for (LaunchInfo launchInfo2 : launchInfoArr) {
            LaunchBindInfo curBindInfo = launchInfo2.getCurBindInfo();
            if (curBindInfo == null) {
                return launchInfo2;
            }
            if (!curBindInfo.isForeground && (launchInfo == null || launchInfo2.getLastActiveTime() < launchInfo.getLastActiveTime())) {
                launchInfo = launchInfo2;
            }
        }
        if (launchInfo == null) {
            launchInfo = launchInfoArr[0];
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getOrReleaseForIdle release:");
        sb.append(launchInfo.getIndex());
        sb.append(" processType:");
        sb.append(launchInfo.getProcessType());
        BdpLogger.i("InteractLaunchInfoPool", StringBuilderCache.release(sb));
        launchInfo.forceRelease();
        return launchInfo;
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0088 A[Catch: all -> 0x00b4, TRY_ENTER, TryCatch #1 {, blocks: (B:4:0x0008, B:6:0x002a, B:8:0x0030, B:14:0x005d, B:16:0x0063, B:13:0x0044, B:23:0x0088, B:24:0x008b, B:33:0x00a5, B:34:0x00b3, B:32:0x00a2, B:9:0x0033, B:11:0x0039, B:21:0x007b), top: B:40:0x0008, inners: #0, #2 }] */
    @kotlin.jvm.JvmStatic
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void LIZ(java.lang.Runnable r9) {
        /*
            java.lang.String r0 = "runnable"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r0)
            java.lang.Object r8 = com.bytedance.bdp.app.interactgame.process.manager.InteractLaunchInfoPool.LJ
            monitor-enter(r8)
            java.lang.String r2 = "InteractLaunchInfoPool"
            r4 = 1
            java.lang.Object[] r1 = new java.lang.Object[r4]     // Catch: java.lang.Throwable -> Lb4
            java.lang.String r0 = "childLaunchInfoLock start"
            r7 = 0
            r1[r7] = r0     // Catch: java.lang.Throwable -> Lb4
            com.bytedance.bdp.appbase.base.log.BdpLogger.i(r2, r1)     // Catch: java.lang.Throwable -> Lb4
            java.io.File r6 = new java.io.File     // Catch: java.lang.Throwable -> Lb4
            kotlin.Lazy r0 = com.bytedance.bdp.app.interactgame.process.manager.InteractLaunchInfoPool.LIZLLL     // Catch: java.lang.Throwable -> Lb4
            java.lang.Object r1 = r0.getValue()     // Catch: java.lang.Throwable -> Lb4
            java.io.File r1 = (java.io.File) r1     // Catch: java.lang.Throwable -> Lb4
            java.lang.String r0 = "child_info.lock"
            r6.<init>(r1, r0)     // Catch: java.lang.Throwable -> Lb4
            boolean r0 = r6.exists()     // Catch: java.lang.Throwable -> Lb4
            if (r0 != 0) goto L73
            java.io.File r0 = r6.getParentFile()     // Catch: java.lang.Throwable -> Lb4
            if (r0 == 0) goto L33
            r0.mkdirs()     // Catch: java.lang.Throwable -> Lb4
        L33:
            boolean r0 = r6.createNewFile()     // Catch: java.lang.Throwable -> L43
            if (r0 != 0) goto L5d
            java.lang.Object[] r1 = new java.lang.Object[r4]     // Catch: java.lang.Throwable -> L43
            java.lang.String r0 = "create childLaunchInfoLock child_info.lock failed"
            r1[r7] = r0     // Catch: java.lang.Throwable -> L43
            com.bytedance.bdp.appbase.base.log.BdpLogger.e(r2, r1)     // Catch: java.lang.Throwable -> L43
            goto L5d
        L43:
            r5 = move-exception
            java.lang.String r3 = "c.b.bd.ap.int4.pro3.man.int56"
            java.lang.String r2 = "appxlauiloc2"
            java.lang.String r1 = "java/lang/Throwable"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r5, r3, r2, r1, r0)     // Catch: java.lang.Throwable -> Lb4
            java.lang.String r2 = "InteractLaunchInfoPool"
            r0 = 2
            java.lang.Object[] r1 = new java.lang.Object[r0]     // Catch: java.lang.Throwable -> Lb4
            java.lang.String r0 = "create childLaunchInfoLock child_info.lock error"
            r1[r7] = r0     // Catch: java.lang.Throwable -> Lb4
            r1[r4] = r5     // Catch: java.lang.Throwable -> Lb4
            com.bytedance.bdp.appbase.base.log.BdpLogger.e(r2, r1)     // Catch: java.lang.Throwable -> Lb4
        L5d:
            boolean r0 = r6.exists()     // Catch: java.lang.Throwable -> Lb4
            if (r0 != 0) goto L73
            java.lang.String r2 = "InteractLaunchInfoPool"
            java.lang.Object[] r1 = new java.lang.Object[r4]     // Catch: java.lang.Throwable -> Lb4
            java.lang.String r0 = "appXLaunchInfoLock not exist"
            r1[r7] = r0     // Catch: java.lang.Throwable -> Lb4
            com.bytedance.bdp.appbase.base.log.BdpLogger.e(r2, r1)     // Catch: java.lang.Throwable -> Lb4
            r9.run()     // Catch: java.lang.Throwable -> Lb4
            monitor-exit(r8)
            return
        L73:
            r2 = 0
            java.io.RandomAccessFile r1 = new java.io.RandomAccessFile     // Catch: java.lang.Throwable -> L9f
            java.lang.String r0 = "rw"
            r1.<init>(r6, r0)     // Catch: java.lang.Throwable -> L9f
            java.nio.channels.FileChannel r0 = r1.getChannel()     // Catch: java.lang.Throwable -> L9b
            java.nio.channels.FileLock r2 = r0.lock()     // Catch: java.lang.Throwable -> L9b
            r9.run()     // Catch: java.lang.Throwable -> L9b
            if (r2 == 0) goto L8b
            r2.release()     // Catch: java.lang.Throwable -> Lb4
        L8b:
            com.bytedance.bdp.bdpbase.util.IOUtils.close(r1)     // Catch: java.lang.Throwable -> Lb4
            java.lang.String r2 = "InteractLaunchInfoPool"
            java.lang.Object[] r1 = new java.lang.Object[r4]     // Catch: java.lang.Throwable -> Lb4
            java.lang.String r0 = "childLaunchInfoLock end"
            r1[r7] = r0     // Catch: java.lang.Throwable -> Lb4
            com.bytedance.bdp.appbase.base.log.BdpLogger.i(r2, r1)     // Catch: java.lang.Throwable -> Lb4
            monitor-exit(r8)
            return
        L9b:
            r3 = move-exception
            if (r2 == 0) goto La5
            goto La2
        L9f:
            r3 = move-exception
            r1 = r2
            goto La5
        La2:
            r2.release()     // Catch: java.lang.Throwable -> Lb4
        La5:
            com.bytedance.bdp.bdpbase.util.IOUtils.close(r1)     // Catch: java.lang.Throwable -> Lb4
            java.lang.String r2 = "InteractLaunchInfoPool"
            java.lang.Object[] r1 = new java.lang.Object[r4]     // Catch: java.lang.Throwable -> Lb4
            java.lang.String r0 = "childLaunchInfoLock end"
            r1[r7] = r0     // Catch: java.lang.Throwable -> Lb4
            com.bytedance.bdp.appbase.base.log.BdpLogger.i(r2, r1)     // Catch: java.lang.Throwable -> Lb4
            throw r3     // Catch: java.lang.Throwable -> Lb4
        Lb4:
            r0 = move-exception
            monitor-exit(r8)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.bdp.app.interactgame.process.manager.InteractLaunchInfoPool.LIZ(java.lang.Runnable):void");
    }

    @JvmStatic
    public static final void LJFF(Context context, final ProcessMonitor processMonitor) {
        try {
            if (DebugUtil.DEBUG) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(" preloadEmptyProcess ");
                sb.append(processMonitor.processName);
                BdpLogger.d("InteractLaunchInfoPool", StringBuilderCache.release(sb));
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_StartServiceLancet_startService(context, new Intent(context, processMonitor.service));
            BdpTask.Builder builder = new BdpTask.Builder();
            builder.delayedMillis(100L);
            builder.runnable(new Runnable() { // from class: X.0Iqg
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    InteractLaunchInfoPool interactLaunchInfoPool = InteractLaunchInfoPool.LIZ;
                    BdpLogger.i("InteractLaunchInfoPool", "startMonitor...");
                    processMonitor.startMonitor();
                }
            });
            builder.start();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.bd.ap.int4.pro3.man.int56", "preemppr", "java/lang/Exception", ProfileManager.VERSION);
            BdpLogger.e("InteractLaunchInfoPool", e);
        }
    }

    @JvmStatic
    public static final LaunchInfo LIZIZ(ProcessType processType, MiniAppLaunchConfig launchConfig, SchemaInfo schema) {
        LaunchInfo[] launchInfoArr;
        LaunchInfo[] launchInfoArr2;
        Intrinsics.checkNotNullParameter(processType, "processType");
        Intrinsics.checkNotNullParameter(launchConfig, "launchConfig");
        Intrinsics.checkNotNullParameter(schema, "schema");
        synchronized (LIZIZ) {
            int i = C482880Ipv.LIZ[processType.ordinal()];
            if (i != 1) {
                if (i == 2) {
                    launchInfoArr = LJIIIIZZ;
                    launchInfoArr2 = LJII;
                } else {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("interact can not support processType:");
                    sb.append(processType);
                    throw new IllegalArgumentException(StringBuilderCache.release(sb));
                }
            } else {
                launchInfoArr = LJII;
                launchInfoArr2 = LJIIIIZZ;
            }
            int length = launchInfoArr.length;
            int i2 = 0;
            int i3 = 0;
            while (true) {
                if (i3 >= length) {
                    break;
                }
                LaunchInfo launchInfo = launchInfoArr[i3];
                if (Intrinsics.areEqual(launchInfo.getBindAppId(), schema.getAppId())) {
                    if (LJI(processType, schema, launchInfo, launchConfig)) {
                        launchInfo.bindSchema(launchConfig, schema);
                        return launchInfo;
                    }
                    launchInfo.forceRelease();
                } else {
                    i3++;
                }
            }
            int length2 = launchInfoArr2.length;
            while (true) {
                if (i2 >= length2) {
                    break;
                }
                LaunchInfo launchInfo2 = launchInfoArr2[i2];
                if (Intrinsics.areEqual(launchInfo2.getBindAppId(), schema.getAppId())) {
                    if (LJI(processType, schema, launchInfo2, launchConfig)) {
                        launchInfo2.bindSchema(launchConfig, schema);
                        return launchInfo2;
                    }
                    launchInfo2.forceRelease();
                } else {
                    i2++;
                }
            }
            LaunchInfo launchInfoLJ = LJ(launchInfoArr);
            launchInfoLJ.bindSchema(launchConfig, schema);
            BdpTask.Builder builder = new BdpTask.Builder();
            builder.group((GroupConfig) LJI.getValue());
            builder.runnable(new ALambdaS842S0100000_11(launchInfoArr, 22));
            builder.start();
            return launchInfoLJ;
        }
    }

    public static boolean LJI(ProcessType processType, SchemaInfo schemaInfo, LaunchInfo launchInfo, MiniAppLaunchConfig miniAppLaunchConfig) {
        boolean z;
        MiniAppLaunchConfig bindLaunchConfig;
        BdpStartUpParam startUpParam;
        BdpStartUpParam startUpParam2;
        BdpStartUpParam startUpParam3;
        BdpStartUpParam startUpParam4;
        SchemaInfo bindSchema = launchInfo.getBindSchema();
        if (bindSchema == null) {
            return false;
        }
        String strName = schemaInfo.getVersionType().name();
        String strName2 = bindSchema.getVersionType().name();
        String customField = schemaInfo.getCustomField("hot_restart_version");
        String customField2 = bindSchema.getCustomField("hot_restart_version");
        ProcessType processType2 = ProcessType.Host;
        if (processType == processType2) {
            z = true;
        } else {
            z = false;
        }
        if (schemaInfo.getBooleanCustomField("forceColdBoot")) {
            return false;
        }
        if ((z && launchInfo.getProcessType() != processType2) || strName2.length() == 0) {
            return false;
        }
        if (strName.length() > 0 && !Intrinsics.areEqual(strName, strName2)) {
            return false;
        }
        if (Intrinsics.areEqual(strName, "preview") && customField != null && customField.length() != 0 && Intrinsics.areEqual(customField, customField2)) {
            return true;
        }
        MiniAppLaunchConfig bindLaunchConfig2 = launchInfo.getBindLaunchConfig();
        if ((bindLaunchConfig2 != null && (startUpParam3 = bindLaunchConfig2.getStartUpParam()) != null && startUpParam3.getAppContainer() != null && ((startUpParam4 = miniAppLaunchConfig.getStartUpParam()) == null || startUpParam4.getAppContainer() == null)) || (((bindLaunchConfig = launchInfo.getBindLaunchConfig()) == null || (startUpParam2 = bindLaunchConfig.getStartUpParam()) == null || startUpParam2.getAppContainer() == null) && (startUpParam = miniAppLaunchConfig.getStartUpParam()) != null && startUpParam.getAppContainer() != null)) {
            return false;
        }
        if (!Intrinsics.areEqual(strName, "current") && !Intrinsics.areEqual(strName, "audit") && !Intrinsics.areEqual(strName, "latest")) {
            return false;
        }
        return true;
    }
}
