package com.bytedance.sysoptimizer;

import android.content.Context;
import com.bytedance.android.bytehook.ByteHook;

/* loaded from: classes.dex */
public class ZipCrcOpt {
    public static native int nOptArt();

    public static native int nOptArtBase();

    public static native int nOptZipArchive();

    public static int optArt(Context context) {
        if (SysOptimizer.loadOptimizerLibrary(context)) {
            ByteHook.init();
            return nOptArt();
        }
        return -1;
    }

    public static int optArtBase(Context context) {
        if (SysOptimizer.loadOptimizerLibrary(context)) {
            ByteHook.init();
            return nOptArtBase();
        }
        return -1;
    }

    public static int optZipArchive(Context context) {
        if (SysOptimizer.loadOptimizerLibrary(context)) {
            ByteHook.init();
            return nOptZipArchive();
        }
        return -1;
    }
}
