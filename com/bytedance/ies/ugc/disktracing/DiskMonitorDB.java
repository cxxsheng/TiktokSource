package com.bytedance.ies.ugc.disktracing;

import android.content.Context;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import java.io.File;
import java.util.HashMap;

/* loaded from: classes21.dex */
public class DiskMonitorDB {
    public static DiskMonitorDB LIZ;
    public static long LIZIZ;

    private native void nativeAdd(long j, String str, String str2);

    private native void nativeClose(long j);

    private native long nativeCreateDB(String str);

    private native String nativeGet(long j, String str);

    private native HashMap<String, String> nativeGetAll(long j);

    private native boolean nativeIsRuning(long j);

    private native void nativeRemove(long j, String str);

    private native void nativeUpdate(long j, String str, String str2);

    public final synchronized boolean LIZIZ() {
        return nativeIsRuning(LIZIZ);
    }

    public static synchronized DiskMonitorDB LIZ(Context context) {
        if (LIZ == null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(context).getAbsolutePath());
            sb.append("/dflsof.db");
            String strRelease = StringBuilderCache.release(sb);
            DiskMonitorDB diskMonitorDB = new DiskMonitorDB();
            LIZ = diskMonitorDB;
            long jNativeCreateDB = diskMonitorDB.nativeCreateDB(strRelease);
            LIZIZ = jNativeCreateDB;
            if (!LIZ.nativeIsRuning(jNativeCreateDB)) {
                LIZ.nativeClose(LIZIZ);
                LIZIZ = LIZ.nativeCreateDB(strRelease);
            }
            if (!LIZ.nativeIsRuning(LIZIZ)) {
                LIZ.nativeClose(LIZIZ);
                File file = new File(strRelease);
                if (file.exists()) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file);
                    LIZIZ = LIZ.nativeCreateDB(strRelease);
                }
            }
        }
        return LIZ;
    }
}
