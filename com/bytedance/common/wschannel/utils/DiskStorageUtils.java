package com.bytedance.common.wschannel.utils;

import O.O;
import android.content.Context;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.Logger;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.xiaomi.mipush.sdk.Constants;
import java.io.File;

/* loaded from: classes3.dex */
public class DiskStorageUtils {
    public static final String TAG = "DiskStorageUtils";
    public static File sPersistentFile;
    public static File sWorkingDirectory;

    public static File getWorkingDirectory(Context context) {
        File file = sWorkingDirectory;
        if (file != null) {
            return file;
        }
        File file2 = new File(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(context), "wschannel");
        sWorkingDirectory = file2;
        if (!file2.exists()) {
            sWorkingDirectory.mkdirs();
        }
        return sWorkingDirectory;
    }

    public static synchronized File getPersistentFile(Context context) {
        File file = sPersistentFile;
        if (file != null) {
            return file;
        }
        try {
            String curProcessName = Utils.getCurProcessName(context);
            new StringBuilder();
            File file2 = new File(getWorkingDirectory(context), O.C(curProcessName.replace(".", "_").replace(Constants.COLON_SEPARATOR, Constants.ACCEPT_TIME_SEPARATOR_SERVER), "_frontier.bin"));
            if (!file2.exists()) {
                file2.createNewFile();
            }
            sPersistentFile = file2;
            Logger.debug();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.com.wsc4.ut.DiskStorageUtils", "getPersistentFile", "java/lang/Exception", ProfileManager.VERSION);
        }
        return sPersistentFile;
    }
}
