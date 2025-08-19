package com.ss.android.downloadlib.utils;

import android.text.TextUtils;
import com.ss.android.download.api.model.AppInfo;
import com.ss.android.download.api.runtime.IAdLogProvider;
import com.ss.android.download.api.runtime.IAdUserInfoProvider;
import com.ss.android.downloadlib.DownloadAdRuntimeInitializer;
import com.ss.android.downloadlib.addownload.DownloadAdRuntimeProvider;
import com.ss.android.downloadlib.addownload.GlobalInfo;

/* loaded from: classes35.dex */
public final class TTDownloaderLogger {
    public static final TTDownloaderLogger INSTANCE = new TTDownloaderLogger();
    public static IAdLogProvider adLogProvider;
    public static AppInfo appInfo;

    public final IAdLogProvider getAdLogProvider() {
        return adLogProvider;
    }

    public final AppInfo getAppInfo() {
        return appInfo;
    }

    private final boolean enableSendAlog() {
        if (adLogProvider != null) {
            return true;
        }
        return false;
    }

    private final boolean enableSendLog() {
        String channel = null;
        if (DownloadAdRuntimeInitializer.INSTANCE.getInitialized().get()) {
            AppInfo appInfo2 = appInfo;
            if (appInfo2 != null) {
                channel = appInfo2.getChannel();
            }
            return TextUtils.equals(channel, "local_test");
        }
        AppInfo appInfo3 = GlobalInfo.getAppInfo();
        if (appInfo3 != null) {
            channel = appInfo3.getChannel();
        }
        return TextUtils.equals(channel, "local_test");
    }

    private final void setBasicProvider() {
        AppInfo appUserInfo = null;
        if (adLogProvider == null) {
            adLogProvider = (IAdLogProvider) DownloadAdRuntimeProvider.getInnerService(IAdLogProvider.class, null);
        }
        if (appInfo == null) {
            IAdUserInfoProvider iAdUserInfoProvider = (IAdUserInfoProvider) DownloadAdRuntimeProvider.getInnerService(IAdUserInfoProvider.class, null);
            if (iAdUserInfoProvider != null) {
                appUserInfo = iAdUserInfoProvider.getAppUserInfo();
            }
            appInfo = appUserInfo;
        }
    }

    public final void setAdLogProvider(IAdLogProvider iAdLogProvider) {
        adLogProvider = iAdLogProvider;
    }

    public final void setAppInfo(AppInfo appInfo2) {
        appInfo = appInfo2;
    }

    public final void logD(String str) {
        String appName;
        setBasicProvider();
        if (!enableSendLog()) {
            return;
        }
        AppInfo appInfo2 = appInfo;
        if (appInfo2 != null) {
            appName = appInfo2.getAppName();
        } else {
            appName = null;
        }
        String strGenerateInnerLog = generateInnerLog(null, null, appName, str, false);
        IAdLogProvider iAdLogProvider = adLogProvider;
        if (iAdLogProvider != null) {
            iAdLogProvider.onSendLog(strGenerateInnerLog, 3);
        }
    }

    public final void logE(String str) {
        String appName;
        setBasicProvider();
        if (!enableSendLog()) {
            return;
        }
        AppInfo appInfo2 = appInfo;
        if (appInfo2 != null) {
            appName = appInfo2.getAppName();
        } else {
            appName = null;
        }
        String strGenerateInnerLog = generateInnerLog(null, null, appName, str, false);
        IAdLogProvider iAdLogProvider = adLogProvider;
        if (iAdLogProvider != null) {
            iAdLogProvider.onSendLog(strGenerateInnerLog, 6);
        }
    }

    public final void innerAlogD(String str, String str2, String str3) {
        setBasicProvider();
        if (!enableSendAlog()) {
            return;
        }
        String strGenerateInnerLog = generateInnerLog(str, str2, null, str3, true);
        IAdLogProvider iAdLogProvider = adLogProvider;
        if (iAdLogProvider != null) {
            iAdLogProvider.d("[TTDownloaderLogger]", strGenerateInnerLog);
        }
    }

