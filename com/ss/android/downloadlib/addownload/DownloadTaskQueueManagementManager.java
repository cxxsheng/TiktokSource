package com.ss.android.downloadlib.addownload;

import android.content.SharedPreferences;
import android.os.SystemClock;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.im.core.exp.ImSdkSlowDbOpCostLimitSettings;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.JSONArrayProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.download.api.runtime.IAdSDKSettingsProvider;
import com.ss.android.downloadad.api.constant.AdBaseConstants;
import com.ss.android.downloadad.api.model.NativeDownloadModel;
import com.ss.android.downloadlib.AdDownloadCompletedEventHandlerImpl;
import com.ss.android.downloadlib.DownloadComponentManager;
import com.ss.android.downloadlib.addownload.model.ModelManager;
import com.ss.android.downloadlib.addownload.model.SharedPrefsManager;
import com.ss.android.downloadlib.event.AdEventHandler;
import com.ss.android.downloadlib.exception.TTDownloaderMonitor;
import com.ss.android.downloadlib.utils.TTDownloaderLogger;
import com.ss.android.downloadlib.utils.ToolUtils;
import com.ss.android.socialbase.downloader.constants.DownloadStatus;
import com.ss.android.socialbase.downloader.downloader.Downloader;
import com.ss.android.socialbase.downloader.model.DownloadInfo;
import com.ss.android.socialbase.downloader.setting.DownloadSetting;
import com.ss.android.socialbase.downloader.utils.DownloadUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.vivo.push.BuildConfig;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Stack;
import java.util.concurrent.ConcurrentLinkedDeque;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes35.dex */
public class DownloadTaskQueueManagementManager {
    public static volatile DownloadTaskQueueManagementManager sInstance;
    public static final CopyOnWriteArrayList<NativeDownloadModel> downloadingList = new CopyOnWriteArrayList<>();
    public static final ConcurrentLinkedDeque<NativeDownloadModel> waitingList = new ConcurrentLinkedDeque<>();
    public static final AtomicInteger manualTaskSize = new AtomicInteger(0);
    public static final AtomicInteger failedTaskSize = new AtomicInteger(0);
    public static final AtomicBoolean downloadTaskOptOpen = new AtomicBoolean(false);
    public static final String TAG = "DownloadTaskQueueManagementManager";

    public int compareTime(long j, long j2) {
        long j3 = j - j2;
        if (j3 < 0) {
            return 1;
        }
        return j3 > 0 ? -1 : 0;
    }

    public static int getDownloadingTaskNum() {
        return downloadingList.size();
    }

    public static int getFailedTaskSize() {
        return failedTaskSize.get();
    }

    public static int getManualTaskSize() {
        return manualTaskSize.get();
    }

    public static int getWaitingTaskNum() {
        return waitingList.size();
    }

    private void realClearDownloadTaskQueue() {
        getDownloadTaskQueueOptOpenFromSP(new IDownloadQueueOptOpenCallback() { // from class: com.ss.android.downloadlib.addownload.DownloadTaskQueueManagementManager.6
            @Override // com.ss.android.downloadlib.addownload.IDownloadQueueOptOpenCallback
            public void getResult() {
                AtomicBoolean atomicBoolean = DownloadTaskQueueManagementManager.downloadTaskOptOpen;
                if (atomicBoolean.get()) {
                    atomicBoolean.set(false);
                    DownloadTaskQueueManagementManager.waitingList.clear();
                    DownloadTaskQueueManagementManager.downloadingList.clear();
                    DownloadTaskQueueManagementManager.this.removeDownloadTaskQueueSP();
                    DownloadTaskQueueManagementManager.this.recordDownloadTaskQueueOptOpenSP();
                }
            }
        });
    }

    public void realInitDownloadTaskQueue() {
        getDownloadTaskQueueOptOpenFromSP(new IDownloadQueueOptOpenCallback() { // from class: com.ss.android.downloadlib.addownload.DownloadTaskQueueManagementManager.5
            @Override // com.ss.android.downloadlib.addownload.IDownloadQueueOptOpenCallback
            public void getResult() {
                AtomicBoolean atomicBoolean = DownloadTaskQueueManagementManager.downloadTaskOptOpen;
                if (!atomicBoolean.get()) {
                    atomicBoolean.set(true);
                    DownloadComponentManager.getInstance().submitScheduledTask(new Runnable() { // from class: com.ss.android.downloadlib.addownload.DownloadTaskQueueManagementManager.5.1
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public void run() throws JSONException {
                            DownloadTaskQueueManagementManager.this.doTaskQueueInit();
                        }
                    }, ImSdkSlowDbOpCostLimitSettings.DEFAULT);
                    DownloadTaskQueueManagementManager.this.recordDownloadTaskQueueOptOpenSP();
                } else if (atomicBoolean.get()) {
                    DownloadComponentManager.getInstance().submitScheduledTask(new Runnable() { // from class: com.ss.android.downloadlib.addownload.DownloadTaskQueueManagementManager.5.2
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public void run() {
                            SharedPreferences spByName = SharedPrefsManager.getSpByName("sp_opt_download_task_queue", 0);
                            if (spByName != null) {
                                try {
                                    JSONArray jSONArray = new JSONArray(spByName.getString("downloading_task_list", ""));
                                    for (int i = 0; i < jSONArray.length(); i++) {
                                        String string = JSONArrayProtectorUtils.getString(jSONArray, i);
                                        if (!TextUtils.isEmpty(string)) {
                                            DownloadTaskQueueManagementManager.downloadingList.add(ModelManager.getInstance().getNativeDownloadModel(Long.parseLong(string)));
                                        }
                                    }
                                    TTDownloaderLogger tTDownloaderLogger = TTDownloaderLogger.INSTANCE;
                                    String str = DownloadTaskQueueManagementManager.TAG;
                                    StringBuilder sb = StringBuilderCache.get();
                                    sb.append("downloading queue is: ");
                                    sb.append(DownloadTaskQueueManagementManager.this.generateDownloadingListString());
                                    tTDownloaderLogger.innerLogD(str, "realInitDownloadTaskQueue", StringBuilderCache.release(sb));
                                    JSONArray jSONArray2 = new JSONArray(spByName.getString("waiting_task_list", ""));
                                    for (int i2 = 0; i2 < jSONArray2.length(); i2++) {
                                        String string2 = JSONArrayProtectorUtils.getString(jSONArray2, i2);
                                        if (!TextUtils.isEmpty(string2)) {
                                            DownloadTaskQueueManagementManager.waitingList.add(ModelManager.getInstance().getNativeDownloadModel(Long.parseLong(string2)));
                                        }
                                    }
                                    TTDownloaderLogger tTDownloaderLogger2 = TTDownloaderLogger.INSTANCE;
                                    String str2 = DownloadTaskQueueManagementManager.TAG;
                                    StringBuilder sb2 = StringBuilderCache.get();
                                    sb2.append("waiting queue is: ");
                                    sb2.append(DownloadTaskQueueManagementManager.this.generateWaitingListString());
                                    tTDownloaderLogger2.innerLogD(str2, "realInitDownloadTaskQueue", StringBuilderCache.release(sb2));
                                } catch (Exception e) {
                                    CatcherTrace.reportThrowable(e, "c.s.a.dow1.add1.DownloadTaskQueueManagementManager$5$2", "ru", "java/lang/Exception", ProfileManager.VERSION);
                                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                                }
                            }
                        }
                    }, ImSdkSlowDbOpCostLimitSettings.DEFAULT);
                }
            }
        });
    }

