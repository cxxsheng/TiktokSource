package com.ss.android.socialbase.downloader.db;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.Build;
import android.os.Handler;
import android.os.IBinder;
import android.os.RemoteException;
import android.util.SparseArray;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.socialbase.downloader.db.ISqlCacheLoadCompleteCallbackAidl;
import com.ss.android.socialbase.downloader.db.ISqlDownloadCacheAidl;
import com.ss.android.socialbase.downloader.downloader.DownloadComponentManager;
import com.ss.android.socialbase.downloader.downloader.ISqlDownloadCache;
import com.ss.android.socialbase.downloader.downloader.SqlDownloadCacheService;
import com.ss.android.socialbase.downloader.logger.Logger;
import com.ss.android.socialbase.downloader.model.DownloadInfo;
import com.ss.android.socialbase.downloader.segment.Segment;
import com.ss.android.socialbase.downloader.utils.DownloadHelper;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;

/* loaded from: classes35.dex */
public class SqlDownloadCacheAidlWrapper implements ISqlDownloadCache, ServiceConnection {
    public static int sBindMainProcessTimes;
    public static boolean sIsMainProcessAlive;
    public static long sLastBindMainProcessTimeMills;
    public AsyncContext _async_context;
    public Runnable mCheckAliveRunnable;
    public Handler mHandler;
    public ISqlDownloadCacheAidl mISqlDownloadCache;
    public CountDownLatch mInitLock;
    public ISqlCacheLoadCompleteCallbackAidl mPengingCallback;
    public DownloadComponentManager.IndependentHolderCreator.OnMainProcessRebindErrorListener mRebindErrorListener;
    public Future<?> mSetInitCallbackFuture;

    public interface OnMainProcessRebindErrorListener {
        void onRebindError();
    }

    @Override // com.ss.android.socialbase.downloader.downloader.IDownloadCache
    public void clearMemoryCacheData(double d) {
    }

    @Override // com.ss.android.socialbase.downloader.downloader.IDownloadCache
    public Map<Long, Segment> getSegmentMap(int i) {
        return null;
    }

    @Override // com.ss.android.socialbase.downloader.downloader.IDownloadCache
    public ArrayList<Segment> getSegments(int i) {
        return null;
    }

    @Override // com.ss.android.socialbase.downloader.downloader.IDownloadCache
    public void initImmediately() {
    }

