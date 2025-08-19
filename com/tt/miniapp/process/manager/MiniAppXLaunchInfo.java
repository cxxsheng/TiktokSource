package com.tt.miniapp.process.manager;

import android.app.Activity;
import android.app.Service;
import android.os.Process;
import android.os.SystemClock;
import com.GlobalProxyLancet;
import com.bytedance.bdp.app.miniapp.base.helper.StartUpModeHelper;
import com.bytedance.bdp.appbase.BdpBaseApp;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.bdpbase.core.BdpStartUpParam;
import com.bytedance.bdp.bdpbase.schema.SchemaInfo;
import com.bytedance.bdp.bdpbase.util.ProcessUtil;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.tt.miniapp.debug.PushDebugService;
import com.tt.miniapp.launch.MiniAppLaunchConfig;
import com.tt.miniapp.process.bdpipc.mini.MiniAppChildProcessMultiInsInnerIpcProvider;
import com.tt.miniapp.process.manager.base.FileNameInfo;
import com.tt.miniapp.process.manager.base.LaunchActivityInfo;
import com.tt.miniapp.process.manager.base.LaunchBindInfo;
import com.tt.miniapp.process.manager.base.LaunchInfo;
import com.tt.miniapp.process.manager.base.LaunchStatus;
import com.tt.miniapp.process.manager.base.ProcessMonitor;
import com.tt.miniapp.process.manager.base.ProcessType;
import com.tt.miniapphost.placeholder.MiniAppChildProcessMultiInsService;
import com.xiaomi.mipush.sdk.Constants;
import com.xiaomi.push.BuildConfig;
import java.io.File;
import java.io.FileFilter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt__StringsJVMKt;

/* loaded from: classes4.dex */
public final class MiniAppXLaunchInfo extends LaunchInfo {
    public final String TAG;
    public final Class<? extends Activity> activity;
    public final Class<? extends Activity> floatActivity;
    public final Class<? extends Activity> floatStackActivity;
    public final int indexId;
    public final Class<? extends Activity> stackActivity;

    @Override // com.tt.miniapp.process.manager.base.LaunchInfo
    public int getIndex() {
        return this.indexId;
    }

    @Override // com.tt.miniapp.process.manager.base.LaunchInfo
    public ProcessType getProcessType() {
        return ProcessType.MiniAppX;
    }

    @Override // com.tt.miniapp.process.manager.base.LaunchInfo
    public Class<? extends Service> getServiceClass() {
        return MiniAppChildProcessMultiInsService.class;
    }

    @Override // com.tt.miniapp.process.manager.base.LaunchInfo
    public ProcessMonitor getProcessMonitor() {
        return MiniAppLaunchInfoPool.getAppXProcessMonitor();
    }

