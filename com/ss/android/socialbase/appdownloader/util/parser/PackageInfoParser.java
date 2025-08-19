package com.ss.android.socialbase.appdownloader.util.parser;

import android.content.pm.PackageInfo;
import android.os.Build;
import android.os.Process;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.helios.statichook.api.Result;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.huawei.hms.kit.awareness.internal.hmscore.AwarenessInBean;
import com.ss.android.socialbase.appdownloader.AppDownloadUtils;
import com.ss.android.socialbase.appdownloader.util.package_info.CustomGetPackageInfoFailedException;
import com.ss.android.socialbase.appdownloader.util.parser.manifest.AXmlResourceParser;
import com.ss.android.socialbase.appdownloader.util.parser.zip.ZipEntry;
import com.ss.android.socialbase.appdownloader.util.parser.zip.ZipFile;
import com.ss.android.socialbase.downloader.downloader.DownloadComponentManager;
import com.ss.android.socialbase.downloader.logger.Logger;
import com.ss.android.socialbase.downloader.utils.DownloadUtils;
import com.tt.miniapp.change.DdlTimeType;
import java.io.Closeable;
import java.io.File;
import java.io.InputStream;
import java.util.jar.JarEntry;
import java.util.jar.JarFile;

/* loaded from: classes3.dex */
public class PackageInfoParser {
    /* renamed from: com_ss_android_socialbase_appdownloader_util_parser_PackageInfoParser_-765125417_android_content_pm_PackageInfo_packageName, reason: not valid java name */
    public static void m796xaf54f102(PackageInfo packageInfo, String str) {
        if (HeliosOptimize.shouldSkip(101321, packageInfo)) {
            packageInfo.packageName = str;
            return;
        }
        Object[] objArr = new Object[0];
        if (HeliosOptimize.shouldSkip(101321, packageInfo, objArr)) {
            packageInfo.packageName = str;
            return;
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "Ljava/lang/String;");
        extraInfo.setHashTokenValue(-765125417);
        extraInfo.psm = 1;
        Result resultPreInvoke = heliosApiHook.preInvoke(101321, "android/content/pm/PackageInfo", "packageName", packageInfo, objArr, "java.lang.String", extraInfo);
        if (resultPreInvoke.isIntercept()) {
            heliosApiHook.postInvoke(101321, "android/content/pm/PackageInfo", "packageName", packageInfo, objArr, resultPreInvoke.getReturnValue(), extraInfo, false);
            resultPreInvoke.getReturnValue();
        } else {
            packageInfo.packageName = str;
            heliosApiHook.postInvoke(101321, "android/content/pm/PackageInfo", "packageName", packageInfo, objArr, null, extraInfo, true);
        }
    }

    public static String com_ss_android_socialbase_appdownloader_util_parser_PackageInfoParser_949836780_android_content_pm_PackageInfo_packageName(PackageInfo packageInfo) {
        if (HeliosOptimize.shouldSkip(101321, packageInfo)) {
            return packageInfo.packageName;
        }
        Object[] objArr = new Object[0];
        if (HeliosOptimize.shouldSkip(101321, packageInfo, objArr)) {
            return packageInfo.packageName;
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "Ljava/lang/String;");
        extraInfo.setHashTokenValue(949836780);
        extraInfo.psm = 1;
        Result resultPreInvoke = heliosApiHook.preInvoke(101321, "android/content/pm/PackageInfo", "packageName", packageInfo, objArr, "java.lang.String", extraInfo);
        if (resultPreInvoke.isIntercept()) {
            heliosApiHook.postInvoke(101321, "android/content/pm/PackageInfo", "packageName", packageInfo, objArr, resultPreInvoke.getReturnValue(), extraInfo, false);
            return (String) resultPreInvoke.getReturnValue();
        }
        String str = packageInfo.packageName;
        heliosApiHook.postInvoke(101321, "android/content/pm/PackageInfo", "packageName", packageInfo, objArr, str, extraInfo, true);
        return str;
    }

    public static PackageInfo parseWithAndroidApi(File file) {
        if (Process.is64Bit()) {
            try {
                PackageInfo packageArchiveInfo = DownloadComponentManager.getAppContext().getPackageManager().getPackageArchiveInfo(file.getPath(), AppDownloadUtils.getPackageInfoFlag());
                if (Logger.debug()) {
                    Logger.globalDebug("PackageInfoParser", "parseWithAndroidApi", "VersionName:" + packageArchiveInfo.versionName + " versionCodeStr:" + packageArchiveInfo.versionCode + " packageName:" + com_ss_android_socialbase_appdownloader_util_parser_PackageInfoParser_949836780_android_content_pm_PackageInfo_packageName(packageArchiveInfo));
                }
                return packageArchiveInfo;
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.soc26.app16.uti.par.PackageInfoParser", "parseWithAndroidApi", "java/lang/Throwable", ProfileManager.VERSION);
                Logger.globalError("PackageInfoParser", "parseWithAndroidApi", "Error:" + th);
                return null;
            }
        }
        return parseWithJarFile(file);
    }

