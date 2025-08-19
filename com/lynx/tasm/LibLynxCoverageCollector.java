package com.lynx.tasm;

import android.content.Context;
import com.GlobalProxyLancet;
import java.io.File;

/* loaded from: classes.dex */
public class LibLynxCoverageCollector {
    public static native void nativeDumpCoverageDataToFile(String str, String str2, boolean z);

    public static String dumpCoverageDataToFile(Context context, String str, boolean z) {
        String path = new File(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalFilesDir(context, null), "code_coverage").getPath();
        nativeDumpCoverageDataToFile(path, str, z);
        return new File(path, str).getPath();
    }
}
