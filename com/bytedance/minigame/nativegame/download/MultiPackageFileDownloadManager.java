package com.bytedance.minigame.nativegame.download;

import X.AbstractC481060Imz;
import X.C473420Iaf;
import X.C481050Imy;
import android.app.Application;
import com.bytedance.bdp.app.miniapp.pkg.app.MiniAppFileDao;
import com.bytedance.bdp.app.miniapp.pkg.app.MiniAppMetaInfo;
import com.bytedance.bdp.appbase.BdpBaseApp;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.bdptask.BdpTask;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.network.BdpFromSource;
import com.bytedance.bdp.appbase.network.BdpNetworkManager;
import com.bytedance.bdp.appbase.network.BdpRequestType;
import com.bytedance.bdp.appbase.network.download.BdpDownloadCallback;
import com.bytedance.bdp.appbase.network.download.BdpDownloadRequest;
import com.bytedance.bdp.appbase.network.download.BdpDownloadResponse;
import com.bytedance.bdp.bdpbase.util.ProcessUtil;
import com.bytedance.bdp.serviceapi.defaults.download.BdpDownloadFileTask;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.minigame.bdp.unitycontainer.launch.LaunchSchedulerListener;
import com.bytedance.minigame.common.UnityGameFileLockHelper;
import com.bytedance.minigame.merge.appbase.base.info.HostAppInfoUtil;
import com.bytedance.minigame.nativegame.downloader.config.SBundleInfo;
import com.bytedance.minigame.nativegame.downloader.config.SPackageInfo;
import com.bytedance.minigame.nativegame.pipeline.StarkLocations;
import com.bytedance.minigame.nativegame.util.UNZIPUtil;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.minigame.merge.miniapphost.ubasicbase.stark.common.engine.GameEngineVersion;
import com.minigame.merge.miniapphost.ubasicbase.stark.common.paths.ParentDir;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.io.File;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.internal.ALambdaS140S1200000_11;
import kotlin.jvm.internal.ALambdaS285S0300000_11;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class MultiPackageFileDownloadManager {
    public final String TAG;
    public final AtomicBoolean downLoadHasStart;
    public int downloadCount;
    public final Object fileLock;
    public List<FileInfo> filesInfo;
    public int hasDownloadCount;
    public final StarkLocations locations;
    public final Object lock;
    public final GameEngineVersion mGameEngineVersion;
    public MultiFileDownloadListener mListener;
    public final MiniAppFileDao mMiniAppFileDao;
    public final SPackageInfo mPkgsInfo;
    public volatile int mainPkgFileSize;
    public List<SBundleInfo> mainPkgFiles;
    public final Object progressLock;
    public long totalSize;
    public boolean unZipSuccess;
    public final AtomicBoolean unzipStart;

    public interface MultiFileDownloadListener {
        void onDownloadCancel(FileInfo fileInfo);

        void onDownloadFailed(FileInfo fileInfo, String str, Throwable th);

        void onDownloadProgress(int i, long j, long j2);

        void onDownloadStart(FileInfo fileInfo);

        void onDownloadSuccess(FileInfo fileInfo, String str, boolean z);

        void onUnZipFailed(LaunchSchedulerListener.UCResult uCResult);

        void onUnZipStart();

        void onUnZipSuccess(int i, long j);
    }

    public final MiniAppFileDao getMMiniAppFileDao() {
        return this.mMiniAppFileDao;
    }

    public final class MultiFileUnzipper {
        public final SBundleInfo bundleInfo;
        public final FileInfo fileInfo;
        public final /* synthetic */ MultiPackageFileDownloadManager this$0;

        public final void unZipFileInfoAndUpdateDownloadState() {
            Integer numValueOf;
            MultiFileDownloadListener multiFileDownloadListener;
            LaunchSchedulerListener.UCResult uCResultUnzipFiles = LaunchSchedulerListener.UCResult.UnzipSuccess;
            String str = this.this$0.TAG;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("unZipFileInfoAndUpdateDownloadState: ");
            sb.append(this.bundleInfo.getFilename());
            BdpLogger.i(str, StringBuilderCache.release(sb));
            if (this.this$0.unzipStart.compareAndSet(false, true) && (multiFileDownloadListener = this.this$0.mListener) != null) {
                multiFileDownloadListener.onUnZipStart();
            }
            if (this.this$0.mainPkgFileSize >= 2) {
                if (!this.bundleInfo.is_main_resource() && this.bundleInfo.getParent_dir_type() == ParentDir.LIBRARY) {
                    String str2 = this.this$0.TAG;
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("decompress start: ");
                    sb2.append(this.bundleInfo.getFilename());
                    BdpLogger.i(str2, StringBuilderCache.release(sb2));
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(this.bundleInfo);
                    uCResultUnzipFiles = UNZIPUtil.INSTANCE.unzipFiles(this.this$0.getMMiniAppFileDao(), arrayList);
                    String str3 = this.this$0.TAG;
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("decompress end:");
                    sb3.append(this.bundleInfo.getFilename());
                    sb3.append(" result:");
                    sb3.append(uCResultUnzipFiles);
                    BdpLogger.i(str3, StringBuilderCache.release(sb3));
                } else {
                    List<SBundleInfo> list = this.this$0.mainPkgFiles;
                    if (list != null) {
                        list.add(this.bundleInfo);
                    }
                    List<SBundleInfo> list2 = this.this$0.mainPkgFiles;
                    if (list2 != null && list2.size() == this.this$0.mainPkgFileSize) {
                        String str4 = this.this$0.TAG;
                        Object[] objArr = new Object[1];
                        StringBuilder sb4 = StringBuilderCache.get();
                        sb4.append("decompress start: ");
                        sb4.append(this.bundleInfo.getFilename());
                        sb4.append(", mainPkgFiles.size:");
                        List<SBundleInfo> list3 = this.this$0.mainPkgFiles;
                        if (list3 != null) {
                            numValueOf = Integer.valueOf(list3.size());
                        } else {
                            numValueOf = null;
                        }
                        sb4.append(numValueOf);
                        objArr[0] = StringBuilderCache.release(sb4);
                        BdpLogger.i(str4, objArr);
                        uCResultUnzipFiles = UNZIPUtil.INSTANCE.unzipFiles(this.this$0.getMMiniAppFileDao(), this.this$0.mainPkgFiles);
                        String str5 = this.this$0.TAG;
                        StringBuilder sb5 = StringBuilderCache.get();
                        sb5.append("decompress end: ");
                        sb5.append(this.bundleInfo.getFilename());
                        sb5.append(" result:");
                        sb5.append(uCResultUnzipFiles);
                        BdpLogger.i(str5, StringBuilderCache.release(sb5));
                    }
                }
            } else {
                String str6 = this.this$0.TAG;
                StringBuilder sb6 = StringBuilderCache.get();
                sb6.append("decompress start: ");
                sb6.append(this.bundleInfo.getFilename());
                BdpLogger.i(str6, StringBuilderCache.release(sb6));
                ArrayList arrayList2 = new ArrayList();
                arrayList2.add(this.bundleInfo);
                uCResultUnzipFiles = UNZIPUtil.INSTANCE.unzipFiles(this.this$0.getMMiniAppFileDao(), arrayList2);
                String str7 = this.this$0.TAG;
                StringBuilder sb7 = StringBuilderCache.get();
                sb7.append("decompress end:");
                sb7.append(this.bundleInfo.getFilename());
                sb7.append(" result:");
                sb7.append(uCResultUnzipFiles);
                BdpLogger.i(str7, StringBuilderCache.release(sb7));
            }
            updateFileState(uCResultUnzipFiles);
        }

        private final void updateFileState(LaunchSchedulerListener.UCResult uCResult) {
            MultiPackageFileDownloadManager multiPackageFileDownloadManager = this.this$0;
            synchronized (multiPackageFileDownloadManager.lock) {
                this.fileInfo.setHasDownLoad(true);
                if (uCResult != LaunchSchedulerListener.UCResult.UnzipSuccess) {
                    multiPackageFileDownloadManager.unZipSuccess = false;
                    MultiFileDownloadListener multiFileDownloadListener = multiPackageFileDownloadManager.mListener;
                    if (multiFileDownloadListener != null) {
                        multiFileDownloadListener.onUnZipFailed(uCResult);
                    }
                }
                Iterator<T> it = multiPackageFileDownloadManager.filesInfo.iterator();
                while (it.hasNext()) {
                    if (!((FileInfo) it.next()).getHasDownLoad()) {
                        return;
                    }
                }
                if (uCResult != LaunchSchedulerListener.UCResult.UnzipSuccess) {
                    MultiPackageFileDownloadManager multiPackageFileDownloadManager2 = this.this$0;
                    multiPackageFileDownloadManager2.unZipSuccess = false;
                    MultiFileDownloadListener multiFileDownloadListener2 = multiPackageFileDownloadManager2.mListener;
                    if (multiFileDownloadListener2 != null) {
                        multiFileDownloadListener2.onUnZipFailed(uCResult);
                    }
                }
                MultiPackageFileDownloadManager multiPackageFileDownloadManager3 = this.this$0;
                if (!multiPackageFileDownloadManager3.unZipSuccess) {
                    synchronized (multiPackageFileDownloadManager3.fileLock) {
                        BdpLogger.i(multiPackageFileDownloadManager3.TAG, "file notifyAll because unzip failed");
                        multiPackageFileDownloadManager3.fileLock.notifyAll();
                    }
                    return;
                }
                synchronized (multiPackageFileDownloadManager3.fileLock) {
                    BdpLogger.i(multiPackageFileDownloadManager3.TAG, "file notifyAll because succeed");
                    multiPackageFileDownloadManager3.fileLock.notifyAll();
                }
                C473420Iaf c473420IafLIZ = C473420Iaf.LJIIIZ.LIZ();
                if (c473420IafLIZ != null) {
                    c473420IafLIZ.LJFF("unzip_end");
                }
                MultiPackageFileDownloadManager multiPackageFileDownloadManager4 = this.this$0;
                MultiFileDownloadListener multiFileDownloadListener3 = multiPackageFileDownloadManager4.mListener;
                if (multiFileDownloadListener3 != null) {
                    multiFileDownloadListener3.onUnZipSuccess(multiPackageFileDownloadManager4.filesInfo.size(), this.this$0.totalSize);
                }
            }
        }

        public MultiFileUnzipper(MultiPackageFileDownloadManager multiPackageFileDownloadManager, FileInfo fileInfo, SBundleInfo bundleInfo) {
            Intrinsics.checkNotNullParameter(fileInfo, "fileInfo");
            Intrinsics.checkNotNullParameter(bundleInfo, "bundleInfo");
            this.this$0 = multiPackageFileDownloadManager;
            this.fileInfo = fileInfo;
            this.bundleInfo = bundleInfo;
        }
    }

    public final void notifyDownLoadStart(FileInfo fileInfo) {
        MultiFileDownloadListener multiFileDownloadListener;
        Intrinsics.checkNotNullParameter(fileInfo, "fileInfo");
        if (this.downLoadHasStart.compareAndSet(false, true) && (multiFileDownloadListener = this.mListener) != null) {
            multiFileDownloadListener.onDownloadStart(fileInfo);
        }
    }

    public final void makeDownLoadProgress(FileInfo fileInfo, long j) {
        long hasDownLoadSize;
        Intrinsics.checkNotNullParameter(fileInfo, "fileInfo");
        synchronized (this.progressLock) {
            fileInfo.setHasDownLoadSize(j);
            Iterator<T> it = this.filesInfo.iterator();
            hasDownLoadSize = 0;
            while (it.hasNext()) {
                hasDownLoadSize += ((FileInfo) it.next()).getHasDownLoadSize();
            }
        }
        MultiFileDownloadListener multiFileDownloadListener = this.mListener;
        if (multiFileDownloadListener != null) {
            long j2 = this.totalSize;
            multiFileDownloadListener.onDownloadProgress((int) ((100 * hasDownLoadSize) / j2), hasDownLoadSize, j2);
        }
    }

    public final void startDownload(String loadType, MultiFileDownloadListener multiFileDownloadListener) {
        Intrinsics.checkNotNullParameter(loadType, "loadType");
        this.mListener = multiFileDownloadListener;
        BdpTask.Builder builder = new BdpTask.Builder();
        builder.priority(BdpTask.Priority.V_HIGH);
        builder.taskType(BdpTask.TaskType.CPU);
        builder.nonCancel();
        builder.delayedMillis(0L);
        builder.trace("MultiPackageFileDownloadManager#startdownload");
        builder.runnable(new ALambdaS140S1200000_11(this, loadType, multiFileDownloadListener, 12));
        BdpPool.execute(builder.build());
    }

    public final void startDownloadInner(final String str, MultiFileDownloadListener multiFileDownloadListener) {
        Map<String, AbstractC481060Imz> map = C481050Imy.LIZ;
        GameEngineVersion gameEngineVersion = this.mGameEngineVersion;
        MiniAppMetaInfo miniAppMetaInfo = this.mMiniAppFileDao.metaInfo;
        String strLJIILIIL = C481050Imy.LJIILIIL(gameEngineVersion, miniAppMetaInfo.appId, miniAppMetaInfo.version, miniAppMetaInfo.getVersionType().name());
        String str2 = this.TAG;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("try to get lock:");
        sb.append(str);
        sb.append(" process: ");
        sb.append(ProcessUtil.getCurProcessName(HostAppInfoUtil.getHostApplication()));
        BdpLogger.i(str2, StringBuilderCache.release(sb));
        UnityGameFileLockHelper.lockToRun(strLJIILIIL, this.mMiniAppFileDao.metaInfo.appId, new Runnable() { // from class: com.bytedance.minigame.nativegame.download.MultiPackageFileDownloadManager.startDownloadInner.1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                int i;
                boolean z;
                int size;
                String str3 = MultiPackageFileDownloadManager.this.TAG;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("get lock:");
                sb2.append(str);
                sb2.append(" process: ");
                sb2.append(ProcessUtil.getCurProcessName(HostAppInfoUtil.getHostApplication()));
                BdpLogger.i(str3, StringBuilderCache.release(sb2));
                ArrayList arrayList = new ArrayList();
                MultiPackageFileDownloadManager multiPackageFileDownloadManager = MultiPackageFileDownloadManager.this;
                List<SBundleInfo> list = multiPackageFileDownloadManager.mPkgsInfo.bundles;
                if (list != null) {
                    i = 0;
                    z = false;
                    for (SBundleInfo sBundleInfo : list) {
                        if (sBundleInfo.shouldDownloadByUseFile()) {
                            if (sBundleInfo.is_main_resource() || sBundleInfo.getParent_dir_type() != ParentDir.LIBRARY) {
                                multiPackageFileDownloadManager.mainPkgFileSize++;
                                z = true;
                            }
                            arrayList.add(sBundleInfo);
                            i++;
                        }
                    }
                } else {
                    i = 0;
                    z = false;
                }
                List<SBundleInfo> list2 = MultiPackageFileDownloadManager.this.mPkgsInfo.bundles;
                if (list2 != null) {
                    size = list2.size() - i;
                } else {
                    size = 0;
                }
                MultiPackageFileDownloadManager.this.locations.putDownloadInfo(i, size, z);
                if (MultiPackageFileDownloadManager.this.mainPkgFileSize >= 2) {
                    MultiPackageFileDownloadManager.this.mainPkgFiles = Collections.synchronizedList(new ArrayList());
                }
                MultiPackageFileDownloadManager multiPackageFileDownloadManager2 = MultiPackageFileDownloadManager.this;
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    SBundleInfo sBundleInfo2 = (SBundleInfo) it.next();
                    multiPackageFileDownloadManager2.totalSize += sBundleInfo2.getSize();
                    multiPackageFileDownloadManager2.downloadCount++;
                    FileInfo fileInfo = new FileInfo(sBundleInfo2.getDownload_link(), sBundleInfo2.getMd5(), sBundleInfo2.saveFolder(), sBundleInfo2.compatSaveFileName(), 0L, false);
                    multiPackageFileDownloadManager2.filesInfo.add(fileInfo);
                    BdpPool.execute(new ALambdaS285S0300000_11(sBundleInfo2, multiPackageFileDownloadManager2, fileInfo, 20));
                }
                if (arrayList.size() > 0) {
                    MultiPackageFileDownloadManager multiPackageFileDownloadManager3 = MultiPackageFileDownloadManager.this;
                    synchronized (multiPackageFileDownloadManager3.fileLock) {
                        try {
                            BdpLogger.i(multiPackageFileDownloadManager3.TAG, "file wait start");
                            multiPackageFileDownloadManager3.fileLock.wait();
                        } catch (InterruptedException e) {
                            CatcherTrace.reportThrowable(e, "c.b.mi.nat.do.MultiPackageFileDownloadManager$startDownloadInner$1", "ru", "java/lang/InterruptedException", ProfileManager.VERSION);
                            String str4 = multiPackageFileDownloadManager3.TAG;
                            StringBuilder sb3 = StringBuilderCache.get();
                            sb3.append("fileLock wait error:");
                            sb3.append(e.getMessage());
                            BdpLogger.e(str4, StringBuilderCache.release(sb3));
                        }
                    }
                    return;
                }
                BdpLogger.i(MultiPackageFileDownloadManager.this.TAG, "包已预下载完成：直接启动游戏");
                MultiFileDownloadListener multiFileDownloadListener2 = MultiPackageFileDownloadManager.this.mListener;
                if (multiFileDownloadListener2 != null) {
                    multiFileDownloadListener2.onUnZipStart();
                }
                MultiPackageFileDownloadManager multiPackageFileDownloadManager4 = MultiPackageFileDownloadManager.this;
                MultiFileDownloadListener multiFileDownloadListener3 = multiPackageFileDownloadManager4.mListener;
                if (multiFileDownloadListener3 != null) {
                    multiFileDownloadListener3.onUnZipSuccess(0, multiPackageFileDownloadManager4.totalSize);
                }
            }
        });
    }

    public final int bdpDownLoadTask(final FileInfo fileInfo, final SBundleInfo sBundleInfo) {
        boolean z;
        String str = this.TAG;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("bdpDownLoadTask start download:");
        sb.append(fileInfo.getDownloadUrl());
        BdpLogger.i(str, StringBuilderCache.release(sb));
        String saveFileName = fileInfo.getSaveFileName();
        if (saveFileName == null || saveFileName.length() == 0) {
            saveFileName = BdpDownloadFileTask.genFileName(fileInfo.getDownloadUrl());
            Intrinsics.checkNotNullExpressionValue(saveFileName, "genFileName(fileInfo.downloadUrl)");
        }
        String savePathDir = fileInfo.getSavePathDir();
        if (savePathDir != null && savePathDir.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        if (!z && saveFileName != null && saveFileName.length() != 0) {
            final String absolutePath = new File(fileInfo.getSavePathDir(), saveFileName).getAbsolutePath();
            if (absolutePath == null) {
                absolutePath = "";
            }
            if (absolutePath.length() == 0) {
                synchronized (this.fileLock) {
                    BdpLogger.i(this.TAG, "file notifyAll because failed");
                    this.fileLock.notifyAll();
                }
                MultiFileDownloadListener multiFileDownloadListener = this.mListener;
                if (multiFileDownloadListener != null) {
                    multiFileDownloadListener.onDownloadFailed(fileInfo, "file path is invalid", null);
                }
                return -1;
            }
            BdpDownloadRequest.Builder builder = new BdpDownloadRequest.Builder(null, BdpFromSource.unity_pkg);
            builder.url(fileInfo.getDownloadUrl());
            builder.requestLibType(BdpRequestType.OK);
            builder.targetFile(new File(fileInfo.getSavePathDir(), saveFileName));
            builder.enableHttp2(false);
            builder.httpDns(false);
            builder.progressInterval(500L);
            BdpDownloadRequest bdpDownloadRequestBuild = builder.build();
            BdpNetworkManager.Companion companion = BdpNetworkManager.Companion;
            Application application = BdpBaseApp.getApplication();
            Intrinsics.checkNotNullExpressionValue(application, "getApplication()");
            return companion.with(application).queueDownload(bdpDownloadRequestBuild, new BdpDownloadCallback() { // from class: com.bytedance.minigame.nativegame.download.MultiPackageFileDownloadManager.bdpDownLoadTask.3
                @Override // com.bytedance.bdp.appbase.network.download.BdpDownloadCallback
                public void onStart(int i) {
                    MultiPackageFileDownloadManager.this.notifyDownLoadStart(fileInfo);
                    String str2 = MultiPackageFileDownloadManager.this.TAG;
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("onDownloadStart:");
                    sb2.append(absolutePath);
                    BdpLogger.i(str2, StringBuilderCache.release(sb2));
                }

                @Override // com.bytedance.bdp.appbase.network.download.BdpDownloadCallback
                public void onCancel(int i, BdpDownloadRequest request) {
                    Intrinsics.checkNotNullParameter(request, "request");
                    String str2 = MultiPackageFileDownloadManager.this.TAG;
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("onDownloadCanceled:");
                    sb2.append(absolutePath);
                    BdpLogger.i(str2, StringBuilderCache.release(sb2));
                    MultiPackageFileDownloadManager multiPackageFileDownloadManager = MultiPackageFileDownloadManager.this;
                    synchronized (multiPackageFileDownloadManager.fileLock) {
                        BdpLogger.i(multiPackageFileDownloadManager.TAG, "file notifyAll because cancel");
                        multiPackageFileDownloadManager.fileLock.notifyAll();
                    }
                    MultiFileDownloadListener multiFileDownloadListener2 = MultiPackageFileDownloadManager.this.mListener;
                    if (multiFileDownloadListener2 != null) {
                        multiFileDownloadListener2.onDownloadCancel(fileInfo);
                    }
                }

                @Override // com.bytedance.bdp.appbase.network.download.BdpDownloadCallback
                public void onProgress(int i, long j, long j2) {
                    MultiPackageFileDownloadManager.this.makeDownLoadProgress(fileInfo, j);
                }

                @Override // com.bytedance.bdp.appbase.network.download.BdpDownloadCallback
                public void onFinish(int i, BdpDownloadRequest request, BdpDownloadResponse response) {
                    C473420Iaf c473420IafLIZ;
                    Intrinsics.checkNotNullParameter(request, "request");
                    Intrinsics.checkNotNullParameter(response, "response");
                    boolean z2 = false;
                    if (response.isSuccessful()) {
                        String str2 = MultiPackageFileDownloadManager.this.TAG;
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("download success:");
                        sb2.append(fileInfo.getDownloadUrl());
                        BdpLogger.i(str2, StringBuilderCache.release(sb2));
                        MultiPackageFileDownloadManager multiPackageFileDownloadManager = MultiPackageFileDownloadManager.this;
                        int i2 = multiPackageFileDownloadManager.hasDownloadCount + 1;
                        multiPackageFileDownloadManager.hasDownloadCount = i2;
                        MultiFileDownloadListener multiFileDownloadListener2 = multiPackageFileDownloadManager.mListener;
                        if (multiFileDownloadListener2 != null) {
                            FileInfo fileInfo2 = fileInfo;
                            String str3 = absolutePath;
                            if (i2 == multiPackageFileDownloadManager.downloadCount) {
                                z2 = true;
                            }
                            multiFileDownloadListener2.onDownloadSuccess(fileInfo2, str3, z2);
                        }
                        if (MultiPackageFileDownloadManager.this.hasDownloadCount == 1 && (c473420IafLIZ = C473420Iaf.LJIIIZ.LIZ()) != null) {
                            c473420IafLIZ.LJFF("unzip_start");
                        }
                        BdpPool.runOnAsyncIfMain(new ALambdaS285S0300000_11(MultiPackageFileDownloadManager.this, fileInfo, sBundleInfo, 19));
                        return;
                    }
                    String str4 = MultiPackageFileDownloadManager.this.TAG;
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("onDownloadFailed:");
                    sb3.append(absolutePath);
                    sb3.append(" message:");
                    sb3.append(response.getMessage());
                    BdpLogger.i(str4, StringBuilderCache.release(sb3));
                    MultiPackageFileDownloadManager multiPackageFileDownloadManager2 = MultiPackageFileDownloadManager.this;
                    synchronized (multiPackageFileDownloadManager2.fileLock) {
                        BdpLogger.i(multiPackageFileDownloadManager2.TAG, "file notifyAll because failed");
                        multiPackageFileDownloadManager2.fileLock.notifyAll();
                    }
                    MultiFileDownloadListener multiFileDownloadListener3 = MultiPackageFileDownloadManager.this.mListener;
                    if (multiFileDownloadListener3 == null) {
                        return;
                    }
                    multiFileDownloadListener3.onDownloadFailed(fileInfo, response.getMessage(), response.getThrowable());
                }
            });
        }
        synchronized (this.fileLock) {
            BdpLogger.i(this.TAG, "file notifyAll because failed");
            this.fileLock.notifyAll();
        }
        MultiFileDownloadListener multiFileDownloadListener2 = this.mListener;
        if (multiFileDownloadListener2 != null) {
            multiFileDownloadListener2.onDownloadFailed(fileInfo, "saveDir or fileName is invalid", null);
        }
        return -1;
    }

    public MultiPackageFileDownloadManager(SPackageInfo mPkgsInfo, StarkLocations locations, MiniAppFileDao mMiniAppFileDao, GameEngineVersion mGameEngineVersion) {
        Intrinsics.checkNotNullParameter(mPkgsInfo, "mPkgsInfo");
        Intrinsics.checkNotNullParameter(locations, "locations");
        Intrinsics.checkNotNullParameter(mMiniAppFileDao, "mMiniAppFileDao");
        Intrinsics.checkNotNullParameter(mGameEngineVersion, "mGameEngineVersion");
        this.mPkgsInfo = mPkgsInfo;
        this.locations = locations;
        this.mMiniAppFileDao = mMiniAppFileDao;
        this.mGameEngineVersion = mGameEngineVersion;
        this.TAG = "MultiFileManager";
        this.lock = new Object();
        this.progressLock = new Object();
        this.fileLock = new Object();
        this.downLoadHasStart = new AtomicBoolean(false);
        this.unzipStart = new AtomicBoolean(false);
        this.filesInfo = new ArrayList();
        this.unZipSuccess = true;
    }
}
