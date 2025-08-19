package com.bytedance.pangle.plugin;

import android.text.TextUtils;
import com.bytedance.pangle.log.ZeusLogger;
import com.bytedance.pangle.util.g;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.io.File;
import java.io.FileFilter;

/* loaded from: classes3.dex */
public final class d implements Runnable {
    public CallbackRunnable _d_p;

    @Override // java.lang.Runnable
    public final void run() {
        a(new File(com.bytedance.pangle.d.c.a()));
        String strC = com.bytedance.pangle.d.c.c();
        if (!TextUtils.isEmpty(strC)) {
            a(new File(strC));
        }
    }

    private void a(File file) {
        ZeusLogger.i("Zeus/init_pangle", "ZeusScanRunnable listPluginDownloadDir, dir = ".concat(String.valueOf(file)));
        file.listFiles(new FileFilter() { // from class: com.bytedance.pangle.plugin.d.1
            @Override // java.io.FileFilter
            public final boolean accept(File file2) {
                if (file2 == null) {
                    return false;
                }
                if (!file2.getName().endsWith(".apk") && !file2.getName().endsWith(".jar")) {
                    if ((file2.getAbsolutePath().endsWith(".temp") || file2.getAbsolutePath().endsWith(".tp")) && System.currentTimeMillis() - file2.lastModified() < 259200000) {
                        ZeusLogger.w("Zeus/init_pangle", "ZeusScanRunnable installPluginDir find : ".concat(String.valueOf(file2)));
                        return false;
                    }
                    g.a(file2);
                    ZeusLogger.w("Zeus/init_pangle", "ZeusScanRunnable installPluginDir deleted : ".concat(String.valueOf(file2)));
                    return false;
                }
                PluginManager.getInstance().asyncInstall(null, file2);
                return true;
            }
        });
    }
}
