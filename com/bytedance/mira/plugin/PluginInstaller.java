package com.bytedance.mira.plugin;

import X.C21714719rq;
import X.C21714919rs;
import X.C440040H7f;
import X.C444690HPc;
import X.C457700HqP;
import X.C458640Hrv;
import X.C458660Hrx;
import X.C458790HsA;
import X.C458800HsB;
import X.C458880HsJ;
import X.C458950HsQ;
import X.C458990HsU;
import X.C459140Hsj;
import X.RunnableC458730Hs4;
import android.content.pm.PackageInfo;
import android.os.Build;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mira.Mira;
import com.bytedance.mira.core.PluginClassLoader;
import com.bytedance.mira.helper.NativeLibHelper;
import com.bytedance.mira.log.MiraLogger;
import com.bytedance.mira.multidex.PluginMultiDexCompat;
import com.ss.android.ugc.aweme.keva.KevaSpAopHook;
import dalvik.system.DexFile;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/* loaded from: classes3.dex */
public final class PluginInstaller {

    public static class InstallPluginException extends IOException {
        public InstallPluginException(String str, C458950HsQ c458950HsQ) {
            super(str);
        }

        public InstallPluginException(String str, Throwable th, C458950HsQ c458950HsQ) {
            super(str, th);
        }
    }

    public static void LJ(int i, String str) throws InstallPluginException {
        try {
            NativeLibHelper.copyNativeLib(new File(C458640Hrv.LJIIL(i, str)), new File(C458640Hrv.LJII(str, i)), str);
        } catch (Exception e) {
            C459140Hsj.LIZIZ().LIZJ(22004, i, System.currentTimeMillis(), str, e);
            throw new InstallPluginException("安装包动态库拷贝失败", e, null);
        }
    }

    public static void LIZ(File file, String str, int i) throws InstallPluginException {
        C458800HsB c458800HsB = C457700HqP.LIZ().LIZLLL;
        if (c458800HsB != null && c458800HsB.LJIIIIZZ) {
            try {
                if (!NativeLibHelper.isPluginApkMatchHostAbi(file)) {
                    throw new InstallPluginException("插件包包含so不符合宿主ABI类型", null);
                }
            } catch (Exception e) {
                C459140Hsj.LIZIZ().LIZJ(22007, i, System.currentTimeMillis(), str, e);
                throw new InstallPluginException("插件包包含so不符合宿主ABI类型", e, null);
            }
        }
    }

    public static void LJIIIIZZ(File file, String str, int i) throws InstallPluginException {
        if (!PluginMultiDexCompat.LJII()) {
            return;
        }
        try {
            str = str;
            PluginMultiDexCompat.LIZJ(file, str, i);
        } catch (Exception e) {
            C459140Hsj.LIZIZ().LIZJ(22005, i, System.currentTimeMillis(), str, e);
            throw new InstallPluginException("multiDex失败", e, null);
        }
    }

    public static void LIZJ(File file, String str, int i) throws InstallPluginException {
        RunnableC458730Hs4.LIZIZ("1_total");
        try {
            C458800HsB c458800HsB = C457700HqP.LIZ().LIZLLL;
            if ((c458800HsB == null || c458800HsB.LJIIJJI) && !C458790HsA.LIZ(file.getAbsolutePath())) {
                RunnableC458730Hs4.LIZIZ("3_fail");
                throw new RuntimeException("安装包签名校验失败");
            }
            RunnableC458730Hs4.LIZIZ("2_success");
        } catch (Exception e) {
            RunnableC458730Hs4.LIZJ("4_error", null, e);
            C459140Hsj.LIZIZ().LIZJ(22001, i, System.currentTimeMillis(), str, e);
            throw new InstallPluginException(e.getMessage(), e, null);
        }
    }

    public static boolean LJII(int i, String str, String str2) throws InstallPluginException {
        StringBuilder sb = new StringBuilder();
        int iLIZ = C21714719rq.LIZ(new File(str), false, sb);
        if (iLIZ != 100) {
            if (iLIZ == 200) {
                return false;
            }
            String string = sb.toString();
            C459140Hsj.LIZIZ().LIZJ(22004, i, System.currentTimeMillis(), str2, null);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("免资源固定修改失败. result = ");
            sb2.append(iLIZ);
            sb2.append(", errorLog = ");
            sb2.append(string);
            throw new InstallPluginException(StringBuilderCache.release(sb2), null);
        }
        return true;
    }

