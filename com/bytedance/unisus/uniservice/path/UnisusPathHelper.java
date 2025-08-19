package com.bytedance.unisus.uniservice.path;

import android.app.ActivityManager;
import android.content.Context;
import android.os.Process;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.helios.statichook.api.Result;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.TypeCastException;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class UnisusPathHelper {
    public static final UnisusPathHelper INSTANCE = new UnisusPathHelper();
    public static final String TAG = "UnisusPathHelper";

    /* renamed from: com_bytedance_unisus_uniservice_path_UnisusPathHelper_-1784279792_android_app_ActivityManager_getRunningAppProcesses, reason: not valid java name */
    public static List m639xfca8a687(ActivityManager activityManager) {
        if (HeliosOptimize.shouldSkip(101303, activityManager)) {
            return activityManager.getRunningAppProcesses();
        }
        Object[] objArr = new Object[0];
        if (HeliosOptimize.shouldSkip(101303, activityManager, objArr)) {
            return activityManager.getRunningAppProcesses();
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "()Ljava/util/List;");
        extraInfo.setHashTokenValue(-1784279792);
        extraInfo.psm = 0;
        Result resultPreInvoke = heliosApiHook.preInvoke(101303, "android/app/ActivityManager", "getRunningAppProcesses", activityManager, objArr, "java.util.List", extraInfo);
        if (resultPreInvoke.isIntercept()) {
            heliosApiHook.postInvoke(101303, "android/app/ActivityManager", "getRunningAppProcesses", activityManager, objArr, resultPreInvoke.getReturnValue(), extraInfo, false);
            return (List) resultPreInvoke.getReturnValue();
        }
        List<ActivityManager.RunningAppProcessInfo> runningAppProcesses = activityManager.getRunningAppProcesses();
        heliosApiHook.postInvoke(101303, "android/app/ActivityManager", "getRunningAppProcesses", activityManager, objArr, runningAppProcesses, extraInfo, true);
        return runningAppProcesses;
    }

    public final File getFilesDir(Context context) {
        File fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(context);
        Intrinsics.checkExpressionValueIsNotNull(fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir, "ctx.filesDir");
        return fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir;
    }

    public final File getStableDir(Context context) {
        return new File(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(context), "unisus");
    }

    public final File getTempDir(Context context) {
        File fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getCacheDir = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getCacheDir(context);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("unisus/process/");
        sb.append(Process.myPid());
        return new File(fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getCacheDir, StringBuilderCache.release(sb));
    }

    private final void delete(File file) {
        if (file.isFile()) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file);
            return;
        }
        if (file.isDirectory()) {
            File[] fileArrListFiles = file.listFiles();
            if (fileArrListFiles != null) {
                if (fileArrListFiles.length != 0) {
                    for (File child : fileArrListFiles) {
                        Intrinsics.checkExpressionValueIsNotNull(child, "child");
                        delete(child);
                    }
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file);
                    return;
                }
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file);
        }
    }

    public final void clearUselessTempDirs(Context context) {
        Set setSubtract;
        File file = new File(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getCacheDir(context), "unisus/process");
        Object systemService = context.getSystemService("activity");
        if (systemService != null) {
            List listM639xfca8a687 = m639xfca8a687((ActivityManager) systemService);
            if (listM639xfca8a687 != null) {
                ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listM639xfca8a687, 10));
                Iterator it = listM639xfca8a687.iterator();
                while (it.hasNext()) {
                    arrayList.add(String.valueOf(((ActivityManager.RunningAppProcessInfo) it.next()).pid));
                }
                String[] list = file.list();
                if (list != null && (setSubtract = ArraysKt___ArraysKt.subtract(list, arrayList)) != null) {
                    Iterator it2 = setSubtract.iterator();
                    while (it2.hasNext()) {
                        INSTANCE.delete(new File(file, (String) it2.next()));
                    }
                    return;
                }
                return;
            }
            return;
        }
        throw new TypeCastException("null cannot be cast to non-null type android.app.ActivityManager");
    }

    public final File getExternalCacheDir(Context context) {
        File fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalCacheDir;
        File fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalCacheDir2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalCacheDir(context);
        if (fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalCacheDir2 == null) {
            fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalCacheDir2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalCacheDir(context);
        }
        if (fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalCacheDir2 != null) {
            return fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalCacheDir2;
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalStorageState();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.uni3.uni7.pat.UnisusPathHelper", "gext2cadir", "java/lang/Exception", ProfileManager.VERSION);
        }
        try {
            fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalCacheDir = new File(new File(new File(new File(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalStorageDirectory(), "Android"), "data"), context.getPackageName()), "cache");
        } catch (Exception e2) {
            CatcherTrace.reportThrowable(e2, "c.b.uni3.uni7.pat.UnisusPathHelper", "gext2cadir", "java/lang/Exception", ProfileManager.VERSION);
            fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalCacheDir = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalCacheDir(context);
        }
        if (fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalCacheDir != null && !fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalCacheDir.exists()) {
            fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalCacheDir.mkdirs();
        }
        if (fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalCacheDir == null) {
            Intrinsics.throwNpe();
        }
        return fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalCacheDir;
    }
}
