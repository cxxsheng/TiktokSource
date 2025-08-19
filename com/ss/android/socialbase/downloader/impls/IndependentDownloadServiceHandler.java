package com.ss.android.socialbase.downloader.impls;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.RemoteException;
import android.util.SparseArray;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.socialbase.downloader.downloader.AbsDownloadServiceHandler;
import com.ss.android.socialbase.downloader.downloader.DownloadComponentManager;
import com.ss.android.socialbase.downloader.downloader.DownloadProcessDispatcher;
import com.ss.android.socialbase.downloader.downloader.IDownloadAidlService;
import com.ss.android.socialbase.downloader.downloader.IDownloadServiceConnectionListener;
import com.ss.android.socialbase.downloader.downloader.IndependentProcessDownloadService;
import com.ss.android.socialbase.downloader.logger.Logger;
import com.ss.android.socialbase.downloader.model.DownloadTask;
import com.ss.android.socialbase.downloader.utils.IPCUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes35.dex */
public class IndependentDownloadServiceHandler extends AbsDownloadServiceHandler implements ServiceConnection {
    public static final String TAG = "IndependentDownloadServiceHandler";
    public AsyncContext _async_context;
    public IDownloadAidlService aidlService;
    public IDownloadServiceConnectionListener connectionListener;
    public int logLevel = -1;

