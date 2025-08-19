package com.tt.miniapp.process.manager;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.content.Intent;
import android.os.FileObserver;
import com.GlobalProxyLancet;
import com.bytedance.android.live.broadcast.api.model.RoomCreateInfo;
import com.bytedance.bdp.app.miniapp.pkg.app.MiniAppFileManager;
import com.bytedance.bdp.appbase.BdpBaseApp;
import com.bytedance.bdp.appbase.base.bdptask.BdpTask;
import com.bytedance.bdp.appbase.base.bdptask.GroupConfig;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.debug.DebugUtil;
import com.bytedance.bdp.bdpbase.core.preload.ExtraParams;
import com.bytedance.bdp.bdpbase.event.PreloadEntryType;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.bdpbase.schema.SchemaInfo;
import com.bytedance.bdp.bdpbase.util.ProcessUtil;
import com.bytedance.bdp.serviceapi.hostimpl.developmode.BdpDevelopModeService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.tt.miniapp.debug.DebugSettingHelper;
import com.tt.miniapp.launch.MiniAppLaunchConfig;
import com.tt.miniapp.memory.ResidentMemoryManager;
import com.tt.miniapp.process.bridge.InnerMiniAppProcessBridge;
import com.tt.miniapp.process.manager.base.FileNameInfo;
import com.tt.miniapp.process.manager.base.LaunchBindInfo;
import com.tt.miniapp.process.manager.base.LaunchInfo;
import com.tt.miniapp.process.manager.base.ProcessCreateInfo;
import com.tt.miniapp.process.manager.base.ProcessManager;
import com.tt.miniapp.process.manager.base.ProcessMonitor;
import com.tt.miniapp.process.manager.base.ProcessType;
import com.tt.miniapp.stoploss.StopLossService;
import com.tt.miniapphost.placeholder.MiniAppChildProcessMultiInsActivity0;
import com.tt.miniapphost.placeholder.MiniAppChildProcessMultiInsActivity1;
import com.tt.miniapphost.placeholder.MiniAppChildProcessMultiInsActivity2;
import com.tt.miniapphost.placeholder.MiniAppChildProcessMultiInsActivity3;
import com.tt.miniapphost.placeholder.MiniAppChildProcessMultiInsInHostStackActivity0;
import com.tt.miniapphost.placeholder.MiniAppChildProcessMultiInsInHostStackActivity1;
import com.tt.miniapphost.placeholder.MiniAppChildProcessMultiInsInHostStackActivity2;
import com.tt.miniapphost.placeholder.MiniAppChildProcessMultiInsInHostStackActivity3;
import com.tt.miniapphost.placeholder.MiniAppChildProcessMultiInsTransInHostStackActivity0;
import com.tt.miniapphost.placeholder.MiniAppChildProcessMultiInsTransInHostStackActivity1;
import com.tt.miniapphost.placeholder.MiniAppChildProcessMultiInsTransInHostStackActivity2;
import com.tt.miniapphost.placeholder.MiniAppChildProcessMultiInsTransInHostStackActivity3;
import com.tt.miniapphost.placeholder.MiniAppChildProcessMultiInsTranslucentActivity0;
import com.tt.miniapphost.placeholder.MiniAppChildProcessMultiInsTranslucentActivity1;
import com.tt.miniapphost.placeholder.MiniAppChildProcessMultiInsTranslucentActivity2;
import com.tt.miniapphost.placeholder.MiniAppChildProcessMultiInsTranslucentActivity3;
import com.tt.miniapphost.placeholder.MiniAppHostActivity0;
import com.tt.miniapphost.placeholder.MiniAppHostActivity1;
import com.tt.miniapphost.placeholder.MiniAppHostActivity2;
import com.tt.miniapphost.placeholder.MiniAppHostActivity3;
import com.tt.miniapphost.placeholder.MiniAppHostFloatStyleActivity0;
import com.tt.miniapphost.placeholder.MiniAppHostFloatStyleActivity1;
import com.tt.miniapphost.placeholder.MiniAppHostFloatStyleActivity2;
import com.tt.miniapphost.placeholder.MiniAppHostFloatStyleActivity3;
import com.tt.miniapphost.placeholder.MiniAppHostStackActivity0;
import com.tt.miniapphost.placeholder.MiniAppHostStackActivity1;
import com.tt.miniapphost.placeholder.MiniAppHostStackActivity2;
import com.tt.miniapphost.placeholder.MiniAppHostStackActivity3;
import com.xiaomi.mipush.sdk.Constants;
import java.io.File;
import java.io.FileFilter;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__MutableCollectionsJVMKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS307S0000000_11;
import kotlin.jvm.internal.ALambdaS842S0100000_11;
import kotlin.jvm.internal.ALambdaS890S0100000_6;
import kotlin.jvm.internal.ALambdaS93S1200000_11;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt__StringsJVMKt;

