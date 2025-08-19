package defpackage;

import X.C964240b5f;
import android.app.Activity;
import android.content.ContentResolver;
import android.content.Context;
import android.database.ContentObserver;
import android.net.Uri;
import android.os.Build;
import android.os.PowerManager;
import android.provider.Settings;
import android.view.Window;
import android.view.WindowManager;
import com.GlobalProxyLancet;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import java.lang.reflect.Method;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* loaded from: classes3.dex */
public final class a2 {
    public static int LIZ = -1;
    public static int LIZIZ = -1;

    public static void LIZ(ContentResolver contentResolver, C964240b5f c964240b5f) {
        if (HeliosOptimize.shouldSkip(100601, contentResolver)) {
            contentResolver.unregisterContentObserver(c964240b5f);
            return;
        }
        Object[] objArr = {c964240b5f};
        if (HeliosOptimize.shouldSkip(100601, contentResolver, objArr)) {
            contentResolver.unregisterContentObserver(c964240b5f);
            return;
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "(Landroid/database/ContentObserver;)V");
        extraInfo.setHashTokenValue(1619097791);
        extraInfo.psm = 0;
        if (heliosApiHook.preInvoke(100601, "android/content/ContentResolver", "unregisterContentObserver", contentResolver, objArr, "void", extraInfo).isIntercept()) {
            return;
        }
        contentResolver.unregisterContentObserver(c964240b5f);
    }

