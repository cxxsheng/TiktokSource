package com.ss.android.socialbase.downloader.downloader;

import android.content.Intent;
import android.util.Pair;
import android.util.SparseArray;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.socialbase.downloader.cleaner.Cleaner;
import com.ss.android.socialbase.downloader.constants.ListenerType;
import com.ss.android.socialbase.downloader.depend.IDownloadCacheSyncStatusListener;
import com.ss.android.socialbase.downloader.depend.IDownloadFileUriProvider;
import com.ss.android.socialbase.downloader.depend.IDownloadListener;
import com.ss.android.socialbase.downloader.depend.IDownloadMonitorDepend;
import com.ss.android.socialbase.downloader.depend.IDownloadNotificationEventListener;
import com.ss.android.socialbase.downloader.depend.IDownloaderProcessConnectedListener;
import com.ss.android.socialbase.downloader.depend.INotificationClickCallback;
import com.ss.android.socialbase.downloader.exception.BaseException;
import com.ss.android.socialbase.downloader.impls.DownloadHandleService;
import com.ss.android.socialbase.downloader.impls.DownloadProxy;
import com.ss.android.socialbase.downloader.model.DownloadInfo;
import com.ss.android.socialbase.downloader.model.DownloadTask;
import com.ss.android.socialbase.downloader.monitor.DownloadMonitorHelper;
import com.ss.android.socialbase.downloader.utils.DownloadHelper;
import com.ss.android.socialbase.downloader.utils.DownloadUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;

/* loaded from: classes35.dex */
public class DownloadProcessDispatcher {
    public static volatile DownloadProcessDispatcher instance;
    public volatile SparseArray<Boolean> independentMap = new SparseArray<>();
    public volatile List<IDownloaderProcessConnectedListener> processConnectedListeners = new ArrayList();

    public boolean isHttpServiceInit() {
        return DownloadComponentManager.isHttpServiceInit();
    }

    public boolean isDownloadCacheSyncSuccess() {
        IDownloadProxy iDownloadProxy = DownloadProxy.get(false);
        if (iDownloadProxy == null) {
            return false;
        }
        return iDownloadProxy.isDownloadCacheSyncSuccess();
    }

    public static DownloadProcessDispatcher getInstance() {
        if (instance == null) {
            synchronized (DownloadProcessDispatcher.class) {
                instance = new DownloadProcessDispatcher();
            }
        }
        return instance;
    }

    public void dispatchDownloaderProcessConnectedEvent() {
        synchronized (this.processConnectedListeners) {
            for (IDownloaderProcessConnectedListener iDownloaderProcessConnectedListener : this.processConnectedListeners) {
                if (iDownloaderProcessConnectedListener != null) {
                    iDownloaderProcessConnectedListener.onConnected();
                }
            }
        }
    }

    public void pauseAll() {
        IDownloadProxy iDownloadProxy;
        IDownloadProxy iDownloadProxy2 = DownloadProxy.get(false);
        if (iDownloadProxy2 != null) {
            iDownloadProxy2.pauseAll();
        }
        if (!DownloadUtils.optimizeMultiProcess() && (iDownloadProxy = DownloadProxy.get(true)) != null) {
            iDownloadProxy.pauseAll();
        }
    }

    public List<DownloadInfo> getAllDownloadInfo() {
        List<DownloadInfo> allDownloadInfo;
        IDownloadProxy iDownloadProxy;
        IDownloadProxy iDownloadProxy2 = DownloadProxy.get(false);
        List<DownloadInfo> allDownloadInfo2 = null;
        if (iDownloadProxy2 != null) {
            allDownloadInfo = iDownloadProxy2.getAllDownloadInfo();
        } else {
            allDownloadInfo = null;
        }
        if (!DownloadUtils.optimizeMultiProcess() && (iDownloadProxy = DownloadProxy.get(true)) != null) {
            allDownloadInfo2 = iDownloadProxy.getAllDownloadInfo();
        }
        return handleDownloadInfos(allDownloadInfo, allDownloadInfo2);
    }

    public void registerDownloadCacheSyncListener(IDownloadCacheSyncStatusListener iDownloadCacheSyncStatusListener) {
        DownloadComponentManager.registerDownloadCacheSyncListener(iDownloadCacheSyncStatusListener);
    }

