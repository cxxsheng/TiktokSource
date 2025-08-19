package com.bytedance.lynx.webview.glue;

import X.C21704119q8;
import android.content.res.AssetManager;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.googlecode.mp4parser.boxes.EC3SpecificBox;

/* loaded from: classes3.dex */
public class Brotli {
    public static native boolean decompressAssetsFile(AssetManager assetManager, String str, String str2);

    public static native boolean decompressFile(String str, String str2);

    public static boolean decompress(String str, String str2) {
        try {
            return decompressFile(str, str2);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ly.we.glue.Brotli", EC3SpecificBox.TYPE, "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("decompress error:");
            sb.append(th.toString());
            C21704119q8.LIZIZ(StringBuilderCache.release(sb));
            return false;
        }
    }
}
