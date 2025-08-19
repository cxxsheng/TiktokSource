package com.bytedance.forest.pollyfill;

import com.bytedance.forest.model.ErrorInfo;
import com.bytedance.forest.model.Response;
import com.bytedance.forest.pollyfill.FetchTask;
import com.bytedance.geckox.logger.GeckoLogger;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.socialbase.downloader.depend.AbsDownloadListener;
import com.ss.android.socialbase.downloader.exception.BaseException;
import com.ss.android.socialbase.downloader.exception.DownloadHttpException;
import com.ss.android.socialbase.downloader.model.DownloadInfo;
import java.io.File;
import java.io.IOException;
import java.util.Map;
import java.util.concurrent.CountDownLatch;
import kotlin.jvm.internal.ALambdaS862S0100000_31;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes26.dex */
public final class DownloadDepender$fetchFile$absDownloadListener$1 extends AbsDownloadListener {
    public final /* synthetic */ DownloadDepender a;
    public final /* synthetic */ Ref.ObjectRef b;
    public final /* synthetic */ Response c;
    public final /* synthetic */ File d;
    public final /* synthetic */ FetchTask e;
    public final /* synthetic */ CountDownLatch f;
    public final /* synthetic */ String g;

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.socialbase.downloader.depend.AbsDownloadListener, com.ss.android.socialbase.downloader.depend.IDownloadListener
    public final void onCanceled(DownloadInfo downloadInfo) {
        T tValueOf;
        super.onCanceled(downloadInfo);
        Ref.ObjectRef objectRef = this.b;
        if (downloadInfo != null) {
            tValueOf = Integer.valueOf(downloadInfo.getId());
        } else {
            tValueOf = 0;
        }
        objectRef.element = tValueOf;
        this.e.LIZ();
        this.f.countDown();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.socialbase.downloader.depend.AbsDownloadListener
    public final void onIntercept(DownloadInfo downloadInfo) {
        T tValueOf;
        super.onIntercept(downloadInfo);
        Ref.ObjectRef objectRef = this.b;
        if (downloadInfo != null) {
            tValueOf = Integer.valueOf(downloadInfo.getId());
        } else {
            tValueOf = 0;
        }
        objectRef.element = tValueOf;
        FetchTask fetchTask = this.e;
        fetchTask.getClass();
        fetchTask.LIZ = FetchTask.State.INTERCEPT;
        fetchTask.LIZLLL = null;
        this.f.countDown();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.socialbase.downloader.depend.AbsDownloadListener, com.ss.android.socialbase.downloader.depend.IDownloadListener
    public final void onPause(DownloadInfo downloadInfo) {
        T tValueOf;
        super.onPause(downloadInfo);
        Ref.ObjectRef objectRef = this.b;
        if (downloadInfo != null) {
            tValueOf = Integer.valueOf(downloadInfo.getId());
        } else {
            tValueOf = 0;
        }
        objectRef.element = tValueOf;
        this.e.LIZJ();
        this.a.LIZ.LJI.LIZIZ(3, "res-downloaderdepend", false, null, "", new ALambdaS862S0100000_31(this, 112));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.socialbase.downloader.depend.AbsDownloadListener, com.ss.android.socialbase.downloader.depend.IDownloadListener
    public final void onStart(DownloadInfo downloadInfo) {
        T tValueOf;
        super.onStart(downloadInfo);
        Ref.ObjectRef objectRef = this.b;
        if (downloadInfo != null) {
            tValueOf = Integer.valueOf(downloadInfo.getId());
        } else {
            tValueOf = 0;
        }
        objectRef.element = tValueOf;
        this.a.LIZ.LIZIZ(null, new String[]{"cdn_download_internal_start"});
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.socialbase.downloader.depend.AbsDownloadListener, com.ss.android.socialbase.downloader.depend.IDownloadListener
    public final void onSuccessed(DownloadInfo downloadInfo) {
        T tValueOf;
        super.onSuccessed(downloadInfo);
        Ref.ObjectRef objectRef = this.b;
        if (downloadInfo != null) {
            tValueOf = Integer.valueOf(downloadInfo.getId());
        } else {
            tValueOf = 0;
        }
        objectRef.element = tValueOf;
        if (this.a.LIZLLL(this.c, this.d)) {
            this.a.LIZ.LIZIZ(null, new String[]{"cdn_download_finish"});
            this.a.LIZJ(this.c, this.e, downloadInfo);
        } else {
            this.e.LIZIZ(new IOException("fetch succeeded but file not exists"), true);
        }
        this.f.countDown();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.socialbase.downloader.depend.AbsDownloadListener, com.ss.android.socialbase.downloader.depend.IDownloadListener
    public final void onFailed(DownloadInfo downloadInfo, BaseException baseException) {
        T tValueOf;
        super.onFailed(downloadInfo, baseException);
        Ref.ObjectRef objectRef = this.b;
        Map<String, String> httpHeaders = null;
        if (downloadInfo != null) {
            tValueOf = Integer.valueOf(downloadInfo.getId());
        } else {
            tValueOf = 0;
        }
        objectRef.element = tValueOf;
        if (baseException != null) {
            this.c.getErrorInfo().LIZIZ = baseException.getErrorCode();
            if (baseException instanceof DownloadHttpException) {
                this.c.getErrorInfo().LIZJ = ((DownloadHttpException) baseException).getHttpStatusCode();
            }
            ErrorInfo errorInfo = this.c.getErrorInfo();
            String errorMessage = baseException.getErrorMessage();
            Intrinsics.checkExpressionValueIsNotNull(errorMessage, "errorMessage");
            errorInfo.LJIIJ = errorMessage;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("download failed, httpHeaders:");
        if (downloadInfo != null) {
            httpHeaders = downloadInfo.getHttpHeaders();
        }
        sb.append(httpHeaders);
        GeckoLogger.LIZLLL("res-downloaderdepend", StringBuilderCache.release(sb), baseException);
        FetchTask fetchTask = this.e;
        Throwable exc = baseException;
        if (baseException == null) {
            exc = new Exception();
        }
        fetchTask.LIZIZ(exc, true);
        this.f.countDown();
    }

    public DownloadDepender$fetchFile$absDownloadListener$1(DownloadDepender downloadDepender, Ref.ObjectRef objectRef, Response response, File file, FetchTask fetchTask, CountDownLatch countDownLatch, String str) {
        this.a = downloadDepender;
        this.b = objectRef;
        this.c = response;
        this.d = file;
        this.e = fetchTask;
        this.f = countDownLatch;
        this.g = str;
    }
}
