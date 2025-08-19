package com.ss.android.downloadlib.utils;

import android.content.Context;
import android.net.Uri;
import com.ss.android.downloadlib.addownload.GlobalInfo;
import com.ss.android.downloadlib.addownload.model.OpenAppResult;
import com.ss.android.downloadlib.applink.AdInstalledAppOpenSubManager;
import com.ss.android.downloadlib.applink.AdMarketOpenSubManager;

/* loaded from: classes35.dex */
public class OpenAppUtils {
    public static final String TAG = "OpenAppUtils";

    public static OpenAppResult tryOpenByPackage(String str) {
        return tryOpenByPackage(GlobalInfo.getContext(), str);
    }

    public static OpenAppResult tryOpenByUrl(String str) {
        return tryOpenByUrl(GlobalInfo.getContext(), str);
    }

    public static boolean tryOpenByQuickAppUrl(Context context, String str) {
        return InnerOpenAppUtils.tryOpenByQuickAppUrl(context, str);
    }

    public static OpenAppResult tryOpenByPackage(Context context, String str) {
        TTDownloaderLogger.INSTANCE.innerLogD(TAG, "tryOpenMarket", "包名调起外部接口,命中优化场景");
        return AdInstalledAppOpenSubManager.getInstance().tryOpenByPackage(context, str);
    }

    public static OpenAppResult tryOpenByUrl(Context context, String str) {
        TTDownloaderLogger.INSTANCE.innerLogD(TAG, "tryOpenMarket", "url调起外部接口,命中优化场景");
        return AdInstalledAppOpenSubManager.getInstance().tryOpenByUrl(context, str);
    }

    public static OpenAppResult tryOpenMarket(Context context, String str) {
        TTDownloaderLogger.INSTANCE.innerLogD(TAG, "tryOpenMarket", "通过包名调起商店,命中优化场景,调用来自外部");
        return AdMarketOpenSubManager.getInstance().tryOpenNormalMarket(context, str);
    }

    public static OpenAppResult tryOpenMarket(Context context, Uri uri) {
        TTDownloaderLogger.INSTANCE.innerLogD(TAG, "tryOpenMarket", "通过uri调起商店,命中优化场景,调用来自外部");
        return AdMarketOpenSubManager.getInstance().tryOpenNormalMarket(context, uri);
    }
}
