package com.ss.android.socialbase.downloader.depend;

import android.util.Pair;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.socialbase.downloader.exception.BaseException;
import com.ss.android.socialbase.downloader.logger.Logger;
import com.ss.android.socialbase.downloader.model.DownloadInfo;
import java.util.List;

/* loaded from: classes35.dex */
public abstract class AbsDownloadListener implements IDownloadListener {
    public static final String TAG = "AbsDownloadListener";

    @Override // com.ss.android.socialbase.downloader.depend.IDownloadListener
    public void onCanceled(DownloadInfo downloadInfo) {
        if (Logger.debugScene(downloadInfo) && downloadInfo != null) {
            String str = TAG;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Name: ");
            sb.append(downloadInfo.getName());
            Logger.taskDebug(str, downloadInfo, "onCanceled", StringBuilderCache.release(sb));
        }
    }

    @Override // com.ss.android.socialbase.downloader.depend.IDownloadListener
    public void onFirstStart(DownloadInfo downloadInfo) {
        if (Logger.debugScene(downloadInfo) && downloadInfo != null) {
            String str = TAG;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Name: ");
            sb.append(downloadInfo.getName());
            Logger.taskDebug(str, downloadInfo, "onFirstStart", StringBuilderCache.release(sb));
        }
    }

    @Override // com.ss.android.socialbase.downloader.depend.IDownloadListener
    public void onFirstSuccess(DownloadInfo downloadInfo) {
        if (Logger.debugScene(downloadInfo) && downloadInfo != null) {
            String str = TAG;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Name: ");
            sb.append(downloadInfo.getName());
            Logger.taskDebug(str, downloadInfo, "onFirstSuccess", StringBuilderCache.release(sb));
        }
    }

    public void onIntercept(DownloadInfo downloadInfo) {
        if (Logger.debugScene(downloadInfo) && downloadInfo != null) {
            String str = TAG;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Name: ");
            sb.append(downloadInfo.getName());
            Logger.taskDebug(str, downloadInfo, "onIntercept", StringBuilderCache.release(sb));
        }
    }

    @Override // com.ss.android.socialbase.downloader.depend.IDownloadListener
    public void onPause(DownloadInfo downloadInfo) {
        if (Logger.debugScene(downloadInfo) && downloadInfo != null) {
            String str = TAG;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Name: ");
            sb.append(downloadInfo.getName());
            Logger.taskDebug(str, downloadInfo, "onPause", StringBuilderCache.release(sb));
        }
    }

    @Override // com.ss.android.socialbase.downloader.depend.IDownloadListener
    public void onPrepare(DownloadInfo downloadInfo) {
        if (Logger.debugScene(downloadInfo) && downloadInfo != null) {
            String str = TAG;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Name: ");
            sb.append(downloadInfo.getName());
            Logger.taskDebug(str, downloadInfo, "onPrepare", StringBuilderCache.release(sb));
        }
    }

    @Override // com.ss.android.socialbase.downloader.depend.IDownloadListener
    public void onStart(DownloadInfo downloadInfo) {
        if (Logger.debugScene(downloadInfo) && downloadInfo != null) {
            String str = TAG;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Name: ");
            sb.append(downloadInfo.getName());
            Logger.taskDebug(str, downloadInfo, "onStart", StringBuilderCache.release(sb));
        }
    }

    @Override // com.ss.android.socialbase.downloader.depend.IDownloadListener
    public void onSuccessed(DownloadInfo downloadInfo) {
        if (Logger.debugScene(downloadInfo) && downloadInfo != null) {
            String str = TAG;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Name: ");
            sb.append(downloadInfo.getName());
            sb.append(" ");
            sb.append(downloadInfo.isSuccessByCache());
            Logger.taskDebug(str, downloadInfo, "onSuccessed", StringBuilderCache.release(sb));
        }
    }

    @Override // com.ss.android.socialbase.downloader.depend.IDownloadListener
    public void onProgress(DownloadInfo downloadInfo) {
        if (Logger.debugScene(downloadInfo) && downloadInfo != null && downloadInfo.getTotalBytes() != 0) {
            Logger.taskDebug(TAG, downloadInfo.getId(), "onProgress", String.format("Name: %s %.2f%%", downloadInfo.getName(), Float.valueOf((downloadInfo.getCurBytes() / downloadInfo.getTotalBytes()) * 100.0f)));
        }
    }

