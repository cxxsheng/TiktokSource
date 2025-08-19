package com.ss.android.downloadlib;

import android.content.Context;
import android.os.Handler;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.download.api.config.IDownloadButtonClickListener;
import com.ss.android.download.api.config.OnItemClickListener;
import com.ss.android.download.api.download.DownloadController;
import com.ss.android.download.api.download.DownloadEventConfig;
import com.ss.android.download.api.download.DownloadModel;
import com.ss.android.download.api.download.DownloadStatusChangeListener;
import com.ss.android.download.api.download.DownloadStatusChangeListenerForInstall;
import com.ss.android.download.api.download.extend.DownloadCompletedListener;
import com.ss.android.download.api.model.DownloadShortInfo;
import com.ss.android.download.api.runtime.IAdSDKSettingsProvider;
import com.ss.android.download.api.settings.TTDownloadSettingsAdapter;
import com.ss.android.download.api.settings.TTDownloadSettingsModel;
import com.ss.android.downloadad.api.download.AdDownloadController;
import com.ss.android.downloadad.api.download.AdDownloadModel;
import com.ss.android.downloadad.api.model.NativeDownloadModel;
import com.ss.android.downloadlib.addownload.CommonDownloadHandler;
import com.ss.android.downloadlib.addownload.DownloadAdRuntimeProvider;
import com.ss.android.downloadlib.addownload.DownloadHandler;
import com.ss.android.downloadlib.addownload.DownloadHelper;
import com.ss.android.downloadlib.addownload.DownloadInsideHelper;
import com.ss.android.downloadlib.addownload.DownloadTaskKeyManager;
import com.ss.android.downloadlib.addownload.GlobalInfo;
import com.ss.android.downloadlib.addownload.compliance.AdLpComplianceManager;
import com.ss.android.downloadlib.addownload.compliance.OriginUrlCache;
import com.ss.android.downloadlib.addownload.model.ModelManager;
import com.ss.android.downloadlib.utils.AntiHijackUtils;
import com.ss.android.downloadlib.utils.TLogger;
import com.ss.android.downloadlib.utils.TTDownloaderLogger;
import com.ss.android.downloadlib.utils.ToolUtils;
import com.ss.android.socialbase.downloader.downloader.Downloader;
import com.ss.android.socialbase.downloader.exception.BaseException;
import com.ss.android.socialbase.downloader.model.DownloadInfo;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.xiaomi.mipush.sdk.Constants;
import java.lang.ref.Reference;
import java.lang.ref.SoftReference;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import org.json.JSONObject;

/* loaded from: classes35.dex */
public class DownloadDispatcher {
    public static final String TAG = "DownloadDispatcher";
    public static volatile DownloadDispatcher sAdDownloadDispatcher = null;
    public long mLastClearHandlerPoolTimeStamp;
    public final Handler mainHandler;
    public final List<DownloadHandler> mUsableDownloadHandlerPool = new CopyOnWriteArrayList();
    public final Map<String, DownloadHandler> mUsingDownloadHandlerPool = new ConcurrentHashMap();
    public final CopyOnWriteArrayList<Object> mDownloadCompletedListenerList = new CopyOnWriteArrayList<>();

    public Handler getMainHandler() {
        return this.mainHandler;
    }

    public static DownloadDispatcher getInstance() {
        if (sAdDownloadDispatcher == null) {
            synchronized (DownloadDispatcher.class) {
                if (sAdDownloadDispatcher == null) {
                    sAdDownloadDispatcher = new DownloadDispatcher();
                }
            }
        }
        return sAdDownloadDispatcher;
    }