    public final void innerAlogE(String str, String str2, String str3) {
        setBasicProvider();
        if (!enableSendAlog()) {
            return;
        }
        String strGenerateInnerLog = generateInnerLog(str, str2, null, str3, true);
        IAdLogProvider iAdLogProvider = adLogProvider;
        if (iAdLogProvider != null) {
            iAdLogProvider.e("[TTDownloaderLogger]", strGenerateInnerLog, null);
        }
    }

    public final void innerLogD(String str, String str2, String str3) {
        setBasicProvider();
        if (!enableSendLog()) {
            return;
        }
        String strGenerateInnerLog = generateInnerLog(str, str2, null, str3, true);
        IAdLogProvider iAdLogProvider = adLogProvider;
        if (iAdLogProvider != null) {
            iAdLogProvider.onSendLog(strGenerateInnerLog, 3);
        }
    }

    public final void innerLogE(String str, String str2, String str3) {
        setBasicProvider();
        if (!enableSendLog()) {
            return;
        }
        String strGenerateInnerLog = generateInnerLog(str, str2, null, str3, true);
        IAdLogProvider iAdLogProvider = adLogProvider;
        if (iAdLogProvider != null) {
            iAdLogProvider.onSendLog(strGenerateInnerLog, 6);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0038  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final java.lang.String generateInnerLog(java.lang.String r6, java.lang.String r7, java.lang.String r8, java.lang.String r9, boolean r10) {
        /*
            r5 = this;
            java.lang.String r2 = "java.lang.String.format(format, *args)"
            r4 = 0
            r3 = 1
            java.lang.String r1 = ""
            if (r10 == 0) goto L58
            if (r6 == 0) goto L2c
            int r0 = r6.length()
            if (r0 == 0) goto L38
            if (r7 == 0) goto L36
            int r0 = r7.length()
            if (r0 == 0) goto L36
            r1 = 2
            java.lang.Object[] r0 = new java.lang.Object[r1]
            r0[r4] = r6
            r0[r3] = r7
            java.lang.Object[] r1 = java.util.Arrays.copyOf(r0, r1)
            java.lang.String r0 = "sdk:%s.%s:"
            java.lang.String r1 = java.lang.String.format(r0, r1)
            kotlin.jvm.internal.Intrinsics.checkExpressionValueIsNotNull(r1, r2)
        L2c:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r0 = O.O.C(r1, r9)
            return r0
        L36:
            if (r6 == 0) goto L2c
        L38:
            int r0 = r6.length()
            if (r0 == 0) goto L2c
            if (r7 == 0) goto L46
            int r0 = r7.length()
            if (r0 != 0) goto L2c
        L46:
            java.lang.Object[] r0 = new java.lang.Object[r3]
            r0[r4] = r6
            java.lang.Object[] r1 = java.util.Arrays.copyOf(r0, r3)
            java.lang.String r0 = "sdk:%s:"
            java.lang.String r1 = java.lang.String.format(r0, r1)
            kotlin.jvm.internal.Intrinsics.checkExpressionValueIsNotNull(r1, r2)
            goto L2c
        L58:
            if (r8 == 0) goto L71
            int r0 = r8.length()
            if (r0 == 0) goto L71
            java.lang.Object[] r0 = new java.lang.Object[r3]
            r0[r4] = r8
            java.lang.Object[] r1 = java.util.Arrays.copyOf(r0, r3)
            java.lang.String r0 = "app:%s"
            java.lang.String r1 = java.lang.String.format(r0, r1)
            kotlin.jvm.internal.Intrinsics.checkExpressionValueIsNotNull(r1, r2)
        L71:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r0 = O.O.C(r1, r9)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.downloadlib.utils.TTDownloaderLogger.generateInnerLog(java.lang.String, java.lang.String, java.lang.String, java.lang.String, boolean):java.lang.String");
    }
}