/* loaded from: classes4.dex */
public final class MiniAppLaunchInfoPool {
    public static final int MAIN_ID;
    public static final Lazy appXBaseDir$delegate;
    public static final Lazy appXProcessMonitor$delegate;
    public static final Lazy launchInfoSize$delegate;
    public static final Object mAppXFileLock;
    public static FileObserver mFileObserver;
    public static final Lazy mSingleTaskGroup$delegate;
    public static final MiniAppXLaunchInfo[] miniAppAppXLaunchInfo;
    public static final MiniAppHostLaunchInfo[] miniAppHostLaunchInfo;
    public static final MiniAppLaunchInfoPool INSTANCE = new MiniAppLaunchInfoPool();
    public static final String TAG = "MiniAppLaunchInfoPool";
    public static final Object mLock = new Object();

    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[ProcessType.values().length];
            try {
                iArr[ProcessType.Host.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
                CatcherTrace.reportThrowable(e, "c.tt.m.pro3.man.MiniAppLaunchInfoPool$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                iArr[ProcessType.MiniAppX.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
                CatcherTrace.reportThrowable(e2, "c.tt.m.pro3.man.MiniAppLaunchInfoPool$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    @JvmStatic
    public static /* synthetic */ void getAppXBaseDir$annotations() {
    }

    @JvmStatic
    public static /* synthetic */ void getAppXProcessMonitor$annotations() {
    }

    @JvmStatic
    public static /* synthetic */ void getLaunchInfoSize$annotations() {
    }

    @JvmStatic
    public static /* synthetic */ void getMAIN_ID$annotations() {
    }

    @JvmStatic
    public static /* synthetic */ void getMAppXFileLock$annotations() {
    }

    @JvmStatic
    public static /* synthetic */ void getMFileObserver$annotations() {
    }

    @JvmStatic
    public static /* synthetic */ void getMLock$annotations() {
    }

    @JvmStatic
    public static /* synthetic */ void getMSingleTaskGroup$annotations() {
    }

    @JvmStatic
    public static /* synthetic */ void getMiniAppAppXLaunchInfo$annotations() {
    }

    @JvmStatic
    public static /* synthetic */ void getMiniAppHostLaunchInfo$annotations() {
    }

    public static final int getMAIN_ID() {
        return MAIN_ID;
    }

    public static final MiniAppXLaunchInfo[] getMiniAppAppXLaunchInfo() {
        return miniAppAppXLaunchInfo;
    }

    public static final File getAppXBaseDir() {
        return (File) appXBaseDir$delegate.getValue();
    }

    public static final ProcessMonitor getAppXProcessMonitor() {
        return (ProcessMonitor) appXProcessMonitor$delegate.getValue();
    }

    public static final int getLaunchInfoSize() {
        return ((Number) launchInfoSize$delegate.getValue()).intValue();
    }

    public static final GroupConfig getMSingleTaskGroup() {
        return (GroupConfig) mSingleTaskGroup$delegate.getValue();
    }

    @JvmStatic
    public static final ProcessCreateInfo getProcessCreateInfo() {
        File processCreateInfoFile = INSTANCE.getProcessCreateInfoFile();
        if (processCreateInfoFile == null) {
            return null;
        }
        ProcessCreateInfo.Companion companion = ProcessCreateInfo.Companion;
        String name = processCreateInfoFile.getName();
        Intrinsics.checkNotNullExpressionValue(name, "file.name");
        return companion.toFileName(name);
    }

    @JvmStatic
    public static final void createAppXFileObserver() {
        if (!ProcessUtil.isMainProcess(BdpBaseApp.getApplication()) || mFileObserver != null) {
            return;
        }
        FileObserver fileObserver = new FileObserver(getAppXBaseDir().getAbsolutePath()) { // from class: com.tt.miniapp.process.manager.MiniAppLaunchInfoPool.createAppXFileObserver.2
            @Override // android.os.FileObserver
            public void onEvent(int i, String str) {
                FileNameInfo fileName;
                int i2;
                if (str != null && (fileName = FileNameInfo.Companion.toFileName(str)) != null && (i2 = fileName.indexId) >= 0 && i2 < MiniAppLaunchInfoPool.getMiniAppAppXLaunchInfo().length) {
                    MiniAppLaunchInfoPool.getMiniAppAppXLaunchInfo()[fileName.indexId].checkAndReleaseCache();
                    BdpLogger.i(MiniAppLaunchInfoPool.TAG, "mFileObserver event:", Integer.valueOf(i), "path:", str);
                }
            }
        };
        fileObserver.startWatching();
        mFileObserver = fileObserver;
    }

    @JvmStatic
    public static final void finishAllApp() {
        synchronized (mLock) {
            for (MiniAppHostLaunchInfo miniAppHostLaunchInfo2 : miniAppHostLaunchInfo) {
                miniAppHostLaunchInfo2.forceRelease();
            }
            for (MiniAppXLaunchInfo miniAppXLaunchInfo : miniAppAppXLaunchInfo) {
                miniAppXLaunchInfo.forceRelease();
            }
        }
        BdpLogger.i(TAG, "finishAllApp");
    }

    private final File getProcessCreateInfoFile() {
        File[] fileArrListFiles = getAppXBaseDir().listFiles(new FileFilter() { // from class: com.tt.miniapp.process.manager.MiniAppLaunchInfoPool$getProcessCreateInfoFile$infoFileArray$1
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
                String str = TAG;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("getProcessCreateInfoFile file list is ");
                sb2.append(fileArrListFiles.length);
                sb2.append(':');
                sb2.append((Object) sb);
                BdpLogger.e(str, StringBuilderCache.release(sb2));
            }
            if (fileArrListFiles.length != 0) {
                return fileArrListFiles[0];
            }
            return null;
        }
        return null;
    }

    static {
        int iNanoTime;
        if (ProcessUtil.isMainProcess(BdpBaseApp.getApplication())) {
            iNanoTime = (int) (System.nanoTime() % 100000);
        } else {
            iNanoTime = 0;
        }
        MAIN_ID = iNanoTime;
        appXBaseDir$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS307S0000000_11.get$arr$(588));
        mAppXFileLock = new Object();
        mSingleTaskGroup$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS307S0000000_11.get$arr$(592));
        miniAppHostLaunchInfo = new MiniAppHostLaunchInfo[]{new MiniAppHostLaunchInfo(0, MiniAppHostActivity0.class, MiniAppHostStackActivity0.class, MiniAppHostFloatStyleActivity0.class), new MiniAppHostLaunchInfo(1, MiniAppHostActivity1.class, MiniAppHostStackActivity1.class, MiniAppHostFloatStyleActivity1.class), new MiniAppHostLaunchInfo(2, MiniAppHostActivity2.class, MiniAppHostStackActivity2.class, MiniAppHostFloatStyleActivity2.class), new MiniAppHostLaunchInfo(3, MiniAppHostActivity3.class, MiniAppHostStackActivity3.class, MiniAppHostFloatStyleActivity3.class)};
        miniAppAppXLaunchInfo = new MiniAppXLaunchInfo[]{new MiniAppXLaunchInfo(0, MiniAppChildProcessMultiInsActivity0.class, MiniAppChildProcessMultiInsTranslucentActivity0.class, MiniAppChildProcessMultiInsInHostStackActivity0.class, MiniAppChildProcessMultiInsTransInHostStackActivity0.class), new MiniAppXLaunchInfo(1, MiniAppChildProcessMultiInsActivity1.class, MiniAppChildProcessMultiInsTranslucentActivity1.class, MiniAppChildProcessMultiInsInHostStackActivity1.class, MiniAppChildProcessMultiInsTransInHostStackActivity1.class), new MiniAppXLaunchInfo(2, MiniAppChildProcessMultiInsActivity2.class, MiniAppChildProcessMultiInsTranslucentActivity2.class, MiniAppChildProcessMultiInsInHostStackActivity2.class, MiniAppChildProcessMultiInsTransInHostStackActivity2.class), new MiniAppXLaunchInfo(3, MiniAppChildProcessMultiInsActivity3.class, MiniAppChildProcessMultiInsTranslucentActivity3.class, MiniAppChildProcessMultiInsInHostStackActivity3.class, MiniAppChildProcessMultiInsTransInHostStackActivity3.class)};
        launchInfoSize$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS307S0000000_11.get$arr$(591));
        appXProcessMonitor$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS307S0000000_11.get$arr$(590));
        if (ProcessUtil.isMainProcess(ProcessManager.getApplication())) {
            getBindLaunchInfo("xxxxxxx");
        }
        createAppXFileObserver();
    }

