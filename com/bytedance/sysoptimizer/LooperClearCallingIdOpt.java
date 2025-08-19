package com.bytedance.sysoptimizer;

import android.content.Context;
import android.os.Build;
import android.os.Looper;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.xiaomi.mipush.sdk.Constants;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.lang.reflect.Executable;
import java.lang.reflect.Field;
import java.lang.reflect.Method;

/* loaded from: classes.dex */
public class LooperClearCallingIdOpt {
    public static String TAG = "LooperClearCallingIdOpt";

    public static native void nStart(long j, long j2, long j3, long j4);

    public static void start(Context context) throws IllegalAccessException, NoSuchFieldException, NoSuchMethodException, IOException, SecurityException, IllegalArgumentException {
        long j;
        long j2;
        int i;
        long j3;
        if (SysOptimizer.loadOptimizerLibrary(context)) {
            try {
                BufferedReader bufferedReader = new BufferedReader(new FileReader("/proc/self/maps"));
                j = 0;
                j2 = 0;
                while (true) {
                    try {
                        String line = bufferedReader.readLine();
                        if (line == null) {
                            break;
                        }
                        if (line.contains("boot-framework.oat") && line.contains("r-xp")) {
                            String[] strArrSplit = line.split("\\s+")[0].split(Constants.ACCEPT_TIME_SEPARATOR_SERVER);
                            j = Long.parseLong(strArrSplit[0], 16);
                            j2 = Long.parseLong(strArrSplit[1], 16);
                        }
                    } catch (IOException e) {
                        e = e;
                        CatcherTrace.reportThrowable(e, "c.b.sys2.LooperClearCallingIdOpt", "st", "java/io/IOException", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                        if (j == 0) {
                            return;
                        } else {
                            return;
                        }
                    }
                }
                bufferedReader.close();
            } catch (IOException e2) {
                e = e2;
                j = 0;
                j2 = 0;
            }
            if (j == 0 && j2 != 0 && (i = Build.VERSION.SDK_INT) >= 26) {
                try {
                    if (i < 31) {
                        Method declaredMethod = Looper.class.getDeclaredMethod("loop", new Class[0]);
                        Field declaredField = Executable.class.getDeclaredField("artMethod");
                        declaredField.setAccessible(true);
                        j3 = declaredField.getLong(declaredMethod);
                    } else {
                        Method declaredMethod2 = Looper.class.getDeclaredMethod("loopOnce", Looper.class, Long.TYPE, Integer.TYPE);
                        Field declaredField2 = Executable.class.getDeclaredField("artMethod");
                        declaredField2.setAccessible(true);
                        j3 = declaredField2.getLong(declaredMethod2);
                    }
                    Class cls = Long.TYPE;
                    Method declaredMethod3 = LooperClearCallingIdOpt.class.getDeclaredMethod("nStart", cls, cls, cls, cls);
                    Field declaredField3 = Executable.class.getDeclaredField("artMethod");
                    declaredField3.setAccessible(true);
                    long j4 = declaredField3.getLong(declaredMethod3);
                    if (j3 == 0 || j4 == 0) {
                        return;
                    }
                    nStart(j, j2, j3, j4);
                } catch (Exception e3) {
                    CatcherTrace.reportThrowable(e3, "c.b.sys2.LooperClearCallingIdOpt", "st", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        }
    }
}