    @Override // com.tt.miniapp.process.manager.base.LaunchInfo
    public void checkAndReleaseCache() {
        MiniAppLaunchInfoPool.appXLaunchInfoLock("checkAndReleaseCache", new Runnable() { // from class: com.tt.miniapp.process.manager.MiniAppXLaunchInfo.checkAndReleaseCache.1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                if (MiniAppXLaunchInfo.this.getCurFileInfoStatus() == null) {
                    MiniAppXLaunchInfo.this.setMLaunchConfig(null);
                    MiniAppXLaunchInfo.this.setMSchema(null);
                }
            }
        });
    }

    @Override // com.tt.miniapp.process.manager.base.LaunchInfo
    public LaunchStatus curStatus() {
        LaunchStatus launchStatus;
        LaunchBindInfo curBindInfo = getCurBindInfo();
        if (curBindInfo == null || (launchStatus = curBindInfo.status) == null) {
            return LaunchStatus.Idle.INSTANCE;
        }
        return launchStatus;
    }

    @Override // com.tt.miniapp.process.manager.base.LaunchInfo
    public String getBindAppId() {
        LaunchBindInfo curBindInfo = getCurBindInfo();
        if (curBindInfo != null) {
            return curBindInfo.appId;
        }
        return null;
    }

    @Override // com.tt.miniapp.process.manager.base.LaunchInfo
    public long getLastActiveTime() {
        LaunchBindInfo curBindInfo = getCurBindInfo();
        if (curBindInfo != null) {
            return curBindInfo.activeRt;
        }
        return 0L;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.tt.miniapp.process.manager.base.LaunchInfo
    public LaunchBindInfo getCurBindInfo() {
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        MiniAppLaunchInfoPool.appXLaunchInfoLock("getCurBindInfo", new Runnable() { // from class: com.tt.miniapp.process.manager.MiniAppXLaunchInfo.getCurBindInfo.1
            public CallbackRunnable _d_p;

            /* JADX WARN: Type inference failed for: r2v1, types: [T, com.tt.miniapp.process.manager.base.LaunchBindInfo] */
            @Override // java.lang.Runnable
            public final void run() throws Exception {
                Class<? extends Activity> clsBindActivityIdToClass;
                FileNameInfo curFileInfoStatus = MiniAppXLaunchInfo.this.getCurFileInfoStatus();
                if (curFileInfoStatus == null) {
                    return;
                }
                Ref.ObjectRef<LaunchBindInfo> objectRef2 = objectRef;
                MiniAppXLaunchInfo miniAppXLaunchInfo = MiniAppXLaunchInfo.this;
                String str = curFileInfoStatus.appId;
                LaunchStatus launchStatus = curFileInfoStatus.status;
                boolean z = curFileInfoStatus.isForeground;
                long j = curFileInfoStatus.versionCode;
                long j2 = curFileInfoStatus.activeRt;
                Integer num = curFileInfoStatus.processId;
                Integer num2 = curFileInfoStatus.activityId;
                if (num2 != null) {
                    clsBindActivityIdToClass = miniAppXLaunchInfo.bindActivityIdToClass(num2.intValue());
                } else {
                    clsBindActivityIdToClass = null;
                }
                objectRef2.element = new LaunchBindInfo(miniAppXLaunchInfo, str, launchStatus, z, j, j2, num, clsBindActivityIdToClass, curFileInfoStatus.uniqueId);
            }
        });
        return (LaunchBindInfo) objectRef.element;
    }

    @Override // com.tt.miniapp.process.manager.base.LaunchInfo
    public String getLastBindAppId() {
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
    public void release() {
        synchronized (this) {
            setMLaunchConfig(null);
            setMSchema(null);
            MiniAppLaunchInfoPool.appXLaunchInfoLock(BuildConfig.BUILD_TYPE, new Runnable() { // from class: com.tt.miniapp.process.manager.MiniAppXLaunchInfo$release$1$1
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    File localInfoFile = this.this$0.getLocalInfoFile();
                    if (localInfoFile != null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(localInfoFile);
                    }
                    String str = this.this$0.TAG;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("release:");
                    sb.append(this.this$0.indexId);
                    BdpLogger.i(str, StringBuilderCache.release(sb));
                }
            });
        }
    }

    @Override // com.tt.miniapp.process.manager.base.LaunchInfo
    public void forceRelease() {
        String bindAppId = getBindAppId();
        if (bindAppId == null) {
            return;
        }
        ((MiniAppChildProcessMultiInsInnerIpcProvider) getProcessMonitor().getBdpIpc().create(MiniAppChildProcessMultiInsInnerIpcProvider.class)).killMiniApp(bindAppId);
        release();
        String str = this.TAG;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("forceRelease:");
        sb.append(this.indexId);
        BdpLogger.i(str, StringBuilderCache.release(sb));
    }

    @Override // com.tt.miniapp.process.manager.base.LaunchInfo
    public void releaseContextAndRestStatus() {
        final Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        MiniAppLaunchInfoPool.appXLaunchInfoLock("releaseContextAndRestStatus", new Runnable() { // from class: com.tt.miniapp.process.manager.MiniAppXLaunchInfo.releaseContextAndRestStatus.1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                FileNameInfo curFileInfoStatus = MiniAppXLaunchInfo.this.getCurFileInfoStatus();
                if (curFileInfoStatus == null) {
                    return;
                }
                FileNameInfo fileNameInfoCreate = FileNameInfo.Companion.create(curFileInfoStatus.indexId, curFileInfoStatus.mainId, curFileInfoStatus.appId, LaunchStatus.Idle.INSTANCE, false, 0L, SystemClock.elapsedRealtime(), curFileInfoStatus.processId, curFileInfoStatus.activityId, null);
                booleanRef.element = MiniAppXLaunchInfo.this.updateFileInfo(fileNameInfoCreate);
            }
        });
        String str = this.TAG;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("releaseContextAndRestStatus result=");
        sb.append(booleanRef.element);
        BdpLogger.i(str, StringBuilderCache.release(sb));
    }

    @Override // com.tt.miniapp.process.manager.base.LaunchInfo
    public LaunchActivityInfo getLaunchActivity() {
        if (StartUpModeHelper.INSTANCE.getStartUpLaunchMode(getMSchema()) == SchemaInfo.LaunchMode.HOST_STACK) {
            MiniAppLaunchConfig mLaunchConfig = getMLaunchConfig();
            if (mLaunchConfig != null && mLaunchConfig.isLaunchWithFloatStyle()) {
                return new LaunchActivityInfo(true, this.floatStackActivity);
            }
            return new LaunchActivityInfo(true, this.stackActivity);
        }
        MiniAppLaunchConfig mLaunchConfig2 = getMLaunchConfig();
        if (mLaunchConfig2 != null && mLaunchConfig2.isLaunchWithFloatStyle()) {
            return new LaunchActivityInfo(false, this.floatActivity);
        }
        return new LaunchActivityInfo(false, this.activity);
    }

    public final File getLocalInfoFile() {
        File[] fileArrListFiles = MiniAppLaunchInfoPool.getAppXBaseDir().listFiles(new FileFilter() { // from class: com.tt.miniapp.process.manager.MiniAppXLaunchInfo$getLocalInfoFile$infoFileArray$1
            @Override // java.io.FileFilter
            public final boolean accept(File file) {
                if (!file.isFile()) {
                    return false;
                }
                String name = file.getName();
                Intrinsics.checkNotNullExpressionValue(name, "file.name");
                StringBuilder sb = StringBuilderCache.get();
                sb.append(this.this$0.getIndex());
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

    public final FileNameInfo getCurFileInfoStatus() {
        String name;
        int i;
        Integer num;
        File localInfoFile = getLocalInfoFile();
        if (localInfoFile == null || (name = localInfoFile.getName()) == null) {
            return null;
        }
        FileNameInfo fileName = FileNameInfo.Companion.toFileName(name);
        if (fileName != null && (i = fileName.indexId) >= 0 && i <= MiniAppLaunchInfoPool.getLaunchInfoSize()) {
            if (ProcessUtil.isMainProcess(BdpBaseApp.getApplication())) {
                if ((MiniAppLaunchInfoPool.getMAIN_ID() != fileName.mainId || fileName.status.compareTo(LaunchStatus.Env.INSTANCE) >= 0) && ((num = fileName.processId) == null || !ProcessUtil.checkProcessExist(BdpBaseApp.getApplication(), num.intValue()))) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(localInfoFile);
                    String str = this.TAG;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("index:");
                    sb.append(this.indexId);
                    sb.append(" getCurFileInfoStatus delete by mainProcess");
                    BdpLogger.i(str, StringBuilderCache.release(sb));
                    return null;
                }
            } else {
                Integer num2 = fileName.processId;
                if (num2 != null && !ProcessUtil.checkProcessExist(BdpBaseApp.getApplication(), num2.intValue())) {
                    String str2 = this.TAG;
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("index:");
                    sb2.append(this.indexId);
                    sb2.append(" getCurFileInfoStatus delete by processId:");
                    sb2.append(fileName.processId);
                    sb2.append(" not exist");
                    BdpLogger.i(str2, StringBuilderCache.release(sb2));
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(localInfoFile);
                    return null;
                }
            }
            return fileName;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(localInfoFile);
        String str3 = this.TAG;
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("index:");
        sb3.append(this.indexId);
        sb3.append(" getCurFileInfoStatus delete fileInfo by fileName error");
        BdpLogger.i(str3, StringBuilderCache.release(sb3));
        return null;
    }

    @Override // com.tt.miniapp.process.manager.base.LaunchInfo
    public boolean bindActivity(final Class<? extends Activity> cls) {
        final Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        MiniAppLaunchInfoPool.appXLaunchInfoLock("bindActivity", new Runnable() { // from class: com.tt.miniapp.process.manager.MiniAppXLaunchInfo.bindActivity.1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                int iMyPid;
                Integer numValueOf;
                FileNameInfo curFileInfoStatus = MiniAppXLaunchInfo.this.getCurFileInfoStatus();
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
                    numValueOf = Integer.valueOf(MiniAppXLaunchInfo.this.bindActivityClassToId(cls2));
                } else {
                    numValueOf = null;
                }
                FileNameInfo fileNameInfoCreate = FileNameInfo.Companion.create(curFileInfoStatus.indexId, curFileInfoStatus.mainId, curFileInfoStatus.appId, launchStatus2, curFileInfoStatus.isForeground, curFileInfoStatus.versionCode, curFileInfoStatus.activeRt, Integer.valueOf(iMyPid), numValueOf, curFileInfoStatus.uniqueId);
                booleanRef.element = MiniAppXLaunchInfo.this.updateFileInfo(fileNameInfoCreate);
            }
        });
        return booleanRef.element;
    }

    @Override // com.tt.miniapp.process.manager.base.LaunchInfo
    public boolean bindContext(final String uniqueId) {
        Intrinsics.checkNotNullParameter(uniqueId, "uniqueId");
        final Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        MiniAppLaunchInfoPool.appXLaunchInfoLock("bindContext", new Runnable() { // from class: com.tt.miniapp.process.manager.MiniAppXLaunchInfo.bindContext.1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                int iMyPid;
                FileNameInfo curFileInfoStatus = MiniAppXLaunchInfo.this.getCurFileInfoStatus();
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
                booleanRef.element = MiniAppXLaunchInfo.this.updateFileInfo(fileNameInfoCreate);
            }
        });
        return booleanRef.element;
    }

    @Override // com.tt.miniapp.process.manager.base.LaunchInfo
    public boolean envReady(final long j) {
        final Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        MiniAppLaunchInfoPool.appXLaunchInfoLock("envReady", new Runnable() { // from class: com.tt.miniapp.process.manager.MiniAppXLaunchInfo.envReady.1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                FileNameInfo curFileInfoStatus = MiniAppXLaunchInfo.this.getCurFileInfoStatus();
                if (curFileInfoStatus == null) {
                    return;
                }
                LaunchStatus launchStatus = curFileInfoStatus.status;
                LaunchStatus.Ready ready = LaunchStatus.Ready.INSTANCE;
                if (launchStatus.compareTo(ready) >= 0) {
                    return;
                }
                FileNameInfo fileNameInfoCreate = FileNameInfo.Companion.create(curFileInfoStatus.indexId, curFileInfoStatus.mainId, curFileInfoStatus.appId, ready, curFileInfoStatus.isForeground, j, curFileInfoStatus.activeRt, curFileInfoStatus.processId, curFileInfoStatus.activityId, curFileInfoStatus.uniqueId);
                booleanRef.element = MiniAppXLaunchInfo.this.updateFileInfo(fileNameInfoCreate);
            }
        });
        return booleanRef.element;
    }

    @Override // com.tt.miniapp.process.manager.base.LaunchInfo
    public boolean setForeBackground(final boolean z) {
        final Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        MiniAppLaunchInfoPool.appXLaunchInfoLock("setForeBackground", new Runnable() { // from class: com.tt.miniapp.process.manager.MiniAppXLaunchInfo.setForeBackground.1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                boolean z2;
                long jElapsedRealtime;
                FileNameInfo curFileInfoStatus = MiniAppXLaunchInfo.this.getCurFileInfoStatus();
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
                booleanRef.element = MiniAppXLaunchInfo.this.updateFileInfo(companion.create(i, i2, str, launchStatus, z2, j, jElapsedRealtime, curFileInfoStatus.processId, curFileInfoStatus.activityId, curFileInfoStatus.uniqueId));
            }
        });
        return booleanRef.element;
    }

    public final Class<? extends Activity> bindActivityIdToClass(int i) throws Exception {
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i == 4) {
                        return this.floatStackActivity;
                    }
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("launchInfo:");
                    sb.append(this.indexId);
                    sb.append(" bind not exist ActivityId:");
                    sb.append(i);
                    throw new Exception(StringBuilderCache.release(sb));
                }
                return this.stackActivity;
            }
            return this.floatActivity;
        }
        return this.activity;
    }

    @Override // com.tt.miniapp.process.manager.base.LaunchInfo
    public boolean filesChanged(String[] paths) {
        Intrinsics.checkNotNullParameter(paths, "paths");
        String bindAppId = getBindAppId();
        if (bindAppId == null) {
            return true;
        }
        return ((PushDebugService) getProcessMonitor().getBdpIpc().create(PushDebugService.class)).filesChanged(bindAppId, paths);
    }

    public final int bindActivityClassToId(Class<? extends Activity> cls) throws Exception {
        if (Intrinsics.areEqual(cls, this.activity)) {
            return 1;
        }
        if (Intrinsics.areEqual(cls, this.floatActivity)) {
            return 2;
        }
        if (Intrinsics.areEqual(cls, this.stackActivity)) {
            return 3;
        }
        if (Intrinsics.areEqual(cls, this.floatStackActivity)) {
            return 4;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("launchInfo:");
        sb.append(this.indexId);
        sb.append(" bind not exist Activity:");
        sb.append(cls);
        throw new Exception(StringBuilderCache.release(sb));
    }

    public final boolean updateFileInfo(FileNameInfo fileNameInfo) {
        String name;
        File localInfoFile = getLocalInfoFile();
        File file = new File(MiniAppLaunchInfoPool.getAppXBaseDir(), fileNameInfo.toFileName());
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
            CatcherTrace.reportThrowable(e, "c.tt.m.pro3.man.min113", "ufii", "java/lang/Exception", ProfileManager.VERSION);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("updateFileInfo rename error! targetFile:");
            sb2.append(file.getName());
            BdpLogger.e("ProcessManager", StringBuilderCache.release(sb2));
            return false;
        }
    }

    @Override // com.tt.miniapp.process.manager.base.LaunchInfo
    public void bindSchema(MiniAppLaunchConfig launchConfig, final SchemaInfo schema) {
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
            MiniAppLaunchInfoPool.appXLaunchInfoLock("bindSchema", new Runnable() { // from class: com.tt.miniapp.process.manager.MiniAppXLaunchInfo$bindSchema$1$1
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    if (this.this$0.getCurFileInfoStatus() == null) {
                        boolean zUpdateFileInfo = this.this$0.updateFileInfo(FileNameInfo.Companion.create(this.this$0.indexId, MiniAppLaunchInfoPool.getMAIN_ID(), schema.getAppId(), LaunchStatus.Bind.INSTANCE, false, 0L, jElapsedRealtime, null, null, null));
                        String str = this.this$0.TAG;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("bindSchema:");
                        sb.append(this.this$0.indexId);
                        sb.append(" appId:");
                        sb.append(schema.getAppId());
                        sb.append(" result:");
                        sb.append(zUpdateFileInfo);
                        BdpLogger.i(str, StringBuilderCache.release(sb));
                    }
                }
            });
        }
    }

    @Override // com.tt.miniapp.process.manager.base.LaunchInfo
    public void updateRestartLaunchConfig(final String routeId, final long j, final long j2) {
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
            MiniAppLaunchInfoPool.appXLaunchInfoLock("updateRestartLaunchConfig", new Runnable() { // from class: com.tt.miniapp.process.manager.MiniAppXLaunchInfo$updateRestartLaunchConfig$1$1
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.this$0.setMSchema(schemaInfoBuild);
                    MiniAppLaunchConfig mLaunchConfig = this.this$0.getMLaunchConfig();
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
                }
            });
        }
    }

    public MiniAppXLaunchInfo(int i, Class<? extends Activity> activity, Class<? extends Activity> floatActivity, Class<? extends Activity> stackActivity, Class<? extends Activity> floatStackActivity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(floatActivity, "floatActivity");
        Intrinsics.checkNotNullParameter(stackActivity, "stackActivity");
        Intrinsics.checkNotNullParameter(floatStackActivity, "floatStackActivity");
        this.indexId = i;
        this.activity = activity;
        this.floatActivity = floatActivity;
        this.stackActivity = stackActivity;
        this.floatStackActivity = floatStackActivity;
        this.TAG = "MiniAppXLaunchInfo";
    }
}