    public static void LIZIZ(File file, String str, int i) throws InstallPluginException {
        List<String> listEmptyList;
        try {
            PackageInfo packageInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo(Mira.LIZ.getPackageManager(), Mira.LIZ.getPackageName(), 4096);
            PackageInfo packageArchiveInfo = Mira.LIZ.getPackageManager().getPackageArchiveInfo(file.getAbsolutePath(), 4096);
            List listAsList = Arrays.asList(packageInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo.requestedPermissions);
            C458800HsB c458800HsB = C457700HqP.LIZ().LIZLLL;
            if (c458800HsB != null && c458800HsB.LJJIJL != null) {
                listEmptyList = c458800HsB.LJJIJL.get(str);
            } else {
                listEmptyList = Collections.emptyList();
            }
            if (listEmptyList == null) {
                listEmptyList = Collections.emptyList();
            }
            String[] strArr = packageArchiveInfo.requestedPermissions;
            if (strArr != null && strArr.length > 0) {
                ArrayList arrayList = new ArrayList();
                for (String str2 : packageArchiveInfo.requestedPermissions) {
                    if (!listAsList.contains(str2) && !listEmptyList.contains(str2)) {
                        arrayList.add(str2);
                    }
                }
                if (!arrayList.isEmpty()) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("The following permissions are declared in the plugin but not in the host: ");
                    sb.append(arrayList);
                    MiraLogger.LIZIZ("PluginInstaller", StringBuilderCache.release(sb), null);
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("The following permissions are declared in the plugin but not in the host: ");
                    sb2.append(arrayList);
                    throw new InstallPluginException(StringBuilderCache.release(sb2), null);
                }
            }
        } catch (Exception e) {
            C459140Hsj.LIZIZ().LIZJ(22002, i, System.currentTimeMillis(), str, e);
            throw new InstallPluginException("安装包权限校验失败", e, null);
        }
    }

    public static void LIZLLL(File file, String str, int i) throws InstallPluginException {
        C458800HsB c458800HsB = C457700HqP.LIZ().LIZLLL;
        if (c458800HsB != null && c458800HsB.LJJIJIIJIL) {
            String strLJIIL = C458640Hrv.LJIIL(i, str);
            try {
                if (!new File(file.getAbsolutePath()).renameTo(new File(strLJIIL))) {
                    C444690HPc.LIZJ(file.getAbsolutePath(), strLJIIL);
                }
                try {
                    File file2 = new File(strLJIIL);
                    if (file2.exists() && file2.canWrite()) {
                        file2.setWritable(false, false);
                    }
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(" copyApkNew, ");
                    sb.append(str);
                    sb.append(" >> ensure file not write success~");
                    MiraLogger.LIZ("PluginInstaller", StringBuilderCache.release(sb));
                    return;
                } catch (Throwable th) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append(" copyApkNew, ");
                    sb2.append(str);
                    sb2.append(" >> ensure file not write fail~");
                    MiraLogger.LIZIZ("PluginInstaller", StringBuilderCache.release(sb2), th);
                    return;
                }
            } catch (Exception e) {
                C459140Hsj.LIZIZ().LIZJ(22003, i, System.currentTimeMillis(), str, e);
                throw new InstallPluginException("安装包拷贝失败", e, null);
            }
        }
        String strLJIIL2 = C458640Hrv.LJIIL(i, str);
        try {
            C444690HPc.LIZJ(file.getAbsolutePath(), strLJIIL2);
            try {
                File file3 = new File(strLJIIL2);
                if (file3.exists() && file3.canWrite()) {
                    file3.setWritable(false, false);
                }
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append(" copyApk, ");
                sb3.append(str);
                sb3.append(" >> ensure file not write success~");
                MiraLogger.LIZ("PluginInstaller", StringBuilderCache.release(sb3));
            } catch (Throwable th2) {
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append(" copyApk, ");
                sb4.append(str);
                sb4.append(" >> ensure file not write fail~");
                MiraLogger.LIZIZ("PluginInstaller", StringBuilderCache.release(sb4), th2);
            }
        } catch (Exception e2) {
            C459140Hsj.LIZIZ().LIZJ(22003, i, System.currentTimeMillis(), str, e2);
            throw new InstallPluginException("安装包拷贝失败", e2, null);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r9v2, types: [java.lang.String] */
    public static void LJFF(File file, String str, int i, String str2) throws IOException {
        try {
            i = str;
            String absolutePath = file.getAbsolutePath();
            if (Build.VERSION.SDK_INT < 26) {
                try {
                    if (C440040H7f.LIZJ(Mira.LIZ)) {
                        DexFile.loadDex(absolutePath, null, 0).close();
                    }
                } catch (Exception e) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                }
            }
            C458660Hrx.LIZ(i, i);
            KevaSpAopHook.getSharedPreferences(Mira.LIZ.getApplicationContext(), "plugin_oat_info", 0).edit().putInt(i, i).apply();
            PluginClassLoader pluginClassLoader = new PluginClassLoader(C458640Hrv.LJIIL(i, i), C458640Hrv.LIZLLL(i, i), C458640Hrv.LJII(i, i), ClassLoader.getSystemClassLoader());
            if (!TextUtils.isEmpty(str2)) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_loadClass(pluginClassLoader, str2);
            }
        } catch (Exception e2) {
            C459140Hsj.LIZIZ().LIZJ(22006, i, System.currentTimeMillis(), i, e2);
            throw new InstallPluginException("dexOpt失败", e2, null);
        }
    }

    public static boolean LJI(File file, String str, int i, String str2) {
        try {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("install:");
            sb.append(str);
            C458880HsJ c458880HsJ = new C458880HsJ("mira/install", "PluginInstaller", StringBuilderCache.release(sb));
            C459140Hsj.LIZIZ().LIZLLL(20000, i, System.currentTimeMillis(), str);
            C458800HsB c458800HsB = C457700HqP.LIZ().LIZLLL;
            if (c458800HsB != null && c458800HsB.LJJIZ) {
                C458990HsU.LIZJ().LJIIIZ(i, str, false);
                C458990HsU.LIZJ().LJIIL(i, str, "");
                c458880HsJ.LIZIZ("clearSp");
            }
            C21714919rs.LIZ(new File(C458640Hrv.LJIIIZ(i, str)));
            c458880HsJ.LIZIZ("cleanDir");
            LIZJ(file, str, i);
            c458880HsJ.LIZIZ("checkSignature");
            LIZ(file, str, i);
            c458880HsJ.LIZIZ("checkMathHostAbi");
            LIZIZ(file, str, i);
            c458880HsJ.LIZIZ("checkPermissions");
            LIZLLL(file, str, i);
            c458880HsJ.LIZIZ("copyApk");
            if (C457700HqP.LIZ().LIZLLL.LJJJJIZL) {
                boolean zLJII = LJII(i, C458640Hrv.LJIIL(i, str), str);
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("modifyRes:");
                sb2.append(zLJII);
                c458880HsJ.LIZIZ(StringBuilderCache.release(sb2));
            }
            LJ(i, str);
            c458880HsJ.LIZIZ("copySo");
            LJIIIIZZ(file, str, i);
            c458880HsJ.LIZIZ("multiDex");
            LJFF(file, str, i, str2);
            c458880HsJ.LIZIZ("dexOpt");
            C21714919rs.LIZ(file);
            c458880HsJ.LIZIZ("cleanPluginApk");
            C459140Hsj.LIZIZ().LIZ(21000, str, i, System.currentTimeMillis() - c458880HsJ.LIZLLL, null, System.currentTimeMillis());
            c458880HsJ.LIZ("success");
            return true;
        } catch (InstallPluginException e) {
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("PluginInstaller ");
            sb3.append(str);
            sb3.append(" install failed.");
            MiraLogger.LIZIZ("mira/install", StringBuilderCache.release(sb3), e);
            return false;
        } catch (Exception e2) {
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("PluginInstaller ");
            sb4.append(str);
            sb4.append(" install failed unknown error.");
            MiraLogger.LIZIZ("mira/install", StringBuilderCache.release(sb4), e2);
            C459140Hsj.LIZIZ().LIZJ(22000, i, System.currentTimeMillis(), str, e2);
            return false;
        }
    }
}