    @Override // com.ss.android.socialbase.downloader.depend.IDownloadListener
    public void onFailed(DownloadInfo downloadInfo, BaseException baseException) {
        String errorMessage;
        if (Logger.debugScene(downloadInfo) && downloadInfo != null) {
            String str = TAG;
            Object[] objArr = new Object[2];
            objArr[0] = downloadInfo.getName();
            if (baseException != null) {
                errorMessage = baseException.getErrorMessage();
            } else {
                errorMessage = "unkown";
            }
            objArr[1] = errorMessage;
            Logger.taskDebug(str, downloadInfo, "onFailed", String.format("Name: %s because of : %s", objArr));
        }
    }

    public void onReceiveHeader(DownloadInfo downloadInfo, List<Pair<String, String>> list) {
        if (Logger.debugScene(downloadInfo) && downloadInfo != null) {
            String str = TAG;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Name: ");
            sb.append(downloadInfo.getName());
            sb.append(" header:");
            sb.append(list);
            Logger.taskDebug(str, downloadInfo, "onReceiveHeader", StringBuilderCache.release(sb));
        }
    }

    public void onReceiveRequestLog(DownloadInfo downloadInfo, String str) {
        if (Logger.debugScene(downloadInfo) && downloadInfo != null) {
            String str2 = TAG;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Name: ");
            sb.append(downloadInfo.getName());
            sb.append(" requestLog:");
            sb.append(str);
            Logger.taskDebug(str2, downloadInfo, "onReceiveRequestLog", StringBuilderCache.release(sb));
        }
    }

    @Override // com.ss.android.socialbase.downloader.depend.IDownloadListener
    public void onRetry(DownloadInfo downloadInfo, BaseException baseException) {
        String errorMessage;
        if (Logger.debugScene(downloadInfo) && downloadInfo != null) {
            String str = TAG;
            Object[] objArr = new Object[2];
            objArr[0] = downloadInfo.getName();
            if (baseException != null) {
                errorMessage = baseException.getErrorMessage();
            } else {
                errorMessage = "unkown";
            }
            objArr[1] = errorMessage;
            Logger.taskDebug(str, downloadInfo, "onRetry", String.format("Name: %s because of : %s", objArr));
        }
    }

    @Override // com.ss.android.socialbase.downloader.depend.IDownloadListener
    public void onRetryDelay(DownloadInfo downloadInfo, BaseException baseException) {
        String errorMessage;
        if (Logger.debugScene(downloadInfo) && downloadInfo != null) {
            String str = TAG;
            Object[] objArr = new Object[2];
            objArr[0] = downloadInfo.getName();
            if (baseException != null) {
                errorMessage = baseException.getErrorMessage();
            } else {
                errorMessage = "unkown";
            }
            objArr[1] = errorMessage;
            Logger.taskDebug(str, downloadInfo, "onRetryDelay", String.format("Name: %s because of : %s", objArr));
        }
    }

    public void onReceiveData(DownloadInfo downloadInfo, byte[] bArr, int i) {
        if (Logger.debugScene(downloadInfo) && downloadInfo != null) {
            String str = TAG;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Name: ");
            sb.append(downloadInfo.getName());
            sb.append(" data len:");
            sb.append(i);
            Logger.taskDebug(str, downloadInfo, "onReceiveData", StringBuilderCache.release(sb));
        }
    }

    public void onReceiveSegmentData(DownloadInfo downloadInfo, long j, byte[] bArr, int i) {
        if (Logger.debugScene(downloadInfo) && downloadInfo != null) {
            String str = TAG;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Name: ");
            sb.append(downloadInfo.getName());
            sb.append("offset:");
            sb.append(j);
            sb.append(" data len:");
            sb.append(i);
            Logger.taskDebug(str, downloadInfo, "onReceiveSegmentData", StringBuilderCache.release(sb));
        }
    }
}