    public void recordDownloadTaskQueueOptOpenSP() {
        DownloadComponentManager.getInstance().submitIOTask(new Runnable() { // from class: com.ss.android.downloadlib.addownload.DownloadTaskQueueManagementManager.3
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                SharedPreferences spByName = SharedPrefsManager.getSpByName("sp_opt_download_task_queue", 0);
                if (spByName != null) {
                    SharedPreferences.Editor editorEdit = spByName.edit();
                    editorEdit.putInt("download_task_queue_opt_open", DownloadTaskQueueManagementManager.downloadTaskOptOpen.get() ? 1 : 0);
                    editorEdit.apply();
                }
            }
        });
    }

    public void removeDownloadTaskQueueSP() {
        DownloadComponentManager.getInstance().submitIOTask(new Runnable() { // from class: com.ss.android.downloadlib.addownload.DownloadTaskQueueManagementManager.2
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                SharedPreferences spByName = SharedPrefsManager.getSpByName("sp_opt_download_task_queue", 0);
                if (spByName != null) {
                    SharedPreferences.Editor editorEdit = spByName.edit();
                    editorEdit.remove("downloading_task_list");
                    editorEdit.remove("waiting_task_list");
                    editorEdit.apply();
                }
            }
        });
    }

    public void tryRecoverDownloadTaskQueue() {
        DownloadComponentManager.getInstance().submitCustomScheduledTask(new ListenDownloadTaskInitRunnable(), 5000L);
    }

    public static DownloadTaskQueueManagementManager getInstance() {
        if (sInstance == null) {
            synchronized (AdDownloadCompletedEventHandlerImpl.class) {
                if (sInstance == null) {
                    sInstance = new DownloadTaskQueueManagementManager();
                }
            }
        }
        return sInstance;
    }

    private int getMaxConcurrentDownloadingTaskCount() {
        int iOptInt;
        IAdSDKSettingsProvider iAdSDKSettingsProvider = (IAdSDKSettingsProvider) DownloadAdRuntimeProvider.getInnerService(IAdSDKSettingsProvider.class);
        if (iAdSDKSettingsProvider != null && (iOptInt = iAdSDKSettingsProvider.getTTDownloaderAdSettings().optInt("max_concurrency_thread_count", 0)) != 0) {
            return iOptInt;
        }
        return AdBaseConstants.DEFAULT_CONCURRENT_COUNT;
    }

    public class ListenDownloadTaskInitRunnable implements Runnable {
        public CallbackRunnable _d_p;

        @Override // java.lang.Runnable
        public void run() {
            int i = 10;
            do {
                IAdSDKSettingsProvider iAdSDKSettingsProvider = (IAdSDKSettingsProvider) DownloadAdRuntimeProvider.getInnerService(IAdSDKSettingsProvider.class);
                if (iAdSDKSettingsProvider != null && iAdSDKSettingsProvider.getTTDownloaderAdSettings().optInt("enable_download_task_queue", 0) == 1) {
                    DownloadTaskQueueManagementManager.this.realInitDownloadTaskQueue();
                    return;
                }
                i--;
                if (i == 0) {
                    return;
                } else {
                    SystemClock.sleep(5000L);
                }
            } while (i > 0);
        }

        public ListenDownloadTaskInitRunnable() {
        }
    }

    private void recordDownloadTaskQueueSP() {
        JSONArray jSONArray = new JSONArray();
        Iterator<NativeDownloadModel> it = downloadingList.iterator();
        while (it.hasNext()) {
            NativeDownloadModel next = it.next();
            if (next != null) {
                jSONArray.put(next.getId());
            }
        }
        final String string = jSONArray.toString();
        JSONArray jSONArray2 = new JSONArray();
        Iterator<NativeDownloadModel> it2 = waitingList.iterator();
        while (it2.hasNext()) {
            NativeDownloadModel next2 = it2.next();
            if (next2 != null) {
                jSONArray2.put(next2.getId());
            }
        }
        final String string2 = jSONArray2.toString();
        DownloadComponentManager.getInstance().submitIOTask(new Runnable() { // from class: com.ss.android.downloadlib.addownload.DownloadTaskQueueManagementManager.1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                SharedPreferences spByName = SharedPrefsManager.getSpByName("sp_opt_download_task_queue", 0);
                if (spByName != null) {
                    SharedPreferences.Editor editorEdit = spByName.edit();
                    editorEdit.putString("downloading_task_list", string);
                    editorEdit.putString("waiting_task_list", string2);
                    editorEdit.apply();
                }
            }
        });
    }

    public String generateDownloadingListString() {
        StringBuilder sb = new StringBuilder();
        CopyOnWriteArrayList<NativeDownloadModel> copyOnWriteArrayList = downloadingList;
        if (!copyOnWriteArrayList.isEmpty()) {
            Iterator<NativeDownloadModel> it = copyOnWriteArrayList.iterator();
            while (it.hasNext()) {
                NativeDownloadModel next = it.next();
                if (next != null) {
                    sb.append(next.getPackageName());
                    sb.append("---");
                    sb.append(DownloadInsideHelper.getGameNameFromExtra(next.getExtra()));
                    sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
                }
            }
            if (sb.length() > 0) {
                return sb.substring(0, sb.length() - 1);
            }
        }
        return null;
    }

    public String generateWaitingListString() {
        StringBuilder sb = new StringBuilder();
        ConcurrentLinkedDeque<NativeDownloadModel> concurrentLinkedDeque = waitingList;
        if (!concurrentLinkedDeque.isEmpty()) {
            Iterator<NativeDownloadModel> it = concurrentLinkedDeque.iterator();
            while (it.hasNext()) {
                NativeDownloadModel next = it.next();
                if (next != null) {
                    sb.append(next.getPackageName());
                    sb.append("---");
                    sb.append(DownloadInsideHelper.getGameNameFromExtra(next.getExtra()));
                    sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
                }
            }
            return sb.substring(0, sb.length() - 1);
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void doTaskQueueInit() throws JSONException {
        int maxConcurrentDownloadingTaskCount = getMaxConcurrentDownloadingTaskCount();
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        for (NativeDownloadModel nativeDownloadModel : ModelManager.getInstance().getAllNativeModels().values()) {
            if (nativeDownloadModel != null && DownloadInsideHelper.isGameUnionLive(nativeDownloadModel.getModel()) && nativeDownloadModel.getDownloadStartDate() > 0) {
                DownloadInfo downloadInfo = Downloader.getInstance(GlobalInfo.getContext()).getDownloadInfo(nativeDownloadModel.getDownloadId());
                if (DownloadStatus.isDownloading(downloadInfo.getStatus())) {
                    arrayList.add(nativeDownloadModel);
                } else if (-2 != downloadInfo.getStatus() && -5 != downloadInfo.getStatus()) {
                    if (DownloadStatus.isFailedStatus(downloadInfo.getStatus()) || (DownloadUtils.isDownloadSuccessAndFileNotExist(downloadInfo.getStatus(), downloadInfo.getSavePath(), downloadInfo.getName()) && !ToolUtils.isInstalledApp(nativeDownloadModel))) {
                        int iIncrementAndGet = failedTaskSize.incrementAndGet();
                        TTDownloaderLogger tTDownloaderLogger = TTDownloaderLogger.INSTANCE;
                        String str = TAG;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("add failed task and failedTaskSize: ");
                        sb.append(iIncrementAndGet);
                        tTDownloaderLogger.innerLogD(str, "doTaskQueueInit", StringBuilderCache.release(sb));
                        arrayList3.add(nativeDownloadModel);
                    }
                } else {
                    int iIncrementAndGet2 = manualTaskSize.incrementAndGet();
                    TTDownloaderLogger tTDownloaderLogger2 = TTDownloaderLogger.INSTANCE;
                    String str2 = TAG;
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("add manual pause task and manualTaskSize: ");
                    sb2.append(iIncrementAndGet2);
                    tTDownloaderLogger2.innerLogD(str2, "doTaskQueueInit", StringBuilderCache.release(sb2));
                    arrayList2.add(nativeDownloadModel);
                }
            }
        }
        sortByDate(arrayList, 1);
        sortByDate(arrayList3, 1);
        sortByDate(arrayList2, 4);
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            NativeDownloadModel nativeDownloadModel2 = (NativeDownloadModel) it.next();
            if (nativeDownloadModel2 != null) {
                CopyOnWriteArrayList<NativeDownloadModel> copyOnWriteArrayList = downloadingList;
                if (copyOnWriteArrayList.size() < maxConcurrentDownloadingTaskCount) {
                    copyOnWriteArrayList.add(nativeDownloadModel2);
                } else {
                    waitingList.addFirst(nativeDownloadModel2);
                    TTDownloaderLogger tTDownloaderLogger3 = TTDownloaderLogger.INSTANCE;
                    String str3 = TAG;
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("in init stage and do call back package is:");
                    sb3.append(nativeDownloadModel2.getPackageName());
                    tTDownloaderLogger3.innerLogD(str3, "doTaskQueueInit", StringBuilderCache.release(sb3));
                    GlobalInfo.getDownloadTaskQueueHandleFactory().handleDownloadTask(DownloadTaskKeyManager.getInstance().parseTaskKeyObject(nativeDownloadModel2.getTaskKeyObject(), 11), getExtJsonObject(nativeDownloadModel2));
                }
            }
        }
        Iterator it2 = arrayList3.iterator();
        while (it2.hasNext()) {
            Object next = it2.next();
            if (next != null) {
                waitingList.addLast(next);
            }
        }
        TTDownloaderLogger tTDownloaderLogger4 = TTDownloaderLogger.INSTANCE;
        String str4 = TAG;
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append("recover from close to open downloading list is: ");
        sb4.append(generateDownloadingListString());
        tTDownloaderLogger4.innerLogD(str4, "doTaskQueueInit", StringBuilderCache.release(sb4));
        Iterator it3 = arrayList2.iterator();
        while (it3.hasNext()) {
            Object next2 = it3.next();
            if (next2 != null) {
                waitingList.addLast(next2);
            }
        }
        TTDownloaderLogger tTDownloaderLogger5 = TTDownloaderLogger.INSTANCE;
        String str5 = TAG;
        StringBuilder sb5 = StringBuilderCache.get();
        sb5.append("recover from close to open waiting list is: ");
        sb5.append(generateWaitingListString());
        tTDownloaderLogger5.innerLogD(str5, "doTaskQueueInit", StringBuilderCache.release(sb5));
        recordDownloadTaskQueueSP();
    }

    private void getDownloadTaskQueueOptOpenFromSP(final IDownloadQueueOptOpenCallback iDownloadQueueOptOpenCallback) {
        DownloadComponentManager.getInstance().submitIOTask(new Runnable() { // from class: com.ss.android.downloadlib.addownload.DownloadTaskQueueManagementManager.4
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                boolean z = false;
                SharedPreferences spByName = SharedPrefsManager.getSpByName("sp_opt_download_task_queue", 0);
                if (spByName != null) {
                    AtomicBoolean atomicBoolean = DownloadTaskQueueManagementManager.downloadTaskOptOpen;
                    if (spByName.getInt("download_task_queue_opt_open", 0) == 1) {
                        z = true;
                    }
                    atomicBoolean.set(z);
                    TTDownloaderLogger tTDownloaderLogger = TTDownloaderLogger.INSTANCE;
                    String str = DownloadTaskQueueManagementManager.TAG;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("-------------real get Download Task Queue open-----------");
                    sb.append(atomicBoolean.get());
                    tTDownloaderLogger.innerLogD(str, "getDownloadTaskQueueOptOpenFromSP", StringBuilderCache.release(sb));
                    iDownloadQueueOptOpenCallback.getResult();
                }
            }
        });
    }

    private int getMaxConcurrentDownloadingTaskCount(int i) {
        int iOptInt = DownloadSetting.obtain(i).optInt("max_concurrency_thread_count", 0);
        if (iOptInt == 0) {
            return AdBaseConstants.DEFAULT_CONCURRENT_COUNT;
        }
        return iOptInt;
    }

    private JSONObject getExtJsonObject(NativeDownloadModel nativeDownloadModel) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.putOpt("download_url", nativeDownloadModel.getDownloadUrl());
            jSONObject.putOpt(Constants.PACKAGE_NAME, nativeDownloadModel.getPackageName());
            jSONObject.putOpt("game_id", DownloadInsideHelper.getGameIdFromExtra(nativeDownloadModel.getExtra()));
            jSONObject.putOpt("nativeDownloadModel", nativeDownloadModel.toJson());
            return jSONObject;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.dow1.add1.DownloadTaskQueueManagementManager", "getExtJsonObject", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return jSONObject;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void addFailedInWaitingList(NativeDownloadModel nativeDownloadModel) {
        Stack stack = new Stack();
        while (manualTaskSize.get() > 0) {
            ConcurrentLinkedDeque<NativeDownloadModel> concurrentLinkedDeque = waitingList;
            if (concurrentLinkedDeque.size() <= 0) {
                break;
            } else {
                stack.push(concurrentLinkedDeque.removeLast());
            }
        }
        waitingList.addLast(nativeDownloadModel);
        if (stack.size() > 0) {
            Iterator it = stack.iterator();
            while (it.hasNext()) {
                it.next();
                waitingList.addLast(stack.pop());
            }
        }
        int iIncrementAndGet = failedTaskSize.incrementAndGet();
        TTDownloaderLogger tTDownloaderLogger = TTDownloaderLogger.INSTANCE;
        String str = TAG;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("add failed task and failedTaskSize: ");
        sb.append(iIncrementAndGet);
        tTDownloaderLogger.innerLogD(str, "addFailedInWaitingList", StringBuilderCache.release(sb));
        stack.clear();
    }

    /* JADX WARN: Can't wrap try/catch for region: R(12:0|2|(2:4|(2:6|(1:30)(9:10|(1:14)|15|16|55|(2:34|(2:36|41))(3:37|(1:39)|40)|42|45|46))(1:57))(2:19|(3:21|(1:23)(2:25|(1:29))|24)(4:47|53|48|49))|31|(1:58)|16|55|(0)(0)|42|45|46|(1:(0))) */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x01a9, code lost:
    
        r2 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x01aa, code lost:
    
        com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r2, "c.s.a.dow1.add1.DownloadTaskQueueManagementManager", "handleDownloadCancel", "java/lang/Exception", com.bytedance.common.profilesdk.ProfileManager.VERSION);
        com.ss.android.downloadlib.exception.TTDownloaderMonitor.inst().monitorException(r2, "send task queue click cancel event error");
     */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0118 A[Catch: Exception -> 0x01a9, TRY_ENTER, TryCatch #1 {Exception -> 0x01a9, blocks: (B:37:0x0120, B:40:0x012e, B:42:0x013f, B:34:0x0118, B:41:0x0136), top: B:55:0x00af }] */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0120 A[Catch: Exception -> 0x01a9, TryCatch #1 {Exception -> 0x01a9, blocks: (B:37:0x0120, B:40:0x012e, B:42:0x013f, B:34:0x0118, B:41:0x0136), top: B:55:0x00af }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void handleDownloadCancel(com.ss.android.downloadad.api.model.NativeDownloadModel r15) {
        /*
            Method dump skipped, instructions count: 494
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.downloadlib.addownload.DownloadTaskQueueManagementManager.handleDownloadCancel(com.ss.android.downloadad.api.model.NativeDownloadModel):void");
    }

    public void handleDownloadContinue(NativeDownloadModel nativeDownloadModel) throws JSONException {
        NativeDownloadModel nativeDownloadModelRemove;
        String packageName;
        TTDownloaderLogger tTDownloaderLogger = TTDownloaderLogger.INSTANCE;
        String str = TAG;
        tTDownloaderLogger.innerLogD(str, "handleDownloadContinue", "handleClickContinue");
        sendDownloadTaskQueueUserEvent(103, null, "bdal_download_task_before_replace", nativeDownloadModel);
        boolean z = false;
        if (getRemovedModelFromDownloadingList(nativeDownloadModel.getId(), false) != null) {
            return;
        }
        int maxConcurrentDownloadingTaskCount = getMaxConcurrentDownloadingTaskCount(nativeDownloadModel.getDownloadId());
        StringBuilder sb = StringBuilderCache.get();
        sb.append("current max concurrent size is: ");
        sb.append(maxConcurrentDownloadingTaskCount);
        tTDownloaderLogger.innerLogD(str, "handleDownloadContinue", StringBuilderCache.release(sb));
        NativeDownloadModel removedModelFromWaitingList = getRemovedModelFromWaitingList(nativeDownloadModel.getId(), true);
        if (removedModelFromWaitingList == null) {
            tTDownloaderLogger.innerLogD(str, "handleDownloadContinue", "get removed task model from waiting list error");
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.putOpt("download_task_fail_code", 501);
                jSONObject.putOpt("download_task_fail_info", "get removed task model from waiting list error");
                sendDownloadTaskQueueUserEvent(103, jSONObject, "bdal_download_task_handle_failed", nativeDownloadModel);
                return;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.dow1.add1.DownloadTaskQueueManagementManager", "handleDownloadContinue", "java/lang/Exception", ProfileManager.VERSION);
                TTDownloaderMonitor.inst().monitorException(e, "send task queue click continue fail event error");
                return;
            }
        }
        removedModelFromWaitingList.setIsActionManually(1);
        CopyOnWriteArrayList<NativeDownloadModel> copyOnWriteArrayList = downloadingList;
        if (copyOnWriteArrayList.size() >= maxConcurrentDownloadingTaskCount) {
            nativeDownloadModelRemove = copyOnWriteArrayList.remove(0);
            JSONObject extJsonObject = getExtJsonObject(nativeDownloadModelRemove);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("do call back package is:");
            sb2.append(nativeDownloadModelRemove.getPackageName());
            tTDownloaderLogger.innerLogD(str, "handleDownloadContinue", StringBuilderCache.release(sb2));
            GlobalInfo.getDownloadTaskQueueHandleFactory().handleDownloadTask(DownloadTaskKeyManager.getInstance().parseTaskKeyObject(nativeDownloadModelRemove.getTaskKeyObject(), 11), extJsonObject);
            waitingList.addFirst(nativeDownloadModelRemove);
            z = true;
        } else {
            AtomicInteger atomicInteger = failedTaskSize;
            if (atomicInteger.get() > 0 && atomicInteger.get() + manualTaskSize.get() == waitingList.size() + 1) {
                int iDecrementAndGet = atomicInteger.decrementAndGet();
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("remove failed task and failedTaskSize: ");
                sb3.append(iDecrementAndGet);
                tTDownloaderLogger.innerLogD(str, "handleDownloadContinue", StringBuilderCache.release(sb3));
            } else {
                int iDecrementAndGet2 = manualTaskSize.decrementAndGet();
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append("remove manual paused task and manualTaskSize: ");
                sb4.append(iDecrementAndGet2);
                tTDownloaderLogger.innerLogD(str, "handleDownloadContinue", StringBuilderCache.release(sb4));
            }
            nativeDownloadModelRemove = null;
        }
        copyOnWriteArrayList.add(removedModelFromWaitingList);
        recordDownloadTaskQueueSP();
        JSONObject jSONObject2 = new JSONObject();
        if (z) {
            try {
                packageName = nativeDownloadModelRemove.getPackageName();
            } catch (Exception e2) {
                CatcherTrace.reportThrowable(e2, "c.s.a.dow1.add1.DownloadTaskQueueManagementManager", "handleDownloadContinue", "java/lang/Exception", ProfileManager.VERSION);
                TTDownloaderMonitor.inst().monitorException(e2, "send task queue click continue event error");
            }
        } else {
            packageName = null;
        }
        jSONObject2.putOpt("added_waiting_task", packageName);
        jSONObject2.putOpt("added_downloading_task", nativeDownloadModel.getPackageName());
        StringBuilder sb5 = StringBuilderCache.get();
        sb5.append("-----------handle click continue downloading list is: ");
        sb5.append(generateDownloadingListString());
        tTDownloaderLogger.innerLogD(str, "handleDownloadContinue", StringBuilderCache.release(sb5));
        StringBuilder sb6 = StringBuilderCache.get();
        sb6.append("-----------handle click continue waiting list is: ");
        sb6.append(generateWaitingListString());
        tTDownloaderLogger.innerLogD(str, "handleDownloadContinue", StringBuilderCache.release(sb6));
        StringBuilder sb7 = StringBuilderCache.get();
        sb7.append("-----------handle click continue manual paused task size is: ");
        sb7.append(manualTaskSize.get());
        tTDownloaderLogger.innerLogD(str, "handleDownloadContinue", StringBuilderCache.release(sb7));
        StringBuilder sb8 = StringBuilderCache.get();
        sb8.append("-----------handle click continue failed task size is: ");
        sb8.append(failedTaskSize.get());
        tTDownloaderLogger.innerLogD(str, "handleDownloadContinue", StringBuilderCache.release(sb8));
        sendDownloadTaskQueueUserEvent(103, jSONObject2, "bdal_download_task_after_replaced", nativeDownloadModel);
    }

    public void handleDownloadFailed(NativeDownloadModel nativeDownloadModel) throws JSONException {
        NativeDownloadModel nativeDownloadModelPeekFirst;
        boolean z;
        boolean z2;
        TTDownloaderLogger tTDownloaderLogger = TTDownloaderLogger.INSTANCE;
        String str = TAG;
        tTDownloaderLogger.innerLogD(str, "handleDownloadFailed", "handleDownloadFailed");
        NativeDownloadModel nativeDownloadModel2 = null;
        sendDownloadTaskQueueUserEvent(106, null, "bdal_download_task_before_replace", nativeDownloadModel);
        int i = 1;
        char c = 0;
        if (!DownloadUtils.isNetworkConnected(GlobalInfo.getContext())) {
            tTDownloaderLogger.innerLogD(str, "handleDownloadFailed", "all network is failed");
            while (true) {
                CopyOnWriteArrayList<NativeDownloadModel> copyOnWriteArrayList = downloadingList;
                if (copyOnWriteArrayList.size() <= 0) {
                    break;
                }
                NativeDownloadModel nativeDownloadModel3 = copyOnWriteArrayList.get(0);
                copyOnWriteArrayList.remove(0);
                if (nativeDownloadModel3 != null) {
                    waitingList.add(nativeDownloadModel3);
                }
            }
            nativeDownloadModelPeekFirst = null;
            z = false;
            z2 = false;
        } else {
            NativeDownloadModel removedModelFromDownloadingList = getRemovedModelFromDownloadingList(nativeDownloadModel.getId(), true);
            if (removedModelFromDownloadingList != null) {
                ConcurrentLinkedDeque<NativeDownloadModel> concurrentLinkedDeque = waitingList;
                if (!concurrentLinkedDeque.isEmpty()) {
                    nativeDownloadModelPeekFirst = concurrentLinkedDeque.peekFirst();
                    if (nativeDownloadModelPeekFirst != null && nativeDownloadModelPeekFirst.getActionManually() != 1) {
                        AtomicInteger atomicInteger = failedTaskSize;
                        if (atomicInteger.get() > 0 && manualTaskSize.get() + atomicInteger.get() == concurrentLinkedDeque.size()) {
                            int iDecrementAndGet = atomicInteger.decrementAndGet();
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("remove failed task and failedTaskSize: ");
                            sb.append(iDecrementAndGet);
                            tTDownloaderLogger.innerLogD(str, "handleDownloadFailed", StringBuilderCache.release(sb));
                        }
                        downloadingList.add(concurrentLinkedDeque.removeFirst());
                        addFailedInWaitingList(removedModelFromDownloadingList);
                        JSONObject extJsonObject = getExtJsonObject(nativeDownloadModelPeekFirst);
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("--------------do call back package is :");
                        sb2.append(nativeDownloadModelPeekFirst.getPackageName());
                        tTDownloaderLogger.innerLogD(str, "handleDownloadFailed", StringBuilderCache.release(sb2));
                        GlobalInfo.getDownloadTaskQueueHandleFactory().handleDownloadTask(DownloadTaskKeyManager.getInstance().parseTaskKeyObject(nativeDownloadModelPeekFirst.getTaskKeyObject(), 11), extJsonObject);
                        recordDownloadTaskQueueSP();
                        z = true;
                        c = 1;
                        nativeDownloadModel2 = removedModelFromDownloadingList;
                        z2 = true;
                    } else {
                        z = true;
                        c = 1;
                    }
                } else {
                    nativeDownloadModelPeekFirst = null;
                    z = true;
                }
            } else {
                removedModelFromDownloadingList = getRemovedModelFromWaitingList(nativeDownloadModel.getId(), true);
                if (removedModelFromDownloadingList != null) {
                    if (removedModelFromDownloadingList.getActionManually() != 1) {
                        addFailedInWaitingList(removedModelFromDownloadingList);
                        recordDownloadTaskQueueSP();
                    }
                    nativeDownloadModelPeekFirst = null;
                    c = 2;
                    z = true;
                } else {
                    tTDownloaderLogger.innerLogD(str, "handleDownloadFailed", "get download failed task model error");
                    try {
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.putOpt("download_task_fail_code", Integer.valueOf(BuildConfig.VERSION_CODE));
                        jSONObject.putOpt("download_task_fail_info", "get download failed task model error");
                        sendDownloadTaskQueueUserEvent(106, jSONObject, "bdal_download_task_handle_failed", nativeDownloadModel);
                        return;
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.dow1.add1.DownloadTaskQueueManagementManager", "handleDownloadFailed", "java/lang/Exception", ProfileManager.VERSION);
                        TTDownloaderMonitor.inst().monitorException(e, "send task queue download fail event error");
                        return;
                    }
                }
            }
            nativeDownloadModel2 = removedModelFromDownloadingList;
            z2 = false;
        }
        JSONObject jSONObject2 = new JSONObject();
        try {
            if (c == 1) {
                jSONObject2.putOpt("failed_task_source", "downloading_queue");
                if (z2) {
                    jSONObject2.putOpt("added_waiting_task", nativeDownloadModelPeekFirst.getPackageName());
                }
            } else if (c == 2) {
                jSONObject2.putOpt("failed_task_source", "waiting_queue");
                if (nativeDownloadModel2.getActionManually() == 0) {
                    i = 0;
                }
                jSONObject2.putOpt("remove_manual_paused_task", Integer.valueOf(i));
            } else if (!z) {
                jSONObject2.putOpt("network_available", 0);
            }
            TTDownloaderLogger tTDownloaderLogger2 = TTDownloaderLogger.INSTANCE;
            String str2 = TAG;
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("-----------handle download failed downloading list is: ");
            sb3.append(generateDownloadingListString());
            tTDownloaderLogger2.innerLogD(str2, "handleDownloadFailed", StringBuilderCache.release(sb3));
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("-----------handle download failed waiting list is: ");
            sb4.append(generateWaitingListString());
            tTDownloaderLogger2.innerLogD(str2, "handleDownloadFailed", StringBuilderCache.release(sb4));
            StringBuilder sb5 = StringBuilderCache.get();
            sb5.append("-----------handle download failed manual paused task size is: ");
            sb5.append(manualTaskSize.get());
            tTDownloaderLogger2.innerLogD(str2, "handleDownloadFailed", StringBuilderCache.release(sb5));
            StringBuilder sb6 = StringBuilderCache.get();
            sb6.append("-----------handle download failed failed task size is: ");
            sb6.append(failedTaskSize.get());
            tTDownloaderLogger2.innerLogD(str2, "handleDownloadFailed", StringBuilderCache.release(sb6));
        } catch (Exception e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.dow1.add1.DownloadTaskQueueManagementManager", "handleDownloadFailed", "java/lang/Exception", ProfileManager.VERSION);
            TTDownloaderMonitor.inst().monitorException(e2, "send task queue download failed event error");
        }
        sendDownloadTaskQueueUserEvent(106, jSONObject2, "bdal_download_task_after_replaced", nativeDownloadModel);
    }

    public void handleDownloadFinish(NativeDownloadModel nativeDownloadModel) throws JSONException {
        boolean z;
        NativeDownloadModel nativeDownloadModelRemoveFirst;
        String packageName;
        TTDownloaderLogger tTDownloaderLogger = TTDownloaderLogger.INSTANCE;
        String str = TAG;
        tTDownloaderLogger.innerLogD(str, "handleDownloadFinish", "handleDownloadFinish");
        sendDownloadTaskQueueUserEvent(104, null, "bdal_download_task_before_replace", nativeDownloadModel);
        NativeDownloadModel removedModelFromDownloadingList = getRemovedModelFromDownloadingList(nativeDownloadModel.getId(), true);
        if (removedModelFromDownloadingList == null) {
            tTDownloaderLogger.innerLogD(str, "handleDownloadFinish", "get removed task model from downloading list error");
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.putOpt("download_task_fail_code", 502);
                jSONObject.putOpt("download_task_fail_info", "get removed task model from downloading list error");
                sendDownloadTaskQueueUserEvent(104, jSONObject, "bdal_download_task_handle_failed", nativeDownloadModel);
                return;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.dow1.add1.DownloadTaskQueueManagementManager", "hdowfin1", "java/lang/Exception", ProfileManager.VERSION);
                TTDownloaderMonitor.inst().monitorException(e, "send task queue download finish fail event error");
                return;
            }
        }
        ConcurrentLinkedDeque<NativeDownloadModel> concurrentLinkedDeque = waitingList;
        if (!concurrentLinkedDeque.isEmpty() && concurrentLinkedDeque.peekFirst() != null && concurrentLinkedDeque.peekFirst().getActionManually() != 1) {
            AtomicInteger atomicInteger = failedTaskSize;
            if (atomicInteger.get() > 0 && atomicInteger.get() + manualTaskSize.get() == concurrentLinkedDeque.size()) {
                int iDecrementAndGet = atomicInteger.decrementAndGet();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("remove failed task and failedTaskSize: ");
                sb.append(iDecrementAndGet);
                tTDownloaderLogger.innerLogD(str, "handleDownloadFinish", StringBuilderCache.release(sb));
            }
            nativeDownloadModelRemoveFirst = concurrentLinkedDeque.removeFirst();
            downloadingList.add(nativeDownloadModelRemoveFirst);
            JSONObject extJsonObject = getExtJsonObject(nativeDownloadModelRemoveFirst);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("do call back package is :");
            sb2.append(nativeDownloadModelRemoveFirst.getPackageName());
            tTDownloaderLogger.innerLogD(str, "handleDownloadFinish", StringBuilderCache.release(sb2));
            GlobalInfo.getDownloadTaskQueueHandleFactory().handleDownloadTask(DownloadTaskKeyManager.getInstance().parseTaskKeyObject(nativeDownloadModelRemoveFirst.getTaskKeyObject(), 11), extJsonObject);
            z = true;
        } else {
            z = false;
            nativeDownloadModelRemoveFirst = null;
        }
        recordDownloadTaskQueueSP();
        JSONObject jSONObject2 = new JSONObject();
        if (z) {
            try {
                packageName = nativeDownloadModelRemoveFirst.getPackageName();
            } catch (Exception e2) {
                CatcherTrace.reportThrowable(e2, "c.s.a.dow1.add1.DownloadTaskQueueManagementManager", "hdowfin1", "java/lang/Exception", ProfileManager.VERSION);
                TTDownloaderMonitor.inst().monitorException(e2, "send task queue download finish event error");
            }
        } else {
            packageName = null;
        }
        jSONObject2.putOpt("added_downloading_task", packageName);
        jSONObject2.putOpt("removed_task", removedModelFromDownloadingList.getPackageName());
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("-----------handle download finish downloading list is: ");
        sb3.append(generateDownloadingListString());
        tTDownloaderLogger.innerLogD(str, "handleDownloadFinish", StringBuilderCache.release(sb3));
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append("-----------handle download finish waiting list is: ");
        sb4.append(generateWaitingListString());
        tTDownloaderLogger.innerLogD(str, "handleDownloadFinish", StringBuilderCache.release(sb4));
        StringBuilder sb5 = StringBuilderCache.get();
        sb5.append("-----------handle download finish manual paused task size is: ");
        sb5.append(manualTaskSize.get());
        tTDownloaderLogger.innerLogD(str, "handleDownloadFinish", StringBuilderCache.release(sb5));
        StringBuilder sb6 = StringBuilderCache.get();
        sb6.append("-----------handle download finish failed task size is: ");
        sb6.append(failedTaskSize.get());
        tTDownloaderLogger.innerLogD(str, "handleDownloadFinish", StringBuilderCache.release(sb6));
        sendDownloadTaskQueueUserEvent(104, jSONObject2, "bdal_download_task_after_replaced", nativeDownloadModel);
    }

    public void handleDownloadPause(NativeDownloadModel nativeDownloadModel) {
        String packageName;
        TTDownloaderLogger tTDownloaderLogger = TTDownloaderLogger.INSTANCE;
        String str = TAG;
        tTDownloaderLogger.innerLogD(str, "handleDownloadPause", "handleClickPause");
        sendDownloadTaskQueueUserEvent(102, null, "bdal_download_task_before_replace", nativeDownloadModel);
        NativeDownloadModel removedModelFromDownloadingList = getRemovedModelFromDownloadingList(nativeDownloadModel.getId(), true);
        if (removedModelFromDownloadingList != null) {
            removedModelFromDownloadingList.setIsActionManually(1);
            ConcurrentLinkedDeque<NativeDownloadModel> concurrentLinkedDeque = waitingList;
            concurrentLinkedDeque.addLast(removedModelFromDownloadingList);
            AtomicInteger atomicInteger = manualTaskSize;
            int iIncrementAndGet = atomicInteger.incrementAndGet();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("add manual paused task and manualTaskSize: ");
            sb.append(iIncrementAndGet);
            tTDownloaderLogger.innerLogD(str, "handleDownloadPause", StringBuilderCache.release(sb));
            NativeDownloadModel nativeDownloadModelPeekFirst = concurrentLinkedDeque.peekFirst();
            if (nativeDownloadModelPeekFirst != null) {
                AtomicInteger atomicInteger2 = failedTaskSize;
                if (atomicInteger2.get() > 0 && atomicInteger2.get() + atomicInteger.get() == concurrentLinkedDeque.size() + 1) {
                    int iDecrementAndGet = atomicInteger2.decrementAndGet();
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("remove failed task and failedTaskSize: ");
                    sb2.append(iDecrementAndGet);
                    tTDownloaderLogger.innerLogD(str, "handleDownloadPause", StringBuilderCache.release(sb2));
                }
                if (nativeDownloadModelPeekFirst.getActionManually() != 1) {
                    concurrentLinkedDeque.removeFirst();
                    downloadingList.add(nativeDownloadModelPeekFirst);
                    JSONObject extJsonObject = getExtJsonObject(nativeDownloadModelPeekFirst);
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("do call back package is:");
                    sb3.append(nativeDownloadModelPeekFirst.getPackageName());
                    tTDownloaderLogger.innerLogD(str, "handleDownloadPause", StringBuilderCache.release(sb3));
                    GlobalInfo.getDownloadTaskQueueHandleFactory().handleDownloadTask(DownloadTaskKeyManager.getInstance().parseTaskKeyObject(nativeDownloadModelPeekFirst.getTaskKeyObject(), 11), extJsonObject);
                } else {
                    tTDownloaderLogger.innerLogD(str, "handleDownloadPause", "the first task in waiting list is manual paused");
                }
            } else {
                tTDownloaderLogger.innerLogD(str, "handleDownloadPause", "Get model from waiting list error");
            }
            recordDownloadTaskQueueSP();
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.putOpt("added_waiting_task", nativeDownloadModel.getPackageName());
                if (nativeDownloadModelPeekFirst != null) {
                    if (nativeDownloadModelPeekFirst.getActionManually() != 1) {
                        packageName = null;
                    } else {
                        packageName = nativeDownloadModelPeekFirst.getPackageName();
                    }
                    jSONObject.putOpt("added_downloading_task", packageName);
                } else {
                    jSONObject.putOpt("added_downloading_task", 0);
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.dow1.add1.DownloadTaskQueueManagementManager", "handleDownloadPause", "java/lang/Exception", ProfileManager.VERSION);
                TTDownloaderMonitor.inst().monitorException(e, "send task queue click pause event error");
            }
            TTDownloaderLogger tTDownloaderLogger2 = TTDownloaderLogger.INSTANCE;
            String str2 = TAG;
            tTDownloaderLogger2.innerLogD(str2, "handleDownloadPause", "-----------handle click pause downloading list is: " + generateDownloadingListString());
            tTDownloaderLogger2.innerLogD(str2, "handleDownloadPause", "-----------handle click pause waiting list is: " + generateWaitingListString());
            tTDownloaderLogger2.innerLogD(str2, "handleDownloadPause", "-----------handle click pause manual paused task size is: " + manualTaskSize.get());
            tTDownloaderLogger2.innerLogD(str2, "handleDownloadPause", "-----------handle click pause failed task size is: " + failedTaskSize.get());
            sendDownloadTaskQueueUserEvent(102, jSONObject, "bdal_download_task_after_replaced", nativeDownloadModel);
            return;
        }
        tTDownloaderLogger.innerLogD(str, "handleDownloadPause", "get removed task model from downloading list error");
        try {
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.putOpt("download_task_fail_code", 502);
            jSONObject2.putOpt("download_task_fail_info", "get removed task model from downloading list error");
            sendDownloadTaskQueueUserEvent(102, jSONObject2, "bdal_download_task_handle_failed", nativeDownloadModel);
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("-----------handle click pause downloading list is: ");
            sb4.append(generateDownloadingListString());
            tTDownloaderLogger.innerLogD(str, "handleDownloadPause", StringBuilderCache.release(sb4));
            StringBuilder sb5 = StringBuilderCache.get();
            sb5.append("-----------handle click pause waiting list is: ");
            sb5.append(generateWaitingListString());
            tTDownloaderLogger.innerLogD(str, "handleDownloadPause", StringBuilderCache.release(sb5));
            StringBuilder sb6 = StringBuilderCache.get();
            sb6.append("-----------handle click pause manual paused task size is: ");
            sb6.append(manualTaskSize.get());
            tTDownloaderLogger.innerLogD(str, "handleDownloadPause", StringBuilderCache.release(sb6));
            StringBuilder sb7 = StringBuilderCache.get();
            sb7.append("-----------handle click pause failed task size is: ");
            sb7.append(failedTaskSize.get());
            tTDownloaderLogger.innerLogD(str, "handleDownloadPause", StringBuilderCache.release(sb7));
        } catch (Exception e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.dow1.add1.DownloadTaskQueueManagementManager", "handleDownloadPause", "java/lang/Exception", ProfileManager.VERSION);
            TTDownloaderMonitor.inst().monitorException(e2, "send task queue click pause fail event error");
        }
    }

    public void handleDownloadStart(NativeDownloadModel nativeDownloadModel) {
        NativeDownloadModel nativeDownloadModelRemove;
        TTDownloaderLogger tTDownloaderLogger = TTDownloaderLogger.INSTANCE;
        String str = TAG;
        tTDownloaderLogger.innerLogD(str, "handleDownloadStart", "handleClickStart");
        int maxConcurrentDownloadingTaskCount = getMaxConcurrentDownloadingTaskCount(nativeDownloadModel.getDownloadId());
        sendDownloadTaskQueueUserEvent(101, null, "bdal_download_task_before_replace", nativeDownloadModel);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("current max concurrent size is: ");
        sb.append(maxConcurrentDownloadingTaskCount);
        tTDownloaderLogger.innerLogD(str, "handleDownloadStart", StringBuilderCache.release(sb));
        CopyOnWriteArrayList<NativeDownloadModel> copyOnWriteArrayList = downloadingList;
        if (copyOnWriteArrayList.size() >= maxConcurrentDownloadingTaskCount && maxConcurrentDownloadingTaskCount > 0) {
            nativeDownloadModelRemove = copyOnWriteArrayList.remove(0);
            if (nativeDownloadModelRemove != null) {
                JSONObject extJsonObject = getExtJsonObject(nativeDownloadModelRemove);
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("do call back package is :");
                sb2.append(nativeDownloadModelRemove.getPackageName());
                tTDownloaderLogger.innerLogD(str, "handleDownloadStart", StringBuilderCache.release(sb2));
                GlobalInfo.getDownloadTaskQueueHandleFactory().handleDownloadTask(DownloadTaskKeyManager.getInstance().parseTaskKeyObject(nativeDownloadModelRemove.getTaskKeyObject(), 11), extJsonObject);
                waitingList.addFirst(nativeDownloadModelRemove);
            } else {
                try {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.putOpt("download_task_fail_code", 502);
                    jSONObject.putOpt("download_task_fail_info", "get removed task model from downloading list error");
                    sendDownloadTaskQueueUserEvent(101, jSONObject, "bdal_download_task_handle_failed", nativeDownloadModel);
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("handle click pause downloading list is: ");
                    sb3.append(generateDownloadingListString());
                    tTDownloaderLogger.innerLogD(str, "handleDownloadStart", StringBuilderCache.release(sb3));
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append("handle click pause waiting list is: ");
                    sb4.append(generateWaitingListString());
                    tTDownloaderLogger.innerLogD(str, "handleDownloadStart", StringBuilderCache.release(sb4));
                    StringBuilder sb5 = StringBuilderCache.get();
                    sb5.append("handle click pause manual paused task size is: ");
                    sb5.append(manualTaskSize.get());
                    tTDownloaderLogger.innerLogD(str, "handleDownloadStart", StringBuilderCache.release(sb5));
                    StringBuilder sb6 = StringBuilderCache.get();
                    sb6.append("handle click pause failed task size is: ");
                    sb6.append(failedTaskSize.get());
                    tTDownloaderLogger.innerLogD(str, "handleDownloadStart", StringBuilderCache.release(sb6));
                    return;
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.dow1.add1.DownloadTaskQueueManagementManager", "handleDownloadStart", "java/lang/Exception", ProfileManager.VERSION);
                    TTDownloaderMonitor.inst().monitorException(e, "send task queue click pause fail event error");
                }
            }
        } else {
            nativeDownloadModelRemove = null;
        }
        downloadingList.add(nativeDownloadModel);
        recordDownloadTaskQueueSP();
        JSONObject jSONObject2 = new JSONObject();
        try {
            jSONObject2.putOpt("added_downloading_task", nativeDownloadModel.getPackageName());
            if (nativeDownloadModelRemove == null) {
                jSONObject2.putOpt("added_waiting_task", null);
            } else {
                jSONObject2.putOpt("added_waiting_task", nativeDownloadModelRemove.getPackageName());
            }
            TTDownloaderLogger tTDownloaderLogger2 = TTDownloaderLogger.INSTANCE;
            String str2 = TAG;
            StringBuilder sb7 = StringBuilderCache.get();
            sb7.append("handle click start downloading list is: ");
            sb7.append(generateDownloadingListString());
            tTDownloaderLogger2.innerLogD(str2, "handleDownloadStart", StringBuilderCache.release(sb7));
            StringBuilder sb8 = StringBuilderCache.get();
            sb8.append("handle click start waiting list is: ");
            sb8.append(generateWaitingListString());
            tTDownloaderLogger2.innerLogD(str2, "handleDownloadStart", StringBuilderCache.release(sb8));
            StringBuilder sb9 = StringBuilderCache.get();
            sb9.append("handle click start manual paused task size is: ");
            sb9.append(manualTaskSize.get());
            tTDownloaderLogger2.innerLogD(str2, "handleDownloadStart", StringBuilderCache.release(sb9));
            StringBuilder sb10 = StringBuilderCache.get();
            sb10.append("handle click start failed task size is: ");
            sb10.append(failedTaskSize.get());
            tTDownloaderLogger2.innerLogD(str2, "handleDownloadStart", StringBuilderCache.release(sb10));
        } catch (Exception e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.dow1.add1.DownloadTaskQueueManagementManager", "handleDownloadStart", "java/lang/Exception", ProfileManager.VERSION);
            TTDownloaderMonitor.inst().monitorException(e2, "send task queue click start event error");
        }
        sendDownloadTaskQueueUserEvent(101, jSONObject2, "bdal_download_task_after_replaced", nativeDownloadModel);
    }

    private void sortByDate(List<NativeDownloadModel> list, final int i) {
        Collections.sort(list, new Comparator<NativeDownloadModel>() { // from class: com.ss.android.downloadlib.addownload.DownloadTaskQueueManagementManager.7
            @Override // java.util.Comparator
            public int compare(NativeDownloadModel nativeDownloadModel, NativeDownloadModel nativeDownloadModel2) {
                int i2 = i;
                if (i2 != 1) {
                    if (i2 != 4) {
                        return 0;
                    }
                    return DownloadTaskQueueManagementManager.this.compareTime(nativeDownloadModel.getDownloadFinishDate(), nativeDownloadModel2.getDownloadFinishDate());
                }
                return DownloadTaskQueueManagementManager.this.compareTime(nativeDownloadModel.getDownloadStartDate(), nativeDownloadModel2.getDownloadStartDate());
            }
        });
    }

    private NativeDownloadModel getRemovedModelFromDownloadingList(long j, boolean z) {
        if (downloadingList.size() > 0) {
            int i = 0;
            while (true) {
                CopyOnWriteArrayList<NativeDownloadModel> copyOnWriteArrayList = downloadingList;
                if (i < copyOnWriteArrayList.size()) {
                    if (copyOnWriteArrayList.get(i) != null && copyOnWriteArrayList.get(i).getId() == j) {
                        if (z) {
                            return copyOnWriteArrayList.remove(i);
                        }
                        return copyOnWriteArrayList.get(i);
                    }
                    i++;
                } else {
                    return null;
                }
            }
        } else {
            return null;
        }
    }

    private NativeDownloadModel getRemovedModelFromWaitingList(long j, boolean z) {
        Iterator<NativeDownloadModel> it = waitingList.iterator();
        while (it.hasNext()) {
            NativeDownloadModel next = it.next();
            if (next != null && next.getId() == j) {
                if (z) {
                    it.remove();
                }
                return next;
            }
        }
        return null;
    }

    private void sendDownloadTaskQueueUserEvent(int i, JSONObject jSONObject, String str, NativeDownloadModel nativeDownloadModel) throws JSONException {
        if (jSONObject == null) {
            try {
                jSONObject = new JSONObject();
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.dow1.add1.DownloadTaskQueueManagementManager", "sendDownloadTaskQueueUserEvent", "java/lang/Exception", ProfileManager.VERSION);
                TTDownloaderMonitor.inst().monitorException(e, "send user event error in DownloadTaskQueue and scene is " + i);
                return;
            }
        }
        jSONObject.putOpt("downloading_num", Integer.valueOf(downloadingList.size()));
        jSONObject.putOpt("waiting_num", Integer.valueOf(waitingList.size()));
        jSONObject.putOpt("failed_num", Integer.valueOf(failedTaskSize.get()));
        jSONObject.putOpt("manual_paused_num", Integer.valueOf(manualTaskSize.get()));
        jSONObject.putOpt("downloading_queue", generateDownloadingListString());
        jSONObject.putOpt("waiting_queue", generateWaitingListString());
        jSONObject.putOpt("download_task_replaced_scene", Integer.valueOf(i));
        jSONObject.putOpt("current_handle_task", nativeDownloadModel.getPackageName());
        AdEventHandler.getInstance().sendUserEvent(str, jSONObject, nativeDownloadModel);
    }
}
