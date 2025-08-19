package com.bytedance.minigame.nativegame.download;

import X.C473470Iak;
import X.C494910JMg;
import X.C494930JMi;
import X.C535910KtG;
import X.InterfaceC494980JMn;
import X.InterfaceC494990JMo;
import android.content.Context;
import com.GlobalProxyLancet;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.minigame.merge.miniapphost.ubasicbase.stark.download.base.DownloadState;
import com.minigame.merge.miniapphost.ubasicbase.stark.download.impl.ADownloadTask;
import com.minigame.merge.miniapphost.ubasicbase.stark.download.impl.AdapterType;
import com.minigame.merge.miniapphost.ubasicbase.stark.download.impl.ParcelDownloadData;
import com.ss.android.socialbase.downloader.depend.IDownloadListener;
import com.ss.android.socialbase.downloader.downloader.BaseDownloader;
import com.ss.android.socialbase.downloader.downloader.Downloader;
import com.ss.android.socialbase.downloader.exception.BaseException;
import com.ss.android.socialbase.downloader.model.DownloadInfo;
import com.ss.android.socialbase.downloader.model.DownloadTask;
import com.ss.android.socialbase.downloader.model.HttpHeader;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes4.dex */
public final class SCDownloadManager {
    public static final SCDownloadManager INSTANCE = new SCDownloadManager();
    public static final C494930JMi mController = new C494930JMi();

    public interface StarkDownloadListener {
        void downloadCancel();

        void downloadPause();

        void downloadStart();

        void onFailed(String str, int i, long j, long j2);

        void onProgress(int i, long j, long j2);

        void onSuccess(int i, long j, long j2);
    }

    public boolean isIdle() {
        if (((ConcurrentHashMap) mController.LIZ).size() == 0) {
            return true;
        }
        return false;
    }

