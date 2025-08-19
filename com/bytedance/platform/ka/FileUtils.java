package com.bytedance.platform.ka;

import O.O;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.io.File;
import java.io.IOException;

/* loaded from: classes3.dex */
public class FileUtils {
    public static boolean isExists(String str) {
        try {
            return new File(str).exists();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.pla.ka.FileUtils", "isExists", "java/lang/Exception", ProfileManager.VERSION);
            UnDeadLog.e("FileUtils", "isExists exception");
            return true;
        }
    }

    public static boolean removeFile(String str) {
        File file = new File(str);
        if (file.exists()) {
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file);
        }
        return true;
    }

    public static boolean createNewFile(String str) {
        File file = new File(str);
        if (!file.exists()) {
            try {
                UnDeadLog.d("FileUtils", O.C("create new file:", str));
                return file.createNewFile();
            } catch (IOException e) {
                CatcherTrace.reportThrowable(e, "c.b.pla.ka.FileUtils", "createNewFile", "java/io/IOException", ProfileManager.VERSION);
                UnDeadLog.e("FileUtils", "Failed to create enable.flag file", e);
                return false;
            }
        }
        return true;
    }
}
