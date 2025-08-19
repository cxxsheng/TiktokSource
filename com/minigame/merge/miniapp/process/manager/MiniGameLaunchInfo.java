package com.minigame.merge.miniapp.process.manager;

import android.app.Activity;
import android.app.Service;
import android.os.Process;
import android.os.SystemClock;
import com.GlobalProxyLancet;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.bdpbase.core.BdpStartUpParam;
import com.bytedance.bdp.bdpbase.schema.SchemaInfo;
import com.bytedance.bdp.bdpbase.util.ProcessUtil;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.minigame.merge.app.miniapp.base.helper.StartUpModeHelper;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.minigame.merge.miniapp.process.manager.MiniGameLaunchInfo;
import com.minigame.merge.miniapp.process.manager.MiniGameLaunchInfoPool;
import com.minigame.merge.miniapphost.placeholder.MiniappService0;
import com.minigame.merge.miniapphost.placeholder.MiniappService1;
import com.minigame.merge.miniapphost.placeholder.MiniappService2;
import com.minigame.merge.miniapphost.placeholder.MiniappService3;
import com.minigame.merge.miniapphost.placeholder.MiniappService4;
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
import com.xiaomi.mipush.sdk.Constants;
import com.xiaomi.push.BuildConfig;
import java.io.File;
import java.io.FileFilter;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS536S0200000_11;
import kotlin.jvm.internal.ALambdaS842S0100000_11;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt__StringsJVMKt;

/* loaded from: classes4.dex */
public final class MiniGameLaunchInfo extends LaunchInfo {
    public static final Class<? extends Service>[] LJIIIZ = {MiniappService0.class, MiniappService1.class, MiniappService2.class, MiniappService3.class, MiniappService4.class};
    public final int LIZ;
    public final Class<? extends Activity> LIZIZ;
    public final Class<? extends Activity> LIZJ;
    public final Class<? extends Activity> LIZLLL;
    public final Class<? extends Activity> LJ;
    public final Class<? extends Activity> LJFF;
    public final Class<? extends Activity> LJI;
    public final String LJII;
    public final Lazy LJIIIIZZ;

    @Override // com.tt.miniapp.process.manager.base.LaunchInfo
    public final int getIndex() {
        return this.LIZ;
    }

    @Override // com.tt.miniapp.process.manager.base.LaunchInfo
    public final ProcessType getProcessType() {
        return ProcessType.MiniGame;
    }

    @Override // com.tt.miniapp.process.manager.base.LaunchInfo
    public final ProcessMonitor getProcessMonitor() {
        return LIZ();
    }

    @Override // com.tt.miniapp.process.manager.base.LaunchInfo
    public final Class<? extends Service> getServiceClass() {
        return LJIIIZ[this.LIZ];
    }

    public final ProcessMonitor LIZ() {
        return (ProcessMonitor) this.LJIIIIZZ.getValue();
    }