    public void unRegisterDownloadCacheSyncListener(IDownloadCacheSyncStatusListener iDownloadCacheSyncStatusListener) {
        DownloadComponentManager.unRegisterDownloadCacheSyncListener(iDownloadCacheSyncStatusListener);
    }

    public boolean canResume(int i) {
        IDownloadProxy downloadHandler = getDownloadHandler(i);
        if (downloadHandler == null) {
            return false;
        }
        return downloadHandler.canResume(i);
    }

    public IDownloadFileUriProvider getDownloadFileUriProvider(int i) {
        IDownloadProxy downloadHandler = getDownloadHandler(i);
        if (downloadHandler == null) {
            return null;
        }
        return downloadHandler.getDownloadFileUriProvider(i);
    }

    public List<DownloadInfo> getDownloadInfosBySavePath(String str) {
        IDownloadProxy iDownloadProxy = DownloadProxy.get(false);
        if (iDownloadProxy == null) {
            return null;
        }
        return iDownloadProxy.getDownloadInfosBySavePath(str);
    }

    public IDownloadNotificationEventListener getDownloadNotificationEventListener(int i) {
        IDownloadProxy downloadHandler = getDownloadHandler(i);
        if (downloadHandler == null) {
            return null;
        }
        return downloadHandler.getDownloadNotificationEventListener(i);
    }

    public Map<String, Pair<Integer, Long>> getInstalledTimeStampBySavePath(String str) {
        IDownloadProxy iDownloadProxy = DownloadProxy.get(false);
        if (iDownloadProxy == null) {
            return null;
        }
        return iDownloadProxy.getInstalledTimeStampBySavePath(str);
    }

    public INotificationClickCallback getNotificationClickCallback(int i) {
        IDownloadProxy downloadHandler = getDownloadHandler(i);
        if (downloadHandler == null) {
            return null;
        }
        return downloadHandler.getNotificationClickCallback(i);
    }

    public int getStatus(int i) {
        IDownloadProxy downloadHandler = getDownloadHandler(i);
        if (downloadHandler == null) {
            return 0;
        }
        return downloadHandler.getStatus(i);
    }

    public boolean isDownloading(int i) {
        IDownloadProxy downloadHandler = getDownloadHandler(i);
        if (downloadHandler == null) {
            return false;
        }
        return downloadHandler.isDownloading(i);
    }

    public void pause(int i) {
        IDownloadProxy downloadHandler = getDownloadHandler(i);
        if (downloadHandler == null) {
            return;
        }
        downloadHandler.pause(i, false);
    }

    public void restart(int i) {
        IDownloadProxy downloadHandler = getDownloadHandler(i);
        if (downloadHandler == null) {
            return;
        }
        downloadHandler.restart(i);
    }

    public void resume(int i) {
        IDownloadProxy downloadHandler = getDownloadHandler(i);
        if (downloadHandler == null) {
            return;
        }
        downloadHandler.resume(i);
    }

    public long getCurBytes(int i) {
        IDownloadProxy downloadHandler = getDownloadHandler(i);
        if (downloadHandler != null && !Cleaner.getInstance().isExistInCleanSet(i)) {
            return downloadHandler.getCurBytes(i);
        }
        return 0L;
    }

    public IDownloadProxy getDownloadHandler(int i) {
        boolean z = true;
        if (getDownloadWithIndependentProcessStatus(i) != 1 || DownloadHelper.isDownloaderProcess()) {
            z = false;
        }
        return DownloadProxy.get(z);
    }

    public synchronized int getDownloadWithIndependentProcessStatusInner(int i) {
        if (this.independentMap.get(i) == null) {
            return -1;
        }
        return this.independentMap.get(i).booleanValue() ? 1 : 0;
    }

    public boolean isDownloadSuccessAndFileNotExist(DownloadInfo downloadInfo) {
        IDownloadProxy downloadHandler;
        if (downloadInfo == null || (downloadHandler = getDownloadHandler(downloadInfo.getId())) == null) {
            return false;
        }
        return downloadHandler.isDownloadSuccessAndFileNotExist(downloadInfo);
    }

