package com.ss.android.ugc.aweme.feed.danmaku.utils;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.keva.Keva;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.socialbase.downloader.depend.AbsDownloadListener;
import com.ss.android.socialbase.downloader.exception.BaseException;
import com.ss.android.socialbase.downloader.model.DownloadInfo;
import com.ss.android.ugc.aweme.download.component_api.AbsDownloadTask;
import com.ss.android.ugc.aweme.download.component_api.DownloadScene;
import com.ss.android.ugc.aweme.download.component_api.DownloadServiceManager;
import com.ss.android.ugc.aweme.download.component_api.service.IDownloadService;
import java.io.File;
import java.io.IOException;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.jvm.internal.ALambdaS116S0101000_12;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import kotlinx.coroutines.CancellableContinuation;
import kotlinx.coroutines.CancellableContinuationImpl;

/* loaded from: classes5.dex */
public final class DanmakuFileDownloader {
    public static final Keva LIZ;

    static {
        Keva kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo("danmaku_downloader", 0);
        Intrinsics.checkNotNullExpressionValue(kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo, "getRepo(...)");
        LIZ = kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo;
    }

    public static Object LIZ(String str, File file, String str2, Continuation continuation) {
        final CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(IntrinsicsKt__IntrinsicsJvmKt.intercepted(continuation), 1);
        cancellableContinuationImpl.initCancellability();
        IDownloadService downloadService = DownloadServiceManager.INSTANCE.getDownloadService();
        AbsDownloadTask absDownloadTaskWith = downloadService.with(str);
        absDownloadTaskWith.savePath(file.getParent());
        if (str2 != null && (true ^ StringsKt__StringsKt.isBlank(str2))) {
            absDownloadTaskWith.LIZLLL(str2);
        }
        absDownloadTaskWith.name(file.getName());
        absDownloadTaskWith.needCommonParams(false);
        absDownloadTaskWith.mainThreadListener(new AbsDownloadListener() { // from class: X.0KfW
            @Override // com.ss.android.socialbase.downloader.depend.AbsDownloadListener, com.ss.android.socialbase.downloader.depend.IDownloadListener
            public final void onSuccessed(DownloadInfo downloadInfo) {
                super.onSuccessed(downloadInfo);
                try {
                    CancellableContinuation<DownloadInfo> cancellableContinuation = cancellableContinuationImpl;
                    Result.m1866constructorimpl(downloadInfo);
                    cancellableContinuation.resumeWith(downloadInfo);
                } catch (IllegalStateException e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.dan.ut.DanmakuFileDownloader$downloadFile$2$taskId$2", "osuc3", "java/lang/IllegalStateException", ProfileManager.VERSION);
                }
            }

            @Override // com.ss.android.socialbase.downloader.depend.AbsDownloadListener, com.ss.android.socialbase.downloader.depend.IDownloadListener
            public final void onFailed(DownloadInfo downloadInfo, BaseException baseException) {
                super.onFailed(downloadInfo, baseException);
                try {
                    CancellableContinuation<DownloadInfo> cancellableContinuation = cancellableContinuationImpl;
                    Throwable iOException = baseException;
                    if (baseException == null) {
                        iOException = new IOException("Download failed");
                    }
                    Object objCreateFailure = ResultKt.createFailure(iOException);
                    Result.m1866constructorimpl(objCreateFailure);
                    cancellableContinuation.resumeWith(objCreateFailure);
                } catch (IllegalStateException e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.dan.ut.DanmakuFileDownloader$downloadFile$2$taskId$2", "ofai", "java/lang/IllegalStateException", ProfileManager.VERSION);
                }
            }
        });
        absDownloadTaskWith.monitorScene("danmaku");
        cancellableContinuationImpl.invokeOnCancellation(new ALambdaS116S0101000_12(downloadService, absDownloadTaskWith.download(DownloadScene.DEFAULT), 9));
        Object result = cancellableContinuationImpl.getResult();
        if (result == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return result;
    }
}
