package com.bytedance.sysoptimizer;

import android.content.Context;
import android.graphics.Bitmap;
import android.os.Build;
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
public class BitmapRecycleOpt {
    public static String TAG = "BitmapRecycleOpt";

    public static native int nStart(int i, int i2, long j, long j2, long j3, boolean z);

    public static int start(Context context, boolean z) throws IllegalAccessException, NoSuchFieldException, NoSuchMethodException, SecurityException, IOException, IllegalArgumentException {
        long j;
        long j2;
        long j3;
        if (!SysOptimizer.loadOptimizerLibrary(context)) {
            return -1;
        }
        try {
            Field declaredField = Field.class.getDeclaredField("offset");
            declaredField.setAccessible(true);
            int i = declaredField.getInt(Bitmap.class.getDeclaredField("mRecycled"));
            int i2 = declaredField.getInt(Bitmap.class.getDeclaredField("mNativePtr"));
            if (Build.VERSION.SDK_INT >= 26) {
                Class cls = Integer.TYPE;
                Class cls2 = Long.TYPE;
                Method declaredMethod = BitmapRecycleOpt.class.getDeclaredMethod("nStart", cls, cls, cls2, cls2, cls2, Boolean.TYPE);
                Field declaredField2 = Executable.class.getDeclaredField("artMethod");
                declaredField2.setAccessible(true);
                j = declaredField2.getLong(declaredMethod);
            } else {
                j = 0;
            }
            if (i == 0 || j == 0) {
                return -1;
            }
            try {
                BufferedReader bufferedReader = new BufferedReader(new FileReader("/proc/self/maps"));
                boolean z2 = false;
                j2 = 0;
                j3 = 0;
                while (true) {
                    try {
                        String line = bufferedReader.readLine();
                        if (line != null) {
                            if (line.contains("dalvik-main space")) {
                                String[] strArrSplit = line.split("\\s+")[0].split(Constants.ACCEPT_TIME_SEPARATOR_SERVER);
                                if (!z2) {
                                    j2 = Long.parseLong(strArrSplit[0], 16);
                                    z2 = true;
                                }
                                j3 = Long.parseLong(strArrSplit[1], 16);
                            } else if (z2) {
                                break;
                            }
                        } else {
                            break;
                        }
                    } catch (IOException e) {
                        e = e;
                        CatcherTrace.reportThrowable(e, "c.b.sys2.BitmapRecycleOpt", "st", "java/io/IOException", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                        return j2 == 0 ? -1 : -1;
                    }
                }
                bufferedReader.close();
            } catch (IOException e2) {
                e = e2;
                j2 = 0;
                j3 = 0;
            }
            if (j2 == 0 && j3 != 0) {
                return nStart(i, i2, j2, j3, j, z);
            }
        } catch (Exception e3) {
            CatcherTrace.reportThrowable(e3, "c.b.sys2.BitmapRecycleOpt", "st", "java/lang/Exception", ProfileManager.VERSION);
            return -1;
        }
    }
}
