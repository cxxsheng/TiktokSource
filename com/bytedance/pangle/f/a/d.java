package com.bytedance.pangle.f.a;

import O.O;
import android.content.pm.PackageInfo;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.helios.statichook.api.Result;
import com.bytedance.pangle.Zeus;
import com.bytedance.pangle.log.ZeusLogger;
import com.bytedance.pangle.util.g;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.tt.miniapp.change.DdlTimeType;
import java.io.File;
import java.io.InputStream;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;

/* loaded from: classes3.dex */
public final class d {
    public static String a(int i) {
        return (i >>> 24) == 1 ? "android:" : "";
    }

    public static String com_bytedance_pangle_f_a_d_1062558137_android_content_pm_PackageInfo_packageName(PackageInfo packageInfo) {
        if (HeliosOptimize.shouldSkip(101321, packageInfo)) {
            return packageInfo.packageName;
        }
        Object[] objArr = new Object[0];
        if (HeliosOptimize.shouldSkip(101321, packageInfo, objArr)) {
            return packageInfo.packageName;
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "Ljava/lang/String;");
        extraInfo.setHashTokenValue(1062558137);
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

    public static e a(File file) {
        ZipFile zipFile;
        a aVar;
        int iB;
        int length;
        try {
            if (!file.exists()) {
                new StringBuilder();
                ZeusLogger.w("Zeus/install_pangle", O.C(file.getAbsolutePath(), " not exists!"));
                g.a((ZipFile) null);
                return null;
            }
            zipFile = new ZipFile(file);
            try {
                ZipEntry entry = zipFile.getEntry("AndroidManifest.xml");
                if (entry == null) {
                    ZeusLogger.errReport("Zeus/install_pangle", "没有找到AndroidManifest.xml entry");
                    g.a(zipFile);
                    return null;
                }
                aVar = new a();
                try {
                    InputStream inputStream = zipFile.getInputStream(entry);
                    aVar.a();
                    if (inputStream != null) {
                        aVar.b = new b(inputStream);
                    }
                    do {
                        iB = aVar.b();
                        if (iB == 1) {
                            ZeusLogger.errReport("Zeus/install_pangle", "已达到END_DOCUMENT");
                            try {
                                aVar.a();
                            } catch (Throwable unused) {
                            }
                            g.a(zipFile);
                            return null;
                        }
                    } while (iB != 2);
                    if (aVar.a == 2) {
                        length = aVar.c.length / 5;
                    } else {
                        length = -1;
                    }
                    String strA = null;
                    String strA2 = null;
                    for (int i = 0; i != length; i++) {
                        if (DdlTimeType.versionCode.equals(aVar.a(i))) {
                            strA = a(aVar, i);
                        } else if ("package".equals(aVar.a(i))) {
                            strA2 = a(aVar, i);
                        }
                    }
                    try {
                        int i2 = Integer.parseInt(strA);
                        if (i2 != -1) {
                            e eVar = new e(strA2, i2);
                            try {
                                aVar.a();
                            } catch (Throwable unused2) {
                            }
                            g.a(zipFile);
                            return eVar;
                        }
                    } catch (Throwable unused3) {
                    }
                    ZeusLogger.errReport("Zeus/install_pangle", "versionCode获取失败:".concat(String.valueOf(strA)));
                    try {
                        aVar.a();
                    } catch (Throwable unused4) {
                    }
                    g.a(zipFile);
                    return null;
                } catch (Throwable th) {
                    th = th;
                    try {
                        CatcherTrace.reportThrowable(th, "c.b.pan24.f.a.d", "a", "java/lang/Throwable", ProfileManager.VERSION);
                        PackageInfo packageArchiveInfo = Zeus.getAppApplication().getPackageManager().getPackageArchiveInfo(file.getPath(), 0);
                        if (packageArchiveInfo == null) {
                            ZeusLogger.errReport("Zeus/install_pangle", "packageArchiveInfo == null", th);
                            return null;
                        }
                        e eVar2 = new e(com_bytedance_pangle_f_a_d_1062558137_android_content_pm_PackageInfo_packageName(packageArchiveInfo), packageArchiveInfo.versionCode);
                        if (aVar != null) {
                            try {
                                aVar.a();
                            } catch (Throwable unused5) {
                            }
                        }
                        g.a(zipFile);
                        return eVar2;
                    } finally {
                        if (aVar != null) {
                            try {
                                aVar.a();
                            } catch (Throwable unused6) {
                            }
                        }
                        g.a(zipFile);
                    }
                }
            } catch (Throwable th2) {
                th = th2;
                aVar = null;
            }
        } catch (Throwable th3) {
            th = th3;
            zipFile = null;
            aVar = null;
        }
    }

    public static String a(a aVar, int i) {
        int iB = aVar.b(i);
        int iC = aVar.c(i);
        if (iB == 3) {
            return aVar.d(i);
        }
        if (iB == 2) {
            return String.format("?%s%08X", a(iC), Integer.valueOf(iC));
        }
        if (iB >= 16 && iB <= 31) {
            return String.valueOf(iC);
        }
        return String.format("<0x%X, type 0x%02X>", Integer.valueOf(iC), Integer.valueOf(iB));
    }
}