    public void recordTaskProcessIndependent(int i) {
        if (i == 0) {
            return;
        }
        setDownloadIndependentProcessStatus(i, true);
        IDownloadProxy iDownloadProxy = DownloadProxy.get(true);
        if (iDownloadProxy == null) {
            return;
        }
        iDownloadProxy.startService();
    }

    public void restartAllFailedDownloadTasks(List<String> list) {
        IDownloadProxy iDownloadProxy;
        IDownloadProxy iDownloadProxy2 = DownloadProxy.get(false);
        if (iDownloadProxy2 != null) {
            iDownloadProxy2.restartAllFailedDownloadTasks(list);
        }
        if (!DownloadUtils.optimizeMultiProcess() && (iDownloadProxy = DownloadProxy.get(true)) != null) {
            iDownloadProxy.restartAllFailedDownloadTasks(list);
        }
    }

    public void restartAllPauseReserveOnWifiDownloadTasks(List<String> list) {
        IDownloadProxy iDownloadProxy;
        IDownloadProxy iDownloadProxy2 = DownloadProxy.get(false);
        if (iDownloadProxy2 != null) {
            iDownloadProxy2.restartAllPauseReserveOnWifiDownloadTasks(list);
        }
        if (!DownloadUtils.optimizeMultiProcess() && (iDownloadProxy = DownloadProxy.get(true)) != null) {
            iDownloadProxy.restartAllPauseReserveOnWifiDownloadTasks(list);
        }
    }

    public void setLogLevel(int i) {
        IDownloadProxy iDownloadProxy;
        IDownloadProxy iDownloadProxy2 = DownloadProxy.get(false);
        if (iDownloadProxy2 != null) {
            iDownloadProxy2.setLogLevel(i);
        }
        if (!DownloadUtils.optimizeMultiProcess() && (iDownloadProxy = DownloadProxy.get(true)) != null) {
            iDownloadProxy.setLogLevel(i);
        }
    }

    public void unRegisterDownloaderProcessConnectedListener(IDownloaderProcessConnectedListener iDownloaderProcessConnectedListener) {
        if (iDownloaderProcessConnectedListener == null) {
            return;
        }
        synchronized (this.processConnectedListeners) {
            if (this.processConnectedListeners.contains(iDownloaderProcessConnectedListener)) {
                this.processConnectedListeners.remove(iDownloaderProcessConnectedListener);
            }
        }
    }

    public DownloadInfo getDownloadInfo(int i) {
        IDownloadProxy downloadHandler = getDownloadHandler(i);
        if (downloadHandler == null || Cleaner.getInstance().isExistInCleanSet(i)) {
            return null;
        }
        return downloadHandler.getDownloadInfo(i);
    }

    public List<DownloadInfo> getDownloadInfosByFileExtension(String str) {
        List<DownloadInfo> downloadInfosByFileExtension;
        IDownloadProxy iDownloadProxy;
        IDownloadProxy iDownloadProxy2 = DownloadProxy.get(false);
        List<DownloadInfo> downloadInfosByFileExtension2 = null;
        if (iDownloadProxy2 != null) {
            downloadInfosByFileExtension = iDownloadProxy2.getDownloadInfosByFileExtension(str);
        } else {
            downloadInfosByFileExtension = null;
        }
        if (!DownloadUtils.optimizeMultiProcess() && (iDownloadProxy = DownloadProxy.get(true)) != null) {
            downloadInfosByFileExtension2 = iDownloadProxy.getDownloadInfosByFileExtension(str);
        }
        return handleDownloadInfos(downloadInfosByFileExtension, downloadInfosByFileExtension2);
    }

