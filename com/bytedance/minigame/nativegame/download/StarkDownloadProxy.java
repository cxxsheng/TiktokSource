package com.bytedance.minigame.nativegame.download;

import X.C472370IXo;
import X.C481000Imt;
import android.app.Application;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.minigame.merge.appbase.base.info.HostAppInfoUtil;
import com.minigame.merge.miniapphost.ubasicbase.stark.download.impl.ParcelDownloadData;
import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class StarkDownloadProxy {
    public static final Companion Companion = new Companion();
    public boolean canIUse;
    public String mAppId;
    public String mAppName;
    public Application mApplicationContext;
    public boolean mCanIUseService;
    public String mIconUrl;
    public StarkDownloadListenerProxy mListener;
    public ParcelDownloadData mParcelDownloadData;
    public SCDownloaderForeground mSCDownloaderForeground;
    public String mScheme;
    public String mVersionType;
    public boolean useService;

    public static final class Companion {
    }

    public final StarkDownloadListenerProxy getMListener() {
        return this.mListener;
    }

    public final ParcelDownloadData getMParcelDownloadData() {
        ParcelDownloadData parcelDownloadData = this.mParcelDownloadData;
        if (parcelDownloadData != null) {
            return parcelDownloadData;
        }
        Intrinsics.throwUninitializedPropertyAccessException("mParcelDownloadData");
        return null;
    }

    public final void setMListener(StarkDownloadListenerProxy starkDownloadListenerProxy) {
        this.mListener = starkDownloadListenerProxy;
    }

    public final void setMParcelDownloadData(ParcelDownloadData parcelDownloadData) {
        Intrinsics.checkNotNullParameter(parcelDownloadData, "<set-?>");
        this.mParcelDownloadData = parcelDownloadData;
    }

    public final void startServiceDownload(String loadType) {
        Intrinsics.checkNotNullParameter(loadType, "loadType");
        if (Intrinsics.areEqual(loadType, "preload")) {
            BdpLogger.d("StarkDownloadProxy", "startServiceDownload stop preload");
        } else {
            BdpLogger.d("StarkDownloadProxy", "onServiceDownloadEvent");
        }
    }

    public final void download(ParcelDownloadData parcelDownloadData, StarkDownloadListenerProxy callback) {
        Intrinsics.checkNotNullParameter(parcelDownloadData, "parcelDownloadData");
        Intrinsics.checkNotNullParameter(callback, "callback");
        setMParcelDownloadData(parcelDownloadData);
        SCDownloaderForeground sCDownloaderForeground = this.mSCDownloaderForeground;
        if (sCDownloaderForeground == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mSCDownloaderForeground");
            sCDownloaderForeground = null;
        }
        sCDownloaderForeground.startDownload(getMParcelDownloadData(), callback);
    }

    public final void startDownload(String url, String saveDirs, String fileName, String md5, StarkDownloadListenerProxy callback) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(saveDirs, "saveDirs");
        Intrinsics.checkNotNullParameter(fileName, "fileName");
        Intrinsics.checkNotNullParameter(md5, "md5");
        Intrinsics.checkNotNullParameter(callback, "callback");
        if (this.canIUse) {
            BdpLogger.d("StarkDownloadProxy", "startDownload singlePackage");
            this.mListener = callback;
            String str = this.mAppId;
            if (str == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mAppId");
                str = null;
            }
            download(new ParcelDownloadData(str, "UcDownload", fileName, Arrays.asList(url), Arrays.asList(saveDirs), md5), callback);
            return;
        }
        BdpLogger.e("StarkDownloadProxy", "StarkDownloadProxy can't be used because its initialization has failed");
    }

    public StarkDownloadProxy(Application context, String appId, String versionType, String scheme, String appName, String iconUrl, boolean z) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(appId, "appId");
        Intrinsics.checkNotNullParameter(versionType, "versionType");
        Intrinsics.checkNotNullParameter(scheme, "scheme");
        Intrinsics.checkNotNullParameter(appName, "appName");
        Intrinsics.checkNotNullParameter(iconUrl, "iconUrl");
        BdpLogger.d("StarkDownloadProxy", "OnCreate");
        this.mAppId = appId;
        this.mVersionType = versionType;
        this.mApplicationContext = context;
        this.mScheme = scheme;
        this.mAppName = appName;
        this.mIconUrl = iconUrl;
        this.mSCDownloaderForeground = new SCDownloaderForeground();
        if (z && (C481000Imt.LIZ(HostAppInfoUtil.getHostInfo().getAppId()) || C481000Imt.LIZIZ(HostAppInfoUtil.getHostInfo().getAppId()))) {
            Boolean bool = Boolean.TRUE;
            Object objLIZ = C472370IXo.LIZ("enable_service_download", bool);
            Intrinsics.checkNotNullExpressionValue(objLIZ, "get(\n                   …E_SERVICE_DOWNLOAD, true)");
            if (((Boolean) objLIZ).booleanValue()) {
                Object objLIZ2 = C472370IXo.LIZ("enable_service_download", bool);
                Intrinsics.checkNotNullExpressionValue(objLIZ2, "get(\n                   …E_SERVICE_DOWNLOAD, true)");
                this.mCanIUseService = ((Boolean) objLIZ2).booleanValue();
            }
        }
        this.canIUse = true;
        BdpLogger.d("StarkDownloadProxy", "Init success");
    }
}