    @Override // android.content.ServiceConnection
    public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        boolean zReplay = CallbackContextCarrier.replay(this._async_context);
        try {
            com_ss_android_socialbase_downloader_impls_IndependentDownloadServiceHandler_fork_by_transmit_onServiceConnected(componentName, iBinder);
        } finally {
            CallbackContextCarrier.restore(zReplay);
        }
    }

    @Override // com.ss.android.socialbase.downloader.downloader.AbsDownloadServiceHandler, com.ss.android.socialbase.downloader.downloader.IDownloadServiceHandler
    public void startService() {
        if (this.aidlService == null) {
            startService(DownloadComponentManager.getAppContext(), this);
        }
    }

    private void resumePendingTaskForIndependent() {
        SparseArray<List<DownloadTask>> sparseArrayClone;
        try {
            synchronized (this.pendingTasks) {
                sparseArrayClone = this.pendingTasks.clone();
                this.pendingTasks.clear();
            }
            if (sparseArrayClone != null && sparseArrayClone.size() > 0 && DownloadComponentManager.getDownloadEngine() != null) {
                for (int i = 0; i < sparseArrayClone.size(); i++) {
                    List<DownloadTask> list = sparseArrayClone.get(sparseArrayClone.keyAt(i));
                    if (list != null) {
                        Iterator<DownloadTask> it = list.iterator();
                        while (it.hasNext()) {
                            try {
                                this.aidlService.tryDownload(IPCUtils.convertDownloadTaskToAidl(it.next()));
                            } catch (RemoteException e) {
                                CatcherTrace.reportThrowable(e, "c.s.a.soc26.dow.imp3.IndependentDownloadServiceHandler", "resumePendingTaskForIndependent", "android/os/RemoteException", ProfileManager.VERSION);
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                            }
                        }
                    }
                }
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.soc26.dow.imp3.IndependentDownloadServiceHandler", "resumePendingTaskForIndependent", "java/lang/Throwable", ProfileManager.VERSION);
            Logger.globalError(TAG, "resumePendingTaskForIndependent", "Exception:" + th);
        }
    }

    @Override // com.ss.android.socialbase.downloader.downloader.AbsDownloadServiceHandler, com.ss.android.socialbase.downloader.downloader.IDownloadServiceHandler
    public void setServiceConnectionListener(IDownloadServiceConnectionListener iDownloadServiceConnectionListener) {
        this.connectionListener = iDownloadServiceConnectionListener;
    }

    @Override // android.content.ServiceConnection
    public void onBindingDied(ComponentName componentName) {
        this.aidlService = null;
        IDownloadServiceConnectionListener iDownloadServiceConnectionListener = this.connectionListener;
        if (iDownloadServiceConnectionListener != null) {
            iDownloadServiceConnectionListener.onServiceDisConnection();
        }
    }

    @Override // com.ss.android.socialbase.downloader.downloader.AbsDownloadServiceHandler, com.ss.android.socialbase.downloader.downloader.IDownloadServiceHandler
    public IBinder onBind(Intent intent) {
        if (Logger.debug()) {
            Logger.globalDebug(TAG, "onBind", "IndependentDownloadBinder");
        }
        return new IndependentDownloadBinder();
    }

    @Override // android.content.ServiceConnection
    public void onServiceDisconnected(ComponentName componentName) {
        if (Logger.debug()) {
            Logger.globalDebug(TAG, "onServiceDisconnected", "Run");
        }
        this.aidlService = null;
        this.isServiceAlive = false;
        IDownloadServiceConnectionListener iDownloadServiceConnectionListener = this.connectionListener;
        if (iDownloadServiceConnectionListener != null) {
            iDownloadServiceConnectionListener.onServiceDisConnection();
        }
    }

    @Override // com.ss.android.socialbase.downloader.downloader.AbsDownloadServiceHandler, com.ss.android.socialbase.downloader.downloader.IDownloadServiceHandler
    public void setLogLevel(int i) {
        IDownloadAidlService iDownloadAidlService = this.aidlService;
        if (iDownloadAidlService == null) {
            this.logLevel = i;
            return;
        }
        try {
            iDownloadAidlService.setLogLevel(i);
        } catch (RemoteException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.soc26.dow.imp3.IndependentDownloadServiceHandler", "setLogLevel", "android/os/RemoteException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    @Override // com.ss.android.socialbase.downloader.downloader.AbsDownloadServiceHandler, com.ss.android.socialbase.downloader.downloader.IDownloadServiceHandler
    public void tryDownloadWithEngine(DownloadTask downloadTask) {
        if (downloadTask == null) {
            return;
        }
        DownloadProcessDispatcher.getInstance().setDownloadWithIndependentProcessStatus(downloadTask.getDownloadId(), true);
        AbsDownloadEngine downloadEngine = DownloadComponentManager.getDownloadEngine();
        if (downloadEngine != null) {
            downloadEngine.tryDownload(downloadTask);
        }
    }

    @Override // com.ss.android.socialbase.downloader.downloader.AbsDownloadServiceHandler, com.ss.android.socialbase.downloader.downloader.IDownloadServiceHandler
    public void tryDownload(DownloadTask downloadTask) {
        boolean z;
        if (downloadTask == null) {
            return;
        }
        if (Logger.debug()) {
            String str = TAG;
            int downloadId = downloadTask.getDownloadId();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("AidlService == null:");
            if (this.aidlService == null) {
                z = true;
            } else {
                z = false;
            }
            sb.append(z);
            Logger.taskDebug(str, downloadId, "tryDownload", StringBuilderCache.release(sb));
        }
        if (this.aidlService == null) {
            pendDownloadTask(downloadTask);
            startService(DownloadComponentManager.getAppContext(), this);
            return;
        }
        resumePendingTaskForIndependent();
        try {
            this.aidlService.tryDownload(IPCUtils.convertDownloadTaskToAidl(downloadTask));
        } catch (RemoteException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.soc26.dow.imp3.IndependentDownloadServiceHandler", "tryDownload", "android/os/RemoteException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    @Override // com.ss.android.socialbase.downloader.downloader.AbsDownloadServiceHandler
    public void startService(Context context, ServiceConnection serviceConnection) {
        try {
            if (Logger.debug()) {
                Logger.globalDebug(TAG, "startService", "BindService");
            }
            Intent intent = new Intent(context, (Class<?>) IndependentProcessDownloadService.class);
            if (serviceConnection != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_StartServiceLancet_bindService(context, intent, serviceConnection, 1);
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_StartServiceLancet_startService(context, intent);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.soc26.dow.imp3.IndependentDownloadServiceHandler", "stser", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
        }
    }

    @Override // com.ss.android.socialbase.downloader.downloader.AbsDownloadServiceHandler
    public void stopService(Context context, ServiceConnection serviceConnection) {
        if (Logger.debug()) {
            Logger.globalDebug(TAG, "stopService", "Run");
        }
        this.isServiceAlive = false;
        Intent intent = new Intent(context, (Class<?>) IndependentProcessDownloadService.class);
        if (serviceConnection != null) {
            context.unbindService(serviceConnection);
        }
        context.stopService(intent);
    }

    public void com_ss_android_socialbase_downloader_impls_IndependentDownloadServiceHandler_fork_by_transmit_onServiceConnected(ComponentName componentName, IBinder iBinder) {
        boolean z;
        if (Logger.debug()) {
            Logger.globalDebug(TAG, "onServiceConnected", "Run");
        }
        this.aidlService = IDownloadAidlService.Stub.asInterface(iBinder);
        IDownloadServiceConnectionListener iDownloadServiceConnectionListener = this.connectionListener;
        if (iDownloadServiceConnectionListener != null) {
            iDownloadServiceConnectionListener.onServiceConnection(iBinder);
        }
        if (Logger.debug()) {
            String str = TAG;
            StringBuilder sb = new StringBuilder("AidlService!=null");
            if (this.aidlService != null) {
                z = true;
            } else {
                z = false;
            }
            sb.append(z);
            sb.append(" pendingTasks.size:");
            sb.append(this.pendingTasks.size());
            Logger.globalDebug(str, "onServiceConnected", sb.toString());
        }
        if (this.aidlService != null) {
            DownloadProcessDispatcher.getInstance().dispatchDownloaderProcessConnectedEvent();
            this.isServiceAlive = true;
            this.isInvokeStartService.set(false);
            int i = this.logLevel;
            if (i != -1) {
                try {
                    this.aidlService.setLogLevel(i);
                } catch (RemoteException e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.soc26.dow.imp3.IndependentDownloadServiceHandler", "com_ss_android_socialbase_downloader_impls_IndependentDownloadServiceHandler_fork_by_transmit_onServiceConnected", "android/os/RemoteException", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                }
            }
            if (this.aidlService != null) {
                resumePendingTaskForIndependent();
            }
        }
    }
}
