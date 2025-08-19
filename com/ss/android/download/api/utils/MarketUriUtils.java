package com.ss.android.download.api.utils;

import android.net.Uri;
import android.text.TextUtils;
import com.ss.android.download.api.runtime.IAdSDKSettingsProvider;
import com.ss.android.download.api.settings.TTDownloadSettingsAdapter;
import com.ss.android.download.api.settings.TTDownloadSettingsModel;
import com.ss.android.downloadlib.addownload.DownloadAdRuntimeProvider;
import com.ss.android.socialbase.appdownloader.util.RomUtils;
import com.xiaomi.mipush.sdk.Constants;
import java.util.List;

/* loaded from: classes35.dex */
public class MarketUriUtils {
    public static boolean isMarketUri(Uri uri) {
        if (uri == null) {
            return false;
        }
        IAdSDKSettingsProvider iAdSDKSettingsProvider = (IAdSDKSettingsProvider) DownloadAdRuntimeProvider.getInnerService(IAdSDKSettingsProvider.class);
        String scheme = uri.getScheme();
        if (TextUtils.isEmpty(scheme)) {
            return false;
        }
        if (iAdSDKSettingsProvider != null && iAdSDKSettingsProvider.getTTDownloaderAdSettings().optInt("market_url_opt", 1) == 0) {
            return "market".equals(scheme);
        }
        if (!"market".equalsIgnoreCase(scheme) && !"appmarket".equalsIgnoreCase(scheme) && !"oppomarket".equalsIgnoreCase(scheme) && !"opos".equalsIgnoreCase(scheme) && !"mimarket".equalsIgnoreCase(scheme) && !"vivomarket".equalsIgnoreCase(scheme) && !"gomarket".equalsIgnoreCase(scheme) && !"mstore".equalsIgnoreCase(scheme) && !"samsungapps".equalsIgnoreCase(scheme) && !"honormarket".equalsIgnoreCase(scheme)) {
            return false;
        }
        return true;
    }

