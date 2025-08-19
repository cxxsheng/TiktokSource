package com.bytedance.ies.bullet.kit.web.download;

import android.app.Application;
import android.net.Uri;
import android.text.TextUtils;
import android.webkit.WebResourceResponse;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.kit.resourceloader.ResourceLoader;
import com.bytedance.ies.bullet.kit.resourceloader.ResourceLoaderUtils;
import com.bytedance.ies.bullet.service.base.BulletLogger;
import com.bytedance.ies.bullet.service.base.api.LogLevel;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.socialbase.downloader.downloader.Downloader;
import com.ss.android.socialbase.downloader.model.DownloadInfo;
import com.ss.android.socialbase.downloader.model.DownloadTask;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import java.io.File;
import java.io.FileInputStream;
import java.lang.reflect.Method;
import java.util.HashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.io.FilesKt__UtilsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS329S0000000_31;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes26.dex */
public final class WebResourceDownloader {
    public static final Method LIZJ;
    public static final Lazy<WebResourceDownloader> LIZLLL;
    public final Application LIZ;
    public final File LIZIZ;

    public WebResourceDownloader() {
        File file;
        Application application = ResourceLoader.INSTANCE.getApplication();
        this.LIZ = application;
        if (application != null) {
            file = new File(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getCacheDir(application), "bullet_web_resource_offline");
            file.mkdirs();
        } else {
            file = null;
        }
        this.LIZIZ = file;
    }

    static {
        Object objCreateFailure;
        try {
            objCreateFailure = DownloadTask.class.getDeclaredMethod("setCacheLifeTimeMax", Long.TYPE);
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ie.bul.ki.web.do.web27", "<clinit>", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (Result.m1872isFailureimpl(objCreateFailure)) {
            objCreateFailure = null;
        }
        LIZJ = (Method) objCreateFailure;
        LIZLLL = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.SYNCHRONIZED, (Function0) AFLambdaS329S0000000_31.get$arr$(153));
    }

    public static String LIZIZ(String url) {
        String encodedPath;
        String extension;
        Intrinsics.checkNotNullParameter(url, "url");
        Uri uri = Uri.parse(url);
        if (!uri.isHierarchical()) {
            BulletLogger bulletLogger = BulletLogger.INSTANCE;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("WebResourceDownloader: url=");
            sb.append(url);
            sb.append(" isn't hierarchical");
            bulletLogger.printLog(StringBuilderCache.release(sb), LogLevel.I, "XPreload");
            return null;
        }
        ResourceLoaderUtils.INSTANCE.getClass();
        String strLIZLLL = ResourceLoaderUtils.LIZLLL(url);
        if (!uri.isHierarchical() || (encodedPath = uri.getEncodedPath()) == null || (extension = FilesKt__UtilsKt.getExtension(new File(encodedPath))) == null || !(!TextUtils.isEmpty(extension))) {
            return null;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(strLIZLLL);
        sb2.append('.');
        sb2.append(extension);
        return StringBuilderCache.release(sb2);
    }

    public final WebResourceResponse LIZ(String url) {
        String strLIZIZ;
        boolean z;
        String mimeType;
        Intrinsics.checkNotNullParameter(url, "url");
        File file = this.LIZIZ;
        if (file != null && (strLIZIZ = LIZIZ(url)) != null) {
            DownloadInfo downloadInfo = Downloader.getInstance(this.LIZ).getDownloadInfo(url, file.getPath());
            File file2 = new File(file, strLIZIZ);
            if (file2.exists() && !file2.isDirectory()) {
                if (downloadInfo != null && downloadInfo.getCacheExpiredTime() > 0 && System.currentTimeMillis() > downloadInfo.getCacheExpiredTime()) {
                    z = true;
                } else {
                    z = false;
                }
                if (!z) {
                    BulletLogger bulletLogger = BulletLogger.INSTANCE;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("WebResourceDownloader: get cache of url=");
                    sb.append(url);
                    sb.append(" from destination=");
                    sb.append(file2);
                    bulletLogger.printLog(StringBuilderCache.release(sb), LogLevel.I, "XPreload");
                    ResourceLoaderUtils resourceLoaderUtils = ResourceLoaderUtils.INSTANCE;
                    String path = file2.getPath();
                    Intrinsics.checkNotNullExpressionValue(path, "destination.path");
                    String mimeType2 = resourceLoaderUtils.getMimeType(path);
                    if (!TextUtils.isEmpty(mimeType2) || downloadInfo == null || (mimeType = downloadInfo.getMimeType()) == null) {
                        mimeType = mimeType2;
                    }
                    FileInputStream fileInputStream = new FileInputStream(file2);
                    try {
                        HashMap map = new HashMap();
                        map.put("Access-Control-Allow-Origin", "*");
                        if (Intrinsics.areEqual("font/ttf", mimeType)) {
                            return new WebResourceResponse(mimeType, "", CameraPositionSearchWaitTime.DEFAULT, "OK", map, fileInputStream);
                        }
                        WebResourceResponse webResourceResponse = new WebResourceResponse(mimeType, "", fileInputStream);
                        webResourceResponse.setResponseHeaders(map);
                        return webResourceResponse;
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.b.ie.bul.ki.web.do.web27", "lolocres1", "java/lang/Exception", ProfileManager.VERSION);
                        BulletLogger.INSTANCE.printLog("WebResourceDownloader: translate input to response failed", LogLevel.I, "XPreload");
                        return null;
                    }
                }
                return null;
            }
            return null;
        }
        return null;
    }
}
