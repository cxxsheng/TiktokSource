package com.bytedance.bdp.bdpbase.util;

import android.content.Context;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.tt.miniapphost.AppBrandLogger;
import java.io.File;

/* loaded from: classes4.dex */
public class MglStorageUtils {
    public static final String LIZ;
    public static final String LIZIZ;

    static {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("bdp");
        String str = File.separator;
        sb.append(str);
        LIZ = StringBuilderCache.release(sb);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("minigame");
        sb2.append(str);
        LIZIZ = StringBuilderCache.release(sb2);
    }

    public static String LIZ(String str) {
        if (str == null || str.isEmpty()) {
            str = LIZ;
        }
        if (str.endsWith("bdp") || str.endsWith("minigame")) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(str);
            sb.append(File.separator);
            str = StringBuilderCache.release(sb);
        }
        if (!str.contains(LIZ) && !str.contains(LIZIZ)) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("bdp");
            String str2 = File.separator;
            if (!str.startsWith(str2)) {
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append(str2);
                sb3.append(str);
                str = StringBuilderCache.release(sb3);
            }
            sb2.append(str);
            return StringBuilderCache.release(sb2);
        }
        return str;
    }

    public static File getExtFilesDir(Context context) {
        File ctxFilesDir;
        File fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalFilesDir = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalFilesDir(context, null);
        if (fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalFilesDir != null && fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalFilesDir.canWrite()) {
            ctxFilesDir = new File(fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalFilesDir, "bdp");
        } else {
            ctxFilesDir = null;
        }
        if (ctxFilesDir == null) {
            try {
                File file = new File(new File(new File(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalStorageDirectory(), "Android"), "data"), context.getPackageName());
                StringBuilder sb = StringBuilderCache.get();
                sb.append("files");
                sb.append(File.separator);
                sb.append("bdp");
                ctxFilesDir = new File(file, StringBuilderCache.release(sb));
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.bd.bdp.uti.mgl2", "gext1fil3dir", "java/lang/Exception", ProfileManager.VERSION);
                AppBrandLogger.e("IOUtils", "Environment.getExternalStorageDirectory exception!", e);
                ctxFilesDir = getCtxFilesDir(context, null);
            }
        }
        if (ctxFilesDir.isDirectory() || ctxFilesDir.mkdirs()) {
            AppBrandLogger.d("IOUtils", "ExternalFilesDir:", ctxFilesDir.getAbsolutePath());
        }
        return ctxFilesDir;
    }

    public static File getCtxCacheDir(Context context, String str) {
        File file = new File(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getCacheDir(context), LIZ(str));
        if (file.isDirectory() || file.mkdirs()) {
            AppBrandLogger.d("IOUtils", "CtxFilesDir:", file.getAbsolutePath());
        }
        return file;
    }

    public static File getCtxFilesDir(Context context, String str) {
        File file = new File(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(context), LIZ(str));
        if (file.isDirectory() || file.mkdirs()) {
            AppBrandLogger.d("IOUtils", "CtxFilesDir:", file.getAbsolutePath());
        }
        return file;
    }

    public static File getExtScFilesDir(Context context, String str) {
        File file;
        File fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalFilesDir = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalFilesDir(context, null);
        if (fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalFilesDir != null && fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalFilesDir.canWrite()) {
            file = new File(fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalFilesDir, str);
        } else {
            File file2 = new File(new File(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalStorageDirectory(), "Android"), "data");
            StringBuilder sb = StringBuilderCache.get();
            sb.append(context.getPackageName());
            sb.append(File.separator);
            sb.append("files");
            file = new File(file2, StringBuilderCache.release(sb));
        }
        if (file.isDirectory() || file.mkdirs()) {
            AppBrandLogger.d("IOUtils", "ExternalFilesDir:", file.getAbsolutePath());
        }
        return file;
    }

    public static File getExtCacheDir(Context context, String str) {
        File ctxCacheDir;
        String strLIZ = LIZ(str);
        File fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalCacheDir = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalCacheDir(context);
        if (fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalCacheDir != null && fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalCacheDir.canWrite()) {
            ctxCacheDir = new File(fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalCacheDir, strLIZ);
        } else {
            ctxCacheDir = null;
        }
        if (ctxCacheDir == null) {
            try {
                File file = new File(new File(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalStorageDirectory(), "Android"), "data");
                StringBuilder sb = StringBuilderCache.get();
                sb.append(context.getPackageName());
                sb.append(File.separator);
                sb.append("cache");
                ctxCacheDir = new File(new File(file, StringBuilderCache.release(sb)), "bdp");
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.bd.bdp.uti.mgl2", "gext1cadir", "java/lang/Exception", ProfileManager.VERSION);
                AppBrandLogger.e("IOUtils", "Environment.getExternalStorageDirectory exception!", e);
                ctxCacheDir = getCtxCacheDir(context, null);
            }
        }
        if (ctxCacheDir.isDirectory() || ctxCacheDir.mkdirs()) {
            AppBrandLogger.d("IOUtils", "ExternalFilesDir:", ctxCacheDir.getAbsolutePath());
        }
        return ctxCacheDir;
    }

    public static File getExtScCacheDir(Context context, String str) {
        File ctxCacheDir;
        File fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalCacheDir = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalCacheDir(context);
        if (fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalCacheDir != null && fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalCacheDir.canWrite()) {
            ctxCacheDir = new File(fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalCacheDir, str);
        } else {
            ctxCacheDir = null;
        }
        if (ctxCacheDir == null) {
            try {
                File file = new File(new File(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalStorageDirectory(), "Android"), "data");
                StringBuilder sb = StringBuilderCache.get();
                sb.append(context.getPackageName());
                sb.append(File.separator);
                sb.append("cache");
                ctxCacheDir = new File(file, StringBuilderCache.release(sb));
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.bd.bdp.uti.mgl2", "gext1sccadir", "java/lang/Exception", ProfileManager.VERSION);
                AppBrandLogger.e("IOUtils", "Environment.getExternalStorageDirectory exception!", e);
                ctxCacheDir = getCtxCacheDir(context, null);
            }
        }
        if (ctxCacheDir.isDirectory() || ctxCacheDir.mkdirs()) {
            AppBrandLogger.d("IOUtils", "ExternalFilesDir:", ctxCacheDir.getAbsolutePath());
        }
        return ctxCacheDir;
    }
}
