package com.ss.android.ugc.aweme.tools.mvtemplate.cutsame;

import X.C0HJ8;
import X.C0RK7;
import X.C1787240wV5;
import X.C1G59;
import Y.ARunnableS9S1201000_35;
import android.content.Context;
import android.content.Intent;
import com.GlobalProxyLancet;
import com.bytedance.helios.statichook.lifecycle.ServiceLifecycleHook;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import com.ss.android.socialbase.downloader.depend.AbsDownloadListener;
import com.ss.android.socialbase.downloader.depend.IDownloadDepend;
import com.ss.android.socialbase.downloader.downloader.BaseDownloader;
import com.ss.android.socialbase.downloader.exception.BaseException;
import com.ss.android.socialbase.downloader.model.DownloadInfo;
import com.ss.android.socialbase.downloader.model.DownloadTask;
import com.ss.android.ugc.aweme.compliance.business.ComplianceBusinessServiceImpl;
import com.ss.android.ugc.aweme.lancet.JatoBoostLancet;
import com.ss.android.ugc.aweme.video.experiment.PlayerJatoHelper;
import com.ss.android.ugc.cut_downloader.AbsDownloadService;
import java.io.File;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes35.dex */
public final class CutSameSdkDownloadService extends AbsDownloadService {
    public final Map<String, Integer> d = new LinkedHashMap();

    @Override // com.ss.android.ugc.cut_downloader.AbsDownloadService, android.app.Service, android.content.ContextWrapper
    public final void attachBaseContext(Context context) {
        if (!AppMonitor.INSTANCE.isAppBackground() && JatoBoostLancet.isEnable("serviceAttachBaseContext")) {
            PlayerJatoHelper.onStartService();
        }
        super.attachBaseContext(context);
    }

    @Override // com.ss.android.ugc.cut_downloader.AbsDownloadService
    public final void LIZ(String url, final C1787240wV5 callback) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(callback, "callback");
        if (url.length() == 0) {
            C1G59.LJI(C0RK7.LIZIZ, "download zip url is empty");
            if (Intrinsics.areEqual(url, callback.LIZ)) {
                AbsDownloadService absDownloadService = callback.LIZLLL;
                absDownloadService.a.post(new ARunnableS9S1201000_35(-999, url, callback, absDownloadService, 1));
                return;
            }
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getCacheDir(this).getAbsolutePath());
        sb.append("/cutsamezip");
        String strRelease = StringBuilderCache.release(sb);
        new File(strRelease).mkdirs();
        StringBuilder sb2 = StringBuilderCache.get();
        String strLIZIZ = C0HJ8.LIZIZ(url);
        if (strLIZIZ == null) {
            strLIZIZ = String.valueOf(System.currentTimeMillis());
        }
        sb2.append(strLIZIZ);
        sb2.append(".zip");
        String strRelease2 = StringBuilderCache.release(sb2);
        DownloadTask downloadTaskWith = BaseDownloader.with(this);
        downloadTaskWith.url(url);
        downloadTaskWith.name(strRelease2);
        downloadTaskWith.savePath(strRelease);
        downloadTaskWith.monitorScene("CutSameSdkDownload");
        downloadTaskWith.setCacheLifeTimeMax(1209600L);
        downloadTaskWith.depend(new IDownloadDepend() { // from class: X.11dm
            @Override // com.ss.android.socialbase.downloader.depend.IDownloadDepend
            public final void monitorLogSend(DownloadInfo downloadInfo, BaseException baseException, int i) {
            }
        });
        downloadTaskWith.subThreadListener(new AbsDownloadListener(this) { // from class: X.11dl
            @Override // com.ss.android.socialbase.downloader.depend.AbsDownloadListener, com.ss.android.socialbase.downloader.depend.IDownloadListener
            public final void onSuccessed(DownloadInfo downloadInfo) {
                if (downloadInfo != null) {
                    C1787240wV5 c1787240wV5 = callback;
                    String url2 = downloadInfo.getUrl();
                    Intrinsics.checkNotNullExpressionValue(url2, "getUrl(...)");
                    String targetFilePath = downloadInfo.getTargetFilePath();
                    Intrinsics.checkNotNullExpressionValue(targetFilePath, "getTargetFilePath(...)");
                    c1787240wV5.LIZ(url2, targetFilePath);
                }
            }

            @Override // com.ss.android.socialbase.downloader.depend.AbsDownloadListener, com.ss.android.socialbase.downloader.depend.IDownloadListener
            public final void onFailed(DownloadInfo downloadInfo, BaseException baseException) {
                int errorCode;
                if (downloadInfo != null) {
                    C1787240wV5 c1787240wV5 = callback;
                    String url2 = downloadInfo.getUrl();
                    Intrinsics.checkNotNullExpressionValue(url2, "getUrl(...)");
                    if (baseException != null) {
                        errorCode = baseException.getErrorCode();
                    } else {
                        errorCode = -1;
                    }
                    c1787240wV5.getClass();
                    if (Intrinsics.areEqual(url2, c1787240wV5.LIZ)) {
                        AbsDownloadService absDownloadService2 = c1787240wV5.LIZLLL;
                        absDownloadService2.a.post(new ARunnableS9S1201000_35(errorCode, url2, c1787240wV5, absDownloadService2, 1));
                    }
                }
            }
        });
        this.d.put(url, Integer.valueOf(downloadTaskWith.download()));
    }

    @Override // com.ss.android.ugc.cut_downloader.AbsDownloadService, android.app.Service
    public final int onStartCommand(Intent intent, int i, int i2) {
        ServiceLifecycleHook.onStartCommand(this, intent, i, i2);
        int iOnStartCommand = super.onStartCommand(intent, i, i2);
        if (ComplianceBusinessServiceImpl.LIZ().isNeedHookService(CutSameSdkDownloadService.class.getName())) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(CutSameSdkDownloadService.class.getName());
            sb.append("： hook onStartCommand, return START_NOT_STICKY");
            ALog.i("KeepAliveLancet", StringBuilderCache.release(sb));
            return 2;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(CutSameSdkDownloadService.class.getName());
        sb2.append("： didn't hook onStartCommand");
        ALog.i("KeepAliveLancet", StringBuilderCache.release(sb2));
        return iOnStartCommand;
    }
}