    @JvmStatic
    public static final LaunchInfo getBindLaunchInfo(String appId) {
        Intrinsics.checkNotNullParameter(appId, "appId");
        for (MiniAppHostLaunchInfo miniAppHostLaunchInfo2 : miniAppHostLaunchInfo) {
            if (Intrinsics.areEqual(miniAppHostLaunchInfo2.getBindAppId(), appId)) {
                return miniAppHostLaunchInfo2;
            }
        }
        for (MiniAppXLaunchInfo miniAppXLaunchInfo : miniAppAppXLaunchInfo) {
            if (Intrinsics.areEqual(miniAppXLaunchInfo.getBindAppId(), appId)) {
                return miniAppXLaunchInfo;
            }
        }
        return null;
    }

    @JvmStatic
    public static final List<String> getLastBindAppIds(ProcessType type) {
        Intrinsics.checkNotNullParameter(type, "type");
        ArrayList arrayList = new ArrayList();
        synchronized (mLock) {
            int i = 0;
            if (type == ProcessType.Host) {
                MiniAppHostLaunchInfo[] miniAppHostLaunchInfoArr = miniAppHostLaunchInfo;
                int length = miniAppHostLaunchInfoArr.length;
                while (i < length) {
                    String bindAppId = miniAppHostLaunchInfoArr[i].getBindAppId();
                    if (bindAppId != null) {
                        arrayList.add(bindAppId);
                    }
                    i++;
                }
            } else {
                MiniAppXLaunchInfo[] miniAppXLaunchInfoArr = miniAppAppXLaunchInfo;
                int length2 = miniAppXLaunchInfoArr.length;
                while (i < length2) {
                    String lastBindAppId = miniAppXLaunchInfoArr[i].getLastBindAppId();
                    if (lastBindAppId != null) {
                        arrayList.add(lastBindAppId);
                    }
                    i++;
                }
            }
        }
        return arrayList;
    }