    public static String getPackageNameFromUri(Uri uri) {
        boolean z;
        String scheme = uri.getScheme();
        List<String> pathSegments = uri.getPathSegments();
        IAdSDKSettingsProvider iAdSDKSettingsProvider = (IAdSDKSettingsProvider) DownloadAdRuntimeProvider.getInnerService(IAdSDKSettingsProvider.class);
        TTDownloadSettingsModel tTDownloadSettingsModel = TTDownloadSettingsAdapter.INSTANCE.get();
        if (tTDownloadSettingsModel != null && tTDownloadSettingsModel.getFixSamsungMarketPackage() == 1) {
            z = true;
        } else {
            z = false;
        }
        if (iAdSDKSettingsProvider != null && ((iAdSDKSettingsProvider.getTTDownloaderAdSettings().optInt("market_scheme_opt") == 1 || z) && RomUtils.isSamsung() && "samsungapps".equals(scheme) && pathSegments != null && pathSegments.size() == 1)) {
            return pathSegments.get(0);
        }
        return ToolUtils.getNotEmptyStr(uri.getQueryParameter("id"), uri.getQueryParameter("packagename"), uri.getQueryParameter("pkg"), uri.getQueryParameter(Constants.PACKAGE_NAME), uri.getQueryParameter("appId"));
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0036  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static android.net.Uri getOptSchemeUri(java.lang.String r8) {
        /*
            java.lang.String r7 = com.ss.android.socialbase.appdownloader.util.RomUtils.getName()
            com.ss.android.download.api.settings.TTDownloadSettingsAdapter r0 = com.ss.android.download.api.settings.TTDownloadSettingsAdapter.INSTANCE
            java.lang.Object r0 = r0.get()
            com.ss.android.download.api.settings.TTDownloadSettingsModel r0 = (com.ss.android.download.api.settings.TTDownloadSettingsModel) r0
            r6 = 0
            r1 = 1
            if (r0 == 0) goto L6c
            int r0 = r0.getEnableDownloadSchemeOpt()
            if (r0 != r1) goto L6c
            r5 = 1
        L17:
            android.net.Uri$Builder r4 = new android.net.Uri$Builder
            r4.<init>()
            boolean r0 = com.ss.android.socialbase.appdownloader.util.RomUtils.isOppo()
            java.lang.String r2 = "details"
            java.lang.String r3 = "market://details?id="
            if (r0 != 0) goto Le6
            boolean r0 = com.ss.android.socialbase.appdownloader.util.RomUtils.isOnePlus()
            if (r0 != 0) goto Le6
            r7.getClass()
            int r0 = r7.hashCode()
            switch(r0) {
                case 2132284: goto L63;
                case 2634924: goto L59;
                case 1547013345: goto L4f;
                default: goto L36;
            }
        L36:
            r6 = -1
        L37:
            java.lang.String r1 = "id"
            switch(r6) {
                case 0: goto Lbe;
                case 1: goto L96;
                case 2: goto L6e;
                default: goto L3c;
            }
        L3c:
            java.lang.StringBuilder r0 = com.bytedance.memoryx.StringBuilderCache.get()
            r0.append(r3)
            r0.append(r8)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r0)
            android.net.Uri r0 = android.net.Uri.parse(r0)
            return r0
        L4f:
            java.lang.String r0 = "MAGICUI"
            boolean r0 = r7.equals(r0)
            if (r0 == 0) goto L36
            r6 = 2
            goto L37
        L59:
            java.lang.String r0 = "VIVO"
            boolean r0 = r7.equals(r0)
            if (r0 == 0) goto L36
            r6 = 1
            goto L37
        L63:
            java.lang.String r0 = "EMUI"
            boolean r0 = r7.equals(r0)
            if (r0 != 0) goto L37
            goto L36
        L6c:
            r5 = 0
            goto L17
        L6e:
            if (r5 == 0) goto L83
            java.lang.String r0 = "honormarket"
            android.net.Uri$Builder r0 = r4.scheme(r0)
            android.net.Uri$Builder r0 = r0.authority(r2)
            android.net.Uri$Builder r0 = r0.appendQueryParameter(r1, r8)
            android.net.Uri r0 = r0.build()
            return r0
        L83:
            java.lang.StringBuilder r0 = com.bytedance.memoryx.StringBuilderCache.get()
            r0.append(r3)
            r0.append(r8)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r0)
            android.net.Uri r0 = android.net.Uri.parse(r0)
            return r0
        L96:
            if (r5 == 0) goto Lab
            java.lang.String r0 = "vivomarket"
            android.net.Uri$Builder r0 = r4.scheme(r0)
            android.net.Uri$Builder r0 = r0.authority(r2)
            android.net.Uri$Builder r0 = r0.appendQueryParameter(r1, r8)
            android.net.Uri r0 = r0.build()
            return r0
        Lab:
            java.lang.StringBuilder r0 = com.bytedance.memoryx.StringBuilderCache.get()
            r0.append(r3)
            r0.append(r8)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r0)
            android.net.Uri r0 = android.net.Uri.parse(r0)
            return r0
        Lbe:
            if (r5 == 0) goto Ld3
            java.lang.String r0 = "appmarket"
            android.net.Uri$Builder r0 = r4.scheme(r0)
            android.net.Uri$Builder r0 = r0.authority(r2)
            android.net.Uri$Builder r0 = r0.appendQueryParameter(r1, r8)
            android.net.Uri r0 = r0.build()
            return r0
        Ld3:
            java.lang.StringBuilder r0 = com.bytedance.memoryx.StringBuilderCache.get()
            r0.append(r3)
            r0.append(r8)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r0)
            android.net.Uri r0 = android.net.Uri.parse(r0)
            return r0
        Le6:
            if (r5 == 0) goto Lfd
            java.lang.String r0 = "oppomarket"
            android.net.Uri$Builder r0 = r4.scheme(r0)
            android.net.Uri$Builder r1 = r0.authority(r2)
            java.lang.String r0 = "packagename"
            android.net.Uri$Builder r0 = r1.appendQueryParameter(r0, r8)
            android.net.Uri r0 = r0.build()
            return r0
        Lfd:
            java.lang.StringBuilder r0 = com.bytedance.memoryx.StringBuilderCache.get()
            r0.append(r3)
            r0.append(r8)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r0)
            android.net.Uri r0 = android.net.Uri.parse(r0)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.download.api.utils.MarketUriUtils.getOptSchemeUri(java.lang.String):android.net.Uri");
    }
}
