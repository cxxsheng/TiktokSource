package com.tt.miniapp.offlinezip;

import android.content.Context;
import android.text.TextUtils;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.bdptask.BdpTask;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.chain.Chain;
import com.bytedance.bdp.appbase.debug.DebugUtil;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.bdpbase.util.IOUtils;
import com.bytedance.bdp.serviceapi.defaults.download.BdpDownloadFileListener;
import com.bytedance.bdp.serviceapi.defaults.download.BdpDownloadFileService;
import com.bytedance.bdp.serviceapi.defaults.download.BdpDownloadFileTask;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.forest.chain.fetchers.BuiltinFetcher;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.tt.miniapp.offlinezip.OfflineZipUpdateManager;
import com.tt.miniapphost.util.TimeMeter;
import java.io.File;
import java.io.FilenameFilter;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Unit;
import kotlin.jvm.internal.ALambdaS238S1100000_35;
import kotlin.jvm.internal.ALambdaS560S0200000_35;
import kotlin.jvm.internal.ALambdaS866S0100000_35;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* loaded from: classes30.dex */
public final class OfflineZipUpdateManager implements IOfflineZipService {
    public final /* synthetic */ OfflineZipServiceImpl $$delegate_0 = new OfflineZipServiceImpl();
    public static final OfflineZipUpdateManager INSTANCE = new OfflineZipUpdateManager();
    public static final ConcurrentLinkedQueue<OfflineZipUpdateTask> mUpdateTasks = new ConcurrentLinkedQueue<>();
    public static String offlineZipPreloadId = "";
    public static long initStartRt = -1;
    public static long initEndRt = -1;

    @Override // com.tt.miniapp.offlinezip.IOfflineZipService
    public String getDEBUG_FLAG() {
        return this.$$delegate_0.getDEBUG_FLAG();
    }

    @Override // com.tt.miniapp.offlinezip.IOfflineZipService
    public String getEXTERNAL_OFFLINE_PATH() {
        return this.$$delegate_0.getEXTERNAL_OFFLINE_PATH();
    }

    @Override // com.tt.miniapp.offlinezip.IOfflineZipService
    public int getInternalOfflineZipVersion(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return this.$$delegate_0.getInternalOfflineZipVersion(context);
    }

    @Override // com.tt.miniapp.offlinezip.IOfflineZipService
    public String getMD5_FILE_SUFFIX() {
        return this.$$delegate_0.getMD5_FILE_SUFFIX();
    }

