package com.ss.android.downloadlib.install;

import android.content.Context;
import com.ss.android.download.api.model.DownloadShortInfo;
import com.ss.android.downloadad.api.model.NativeDownloadModel;
import com.ss.android.downloadlib.addownload.GlobalInfo;
import com.ss.android.downloadlib.addownload.model.ModelManager;
import com.ss.android.socialbase.appdownloader.depend.IAppInstallInterceptCallback;
import com.ss.android.socialbase.appdownloader.depend.IBeforeAppInstallInterceptor;
import com.ss.android.socialbase.downloader.model.DownloadInfo;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONException;

/* loaded from: classes35.dex */
public class AppFloatingWindowInterceptor implements IBeforeAppInstallInterceptor {
    public static IAppInstallInterceptCallback iAppInstallInterceptCallback;
    public static IDownloadInstallFeatureCallback iDownloadInstallFeatureCallback;
    public static final AtomicBoolean jumpSettingPageSign = new AtomicBoolean(false);
    public DownloadShortInfo mDownloadShortInfo;

    public static IAppInstallInterceptCallback getAppInstallInterceptCallback() {
        return iAppInstallInterceptCallback;
    }

    public static IDownloadInstallFeatureCallback getDownloadInstallFeatureCallback() {
        return iDownloadInstallFeatureCallback;
    }

    public DownloadShortInfo getDownloadShortInfo() {
        DownloadShortInfo downloadShortInfo = this.mDownloadShortInfo;
        if (downloadShortInfo == null) {
            return new DownloadShortInfo();
        }
        return downloadShortInfo;
    }

    public static void setAppInstallInterceptCallback(IAppInstallInterceptCallback iAppInstallInterceptCallback2) {
        iAppInstallInterceptCallback = iAppInstallInterceptCallback2;
    }

    public static void setDownloadInstallFeatureCallback(IDownloadInstallFeatureCallback iDownloadInstallFeatureCallback2) {
        iDownloadInstallFeatureCallback = iDownloadInstallFeatureCallback2;
    }

    @Override // com.ss.android.socialbase.appdownloader.depend.IBeforeAppInstallInterceptor
    public void intercept(DownloadInfo downloadInfo, final IAppInstallInterceptCallback iAppInstallInterceptCallback2) {
        NativeDownloadModel nativeModelByInfo = ModelManager.getInstance().getNativeModelByInfo(downloadInfo);
        if (nativeModelByInfo != null && nativeModelByInfo.isFromGameUnionLive() && getDownloadInstallFeatureCallback() != null) {
            DownloadShortInfo downloadShortInfo = getDownloadShortInfo();
            downloadShortInfo.updateFromNewDownloadInfo(downloadInfo);
            downloadShortInfo.updateFromNativeDownloadModel(nativeModelByInfo);
            getDownloadInstallFeatureCallback().onBeforeIntercept(downloadShortInfo, new IBeforeInterceptCallback() { // from class: com.ss.android.downloadlib.install.AppFloatingWindowInterceptor.1
                @Override // com.ss.android.downloadlib.install.IBeforeInterceptCallback
                public void onDenied() {
                    iAppInstallInterceptCallback2.onInterceptFinish();
                }

                @Override // com.ss.android.downloadlib.install.IBeforeInterceptCallback
                public void onGranted() throws JSONException {
                    Context context = GlobalInfo.getContext();
                    if (context != null && !OverlayPermissionUtils.hasOverlayPermission(context)) {
                        AppFloatingWindowInterceptor.jumpSettingPageSign.set(true);
                        AppFloatingWindowInterceptor.setAppInstallInterceptCallback(iAppInstallInterceptCallback2);
                        OverlayPermissionUtils.jumpOverlayPermissionPage(context);
                        return;
                    }
                    iAppInstallInterceptCallback2.onInterceptFinish();
                }
            });
            return;
        }
        iAppInstallInterceptCallback2.onInterceptFinish();
    }
}
