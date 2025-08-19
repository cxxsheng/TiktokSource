package com.tencent.open.web.security;

import X.C0IFT;
import X.C0IFY;
import X.C467800IFz;
import android.content.Context;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import java.io.File;

/* loaded from: classes3.dex */
public class JniInterface {
    public static boolean LIZ;

    public static native boolean BackSpaceChar(boolean z, int i);

    public static native boolean clearAllPWD();

    public static native String d1(String str);

    public static native String d2(String str);

    public static native String getPWDKeyToMD5(String str);

    public static native boolean insetTextToArray(int i, String str, int i2);

    public static void LIZ() {
        if (LIZ) {
            return;
        }
        try {
            Context context = C0IFY.LIZ;
            if (context == null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("-->load lib fail, because context is null:");
                sb.append(C467800IFz.LJIIIZ);
                C0IFT.LJFF("openSDK_LOG.JniInterface", StringBuilderCache.release(sb));
                return;
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(context).toString());
            sb2.append("/");
            String str = C467800IFz.LJIIIZ;
            sb2.append(str);
            if (new File(StringBuilderCache.release(sb2)).exists()) {
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(context).toString());
                sb3.append("/");
                sb3.append(str);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_LoadSoLancet_load_com_ss_android_ugc_aweme_lancet_JatoBoostLancet_load(StringBuilderCache.release(sb3));
                LIZ = true;
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append("-->load lib success:");
                sb4.append(str);
                C0IFT.LJFF("openSDK_LOG.JniInterface", StringBuilderCache.release(sb4));
                return;
            }
            StringBuilder sb5 = StringBuilderCache.get();
            sb5.append("-->fail, because so is not exists:");
            sb5.append(str);
            C0IFT.LJFF("openSDK_LOG.JniInterface", StringBuilderCache.release(sb5));
        } catch (Throwable th) {
            StringBuilder sb6 = StringBuilderCache.get();
            sb6.append("-->load lib error:");
            sb6.append(C467800IFz.LJIIIZ);
            C0IFT.LIZLLL("openSDK_LOG.JniInterface", StringBuilderCache.release(sb6), th);
        }
    }
}