    @Override // com.tt.miniapp.offlinezip.IOfflineZipService
    public String getSpecifiedOfflineModuleMd5(Context context, String moduleName) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(moduleName, "moduleName");
        return this.$$delegate_0.getSpecifiedOfflineModuleMd5(context, moduleName);
    }

    @Override // com.tt.miniapp.offlinezip.IOfflineZipService
    public String getSpecifiedOfflineModuleVersion(Context context, String moduleName) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(moduleName, "moduleName");
        return this.$$delegate_0.getSpecifiedOfflineModuleVersion(context, moduleName);
    }

    @Override // com.tt.miniapp.offlinezip.IOfflineZipService
    public String getVERSION_FILE_NAME() {
        return this.$$delegate_0.getVERSION_FILE_NAME();
    }

    @Override // com.tt.miniapp.offlinezip.IOfflineZipService
    public String getZIP_FILE_SUFFIX() {
        return this.$$delegate_0.getZIP_FILE_SUFFIX();
    }

    @Override // com.tt.miniapp.offlinezip.IOfflineZipService
    public boolean isOfflineModuleNeedUpdate(Context context, String moduleName, String md5) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(moduleName, "moduleName");
        Intrinsics.checkNotNullParameter(md5, "md5");
        return this.$$delegate_0.isOfflineModuleNeedUpdate(context, moduleName, md5);
    }

    @Override // com.tt.miniapp.offlinezip.IOfflineZipService
    public void setInternalOfflineZipVersion(Context context, int i) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.$$delegate_0.setInternalOfflineZipVersion(context, i);
    }

    @Override // com.tt.miniapp.offlinezip.IOfflineZipService
    public void setSpecifiedOfflineModuleMd5(String path, String md5) {
        Intrinsics.checkNotNullParameter(path, "path");
        Intrinsics.checkNotNullParameter(md5, "md5");
        this.$$delegate_0.setSpecifiedOfflineModuleMd5(path, md5);
    }

    @Override // com.tt.miniapp.offlinezip.IOfflineZipService
    public void setSpecifiedOfflineModuleVersion(String path, String version) {
        Intrinsics.checkNotNullParameter(path, "path");
        Intrinsics.checkNotNullParameter(version, "version");
        this.$$delegate_0.setSpecifiedOfflineModuleVersion(path, version);
    }

    public static final class OfflineZipUpdateTask {
        public static final Companion Companion = new Companion();
        public int downloadDuration;
        public OfflineZipEntity entity;
        public int errCode;
        public String errMsg;
        public CopyOnWriteArrayList<OnOfflineZipUpdateResultListener> listeners;
        public int mRetryCount;
        public OfflineZipStatus updateStatus;

        public static final class Companion {
        }

        public enum OfflineZipStatus {
            INIT,
            DOWNLOADING,
            DOWNLOADED,
            FAILED,
            AVAILABLE
        }

        public final int getDownloadDuration() {
            return this.downloadDuration;
        }

        public final OfflineZipEntity getEntity() {
            return this.entity;
        }

        public final int getErrCode() {
            return this.errCode;
        }

        public final String getErrMsg() {
            return this.errMsg;
        }

        public final CopyOnWriteArrayList<OnOfflineZipUpdateResultListener> getListeners() {
            return this.listeners;
        }

        public final OfflineZipStatus getUpdateStatus() {
            return this.updateStatus;
        }

        public final void setDownloadDuration(int i) {
            this.downloadDuration = i;
        }

        public final void setErrCode(int i) {
            this.errCode = i;
        }

        public final void setEntity(OfflineZipEntity offlineZipEntity) {
            Intrinsics.checkNotNullParameter(offlineZipEntity, "<set-?>");
            this.entity = offlineZipEntity;
        }

        public final void setErrMsg(String str) {
            Intrinsics.checkNotNullParameter(str, "<set-?>");
            this.errMsg = str;
        }

        public final void setListeners(CopyOnWriteArrayList<OnOfflineZipUpdateResultListener> copyOnWriteArrayList) {
            Intrinsics.checkNotNullParameter(copyOnWriteArrayList, "<set-?>");
            this.listeners = copyOnWriteArrayList;
        }

        public final void execute(Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            downloadOfflineZip(context);
        }

        public final void setUpdateStatus(OfflineZipStatus value) {
            Intrinsics.checkNotNullParameter(value, "value");
            this.updateStatus = value;
            if (value == OfflineZipStatus.AVAILABLE) {
                notifyUpdateResult(true);
            } else {
                if (value != OfflineZipStatus.FAILED) {
                    return;
                }
                notifyUpdateResult(false);
            }
        }

        private final synchronized void notifyUpdateResult(boolean z) {
            while (!this.listeners.isEmpty()) {
                OnOfflineZipUpdateResultListener onOfflineZipUpdateResultListenerRemove = this.listeners.remove(0);
                if (z) {
                    String str = this.entity.moduleName;
                    Intrinsics.checkNotNullExpressionValue(str, "entity.moduleName");
                    onOfflineZipUpdateResultListenerRemove.onSuccess(str);
                } else {
                    String str2 = this.entity.moduleName;
                    Intrinsics.checkNotNullExpressionValue(str2, "entity.moduleName");
                    onOfflineZipUpdateResultListenerRemove.onFailed(str2);
                }
            }
        }

        private final void downloadOfflineZip(final Context context) {
            String path;
            try {
                setUpdateStatus(OfflineZipStatus.DOWNLOADING);
                final TimeMeter timeMeterNewAndStart = TimeMeter.newAndStart();
                BdpDownloadFileService bdpDownloadFileService = (BdpDownloadFileService) BdpManager.getInst().getService(BdpDownloadFileService.class);
                BdpDownloadFileTask bdpDownloadFileTask = new BdpDownloadFileTask();
                bdpDownloadFileTask.setUrl(this.entity.url);
                File fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalCacheDir = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalCacheDir(context);
                if (fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalCacheDir != null) {
                    path = fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalCacheDir.getPath();
                } else {
                    path = null;
                }
                bdpDownloadFileTask.setSaveDir(path);
                StringBuilder sb = StringBuilderCache.get();
                sb.append(System.currentTimeMillis());
                sb.append(".ooo");
                bdpDownloadFileTask.setTargetFileName(StringBuilderCache.release(sb));
                bdpDownloadFileService.downloadFile(bdpDownloadFileTask, new BdpDownloadFileListener() { // from class: com.tt.miniapp.offlinezip.OfflineZipUpdateManager$OfflineZipUpdateTask$downloadOfflineZip$1
                    @Override // com.bytedance.bdp.serviceapi.defaults.download.BdpDownloadFileListener
                    public void onDownloadActions(String action, BdpDownloadFileTask task, Object obj) {
                        Intrinsics.checkNotNullParameter(action, "action");
                        Intrinsics.checkNotNullParameter(task, "task");
                    }

                    @Override // com.bytedance.bdp.serviceapi.defaults.download.BdpDownloadFileListener
                    public void onDownloadCanceled(BdpDownloadFileTask task) {
                        Intrinsics.checkNotNullParameter(task, "task");
                    }

                    @Override // com.bytedance.bdp.serviceapi.defaults.download.BdpDownloadFileListener
                    public void onDownloadPaused(BdpDownloadFileTask task) {
                        Intrinsics.checkNotNullParameter(task, "task");
                    }

                    @Override // com.bytedance.bdp.serviceapi.defaults.download.BdpDownloadFileListener
                    public void onDownloadPrepared(BdpDownloadFileTask task) {
                        Intrinsics.checkNotNullParameter(task, "task");
                    }

                    @Override // com.bytedance.bdp.serviceapi.defaults.download.BdpDownloadFileListener
                    public void onDownloadProgress(BdpDownloadFileTask task, long j, long j2) {
                        Intrinsics.checkNotNullParameter(task, "task");
                    }

                    @Override // com.bytedance.bdp.serviceapi.defaults.download.BdpDownloadFileListener
                    public void onDownloadStart(BdpDownloadFileTask task) {
                        Intrinsics.checkNotNullParameter(task, "task");
                    }

                    @Override // com.bytedance.bdp.serviceapi.defaults.download.BdpDownloadFileListener
                    public final /* synthetic */ void onReceiveRequestLog(String str, String str2) {
                        BdpDownloadFileListener.CC.$default$onReceiveRequestLog(this, str, str2);
                    }

                    @Override // com.bytedance.bdp.serviceapi.defaults.download.BdpDownloadFileListener
                    public void onDownloadSuccess(BdpDownloadFileTask task) {
                        Intrinsics.checkNotNullParameter(task, "task");
                        OfflineZipUpdateManager.OfflineZipUpdateTask offlineZipUpdateTask = this.this$0;
                        Context context2 = context;
                        String downloadFilePath = task.getDownloadFilePath();
                        Intrinsics.checkNotNullExpressionValue(downloadFilePath, "task.downloadFilePath");
                        TimeMeter downloadTimeMeter = timeMeterNewAndStart;
                        Intrinsics.checkNotNullExpressionValue(downloadTimeMeter, "downloadTimeMeter");
                        offlineZipUpdateTask.onDownloadOfflineZipSuccess(context2, downloadFilePath, downloadTimeMeter);
                    }

                    @Override // com.bytedance.bdp.serviceapi.defaults.download.BdpDownloadFileListener
                    public void onDownloadFailed(BdpDownloadFileTask task, String str, Throwable th) {
                        Intrinsics.checkNotNullParameter(task, "task");
                        OfflineZipUpdateManager.OfflineZipUpdateTask offlineZipUpdateTask = this.this$0;
                        String downloadFilePath = task.getDownloadFilePath();
                        if (str == null) {
                            str = "";
                        }
                        TimeMeter downloadTimeMeter = timeMeterNewAndStart;
                        Intrinsics.checkNotNullExpressionValue(downloadTimeMeter, "downloadTimeMeter");
                        offlineZipUpdateTask.onDownloadOfflineZipFailed(downloadFilePath, str, th, downloadTimeMeter);
                        this.this$0.retryDownloadOfflineZip(context, "download fail");
                    }
                });
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.tt.m.off1.off8", "dowoffz", "java/lang/Exception", ProfileManager.VERSION);
                BdpLogger.e("tma_OfflineZipUpdateTask", "downloadOfflineZip", e);
            }
        }

        public OfflineZipUpdateTask(OfflineZipEntity entity, OfflineZipStatus updateStatus) {
            Intrinsics.checkNotNullParameter(entity, "entity");
            Intrinsics.checkNotNullParameter(updateStatus, "updateStatus");
            this.entity = entity;
            this.updateStatus = updateStatus;
            this.listeners = new CopyOnWriteArrayList<>();
            this.downloadDuration = -1;
            this.errCode = -1;
            this.errMsg = "";
        }

        public final void retryDownloadOfflineZip(Context context, String str) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(str);
            sb.append(",prepare to retry,retry count = ");
            sb.append(this.mRetryCount);
            sb.append(",max retry count = 2");
            BdpLogger.i("tma_OfflineZipUpdateTask", StringBuilderCache.release(sb));
            int i = this.mRetryCount;
            if (i < 2) {
                this.mRetryCount = i + 1;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(this.errMsg);
                sb2.append("retry download, reason = ");
                sb2.append(str);
                sb2.append(" path = ");
                sb2.append(this.entity.moduleName);
                this.errMsg = StringBuilderCache.release(sb2);
                BdpTask.Builder builder = new BdpTask.Builder();
                builder.delayedMillis(3000 + ((this.mRetryCount - 1) * 60 * 1000));
                builder.onIO();
                builder.runnable(new ALambdaS560S0200000_35(this, context, 79));
                builder.start();
            }
        }

        private final boolean moveTempFolderToOfflineFolder(Context context, OfflineZipEntity offlineZipEntity) {
            boolean z;
            String str = "move failed\n";
            String moduleName = offlineZipEntity.moduleName;
            OfflineZipFileHelper offlineZipFileHelper = OfflineZipFileHelper.INSTANCE;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("download_offline_");
            sb.append(moduleName);
            File file = new File(offlineZipFileHelper.getTempDir(context, StringBuilderCache.release(sb)), moduleName);
            Intrinsics.checkNotNullExpressionValue(moduleName, "moduleName");
            File moduleDir = offlineZipFileHelper.getModuleDir(context, moduleName);
            File offlineDir = offlineZipFileHelper.getOfflineDir(context);
            if (!file.exists()) {
                return false;
            }
            if (!offlineDir.exists()) {
                offlineDir.mkdir();
            }
            try {
                try {
                    if (moduleDir.exists() && !offlineZipEntity.forceUpdate) {
                        File offlineUpdateDir = offlineZipFileHelper.getOfflineUpdateDir(context);
                        if (!offlineUpdateDir.exists()) {
                            offlineUpdateDir.mkdir();
                        }
                        moduleDir = new File(offlineUpdateDir, moduleName);
                    }
                    IOUtils.delete(moduleDir);
                    if (!file.renameTo(moduleDir)) {
                        this.errCode = 9003;
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append(this.errMsg);
                        sb2.append("move failed\n");
                        this.errMsg = StringBuilderCache.release(sb2);
                        IOUtils.delete(moduleDir);
                        z = false;
                        str = null;
                    } else {
                        z = true;
                    }
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("download_offline_");
                    sb3.append(moduleName);
                    IOUtils.delete(offlineZipFileHelper.getTempDir(context, StringBuilderCache.release(sb3)));
                    if (DebugUtil.DEBUGLOG) {
                        StringBuilder sb4 = StringBuilderCache.get();
                        sb4.append("clear folder download_offline_");
                        sb4.append(moduleName);
                        sb4.append(" success");
                        BdpLogger.d("tma_OfflineZipUpdateTask", StringBuilderCache.release(sb4));
                    }
                    return z;
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.tt.m.off1.off8", "movtem1fol2tofffol2", "java/lang/Exception", ProfileManager.VERSION);
                    BdpLogger.e("tma_OfflineZipUpdateTask", "moveTempFolderToOfflineFolder", e);
                    this.errCode = 9003;
                    StringBuilder sb5 = StringBuilderCache.get();
                    sb5.append(this.errMsg);
                    sb5.append(str);
                    this.errMsg = StringBuilderCache.release(sb5);
                    OfflineZipFileHelper offlineZipFileHelper2 = OfflineZipFileHelper.INSTANCE;
                    StringBuilder sb6 = StringBuilderCache.get();
                    sb6.append("download_offline_");
                    sb6.append(moduleName);
                    IOUtils.delete(offlineZipFileHelper2.getTempDir(context, StringBuilderCache.release(sb6)));
                    if (!DebugUtil.DEBUGLOG) {
                        return false;
                    }
                    StringBuilder sb7 = StringBuilderCache.get();
                    sb7.append("clear folder download_offline_");
                    sb7.append(moduleName);
                    sb7.append(" success");
                    BdpLogger.d("tma_OfflineZipUpdateTask", StringBuilderCache.release(sb7));
                    return false;
                }
            } catch (Throwable th) {
                OfflineZipFileHelper offlineZipFileHelper3 = OfflineZipFileHelper.INSTANCE;
                StringBuilder sb8 = StringBuilderCache.get();
                sb8.append("download_offline_");
                sb8.append(moduleName);
                IOUtils.delete(offlineZipFileHelper3.getTempDir(context, StringBuilderCache.release(sb8)));
                if (DebugUtil.DEBUGLOG) {
                    StringBuilder sb9 = StringBuilderCache.get();
                    sb9.append("clear folder download_offline_");
                    sb9.append(moduleName);
                    sb9.append(" success");
                    BdpLogger.d("tma_OfflineZipUpdateTask", StringBuilderCache.release(sb9));
                }
                throw th;
            }
        }

        private final boolean unzipDownloadFileToTempFolder(Context context, File file, OfflineZipEntity offlineZipEntity) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("download_offline_");
            sb.append(offlineZipEntity.moduleName);
            String strRelease = StringBuilderCache.release(sb);
            OfflineZipFileHelper offlineZipFileHelper = OfflineZipFileHelper.INSTANCE;
            File tempDir = offlineZipFileHelper.getTempDir(context, strRelease);
            IOUtils.clearDir(tempDir);
            String str = offlineZipEntity.moduleName;
            Intrinsics.checkNotNullExpressionValue(str, "entity.moduleName");
            File tempZipFile = offlineZipFileHelper.getTempZipFile(context, strRelease, str);
            try {
                IOUtils.copyFile(file, tempZipFile, true);
                if (tempZipFile.exists()) {
                    IOUtils.unZipFolder(tempZipFile.getAbsolutePath(), tempDir.getAbsolutePath());
                    OfflineZipUpdateManager offlineZipUpdateManager = OfflineZipUpdateManager.INSTANCE;
                    String absolutePath = new File(tempDir, offlineZipEntity.moduleName).getAbsolutePath();
                    Intrinsics.checkNotNullExpressionValue(absolutePath, "File(tempFolder, entity.moduleName).absolutePath");
                    String str2 = offlineZipEntity.md5;
                    Intrinsics.checkNotNullExpressionValue(str2, "entity.md5");
                    offlineZipUpdateManager.setSpecifiedOfflineModuleMd5(absolutePath, str2);
                    if (!TextUtils.isEmpty(offlineZipEntity.version)) {
                        String absolutePath2 = new File(tempDir, offlineZipEntity.moduleName).getAbsolutePath();
                        Intrinsics.checkNotNullExpressionValue(absolutePath2, "File(tempFolder,\n       ….moduleName).absolutePath");
                        String str3 = offlineZipEntity.version;
                        Intrinsics.checkNotNullExpressionValue(str3, "entity.version");
                        offlineZipUpdateManager.setSpecifiedOfflineModuleVersion(absolutePath2, str3);
                    }
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(tempZipFile);
                    return true;
                }
                IOUtils.delete(tempDir);
                IOUtils.delete(file);
                return false;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.tt.m.off1.off8", "unzdowfittem1fol2", "java/lang/Exception", ProfileManager.VERSION);
                BdpLogger.e("tma_OfflineZipUpdateTask", "unzipDownloadFileToTempFolder", e);
                this.errCode = 9002;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(this.errMsg);
                sb2.append("unzip failed\n");
                this.errMsg = StringBuilderCache.release(sb2);
                IOUtils.delete(tempDir);
                IOUtils.delete(file);
                return false;
            }
        }

        public final void onDownloadOfflineZipSuccess(Context context, String str, TimeMeter timeMeter) {
            File file = new File(str);
            try {
                this.downloadDuration = (int) timeMeter.getMillisAfterStart();
                if (!file.exists()) {
                    setUpdateStatus(OfflineZipStatus.FAILED);
                    this.errCode = 9001;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(this.errMsg);
                    sb.append("download failed: download file does not exist\n");
                    this.errMsg = StringBuilderCache.release(sb);
                    IOUtils.delete(file);
                    retryDownloadOfflineZip(context, "file not exist");
                } else if (!Intrinsics.areEqual(this.entity.md5, IOUtils.calculateMD5(file))) {
                    setUpdateStatus(OfflineZipStatus.FAILED);
                    this.errCode = 9001;
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append(this.errMsg);
                    sb2.append("download failed: md5 does not match\n");
                    this.errMsg = StringBuilderCache.release(sb2);
                    IOUtils.delete(file);
                    retryDownloadOfflineZip(context, "md5 not match");
                } else {
                    setUpdateStatus(OfflineZipStatus.DOWNLOADED);
                    if (unzipDownloadFileToTempFolder(context, file, this.entity) && moveTempFolderToOfflineFolder(context, this.entity)) {
                        setUpdateStatus(OfflineZipStatus.AVAILABLE);
                        this.errCode = 9000;
                    } else {
                        setUpdateStatus(OfflineZipStatus.FAILED);
                    }
                }
                OfflineZipEntity offlineZipEntity = this.entity;
                OfflineZipEventHelper.mpOfflineZipUpdate(offlineZipEntity.moduleName, offlineZipEntity.md5, this.errCode, this.errMsg, this.downloadDuration, offlineZipEntity.version);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.tt.m.off1.off8", "odowoffzsu", "java/lang/Exception", ProfileManager.VERSION);
                BdpLogger.e("tma_OfflineZipUpdateTask", "onDownloadOfflineZipSuccess", e);
            }
        }

        public final void onDownloadOfflineZipFailed(String str, String str2, Throwable th, TimeMeter timeMeter) {
            setUpdateStatus(OfflineZipStatus.FAILED);
            BdpLogger.e("tma_OfflineZipUpdateTask", str2, th);
            this.downloadDuration = (int) timeMeter.getMillisAfterStart();
            this.errCode = 9001;
            StringBuilder sb = StringBuilderCache.get();
            sb.append(this.errMsg);
            sb.append("download failed: ");
            sb.append(str2);
            sb.append('\n');
            this.errMsg = StringBuilderCache.release(sb);
            if (str != null) {
                IOUtils.delete(new File(str));
            }
            OfflineZipEntity offlineZipEntity = this.entity;
            OfflineZipEventHelper.mpOfflineZipUpdate(offlineZipEntity.moduleName, offlineZipEntity.md5, this.errCode, this.errMsg, this.downloadDuration, offlineZipEntity.version);
        }
    }

    private final OfflineZipUpdateTask getTaskWithModuleName(String str) {
        Iterator<OfflineZipUpdateTask> it = mUpdateTasks.iterator();
        while (it.hasNext()) {
            OfflineZipUpdateTask next = it.next();
            if (Intrinsics.areEqual(next.getEntity().moduleName, str)) {
                return next;
            }
        }
        return null;
    }

    public final long getUnzipInternalOfflineZipDuration(String preloadId) {
        Intrinsics.checkNotNullParameter(preloadId, "preloadId");
        if (initStartRt == -1 || initEndRt == -1 || preloadId.length() == 0 || !Intrinsics.areEqual(preloadId, offlineZipPreloadId)) {
            return -1L;
        }
        return Math.max(-1L, initEndRt - initStartRt);
    }

    public final void startUpdateOfflineZip(Context context) {
        synchronized (this) {
            while (true) {
                ConcurrentLinkedQueue<OfflineZipUpdateTask> concurrentLinkedQueue = mUpdateTasks;
                if (!concurrentLinkedQueue.isEmpty()) {
                    OfflineZipUpdateTask offlineZipUpdateTaskPoll = concurrentLinkedQueue.poll();
                    OfflineZipManager offlineZipManager = OfflineZipManager.INSTANCE;
                    String str = offlineZipUpdateTaskPoll.getEntity().moduleName;
                    Intrinsics.checkNotNullExpressionValue(str, "task.entity.moduleName");
                    String str2 = offlineZipUpdateTaskPoll.getEntity().md5;
                    Intrinsics.checkNotNullExpressionValue(str2, "task.entity.md5");
                    if (offlineZipManager.isOfflineModuleNeedUpdate(context, str, str2)) {
                        offlineZipUpdateTaskPoll.execute(context);
                    } else {
                        offlineZipUpdateTaskPoll.setUpdateStatus(OfflineZipUpdateTask.OfflineZipStatus.AVAILABLE);
                    }
                }
            }
        }
    }

    public final void unzipExternalOfflineModule(Context context) {
        File externalOfflinePath;
        String[] list;
        if (DebugUtil.debug() && (list = (externalOfflinePath = OfflineZipFileHelper.INSTANCE.getExternalOfflinePath(context)).list(new FilenameFilter() { // from class: com.tt.miniapp.offlinezip.OfflineZipUpdateManager$unzipExternalOfflineModule$moduleNames$1
            @Override // java.io.FilenameFilter
            public final boolean accept(File file, String s) {
                Intrinsics.checkNotNullExpressionValue(s, "s");
                return StringsKt__StringsJVMKt.endsWith$default(s, OfflineZipUpdateManager.INSTANCE.getZIP_FILE_SUFFIX(), false, 2, null);
            }
        })) != null) {
            for (String it : list) {
                try {
                    File file = new File(externalOfflinePath, it);
                    File offlineDir = OfflineZipFileHelper.INSTANCE.getOfflineDir(context);
                    Intrinsics.checkNotNullExpressionValue(it, "it");
                    OfflineZipUpdateManager offlineZipUpdateManager = INSTANCE;
                    File file2 = new File(offlineDir, StringsKt__StringsJVMKt.replace$default(it, offlineZipUpdateManager.getZIP_FILE_SUFFIX(), "", false, 4, (Object) null));
                    if (file2.exists()) {
                        IOUtils.delete(file2);
                    }
                    IOUtils.unZipFolder(file.getAbsolutePath(), offlineDir.getAbsolutePath());
                    String absolutePath = file2.getAbsolutePath();
                    Intrinsics.checkNotNullExpressionValue(absolutePath, "targetPath.absolutePath");
                    offlineZipUpdateManager.setSpecifiedOfflineModuleMd5(absolutePath, offlineZipUpdateManager.getDEBUG_FLAG());
                    IOUtils.delete(file);
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.tt.m.off1.off6", "unzext2offmod2", "java/lang/Exception", ProfileManager.VERSION);
                    BdpLogger.e("tma_OfflineZipUpdateManager", "unzipExternalOfflineModule", e);
                }
            }
        }
    }

    public final void useLatestResources(Context context) {
        OfflineZipFileHelper offlineZipFileHelper = OfflineZipFileHelper.INSTANCE;
        File offlineUpdateDir = offlineZipFileHelper.getOfflineUpdateDir(context);
        File offlineDir = offlineZipFileHelper.getOfflineDir(context);
        String[] list = offlineUpdateDir.list();
        if (list != null) {
            if (!offlineDir.exists()) {
                offlineDir.mkdir();
            }
            for (String str : list) {
                File file = new File(offlineUpdateDir, str);
                File file2 = new File(offlineDir, str);
                StringBuilder sb = StringBuilderCache.get();
                sb.append(str);
                sb.append("_temp");
                File file3 = new File(offlineDir, StringBuilderCache.release(sb));
                try {
                    try {
                        if (file2.exists()) {
                            file2.renameTo(file3);
                        }
                        if (!file.renameTo(file2)) {
                            file3.renameTo(file2);
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.tt.m.off1.off6", "uselatres8", "java/lang/Exception", ProfileManager.VERSION);
                        BdpLogger.e("tma_OfflineZipUpdateManager", "useLatestResources", e);
                    }
                    IOUtils.delete(file);
                    IOUtils.delete(file3);
                } catch (Throwable th) {
                    IOUtils.delete(file);
                    IOUtils.delete(file3);
                    throw th;
                }
            }
        }
    }

    public final void unzipInternalOfflineZipIfNeeded(Context context) {
        if (getInternalOfflineZipVersion(context) == 16000201) {
            if (DebugUtil.DEBUGLOG) {
                BdpLogger.d("tma_OfflineZipUpdateManager", "don't need unzip internal offline zip");
                return;
            }
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(BuiltinFetcher.BUILTIN_DIR);
        sb.append(getZIP_FILE_SUFFIX());
        if (!IOUtils.isAssetsFileExist(context, StringBuilderCache.release(sb))) {
            if (DebugUtil.DEBUGLOG) {
                BdpLogger.d("tma_OfflineZipUpdateManager", "internal offline.zip does not exist");
                return;
            }
            return;
        }
        OfflineZipFileHelper offlineZipFileHelper = OfflineZipFileHelper.INSTANCE;
        File tempDir = offlineZipFileHelper.getTempDir(context, "internal_offline");
        File tempZipFile = offlineZipFileHelper.getTempZipFile(context, "internal_offline", BuiltinFetcher.BUILTIN_DIR);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(BuiltinFetcher.BUILTIN_DIR);
        sb2.append(getZIP_FILE_SUFFIX());
        IOUtils.copyAssets(context, StringBuilderCache.release(sb2), tempZipFile.getAbsolutePath());
        try {
            if (tempZipFile.exists()) {
                try {
                    IOUtils.unZipFolder(tempZipFile.getAbsolutePath(), tempDir.getAbsolutePath());
                    IOUtils.delete(tempZipFile);
                    File[] internalModules = new File(tempDir, BuiltinFetcher.BUILTIN_DIR).listFiles();
                    File offlineDir = offlineZipFileHelper.getOfflineDir(context);
                    if (!offlineDir.exists()) {
                        offlineDir.mkdir();
                    }
                    Intrinsics.checkNotNullExpressionValue(internalModules, "internalModules");
                    for (File file : internalModules) {
                        OfflineZipFileHelper offlineZipFileHelper2 = OfflineZipFileHelper.INSTANCE;
                        String name = file.getName();
                        Intrinsics.checkNotNullExpressionValue(name, "it.name");
                        File moduleDir = offlineZipFileHelper2.getModuleDir(context, name);
                        try {
                            try {
                                OfflineZipUpdateManager offlineZipUpdateManager = INSTANCE;
                                String name2 = file.getName();
                                Intrinsics.checkNotNullExpressionValue(name2, "it.name");
                                if (TextUtils.isEmpty(offlineZipUpdateManager.getSpecifiedOfflineModuleMd5(context, name2))) {
                                    IOUtils.delete(moduleDir);
                                    file.renameTo(moduleDir);
                                    if (DebugUtil.DEBUGLOG) {
                                        StringBuilder sb3 = StringBuilderCache.get();
                                        sb3.append("use internal ");
                                        sb3.append(file.getName());
                                        BdpLogger.d("tma_OfflineZipUpdateManager", StringBuilderCache.release(sb3));
                                    }
                                }
                            } catch (Exception e) {
                                CatcherTrace.reportThrowable(e, "c.tt.m.off1.off6", "unzint1offzifnee1", "java/lang/Exception", ProfileManager.VERSION);
                                BdpLogger.e("tma_OfflineZipUpdateManager", "unzipInternalOfflineZipIfNeeded", e);
                            }
                            IOUtils.delete(file);
                        } catch (Throwable th) {
                            IOUtils.delete(file);
                            throw th;
                        }
                    }
                } catch (Exception e2) {
                    CatcherTrace.reportThrowable(e2, "c.tt.m.off1.off6", "unzint1offzifnee1", "java/lang/Exception", ProfileManager.VERSION);
                    BdpLogger.e("tma_OfflineZipUpdateManager", "unzipInternalOfflineZipIfNeeded", e2);
                }
            }
            setInternalOfflineZipVersion(context, 16000201);
        } finally {
            IOUtils.delete(tempDir);
        }
    }

    public final Chain<Unit> getInitTask(Context context, String preloadId) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(preloadId, "preloadId");
        Chain<Object> chainCreate = Chain.Companion.create();
        chainCreate.postOnCPU();
        return chainCreate.map(new ALambdaS238S1100000_35(context, preloadId, 2));
    }

    public final void init(Context context, String preloadId) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(preloadId, "preloadId");
        getInitTask(context, preloadId).start();
    }

    public final void updateModule(Context context, ArrayList<OfflineZipEntity> entityList, OnOfflineZipUpdateResultListener onOfflineZipUpdateResultListener) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(entityList, "entityList");
        if (!entityList.isEmpty()) {
            Iterator<OfflineZipEntity> it = entityList.iterator();
            while (it.hasNext()) {
                OfflineZipEntity next = it.next();
                OfflineZipUpdateManager offlineZipUpdateManager = INSTANCE;
                String str = next.moduleName;
                Intrinsics.checkNotNullExpressionValue(str, "it.moduleName");
                OfflineZipUpdateTask taskWithModuleName = offlineZipUpdateManager.getTaskWithModuleName(str);
                if (taskWithModuleName == null) {
                    taskWithModuleName = new OfflineZipUpdateTask(next, OfflineZipUpdateTask.OfflineZipStatus.INIT);
                }
                if (onOfflineZipUpdateResultListener != null) {
                    taskWithModuleName.getListeners().add(onOfflineZipUpdateResultListener);
                }
                ConcurrentLinkedQueue<OfflineZipUpdateTask> concurrentLinkedQueue = mUpdateTasks;
                if (!concurrentLinkedQueue.contains(taskWithModuleName)) {
                    concurrentLinkedQueue.offer(taskWithModuleName);
                }
            }
            BdpPool.runOnAsyncIfMain((LifecycleOwner) null, BdpTask.TaskType.IO, new ALambdaS866S0100000_35(context, 422));
        }
    }
}
