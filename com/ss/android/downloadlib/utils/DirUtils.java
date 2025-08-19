package com.ss.android.downloadlib.utils;

import android.content.Context;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.downloadlib.addownload.GlobalInfo;
import java.io.File;
import kotlin.jvm.JvmStatic;

/* loaded from: classes35.dex */
public final class DirUtils {
    public static final DirUtils INSTANCE = new DirUtils();

    @JvmStatic
    public static final String getBusinessPrivatePath() {
        String absolutePath = null;
        try {
            Context context = GlobalInfo.getContext();
            if (context != null) {
                File fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalFilesDir = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalFilesDir(context, "BusinessTTDownload");
                if (fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalFilesDir != null && !fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalFilesDir.exists()) {
                    fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalFilesDir.mkdirs();
                }
                if (fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalFilesDir == null) {
                    return null;
                }
                absolutePath = fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalFilesDir.getAbsolutePath();
                return absolutePath;
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.dow1.ut.DirUtils", "getBusinessPrivatePath", "java/lang/Exception", ProfileManager.VERSION);
            TTDownloaderLogger tTDownloaderLogger = TTDownloaderLogger.INSTANCE;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Error:");
            sb.append(e);
            tTDownloaderLogger.innerLogE("TTDownload_DirUtils", "getBusinessPrivatePath", StringBuilderCache.release(sb));
        }
        return absolutePath;
    }
}