    private void tryClearHandlerPool() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (jCurrentTimeMillis - this.mLastClearHandlerPoolTimeStamp < Constants.ASSEMBLE_PUSH_NETWORK_INTERVAL) {
            return;
        }
        this.mLastClearHandlerPoolTimeStamp = jCurrentTimeMillis;
        if (!this.mUsableDownloadHandlerPool.isEmpty()) {
            clearUsableHandlerPool();
        }
    }

    public DownloadDispatcher() {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "DownloadDispatcher_<init>_mainHandler");
        this.mainHandler = transmitHandler;
    }

    private void clearUsableHandlerPool() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        ArrayList arrayList = new ArrayList();
        for (DownloadHandler downloadHandler : this.mUsableDownloadHandlerPool) {
            if (!downloadHandler.isBind() && jCurrentTimeMillis - downloadHandler.getLastWorkTime() > Constants.ASSEMBLE_PUSH_NETWORK_INTERVAL) {
                downloadHandler.resetHandlerInfo();
                arrayList.add(downloadHandler);
            }
        }
        if (!arrayList.isEmpty()) {
            this.mUsableDownloadHandlerPool.removeAll(arrayList);
        }
    }

    public void cancel(String str) {
        cancel(str, false, null);
    }

    public void notifyDownloadCanceled(final DownloadInfo downloadInfo) {
        this.mainHandler.post(new Runnable() { // from class: com.ss.android.downloadlib.DownloadDispatcher.5
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                Iterator<Object> it = DownloadDispatcher.this.mDownloadCompletedListenerList.iterator();
                while (it.hasNext()) {
                    Object next = it.next();
                    if (next instanceof DownloadCompletedListener) {
                        ((DownloadCompletedListener) next).onCanceled(downloadInfo);
                    } else {
                        if (next instanceof SoftReference) {
                            SoftReference softReference = (SoftReference) next;
                            if (softReference.get() instanceof DownloadCompletedListener) {
                                ((DownloadCompletedListener) softReference.get()).onCanceled(downloadInfo);
                            }
                        }
                        if (next instanceof WeakReference) {
                            Reference reference = (Reference) next;
                            if (reference.get() instanceof DownloadCompletedListener) {
                                ((DownloadCompletedListener) reference.get()).onCanceled(downloadInfo);
                            }
                        }
                    }
                }
            }
        });
    }

    public void notifyJumpInstall(final NativeDownloadModel nativeDownloadModel) {
        this.mainHandler.post(new Runnable() { // from class: com.ss.android.downloadlib.DownloadDispatcher.6
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                List<DownloadStatusChangeListenerForInstall> downloadStatusListenerForInstalls = DownloadDispatcher.getDownloadStatusListenerForInstalls(nativeDownloadModel);
                if (downloadStatusListenerForInstalls != null) {
                    for (DownloadStatusChangeListenerForInstall downloadStatusChangeListenerForInstall : downloadStatusListenerForInstalls) {
                        if (nativeDownloadModel.getModel().isAutoInstall() && nativeDownloadModel.getJumpInstallTime() == 1) {
                            downloadStatusChangeListenerForInstall.onJumpInstall(DownloadDispatcher.this.getDownloadShortInfoByNativeModel(nativeDownloadModel), 1);
                        } else {
                            downloadStatusChangeListenerForInstall.onJumpInstall(DownloadDispatcher.this.getDownloadShortInfoByNativeModel(nativeDownloadModel), 0);
                        }
                    }
                }
            }
        });
    }

    public static List<DownloadStatusChangeListenerForInstall> getDownloadStatusListenerForInstalls(NativeDownloadModel nativeDownloadModel) {
        CommonDownloadHandler commonDownloadHandler = getInstance().getCommonDownloadHandler(nativeDownloadModel.getDownloadUrl());
        if (commonDownloadHandler != null) {
            return DownloadHelper.getDownloadListeners(DownloadStatusChangeListenerForInstall.class, commonDownloadHandler.getStatusChangeListenerMap());
        }
        return null;
    }

    public DownloadShortInfo getDownloadShortInfoByNativeModel(NativeDownloadModel nativeDownloadModel) {
        DownloadInfo downloadInfo = Downloader.getInstance(GlobalInfo.getContext()).getDownloadInfo(nativeDownloadModel.getDownloadId());
        DownloadShortInfo downloadShortInfo = new DownloadShortInfo();
        downloadShortInfo.updateFromNewDownloadInfo(downloadInfo);
        downloadShortInfo.updateFromNativeDownloadModel(nativeDownloadModel);
        return downloadShortInfo;
    }

    public String getRealDownloadUrl(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        String newUrl = OriginUrlCache.getInstance().getNewUrl(str);
        if (!TextUtils.isEmpty(newUrl)) {
            return newUrl;
        }
        return str;
    }

    public boolean isStarted(String str) {
        DownloadHandler downloadHandler;
        String realDownloadUrl = getRealDownloadUrl(str);
        if (TextUtils.isEmpty(realDownloadUrl) || (downloadHandler = this.mUsingDownloadHandlerPool.get(realDownloadUrl)) == null || !downloadHandler.isDownloadStarted()) {
            return false;
        }
        return true;
    }

    private void tryMoveListenerToRealHandlerWhenJumpDetailLp(DownloadModel downloadModel) {
        if (downloadModel != null && AdLpComplianceManager.getInstance().shouldMoveListenerToOtherHandler(downloadModel) == 1) {
            String originUrl = OriginUrlCache.INSTANCE.getOriginUrl(downloadModel.getDownloadUrl());
            if (!TextUtils.isEmpty(originUrl)) {
                moveDownloadStatusListener(originUrl, downloadModel.getDownloadUrl());
            }
        }
    }

    public void addDownloadCompletedListener(DownloadCompletedListener downloadCompletedListener) {
        if (downloadCompletedListener != null) {
            TTDownloadSettingsModel tTDownloadSettingsModel = TTDownloadSettingsAdapter.INSTANCE.get();
            if (tTDownloadSettingsModel != null && tTDownloadSettingsModel.getFixSoftListener() == 1) {
                this.mDownloadCompletedListenerList.add(new WeakReference(downloadCompletedListener));
            } else {
                this.mDownloadCompletedListenerList.add(new SoftReference(downloadCompletedListener));
            }
        }
    }

    public String getRealDownloadUrl(DownloadModel downloadModel) {
        if (downloadModel != null && !TextUtils.isEmpty(downloadModel.getDownloadUrl())) {
            String newUrl = OriginUrlCache.getInstance().getNewUrl(downloadModel.getDownloadUrl());
            if (!TextUtils.isEmpty(newUrl)) {
                ((AdDownloadModel) downloadModel).setDownloadUrl(newUrl);
            }
            return downloadModel.getDownloadUrl();
        }
        return null;
    }

    public void removeDownloadCompletedListener(DownloadCompletedListener downloadCompletedListener) {
        Iterator<Object> it = this.mDownloadCompletedListenerList.iterator();
        while (it.hasNext()) {
            Object next = it.next();
            if ((next instanceof SoftReference) && ((SoftReference) next).get() == downloadCompletedListener) {
                this.mDownloadCompletedListenerList.remove(next);
                return;
            } else if ((next instanceof WeakReference) && ((Reference) next).get() == downloadCompletedListener) {
                this.mDownloadCompletedListenerList.remove(next);
                return;
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x003c  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x003f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public com.ss.android.downloadlib.addownload.CommonDownloadHandler getCommonDownloadHandler(java.lang.String r5) {
        /*
            r4 = this;
            java.util.Map<java.lang.String, com.ss.android.downloadlib.addownload.DownloadHandler> r0 = r4.mUsingDownloadHandlerPool
            r3 = 0
            if (r0 == 0) goto L75
            int r0 = r0.size()
            if (r0 == 0) goto L75
            boolean r0 = android.text.TextUtils.isEmpty(r5)
            if (r0 != 0) goto L75
            com.ss.android.downloadlib.addownload.model.ModelManager r1 = com.ss.android.downloadlib.addownload.model.ModelManager.getInstance()
            r0 = 1
            com.ss.android.download.api.download.DownloadModel r2 = r1.getDownloadModel(r5, r0)
            if (r2 == 0) goto L3f
            boolean r0 = r2 instanceof com.ss.android.downloadad.api.download.AdDownloadModel
            if (r0 == 0) goto L3f
            com.ss.android.downloadad.api.download.AdDownloadModel r2 = (com.ss.android.downloadad.api.download.AdDownloadModel) r2
            java.lang.String r0 = r2.getDownloadHandlerTaskKey()
            boolean r0 = android.text.TextUtils.isEmpty(r0)
            if (r0 != 0) goto L3f
            java.util.Map<java.lang.String, com.ss.android.downloadlib.addownload.DownloadHandler> r1 = r4.mUsingDownloadHandlerPool
            java.lang.String r0 = r2.getDownloadHandlerTaskKey()
            java.lang.Object r0 = r1.get(r0)
            com.ss.android.downloadlib.addownload.DownloadHandler r0 = (com.ss.android.downloadlib.addownload.DownloadHandler) r0
        L38:
            boolean r1 = r0 instanceof com.ss.android.downloadlib.addownload.CommonDownloadHandler
            if (r1 == 0) goto L75
            com.ss.android.downloadlib.addownload.CommonDownloadHandler r0 = (com.ss.android.downloadlib.addownload.CommonDownloadHandler) r0
            return r0
        L3f:
            com.ss.android.downloadlib.addownload.DownloadTaskKeyManager r0 = com.ss.android.downloadlib.addownload.DownloadTaskKeyManager.getInstance()
            java.lang.String r0 = r0.getTaskKeyByUrl(r5)
            boolean r0 = android.text.TextUtils.isEmpty(r0)
            if (r0 != 0) goto L5e
            java.util.Map<java.lang.String, com.ss.android.downloadlib.addownload.DownloadHandler> r1 = r4.mUsingDownloadHandlerPool
            com.ss.android.downloadlib.addownload.DownloadTaskKeyManager r0 = com.ss.android.downloadlib.addownload.DownloadTaskKeyManager.getInstance()
            java.lang.String r0 = r0.getTaskKeyByUrl(r5)
            java.lang.Object r0 = r1.get(r0)
            com.ss.android.downloadlib.addownload.DownloadHandler r0 = (com.ss.android.downloadlib.addownload.DownloadHandler) r0
            goto L38
        L5e:
            java.util.Map<java.lang.String, com.ss.android.downloadlib.addownload.DownloadHandler> r1 = r4.mUsingDownloadHandlerPool
            java.lang.String r0 = r4.getRealDownloadUrl(r5)
            java.lang.Object r0 = r1.get(r0)
            com.ss.android.downloadlib.addownload.DownloadHandler r0 = (com.ss.android.downloadlib.addownload.DownloadHandler) r0
            if (r0 != 0) goto L38
            java.util.Map<java.lang.String, com.ss.android.downloadlib.addownload.DownloadHandler> r0 = r4.mUsingDownloadHandlerPool
            java.lang.Object r0 = r0.get(r5)
            com.ss.android.downloadlib.addownload.DownloadHandler r0 = (com.ss.android.downloadlib.addownload.DownloadHandler) r0
            goto L38
        L75:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.downloadlib.DownloadDispatcher.getCommonDownloadHandler(java.lang.String):com.ss.android.downloadlib.addownload.CommonDownloadHandler");
    }

    public void notifyDownloadFinished(final DownloadInfo downloadInfo, final String str) {
        this.mainHandler.post(new Runnable() { // from class: com.ss.android.downloadlib.DownloadDispatcher.3
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                Iterator<Object> it = DownloadDispatcher.this.mDownloadCompletedListenerList.iterator();
                while (it.hasNext()) {
                    Object next = it.next();
                    if (next instanceof DownloadCompletedListener) {
                        ((DownloadCompletedListener) next).onDownloadFinished(downloadInfo, str);
                    } else {
                        if (next instanceof SoftReference) {
                            SoftReference softReference = (SoftReference) next;
                            if (softReference.get() instanceof DownloadCompletedListener) {
                                ((DownloadCompletedListener) softReference.get()).onDownloadFinished(downloadInfo, str);
                            }
                        }
                        if (next instanceof WeakReference) {
                            Reference reference = (Reference) next;
                            if (reference.get() instanceof DownloadCompletedListener) {
                                ((DownloadCompletedListener) reference.get()).onDownloadFinished(downloadInfo, str);
                            }
                        }
                    }
                }
            }
        });
    }

    public void notifyInstallFailed(final NativeDownloadModel nativeDownloadModel, final int i) {
        this.mainHandler.post(new Runnable() { // from class: com.ss.android.downloadlib.DownloadDispatcher.7
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                List<DownloadStatusChangeListenerForInstall> downloadStatusListenerForInstalls = DownloadDispatcher.getDownloadStatusListenerForInstalls(nativeDownloadModel);
                if (downloadStatusListenerForInstalls != null) {
                    Iterator<DownloadStatusChangeListenerForInstall> it = downloadStatusListenerForInstalls.iterator();
                    while (it.hasNext()) {
                        it.next().onInstallFailed(DownloadDispatcher.this.getDownloadShortInfoByNativeModel(nativeDownloadModel), i);
                    }
                }
            }
        });
    }

    public void notifyInstalled(final DownloadInfo downloadInfo, final String str) {
        this.mainHandler.post(new Runnable() { // from class: com.ss.android.downloadlib.DownloadDispatcher.4
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                Iterator<Object> it = DownloadDispatcher.this.mDownloadCompletedListenerList.iterator();
                while (it.hasNext()) {
                    Object next = it.next();
                    if (next instanceof DownloadCompletedListener) {
                        ((DownloadCompletedListener) next).onInstalled(downloadInfo, str);
                    } else {
                        if (next instanceof SoftReference) {
                            SoftReference softReference = (SoftReference) next;
                            if (softReference.get() instanceof DownloadCompletedListener) {
                                ((DownloadCompletedListener) softReference.get()).onInstalled(downloadInfo, str);
                            }
                        }
                        if (next instanceof WeakReference) {
                            Reference reference = (Reference) next;
                            if (reference.get() instanceof DownloadCompletedListener) {
                                ((DownloadCompletedListener) reference.get()).onInstalled(downloadInfo, str);
                            }
                        }
                    }
                }
            }
        });
    }

    public boolean moveDownloadStatusListener(String str, String str2) {
        Map<String, DownloadHandler> map;
        Set<Map.Entry<Integer, Object>> setEntrySet;
        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2) && (map = this.mUsingDownloadHandlerPool) != null && map.size() != 0) {
            DownloadHandler downloadHandler = this.mUsingDownloadHandlerPool.get(str);
            DownloadHandler downloadHandler2 = this.mUsingDownloadHandlerPool.get(str2);
            if (downloadHandler == null || downloadHandler2 == null || !(downloadHandler instanceof CommonDownloadHandler) || (setEntrySet = ((CommonDownloadHandler) downloadHandler).getStatusChangeListenerMap().entrySet()) == null) {
                return false;
            }
            for (Map.Entry<Integer, Object> entry : setEntrySet) {
                Integer key = entry.getKey();
                Object value = entry.getValue();
                if (value instanceof DownloadStatusChangeListener) {
                    downloadHandler2.addStatusChangeListener(key.intValue(), (DownloadStatusChangeListener) value);
                } else if (value instanceof SoftReference) {
                    SoftReference softReference = (SoftReference) value;
                    if (softReference.get() instanceof DownloadStatusChangeListener) {
                        downloadHandler2.addStatusChangeListener(key.intValue(), (DownloadStatusChangeListener) softReference.get());
                    }
                }
            }
            this.mUsingDownloadHandlerPool.remove(str);
            return true;
        }
        return false;
    }

    public boolean reBindHandler(String str, DownloadModel downloadModel) {
        if (!TextUtils.isEmpty(str) && downloadModel != null) {
            CommonDownloadHandler commonDownloadHandler = getInstance().getCommonDownloadHandler(str);
            if (commonDownloadHandler != null && this.mUsingDownloadHandlerPool.containsKey(str)) {
                this.mUsingDownloadHandlerPool.remove(str);
                commonDownloadHandler.setDownloadModel(downloadModel, 0);
                this.mUsingDownloadHandlerPool.put(downloadModel.getDownloadUrl(), commonDownloadHandler);
                return true;
            }
            if (getInstance().getCommonDownloadHandler(downloadModel.getDownloadUrl()) != null && this.mUsingDownloadHandlerPool.containsKey(downloadModel.getDownloadUrl())) {
                return true;
            }
            DownloadController downloadController = ModelManager.getInstance().getDownloadController(downloadModel.getId());
            DownloadEventConfig downloadEventConfig = ModelManager.getInstance().getDownloadEventConfig(downloadModel.getId());
            createNewHandler(GlobalInfo.getContext(), 0, null, downloadModel);
            CommonDownloadHandler commonDownloadHandler2 = getInstance().getCommonDownloadHandler(downloadModel.getDownloadUrl());
            if (commonDownloadHandler2 != null) {
                commonDownloadHandler2.setModelId(downloadModel.getId());
                commonDownloadHandler2.setDownloadModel(downloadModel, 0).setDownloadEventConfig(downloadEventConfig).setDownloadController(downloadController);
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0099  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void unbind(java.lang.String r10, int r11) {
        /*
            r9 = this;
            java.lang.String r6 = r9.getRealDownloadUrl(r10)
            boolean r0 = android.text.TextUtils.isEmpty(r6)
            if (r0 == 0) goto Lb
            return
        Lb:
            com.ss.android.downloadlib.addownload.model.ModelManager r0 = com.ss.android.downloadlib.addownload.model.ModelManager.getInstance()
            r7 = 1
            com.ss.android.download.api.download.DownloadModel r8 = r0.getDownloadModel(r6, r7)
            com.ss.android.downloadlib.utils.TTDownloaderLogger r5 = com.ss.android.downloadlib.utils.TTDownloaderLogger.INSTANCE
            java.lang.String r4 = com.ss.android.downloadlib.DownloadDispatcher.TAG
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "解析出的DownloadModel信息为:"
            r1.append(r0)
            r0 = 0
            org.json.JSONObject r0 = com.ss.android.downloadlib.utils.ToolUtils.generateTLoggerReport(r8, r0, r0)
            r1.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            java.lang.String r3 = "unbind"
            r5.innerLogD(r4, r3, r0)
            boolean r0 = r8 instanceof com.ss.android.downloadad.api.download.AdDownloadModel
            if (r0 == 0) goto L99
            r1 = r8
            com.ss.android.downloadad.api.download.AdDownloadModel r1 = (com.ss.android.downloadad.api.download.AdDownloadModel) r1
            java.lang.String r0 = r1.getDownloadHandlerTaskKey()
            boolean r0 = android.text.TextUtils.isEmpty(r0)
            if (r0 != 0) goto L99
            java.lang.String r0 = "从DownloadModel中获取到taskkey,使用taskkey解绑"
            r5.innerLogD(r4, r3, r0)
            java.lang.String r2 = r1.getDownloadHandlerTaskKey()
            java.util.Map<java.lang.String, com.ss.android.downloadlib.addownload.DownloadHandler> r0 = r9.mUsingDownloadHandlerPool
            java.lang.Object r0 = r0.get(r2)
            com.ss.android.downloadlib.addownload.DownloadHandler r0 = (com.ss.android.downloadlib.addownload.DownloadHandler) r0
        L54:
            if (r0 == 0) goto L110
            boolean r1 = r0.onUnbind(r11)
            if (r1 == 0) goto L6f
            java.util.List<com.ss.android.downloadlib.addownload.DownloadHandler> r1 = r9.mUsableDownloadHandlerPool
            r1.add(r0)
            if (r7 == 0) goto L8c
            java.util.Map<java.lang.String, com.ss.android.downloadlib.addownload.DownloadHandler> r0 = r9.mUsingDownloadHandlerPool
            r0.remove(r2)
            com.ss.android.downloadlib.addownload.DownloadTaskKeyManager r0 = com.ss.android.downloadlib.addownload.DownloadTaskKeyManager.getInstance()
            r0.unBindMapByTaskKey(r2)
        L6f:
            r9.tryClearHandlerPool()
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "当前正在使用的handler数量为:"
            r1.append(r0)
            java.util.Map<java.lang.String, com.ss.android.downloadlib.addownload.DownloadHandler> r0 = r9.mUsingDownloadHandlerPool
            int r0 = r0.size()
            r1.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            r5.innerLogD(r4, r3, r0)
            return
        L8c:
            java.util.Map<java.lang.String, com.ss.android.downloadlib.addownload.DownloadHandler> r0 = r9.mUsingDownloadHandlerPool
            r0.remove(r6)
            com.ss.android.downloadlib.addownload.DownloadTaskKeyManager r0 = com.ss.android.downloadlib.addownload.DownloadTaskKeyManager.getInstance()
            r0.unbindMapByUrl(r6)
            goto L6f
        L99:
            com.ss.android.downloadlib.addownload.DownloadTaskKeyManager r0 = com.ss.android.downloadlib.addownload.DownloadTaskKeyManager.getInstance()
            java.lang.String r0 = r0.getTaskKeyByUrl(r6)
            boolean r0 = android.text.TextUtils.isEmpty(r0)
            java.lang.String r2 = ""
            if (r0 != 0) goto Lbb
            java.util.Map<java.lang.String, com.ss.android.downloadlib.addownload.DownloadHandler> r1 = r9.mUsingDownloadHandlerPool
            com.ss.android.downloadlib.addownload.DownloadTaskKeyManager r0 = com.ss.android.downloadlib.addownload.DownloadTaskKeyManager.getInstance()
            java.lang.String r0 = r0.getTaskKeyByUrl(r6)
            java.lang.Object r0 = r1.get(r0)
            com.ss.android.downloadlib.addownload.DownloadHandler r0 = (com.ss.android.downloadlib.addownload.DownloadHandler) r0
        Lb9:
            r7 = 0
            goto L54
        Lbb:
            com.ss.android.downloadlib.addownload.DownloadTaskKeyManager r0 = com.ss.android.downloadlib.addownload.DownloadTaskKeyManager.getInstance()
            boolean r0 = r0.checkEnableTaskKeyForOrderDownload(r8)
            if (r0 == 0) goto L107
            java.lang.String r0 = "预约下载场景站内信挽留场景的解绑场景,需要使用taskkey"
            r5.innerLogD(r4, r3, r0)
            com.ss.android.downloadlib.addownload.model.ModelManager r1 = com.ss.android.downloadlib.addownload.model.ModelManager.getInstance()
            java.lang.String r0 = r8.getPackageName()
            com.ss.android.downloadad.api.model.NativeDownloadModel r8 = r1.getNativeModelByPkg(r0)
            if (r8 == 0) goto L110
            java.lang.String r0 = r8.getDownloadHandlerTaskKey()
            boolean r0 = android.text.TextUtils.isEmpty(r0)
            if (r0 != 0) goto L110
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "在NativeDownloadModel中持久化存储的taskkey信息为:"
            r1.append(r0)
            java.lang.String r0 = r8.getDownloadHandlerTaskKey()
            r1.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            r5.innerLogD(r4, r3, r0)
            java.util.Map<java.lang.String, com.ss.android.downloadlib.addownload.DownloadHandler> r1 = r9.mUsingDownloadHandlerPool
            java.lang.String r0 = r8.getDownloadHandlerTaskKey()
            java.lang.Object r0 = r1.get(r0)
            com.ss.android.downloadlib.addownload.DownloadHandler r0 = (com.ss.android.downloadlib.addownload.DownloadHandler) r0
            goto L54
        L107:
            java.util.Map<java.lang.String, com.ss.android.downloadlib.addownload.DownloadHandler> r0 = r9.mUsingDownloadHandlerPool
            java.lang.Object r0 = r0.get(r6)
            com.ss.android.downloadlib.addownload.DownloadHandler r0 = (com.ss.android.downloadlib.addownload.DownloadHandler) r0
            goto Lb9
        L110:
            java.lang.String r0 = "传入的参数无法获取到DownloadHandler,资源释放失败,可以查看文档:https://bytedance.larkoffice.com/docx/GJQYduiZcodulmxeWyacncYbndw,如果还有疑问找@wangzihan.72"
            r5.innerLogD(r4, r3, r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.downloadlib.DownloadDispatcher.unbind(java.lang.String, int):void");
    }

    public void cancel(String str, boolean z, JSONObject jSONObject) {
        cancel(str, z, jSONObject, false);
    }

    public void notifyDownloadFailed(final DownloadInfo downloadInfo, final BaseException baseException, final String str) {
        this.mainHandler.post(new Runnable() { // from class: com.ss.android.downloadlib.DownloadDispatcher.2
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                Iterator<Object> it = DownloadDispatcher.this.mDownloadCompletedListenerList.iterator();
                while (it.hasNext()) {
                    Object next = it.next();
                    if (next instanceof DownloadCompletedListener) {
                        ((DownloadCompletedListener) next).onDownloadFailed(downloadInfo, baseException, str);
                    } else {
                        if (next instanceof SoftReference) {
                            SoftReference softReference = (SoftReference) next;
                            if (softReference.get() instanceof DownloadCompletedListener) {
                                ((DownloadCompletedListener) softReference.get()).onDownloadFailed(downloadInfo, baseException, str);
                            }
                        }
                        if (next instanceof WeakReference) {
                            Reference reference = (Reference) next;
                            if (reference.get() instanceof DownloadCompletedListener) {
                                ((DownloadCompletedListener) reference.get()).onDownloadFailed(downloadInfo, baseException, str);
                            }
                        }
                    }
                }
            }
        });
    }

    public void notifyDownloadStart(final DownloadModel downloadModel, final DownloadController downloadController, final DownloadEventConfig downloadEventConfig) {
        this.mainHandler.post(new Runnable() { // from class: com.ss.android.downloadlib.DownloadDispatcher.1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                Iterator<Object> it = DownloadDispatcher.this.mDownloadCompletedListenerList.iterator();
                while (it.hasNext()) {
                    Object next = it.next();
                    if (next instanceof DownloadCompletedListener) {
                        ((DownloadCompletedListener) next).onDownloadStart(downloadModel, downloadController, downloadEventConfig);
                    } else {
                        if (next instanceof SoftReference) {
                            SoftReference softReference = (SoftReference) next;
                            if (softReference.get() instanceof DownloadCompletedListener) {
                                ((DownloadCompletedListener) softReference.get()).onDownloadStart(downloadModel, downloadController, downloadEventConfig);
                            }
                        }
                        if (next instanceof WeakReference) {
                            Reference reference = (Reference) next;
                            if (reference.get() instanceof DownloadCompletedListener) {
                                ((DownloadCompletedListener) reference.get()).onDownloadStart(downloadModel, downloadController, downloadEventConfig);
                            }
                        }
                    }
                }
            }
        });
    }

    public void unbind(String str, int i, boolean z) {
        DownloadHandler downloadHandler;
        if (z && (downloadHandler = this.mUsingDownloadHandlerPool.get(str)) != null) {
            if (downloadHandler.onUnbind(i)) {
                this.mUsableDownloadHandlerPool.add(downloadHandler);
                this.mUsingDownloadHandlerPool.remove(str);
                DownloadTaskKeyManager.getInstance().unBindMapByTaskKey(str);
            }
            tryClearHandlerPool();
            return;
        }
        TTDownloaderLogger.INSTANCE.innerLogD(TAG, "unbind", "传入的参数无法获取到DownloadHandler,资源释放失败,可以查看文档:https://bytedance.larkoffice.com/docx/GJQYduiZcodulmxeWyacncYbndw,如果还有疑问找@wangzihan.72");
    }

    public void action(String str, long j, int i) {
        action(str, j, i, null, null);
    }

    private void createNewHandler(Context context, int i, DownloadStatusChangeListener downloadStatusChangeListener, DownloadModel downloadModel) {
        if (downloadModel == null) {
            return;
        }
        CommonDownloadHandler commonDownloadHandler = new CommonDownloadHandler();
        commonDownloadHandler.setContext(context);
        commonDownloadHandler.addStatusChangeListener(i, downloadStatusChangeListener).setDownloadModel(downloadModel, 0).onBind();
        this.mUsingDownloadHandlerPool.put(downloadModel.getDownloadUrl(), commonDownloadHandler);
    }

    private synchronized void tryReuseIdleHandler(Context context, int i, DownloadStatusChangeListener downloadStatusChangeListener, DownloadModel downloadModel) {
        if (this.mUsableDownloadHandlerPool.size() <= 0) {
            createNewHandler(context, i, downloadStatusChangeListener, downloadModel);
        } else {
            DownloadHandler downloadHandlerRemove = this.mUsableDownloadHandlerPool.remove(0);
            downloadHandlerRemove.setContext(context).addStatusChangeListener(i, downloadStatusChangeListener).setDownloadModel(downloadModel, 0).onBind();
            this.mUsingDownloadHandlerPool.put(downloadModel.getDownloadUrl(), downloadHandlerRemove);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x006e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void cancel(java.lang.String r8, boolean r9, org.json.JSONObject r10, boolean r11) {
        /*
            r7 = this;
            com.ss.android.downloadlib.utils.TTDownloaderLogger r4 = com.ss.android.downloadlib.utils.TTDownloaderLogger.INSTANCE
            java.lang.String r3 = com.ss.android.downloadlib.DownloadDispatcher.TAG
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "执行cancel方法，传入的downloadUrl为:"
            r1.append(r0)
            r1.append(r8)
            java.lang.String r0 = "是否要展示取消的确认弹窗:"
            r1.append(r0)
            r0 = r9 ^ 1
            r1.append(r0)
            java.lang.String r0 = "是否要删除数据model"
            r1.append(r0)
            r1.append(r11)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            java.lang.String r2 = "cancel"
            r4.innerLogD(r3, r2, r0)
            java.lang.String r5 = r7.getRealDownloadUrl(r8)
            boolean r0 = android.text.TextUtils.isEmpty(r5)
            if (r0 == 0) goto L36
            return
        L36:
            com.ss.android.downloadlib.addownload.model.ModelManager r1 = com.ss.android.downloadlib.addownload.model.ModelManager.getInstance()
            r0 = 1
            com.ss.android.download.api.download.DownloadModel r6 = r1.getDownloadModel(r5, r0)
            if (r6 == 0) goto L6e
            boolean r0 = r6 instanceof com.ss.android.downloadad.api.download.AdDownloadModel
            if (r0 == 0) goto L6e
            com.ss.android.downloadad.api.download.AdDownloadModel r6 = (com.ss.android.downloadad.api.download.AdDownloadModel) r6
            java.lang.String r0 = r6.getDownloadHandlerTaskKey()
            boolean r0 = android.text.TextUtils.isEmpty(r0)
            if (r0 != 0) goto L6e
            java.util.Map<java.lang.String, com.ss.android.downloadlib.addownload.DownloadHandler> r1 = r7.mUsingDownloadHandlerPool
            java.lang.String r0 = r6.getDownloadHandlerTaskKey()
            java.lang.Object r1 = r1.get(r0)
            com.ss.android.downloadlib.addownload.DownloadHandler r1 = (com.ss.android.downloadlib.addownload.DownloadHandler) r1
        L5d:
            if (r1 == 0) goto L68
            r1.cancelDownload(r9, r10)
        L62:
            if (r11 == 0) goto L67
            r1.deleteModel(r5)
        L67:
            return
        L68:
            java.lang.String r0 = "传入的参数无法获取到DownloadHandler,无法取消下载任务,可以查看文档:https://bytedance.larkoffice.com/docx/GJQYduiZcodulmxeWyacncYbndw"
            r4.innerLogD(r3, r2, r0)
            goto L62
        L6e:
            com.ss.android.downloadlib.addownload.DownloadTaskKeyManager r0 = com.ss.android.downloadlib.addownload.DownloadTaskKeyManager.getInstance()
            java.lang.String r0 = r0.getTaskKeyByUrl(r5)
            boolean r0 = android.text.TextUtils.isEmpty(r0)
            if (r0 != 0) goto L8d
            java.util.Map<java.lang.String, com.ss.android.downloadlib.addownload.DownloadHandler> r1 = r7.mUsingDownloadHandlerPool
            com.ss.android.downloadlib.addownload.DownloadTaskKeyManager r0 = com.ss.android.downloadlib.addownload.DownloadTaskKeyManager.getInstance()
            java.lang.String r0 = r0.getTaskKeyByUrl(r5)
            java.lang.Object r1 = r1.get(r0)
            com.ss.android.downloadlib.addownload.DownloadHandler r1 = (com.ss.android.downloadlib.addownload.DownloadHandler) r1
            goto L5d
        L8d:
            java.util.Map<java.lang.String, com.ss.android.downloadlib.addownload.DownloadHandler> r0 = r7.mUsingDownloadHandlerPool
            java.lang.Object r1 = r0.get(r5)
            com.ss.android.downloadlib.addownload.DownloadHandler r1 = (com.ss.android.downloadlib.addownload.DownloadHandler) r1
            goto L5d
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.downloadlib.DownloadDispatcher.cancel(java.lang.String, boolean, org.json.JSONObject, boolean):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x0161  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void bind(android.content.Context r17, int r18, com.ss.android.download.api.download.DownloadStatusChangeListener r19, com.ss.android.download.api.download.DownloadModel r20) {
        /*
            Method dump skipped, instructions count: 427
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.downloadlib.DownloadDispatcher.bind(android.content.Context, int, com.ss.android.download.api.download.DownloadStatusChangeListener, com.ss.android.download.api.download.DownloadModel):void");
    }

    private synchronized void tryReuseIdleHandler(Context context, int i, DownloadStatusChangeListener downloadStatusChangeListener, DownloadModel downloadModel, String str) {
        if (this.mUsableDownloadHandlerPool.size() <= 0) {
            createNewHandler(context, i, downloadStatusChangeListener, downloadModel, str);
        } else {
            DownloadHandler downloadHandlerRemove = this.mUsableDownloadHandlerPool.remove(0);
            downloadHandlerRemove.setContext(context).addStatusChangeListener(i, downloadStatusChangeListener).setDownloadModel(downloadModel, 0).setDownloadTaskKey(str).onBind();
            this.mUsingDownloadHandlerPool.put(str, downloadHandlerRemove);
            DownloadTaskKeyManager.getInstance().addDownloadUrlToTaskKey(str, downloadModel.getDownloadUrl());
        }
    }

    public void action(String str, long j, int i, DownloadEventConfig downloadEventConfig, DownloadController downloadController) {
        action(str, j, i, downloadEventConfig, downloadController, null, null, null);
    }

    private void createNewHandler(Context context, int i, DownloadStatusChangeListener downloadStatusChangeListener, DownloadModel downloadModel, String str) {
        if (downloadModel == null) {
            return;
        }
        CommonDownloadHandler commonDownloadHandler = new CommonDownloadHandler();
        commonDownloadHandler.setContext(context);
        commonDownloadHandler.addStatusChangeListener(i, downloadStatusChangeListener).setDownloadModel(downloadModel, 0).setDownloadTaskKey(str).onBind();
        this.mUsingDownloadHandlerPool.put(str, commonDownloadHandler);
        DownloadTaskKeyManager.getInstance().addDownloadUrlToTaskKey(str, downloadModel.getDownloadUrl());
    }

    public CommonDownloadHandler trickAction(String str, long j, int i, DownloadEventConfig downloadEventConfig, DownloadController downloadController) {
        String realDownloadUrl = getRealDownloadUrl(str);
        if (TextUtils.isEmpty(realDownloadUrl)) {
            return null;
        }
        DownloadHandler downloadHandler = this.mUsingDownloadHandlerPool.get(realDownloadUrl);
        if (!(downloadHandler instanceof CommonDownloadHandler)) {
            return null;
        }
        DownloadModel downloadModel = ModelManager.getInstance().getDownloadModel(downloadHandler.getDownloadAdId());
        TLogger.v("trickAction", ToolUtils.generateTLoggerReport(downloadModel, downloadController, downloadEventConfig));
        TTDownloaderLogger.INSTANCE.innerLogD(TAG, "trickAction", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(ToolUtils.generateTLoggerReport(downloadModel, downloadController, downloadEventConfig)));
        downloadHandler.setModelId(j).setDownloadEventConfig(downloadEventConfig).setDownloadController(downloadController);
        return (CommonDownloadHandler) downloadHandler;
    }

    public void action(String str, long j, int i, DownloadEventConfig downloadEventConfig, DownloadController downloadController, IDownloadButtonClickListener iDownloadButtonClickListener) {
        action(str, j, i, downloadEventConfig, downloadController, null, iDownloadButtonClickListener, null);
    }

    public void action(String str, long j, int i, DownloadEventConfig downloadEventConfig, DownloadController downloadController, JSONObject jSONObject) {
        action(str, j, i, downloadEventConfig, downloadController, null, null, jSONObject);
    }

    public void action(String str, long j, int i, DownloadEventConfig downloadEventConfig, DownloadController downloadController, DownloadModel downloadModel) {
        TTDownloaderLogger tTDownloaderLogger = TTDownloaderLogger.INSTANCE;
        String str2 = TAG;
        tTDownloaderLogger.innerLogD(str2, "action", "执行action方法,使用了允许修改DownloadModel的接口");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("传入的数据为:");
        sb.append(ToolUtils.generateTLoggerReport(downloadModel, downloadController, downloadEventConfig));
        tTDownloaderLogger.innerLogD(str2, "action", StringBuilderCache.release(sb));
        String realDownloadUrl = getRealDownloadUrl(str);
        if (!TextUtils.isEmpty(realDownloadUrl) && downloadModel != null) {
            DownloadHandler downloadHandler = this.mUsingDownloadHandlerPool.get(realDownloadUrl);
            if (downloadHandler != null) {
                downloadHandler.setDownloadModel(downloadModel, 1);
            }
            action(realDownloadUrl, j, i, downloadEventConfig, downloadController);
        }
    }

    public void action(String str, long j, int i, DownloadEventConfig downloadEventConfig, DownloadController downloadController, OnItemClickListener onItemClickListener, IDownloadButtonClickListener iDownloadButtonClickListener, JSONObject jSONObject) {
        DownloadHandler downloadHandler;
        if ((downloadController instanceof AdDownloadController) && ((AdDownloadController) downloadController).isEnableDownloadHandlerTaskKey() && DownloadTaskKeyManager.getInstance().whetherTaskKey(str)) {
            TTDownloaderLogger tTDownloaderLogger = TTDownloaderLogger.INSTANCE;
            String str2 = TAG;
            tTDownloaderLogger.innerAlogD(str2, "action", "执行action方法且使用了taskkey");
            DownloadHandler downloadHandler2 = this.mUsingDownloadHandlerPool.get(str);
            if (downloadHandler2 != null) {
                DownloadModel downloadModel = ModelManager.getInstance().getDownloadModel(downloadHandler2.getDownloadAdId());
                if (TextUtils.equals(str, downloadHandler2.getDownloadTaskKey())) {
                    TLogger.v("action", ToolUtils.generateTLoggerReport(downloadModel, downloadController, downloadEventConfig));
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("使用taskkey,传入的数据为:");
                    sb.append(ToolUtils.generateTLoggerReport(downloadModel, downloadController, downloadEventConfig));
                    tTDownloaderLogger.innerLogD(str2, "action", StringBuilderCache.release(sb));
                    downloadHandler2.setModelId(j).setDownloadEventConfig(downloadEventConfig).setDownloadController(downloadController).setOnItemClickListener(onItemClickListener).setDownloadButtonClickListener(iDownloadButtonClickListener).handleDownload(i);
                    if (jSONObject != null && DownloadInsideHelper.isGameUnionLive(downloadModel)) {
                        tTDownloaderLogger.innerLogD(str2, "action", "联运场景，业务方设置了extra信息");
                        downloadHandler2.setDownloadExtra(jSONObject);
                        return;
                    }
                    return;
                }
                return;
            }
            tTDownloaderLogger.innerLogD(str2, "action", "你在使用了taskkey能力后,没有获取到对应的DownloadHandler,无法下载,可以查看文档:https://bytedance.larkoffice.com/docx/GJQYduiZcodulmxeWyacncYbndw,如果还有疑问找@wangzihan.72");
            return;
        }
        TTDownloaderLogger tTDownloaderLogger2 = TTDownloaderLogger.INSTANCE;
        String str3 = TAG;
        tTDownloaderLogger2.innerAlogD(str3, "action", "执行action方法且没有使用taskkey能力");
        String realDownloadUrl = getRealDownloadUrl(str);
        if (TextUtils.isEmpty(realDownloadUrl)) {
            return;
        }
        if (!TextUtils.isEmpty(DownloadTaskKeyManager.getInstance().getTaskKeyByUrl(realDownloadUrl))) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("当前的下载链接可以检索到相应的taskkey为");
            sb2.append(DownloadTaskKeyManager.getInstance().getTaskKeyByUrl(realDownloadUrl));
            tTDownloaderLogger2.innerLogD(str3, "action", StringBuilderCache.release(sb2));
            downloadHandler = this.mUsingDownloadHandlerPool.get(DownloadTaskKeyManager.getInstance().getTaskKeyByUrl(realDownloadUrl));
        } else if (!TextUtils.isEmpty(DownloadTaskKeyManager.getInstance().getDownloadTaskKey(realDownloadUrl))) {
            tTDownloaderLogger2.innerLogD(str3, "action", "用当前的下载链接,可以生成相应的预约下载场景的taskkey");
            downloadHandler = this.mUsingDownloadHandlerPool.get(DownloadTaskKeyManager.getInstance().getDownloadTaskKey(realDownloadUrl));
        } else {
            downloadHandler = this.mUsingDownloadHandlerPool.get(realDownloadUrl);
        }
        if (downloadHandler != null) {
            DownloadModel downloadModel2 = ModelManager.getInstance().getDownloadModel(downloadHandler.getDownloadAdId());
            TLogger.v("action", ToolUtils.generateTLoggerReport(downloadModel2, downloadController, downloadEventConfig));
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("传入的数据为:");
            sb3.append(ToolUtils.generateTLoggerReport(downloadModel2, downloadController, downloadEventConfig));
            tTDownloaderLogger2.innerLogD(str3, "action", StringBuilderCache.release(sb3));
            downloadHandler.setModelId(j).setDownloadEventConfig(downloadEventConfig).setDownloadController(downloadController).setOnItemClickListener(onItemClickListener).setDownloadButtonClickListener(iDownloadButtonClickListener).handleDownload(i);
            if (jSONObject != null && DownloadInsideHelper.isGameUnionLive(downloadModel2)) {
                tTDownloaderLogger2.innerLogD(str3, "action", "联运场景，业务方设置了extra信息");
                downloadHandler.setDownloadExtra(jSONObject);
            }
            IAdSDKSettingsProvider iAdSDKSettingsProvider = (IAdSDKSettingsProvider) DownloadAdRuntimeProvider.getInnerService(IAdSDKSettingsProvider.class);
            if (iAdSDKSettingsProvider == null || iAdSDKSettingsProvider.getTTDownloaderAdSettings().optInt("is_opt_hook", 0) != 1) {
                return;
            }
            AntiHijackUtils.tryHookAms();
            return;
        }
        tTDownloaderLogger2.innerLogD(str3, "action", "你在普通的场景下,没有获取到对应的DownloadHandler,无法下载,可以查看文档:https://bytedance.larkoffice.com/docx/GJQYduiZcodulmxeWyacncYbndw,如果还有疑问找@wangzihan.72");
    }
}
