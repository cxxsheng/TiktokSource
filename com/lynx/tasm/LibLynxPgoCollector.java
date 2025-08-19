package com.lynx.tasm;

import android.content.Context;
import com.GlobalProxyLancet;
import java.io.File;

/* loaded from: classes.dex */
public class LibLynxPgoCollector {
    public static native void nativeDumpSampleProfileToFile(String str, String str2, boolean z);

    public static void dumpSampleProfileToFile(Context context, String str, boolean z) {
        nativeDumpSampleProfileToFile(new File(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalFilesDir(context, null), "dancecc_pgo_profiles").getPath(), str, z);
    }
}