    public List<DownloadInfo> getDownloadInfosByMonitorScene(List<String> list) {
        List<DownloadInfo> downloadInfosByMonitorScene;
        IDownloadProxy iDownloadProxy;
        IDownloadProxy iDownloadProxy2 = DownloadProxy.get(false);
        List<DownloadInfo> downloadInfosByMonitorScene2 = null;
        if (iDownloadProxy2 != null) {
            downloadInfosByMonitorScene = iDownloadProxy2.getDownloadInfosByMonitorScene(list);
        } else {
            downloadInfosByMonitorScene = null;
        }
        if (!DownloadUtils.optimizeMultiProcess() && (iDownloadProxy = DownloadProxy.get(true)) != null) {
            downloadInfosByMonitorScene2 = iDownloadProxy.getDownloadInfosByMonitorScene(list);
        }
        return handleDownloadInfos(downloadInfosByMonitorScene, downloadInfosByMonitorScene2);
    }

    public int getDownloadWithIndependentProcessStatus(int i) {
        if (DownloadComponentManager.supportMultiProc() && !DownloadUtils.optimizeMultiProcess()) {
            if (!DownloadHelper.isDownloaderProcess() && DownloadProxy.get(true).isServiceAlive()) {
                return DownloadProxy.get(true).getDownloadWithIndependentProcessStatus(i);
            }
            return getDownloadWithIndependentProcessStatusInner(i);
        }
        return -1;
    }

    public List<DownloadInfo> getDownloadingDownloadInfosWithMimeType(String str) {
        List<DownloadInfo> downloadingDownloadInfosWithMimeType;
        IDownloadProxy iDownloadProxy;
        IDownloadProxy iDownloadProxy2 = DownloadProxy.get(false);
        List<DownloadInfo> downloadingDownloadInfosWithMimeType2 = null;
        if (iDownloadProxy2 != null) {
            downloadingDownloadInfosWithMimeType = iDownloadProxy2.getDownloadingDownloadInfosWithMimeType(str);
        } else {
            downloadingDownloadInfosWithMimeType = null;
        }
        if (!DownloadUtils.optimizeMultiProcess() && (iDownloadProxy = DownloadProxy.get(true)) != null) {
            downloadingDownloadInfosWithMimeType2 = iDownloadProxy.getDownloadingDownloadInfosWithMimeType(str);
        }
        return handleDownloadInfos(downloadingDownloadInfosWithMimeType, downloadingDownloadInfosWithMimeType2);
    }

    public List<DownloadInfo> getSuccessedDownloadInfosWithMimeType(String str) {
        List<DownloadInfo> successedDownloadInfosWithMimeType;
        IDownloadProxy iDownloadProxy;
        IDownloadProxy iDownloadProxy2 = DownloadProxy.get(false);
        List<DownloadInfo> successedDownloadInfosWithMimeType2 = null;
        if (iDownloadProxy2 != null) {
            successedDownloadInfosWithMimeType = iDownloadProxy2.getSuccessedDownloadInfosWithMimeType(str);
        } else {
            successedDownloadInfosWithMimeType = null;
        }
        if (!DownloadUtils.optimizeMultiProcess() && (iDownloadProxy = DownloadProxy.get(true)) != null) {
            successedDownloadInfosWithMimeType2 = iDownloadProxy.getSuccessedDownloadInfosWithMimeType(str);
        }
        return handleDownloadInfos(successedDownloadInfosWithMimeType, successedDownloadInfosWithMimeType2);
    }

    public List<DownloadInfo> getUnCompletedDownloadInfosWithMimeType(String str) {
        List<DownloadInfo> unCompletedDownloadInfosWithMimeType;
        IDownloadProxy iDownloadProxy;
        IDownloadProxy iDownloadProxy2 = DownloadProxy.get(false);
        List<DownloadInfo> unCompletedDownloadInfosWithMimeType2 = null;
        if (iDownloadProxy2 != null) {
            unCompletedDownloadInfosWithMimeType = iDownloadProxy2.getUnCompletedDownloadInfosWithMimeType(str);
        } else {
            unCompletedDownloadInfosWithMimeType = null;
        }
        if (!DownloadUtils.optimizeMultiProcess() && (iDownloadProxy = DownloadProxy.get(true)) != null) {
            unCompletedDownloadInfosWithMimeType2 = iDownloadProxy.getUnCompletedDownloadInfosWithMimeType(str);
        }
        return handleDownloadInfos(unCompletedDownloadInfosWithMimeType, unCompletedDownloadInfosWithMimeType2);
    }

