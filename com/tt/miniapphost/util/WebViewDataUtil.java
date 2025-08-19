package com.tt.miniapphost.util;

import android.app.Application;
import android.content.ContextWrapper;
import android.content.pm.PackageInfo;
import android.webkit.WebView;
import com.bytedance.bdp.appbase.base.thread.ThreadPools;
import com.bytedance.bdp.bdpbase.util.IOUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.tt.miniapp.thread.ThreadUtil;
import java.io.File;

/* loaded from: classes30.dex */
public class WebViewDataUtil {
    public static String DIR_NAME_SUFFIX = "";

    public static String getSuffix() {
        return DIR_NAME_SUFFIX;
    }

    public static void init(ContextWrapper contextWrapper, String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(Application.getProcessName());
        sb.append("_");
        sb.append(str);
        DIR_NAME_SUFFIX = StringBuilderCache.release(sb);
        PackageInfo currentWebViewPackage = WebView.getCurrentWebViewPackage();
        if (currentWebViewPackage == null) {
            return;
        }
        String strSubstring = currentWebViewPackage.versionName;
        int iIndexOf = strSubstring.indexOf(46);
        if (iIndexOf != -1) {
            strSubstring = strSubstring.substring(0, iIndexOf);
        }
        File dataDir = contextWrapper.getDataDir();
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("app_webview_");
        sb2.append(DIR_NAME_SUFFIX);
        File file = new File(dataDir, StringBuilderCache.release(sb2));
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("ver_");
        sb3.append(strSubstring);
        File file2 = new File(file, StringBuilderCache.release(sb3));
        if (file2.exists()) {
            return;
        }
        if (file.isDirectory()) {
            File dataDir2 = contextWrapper.getDataDir();
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("app_webview_");
            sb4.append(DIR_NAME_SUFFIX);
            sb4.append("-obsolete-");
            sb4.append(System.currentTimeMillis());
            final File file3 = new File(dataDir2, StringBuilderCache.release(sb4));
            file.renameTo(file3);
            ThreadUtil.runOnWorkThread(new Runnable() { // from class: com.tt.miniapphost.util.WebViewDataUtil.1
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public void run() {
                    IOUtils.delete(file3);
                }
            }, ThreadPools.longIO(), true);
        }
        try {
            file.mkdir();
            file2.createNewFile();
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.tt.min1.uti.web62", "in", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }
}