    @Override // android.content.ServiceConnection
    public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        boolean zReplay = CallbackContextCarrier.replay(this._async_context);
        try {
            com_ss_android_socialbase_downloader_db_SqlDownloadCacheAidlWrapper_fork_by_transmit_onServiceConnected(componentName, iBinder);
        } finally {
            CallbackContextCarrier.restore(zReplay);
        }
    }

    @Override // com.ss.android.socialbase.downloader.downloader.IDownloadCache
    public void removeSegments(int i) {
    }

    @Override // com.ss.android.socialbase.downloader.downloader.IDownloadCache
    public boolean updateSegments(int i, Map<Long, Segment> map) {
        return false;
    }

    @Override // com.ss.android.socialbase.downloader.downloader.IDownloadCache
    public void clearData() {
        try {
            ISqlDownloadCacheAidl iSqlDownloadCacheAidl = this.mISqlDownloadCache;
            if (iSqlDownloadCacheAidl != null) {
                iSqlDownloadCacheAidl.clearData();
            }
        } catch (RemoteException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.soc26.dow.db.SqlDownloadCacheAidlWrapper", "cled", "android/os/RemoteException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    @Override // com.ss.android.socialbase.downloader.downloader.IDownloadCache
    public boolean ensureDownloadCacheSyncSuccess() {
        try {
            ISqlDownloadCacheAidl iSqlDownloadCacheAidl = this.mISqlDownloadCache;
            if (iSqlDownloadCacheAidl != null) {
                return iSqlDownloadCacheAidl.ensureDownloadCacheSyncSuccess();
            }
            return false;
        } catch (RemoteException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.soc26.dow.db.SqlDownloadCacheAidlWrapper", "ensureDownloadCacheSyncSuccess", "android/os/RemoteException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return false;
        }
    }

    @Override // com.ss.android.socialbase.downloader.downloader.IDownloadCache
    public List<DownloadInfo> getAllDownloadInfo() {
        try {
            ISqlDownloadCacheAidl iSqlDownloadCacheAidl = this.mISqlDownloadCache;
            if (iSqlDownloadCacheAidl != null) {
                return iSqlDownloadCacheAidl.getAllDownloadInfo();
            }
            return null;
        } catch (RemoteException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.soc26.dow.db.SqlDownloadCacheAidlWrapper", "getAllDownloadInfo", "android/os/RemoteException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return null;
        }
    }

    @Override // com.ss.android.socialbase.downloader.downloader.IDownloadCache
    public boolean isDownloadCacheSyncSuccess() {
        try {
            ISqlDownloadCacheAidl iSqlDownloadCacheAidl = this.mISqlDownloadCache;
            if (iSqlDownloadCacheAidl != null) {
                return iSqlDownloadCacheAidl.isDownloadCacheSyncSuccess();
            }
            return false;
        } catch (RemoteException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.soc26.dow.db.SqlDownloadCacheAidlWrapper", "isDownloadCacheSyncSuccess", "android/os/RemoteException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return false;
        }
    }

    public SqlDownloadCacheAidlWrapper() {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "SqlDownloadCacheAidlWrapper_<init>_mHandler");
        this.mHandler = transmitHandler;
        this.mPengingCallback = null;
        this.mCheckAliveRunnable = new Runnable() { // from class: com.ss.android.socialbase.downloader.db.SqlDownloadCacheAidlWrapper.1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                DownloadComponentManager.IndependentHolderCreator.OnMainProcessRebindErrorListener onMainProcessRebindErrorListener;
                if (!SqlDownloadCacheAidlWrapper.sIsMainProcessAlive && (onMainProcessRebindErrorListener = SqlDownloadCacheAidlWrapper.this.mRebindErrorListener) != null) {
                    onMainProcessRebindErrorListener.onRebindError();
                }
            }
        };
        this.mInitLock = new CountDownLatch(1);
        SqlDownloadCacheService.startServiceAndBind(DownloadComponentManager.getAppContext(), this);
    }

    public boolean bindMainProcessDelayed() {
        if (Build.VERSION.SDK_INT >= 26 || sIsMainProcessAlive) {
            return false;
        }
        if (sBindMainProcessTimes > 5) {
            if (Logger.debug()) {
                Logger.globalDebug("SqlDownloadCacheAidlWra", "bindMainProcessDelayed", "Bind too many times");
            }
            return false;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (jCurrentTimeMillis - sLastBindMainProcessTimeMills < 15000) {
            if (Logger.debug()) {
                Logger.globalDebug("SqlDownloadCacheAidlWra", "bindMainProcessDelayed", "Time too short since last bin");
            }
            return false;
        }
        sBindMainProcessTimes++;
        sLastBindMainProcessTimeMills = jCurrentTimeMillis;
        this.mHandler.postDelayed(new Runnable() { // from class: com.ss.android.socialbase.downloader.db.SqlDownloadCacheAidlWrapper.3
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                SqlDownloadCacheService.startServiceAndBind(DownloadComponentManager.getAppContext(), SqlDownloadCacheAidlWrapper.this);
            }
        }, 1000L);
        return true;
    }

    public void setOnMainProcessRebindErrorCallback(DownloadComponentManager.IndependentHolderCreator.OnMainProcessRebindErrorListener onMainProcessRebindErrorListener) {
        this.mRebindErrorListener = onMainProcessRebindErrorListener;
    }

    @Override // android.content.ServiceConnection
    public void onServiceDisconnected(ComponentName componentName) {
        this.mISqlDownloadCache = null;
        sIsMainProcessAlive = false;
    }

    @Override // com.ss.android.socialbase.downloader.downloader.IDownloadCache
    public DownloadInfo OnDownloadTaskIntercept(int i) {
        try {
            ISqlDownloadCacheAidl iSqlDownloadCacheAidl = this.mISqlDownloadCache;
            if (iSqlDownloadCacheAidl != null) {
                return iSqlDownloadCacheAidl.OnDownloadTaskIntercept(i);
            }
            return null;
        } catch (RemoteException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.soc26.dow.db.SqlDownloadCacheAidlWrapper", "OnDownloadTaskIntercept", "android/os/RemoteException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return null;
        }
    }

    @Override // com.ss.android.socialbase.downloader.downloader.IDownloadCache
    public DownloadInfo OnDownloadTaskPrepare(int i) {
        try {
            ISqlDownloadCacheAidl iSqlDownloadCacheAidl = this.mISqlDownloadCache;
            if (iSqlDownloadCacheAidl != null) {
                return iSqlDownloadCacheAidl.OnDownloadTaskPrepare(i);
            }
            return null;
        } catch (RemoteException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.soc26.dow.db.SqlDownloadCacheAidlWrapper", "OnDownloadTaskPrepare", "android/os/RemoteException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return null;
        }
    }

    @Override // com.ss.android.socialbase.downloader.downloader.IDownloadCache
    public DownloadInfo OnDownloadTaskRetry(int i) {
        try {
            ISqlDownloadCacheAidl iSqlDownloadCacheAidl = this.mISqlDownloadCache;
            if (iSqlDownloadCacheAidl != null) {
                return iSqlDownloadCacheAidl.OnDownloadTaskRetry(i);
            }
            return null;
        } catch (RemoteException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.soc26.dow.db.SqlDownloadCacheAidlWrapper", "OnDownloadTaskRetry", "android/os/RemoteException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return null;
        }
    }

    @Override // com.ss.android.socialbase.downloader.downloader.IDownloadCache
    public boolean cacheExist(int i) {
        try {
            ISqlDownloadCacheAidl iSqlDownloadCacheAidl = this.mISqlDownloadCache;
            if (iSqlDownloadCacheAidl != null) {
                return iSqlDownloadCacheAidl.cacheExist(i);
            }
            return false;
        } catch (RemoteException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.soc26.dow.db.SqlDownloadCacheAidlWrapper", "cacheExist", "android/os/RemoteException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return false;
        }
    }

    @Override // com.ss.android.socialbase.downloader.downloader.IDownloadCache
    public DownloadInfo getDownloadInfo(int i) {
        try {
            ISqlDownloadCacheAidl iSqlDownloadCacheAidl = this.mISqlDownloadCache;
            if (iSqlDownloadCacheAidl != null) {
                return iSqlDownloadCacheAidl.getDownloadInfo(i);
            }
            return null;
        } catch (RemoteException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.soc26.dow.db.SqlDownloadCacheAidlWrapper", "gdowi", "android/os/RemoteException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return null;
        }
    }

    @Override // com.ss.android.socialbase.downloader.downloader.IDownloadCache
    public List<DownloadInfo> getDownloadInfoList(String str) {
        try {
            ISqlDownloadCacheAidl iSqlDownloadCacheAidl = this.mISqlDownloadCache;
            if (iSqlDownloadCacheAidl != null) {
                return iSqlDownloadCacheAidl.getDownloadInfoList(str);
            }
            return null;
        } catch (RemoteException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.soc26.dow.db.SqlDownloadCacheAidlWrapper", "getDownloadInfoList", "android/os/RemoteException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return null;
        }
    }

    @Override // com.ss.android.socialbase.downloader.downloader.IDownloadCache
    public List<DownloadInfo> getDownloadInfosByFileExtension(String str) {
        try {
            ISqlDownloadCacheAidl iSqlDownloadCacheAidl = this.mISqlDownloadCache;
            if (iSqlDownloadCacheAidl != null) {
                return iSqlDownloadCacheAidl.getDownloadInfosByFileExtension(str);
            }
            return null;
        } catch (RemoteException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.soc26.dow.db.SqlDownloadCacheAidlWrapper", "getDownloadInfosByFileExtension", "android/os/RemoteException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return null;
        }
    }

    @Override // com.ss.android.socialbase.downloader.downloader.IDownloadCache
    public List<DownloadInfo> getDownloadInfosByMonitorScene(List<String> list) {
        try {
            ISqlDownloadCacheAidl iSqlDownloadCacheAidl = this.mISqlDownloadCache;
            if (iSqlDownloadCacheAidl != null) {
                return iSqlDownloadCacheAidl.getDownloadInfosByMonitorScene(list);
            }
            return null;
        } catch (RemoteException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.soc26.dow.db.SqlDownloadCacheAidlWrapper", "getDownloadInfosByMonitorScene", "android/os/RemoteException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return null;
        }
    }

    @Override // com.ss.android.socialbase.downloader.downloader.IDownloadCache
    public List<DownloadInfo> getSuccessedDownloadInfosWithMimeType(String str) {
        try {
            ISqlDownloadCacheAidl iSqlDownloadCacheAidl = this.mISqlDownloadCache;
            if (iSqlDownloadCacheAidl != null) {
                return iSqlDownloadCacheAidl.getSuccessedDownloadInfosWithMimeType(str);
            }
            return null;
        } catch (RemoteException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.soc26.dow.db.SqlDownloadCacheAidlWrapper", "getSuccessedDownloadInfosWithMimeType", "android/os/RemoteException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return null;
        }
    }

    @Override // com.ss.android.socialbase.downloader.downloader.IDownloadCache
    public List<DownloadInfo> getUnCompletedDownloadInfosWithMimeType(String str) {
        try {
            ISqlDownloadCacheAidl iSqlDownloadCacheAidl = this.mISqlDownloadCache;
            if (iSqlDownloadCacheAidl != null) {
                return iSqlDownloadCacheAidl.getUnCompletedDownloadInfosWithMimeType(str);
            }
            return null;
        } catch (RemoteException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.soc26.dow.db.SqlDownloadCacheAidlWrapper", "getUnCompletedDownloadInfosWithMimeType", "android/os/RemoteException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return null;
        }
    }

    @Override // com.ss.android.socialbase.downloader.downloader.IDownloadCache
    public void init(boolean z) {
        try {
            ISqlDownloadCacheAidl iSqlDownloadCacheAidl = this.mISqlDownloadCache;
            if (iSqlDownloadCacheAidl != null) {
                iSqlDownloadCacheAidl.init(z);
            }
        } catch (RemoteException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.soc26.dow.db.SqlDownloadCacheAidlWrapper", "in", "android/os/RemoteException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    @Override // com.ss.android.socialbase.downloader.downloader.IDownloadCache
    public DownloadInfo onDownloadTaskStart(int i) {
        try {
            ISqlDownloadCacheAidl iSqlDownloadCacheAidl = this.mISqlDownloadCache;
            if (iSqlDownloadCacheAidl != null) {
                return iSqlDownloadCacheAidl.onDownloadTaskStart(i);
            }
            return null;
        } catch (RemoteException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.soc26.dow.db.SqlDownloadCacheAidlWrapper", "onDownloadTaskStart", "android/os/RemoteException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return null;
        }
    }

    @Override // com.ss.android.socialbase.downloader.downloader.IDownloadCache
    public boolean removeDownloadInfo(int i) {
        try {
            ISqlDownloadCacheAidl iSqlDownloadCacheAidl = this.mISqlDownloadCache;
            if (iSqlDownloadCacheAidl != null) {
                return iSqlDownloadCacheAidl.removeDownloadInfo(i);
            }
            return false;
        } catch (RemoteException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.soc26.dow.db.SqlDownloadCacheAidlWrapper", "removeDownloadInfo", "android/os/RemoteException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return false;
        }
    }

    @Override // com.ss.android.socialbase.downloader.downloader.IDownloadCache
    public boolean removeDownloadTaskData(int i) {
        try {
            ISqlDownloadCacheAidl iSqlDownloadCacheAidl = this.mISqlDownloadCache;
            if (iSqlDownloadCacheAidl != null) {
                return iSqlDownloadCacheAidl.removeDownloadTaskData(i);
            }
            return false;
        } catch (RemoteException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.soc26.dow.db.SqlDownloadCacheAidlWrapper", "removeDownloadTaskData", "android/os/RemoteException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return false;
        }
    }

    @Override // com.ss.android.socialbase.downloader.downloader.IDownloadCache
    public void syncDownloadInfo(DownloadInfo downloadInfo) {
        try {
            ISqlDownloadCacheAidl iSqlDownloadCacheAidl = this.mISqlDownloadCache;
            if (iSqlDownloadCacheAidl != null) {
                iSqlDownloadCacheAidl.syncDownloadInfo(downloadInfo);
            }
        } catch (RemoteException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.soc26.dow.db.SqlDownloadCacheAidlWrapper", "syncDownloadInfo", "android/os/RemoteException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    @Override // com.ss.android.socialbase.downloader.downloader.IDownloadCache
    public void syncDownloadInfoFromOtherCache(int i) {
        try {
            ISqlDownloadCacheAidl iSqlDownloadCacheAidl = this.mISqlDownloadCache;
            if (iSqlDownloadCacheAidl != null) {
                iSqlDownloadCacheAidl.syncDownloadInfoFromOtherCache(i);
            }
        } catch (RemoteException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.soc26.dow.db.SqlDownloadCacheAidlWrapper", "syncDownloadInfoFromOtherCache", "android/os/RemoteException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    @Override // com.ss.android.socialbase.downloader.downloader.IDownloadCache
    public boolean updateDownloadInfo(DownloadInfo downloadInfo) {
        try {
            ISqlDownloadCacheAidl iSqlDownloadCacheAidl = this.mISqlDownloadCache;
            if (iSqlDownloadCacheAidl != null) {
                return iSqlDownloadCacheAidl.updateDownloadInfo(downloadInfo);
            }
            return false;
        } catch (RemoteException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.soc26.dow.db.SqlDownloadCacheAidlWrapper", "udowi", "android/os/RemoteException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return false;
        }
    }

    @Override // com.ss.android.socialbase.downloader.downloader.ISqlDownloadCache
    public void setInitCallback(ISqlCacheLoadCompleteCallbackAidl iSqlCacheLoadCompleteCallbackAidl) {
        synchronized (this) {
            ISqlDownloadCacheAidl iSqlDownloadCacheAidl = this.mISqlDownloadCache;
            if (iSqlDownloadCacheAidl != null) {
                try {
                    iSqlDownloadCacheAidl.setInitCallback(iSqlCacheLoadCompleteCallbackAidl);
                } catch (RemoteException e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.soc26.dow.db.SqlDownloadCacheAidlWrapper", "setInitCallback", "android/os/RemoteException", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                }
            } else {
                this.mPengingCallback = iSqlCacheLoadCompleteCallbackAidl;
            }
        }
    }

    @Override // com.ss.android.socialbase.downloader.downloader.IDownloadCache
    public DownloadInfo OnDownloadTaskCancel(int i, long j) {
        try {
            ISqlDownloadCacheAidl iSqlDownloadCacheAidl = this.mISqlDownloadCache;
            if (iSqlDownloadCacheAidl != null) {
                return iSqlDownloadCacheAidl.OnDownloadTaskCancel(i, j);
            }
            return null;
        } catch (RemoteException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.soc26.dow.db.SqlDownloadCacheAidlWrapper", "OnDownloadTaskCancel", "android/os/RemoteException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return null;
        }
    }

    @Override // com.ss.android.socialbase.downloader.downloader.IDownloadCache
    public DownloadInfo OnDownloadTaskCompleted(int i, long j) {
        try {
            ISqlDownloadCacheAidl iSqlDownloadCacheAidl = this.mISqlDownloadCache;
            if (iSqlDownloadCacheAidl != null) {
                return iSqlDownloadCacheAidl.OnDownloadTaskCompleted(i, j);
            }
            return null;
        } catch (RemoteException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.soc26.dow.db.SqlDownloadCacheAidlWrapper", "OnDownloadTaskCompleted", "android/os/RemoteException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return null;
        }
    }

    @Override // com.ss.android.socialbase.downloader.downloader.IDownloadCache
    public DownloadInfo OnDownloadTaskError(int i, long j) {
        try {
            ISqlDownloadCacheAidl iSqlDownloadCacheAidl = this.mISqlDownloadCache;
            if (iSqlDownloadCacheAidl != null) {
                return iSqlDownloadCacheAidl.OnDownloadTaskError(i, j);
            }
            return null;
        } catch (RemoteException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.soc26.dow.db.SqlDownloadCacheAidlWrapper", "OnDownloadTaskError", "android/os/RemoteException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return null;
        }
    }

    @Override // com.ss.android.socialbase.downloader.downloader.IDownloadCache
    public DownloadInfo OnDownloadTaskPause(int i, long j) {
        try {
            ISqlDownloadCacheAidl iSqlDownloadCacheAidl = this.mISqlDownloadCache;
            if (iSqlDownloadCacheAidl != null) {
                return iSqlDownloadCacheAidl.OnDownloadTaskPause(i, j);
            }
            return null;
        } catch (RemoteException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.soc26.dow.db.SqlDownloadCacheAidlWrapper", "OnDownloadTaskPause", "android/os/RemoteException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return null;
        }
    }

    @Override // com.ss.android.socialbase.downloader.downloader.IDownloadCache
    public DownloadInfo OnDownloadTaskProgress(int i, long j) {
        try {
            ISqlDownloadCacheAidl iSqlDownloadCacheAidl = this.mISqlDownloadCache;
            if (iSqlDownloadCacheAidl != null) {
                return iSqlDownloadCacheAidl.OnDownloadTaskProgress(i, j);
            }
            return null;
        } catch (RemoteException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.soc26.dow.db.SqlDownloadCacheAidlWrapper", "OnDownloadTaskProgress", "android/os/RemoteException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return null;
        }
    }

    @Override // com.ss.android.socialbase.downloader.downloader.IDownloadCache
    public List<DownloadInfo> getDownloadInfosByFilters(String str, String str2) {
        try {
            ISqlDownloadCacheAidl iSqlDownloadCacheAidl = this.mISqlDownloadCache;
            if (iSqlDownloadCacheAidl != null) {
                return iSqlDownloadCacheAidl.getDownloadInfosByFilters(str, str2);
            }
            return null;
        } catch (RemoteException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.soc26.dow.db.SqlDownloadCacheAidlWrapper", "getDownloadInfosByFilters", "android/os/RemoteException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return null;
        }
    }

    public void com_ss_android_socialbase_downloader_db_SqlDownloadCacheAidlWrapper_fork_by_transmit_onServiceConnected(ComponentName componentName, final IBinder iBinder) {
        sIsMainProcessAlive = true;
        QmiHandler.removeCallbacks2(this.mHandler, this.mCheckAliveRunnable);
        try {
            this.mISqlDownloadCache = ISqlDownloadCacheAidl.Stub.asInterface(iBinder);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.soc26.dow.db.SqlDownloadCacheAidlWrapper", "com_ss_android_socialbase_downloader_db_SqlDownloadCacheAidlWrapper_fork_by_transmit_onServiceConnected", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
        }
        this.mSetInitCallbackFuture = DownloadComponentManager.getCPUThreadExecutor().submit(new Runnable() { // from class: com.ss.android.socialbase.downloader.db.SqlDownloadCacheAidlWrapper.2
            public CallbackRunnable _d_p;

            /* JADX WARN: Finally extract failed */
            @Override // java.lang.Runnable
            public void run() {
                String str;
                String str2;
                String str3;
                String str4;
                ISqlDownloadCacheAidl iSqlDownloadCacheAidl;
                synchronized (this) {
                    try {
                        SqlDownloadCacheAidlWrapper sqlDownloadCacheAidlWrapper = SqlDownloadCacheAidlWrapper.this;
                        ISqlCacheLoadCompleteCallbackAidl iSqlCacheLoadCompleteCallbackAidl = sqlDownloadCacheAidlWrapper.mPengingCallback;
                        if (iSqlCacheLoadCompleteCallbackAidl != null && (iSqlDownloadCacheAidl = sqlDownloadCacheAidlWrapper.mISqlDownloadCache) != null) {
                            iSqlDownloadCacheAidl.setInitCallback(iSqlCacheLoadCompleteCallbackAidl);
                        }
                        SqlDownloadCacheAidlWrapper.this.mInitLock.countDown();
                        try {
                            iBinder.linkToDeath(new IBinder.DeathRecipient() { // from class: com.ss.android.socialbase.downloader.db.SqlDownloadCacheAidlWrapper.2.1
                                @Override // android.os.IBinder.DeathRecipient
                                public void binderDied() {
                                    SqlDownloadCacheAidlWrapper.sIsMainProcessAlive = false;
                                    if (!SqlDownloadCacheAidlWrapper.this.bindMainProcessDelayed()) {
                                        SqlDownloadCacheAidlWrapper sqlDownloadCacheAidlWrapper2 = SqlDownloadCacheAidlWrapper.this;
                                        if (sqlDownloadCacheAidlWrapper2.mRebindErrorListener != null) {
                                            sqlDownloadCacheAidlWrapper2.mHandler.postDelayed(sqlDownloadCacheAidlWrapper2.mCheckAliveRunnable, 2000L);
                                        }
                                    }
                                }
                            }, 0);
                        } catch (Throwable th2) {
                            th = th2;
                            str = "c.s.a.soc26.dow.db.SqlDownloadCacheAidlWrapper$2";
                            str2 = "ru";
                            str3 = "java/lang/Throwable";
                            str4 = ProfileManager.VERSION;
                            CatcherTrace.reportThrowable(th, str, str2, str3, str4);
                        }
                    } catch (Throwable th3) {
                        try {
                            CatcherTrace.reportThrowable(th3, "c.s.a.soc26.dow.db.SqlDownloadCacheAidlWrapper$2", "ru", "java/lang/Throwable", ProfileManager.VERSION);
                            Logger.globalError("SqlDownloadCacheAidlWra", "onServiceConnected", "Exception: " + th3);
                            DownloadComponentManager.IndependentHolderCreator.OnMainProcessRebindErrorListener onMainProcessRebindErrorListener = SqlDownloadCacheAidlWrapper.this.mRebindErrorListener;
                            if (onMainProcessRebindErrorListener != null) {
                                onMainProcessRebindErrorListener.onRebindError();
                            }
                            SqlDownloadCacheAidlWrapper.this.mInitLock.countDown();
                            try {
                                iBinder.linkToDeath(new IBinder.DeathRecipient() { // from class: com.ss.android.socialbase.downloader.db.SqlDownloadCacheAidlWrapper.2.1
                                    @Override // android.os.IBinder.DeathRecipient
                                    public void binderDied() {
                                        SqlDownloadCacheAidlWrapper.sIsMainProcessAlive = false;
                                        if (!SqlDownloadCacheAidlWrapper.this.bindMainProcessDelayed()) {
                                            SqlDownloadCacheAidlWrapper sqlDownloadCacheAidlWrapper2 = SqlDownloadCacheAidlWrapper.this;
                                            if (sqlDownloadCacheAidlWrapper2.mRebindErrorListener != null) {
                                                sqlDownloadCacheAidlWrapper2.mHandler.postDelayed(sqlDownloadCacheAidlWrapper2.mCheckAliveRunnable, 2000L);
                                            }
                                        }
                                    }
                                }, 0);
                            } catch (Throwable th4) {
                                th = th4;
                                str = "c.s.a.soc26.dow.db.SqlDownloadCacheAidlWrapper$2";
                                str2 = "ru";
                                str3 = "java/lang/Throwable";
                                str4 = ProfileManager.VERSION;
                                CatcherTrace.reportThrowable(th, str, str2, str3, str4);
                            }
                        } catch (Throwable th5) {
                            SqlDownloadCacheAidlWrapper.this.mInitLock.countDown();
                            try {
                                iBinder.linkToDeath(new IBinder.DeathRecipient() { // from class: com.ss.android.socialbase.downloader.db.SqlDownloadCacheAidlWrapper.2.1
                                    @Override // android.os.IBinder.DeathRecipient
                                    public void binderDied() {
                                        SqlDownloadCacheAidlWrapper.sIsMainProcessAlive = false;
                                        if (!SqlDownloadCacheAidlWrapper.this.bindMainProcessDelayed()) {
                                            SqlDownloadCacheAidlWrapper sqlDownloadCacheAidlWrapper2 = SqlDownloadCacheAidlWrapper.this;
                                            if (sqlDownloadCacheAidlWrapper2.mRebindErrorListener != null) {
                                                sqlDownloadCacheAidlWrapper2.mHandler.postDelayed(sqlDownloadCacheAidlWrapper2.mCheckAliveRunnable, 2000L);
                                            }
                                        }
                                    }
                                }, 0);
                            } catch (Throwable th6) {
                                CatcherTrace.reportThrowable(th6, "c.s.a.soc26.dow.db.SqlDownloadCacheAidlWrapper$2", "ru", "java/lang/Throwable", ProfileManager.VERSION);
                            }
                            throw th5;
                        }
                    }
                }
            }
        });
    }

    @Override // com.ss.android.socialbase.downloader.downloader.IDownloadCache
    public DownloadInfo OnDownloadTaskConnected(int i, long j, String str, String str2) {
        try {
            ISqlDownloadCacheAidl iSqlDownloadCacheAidl = this.mISqlDownloadCache;
            if (iSqlDownloadCacheAidl != null) {
                return iSqlDownloadCacheAidl.OnDownloadTaskConnected(i, j, str, str2);
            }
            return null;
        } catch (RemoteException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.soc26.dow.db.SqlDownloadCacheAidlWrapper", "OnDownloadTaskConnected", "android/os/RemoteException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return null;
        }
    }

    @Override // com.ss.android.socialbase.downloader.downloader.ISqlDownloadCache
    public void init(final SparseArray<DownloadInfo> sparseArray, final Set<Integer> set, final List<DownloadInfo> list, List<String> list2, final SqlCacheLoadCompleteCallback sqlCacheLoadCompleteCallback) {
        DownloadComponentManager.getCPUThreadExecutor().submit(new Runnable() { // from class: com.ss.android.socialbase.downloader.db.SqlDownloadCacheAidlWrapper.4
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                boolean z;
                SqlCacheLoadCompleteCallback sqlCacheLoadCompleteCallback2;
                Future<?> future;
                SqlDownloadCacheAidlWrapper.this.setInitCallback(new ISqlCacheLoadCompleteCallbackAidl.Stub() { // from class: com.ss.android.socialbase.downloader.db.SqlDownloadCacheAidlWrapper.4.1
                    @Override // com.ss.android.socialbase.downloader.db.ISqlCacheLoadCompleteCallbackAidl
                    public void callback(Map map, List list3, Map map2, boolean z2) {
                        DownloadHelper.sparseArrayPutAll(sparseArray, map);
                        Set set2 = set;
                        if (set2 != null && list3 != null) {
                            set2.addAll(list3);
                        }
                        DownloadHelper.mapConvertToList(map2, list);
                        sqlCacheLoadCompleteCallback.callback(z2);
                        if (z2) {
                            SqlDownloadCacheAidlWrapper.this.setInitCallback(null);
                        }
                    }
                });
                boolean z2 = false;
                try {
                    z = !SqlDownloadCacheAidlWrapper.this.mInitLock.await(5000L, TimeUnit.MILLISECONDS);
                    if (z && (future = SqlDownloadCacheAidlWrapper.this.mSetInitCallbackFuture) != null) {
                        future.cancel(true);
                    }
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.soc26.dow.db.SqlDownloadCacheAidlWrapper$4", "ru", "java/lang/Throwable", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
                    z = false;
                }
                SqlDownloadCacheAidlWrapper sqlDownloadCacheAidlWrapper = SqlDownloadCacheAidlWrapper.this;
                if (set != null && list != null) {
                    z2 = true;
                }
                sqlDownloadCacheAidlWrapper.init(z2);
                if (z && (sqlCacheLoadCompleteCallback2 = sqlCacheLoadCompleteCallback) != null) {
                    sqlCacheLoadCompleteCallback2.callback(true);
                }
            }
        });
    }
}
