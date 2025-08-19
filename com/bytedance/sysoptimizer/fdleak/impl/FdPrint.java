package com.bytedance.sysoptimizer.fdleak.impl;

import android.os.Process;
import java.io.File;

/* loaded from: classes3.dex */
public class FdPrint {
    public static String TAG = "FdPrint";
    public static int mPid = Process.myPid();

    public static void print() {
        for (File file : new File("/proc/" + mPid + "/fd").listFiles()) {
            if (file != null) {
                file.canRead();
            }
        }
    }
}