    public void registerDownloaderProcessConnectedListener(IDownloaderProcessConnectedListener iDownloaderProcessConnectedListener) {
        if (iDownloaderProcessConnectedListener == null) {
            return;
        }
        if (DownloadHelper.isDownloaderProcess()) {
            iDownloaderProcessConnectedListener.onConnected();
            return;
        }
        if (DownloadProxy.get(true).isServiceAlive()) {
            iDownloaderProcessConnectedListener.onConnected();
        }
        synchronized (this.processConnectedListeners) {
            if (!this.processConnectedListeners.contains(iDownloaderProcessConnectedListener)) {
                this.processConnectedListeners.add(iDownloaderProcessConnectedListener);
            }
        }
    }

    public List<DownloadInfo> getDownloadInfoList(String str) {
        List<DownloadInfo> downloadInfoList;
        List<DownloadInfo> downloadInfoList2 = DownloadProxy.get(false).getDownloadInfoList(str);
        if (!DownloadUtils.optimizeMultiProcess()) {
            downloadInfoList = DownloadProxy.get(true).getDownloadInfoList(str);
        } else {
            downloadInfoList = null;
        }
        if (downloadInfoList2 == null) {
            if (downloadInfoList == null) {
                return null;
            }
        } else {
            Iterator<DownloadInfo> it = downloadInfoList2.iterator();
            while (it.hasNext()) {
                if (Cleaner.getInstance().isExistInCleanSet(it.next().getId())) {
                    it.remove();
                }
            }
            if (downloadInfoList != null) {
            }
            return handleDownloadInfos(downloadInfoList2, downloadInfoList);
        }
        Iterator<DownloadInfo> it2 = downloadInfoList.iterator();
        while (it2.hasNext()) {
            if (Cleaner.getInstance().isExistInCleanSet(it2.next().getId())) {
                it2.remove();
            }
        }
        return handleDownloadInfos(downloadInfoList2, downloadInfoList);
    }

    public void tryDownload(final DownloadTask downloadTask) {
        int status;
        final IDownloadProxy downloadHandler = getDownloadHandler(downloadTask);
        if (downloadHandler == null) {
            if (downloadTask != null) {
                IDownloadMonitorDepend monitorDepend = downloadTask.getMonitorDepend();
                DownloadInfo downloadInfo = downloadTask.getDownloadInfo();
                BaseException baseException = new BaseException(1003, "tryDownload but getDownloadHandler failed");
                if (downloadTask.getDownloadInfo() != null) {
                    status = downloadTask.getDownloadInfo().getStatus();
                } else {
                    status = 0;
                }
                DownloadMonitorHelper.monitorSendWithTaskMonitor(monitorDepend, downloadInfo, baseException, status);
                return;
            }
            return;
        }
        Cleaner.getInstance().removeFromCleanSet(downloadTask.getDownloadId());
        if (downloadTask.isNeedDelayForCacheSync()) {
            DownloadComponentManager.submitScheduleTask(new Runnable() { // from class: com.ss.android.socialbase.downloader.downloader.DownloadProcessDispatcher.1
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public void run() {
                    downloadHandler.tryDownload(downloadTask);
                }
            }, 500L, TimeUnit.MILLISECONDS);
        } else {
            downloadHandler.tryDownload(downloadTask);
        }
    }

