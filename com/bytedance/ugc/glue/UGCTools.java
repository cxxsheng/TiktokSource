package com.bytedance.ugc.glue;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.Handler;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;

/* loaded from: classes52.dex */
public class UGCTools {
    public static final Handler mainHandler;

    public static int round(double d) {
        return (int) (d + 0.5d);
    }

    public static boolean isTest() {
        return false;
    }

    static {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "UGCTools_<clinit>_mainHandler");
        mainHandler = transmitHandler;
    }

    public static float getPxFByDp(float f) {
        return f * 2.0f;
    }

    public static float getPxFBySp(float f) {
        return f * 2.0f;
    }

    public static int getColor(int i) {
        return getColor(null, i);
    }

    public static Drawable getDrawable(int i) {
        return getDrawable(null, i);
    }

    public static float getPixelByDp(float f) {
        return getPxFByDp(f);
    }

    public static float getPixelBySp(float f) {
        return getPxFBySp(f);
    }

    public static double parseDouble(String str) {
        return parseDouble(str, 0.0d);
    }

    public static int parseInt(String str) {
        return parseInt(str, 0);
    }

    public static long parseLong(String str) {
        return parseLong(str, 0L);
    }

    public static int getPixelByDp(int i) {
        return (int) (getPixelByDp(i) + 0.5f);
    }

    public static int getPixelBySp(int i) {
        return (int) (getPixelBySp(i) + 0.5f);
    }

    public static int getPxByDp(float f) {
        return round(getPxFByDp(f));
    }

    public static int getPxBySp(float f) {
        return round(getPxFBySp(f));
    }

    public static boolean isEmpty(CharSequence charSequence) {
        if (charSequence != null && charSequence.length() != 0) {
            return false;
        }
        return true;
    }

    public static int mergeFlag(int... iArr) {
        if (iArr == null) {
            return 0;
        }
        int i = 0;
        for (int i2 : iArr) {
            i |= i2;
        }
        return i;
    }

    public static boolean notEmpty(CharSequence charSequence) {
        if (charSequence != null && charSequence.length() > 0) {
            return true;
        }
        return false;
    }

    public static String firstNotEmptyString(String... strArr) {
        for (String str : strArr) {
            if (notEmpty(str)) {
                return str;
            }
        }
        return null;
    }

    public static byte[] getBytes(String str) {
        if (str != null) {
            try {
                return str.getBytes("UTF-8");
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.u.glue.UGCTools", "gbyt1", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        return new byte[0];
    }

    public static boolean parseBoolean(String str) {
        if (!ProfileManager.VERSION.equals(str) && !"true".equalsIgnoreCase(str)) {
            return false;
        }
        return true;
    }

    public static <T> T getDefaultValue(Class<T> cls) {
        if (cls == null || cls.isAssignableFrom(String.class)) {
            return "";
        }
        if (!cls.isAssignableFrom(Integer.class) && !cls.isAssignableFrom(Integer.TYPE) && !cls.isAssignableFrom(Short.class) && !cls.isAssignableFrom(Short.TYPE)) {
            if (!cls.isAssignableFrom(Long.class) && !cls.isAssignableFrom(Long.TYPE)) {
                if (!cls.isAssignableFrom(Float.class) && !cls.isAssignableFrom(Float.TYPE)) {
                    if (!cls.isAssignableFrom(Double.class) && !cls.isAssignableFrom(Double.TYPE)) {
                        if (!cls.isAssignableFrom(Boolean.class)) {
                            return "";
                        }
                        return (T) Boolean.FALSE;
                    }
                    return (T) Double.valueOf(0.0d);
                }
                return (T) Float.valueOf(0.0f);
            }
            return (T) 0L;
        }
        return (T) 0;
    }

    public static String getString(int i, Object... objArr) {
        return getString(null, i, objArr);
    }

    public static int getColor(Context context, int i) {
        if (context != null) {
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(context.getResources(), i);
        }
        return 0;
    }

    public static Drawable getDrawable(Context context, int i) {
        if (context != null) {
            return context.getResources().getDrawable(i);
        }
        return null;
    }

    public static boolean equal(CharSequence charSequence, CharSequence charSequence2) {
        if (!isEmpty(charSequence) || !isEmpty(charSequence2)) {
            if (charSequence != null && charSequence.equals(charSequence2)) {
                return true;
            }
            return false;
        }
        return true;
    }

    public static double parseDouble(String str, double d) {
        try {
            return Double.parseDouble(str);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.u.glue.UGCTools", "padou1", "java/lang/Throwable", ProfileManager.VERSION);
            return d;
        }
    }

    public static int parseInt(String str, int i) {
        try {
            return Integer.parseInt(str);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.u.glue.UGCTools", "paint3", "java/lang/Throwable", ProfileManager.VERSION);
            return round(parseDouble(str, i));
        }
    }

    public static long parseLong(String str, long j) {
        try {
            return Long.parseLong(str);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.u.glue.UGCTools", "palon", "java/lang/Throwable", ProfileManager.VERSION);
            return round(parseDouble(str, j));
        }
    }

    public static <T> T get(Bundle bundle, String str, Class<T> cls) {
        return (T) get(bundle, str, getDefaultValue(cls));
    }

    public static String getString(Context context, int i, Object... objArr) {
        if (context != null) {
            return context.getString(i, objArr);
        }
        return "";
    }

    public static <T> T get(Activity activity, String str, Class<T> cls) {
        return (T) get(activity, str, getDefaultValue(cls));
    }

    public static <T> T get(Intent intent, String str, Class<T> cls) {
        return (T) get(intent, str, getDefaultValue(cls));
    }

    public static <T> T get(Activity activity, String str, T t2) {
        if (activity == null) {
            return t2;
        }
        return (T) get(activity.getIntent(), str, t2);
    }

    public static <T> T get(Intent intent, String str, T t2) {
        if (intent == null) {
            return t2;
        }
        return (T) get(intent.getExtras(), str, t2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v1, types: [T, java.lang.String] */
    public static <T> T get(Bundle bundle, String str, T t2) {
        Object obj;
        if (bundle == null || (obj = bundle.get(str)) == null) {
            return t2;
        }
        ?? r2 = (T) String.valueOf(obj);
        if (!(t2 instanceof String)) {
            if (t2 instanceof Integer) {
                return (T) Integer.valueOf(parseInt(r2, ((Integer) t2).intValue()));
            }
            if (t2 instanceof Short) {
                return (T) Integer.valueOf(parseInt(r2, ((Short) t2).shortValue()));
            }
            if (t2 instanceof Long) {
                return (T) Long.valueOf(parseLong(r2, ((Long) t2).longValue()));
            }
            if (t2 instanceof Double) {
                return (T) Double.valueOf(parseDouble(r2, ((Double) t2).doubleValue()));
            }
            if (!(t2 instanceof Float)) {
                return r2;
            }
            return (T) Double.valueOf(parseDouble(r2, ((Float) t2).floatValue()));
        }
        return r2;
    }
}
