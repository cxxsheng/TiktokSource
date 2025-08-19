package com.minigame.merge.miniapphost.ubasicbase.stark.common.tester;

import X.C472370IXo;
import X.C481050Imy;
import android.system.ErrnoException;
import android.system.Os;
import com.GlobalProxyLancet;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.unbridge.IBridgeModule;
import java.io.File;
import java.util.Random;

/* loaded from: classes4.dex */
public class MultipackageTester implements IBridgeModule {
    public static String testonly_randomSharedFile() {
        if (!C472370IXo.LIZIZ()) {
            return null;
        }
        BdpLogger.d("MultipackageTester", "randomSharedFile");
        String strLJIIJ = C481050Imy.LJIIJ();
        File[] fileArrListFiles = new File(strLJIIJ).listFiles();
        if (fileArrListFiles == null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("testonly_randomSharedFile error, folder not exists:");
            sb.append(strLJIIJ);
            BdpLogger.e("MultipackageTester", StringBuilderCache.release(sb));
        } else {
            int length = fileArrListFiles.length;
            if (length > 0) {
                return fileArrListFiles[new Random().nextInt(length)].getPath();
            }
        }
        return null;
    }

    public static boolean testonly_deleteFile(String str) {
        if (!C472370IXo.LIZIZ()) {
            return false;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("deleteFile ");
        sb.append(str);
        BdpLogger.d("MultipackageTester", StringBuilderCache.release(sb));
        if (str == null) {
            return false;
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(new File(str));
            return true;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.mi.me.min1.ubasicbase.sta.com.tes6.mul31", "tes1del12", "java/lang/Exception", ProfileManager.VERSION);
            return false;
        }
    }

    public static boolean testonly_changeLink(String str, String str2) throws ErrnoException {
        if (!C472370IXo.LIZIZ()) {
            return false;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("changeLink ");
        sb.append(str);
        sb.append("->");
        sb.append(str2);
        BdpLogger.d("MultipackageTester", StringBuilderCache.release(sb));
        if (str == null || str2 == null || !new File(str).exists()) {
            return false;
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(new File(str2));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.mi.me.min1.ubasicbase.sta.com.tes6.mul31", "tes1cha15", "java/lang/Exception", ProfileManager.VERSION);
            BdpLogger.w("MultipackageTester", e.toString());
        }
        try {
            Os.symlink(str, str2);
            return true;
        } catch (Exception e2) {
            CatcherTrace.reportThrowable(e2, "c.mi.me.min1.ubasicbase.sta.com.tes6.mul31", "tes1cha15", "java/lang/Exception", ProfileManager.VERSION);
            BdpLogger.e("MultipackageTester", e2.toString());
            return false;
        }
    }
}
