package com.bytedance.sdk.openadsdk.api.plugin;

import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sdk.openadsdk.TTAdEvent;
import com.bytedance.sdk.openadsdk.api.plugin.aq;
import com.bytedance.sdk.openadsdk.api.plugin.q;
import com.ss.android.socialbase.downloader.depend.AbsDownloadListener;
import com.ss.android.socialbase.downloader.downloader.BaseDownloader;
import com.ss.android.socialbase.downloader.exception.BaseException;
import com.ss.android.socialbase.downloader.model.DownloadInfo;
import com.ss.android.socialbase.downloader.model.DownloadTask;
import com.xiaomi.mipush.sdk.Constants;
import java.io.File;
import java.util.List;

/* loaded from: classes3.dex */
public class fo {
    public static final String fo;
    public static final String yv;
    public static volatile fo z;
    public final Context b;
    public q.yv dz;
    public volatile boolean q;
    public final TTAdEvent rh = new aq.fo();

    private File fo() {
        return new File(yv(), fo);
    }

    private File z() {
        return new File(yv(), yv);
    }

    private File yv() {
        return this.b.getDir("tt_pangle_bykv_file", 0);
    }

    static {
        StringBuilder sb = StringBuilderCache.get();
        String str = File.separator;
        sb.append(str);
        sb.append("next");
        yv = StringBuilderCache.release(sb);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(str);
        sb2.append("tmp");
        fo = StringBuilderCache.release(sb2);
    }

    public fo(Context context) {
        this.b = context;
    }

    public static fo yv(Context context) {
        if (z == null) {
            synchronized (fo.class) {
                if (z == null) {
                    z = new fo(context);
                }
            }
        }
        return z;
    }

    public void yv(List<q.yv> list) {
        if (list != null && !list.isEmpty()) {
            boolean z2 = false;
            q.yv yvVar = list.get(0);
            this.dz = yvVar;
            if (TextUtils.isEmpty(yvVar.z)) {
                return;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append(this.dz.yv);
            sb.append(Constants.ACCEPT_TIME_SEPARATOR_SERVER);
            sb.append(this.dz.fo);
            sb.append(Constants.ACCEPT_TIME_SEPARATOR_SERVER);
            sb.append(this.dz.dz);
            sb.append(Constants.ACCEPT_TIME_SEPARATOR_SERVER);
            sb.append(this.dz.q);
            sb.append(".apk");
            String strRelease = StringBuilderCache.release(sb);
            File fileZ = z();
            File file = new File(fileZ, strRelease);
            if (file.exists()) {
                com.bytedance.sdk.openadsdk.api.fo.fo("FileDownloadTask", "Plugin file already exists.");
                this.dz.c = file.getAbsolutePath();
                q.yv yvVar2 = this.dz;
                if (yvVar2.fo < 5447) {
                    z2 = true;
                }
                yvVar2.xu = z2;
                yv(true, yvVar2.toString());
                return;
            }
            File fileFo = fo();
            if (!fileZ.exists()) {
                fileZ.mkdirs();
            }
            if (!fileFo.exists()) {
                fileFo.mkdirs();
            }
            yv(this.dz.z, fileZ.getAbsolutePath(), fileFo.getAbsolutePath(), strRelease);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void yv(boolean z2, String str) {
        Bundle bundle = new Bundle();
        bundle.putBoolean("success", z2);
        bundle.putString("config", str);
        this.rh.onEvent(1, bundle);
    }

    private void yv(String str, String str2, String str3, String str4) {
        if (this.q) {
            com.bytedance.sdk.openadsdk.api.fo.fo("FileDownloadTask", "Downloading...");
            return;
        }
        try {
            DownloadTask downloadTaskWith = BaseDownloader.with(this.b);
            downloadTaskWith.url(str);
            downloadTaskWith.tempPath(str3);
            downloadTaskWith.savePath(str2);
            downloadTaskWith.name(str4);
            downloadTaskWith.retryCount(2);
            downloadTaskWith.needRetryDelay(true);
            downloadTaskWith.subThreadListener(new AbsDownloadListener() { // from class: com.bytedance.sdk.openadsdk.api.plugin.fo.1
                @Override // com.ss.android.socialbase.downloader.depend.AbsDownloadListener, com.ss.android.socialbase.downloader.depend.IDownloadListener
                public void onCanceled(DownloadInfo downloadInfo) {
                    com.bytedance.sdk.openadsdk.api.fo.fo("FileDownloadTask", "Download task canceled.");
                    fo.this.q = false;
                }

                @Override // com.ss.android.socialbase.downloader.depend.AbsDownloadListener, com.ss.android.socialbase.downloader.depend.IDownloadListener
                public void onSuccessed(DownloadInfo downloadInfo) {
                    boolean z2;
                    com.bytedance.sdk.openadsdk.api.fo.fo("FileDownloadTask", "Download end.");
                    fo.this.dz.c = downloadInfo.getTargetFilePath();
                    q.yv yvVar = fo.this.dz;
                    if (fo.this.dz.fo < 5447) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    yvVar.xu = z2;
                    fo foVar = fo.this;
                    foVar.yv(true, foVar.dz.toString());
                    fo.this.q = false;
                }

                @Override // com.ss.android.socialbase.downloader.depend.AbsDownloadListener, com.ss.android.socialbase.downloader.depend.IDownloadListener
                public void onFailed(DownloadInfo downloadInfo, BaseException baseException) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("Download failed. ");
                    sb.append(baseException);
                    com.bytedance.sdk.openadsdk.api.fo.rh("FileDownloadTask", StringBuilderCache.release(sb));
                    fo foVar = fo.this;
                    foVar.yv(false, foVar.dz.toString());
                    fo.this.q = false;
                }
            });
            downloadTaskWith.download();
            com.bytedance.sdk.openadsdk.api.fo.fo("FileDownloadTask", "Download start.");
            this.q = true;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.sd.openadsdk.api.plu.fo", "yv", "java/lang/Throwable", ProfileManager.VERSION);
            com.bytedance.sdk.openadsdk.api.fo.rh("FileDownloadTask", "Download file error: " + th);
        }
    }
}