    private IDownloadProxy getDownloadHandler(DownloadTask downloadTask) {
        DownloadInfo downloadInfo;
        boolean z;
        if (downloadTask == null || (downloadInfo = downloadTask.getDownloadInfo()) == null) {
            return null;
        }
        boolean z2 = false;
        if (!downloadInfo.isFastDownload() && !downloadInfo.isNeedCurrentProcess() && !DownloadUtils.optimizeMultiProcess()) {
            boolean zIsNeedIndependentProcess = downloadInfo.isNeedIndependentProcess();
            if (DownloadHelper.isDownloaderProcess() || !DownloadHelper.isMainProcess()) {
                zIsNeedIndependentProcess = true;
            }
            int downloadWithIndependentProcessStatus = getDownloadWithIndependentProcessStatus(downloadInfo.getId());
            if (downloadWithIndependentProcessStatus >= 0 && downloadWithIndependentProcessStatus != zIsNeedIndependentProcess) {
                try {
                    if (downloadWithIndependentProcessStatus == 1) {
                        if (DownloadHelper.isMainProcess()) {
                            DownloadProxy.get(true).pause(downloadInfo.getId(), true);
                            DownloadInfo downloadInfo2 = DownloadProxy.get(true).getDownloadInfo(downloadInfo.getId());
                            if (downloadInfo2 != null) {
                                DownloadProxy.get(false).syncDownloadInfo(downloadInfo2);
                            }
                        }
                    } else if (DownloadHelper.isMainProcess()) {
                        DownloadProxy.get(false).pause(downloadInfo.getId(), true);
                    } else {
                        downloadTask.setNeedDelayForCacheSync(true);
                        DownloadProxy.get(true).dispatchProcessCallback(1, downloadInfo.getId());
                    }
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.soc26.dow.dow.DownloadProcessDispatcher", "getDownloadHandler", "java/lang/Throwable", ProfileManager.VERSION);
                }
            }
            int id = downloadInfo.getId();
            if (zIsNeedIndependentProcess) {
                z = true;
            } else {
                z = false;
            }
            setDownloadWithIndependentProcessStatus(id, z);
            if (zIsNeedIndependentProcess) {
                z2 = true;
            }
            return DownloadProxy.get(z2);
        }
        return DownloadProxy.get(false);
    }

    public int getDownloadId(String str, String str2) {
        return DownloadComponentManager.getDownloadId(str, str2);
    }

    public void clearDownloadData(int i, boolean z) {
        IDownloadProxy downloadHandler = getDownloadHandler(i);
        if (downloadHandler == null) {
            return;
        }
        downloadHandler.clearDownloadData(i, z, true);
    }

    public void setDownloadNotificationEventListener(int i, IDownloadNotificationEventListener iDownloadNotificationEventListener) {
        IDownloadProxy downloadHandler = getDownloadHandler(i);
        if (downloadHandler == null) {
            return;
        }
        downloadHandler.setDownloadNotificationEventListener(i, iDownloadNotificationEventListener);
    }

    public DownloadInfo getDownloadInfo(String str, String str2) {
        IDownloadProxy downloadHandler;
        int downloadId = getDownloadId(str, str2);
        if (Cleaner.getInstance().isExistInCleanSet(downloadId) || (downloadHandler = getDownloadHandler(downloadId)) == null) {
            return null;
        }
        return downloadHandler.getDownloadInfo(downloadId);
    }

    public synchronized void setDownloadIndependentProcessStatus(int i, boolean z) {
        Boolean bool;
        SparseArray<Boolean> sparseArray = this.independentMap;
        if (z) {
            bool = Boolean.TRUE;
        } else {
            bool = Boolean.FALSE;
        }
        sparseArray.put(i, bool);
    }

    public void cancel(int i, boolean z) {
        IDownloadProxy iDownloadProxy;
        if (DownloadHelper.isMainProcess()) {
            if (!DownloadUtils.optimizeMultiProcess() && (iDownloadProxy = DownloadProxy.get(true)) != null) {
                iDownloadProxy.cancel(i, z);
            }
            IDownloadProxy iDownloadProxy2 = DownloadProxy.get(false);
            if (iDownloadProxy2 != null) {
                iDownloadProxy2.cancel(i, z);
                return;
            }
            return;
        }
        IDownloadProxy downloadHandler = getDownloadHandler(i);
        if (downloadHandler != null) {
            downloadHandler.cancel(i, z);
        }
        DownloadProxy.get(true).dispatchProcessCallback(2, i);
    }

    public List<DownloadInfo> getDownloadInfosByFilters(String str, String str2) {
        List<DownloadInfo> downloadInfosByFilters;
        IDownloadProxy iDownloadProxy;
        IDownloadProxy iDownloadProxy2 = DownloadProxy.get(false);
        List<DownloadInfo> downloadInfosByFilters2 = null;
        if (iDownloadProxy2 != null) {
            downloadInfosByFilters = iDownloadProxy2.getDownloadInfosByFilters(str, str2);
        } else {
            downloadInfosByFilters = null;
        }
        if (!DownloadUtils.optimizeMultiProcess() && (iDownloadProxy = DownloadProxy.get(true)) != null) {
            downloadInfosByFilters2 = iDownloadProxy.getDownloadInfosByFilters(str, str2);
        }
        return handleDownloadInfos(downloadInfosByFilters, downloadInfosByFilters2);
    }