    public void stopAll() {
        C494930JMi c494930JMi = mController;
        c494930JMi.getClass();
        try {
            ((ConcurrentHashMap) c494930JMi.LIZ).clear();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.mi.me.min1.ubasicbase.sta.do.im.ado1", "remal", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    public void cancelDownload(String tid) {
        Intrinsics.checkNotNullParameter(tid, "tid");
        C494930JMi c494930JMi = mController;
        c494930JMi.getClass();
        ADownloadTask aDownloadTaskLIZIZ = c494930JMi.LIZIZ(tid);
        if (aDownloadTaskLIZIZ != null) {
            aDownloadTaskLIZIZ.cancel$minigame_basic_release();
        }
    }

    public boolean hasTask(String tid) {
        Intrinsics.checkNotNullParameter(tid, "tid");
        C494930JMi c494930JMi = mController;
        c494930JMi.getClass();
        return ((ConcurrentHashMap) c494930JMi.LIZ).containsKey(tid);
    }

    public void pauseDownload(String tid) {
        Intrinsics.checkNotNullParameter(tid, "tid");
        C494930JMi c494930JMi = mController;
        c494930JMi.getClass();
        ADownloadTask aDownloadTaskLIZIZ = c494930JMi.LIZIZ(tid);
        if (aDownloadTaskLIZIZ != null) {
            aDownloadTaskLIZIZ.pause$minigame_basic_release();
        }
    }

    public void resumeDownload(String tid) {
        Intrinsics.checkNotNullParameter(tid, "tid");
        C494930JMi c494930JMi = mController;
        c494930JMi.getClass();
        ADownloadTask aDownloadTaskLIZIZ = c494930JMi.LIZIZ(tid);
        if (aDownloadTaskLIZIZ != null) {
            aDownloadTaskLIZIZ.resume$minigame_basic_release();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v1, types: [X.0KtG] */
    /* JADX WARN: Type inference failed for: r6v2, types: [X.0KtG] */
    public final void createAndStartDownloadTask(ParcelDownloadData parcelDownloadData, final StarkDownloadListener listener) {
        ADownloadTask aDownloadTaskLIZ;
        C535910KtG c535910KtG;
        DownloadState taskState;
        Intrinsics.checkNotNullParameter(parcelDownloadData, "parcelDownloadData");
        Intrinsics.checkNotNullParameter(listener, "listener");
        int i = 0;
        BdpLogger.d("SCDownloadManager", "createAndStartDownloadTask");
        final Ref.IntRef intRef = new Ref.IntRef();
        InterfaceC494980JMn interfaceC494980JMn = new InterfaceC494980JMn() { // from class: com.bytedance.minigame.nativegame.download.SCDownloadManager$createAndStartDownloadTask$callback$1
            public void onDownloadPrepare(ADownloadTask task) {
                Intrinsics.checkNotNullParameter(task, "task");
                BdpLogger.i("SCDownloadManager", "onDownloadPrepare");
            }

            @Override // X.InterfaceC494980JMn
            public void onDownloadStart(ADownloadTask task) {
                Intrinsics.checkNotNullParameter(task, "task");
                BdpLogger.i("SCDownloadManager", "DownloadStart");
                listener.downloadStart();
            }

            public void onDownloadCancel(ADownloadTask aDownloadTask) {
                BdpLogger.i("SCDownloadManager", "DownloadCancle");
                if (aDownloadTask != null) {
                    listener.onFailed("Download Cancel", aDownloadTask.getLoadedCount(), aDownloadTask.getLoadedSize(), aDownloadTask.getDownloadDuration());
                }
            }

            @Override // X.InterfaceC494980JMn
            public void onDownloadSuccess(ADownloadTask task) {
                Intrinsics.checkNotNullParameter(task, "task");
                intRef.element = 100;
                listener.onProgress(100, task.getTotalSize(), task.getTotalSize());
                listener.onSuccess(task.getLoadedCount(), task.getTotalSize(), task.getDownloadDuration());
                StringBuilder sb = StringBuilderCache.get();
                sb.append("DownloadSuccess  loadedcount: ");
                sb.append(task.getLoadedCount());
                sb.append("  loadedSize:  ");
                sb.append(task.getTotalSize());
                BdpLogger.i("SCDownloadManager", StringBuilderCache.release(sb));
            }

            public void onDownloadAction(ADownloadTask aDownloadTask, String action, Object obj) {
                Intrinsics.checkNotNullParameter(action, "action");
                BdpLogger.i("SCDownloadManager", "DownloadAction");
            }

            @Override // X.InterfaceC494980JMn
            public void onDownloadPaused(ADownloadTask aDownloadTask, long j, long j2) {
                BdpLogger.i("SCDownloadManager", "DownloadPause");
                listener.downloadPause();
            }

            @Override // X.InterfaceC494980JMn
            public void onDownloadError(ADownloadTask aDownloadTask, int i2, String errMsg) {
                Intrinsics.checkNotNullParameter(errMsg, "errMsg");
                StringBuilder sb = StringBuilderCache.get();
                sb.append("DownloadError  errCode  ");
                sb.append(i2);
                sb.append("  errMsg ");
                sb.append(errMsg);
                BdpLogger.i("SCDownloadManager", StringBuilderCache.release(sb));
                if (aDownloadTask != null) {
                    listener.onFailed(errMsg, aDownloadTask.getLoadedCount(), aDownloadTask.getLoadedSize(), aDownloadTask.getDownloadDuration());
                }
            }

            @Override // X.InterfaceC494980JMn
            public void onDownloadProgress(ADownloadTask taskListener, long j, long j2) {
                int i2;
                Intrinsics.checkNotNullParameter(taskListener, "taskListener");
                Ref.IntRef intRef2 = intRef;
                int i3 = intRef2.element;
                if (j2 != 0) {
                    i2 = (int) ((100 * j) / j2);
                } else {
                    i2 = i3;
                }
                if (i3 < i2) {
                    intRef2.element = i2;
                    listener.onProgress(i2, j, j2);
                }
            }
        };
        C494930JMi c494930JMi = mController;
        final Context contextLIZ = C473470Iak.LIZ();
        Intrinsics.checkNotNullExpressionValue(contextLIZ, "getApplicationContext()");
        AdapterType adapterType = AdapterType.DEFAULT;
        c494930JMi.getClass();
        Intrinsics.checkNotNullParameter(adapterType, "adapterType");
        String tid = parcelDownloadData.a;
        Intrinsics.checkNotNullParameter(tid, "tid");
        if (((ConcurrentHashMap) c494930JMi.LIZ).containsKey(tid)) {
            ADownloadTask aDownloadTask = (ADownloadTask) ((ConcurrentHashMap) c494930JMi.LIZ).get(parcelDownloadData.a);
            DownloadState taskState2 = null;
            if (aDownloadTask != null) {
                taskState = aDownloadTask.getTaskState();
            } else {
                taskState = null;
            }
            if (taskState != DownloadState.PAUSED) {
                ADownloadTask aDownloadTask2 = (ADownloadTask) ((ConcurrentHashMap) c494930JMi.LIZ).get(parcelDownloadData.a);
                if (aDownloadTask2 != null) {
                    taskState2 = aDownloadTask2.getTaskState();
                }
                if (taskState2 != DownloadState.ERROR) {
                    return;
                }
            }
            ADownloadTask aDownloadTask3 = (ADownloadTask) ((ConcurrentHashMap) c494930JMi.LIZ).get(parcelDownloadData.a);
            if (aDownloadTask3 != null) {
                aDownloadTask3.resume$minigame_basic_release();
                return;
            }
            return;
        }
        if (((ArrayList) parcelDownloadData.g).size() > 0) {
            C494910JMg c494910JMg = ADownloadTask.Companion;
            ?? r6 = new InterfaceC494990JMo(contextLIZ) { // from class: X.0KtG
                public static final /* synthetic */ int LIZLLL = 0;
                public int LIZ;
                public ADownloadTask LIZIZ;
                public final Context LIZJ;

                @Override // X.InterfaceC494990JMo
                public final boolean cancel() {
                    if (this.LIZ != -100000) {
                        Downloader.getInstance(this.LIZJ).cancel(this.LIZ);
                        return true;
                    }
                    return false;
                }

                @Override // X.InterfaceC494990JMo
                public final boolean pause() {
                    if (this.LIZ != -100000) {
                        Downloader.getInstance(this.LIZJ).pause(this.LIZ);
                        return true;
                    }
                    return false;
                }

                @Override // X.InterfaceC494990JMo
                public final boolean resume() {
                    if (this.LIZ != -100000) {
                        Downloader.getInstance(this.LIZJ).resume(this.LIZ);
                        return true;
                    }
                    return false;
                }

                {
                    Intrinsics.checkNotNullParameter(contextLIZ, "context");
                    this.LIZ = -100000;
                    this.LIZJ = contextLIZ;
                }

                @Override // X.InterfaceC494990JMo
                public final boolean LIZ(final ADownloadTask task) {
                    boolean zAreEqual;
                    String savePath;
                    Intrinsics.checkNotNullParameter(task, "task");
                    C494970JMm dlData = task.getDlData();
                    Intrinsics.checkNotNull(dlData);
                    String str = dlData.LJFF;
                    if (!Intrinsics.areEqual(String.valueOf(str), "UcDownload") && !Intrinsics.areEqual(str, "UcPreDownload")) {
                        zAreEqual = Intrinsics.areEqual(str, "HttpGetDownload");
                    } else {
                        zAreEqual = true;
                    }
                    if (zAreEqual && task.getUrl() != null) {
                        String url = task.getUrl();
                        Intrinsics.checkNotNull(url);
                        if (url.length() != 0) {
                            this.LIZIZ = task;
                            IDownloadListener iDownloadListener = new IDownloadListener() { // from class: X.0JRV
                                @Override // com.ss.android.socialbase.downloader.depend.IDownloadListener
                                public final void onCanceled(DownloadInfo entity) {
                                    Intrinsics.checkNotNullParameter(entity, "entity");
                                    ADownloadTask aDownloadTask4 = task;
                                    aDownloadTask4.onDownloadCancel(aDownloadTask4);
                                }

                                @Override // com.ss.android.socialbase.downloader.depend.IDownloadListener
                                public final void onFirstStart(DownloadInfo entity) {
                                    Intrinsics.checkNotNullParameter(entity, "entity");
                                    ADownloadTask aDownloadTask4 = task;
                                    aDownloadTask4.onDownloadAction(aDownloadTask4, "first_start", null);
                                }

                                @Override // com.ss.android.socialbase.downloader.depend.IDownloadListener
                                public final void onFirstSuccess(DownloadInfo entity) {
                                    Intrinsics.checkNotNullParameter(entity, "entity");
                                    ADownloadTask aDownloadTask4 = task;
                                    aDownloadTask4.onDownloadAction(aDownloadTask4, "first_success", null);
                                }

                                @Override // com.ss.android.socialbase.downloader.depend.IDownloadListener
                                public final void onPrepare(DownloadInfo entity) {
                                    Intrinsics.checkNotNullParameter(entity, "entity");
                                    ADownloadTask aDownloadTask4 = task;
                                    aDownloadTask4.onDownloadPrepare(aDownloadTask4);
                                }

                                @Override // com.ss.android.socialbase.downloader.depend.IDownloadListener
                                public final void onStart(DownloadInfo entity) {
                                    Intrinsics.checkNotNullParameter(entity, "entity");
                                    ADownloadTask aDownloadTask4 = task;
                                    aDownloadTask4.onDownloadStart(aDownloadTask4);
                                }

                                @Override // com.ss.android.socialbase.downloader.depend.IDownloadListener
                                public final void onPause(DownloadInfo entity) {
                                    Intrinsics.checkNotNullParameter(entity, "entity");
                                    ADownloadTask aDownloadTask4 = task;
                                    aDownloadTask4.onDownloadPaused(aDownloadTask4, entity.getCurBytes(), entity.getTotalBytes());
                                }

                                @Override // com.ss.android.socialbase.downloader.depend.IDownloadListener
                                public final void onProgress(DownloadInfo entity) {
                                    Intrinsics.checkNotNullParameter(entity, "entity");
                                    ADownloadTask aDownloadTask4 = task;
                                    aDownloadTask4.onDownloadProgress(aDownloadTask4, entity.getCurBytes(), entity.getTotalBytes());
                                }

                                @Override // com.ss.android.socialbase.downloader.depend.IDownloadListener
                                public final void onSuccessed(DownloadInfo entity) {
                                    Intrinsics.checkNotNullParameter(entity, "entity");
                                    Iterator<String> it = task.getOtherSavePaths().iterator();
                                    while (it.hasNext()) {
                                        C0KYD.LIZIZ(entity.getTargetFilePath(), it.next());
                                    }
                                    ADownloadTask aDownloadTask4 = task;
                                    aDownloadTask4.onDownloadSuccess(aDownloadTask4);
                                }

                                @Override // com.ss.android.socialbase.downloader.depend.IDownloadListener
                                public final void onFailed(DownloadInfo entity, BaseException e) {
                                    Intrinsics.checkNotNullParameter(entity, "entity");
                                    Intrinsics.checkNotNullParameter(e, "e");
                                    ADownloadTask aDownloadTask4 = task;
                                    String errorMessage = e.getErrorMessage();
                                    Intrinsics.checkNotNullExpressionValue(errorMessage, "e.errorMessage");
                                    aDownloadTask4.onDownloadError(aDownloadTask4, -1, errorMessage);
                                }

                                @Override // com.ss.android.socialbase.downloader.depend.IDownloadListener
                                public final void onRetry(DownloadInfo entity, BaseException e) {
                                    Intrinsics.checkNotNullParameter(entity, "entity");
                                    Intrinsics.checkNotNullParameter(e, "e");
                                    ADownloadTask aDownloadTask4 = task;
                                    aDownloadTask4.onDownloadAction(aDownloadTask4, "retry", null);
                                }

                                @Override // com.ss.android.socialbase.downloader.depend.IDownloadListener
                                public final void onRetryDelay(DownloadInfo entity, BaseException e) {
                                    Intrinsics.checkNotNullParameter(entity, "entity");
                                    Intrinsics.checkNotNullParameter(e, "e");
                                    ADownloadTask aDownloadTask4 = task;
                                    aDownloadTask4.onDownloadAction(aDownloadTask4, "retry_delay", null);
                                }
                            };
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("dl_save_path:");
                            ADownloadTask aDownloadTask4 = this.LIZIZ;
                            if (aDownloadTask4 != null) {
                                savePath = aDownloadTask4.getSavePath();
                            } else {
                                savePath = null;
                            }
                            sb.append(savePath);
                            StringBuilderCache.release(sb);
                            DownloadTask downloadTaskWith = BaseDownloader.with(this.LIZJ);
                            downloadTaskWith.url(task.getUrl());
                            downloadTaskWith.name(task.getFileName());
                            downloadTaskWith.md5(task.getMd5());
                            downloadTaskWith.savePath(task.getSavePath());
                            downloadTaskWith.retryCount(5);
                            downloadTaskWith.setCacheLifeTimeMax(1209600L);
                            downloadTaskWith.monitorScene("miniapp");
                            downloadTaskWith.mimeType("mime_type_plugin");
                            downloadTaskWith.backUpUrls(task.getBackUpUrls());
                            downloadTaskWith.subThreadListener(iDownloadListener);
                            downloadTaskWith.force(task.isForce());
                            if (task.getExtraHeaders() != null) {
                                ArrayList arrayList = new ArrayList();
                                if (task.getExtraHeaders() != null) {
                                    LinkedHashMap<String, String> extraHeaders = task.getExtraHeaders();
                                    Intrinsics.checkNotNull(extraHeaders);
                                    for (Map.Entry<String, String> entry : extraHeaders.entrySet()) {
                                        String key = entry.getKey();
                                        Intrinsics.checkNotNullExpressionValue(key, "entry.key");
                                        String value = entry.getValue();
                                        Intrinsics.checkNotNullExpressionValue(value, "entry.value");
                                        arrayList.add(new HttpHeader(key, value));
                                        downloadTaskWith.extraHeaders(arrayList);
                                    }
                                }
                            }
                            int iDownload = downloadTaskWith.download();
                            this.LIZ = iDownload;
                            if (iDownload != -100000) {
                                return true;
                            }
                            return false;
                        }
                    }
                    return false;
                }
            };
            String str = parcelDownloadData.a;
            String str2 = parcelDownloadData.c;
            c494910JMg.getClass();
            aDownloadTaskLIZ = C494910JMg.LIZ(r6, str, str2, null, null, null);
            Iterator it = ((ArrayList) parcelDownloadData.g).iterator();
            while (it.hasNext()) {
                ParcelDownloadData parcelDownloadData2 = (ParcelDownloadData) it.next();
                C494910JMg c494910JMg2 = ADownloadTask.Companion;
                if (adapterType == AdapterType.DEFAULT) {
                    c535910KtG = new InterfaceC494990JMo(contextLIZ) { // from class: X.0KtG
                        public static final /* synthetic */ int LIZLLL = 0;
                        public int LIZ;
                        public ADownloadTask LIZIZ;
                        public final Context LIZJ;

                        @Override // X.InterfaceC494990JMo
                        public final boolean cancel() {
                            if (this.LIZ != -100000) {
                                Downloader.getInstance(this.LIZJ).cancel(this.LIZ);
                                return true;
                            }
                            return false;
                        }

                        @Override // X.InterfaceC494990JMo
                        public final boolean pause() {
                            if (this.LIZ != -100000) {
                                Downloader.getInstance(this.LIZJ).pause(this.LIZ);
                                return true;
                            }
                            return false;
                        }

                        @Override // X.InterfaceC494990JMo
                        public final boolean resume() {
                            if (this.LIZ != -100000) {
                                Downloader.getInstance(this.LIZJ).resume(this.LIZ);
                                return true;
                            }
                            return false;
                        }

                        {
                            Intrinsics.checkNotNullParameter(contextLIZ, "context");
                            this.LIZ = -100000;
                            this.LIZJ = contextLIZ;
                        }

                        @Override // X.InterfaceC494990JMo
                        public final boolean LIZ(final ADownloadTask task) {
                            boolean zAreEqual;
                            String savePath;
                            Intrinsics.checkNotNullParameter(task, "task");
                            C494970JMm dlData = task.getDlData();
                            Intrinsics.checkNotNull(dlData);
                            String str3 = dlData.LJFF;
                            if (!Intrinsics.areEqual(String.valueOf(str3), "UcDownload") && !Intrinsics.areEqual(str3, "UcPreDownload")) {
                                zAreEqual = Intrinsics.areEqual(str3, "HttpGetDownload");
                            } else {
                                zAreEqual = true;
                            }
                            if (zAreEqual && task.getUrl() != null) {
                                String url = task.getUrl();
                                Intrinsics.checkNotNull(url);
                                if (url.length() != 0) {
                                    this.LIZIZ = task;
                                    IDownloadListener iDownloadListener = new IDownloadListener() { // from class: X.0JRV
                                        @Override // com.ss.android.socialbase.downloader.depend.IDownloadListener
                                        public final void onCanceled(DownloadInfo entity) {
                                            Intrinsics.checkNotNullParameter(entity, "entity");
                                            ADownloadTask aDownloadTask4 = task;
                                            aDownloadTask4.onDownloadCancel(aDownloadTask4);
                                        }

                                        @Override // com.ss.android.socialbase.downloader.depend.IDownloadListener
                                        public final void onFirstStart(DownloadInfo entity) {
                                            Intrinsics.checkNotNullParameter(entity, "entity");
                                            ADownloadTask aDownloadTask4 = task;
                                            aDownloadTask4.onDownloadAction(aDownloadTask4, "first_start", null);
                                        }

                                        @Override // com.ss.android.socialbase.downloader.depend.IDownloadListener
                                        public final void onFirstSuccess(DownloadInfo entity) {
                                            Intrinsics.checkNotNullParameter(entity, "entity");
                                            ADownloadTask aDownloadTask4 = task;
                                            aDownloadTask4.onDownloadAction(aDownloadTask4, "first_success", null);
                                        }

                                        @Override // com.ss.android.socialbase.downloader.depend.IDownloadListener
                                        public final void onPrepare(DownloadInfo entity) {
                                            Intrinsics.checkNotNullParameter(entity, "entity");
                                            ADownloadTask aDownloadTask4 = task;
                                            aDownloadTask4.onDownloadPrepare(aDownloadTask4);
                                        }

                                        @Override // com.ss.android.socialbase.downloader.depend.IDownloadListener
                                        public final void onStart(DownloadInfo entity) {
                                            Intrinsics.checkNotNullParameter(entity, "entity");
                                            ADownloadTask aDownloadTask4 = task;
                                            aDownloadTask4.onDownloadStart(aDownloadTask4);
                                        }

                                        @Override // com.ss.android.socialbase.downloader.depend.IDownloadListener
                                        public final void onPause(DownloadInfo entity) {
                                            Intrinsics.checkNotNullParameter(entity, "entity");
                                            ADownloadTask aDownloadTask4 = task;
                                            aDownloadTask4.onDownloadPaused(aDownloadTask4, entity.getCurBytes(), entity.getTotalBytes());
                                        }

                                        @Override // com.ss.android.socialbase.downloader.depend.IDownloadListener
                                        public final void onProgress(DownloadInfo entity) {
                                            Intrinsics.checkNotNullParameter(entity, "entity");
                                            ADownloadTask aDownloadTask4 = task;
                                            aDownloadTask4.onDownloadProgress(aDownloadTask4, entity.getCurBytes(), entity.getTotalBytes());
                                        }

                                        @Override // com.ss.android.socialbase.downloader.depend.IDownloadListener
                                        public final void onSuccessed(DownloadInfo entity) {
                                            Intrinsics.checkNotNullParameter(entity, "entity");
                                            Iterator<String> it2 = task.getOtherSavePaths().iterator();
                                            while (it2.hasNext()) {
                                                C0KYD.LIZIZ(entity.getTargetFilePath(), it2.next());
                                            }
                                            ADownloadTask aDownloadTask4 = task;
                                            aDownloadTask4.onDownloadSuccess(aDownloadTask4);
                                        }

                                        @Override // com.ss.android.socialbase.downloader.depend.IDownloadListener
                                        public final void onFailed(DownloadInfo entity, BaseException e) {
                                            Intrinsics.checkNotNullParameter(entity, "entity");
                                            Intrinsics.checkNotNullParameter(e, "e");
                                            ADownloadTask aDownloadTask4 = task;
                                            String errorMessage = e.getErrorMessage();
                                            Intrinsics.checkNotNullExpressionValue(errorMessage, "e.errorMessage");
                                            aDownloadTask4.onDownloadError(aDownloadTask4, -1, errorMessage);
                                        }

                                        @Override // com.ss.android.socialbase.downloader.depend.IDownloadListener
                                        public final void onRetry(DownloadInfo entity, BaseException e) {
                                            Intrinsics.checkNotNullParameter(entity, "entity");
                                            Intrinsics.checkNotNullParameter(e, "e");
                                            ADownloadTask aDownloadTask4 = task;
                                            aDownloadTask4.onDownloadAction(aDownloadTask4, "retry", null);
                                        }

                                        @Override // com.ss.android.socialbase.downloader.depend.IDownloadListener
                                        public final void onRetryDelay(DownloadInfo entity, BaseException e) {
                                            Intrinsics.checkNotNullParameter(entity, "entity");
                                            Intrinsics.checkNotNullParameter(e, "e");
                                            ADownloadTask aDownloadTask4 = task;
                                            aDownloadTask4.onDownloadAction(aDownloadTask4, "retry_delay", null);
                                        }
                                    };
                                    StringBuilder sb = StringBuilderCache.get();
                                    sb.append("dl_save_path:");
                                    ADownloadTask aDownloadTask4 = this.LIZIZ;
                                    if (aDownloadTask4 != null) {
                                        savePath = aDownloadTask4.getSavePath();
                                    } else {
                                        savePath = null;
                                    }
                                    sb.append(savePath);
                                    StringBuilderCache.release(sb);
                                    DownloadTask downloadTaskWith = BaseDownloader.with(this.LIZJ);
                                    downloadTaskWith.url(task.getUrl());
                                    downloadTaskWith.name(task.getFileName());
                                    downloadTaskWith.md5(task.getMd5());
                                    downloadTaskWith.savePath(task.getSavePath());
                                    downloadTaskWith.retryCount(5);
                                    downloadTaskWith.setCacheLifeTimeMax(1209600L);
                                    downloadTaskWith.monitorScene("miniapp");
                                    downloadTaskWith.mimeType("mime_type_plugin");
                                    downloadTaskWith.backUpUrls(task.getBackUpUrls());
                                    downloadTaskWith.subThreadListener(iDownloadListener);
                                    downloadTaskWith.force(task.isForce());
                                    if (task.getExtraHeaders() != null) {
                                        ArrayList arrayList = new ArrayList();
                                        if (task.getExtraHeaders() != null) {
                                            LinkedHashMap<String, String> extraHeaders = task.getExtraHeaders();
                                            Intrinsics.checkNotNull(extraHeaders);
                                            for (Map.Entry<String, String> entry : extraHeaders.entrySet()) {
                                                String key = entry.getKey();
                                                Intrinsics.checkNotNullExpressionValue(key, "entry.key");
                                                String value = entry.getValue();
                                                Intrinsics.checkNotNullExpressionValue(value, "entry.value");
                                                arrayList.add(new HttpHeader(key, value));
                                                downloadTaskWith.extraHeaders(arrayList);
                                            }
                                        }
                                    }
                                    int iDownload = downloadTaskWith.download();
                                    this.LIZ = iDownload;
                                    if (iDownload != -100000) {
                                        return true;
                                    }
                                    return false;
                                }
                            }
                            return false;
                        }
                    };
                } else {
                    c535910KtG = new InterfaceC494990JMo(contextLIZ) { // from class: X.0KtG
                        public static final /* synthetic */ int LIZLLL = 0;
                        public int LIZ;
                        public ADownloadTask LIZIZ;
                        public final Context LIZJ;

                        @Override // X.InterfaceC494990JMo
                        public final boolean cancel() {
                            if (this.LIZ != -100000) {
                                Downloader.getInstance(this.LIZJ).cancel(this.LIZ);
                                return true;
                            }
                            return false;
                        }

                        @Override // X.InterfaceC494990JMo
                        public final boolean pause() {
                            if (this.LIZ != -100000) {
                                Downloader.getInstance(this.LIZJ).pause(this.LIZ);
                                return true;
                            }
                            return false;
                        }

                        @Override // X.InterfaceC494990JMo
                        public final boolean resume() {
                            if (this.LIZ != -100000) {
                                Downloader.getInstance(this.LIZJ).resume(this.LIZ);
                                return true;
                            }
                            return false;
                        }

                        {
                            Intrinsics.checkNotNullParameter(contextLIZ, "context");
                            this.LIZ = -100000;
                            this.LIZJ = contextLIZ;
                        }

                        @Override // X.InterfaceC494990JMo
                        public final boolean LIZ(final ADownloadTask task) {
                            boolean zAreEqual;
                            String savePath;
                            Intrinsics.checkNotNullParameter(task, "task");
                            C494970JMm dlData = task.getDlData();
                            Intrinsics.checkNotNull(dlData);
                            String str3 = dlData.LJFF;
                            if (!Intrinsics.areEqual(String.valueOf(str3), "UcDownload") && !Intrinsics.areEqual(str3, "UcPreDownload")) {
                                zAreEqual = Intrinsics.areEqual(str3, "HttpGetDownload");
                            } else {
                                zAreEqual = true;
                            }
                            if (zAreEqual && task.getUrl() != null) {
                                String url = task.getUrl();
                                Intrinsics.checkNotNull(url);
                                if (url.length() != 0) {
                                    this.LIZIZ = task;
                                    IDownloadListener iDownloadListener = new IDownloadListener() { // from class: X.0JRV
                                        @Override // com.ss.android.socialbase.downloader.depend.IDownloadListener
                                        public final void onCanceled(DownloadInfo entity) {
                                            Intrinsics.checkNotNullParameter(entity, "entity");
                                            ADownloadTask aDownloadTask4 = task;
                                            aDownloadTask4.onDownloadCancel(aDownloadTask4);
                                        }

                                        @Override // com.ss.android.socialbase.downloader.depend.IDownloadListener
                                        public final void onFirstStart(DownloadInfo entity) {
                                            Intrinsics.checkNotNullParameter(entity, "entity");
                                            ADownloadTask aDownloadTask4 = task;
                                            aDownloadTask4.onDownloadAction(aDownloadTask4, "first_start", null);
                                        }

                                        @Override // com.ss.android.socialbase.downloader.depend.IDownloadListener
                                        public final void onFirstSuccess(DownloadInfo entity) {
                                            Intrinsics.checkNotNullParameter(entity, "entity");
                                            ADownloadTask aDownloadTask4 = task;
                                            aDownloadTask4.onDownloadAction(aDownloadTask4, "first_success", null);
                                        }

                                        @Override // com.ss.android.socialbase.downloader.depend.IDownloadListener
                                        public final void onPrepare(DownloadInfo entity) {
                                            Intrinsics.checkNotNullParameter(entity, "entity");
                                            ADownloadTask aDownloadTask4 = task;
                                            aDownloadTask4.onDownloadPrepare(aDownloadTask4);
                                        }

                                        @Override // com.ss.android.socialbase.downloader.depend.IDownloadListener
                                        public final void onStart(DownloadInfo entity) {
                                            Intrinsics.checkNotNullParameter(entity, "entity");
                                            ADownloadTask aDownloadTask4 = task;
                                            aDownloadTask4.onDownloadStart(aDownloadTask4);
                                        }

                                        @Override // com.ss.android.socialbase.downloader.depend.IDownloadListener
                                        public final void onPause(DownloadInfo entity) {
                                            Intrinsics.checkNotNullParameter(entity, "entity");
                                            ADownloadTask aDownloadTask4 = task;
                                            aDownloadTask4.onDownloadPaused(aDownloadTask4, entity.getCurBytes(), entity.getTotalBytes());
                                        }

                                        @Override // com.ss.android.socialbase.downloader.depend.IDownloadListener
                                        public final void onProgress(DownloadInfo entity) {
                                            Intrinsics.checkNotNullParameter(entity, "entity");
                                            ADownloadTask aDownloadTask4 = task;
                                            aDownloadTask4.onDownloadProgress(aDownloadTask4, entity.getCurBytes(), entity.getTotalBytes());
                                        }

                                        @Override // com.ss.android.socialbase.downloader.depend.IDownloadListener
                                        public final void onSuccessed(DownloadInfo entity) {
                                            Intrinsics.checkNotNullParameter(entity, "entity");
                                            Iterator<String> it2 = task.getOtherSavePaths().iterator();
                                            while (it2.hasNext()) {
                                                C0KYD.LIZIZ(entity.getTargetFilePath(), it2.next());
                                            }
                                            ADownloadTask aDownloadTask4 = task;
                                            aDownloadTask4.onDownloadSuccess(aDownloadTask4);
                                        }

                                        @Override // com.ss.android.socialbase.downloader.depend.IDownloadListener
                                        public final void onFailed(DownloadInfo entity, BaseException e) {
                                            Intrinsics.checkNotNullParameter(entity, "entity");
                                            Intrinsics.checkNotNullParameter(e, "e");
                                            ADownloadTask aDownloadTask4 = task;
                                            String errorMessage = e.getErrorMessage();
                                            Intrinsics.checkNotNullExpressionValue(errorMessage, "e.errorMessage");
                                            aDownloadTask4.onDownloadError(aDownloadTask4, -1, errorMessage);
                                        }

                                        @Override // com.ss.android.socialbase.downloader.depend.IDownloadListener
                                        public final void onRetry(DownloadInfo entity, BaseException e) {
                                            Intrinsics.checkNotNullParameter(entity, "entity");
                                            Intrinsics.checkNotNullParameter(e, "e");
                                            ADownloadTask aDownloadTask4 = task;
                                            aDownloadTask4.onDownloadAction(aDownloadTask4, "retry", null);
                                        }

                                        @Override // com.ss.android.socialbase.downloader.depend.IDownloadListener
                                        public final void onRetryDelay(DownloadInfo entity, BaseException e) {
                                            Intrinsics.checkNotNullParameter(entity, "entity");
                                            Intrinsics.checkNotNullParameter(e, "e");
                                            ADownloadTask aDownloadTask4 = task;
                                            aDownloadTask4.onDownloadAction(aDownloadTask4, "retry_delay", null);
                                        }
                                    };
                                    StringBuilder sb = StringBuilderCache.get();
                                    sb.append("dl_save_path:");
                                    ADownloadTask aDownloadTask4 = this.LIZIZ;
                                    if (aDownloadTask4 != null) {
                                        savePath = aDownloadTask4.getSavePath();
                                    } else {
                                        savePath = null;
                                    }
                                    sb.append(savePath);
                                    StringBuilderCache.release(sb);
                                    DownloadTask downloadTaskWith = BaseDownloader.with(this.LIZJ);
                                    downloadTaskWith.url(task.getUrl());
                                    downloadTaskWith.name(task.getFileName());
                                    downloadTaskWith.md5(task.getMd5());
                                    downloadTaskWith.savePath(task.getSavePath());
                                    downloadTaskWith.retryCount(5);
                                    downloadTaskWith.setCacheLifeTimeMax(1209600L);
                                    downloadTaskWith.monitorScene("miniapp");
                                    downloadTaskWith.mimeType("mime_type_plugin");
                                    downloadTaskWith.backUpUrls(task.getBackUpUrls());
                                    downloadTaskWith.subThreadListener(iDownloadListener);
                                    downloadTaskWith.force(task.isForce());
                                    if (task.getExtraHeaders() != null) {
                                        ArrayList arrayList = new ArrayList();
                                        if (task.getExtraHeaders() != null) {
                                            LinkedHashMap<String, String> extraHeaders = task.getExtraHeaders();
                                            Intrinsics.checkNotNull(extraHeaders);
                                            for (Map.Entry<String, String> entry : extraHeaders.entrySet()) {
                                                String key = entry.getKey();
                                                Intrinsics.checkNotNullExpressionValue(key, "entry.key");
                                                String value = entry.getValue();
                                                Intrinsics.checkNotNullExpressionValue(value, "entry.value");
                                                arrayList.add(new HttpHeader(key, value));
                                                downloadTaskWith.extraHeaders(arrayList);
                                            }
                                        }
                                    }
                                    int iDownload = downloadTaskWith.download();
                                    this.LIZ = iDownload;
                                    if (iDownload != -100000) {
                                        return true;
                                    }
                                    return false;
                                }
                            }
                            return false;
                        }
                    };
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append(parcelDownloadData2.a);
                sb.append('#');
                sb.append(i);
                String strRelease = StringBuilderCache.release(sb);
                String str3 = parcelDownloadData2.c;
                String str4 = parcelDownloadData2.b;
                List<String> list = parcelDownloadData2.e;
                List<String> list2 = parcelDownloadData2.f;
                c494910JMg2.getClass();
                ADownloadTask aDownloadTaskLIZ2 = C494910JMg.LIZ(c535910KtG, strRelease, str3, str4, list, list2);
                i++;
                String str5 = parcelDownloadData2.d;
                if (str5 != null) {
                    Intrinsics.checkNotNull(str5);
                    aDownloadTaskLIZ2.withMd5(str5);
                }
                aDownloadTaskLIZ.withSubTask(aDownloadTaskLIZ2);
            }
        } else {
            C494910JMg c494910JMg3 = ADownloadTask.Companion;
            ?? r4 = new InterfaceC494990JMo(contextLIZ) { // from class: X.0KtG
                public static final /* synthetic */ int LIZLLL = 0;
                public int LIZ;
                public ADownloadTask LIZIZ;
                public final Context LIZJ;

                @Override // X.InterfaceC494990JMo
                public final boolean cancel() {
                    if (this.LIZ != -100000) {
                        Downloader.getInstance(this.LIZJ).cancel(this.LIZ);
                        return true;
                    }
                    return false;
                }

                @Override // X.InterfaceC494990JMo
                public final boolean pause() {
                    if (this.LIZ != -100000) {
                        Downloader.getInstance(this.LIZJ).pause(this.LIZ);
                        return true;
                    }
                    return false;
                }

                @Override // X.InterfaceC494990JMo
                public final boolean resume() {
                    if (this.LIZ != -100000) {
                        Downloader.getInstance(this.LIZJ).resume(this.LIZ);
                        return true;
                    }
                    return false;
                }

                {
                    Intrinsics.checkNotNullParameter(contextLIZ, "context");
                    this.LIZ = -100000;
                    this.LIZJ = contextLIZ;
                }

                @Override // X.InterfaceC494990JMo
                public final boolean LIZ(final ADownloadTask task) {
                    boolean zAreEqual;
                    String savePath;
                    Intrinsics.checkNotNullParameter(task, "task");
                    C494970JMm dlData = task.getDlData();
                    Intrinsics.checkNotNull(dlData);
                    String str32 = dlData.LJFF;
                    if (!Intrinsics.areEqual(String.valueOf(str32), "UcDownload") && !Intrinsics.areEqual(str32, "UcPreDownload")) {
                        zAreEqual = Intrinsics.areEqual(str32, "HttpGetDownload");
                    } else {
                        zAreEqual = true;
                    }
                    if (zAreEqual && task.getUrl() != null) {
                        String url = task.getUrl();
                        Intrinsics.checkNotNull(url);
                        if (url.length() != 0) {
                            this.LIZIZ = task;
                            IDownloadListener iDownloadListener = new IDownloadListener() { // from class: X.0JRV
                                @Override // com.ss.android.socialbase.downloader.depend.IDownloadListener
                                public final void onCanceled(DownloadInfo entity) {
                                    Intrinsics.checkNotNullParameter(entity, "entity");
                                    ADownloadTask aDownloadTask4 = task;
                                    aDownloadTask4.onDownloadCancel(aDownloadTask4);
                                }

                                @Override // com.ss.android.socialbase.downloader.depend.IDownloadListener
                                public final void onFirstStart(DownloadInfo entity) {
                                    Intrinsics.checkNotNullParameter(entity, "entity");
                                    ADownloadTask aDownloadTask4 = task;
                                    aDownloadTask4.onDownloadAction(aDownloadTask4, "first_start", null);
                                }

                                @Override // com.ss.android.socialbase.downloader.depend.IDownloadListener
                                public final void onFirstSuccess(DownloadInfo entity) {
                                    Intrinsics.checkNotNullParameter(entity, "entity");
                                    ADownloadTask aDownloadTask4 = task;
                                    aDownloadTask4.onDownloadAction(aDownloadTask4, "first_success", null);
                                }

                                @Override // com.ss.android.socialbase.downloader.depend.IDownloadListener
                                public final void onPrepare(DownloadInfo entity) {
                                    Intrinsics.checkNotNullParameter(entity, "entity");
                                    ADownloadTask aDownloadTask4 = task;
                                    aDownloadTask4.onDownloadPrepare(aDownloadTask4);
                                }

                                @Override // com.ss.android.socialbase.downloader.depend.IDownloadListener
                                public final void onStart(DownloadInfo entity) {
                                    Intrinsics.checkNotNullParameter(entity, "entity");
                                    ADownloadTask aDownloadTask4 = task;
                                    aDownloadTask4.onDownloadStart(aDownloadTask4);
                                }

                                @Override // com.ss.android.socialbase.downloader.depend.IDownloadListener
                                public final void onPause(DownloadInfo entity) {
                                    Intrinsics.checkNotNullParameter(entity, "entity");
                                    ADownloadTask aDownloadTask4 = task;
                                    aDownloadTask4.onDownloadPaused(aDownloadTask4, entity.getCurBytes(), entity.getTotalBytes());
                                }

                                @Override // com.ss.android.socialbase.downloader.depend.IDownloadListener
                                public final void onProgress(DownloadInfo entity) {
                                    Intrinsics.checkNotNullParameter(entity, "entity");
                                    ADownloadTask aDownloadTask4 = task;
                                    aDownloadTask4.onDownloadProgress(aDownloadTask4, entity.getCurBytes(), entity.getTotalBytes());
                                }

                                @Override // com.ss.android.socialbase.downloader.depend.IDownloadListener
                                public final void onSuccessed(DownloadInfo entity) {
                                    Intrinsics.checkNotNullParameter(entity, "entity");
                                    Iterator<String> it2 = task.getOtherSavePaths().iterator();
                                    while (it2.hasNext()) {
                                        C0KYD.LIZIZ(entity.getTargetFilePath(), it2.next());
                                    }
                                    ADownloadTask aDownloadTask4 = task;
                                    aDownloadTask4.onDownloadSuccess(aDownloadTask4);
                                }

                                @Override // com.ss.android.socialbase.downloader.depend.IDownloadListener
                                public final void onFailed(DownloadInfo entity, BaseException e) {
                                    Intrinsics.checkNotNullParameter(entity, "entity");
                                    Intrinsics.checkNotNullParameter(e, "e");
                                    ADownloadTask aDownloadTask4 = task;
                                    String errorMessage = e.getErrorMessage();
                                    Intrinsics.checkNotNullExpressionValue(errorMessage, "e.errorMessage");
                                    aDownloadTask4.onDownloadError(aDownloadTask4, -1, errorMessage);
                                }

                                @Override // com.ss.android.socialbase.downloader.depend.IDownloadListener
                                public final void onRetry(DownloadInfo entity, BaseException e) {
                                    Intrinsics.checkNotNullParameter(entity, "entity");
                                    Intrinsics.checkNotNullParameter(e, "e");
                                    ADownloadTask aDownloadTask4 = task;
                                    aDownloadTask4.onDownloadAction(aDownloadTask4, "retry", null);
                                }

                                @Override // com.ss.android.socialbase.downloader.depend.IDownloadListener
                                public final void onRetryDelay(DownloadInfo entity, BaseException e) {
                                    Intrinsics.checkNotNullParameter(entity, "entity");
                                    Intrinsics.checkNotNullParameter(e, "e");
                                    ADownloadTask aDownloadTask4 = task;
                                    aDownloadTask4.onDownloadAction(aDownloadTask4, "retry_delay", null);
                                }
                            };
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("dl_save_path:");
                            ADownloadTask aDownloadTask4 = this.LIZIZ;
                            if (aDownloadTask4 != null) {
                                savePath = aDownloadTask4.getSavePath();
                            } else {
                                savePath = null;
                            }
                            sb2.append(savePath);
                            StringBuilderCache.release(sb2);
                            DownloadTask downloadTaskWith = BaseDownloader.with(this.LIZJ);
                            downloadTaskWith.url(task.getUrl());
                            downloadTaskWith.name(task.getFileName());
                            downloadTaskWith.md5(task.getMd5());
                            downloadTaskWith.savePath(task.getSavePath());
                            downloadTaskWith.retryCount(5);
                            downloadTaskWith.setCacheLifeTimeMax(1209600L);
                            downloadTaskWith.monitorScene("miniapp");
                            downloadTaskWith.mimeType("mime_type_plugin");
                            downloadTaskWith.backUpUrls(task.getBackUpUrls());
                            downloadTaskWith.subThreadListener(iDownloadListener);
                            downloadTaskWith.force(task.isForce());
                            if (task.getExtraHeaders() != null) {
                                ArrayList arrayList = new ArrayList();
                                if (task.getExtraHeaders() != null) {
                                    LinkedHashMap<String, String> extraHeaders = task.getExtraHeaders();
                                    Intrinsics.checkNotNull(extraHeaders);
                                    for (Map.Entry<String, String> entry : extraHeaders.entrySet()) {
                                        String key = entry.getKey();
                                        Intrinsics.checkNotNullExpressionValue(key, "entry.key");
                                        String value = entry.getValue();
                                        Intrinsics.checkNotNullExpressionValue(value, "entry.value");
                                        arrayList.add(new HttpHeader(key, value));
                                        downloadTaskWith.extraHeaders(arrayList);
                                    }
                                }
                            }
                            int iDownload = downloadTaskWith.download();
                            this.LIZ = iDownload;
                            if (iDownload != -100000) {
                                return true;
                            }
                            return false;
                        }
                    }
                    return false;
                }
            };
            String str6 = parcelDownloadData.a;
            String str7 = parcelDownloadData.c;
            Intrinsics.checkNotNull(str7);
            String str8 = parcelDownloadData.b;
            List<String> list3 = parcelDownloadData.e;
            List<String> list4 = parcelDownloadData.f;
            c494910JMg3.getClass();
            aDownloadTaskLIZ = C494910JMg.LIZ(r4, str6, str7, str8, list3, list4);
        }
        aDownloadTaskLIZ.setCallback(interfaceC494980JMn);
        mController.LIZ(aDownloadTaskLIZ);
    }
}
