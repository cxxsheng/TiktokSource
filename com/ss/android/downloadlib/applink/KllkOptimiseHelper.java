package com.ss.android.downloadlib.applink;

import android.os.Build;
import com.ss.android.download.api.runtime.IAdDownloadCheckerProvider;
import com.ss.android.downloadad.api.model.NativeDownloadModel;
import com.ss.android.downloadlib.addownload.DownloadAdRuntimeProvider;
import com.ss.android.downloadlib.utils.DownloadSettingUtils;
import com.ss.android.socialbase.appdownloader.util.RomUtils;

/* loaded from: classes35.dex */
public class KllkOptimiseHelper {
    public static boolean canInvokeAppFormOppoBackground(NativeDownloadModel nativeDownloadModel) {
        IAdDownloadCheckerProvider iAdDownloadCheckerProvider = (IAdDownloadCheckerProvider) DownloadAdRuntimeProvider.getInnerService(IAdDownloadCheckerProvider.class);
        if (RomUtils.isOppo() && Build.VERSION.SDK_INT < 29 && iAdDownloadCheckerProvider != null && iAdDownloadCheckerProvider.isAppBackground() && DownloadSettingUtils.getSetting(nativeDownloadModel).optInt("invoke_app_form_background_switch") == 1 && nativeDownloadModel.enableNewActivity()) {
            return true;
        }
        return false;
    }
}