    public static PackageInfo parseWithAntZipFile(File file) {
        Closeable closeable;
        ZipFile zipFile = null;
        try {
            ZipFile zipFile2 = new ZipFile(file);
            try {
                ZipEntry entry = zipFile2.getEntry("AndroidManifest.xml");
                if (entry != null) {
                    InputStream inputStream = zipFile2.getInputStream(entry);
                    PackageInfo packageInfo = parsePackageInfo(inputStream);
                    DownloadUtils.safeClose(inputStream);
                    DownloadUtils.safeClose(zipFile2);
                    return packageInfo;
                }
                throw new CustomGetPackageInfoFailedException("ZipEntry is null");
            } catch (Throwable th) {
                th = th;
                closeable = null;
                zipFile = zipFile2;
                try {
                    CatcherTrace.reportThrowable(th, "c.s.a.soc26.app16.uti.par.PackageInfoParser", "parseWithAntZipFile", "java/lang/Throwable", ProfileManager.VERSION);
                    Logger.globalError("PackageInfoParser", "parseWithAntZipFile", "Error:" + th);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
                    throw new CustomGetPackageInfoFailedException("Error: " + th);
                } catch (Throwable th2) {
                    DownloadUtils.safeClose(closeable);
                    DownloadUtils.safeClose(zipFile);
                    throw th2;
                }
            }
        } catch (Throwable th3) {
            th = th3;
            closeable = null;
        }
    }

    public static PackageInfo parseWithJarFile(File file) {
        Closeable closeable;
        JarFile jarFile = null;
        try {
            JarFile jarFile2 = new JarFile(file);
            try {
                JarEntry jarEntry = jarFile2.getJarEntry("AndroidManifest.xml");
                if (jarEntry != null) {
                    InputStream inputStream = jarFile2.getInputStream(jarEntry);
                    PackageInfo packageInfo = parsePackageInfo(inputStream);
                    DownloadUtils.safeClose(inputStream);
                    DownloadUtils.safeClose(jarFile2);
                    return packageInfo;
                }
                throw new CustomGetPackageInfoFailedException("JarEntry is null");
            } catch (Throwable th) {
                th = th;
                closeable = null;
                jarFile = jarFile2;
                try {
                    CatcherTrace.reportThrowable(th, "c.s.a.soc26.app16.uti.par.PackageInfoParser", "parseWithJarFile", "java/lang/Throwable", ProfileManager.VERSION);
                    Logger.globalError("PackageInfoParser", "parseWithJarFile", "Error:" + th);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
                    throw new CustomGetPackageInfoFailedException("Error: " + th);
                } catch (Throwable th2) {
                    DownloadUtils.safeClose(closeable);
                    DownloadUtils.safeClose(jarFile);
                    throw th2;
                }
            }
        } catch (Throwable th3) {
            th = th3;
            closeable = null;
        }
    }

    public static PackageInfo parsePackageInfo(InputStream inputStream) {
        AXmlResourceParser aXmlResourceParser;
        int next;
        long j;
        AXmlResourceParser aXmlResourceParser2 = null;
        String attributeValue = null;
        try {
            aXmlResourceParser = new AXmlResourceParser();
        } catch (Throwable th) {
            th = th;
        }
        try {
            aXmlResourceParser.open(inputStream);
            do {
                next = aXmlResourceParser.next();
                if (next == 1) {
                    throw new CustomGetPackageInfoFailedException("END_DOCUMENT");
                }
            } while (next != 2);
            int attributeCount = aXmlResourceParser.getAttributeCount();
            String attributeValue2 = null;
            String attributeValue3 = null;
            for (int i = 0; i != attributeCount; i++) {
                if (AwarenessInBean.VERSION_NAME.equals(aXmlResourceParser.getAttributeName(i))) {
                    attributeValue = aXmlResourceParser.getAttributeValue(i);
                } else if (DdlTimeType.versionCode.equals(aXmlResourceParser.getAttributeName(i))) {
                    attributeValue3 = aXmlResourceParser.getAttributeValue(i);
                } else if ("package".equals(aXmlResourceParser.getAttributeName(i))) {
                    attributeValue2 = aXmlResourceParser.getAttributeValue(i);
                }
            }
            if (Logger.debug()) {
                Logger.globalDebug("PackageInfoParser", "parsePackageInfo", "VersionName:" + attributeValue + " versionCodeStr:" + attributeValue3 + " packageName:" + attributeValue2);
            }
            try {
                j = Long.parseLong(attributeValue3);
            } catch (Throwable th2) {
                CatcherTrace.reportThrowable(th2, "c.s.a.soc26.app16.uti.par.PackageInfoParser", "parsePackageInfo", "java/lang/Throwable", ProfileManager.VERSION);
                Logger.globalError("PackageInfoParser", "parsePackageInfo", "Error:" + th2);
                j = -1;
            }
            if (j != -1) {
                if (!TextUtils.isEmpty(attributeValue2)) {
                    PackageInfo packageInfo = new PackageInfo();
                    packageInfo.versionName = attributeValue;
                    if (Build.VERSION.SDK_INT >= 28) {
                        packageInfo.setLongVersionCode(j);
                    } else {
                        packageInfo.versionCode = (int) j;
                    }
                    m796xaf54f102(packageInfo, attributeValue2);
                    aXmlResourceParser.close();
                    return packageInfo;
                }
                Logger.globalError("PackageInfoParser", "parsePackageInfo", "PackageName is null");
                throw new CustomGetPackageInfoFailedException("PackageName is null");
            }
            Logger.globalError("PackageInfoParser", "parsePackageInfo", "Error versionCode:" + attributeValue3);
            throw new CustomGetPackageInfoFailedException("Error versionCode: " + attributeValue3);
        } catch (Throwable th3) {
            th = th3;
            aXmlResourceParser2 = aXmlResourceParser;
            try {
                CatcherTrace.reportThrowable(th, "c.s.a.soc26.app16.uti.par.PackageInfoParser", "parsePackageInfo", "java/lang/Throwable", ProfileManager.VERSION);
                Logger.globalError("PackageInfoParser", "parsePackageInfo", "Error:" + th);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
                throw new CustomGetPackageInfoFailedException("Error: " + th);
            } catch (Throwable th4) {
                if (aXmlResourceParser2 != null) {
                    aXmlResourceParser2.close();
                }
                throw th4;
            }
        }
    }
}