    @JvmStatic
    public static final void checkActiveAppCountLimit(LaunchInfo[] launchInfoArr) {
        int miniAppAmountThreshold;
        if (miniAppAppXLaunchInfo == launchInfoArr && (miniAppAmountThreshold = ResidentMemoryManager.INSTANCE.getMiniAppAmountThreshold()) >= 1 && miniAppAmountThreshold < getLaunchInfoSize() - 1) {
            ArrayList arrayList = new ArrayList();
            for (MiniAppXLaunchInfo miniAppXLaunchInfo : (MiniAppXLaunchInfo[]) launchInfoArr) {
                LaunchBindInfo curBindInfo = miniAppXLaunchInfo.getCurBindInfo();
                if (curBindInfo != null) {
                    arrayList.add(TuplesKt.to(miniAppXLaunchInfo, curBindInfo));
                }
            }
            if (arrayList.size() <= miniAppAmountThreshold) {
                return;
            }
            CollectionsKt__MutableCollectionsJVMKt.sortWith(arrayList, new Comparator() { // from class: com.tt.miniapp.process.manager.MiniAppLaunchInfoPool.checkActiveAppCountLimit.1
                @Override // java.util.Comparator
                public final int compare(Pair<? extends LaunchInfo, LaunchBindInfo> pair, Pair<? extends LaunchInfo, LaunchBindInfo> pair2) {
                    if (pair.getSecond().activeRt < pair2.getSecond().activeRt) {
                        return -1;
                    }
                    if (pair.getSecond().activeRt > pair2.getSecond().activeRt) {
                        return 1;
                    }
                    return 0;
                }
            });
            int size = arrayList.size() - miniAppAmountThreshold;
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                Pair pair = (Pair) it.next();
                if (!((LaunchBindInfo) pair.getSecond()).isForeground) {
                    ((LaunchInfo) pair.getFirst()).forceRelease();
                    size--;
                    if (size <= 0) {
                        return;
                    }
                }
            }
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0037 A[RETURN] */
    @kotlin.jvm.JvmStatic
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final int getIndexFromActivity(java.lang.Class<? extends android.app.Activity> r5) {
        /*
            java.lang.String r0 = r5.getName()
            int r0 = r0.length()
            r4 = -1
            r3 = 1
            if (r0 >= r3) goto Ld
            return r4
        Ld:
            java.lang.String r2 = r5.getName()
            java.lang.String r0 = "activity.name"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r2, r0)
            java.lang.String r0 = r5.getName()
            int r1 = r0.length()
            int r1 = r1 - r3
            java.lang.String r0 = r5.getName()
            int r0 = r0.length()
            java.lang.String r1 = r2.substring(r1, r0)
            java.lang.String r0 = "substring(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            int r0 = r1.hashCode()
            switch(r0) {
                case 48: goto L56;
                case 49: goto L4c;
                case 50: goto L42;
                case 51: goto L38;
                default: goto L37;
            }
        L37:
            return r4
        L38:
            java.lang.String r0 = "3"
            boolean r0 = r1.equals(r0)
            if (r0 == 0) goto L37
            r4 = 3
            return r4
        L42:
            java.lang.String r0 = "2"
            boolean r0 = r1.equals(r0)
            if (r0 == 0) goto L37
            r4 = 2
            return r4
        L4c:
            java.lang.String r0 = "1"
            boolean r0 = r1.equals(r0)
            if (r0 == 0) goto L37
            r4 = 1
            return r4
        L56:
            java.lang.String r0 = "0"
            boolean r0 = r1.equals(r0)
            if (r0 == 0) goto L37
            r4 = 0
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tt.miniapp.process.manager.MiniAppLaunchInfoPool.getIndexFromActivity(java.lang.Class):int");
    }

    @JvmStatic
    public static final LaunchInfo getOrReleaseForIdle(LaunchInfo[] launchInfoArr) {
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
        String str = TAG;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getOrReleaseForIdle release:");
        sb.append(launchInfo.getIndex());
        sb.append(" processType:");
        sb.append(launchInfo.getProcessType());
        BdpLogger.i(str, StringBuilderCache.release(sb));
        launchInfo.forceRelease();
        return launchInfo;
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x000f A[Catch: all -> 0x003e, TryCatch #0 {, blocks: (B:6:0x000b, B:15:0x0025, B:17:0x0029, B:19:0x002e, B:21:0x0036, B:22:0x0039, B:8:0x000f, B:10:0x0015, B:12:0x001d, B:13:0x0020), top: B:28:0x000b }] */
    @kotlin.jvm.JvmStatic
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.util.List<com.tt.miniapp.process.manager.base.LaunchBindInfo> getUsingLaunchBindInfoList(com.tt.miniapp.process.manager.base.ProcessType r7) {
        /*
            java.util.ArrayList r6 = new java.util.ArrayList
            r6.<init>()
            java.lang.Object r5 = com.tt.miniapp.process.manager.MiniAppLaunchInfoPool.mLock
            monitor-enter(r5)
            r4 = 0
            if (r7 == 0) goto Lf
            com.tt.miniapp.process.manager.base.ProcessType r0 = com.tt.miniapp.process.manager.base.ProcessType.Host     // Catch: java.lang.Throwable -> L3e
            if (r7 != r0) goto L23
        Lf:
            com.tt.miniapp.process.manager.MiniAppHostLaunchInfo[] r3 = com.tt.miniapp.process.manager.MiniAppLaunchInfoPool.miniAppHostLaunchInfo     // Catch: java.lang.Throwable -> L3e
            int r2 = r3.length     // Catch: java.lang.Throwable -> L3e
            r1 = 0
        L13:
            if (r1 >= r2) goto L23
            r0 = r3[r1]     // Catch: java.lang.Throwable -> L3e
            com.tt.miniapp.process.manager.base.LaunchBindInfo r0 = r0.getCurBindInfo()     // Catch: java.lang.Throwable -> L3e
            if (r0 == 0) goto L20
            r6.add(r0)     // Catch: java.lang.Throwable -> L3e
        L20:
            int r1 = r1 + 1
            goto L13
        L23:
            if (r7 == 0) goto L29
            com.tt.miniapp.process.manager.base.ProcessType r0 = com.tt.miniapp.process.manager.base.ProcessType.MiniAppX     // Catch: java.lang.Throwable -> L3e
            if (r7 != r0) goto L3c
        L29:
            com.tt.miniapp.process.manager.MiniAppXLaunchInfo[] r2 = com.tt.miniapp.process.manager.MiniAppLaunchInfoPool.miniAppAppXLaunchInfo     // Catch: java.lang.Throwable -> L3e
            int r1 = r2.length     // Catch: java.lang.Throwable -> L3e
        L2c:
            if (r4 >= r1) goto L3c
            r0 = r2[r4]     // Catch: java.lang.Throwable -> L3e
            com.tt.miniapp.process.manager.base.LaunchBindInfo r0 = r0.getCurBindInfo()     // Catch: java.lang.Throwable -> L3e
            if (r0 == 0) goto L39
            r6.add(r0)     // Catch: java.lang.Throwable -> L3e
        L39:
            int r4 = r4 + 1
            goto L2c
        L3c:
            monitor-exit(r5)
            return r6
        L3e:
            r0 = move-exception
            monitor-exit(r5)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tt.miniapp.process.manager.MiniAppLaunchInfoPool.getUsingLaunchBindInfoList(com.tt.miniapp.process.manager.base.ProcessType):java.util.List");
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x003e  */
    @kotlin.jvm.JvmStatic
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final boolean updateProcessCreateInfo(long r13, int r15) {
        /*
            com.tt.miniapp.process.manager.MiniAppLaunchInfoPool r0 = com.tt.miniapp.process.manager.MiniAppLaunchInfoPool.INSTANCE
            java.io.File r3 = r0.getProcessCreateInfoFile()
            r6 = 1
            r8 = r15
            if (r3 == 0) goto L3e
            com.tt.miniapp.process.manager.base.ProcessCreateInfo$Companion r2 = com.tt.miniapp.process.manager.base.ProcessCreateInfo.Companion
            java.lang.String r1 = r3.getName()
            java.lang.String r0 = "localFile.name"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            com.tt.miniapp.process.manager.base.ProcessCreateInfo r1 = r2.toFileName(r1)
            if (r1 == 0) goto L3e
            int r0 = r1.mainId
            if (r0 != r8) goto L3e
            int r0 = r1.childCount
            int r12 = r0 + 1
        L23:
            com.tt.miniapp.process.manager.base.ProcessCreateInfo$Companion r7 = com.tt.miniapp.process.manager.base.ProcessCreateInfo.Companion
            int r11 = android.os.Process.myPid()
            r9 = r13
            com.tt.miniapp.process.manager.base.ProcessCreateInfo r0 = r7.create(r8, r9, r11, r12)
            java.io.File r5 = new java.io.File
            java.io.File r1 = getAppXBaseDir()
            java.lang.String r0 = r0.toFileName()
            r5.<init>(r1, r0)
            if (r3 == 0) goto L45
            goto L40
        L3e:
            r12 = 1
            goto L23
        L40:
            boolean r0 = r3.renameTo(r5)     // Catch: java.lang.Exception -> L4a
            return r0
        L45:
            boolean r0 = r5.createNewFile()     // Catch: java.lang.Exception -> L4a
            return r0
        L4a:
            r4 = move-exception
            java.lang.String r3 = "java/lang/Exception"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.tt.m.pro3.man.min32"
            java.lang.String r0 = "uprci"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
            java.lang.String r3 = com.tt.miniapp.process.manager.MiniAppLaunchInfoPool.TAG
            java.lang.Object[] r2 = new java.lang.Object[r6]
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "updateProcessCreateInfo rename error! targetFile:"
            r1.append(r0)
            java.lang.String r0 = r5.getName()
            r1.append(r0)
            java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            r0 = 0
            r2[r0] = r1
            com.bytedance.bdp.appbase.base.log.BdpLogger.e(r3, r2)
            r0 = 0
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tt.miniapp.process.manager.MiniAppLaunchInfoPool.updateProcessCreateInfo(long, int):boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0087  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00c9 A[Catch: all -> 0x00da, TryCatch #3 {all -> 0x00da, blocks: (B:21:0x007a, B:22:0x0082, B:33:0x0093, B:35:0x00c9), top: B:53:0x007a, outer: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00ce A[Catch: all -> 0x00e4, TRY_ENTER, TryCatch #1 {, blocks: (B:4:0x000d, B:6:0x0022, B:8:0x0028, B:14:0x005a, B:16:0x0060, B:13:0x0040, B:38:0x00d2, B:39:0x00d5, B:37:0x00ce, B:44:0x00dd, B:45:0x00e0, B:46:0x00e3, B:21:0x007a, B:22:0x0082, B:33:0x0093, B:35:0x00c9, B:9:0x002b, B:11:0x0031), top: B:52:0x000d, inners: #3, #6 }] */
    @kotlin.jvm.JvmStatic
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void appXLaunchInfoLock(java.lang.String r14, java.lang.Runnable r15) {
        /*
            Method dump skipped, instructions count: 231
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tt.miniapp.process.manager.MiniAppLaunchInfoPool.appXLaunchInfoLock(java.lang.String, java.lang.Runnable):void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v15, types: [T, com.tt.miniapp.process.manager.base.LaunchBindInfo] */
    /* JADX WARN: Type inference failed for: r0v9, types: [T, com.tt.miniapp.process.manager.base.LaunchBindInfo] */
    @JvmStatic
    public static final LaunchInfo bindLaunchInfo(ProcessType processType, MiniAppLaunchConfig launchConfig, SchemaInfo schema) {
        LaunchInfo[] launchInfoArr;
        LaunchInfo[] launchInfoArr2;
        String str;
        String str2;
        Intrinsics.checkNotNullParameter(processType, "processType");
        Intrinsics.checkNotNullParameter(launchConfig, "launchConfig");
        Intrinsics.checkNotNullParameter(schema, "schema");
        synchronized (mLock) {
            int i = WhenMappings.$EnumSwitchMapping$0[processType.ordinal()];
            if (i != 1) {
                if (i == 2) {
                    launchInfoArr = miniAppAppXLaunchInfo;
                    launchInfoArr2 = miniAppHostLaunchInfo;
                } else {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("miniapp can not support processType:");
                    sb.append(processType);
                    throw new IllegalArgumentException(StringBuilderCache.release(sb));
                }
            } else {
                launchInfoArr = miniAppHostLaunchInfo;
                launchInfoArr2 = miniAppAppXLaunchInfo;
            }
            Ref.ObjectRef objectRef = new Ref.ObjectRef();
            int length = launchInfoArr.length;
            int i2 = 0;
            int i3 = 0;
            while (true) {
                if (i3 >= length) {
                    break;
                }
                LaunchInfo launchInfo = launchInfoArr[i3];
                ?? curBindInfo = launchInfo.getCurBindInfo();
                objectRef.element = curBindInfo;
                if (curBindInfo == 0) {
                    str2 = null;
                } else {
                    str2 = curBindInfo.appId;
                }
                if (Intrinsics.areEqual(str2, schema.getAppId())) {
                    MiniAppLaunchInfoPool miniAppLaunchInfoPool = INSTANCE;
                    T t2 = objectRef.element;
                    Intrinsics.checkNotNull(t2);
                    if (miniAppLaunchInfoPool.shouldHotLaunch(processType, schema, launchInfo, (LaunchBindInfo) t2)) {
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
                ?? curBindInfo2 = launchInfo2.getCurBindInfo();
                objectRef.element = curBindInfo2;
                if (curBindInfo2 == 0) {
                    str = null;
                } else {
                    str = curBindInfo2.appId;
                }
                if (Intrinsics.areEqual(str, schema.getAppId())) {
                    MiniAppLaunchInfoPool miniAppLaunchInfoPool2 = INSTANCE;
                    T t3 = objectRef.element;
                    Intrinsics.checkNotNull(t3);
                    if (miniAppLaunchInfoPool2.shouldHotLaunch(processType, schema, launchInfo2, (LaunchBindInfo) t3)) {
                        launchInfo2.bindSchema(launchConfig, schema);
                        return launchInfo2;
                    }
                    launchInfo2.forceRelease();
                } else {
                    i2++;
                }
            }
            LaunchInfo orReleaseForIdle = getOrReleaseForIdle(launchInfoArr);
            orReleaseForIdle.bindSchema(launchConfig, schema);
            BdpTask.Builder builder = new BdpTask.Builder();
            builder.priority(BdpTask.Priority.LOW);
            builder.group(getMSingleTaskGroup());
            builder.runnable(new ALambdaS842S0100000_11(launchInfoArr, 645));
            builder.start();
            return orReleaseForIdle;
        }
    }

    @JvmStatic
    public static final LaunchInfo bindLaunchInfoByActivity(Class<? extends Activity> activity, ProcessType processType, MiniAppLaunchConfig launchConfig, SchemaInfo schema) {
        LaunchInfo[] launchInfoArr;
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(processType, "processType");
        Intrinsics.checkNotNullParameter(launchConfig, "launchConfig");
        Intrinsics.checkNotNullParameter(schema, "schema");
        int indexFromActivity = getIndexFromActivity(activity);
        synchronized (mLock) {
            int i = WhenMappings.$EnumSwitchMapping$0[processType.ordinal()];
            if (i != 1) {
                if (i == 2) {
                    launchInfoArr = miniAppAppXLaunchInfo;
                } else {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("miniapp can not support processType:");
                    sb.append(processType);
                    throw new IllegalArgumentException(StringBuilderCache.release(sb));
                }
            } else {
                launchInfoArr = miniAppHostLaunchInfo;
            }
            if (indexFromActivity < 0 || indexFromActivity >= launchInfoArr.length) {
                return null;
            }
            LaunchInfo launchInfo = launchInfoArr[indexFromActivity];
            String bindAppId = launchInfo.getBindAppId();
            if (bindAppId != null && !Intrinsics.areEqual(bindAppId, schema.getAppId())) {
                return null;
            }
            launchInfo.bindSchema(launchConfig, schema);
            return launchInfo;
        }
    }

    @JvmStatic
    public static final boolean preloadChildProcess(Context context, PreloadEntryType entryType, String preloadId, ExtraParams extraParams) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(entryType, "entryType");
        Intrinsics.checkNotNullParameter(preloadId, "preloadId");
        if (ProcessUtil.checkProcessExist(context, getAppXProcessMonitor().processName)) {
            InnerMiniAppProcessBridge.preloadContext(getAppXProcessMonitor(), preloadId, entryType, extraParams);
            return true;
        }
        try {
            if (DebugUtil.DEBUG) {
                String str = TAG;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("preloadChildProcess ");
                sb.append(getAppXProcessMonitor().processName);
                BdpLogger.d(str, StringBuilderCache.release(sb));
            }
            Intent intent = new Intent(context, getAppXProcessMonitor().service);
            final ALambdaS93S1200000_11 aLambdaS93S1200000_11 = new ALambdaS93S1200000_11(entryType, preloadId, extraParams, 2);
            aLambdaS93S1200000_11.invoke(intent);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_StartServiceLancet_startService(context, intent);
            BdpTask.Builder builder = new BdpTask.Builder();
            builder.delayedMillis(20L);
            builder.runnable(new Runnable() { // from class: com.tt.miniapp.process.manager.MiniAppLaunchInfoPool.preloadChildProcess.1
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    BdpLogger.i(MiniAppLaunchInfoPool.TAG, "preloadChildProcess startMonitor...");
                    MiniAppLaunchInfoPool.getAppXProcessMonitor().startMonitor(new ALambdaS890S0100000_6(aLambdaS93S1200000_11, (Function1<? super RoomCreateInfo, Unit>) 726));
                }
            });
            builder.start();
            return true;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.tt.m.pro3.man.min32", "prechi1pr", "java/lang/Exception", ProfileManager.VERSION);
            BdpLogger.e(TAG, "preloadChildProcess error:", e);
            return false;
        }
    }

    private final boolean shouldHotLaunch(ProcessType processType, SchemaInfo schemaInfo, LaunchInfo launchInfo, LaunchBindInfo launchBindInfo) {
        boolean z;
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
        Application application = BdpBaseApp.getApplication();
        Intrinsics.checkNotNullExpressionValue(application, "getApplication()");
        if (MiniAppFileManager.LIZJ(application, schemaInfo.getAppId(), Long.valueOf(launchBindInfo.versionCode)) || MiniAppFileManager.LIZIZ(application, schemaInfo.getAppId())) {
            return false;
        }
        if ((z && launchInfo.getProcessType() != processType2) || strName2.length() == 0) {
            return false;
        }
        if ((strName.length() > 0 && !Intrinsics.areEqual(strName, strName2)) || StopLossService.Companion.needLineUpOrBlockWhenHotLaunch(schemaInfo)) {
            return false;
        }
        if (Intrinsics.areEqual(strName, "preview")) {
            if (schemaInfo.isLiveInteractTool() && Intrinsics.areEqual(schemaInfo.getCustomField("bdp_launch_type"), "relaunch_app")) {
                return true;
            }
            boolean zIsDevelopMode = ((BdpDevelopModeService) BdpManager.getInst().getService(BdpDevelopModeService.class)).isDevelopMode();
            String string = DebugSettingHelper.getSpecificVersionSp(application).getString(schemaInfo.getAppId(), null);
            if ((customField != null && customField.length() != 0 && Intrinsics.areEqual(customField, customField2)) || (zIsDevelopMode && string != null)) {
                return true;
            }
        }
        if (!Intrinsics.areEqual(strName, "current") && !Intrinsics.areEqual(strName, "audit") && !Intrinsics.areEqual(strName, "latest")) {
            return false;
        }
        return true;
    }
}
