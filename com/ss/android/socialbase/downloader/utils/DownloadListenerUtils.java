package com.ss.android.socialbase.downloader.utils;

import android.util.Pair;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.socialbase.downloader.constants.DownloadStatus;
import com.ss.android.socialbase.downloader.constants.ListenerType;
import com.ss.android.socialbase.downloader.depend.AbsDownloadListener;
import com.ss.android.socialbase.downloader.depend.IDownloadExtListener;
import com.ss.android.socialbase.downloader.depend.IDownloadListener;
import com.ss.android.socialbase.downloader.exception.BaseException;
import com.ss.android.socialbase.downloader.model.DownloadInfo;
import com.ss.android.socialbase.downloader.model.DownloadTask;
import com.ss.android.socialbase.downloader.service.DownloadServiceManager;
import com.ss.android.socialbase.downloader.service.IDownloadGlobalThrottleService;
import java.util.List;
import java.util.Map;

/* loaded from: classes35.dex */
public class DownloadListenerUtils {
    public static void removeCallback(DownloadTask downloadTask, ListenerType listenerType, IDownloadListener iDownloadListener) {
        if (downloadTask != null) {
            downloadTask.removeCallback(listenerType, iDownloadListener);
        }
    }

    public static void notifyReceiveHeader(Map<Integer, IDownloadListener> map, DownloadInfo downloadInfo, List<Pair<String, String>> list) {
        notifyReceive(2, map, downloadInfo, 0L, null, 0, list, null);
    }

    public static void notifyReceiveRequestLog(Map<Integer, IDownloadListener> map, DownloadInfo downloadInfo, String str) {
        notifyReceive(3, map, downloadInfo, 0L, null, 0, null, str);
    }

    public static void notifyReceiveData(Map<Integer, IDownloadListener> map, DownloadInfo downloadInfo, byte[] bArr, int i) {
        notifyReceive(1, map, downloadInfo, 0L, bArr, i, null, null);
    }

    public static void notifyReceiveSegmentData(Map<Integer, IDownloadListener> map, DownloadInfo downloadInfo, long j, byte[] bArr, int i) {
        notifyReceive(4, map, downloadInfo, j, bArr, i, null, null);
    }

    public static void notifyCancelListener(DownloadTask downloadTask, DownloadInfo downloadInfo, Map<Integer, IDownloadListener> map, ListenerType listenerType, boolean z) {
        if (z) {
            for (IDownloadListener iDownloadListener : map.values()) {
                if (iDownloadListener != null) {
                    iDownloadListener.onCanceled(downloadInfo);
                    downloadTask.removeCallback(listenerType, iDownloadListener);
                }
            }
            return;
        }
        synchronized (map) {
            for (IDownloadListener iDownloadListener2 : map.values()) {
                if (iDownloadListener2 != null) {
                    iDownloadListener2.onCanceled(downloadInfo);
                    downloadTask.removeCallback(listenerType, iDownloadListener2);
                }
            }
        }
    }

    public static void notifyListener(int i, Map<Integer, IDownloadListener> map, boolean z, DownloadInfo downloadInfo, BaseException baseException, ListenerType listenerType, DownloadTask downloadTask) {
        if (z && map != null) {
            try {
                if (map.size() > 0) {
                    for (IDownloadListener iDownloadListener : map.values()) {
                        if (i == -7 || i == -4 || i == -3 || i == -2 || i == -1) {
                            ((IDownloadGlobalThrottleService) DownloadServiceManager.getService(IDownloadGlobalThrottleService.class)).end(downloadTask);
                        }
                        if (iDownloadListener != null) {
                            if (i != 1) {
                                if (i != 2) {
                                    if (i != 4) {
                                        if (i != 5) {
                                            if (i != 6) {
                                                if (i != 11) {
                                                    switch (i) {
                                                        case DownloadStatus.INTERCEPT /* -7 */:
                                                            if (iDownloadListener instanceof AbsDownloadListener) {
                                                                ((AbsDownloadListener) iDownloadListener).onIntercept(downloadInfo);
                                                                removeCallback(downloadTask, listenerType, iDownloadListener);
                                                                break;
                                                            } else {
                                                                break;
                                                            }
                                                        case DownloadStatus.FIRST_SUCCESS /* -6 */:
                                                            iDownloadListener.onFirstSuccess(downloadInfo);
                                                            break;
                                                        case DownloadStatus.PAUSED_BY_DB_INIT /* -5 */:
                                                        case -2:
                                                            iDownloadListener.onPause(downloadInfo);
                                                            removeCallback(downloadTask, listenerType, iDownloadListener);
                                                            break;
                                                        case DownloadStatus.CANCELED /* -4 */:
                                                            iDownloadListener.onCanceled(downloadInfo);
                                                            removeCallback(downloadTask, listenerType, iDownloadListener);
                                                            break;
                                                        case -3:
                                                            iDownloadListener.onSuccessed(downloadInfo);
                                                            removeCallback(downloadTask, listenerType, iDownloadListener);
                                                            break;
                                                        case -1:
                                                            iDownloadListener.onFailed(downloadInfo, baseException);
                                                            removeCallback(downloadTask, listenerType, iDownloadListener);
                                                            break;
                                                    }
                                                } else if (iDownloadListener instanceof IDownloadExtListener) {
                                                    ((IDownloadExtListener) iDownloadListener).onWaitingDownloadCompleteHandler(downloadInfo);
                                                }
                                            } else {
                                                iDownloadListener.onFirstStart(downloadInfo);
                                            }
                                        } else {
                                            iDownloadListener.onRetry(downloadInfo, baseException);
                                        }
                                    } else {
                                        iDownloadListener.onProgress(downloadInfo);
                                    }
                                } else {
                                    iDownloadListener.onStart(downloadInfo);
                                }
                            } else {
                                iDownloadListener.onPrepare(downloadInfo);
                            }
                        }
                    }
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.soc26.dow.ut.DownloadListenerUtils", "notifyListener", "java/lang/Throwable", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
            }
        }
    }

    public static void notifyReceive(int i, Map<Integer, IDownloadListener> map, DownloadInfo downloadInfo, long j, byte[] bArr, int i2, List<Pair<String, String>> list, String str) {
        if (map != null) {
            try {
                if (map.size() > 0) {
                    for (IDownloadListener iDownloadListener : map.values()) {
                        if (iDownloadListener != null && (iDownloadListener instanceof AbsDownloadListener)) {
                            if (i != 1) {
                                if (i != 2) {
                                    if (i != 3) {
                                        if (i == 4) {
                                            ((AbsDownloadListener) iDownloadListener).onReceiveSegmentData(downloadInfo, j, bArr, i2);
                                        }
                                    } else {
                                        ((AbsDownloadListener) iDownloadListener).onReceiveRequestLog(downloadInfo, str);
                                    }
                                } else {
                                    ((AbsDownloadListener) iDownloadListener).onReceiveHeader(downloadInfo, list);
                                }
                            } else {
                                ((AbsDownloadListener) iDownloadListener).onReceiveData(downloadInfo, bArr, i2);
                            }
                        }
                    }
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.soc26.dow.ut.DownloadListenerUtils", "notifyReceive", "java/lang/Throwable", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
            }
        }
    }
}