    @Override // com.tt.miniapp.process.manager.base.LaunchInfo
    public final void checkAndReleaseCache() {
        MiniGameLaunchInfoPool.LIZIZ(new Runnable() { // from class: X.0Iv9
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                if (this.a.getCurFileInfoStatus() == null) {
                    this.a.setMLaunchConfig(null);
                    this.a.setMSchema(null);
                }
            }
        }, this.LIZ, "checkAndReleaseCache");
    }

    @Override // com.tt.miniapp.process.manager.base.LaunchInfo
    public final LaunchStatus curStatus() {
        LaunchStatus launchStatus;
        LaunchBindInfo curBindInfo = getCurBindInfo();
        if (curBindInfo == null || (launchStatus = curBindInfo.status) == null) {
            return LaunchStatus.Idle.INSTANCE;
        }
        return launchStatus;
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
    public final long getLastActiveTime() {
        LaunchBindInfo curBindInfo = getCurBindInfo();
        if (curBindInfo != null) {
            return curBindInfo.activeRt;
        }
        return 0L;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.tt.miniapp.process.manager.base.LaunchInfo
    public final LaunchBindInfo getCurBindInfo() {
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        MiniGameLaunchInfoPool.LIZIZ(new Runnable() { // from class: X.0Iul
            public CallbackRunnable _d_p;

            /* JADX WARN: Type inference failed for: r3v0, types: [T, com.tt.miniapp.process.manager.base.LaunchBindInfo] */
            @Override // java.lang.Runnable
            public final void run() throws Exception {
                Class<? extends Activity> cls;
                FileNameInfo curFileInfoStatus = this.a.getCurFileInfoStatus();
                if (curFileInfoStatus == null) {
                    return;
                }
                Ref.ObjectRef<LaunchBindInfo> objectRef2 = objectRef;
                MiniGameLaunchInfo miniGameLaunchInfo = this.a;
                String str = curFileInfoStatus.appId;
                LaunchStatus launchStatus = curFileInfoStatus.status;
                boolean z = curFileInfoStatus.isForeground;
                long j = curFileInfoStatus.versionCode;
                long j2 = curFileInfoStatus.activeRt;
                Integer num = curFileInfoStatus.processId;
                Integer num2 = curFileInfoStatus.activityId;
                if (num2 != null) {
                    int iIntValue = num2.intValue();
                    switch (iIntValue) {
                        case 1:
                            cls = miniGameLaunchInfo.LIZIZ;
                            break;
                        case 2:
                            cls = miniGameLaunchInfo.LIZJ;
                            break;
                        case 3:
                            cls = miniGameLaunchInfo.LIZLLL;
                            break;
                        case 4:
                            cls = miniGameLaunchInfo.LJI;
                            break;
                        case 5:
                            cls = miniGameLaunchInfo.LJFF;
                            break;
                        case 6:
                            cls = miniGameLaunchInfo.LJ;
                            break;
                        default:
                            miniGameLaunchInfo.getClass();
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("launchInfo:");
                            sb.append(miniGameLaunchInfo.LIZ);
                            sb.append(" bind not exist ActivityId:");
                            sb.append(iIntValue);
                            throw new Exception(StringBuilderCache.release(sb));
                    }
                } else {
                    cls = null;
                }
                objectRef2.element = new LaunchBindInfo(miniGameLaunchInfo, str, launchStatus, z, j, j2, num, cls, curFileInfoStatus.uniqueId);
            }
        }, this.LIZ, "getCurBindInfo");
        return (LaunchBindInfo) objectRef.element;
    }

    @Override // com.tt.miniapp.process.manager.base.LaunchInfo
    public final String getLastBindAppId() {
        String name;
        File localInfoFile = getLocalInfoFile();
        if (localInfoFile == null || (name = localInfoFile.getName()) == null) {
            return null;
        }
        FileNameInfo fileName = FileNameInfo.Companion.toFileName(name);
        if (fileName == null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(localInfoFile);
            return null;
        }
        return fileName.appId;
    }

    @Override // com.tt.miniapp.process.manager.base.LaunchInfo
    public final void release() {
        synchronized (this) {
            setMLaunchConfig(null);
            setMSchema(null);
            MiniGameLaunchInfoPool.LIZIZ(new Runnable() { // from class: X.0Iv5
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    File localInfoFile = this.a.getLocalInfoFile();
                    if (localInfoFile != null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(localInfoFile);
                    }
                    String str = this.a.LJII;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("release:");
                    sb.append(this.a.LIZ);
                    BdpLogger.i(str, StringBuilderCache.release(sb));
                }
            }, this.LIZ, BuildConfig.BUILD_TYPE);
        }
    }

    @Override // com.tt.miniapp.process.manager.base.LaunchInfo
    public final void releaseContextAndRestStatus() {
        final Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        MiniGameLaunchInfoPool.LIZIZ(new Runnable() { // from class: X.0Iv2
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                FileNameInfo curFileInfoStatus = this.a.getCurFileInfoStatus();
                if (curFileInfoStatus == null) {
                    return;
                }
                FileNameInfo fileNameInfoCreate = FileNameInfo.Companion.create(curFileInfoStatus.indexId, curFileInfoStatus.mainId, curFileInfoStatus.appId, LaunchStatus.Idle.INSTANCE, false, 0L, SystemClock.elapsedRealtime(), curFileInfoStatus.processId, curFileInfoStatus.activityId, null);
                booleanRef.element = this.a.updateFileInfo(fileNameInfoCreate);
            }
        }, this.LIZ, "releaseContextAndRestStatus");
        String str = this.LJII;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("releaseContextAndRestStatus result=");
        sb.append(booleanRef.element);
        BdpLogger.i(str, StringBuilderCache.release(sb));
    }

    @Override // com.tt.miniapp.process.manager.base.LaunchInfo
    public final void forceRelease() {
        int pidFromProcessName;
        LaunchBindInfo curBindInfo = getCurBindInfo();
        if (curBindInfo == null) {
            return;
        }
        Integer num = curBindInfo.pid;
        if (num != null) {
            pidFromProcessName = num.intValue();
        } else {
            pidFromProcessName = ProcessUtil.getPidFromProcessName(ProcessManager.getApplication(), LIZ().processName);
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ProcessLancet_killProcess(pidFromProcessName);
        Class<? extends Activity> cls = curBindInfo.bindActivityClass;
        if (cls != null) {
            ProcessUtil.finishAppTaskForProcess(ProcessManager.getApplication(), cls);
        }
        release();
        String str = this.LJII;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("forceRelease:");
        sb.append(this.LIZ);
        BdpLogger.i(str, StringBuilderCache.release(sb));
    }

    /* JADX WARN: Code restructure failed: missing block: B:23:0x004c, code lost:
    
        if (com.bytedance.bdp.bdpbase.util.ProcessUtil.checkProcessExist(com.bytedance.bdp.appbase.BdpBaseApp.getApplication(), r0.intValue()) == true) goto L24;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.tt.miniapp.process.manager.base.FileNameInfo getCurFileInfoStatus() {
        /*
            r6 = this;
            java.io.File r5 = r6.getLocalInfoFile()
            r4 = 0
            if (r5 != 0) goto L8
            return r4
        L8:
            java.lang.String r1 = r5.getName()
            if (r1 != 0) goto Lf
            return r4
        Lf:
            com.tt.miniapp.process.manager.base.FileNameInfo$Companion r0 = com.tt.miniapp.process.manager.base.FileNameInfo.Companion
            com.tt.miniapp.process.manager.base.FileNameInfo r3 = r0.toFileName(r1)
            if (r3 == 0) goto L69
            int r1 = r3.indexId
            if (r1 < 0) goto L69
            int r0 = com.minigame.merge.miniapp.process.manager.MiniGameLaunchInfoPool.LJIIL()
            if (r1 > r0) goto L69
            android.app.Application r0 = com.bytedance.bdp.appbase.BdpBaseApp.getApplication()
            boolean r0 = com.bytedance.bdp.bdpbase.util.ProcessUtil.isMainProcess(r0)
            r2 = 1
            if (r0 == 0) goto L4f
            int r1 = com.minigame.merge.miniapp.process.manager.MiniGameLaunchInfoPool.LIZIZ
            int r0 = r3.mainId
            if (r1 != r0) goto L3c
            com.tt.miniapp.process.manager.base.LaunchStatus r1 = r3.status
            com.tt.miniapp.process.manager.base.LaunchStatus$Env r0 = com.tt.miniapp.process.manager.base.LaunchStatus.Env.INSTANCE
            int r0 = r1.compareTo(r0)
            if (r0 < 0) goto L4e
        L3c:
            java.lang.Integer r0 = r3.processId
            if (r0 == 0) goto L65
            int r1 = r0.intValue()
            android.app.Application r0 = com.bytedance.bdp.appbase.BdpBaseApp.getApplication()
            boolean r0 = com.bytedance.bdp.bdpbase.util.ProcessUtil.checkProcessExist(r0, r1)
            if (r0 != r2) goto L65
        L4e:
            return r3
        L4f:
            java.lang.Integer r0 = r3.processId
            if (r0 == 0) goto L4e
            int r1 = r0.intValue()
            android.app.Application r0 = com.bytedance.bdp.appbase.BdpBaseApp.getApplication()
            boolean r0 = com.bytedance.bdp.bdpbase.util.ProcessUtil.checkProcessExist(r0, r1)
            if (r0 != 0) goto L4e
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(r5)
            return r4
        L65:
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(r5)
            return r4
        L69:
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(r5)
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.minigame.merge.miniapp.process.manager.MiniGameLaunchInfo.getCurFileInfoStatus():com.tt.miniapp.process.manager.base.FileNameInfo");
    }

    @Override // com.tt.miniapp.process.manager.base.LaunchInfo
    public final LaunchActivityInfo getLaunchActivity() {
        if (StartUpModeHelper.INSTANCE.getStartUpLaunchMode(getMSchema()) == SchemaInfo.LaunchMode.HOST_STACK) {
            MiniAppLaunchConfig mLaunchConfig = getMLaunchConfig();
            if (mLaunchConfig != null && mLaunchConfig.isLaunchWithFloatStyle()) {
                return new LaunchActivityInfo(true, this.LJI);
            }
            MiniAppLaunchConfig mLaunchConfig2 = getMLaunchConfig();
            if (mLaunchConfig2 != null && mLaunchConfig2.isLaunchWithLandscapeStyle()) {
                return new LaunchActivityInfo(true, this.LJFF);
            }
            MiniAppLaunchConfig mLaunchConfig3 = getMLaunchConfig();
            if (mLaunchConfig3 != null && mLaunchConfig3.isLaunchWithDirectTransparentStyle()) {
                return new LaunchActivityInfo(true, this.LJ);
            }
            return new LaunchActivityInfo(true, this.LIZLLL);
        }
        MiniAppLaunchConfig mLaunchConfig4 = getMLaunchConfig();
        if (mLaunchConfig4 != null && mLaunchConfig4.isLaunchWithFloatStyle()) {
            return new LaunchActivityInfo(false, this.LIZJ);
        }
        return new LaunchActivityInfo(false, this.LIZIZ);
    }

    public final File getLocalInfoFile() {
        File[] fileArrListFiles = MiniGameLaunchInfoPool.LJII().listFiles(new FileFilter() { // from class: X.0Itw
            @Override // java.io.FileFilter
            public final boolean accept(File file) {
                if (!file.isFile()) {
                    return false;
                }
                String name = file.getName();
                Intrinsics.checkNotNullExpressionValue(name, "file.name");
                StringBuilder sb = StringBuilderCache.get();
                sb.append(this.LIZ.LIZ);
                sb.append('_');
                if (!StringsKt__StringsJVMKt.startsWith$default(name, StringBuilderCache.release(sb), false, 2, null)) {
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
                sb2.append("getInfoFile file list is ");
                sb2.append(fileArrListFiles.length);
                sb2.append(':');
                sb2.append((Object) sb);
                BdpLogger.e("ProcessManager", StringBuilderCache.release(sb2));
            }
            if (fileArrListFiles.length != 0) {
                return fileArrListFiles[0];
            }
            return null;
        }
        return null;
    }

    @Override // com.tt.miniapp.process.manager.base.LaunchInfo
    public final void forceReleaseAndKillBindProcess() {
        int pidFromProcessName;
        LaunchBindInfo curBindInfo = getCurBindInfo();
        if (curBindInfo == null) {
            int pidFromProcessName2 = ProcessUtil.getPidFromProcessName(ProcessManager.getApplication(), LIZ().processName);
            if (pidFromProcessName2 != 0) {
                String str = this.LJII;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("minigame process with no bindInfo, name=");
                sb.append(LIZ().processName);
                sb.append(", id=");
                sb.append(pidFromProcessName2);
                BdpLogger.i(str, StringBuilderCache.release(sb));
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ProcessLancet_killProcess(pidFromProcessName2);
                LIZ().setForceNoRebind(true);
                return;
            }
            return;
        }
        Integer num = curBindInfo.pid;
        if (num != null) {
            pidFromProcessName = num.intValue();
        } else {
            pidFromProcessName = ProcessUtil.getPidFromProcessName(ProcessManager.getApplication(), LIZ().processName);
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ProcessLancet_killProcess(pidFromProcessName);
        LIZ().setForceNoRebind(true);
        Class<? extends Activity> cls = curBindInfo.bindActivityClass;
        if (cls != null) {
            ProcessUtil.finishAppTaskForProcess(ProcessManager.getApplication(), cls);
        }
        release();
        String str2 = this.LJII;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("forceReleaseAndKill:");
        sb2.append(this.LIZ);
        BdpLogger.i(str2, StringBuilderCache.release(sb2));
    }

    @Override // com.tt.miniapp.process.manager.base.LaunchInfo
    public final boolean bindActivity(final Class<? extends Activity> cls) {
        final Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        MiniGameLaunchInfoPool.LIZIZ(new Runnable() { // from class: X.0Iuk
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() throws Exception {
                int iMyPid;
                Integer numValueOf;
                int i;
                FileNameInfo curFileInfoStatus = this.a.getCurFileInfoStatus();
                if (curFileInfoStatus == null) {
                    return;
                }
                LaunchStatus launchStatus = curFileInfoStatus.status;
                LaunchStatus launchStatus2 = LaunchStatus.Env.INSTANCE;
                if (launchStatus.compareTo(launchStatus2) >= 0) {
                    launchStatus2 = curFileInfoStatus.status;
                }
                Integer num = curFileInfoStatus.processId;
                if (num != null) {
                    iMyPid = num.intValue();
                } else {
                    iMyPid = Process.myPid();
                }
                Class<? extends Activity> cls2 = cls;
                if (cls2 != null) {
                    MiniGameLaunchInfo miniGameLaunchInfo = this.a;
                    if (Intrinsics.areEqual(cls2, miniGameLaunchInfo.LIZIZ)) {
                        i = 1;
                    } else if (Intrinsics.areEqual(cls2, miniGameLaunchInfo.LIZJ)) {
                        i = 2;
                    } else if (Intrinsics.areEqual(cls2, miniGameLaunchInfo.LIZLLL)) {
                        i = 3;
                    } else if (Intrinsics.areEqual(cls2, miniGameLaunchInfo.LJI)) {
                        i = 4;
                    } else if (Intrinsics.areEqual(cls2, miniGameLaunchInfo.LJFF)) {
                        i = 5;
                    } else if (Intrinsics.areEqual(cls2, miniGameLaunchInfo.LJ)) {
                        i = 6;
                    } else {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("launchInfo:");
                        sb.append(miniGameLaunchInfo.LIZ);
                        sb.append(" bind not exist Activity:");
                        sb.append(cls2);
                        throw new Exception(StringBuilderCache.release(sb));
                    }
                    numValueOf = Integer.valueOf(i);
                } else {
                    numValueOf = null;
                }
                FileNameInfo fileNameInfoCreate = FileNameInfo.Companion.create(curFileInfoStatus.indexId, curFileInfoStatus.mainId, curFileInfoStatus.appId, launchStatus2, curFileInfoStatus.isForeground, curFileInfoStatus.versionCode, curFileInfoStatus.activeRt, Integer.valueOf(iMyPid), numValueOf, curFileInfoStatus.uniqueId);
                booleanRef.element = this.a.updateFileInfo(fileNameInfoCreate);
            }
        }, this.LIZ, "bindActivity");
        return booleanRef.element;
    }

    @Override // com.tt.miniapp.process.manager.base.LaunchInfo
    public final boolean bindContext(final String uniqueId) {
        Intrinsics.checkNotNullParameter(uniqueId, "uniqueId");
        final Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        MiniGameLaunchInfoPool.LIZIZ(new Runnable() { // from class: X.0Iur
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                int iMyPid;
                FileNameInfo curFileInfoStatus = this.a.getCurFileInfoStatus();
                if (curFileInfoStatus == null || curFileInfoStatus.uniqueId != null) {
                    return;
                }
                LaunchStatus launchStatus = curFileInfoStatus.status;
                LaunchStatus launchStatus2 = LaunchStatus.Env.INSTANCE;
                if (launchStatus.compareTo(launchStatus2) >= 0) {
                    launchStatus2 = curFileInfoStatus.status;
                }
                Integer num = curFileInfoStatus.processId;
                if (num != null) {
                    iMyPid = num.intValue();
                } else {
                    iMyPid = Process.myPid();
                }
                FileNameInfo fileNameInfoCreate = FileNameInfo.Companion.create(curFileInfoStatus.indexId, curFileInfoStatus.mainId, curFileInfoStatus.appId, launchStatus2, curFileInfoStatus.isForeground, curFileInfoStatus.versionCode, curFileInfoStatus.activeRt, Integer.valueOf(iMyPid), curFileInfoStatus.activityId, uniqueId);
                booleanRef.element = this.a.updateFileInfo(fileNameInfoCreate);
            }
        }, this.LIZ, "bindContext");
        return booleanRef.element;
    }

    @Override // com.tt.miniapp.process.manager.base.LaunchInfo
    public final boolean envReady(final long j) {
        final Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        MiniGameLaunchInfoPool.LIZIZ(new Runnable() { // from class: X.0Iuw
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                FileNameInfo curFileInfoStatus = this.a.getCurFileInfoStatus();
                if (curFileInfoStatus == null) {
                    return;
                }
                LaunchStatus launchStatus = curFileInfoStatus.status;
                LaunchStatus.Ready ready = LaunchStatus.Ready.INSTANCE;
                if (launchStatus.compareTo(ready) >= 0) {
                    return;
                }
                FileNameInfo fileNameInfoCreate = FileNameInfo.Companion.create(curFileInfoStatus.indexId, curFileInfoStatus.mainId, curFileInfoStatus.appId, ready, curFileInfoStatus.isForeground, j, curFileInfoStatus.activeRt, curFileInfoStatus.processId, curFileInfoStatus.activityId, curFileInfoStatus.uniqueId);
                booleanRef.element = this.a.updateFileInfo(fileNameInfoCreate);
            }
        }, this.LIZ, "envReady");
        return booleanRef.element;
    }

    @Override // com.tt.miniapp.process.manager.base.LaunchInfo
    public final boolean setForeBackground(final boolean z) {
        final Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        MiniGameLaunchInfoPool.LIZIZ(new Runnable() { // from class: X.0Iux
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                boolean z2;
                long jElapsedRealtime;
                FileNameInfo curFileInfoStatus = this.a.getCurFileInfoStatus();
                if (curFileInfoStatus == null || (z2 = z) == curFileInfoStatus.isForeground) {
                    return;
                }
                FileNameInfo.Companion companion = FileNameInfo.Companion;
                int i = curFileInfoStatus.indexId;
                int i2 = curFileInfoStatus.mainId;
                String str = curFileInfoStatus.appId;
                LaunchStatus launchStatus = curFileInfoStatus.status;
                long j = curFileInfoStatus.versionCode;
                if (z2) {
                    jElapsedRealtime = SystemClock.elapsedRealtime();
                } else {
                    jElapsedRealtime = curFileInfoStatus.activeRt;
                }
                booleanRef.element = this.a.updateFileInfo(companion.create(i, i2, str, launchStatus, z2, j, jElapsedRealtime, curFileInfoStatus.processId, curFileInfoStatus.activityId, curFileInfoStatus.uniqueId));
            }
        }, this.LIZ, "setForeBackground");
        return booleanRef.element;
    }

    public final boolean updateFileInfo(FileNameInfo fileNameInfo) {
        String name;
        File localInfoFile = getLocalInfoFile();
        File file = new File(MiniGameLaunchInfoPool.LJII(), fileNameInfo.toFileName());
        try {
            Object[] objArr = new Object[1];
            StringBuilder sb = StringBuilderCache.get();
            sb.append("updateFileInfo localFile:");
            if (localInfoFile == null) {
                name = null;
            } else {
                name = localInfoFile.getName();
            }
            sb.append(name);
            sb.append(" targetFile:");
            sb.append(file.getName());
            objArr[0] = StringBuilderCache.release(sb);
            BdpLogger.i("ProcessManager", objArr);
            if (localInfoFile != null) {
                return localInfoFile.renameTo(file);
            }
            return file.createNewFile();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.mi.me.m.pro3.man.min85", "ufii", "java/lang/Exception", ProfileManager.VERSION);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("updateFileInfo rename error! targetFile:");
            sb2.append(file.getName());
            BdpLogger.e("ProcessManager", StringBuilderCache.release(sb2));
            return false;
        }
    }

    @Override // com.tt.miniapp.process.manager.base.LaunchInfo
    public final void bindSchema(MiniAppLaunchConfig launchConfig, final SchemaInfo schema) {
        Intrinsics.checkNotNullParameter(launchConfig, "launchConfig");
        Intrinsics.checkNotNullParameter(schema, "schema");
        synchronized (this) {
            String bindAppId = getBindAppId();
            if (bindAppId != null && !Intrinsics.areEqual(bindAppId, schema.getAppId())) {
                throw new Exception("can not reBind");
            }
            final long jElapsedRealtime = SystemClock.elapsedRealtime();
            setMSchema(schema);
            setMLaunchConfig(launchConfig);
            LIZ().setGetLastBindAppId(new ALambdaS536S0200000_11(this, schema, 93));
            MiniGameLaunchInfoPool.LIZIZ(new Runnable() { // from class: X.0Iuo
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    if (this.a.getCurFileInfoStatus() == null) {
                        boolean zUpdateFileInfo = this.a.updateFileInfo(FileNameInfo.Companion.create(this.a.LIZ, MiniGameLaunchInfoPool.LIZIZ, schema.getAppId(), LaunchStatus.Bind.INSTANCE, false, 0L, jElapsedRealtime, null, null, null));
                        String str = this.a.LJII;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("bindSchema:");
                        sb.append(this.a.LIZ);
                        sb.append(" appId:");
                        sb.append(schema.getAppId());
                        sb.append(" result:");
                        sb.append(zUpdateFileInfo);
                        BdpLogger.i(str, StringBuilderCache.release(sb));
                    }
                }
            }, this.LIZ, "bindSchema");
        }
    }

    @Override // com.tt.miniapp.process.manager.base.LaunchInfo
    public final void updateRestartLaunchConfig(final String routeId, final long j, final long j2) {
        Intrinsics.checkNotNullParameter(routeId, "routeId");
        SchemaInfo mSchema = getMSchema();
        if (mSchema == null) {
            return;
        }
        SchemaInfo.Builder builder = new SchemaInfo.Builder(mSchema);
        builder.customField("bdp_launch_type", "restart");
        final SchemaInfo schemaInfoBuild = builder.build();
        if (schemaInfoBuild == null) {
            return;
        }
        synchronized (this) {
            MiniGameLaunchInfoPool.LIZIZ(new Runnable() { // from class: X.0Itp
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    MiniAppLaunchConfig mLaunchConfig = this.a.getMLaunchConfig();
                    if (mLaunchConfig != null) {
                        SchemaInfo schemaInfo = schemaInfoBuild;
                        String str = routeId;
                        long j3 = j;
                        long j4 = j2;
                        mLaunchConfig.setSchemaInfo(schemaInfo);
                        BdpStartUpParam startUpParam = mLaunchConfig.getStartUpParam();
                        if (startUpParam != null) {
                            startUpParam.setRouteId(str);
                            startUpParam.setStartTime(j3, j4);
                            startUpParam.setStartActivityTime(j3, j4);
                        }
                    }
                    this.a.setMSchema(schemaInfoBuild);
                }
            }, this.LIZ, "updateRestartLaunchConfig");
        }
    }

    public MiniGameLaunchInfo(int i, Class<? extends Activity> activity, Class<? extends Activity> floatActivity, Class<? extends Activity> stackActivity, Class<? extends Activity> transparentStackActivity, Class<? extends Activity> landscapeStackActivity, Class<? extends Activity> floatStackActivity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(floatActivity, "floatActivity");
        Intrinsics.checkNotNullParameter(stackActivity, "stackActivity");
        Intrinsics.checkNotNullParameter(transparentStackActivity, "transparentStackActivity");
        Intrinsics.checkNotNullParameter(landscapeStackActivity, "landscapeStackActivity");
        Intrinsics.checkNotNullParameter(floatStackActivity, "floatStackActivity");
        this.LIZ = i;
        this.LIZIZ = activity;
        this.LIZJ = floatActivity;
        this.LIZLLL = stackActivity;
        this.LJ = transparentStackActivity;
        this.LJFF = landscapeStackActivity;
        this.LJI = floatStackActivity;
        this.LJII = "MiniGameLaunchInfo";
        this.LJIIIIZZ = LazyKt__LazyJVMKt.lazy(new ALambdaS842S0100000_11(this, 447));
    }
}
