package com.tt.miniapp.offlinezip;

import android.content.Context;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import java.io.File;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes30.dex */
public final class OfflineZipFileHelper {
    public static final OfflineZipFileHelper INSTANCE = new OfflineZipFileHelper();

    public final File getExternalOfflinePath(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return new File(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalCacheDir(context), "bdp/offline");
    }

    public final File getOfflineDir(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return new File(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(context), "appbrand/offline");
    }

    public final File getOfflineUpdateDir(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return new File(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(context), "appbrand/offline_update");
    }

    public final File getModuleDir(Context context, String module) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(module, "module");
        return new File(getOfflineDir(context), module);
    }

    public final File getTempDir(Context context, String tempDirName) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(tempDirName, "tempDirName");
        File fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(context);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("appbrand/");
        sb.append(tempDirName);
        return new File(fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir, StringBuilderCache.release(sb));
    }

    public final File getTempZipFile(Context context, String tempDirName, String zipFileName) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(tempDirName, "tempDirName");
        Intrinsics.checkNotNullParameter(zipFileName, "zipFileName");
        File tempDir = getTempDir(context, tempDirName);
        StringBuilder sb = StringBuilderCache.get();
        sb.append(zipFileName);
        sb.append(".zip");
        return new File(tempDir, StringBuilderCache.release(sb));
    }
}