    public static Object LIZJ(Context context) {
        Object objCreateFailure;
        boolean z;
        try {
            float f = Settings.System.getFloat(context.getContentResolver(), "screen_auto_brightness_adj");
            if (f == 0.0f) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                objCreateFailure = "brightness_adj is 0";
            } else if (f <= -1.0f || f >= 1.0f) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("brightness_adj range error ");
                sb.append(f);
                sb.append(" is <= -1 or >= 1");
                objCreateFailure = StringBuilderCache.release(sb);
            } else {
                objCreateFailure = Float.valueOf((f + 1.0f) / 2.0f);
            }
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (Result.m1872isFailureimpl(objCreateFailure)) {
            return "catch error";
        }
        return objCreateFailure;
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0023  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.Float LIZLLL(android.app.Activity r6) {
        /*
            java.lang.String r0 = "activity"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            r2 = 0
            java.lang.String r1 = android.os.Build.BRAND     // Catch: java.lang.Throwable -> L65
            r5 = 0
            r4 = 1
            if (r1 == 0) goto L23
            java.util.Locale r0 = java.util.Locale.ROOT     // Catch: java.lang.Throwable -> L65
            java.lang.String r3 = r1.toLowerCase(r0)     // Catch: java.lang.Throwable -> L65
            java.lang.String r0 = "toLowerCase(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r3, r0)     // Catch: java.lang.Throwable -> L65
            java.lang.String r1 = "huawei"
            r0 = 2
            boolean r0 = kotlin.text.StringsKt.contains$default(r3, r1, r5, r0, r2)     // Catch: java.lang.Throwable -> L65
            if (r0 != r4) goto L23
            r0 = 1
            goto L24
        L23:
            r0 = 0
        L24:
            if (r0 != 0) goto L34
            android.content.ContentResolver r1 = r6.getContentResolver()     // Catch: android.provider.Settings.SettingNotFoundException -> L34 java.lang.Throwable -> L65
            java.lang.String r0 = "screen_brightness_mode"
            int r0 = android.provider.Settings.System.getInt(r1, r0)     // Catch: android.provider.Settings.SettingNotFoundException -> L34 java.lang.Throwable -> L65
            if (r0 != r4) goto L34
            r5 = 1
        L34:
            java.lang.Object r1 = LIZJ(r6)     // Catch: java.lang.Throwable -> L65
            if (r5 == 0) goto L49
            boolean r0 = r1 instanceof java.lang.Float     // Catch: java.lang.Throwable -> L65
            if (r0 == 0) goto L41
            java.lang.Float r1 = (java.lang.Float) r1     // Catch: java.lang.Throwable -> L65
            goto L42
        L41:
            r1 = r2
        L42:
            if (r1 == 0) goto L54
            float r0 = r1.floatValue()     // Catch: java.lang.Throwable -> L65
            goto L5e
        L49:
            java.lang.Float r0 = LJFF(r6)     // Catch: java.lang.Throwable -> L65
            if (r0 == 0) goto L64
            float r0 = r0.floatValue()     // Catch: java.lang.Throwable -> L65
            goto L5e
        L54:
            java.lang.Float r0 = LJFF(r6)     // Catch: java.lang.Throwable -> L65
            if (r0 == 0) goto L63
            float r0 = r0.floatValue()     // Catch: java.lang.Throwable -> L65
        L5e:
            java.lang.Float r0 = java.lang.Float.valueOf(r0)     // Catch: java.lang.Throwable -> L65
            return r0
        L63:
            return r2
        L64:
            return r2
        L65:
            r0 = move-exception
            java.lang.Object r0 = kotlin.ResultKt.createFailure(r0)
            kotlin.Result.m1866constructorimpl(r0)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.a2.LIZLLL(android.app.Activity):java.lang.Float");
    }

    public static Float LJFF(Context context) {
        int i;
        String str = Build.BRAND;
        if ((StringsKt__StringsJVMKt.equals("meizu", str, true) && StringsKt__StringsJVMKt.equals("M3X", Build.MODEL, true)) || (i = LIZ) < 0 || LIZIZ <= i) {
            return null;
        }
        LJI(context);
        int i2 = LIZIZ;
        if (i2 != 255) {
            if (i2 <= 255) {
                return null;
            }
            int i3 = Build.VERSION.SDK_INT;
            if (i3 >= 28) {
                if (!StringsKt__StringsJVMKt.equals("xiaomi", str, true) && !StringsKt__StringsJVMKt.equals("xiaomi", Build.MANUFACTURER, true)) {
                }
            } else if (i3 < 27) {
                return null;
            }
            if (!StringsKt__StringsJVMKt.equals("meizu", str, true)) {
                return null;
            }
        }
        int iLJ = LJ(context);
        if (iLJ < 0 || iLJ >= 256) {
            return null;
        }
        return Float.valueOf((LJ(context) * 1.0f) / 255);
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x0069 A[Catch: all -> 0x0087, TryCatch #0 {all -> 0x0087, blocks: (B:3:0x0009, B:6:0x0012, B:8:0x0022, B:10:0x002b, B:12:0x0033, B:14:0x0037, B:16:0x0043, B:18:0x0047, B:20:0x0055, B:21:0x005b, B:23:0x005f, B:25:0x0063, B:27:0x0069, B:32:0x007f), top: B:40:0x0009 }] */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0099  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static int LJ(android.content.Context r10) {
        /*
            java.lang.String r3 = "xiaomi"
            java.lang.String r0 = "context"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r10, r0)
            r9 = -1
            android.content.ContentResolver r2 = r10.getContentResolver()     // Catch: java.lang.Throwable -> L87
            int r1 = defpackage.a2.LIZIZ     // Catch: java.lang.Throwable -> L87
            if (r1 > 0) goto L12
            return r9
        L12:
            java.lang.String r0 = "screen_brightness"
            int r8 = android.provider.Settings.System.getInt(r2, r0, r1)     // Catch: java.lang.Throwable -> L87
            int r1 = android.os.Build.VERSION.SDK_INT     // Catch: java.lang.Throwable -> L87
            r0 = 28
            r7 = 0
            r6 = 255(0xff, float:3.57E-43)
            if (r1 < r0) goto L77
            java.lang.String r0 = android.os.Build.BRAND     // Catch: java.lang.Throwable -> L87
            r1 = 1
            boolean r0 = kotlin.text.StringsKt.equals(r3, r0, r1)     // Catch: java.lang.Throwable -> L87
            if (r0 != 0) goto L33
            java.lang.String r0 = android.os.Build.MANUFACTURER     // Catch: java.lang.Throwable -> L87
            boolean r0 = kotlin.text.StringsKt.equals(r3, r0, r1)     // Catch: java.lang.Throwable -> L87
            if (r0 == 0) goto L77
        L33:
            int r2 = defpackage.a2.LIZIZ     // Catch: java.lang.Throwable -> L87
            if (r2 > 0) goto L67
            java.lang.String r0 = "power"
            java.lang.Object r4 = r10.getSystemService(r0)     // Catch: java.lang.Throwable -> L87
            boolean r0 = r4 instanceof android.os.PowerManager     // Catch: java.lang.Throwable -> L87
            r1 = 0
            if (r0 == 0) goto L5b
            android.os.PowerManager r4 = (android.os.PowerManager) r4     // Catch: java.lang.Throwable -> L87
            if (r4 == 0) goto L5b
            java.lang.Class r3 = r4.getClass()     // Catch: java.lang.Throwable -> L87
            java.lang.String r2 = "getMaximumScreenBrightnessSetting"
            java.lang.Class[] r0 = new java.lang.Class[r7]     // Catch: java.lang.Throwable -> L87
            java.lang.reflect.Method r2 = r3.getMethod(r2, r0)     // Catch: java.lang.Throwable -> L87
            if (r2 == 0) goto L5b
            java.lang.Object[] r0 = new java.lang.Object[r7]     // Catch: java.lang.Throwable -> L87
            java.lang.Object r1 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(r2, r4, r0)     // Catch: java.lang.Throwable -> L87
        L5b:
            boolean r0 = r1 instanceof java.lang.Integer     // Catch: java.lang.Throwable -> L87
            if (r0 == 0) goto L77
            java.lang.Integer r1 = (java.lang.Integer) r1     // Catch: java.lang.Throwable -> L87
            if (r1 == 0) goto L77
            int r2 = r1.intValue()     // Catch: java.lang.Throwable -> L87
        L67:
            if (r2 <= r6) goto L77
            double r0 = (double) r8     // Catch: java.lang.Throwable -> L87
            double r4 = java.lang.Math.sqrt(r0)     // Catch: java.lang.Throwable -> L87
            double r0 = (double) r2     // Catch: java.lang.Throwable -> L87
            double r2 = java.lang.Math.sqrt(r0)     // Catch: java.lang.Throwable -> L87
            double r0 = (double) r6     // Catch: java.lang.Throwable -> L87
            double r4 = r4 * r0
            double r4 = r4 / r2
            int r8 = (int) r4     // Catch: java.lang.Throwable -> L87
        L77:
            if (r8 < 0) goto L7f
            if (r8 <= r6) goto L7e
            r7 = 255(0xff, float:3.57E-43)
            goto L7f
        L7e:
            r7 = r8
        L7f:
            java.lang.Integer r2 = java.lang.Integer.valueOf(r7)     // Catch: java.lang.Throwable -> L87
            kotlin.Result.m1866constructorimpl(r2)     // Catch: java.lang.Throwable -> L87
            goto L8f
        L87:
            r0 = move-exception
            java.lang.Object r2 = kotlin.ResultKt.createFailure(r0)
            kotlin.Result.m1866constructorimpl(r2)
        L8f:
            java.lang.Integer r1 = java.lang.Integer.valueOf(r9)
            boolean r0 = kotlin.Result.m1872isFailureimpl(r2)
            if (r0 == 0) goto L9a
            r2 = r1
        L9a:
            java.lang.Number r2 = (java.lang.Number) r2
            int r0 = r2.intValue()
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.a2.LJ(android.content.Context):int");
    }

    public static void LJI(Context context) {
        PowerManager powerManager;
        Method method;
        int iIntValue;
        Integer num;
        PowerManager powerManager2;
        Method method2;
        Integer num2;
        int iIntValue2 = -1;
        if (LIZ < 0) {
            try {
                Object systemService = context.getSystemService("power");
                if ((systemService instanceof PowerManager) && (powerManager = (PowerManager) systemService) != null && (method = powerManager.getClass().getMethod("getMinimumScreenBrightnessSetting", new Class[0])) != null) {
                    Object objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(method, powerManager, new Object[0]);
                    if ((objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke instanceof Integer) && (num = (Integer) objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke) != null) {
                        iIntValue = num.intValue();
                    } else {
                        iIntValue = -1;
                    }
                    LIZ = iIntValue;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("initScreenMinBrightness screenMinBrightness:");
                    sb.append(LIZ);
                    StringBuilderCache.release(sb);
                    Result.m1866constructorimpl(0);
                }
            } catch (Throwable th) {
                Result.m1866constructorimpl(ResultKt.createFailure(th));
            }
        }
        if (LIZIZ < 0) {
            try {
                Object systemService2 = context.getSystemService("power");
                if ((systemService2 instanceof PowerManager) && (powerManager2 = (PowerManager) systemService2) != null && (method2 = powerManager2.getClass().getMethod("getMaximumScreenBrightnessSetting", new Class[0])) != null) {
                    Object objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(method2, powerManager2, new Object[0]);
                    if ((objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke2 instanceof Integer) && (num2 = (Integer) objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke2) != null) {
                        iIntValue2 = num2.intValue();
                    }
                    LIZIZ = iIntValue2;
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("initScreenMaxBrightness screenMaxBrightness:");
                    sb2.append(LIZIZ);
                    StringBuilderCache.release(sb2);
                    Result.m1866constructorimpl(0);
                }
            } catch (Throwable th2) {
                Result.m1866constructorimpl(ResultKt.createFailure(th2));
            }
        }
    }

    public static void LJII(Activity activity, Float f) {
        Window window;
        WindowManager.LayoutParams attributes;
        if (!activity.isDestroyed() && !activity.isFinishing() && f != null && Intrinsics.areEqual(ThreadMethodProxy.getLooperThread(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()), ThreadMethodProxy.currentThread()) && (window = activity.getWindow()) != null && (attributes = window.getAttributes()) != null) {
            if ((f.floatValue() >= 0.0f && f.floatValue() <= 1.0f) || Intrinsics.areEqual(f, -1.0f)) {
                attributes.screenBrightness = f.floatValue();
                activity.getWindow().setAttributes(attributes);
            }
        }
    }

    public static void LIZIZ(ContentResolver contentResolver, Uri uri, ContentObserver contentObserver) {
        CallbackContextCarrier.captureAndSet(contentObserver);
        if (!HeliosOptimize.shouldSkip(100600, contentResolver)) {
            Object[] objArr = {uri, Boolean.FALSE, contentObserver};
            if (!HeliosOptimize.shouldSkip(100600, contentResolver, objArr)) {
                HeliosApiHook heliosApiHook = new HeliosApiHook();
                ExtraInfo extraInfo = new ExtraInfo(false, "(Landroid/net/Uri;ZLandroid/database/ContentObserver;)V");
                extraInfo.setHashTokenValue(-1081383489);
                extraInfo.psm = 0;
                if (heliosApiHook.preInvoke(100600, "android/content/ContentResolver", "registerContentObserver", contentResolver, objArr, "void", extraInfo).isIntercept()) {
                    return;
                }
            }
        }
        contentResolver.registerContentObserver(uri, false, contentObserver);
    }
}