    private List<DownloadInfo> handleDownloadInfos(List<DownloadInfo> list, List<DownloadInfo> list2) {
        SparseArray sparseArray = new SparseArray();
        ArrayList arrayList = new ArrayList();
        if (list != null) {
            for (DownloadInfo downloadInfo : list) {
                if (downloadInfo != null && sparseArray.get(downloadInfo.getId()) == null) {
                    sparseArray.put(downloadInfo.getId(), downloadInfo);
                }
            }
        }
        if (list2 != null) {
            for (DownloadInfo downloadInfo2 : list2) {
                if (downloadInfo2 != null && sparseArray.get(downloadInfo2.getId()) == null) {
                    sparseArray.put(downloadInfo2.getId(), downloadInfo2);
                }
            }
        }
        for (int i = 0; i < sparseArray.size(); i++) {
            DownloadInfo downloadInfo3 = (DownloadInfo) sparseArray.get(sparseArray.keyAt(i));
            if (!Cleaner.getInstance().isExistInCleanSet(downloadInfo3.getId())) {
                arrayList.add(downloadInfo3);
            }
        }
        return arrayList;
    }

    public void setDownloadWithIndependentProcessStatus(int i, boolean z) {
        if (DownloadUtils.optimizeMultiProcess()) {
            return;
        }
        setDownloadIndependentProcessStatus(i, z);
        if (DownloadComponentManager.supportMultiProc() && !DownloadHelper.isDownloaderProcess() && DownloadProxy.get(true).isServiceAlive()) {
            DownloadProxy.get(true).setDownloadWithIndependentProcessStatus(i, z);
        }
        if (!DownloadComponentManager.isDownloadInMultiProcess() && !DownloadHelper.isDownloaderProcess() && !DownloadHelper.isMainProcess()) {
            try {
                Intent intent = new Intent(DownloadComponentManager.getAppContext(), (Class<?>) DownloadHandleService.class);
                intent.setAction("com.ss.android.downloader.action.PROCESS_NOTIFY");
                intent.putExtra("extra_download_id", i);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_StartServiceLancet_startService(DownloadComponentManager.getAppContext(), intent);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.soc26.dow.dow.DownloadProcessDispatcher", "setDownloadWithIndependentProcessStatus", "java/lang/Throwable", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
            }
        }
    }

    public void setThrottleNetSpeed(int i, long j, int i2) {
        IDownloadProxy downloadHandler = getDownloadHandler(i);
        if (downloadHandler == null) {
            return;
        }
        downloadHandler.setThrottleNetSpeed(i, j, i2);
    }

    public void addDownloadListener(int i, IDownloadListener iDownloadListener, ListenerType listenerType, boolean z) {
        IDownloadProxy downloadHandler = getDownloadHandler(i);
        if (downloadHandler == null) {
            return;
        }
        downloadHandler.addDownloadListener(i, iDownloadListener.hashCode(), iDownloadListener, listenerType, z);
    }

    public void removeDownloadListener(int i, IDownloadListener iDownloadListener, ListenerType listenerType, boolean z) {
        int iHashCode;
        IDownloadProxy downloadHandler = getDownloadHandler(i);
        if (downloadHandler == null) {
            return;
        }
        if (iDownloadListener == null) {
            iHashCode = 0;
        } else {
            iHashCode = iDownloadListener.hashCode();
        }
        downloadHandler.removeDownloadListener(i, iHashCode, iDownloadListener, listenerType, z);
    }

    public void addDownloadListener(int i, IDownloadListener iDownloadListener, ListenerType listenerType, boolean z, boolean z2) {
        IDownloadProxy downloadHandler = getDownloadHandler(i);
        if (downloadHandler == null) {
            return;
        }
        downloadHandler.addDownloadListener(i, iDownloadListener.hashCode(), iDownloadListener, listenerType, z, z2);
    }
}
