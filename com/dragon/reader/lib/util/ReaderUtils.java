package com.dragon.reader.lib.util;

import X.C2214001BeF;
import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.os.Looper;
import android.provider.Settings;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.ContextThemeWrapper;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import android.widget.AbsListView;
import android.widget.ImageView;
import androidx.core.graphics.ColorUtils;
import androidx.core.math.MathUtils;
import androidx.core.view.ViewCompat;
import androidx.localbroadcastmanager.content.LocalBroadcastManager;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.dragon.reader.lib.ReaderClient;
import com.dragon.reader.lib.interfaces.IObjectDestroy;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import java.io.File;
import java.lang.reflect.Field;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.HashMap;
import java.util.Locale;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes43.dex */
public final class ReaderUtils {
    public static final HashMap<String, DateFormat> LIZ = new HashMap<>();
    public static final HashMap<String, Typeface> LIZIZ = new HashMap<>();
    public static final TransmitHandler LIZJ;

    public static boolean LIZLLL(int i) {
        return i == 1 || i == 2 || i == 3;
    }

    public ReaderUtils() throws IllegalAccessException {
        throw new IllegalAccessException("on instance needed!");
    }

    static {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "ReaderUtils_<clinit>_mainHandler");
        LIZJ = transmitHandler;
    }

    public static void LJ(Runnable runnable) {
        LIZJ.post(runnable);
    }

    public static void safeDismiss(DialogInterface dialogInterface) {
        try {
            dialogInterface.dismiss();
        } catch (Exception e) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    public static void LIZ(Object... objArr) {
        if (objArr.length != 0) {
            for (Object obj : objArr) {
                try {
                    if (obj instanceof IObjectDestroy) {
                        ((IObjectDestroy) obj).onDestroy();
                    }
                } catch (Exception e) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                }
            }
            System.gc();
        }
    }

    public static void LIZJ(View view) {
        if (view == null) {
            return;
        }
        if (GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper() == Looper.myLooper()) {
            view.invalidate();
        } else {
            ViewCompat.postInvalidateOnAnimation(view);
        }
    }

    public static boolean isEpub(ReaderClient readerClient) {
        int readerType = readerClient.getReaderConfig().getReaderType(readerClient.getBookProviderProxy().getBookId());
        if (readerType != 2 && readerType != 3) {
            return false;
        }
        return true;
    }

    public static boolean isNormal(ReaderClient readerClient) {
        if (readerClient.getReaderConfig().getReaderType(readerClient.getBookProviderProxy().getBookId()) == 0) {
            return true;
        }
        return false;
    }

    public static void LJFF(Bitmap bitmap) {
        if (bitmap != null && !bitmap.isRecycled()) {
            try {
                bitmap.recycle();
            } catch (Exception e) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("recycle bitmap exception: ");
                sb.append(e.toString());
                ReaderLog.e(StringBuilderCache.release(sb), new Object[0]);
            }
        }
    }

    public static Activity getActivity(Context context) {
        if (context == null) {
            return null;
        }
        if (context instanceof Activity) {
            return (Activity) context;
        }
        if (!context.getClass().getSimpleName().contains(ContextThemeWrapper.class.getSimpleName()) || !(context instanceof ContextWrapper)) {
            return null;
        }
        return getActivity(((ContextWrapper) context).getBaseContext());
    }

    public static Typeface createTypeFaceSafely(String str) throws JSONException {
        Typeface typefaceCom_bytedance_sysoptimizer_TypeFaceLancet_createFromFile;
        int i = 0;
        if (!TextUtils.isEmpty(str)) {
            HashMap<String, Typeface> map = LIZIZ;
            typefaceCom_bytedance_sysoptimizer_TypeFaceLancet_createFromFile = map.get(str);
            if (typefaceCom_bytedance_sysoptimizer_TypeFaceLancet_createFromFile == null) {
                File file = new File(str);
                if (file.exists()) {
                    try {
                        typefaceCom_bytedance_sysoptimizer_TypeFaceLancet_createFromFile = GlobalProxyLancet.com_bytedance_sysoptimizer_TypeFaceLancet_createFromFile(file);
                        if (typefaceCom_bytedance_sysoptimizer_TypeFaceLancet_createFromFile != null) {
                            map.put(str, typefaceCom_bytedance_sysoptimizer_TypeFaceLancet_createFromFile);
                        }
                    } catch (Exception e) {
                        ReaderLog.e("创建字体失败: filePath is %s, error =  %s.", str, e.toString());
                    }
                } else {
                    ReaderLog.i("字体文件不存在: %s", str);
                }
            }
        } else {
            ReaderLog.i("字体文件路径为空", new Object[0]);
            typefaceCom_bytedance_sysoptimizer_TypeFaceLancet_createFromFile = null;
        }
        if (typefaceCom_bytedance_sysoptimizer_TypeFaceLancet_createFromFile == null) {
            i = -1;
        }
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("status", i);
            C2214001BeF.LIZIZ("ssfont_regist_status", jSONObject, null, null);
            return typefaceCom_bytedance_sysoptimizer_TypeFaceLancet_createFromFile;
        } catch (JSONException e2) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
            return typefaceCom_bytedance_sysoptimizer_TypeFaceLancet_createFromFile;
        }
    }

    public static int getScreenBrightness(Activity activity) throws Resources.NotFoundException, Settings.SettingNotFoundException {
        int i;
        int integer;
        float f = activity.getWindow().getAttributes().screenBrightness;
        if (f >= 0.0f && f <= 1.0f) {
            return (int) (f * 100.0f);
        }
        try {
            i = Settings.System.getInt(activity.getContentResolver(), "screen_brightness");
        } catch (Exception e) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            i = 0;
        }
        Resources resourcesCom_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem();
        int iCom_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier(resourcesCom_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem, "config_screenBrightnessSettingMaximum", "integer", "android");
        if (iCom_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier != 0) {
            integer = resourcesCom_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem.getInteger(iCom_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier);
        } else {
            integer = 255;
        }
        return (int) (((i * 1.0f) / integer) * 100.0f);
    }

    public static String md5(String str) throws NoSuchAlgorithmException {
        try {
            MessageDigest messageDigest = MessageDigest.getInstance("MD5");
            messageDigest.update(str.getBytes());
            byte[] bArrDigest = messageDigest.digest();
            StringBuilder sb = new StringBuilder();
            for (byte b : bArrDigest) {
                String hexString = Integer.toHexString(b & 255);
                while (hexString.length() < 2) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("0");
                    sb2.append(hexString);
                    hexString = StringBuilderCache.release(sb2);
                }
                sb.append(hexString);
            }
            return sb.toString();
        } catch (NoSuchAlgorithmException e) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return "";
        }
    }

    public static void sendLocalBroadcast(Context context, Intent intent) {
        LocalBroadcastManager.getInstance(context).sendBroadcast(intent);
    }

    public static float LJI(Context context, float f) {
        return TypedValue.applyDimension(2, f, context.getResources().getDisplayMetrics());
    }

    public static int dp2px(Context context, float f) {
        return (int) TypedValue.applyDimension(1, f, context.getResources().getDisplayMetrics());
    }

    public static void updateAutoPageState(ReaderClient readerClient, int i) {
        if (readerClient != null) {
            readerClient.getConfigObservable().onAutoPageStateChanged(i);
        }
    }

    public static void LIZIZ(Window window, boolean z) {
        int i;
        View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window);
        if (viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView == null) {
            ReaderLog.e("[enableDarkStyleStatusBar] getDecorView == null", new Object[0]);
            return;
        }
        int iCom_ss_android_ugc_aweme_lancet_WindowFlagLancet_getSystemUiVisibility = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_getSystemUiVisibility(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView);
        if (z) {
            i = iCom_ss_android_ugc_aweme_lancet_WindowFlagLancet_getSystemUiVisibility | 8192;
        } else {
            i = iCom_ss_android_ugc_aweme_lancet_WindowFlagLancet_getSystemUiVisibility & (-8193);
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_setSystemUiVisibility(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView, i);
    }

    public static int alphaColor(int i, float f) {
        return ColorUtils.setAlphaComponent(i, MathUtils.clamp((int) Math.ceil(f * 255.0f), 0, 255));
    }

    public static void disposeSystemBar(Window window, boolean z) {
        if (window == null) {
            return;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_addFlags(window, 1024);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_setSystemUiVisibility(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window), 5890);
        setNavigationBar(window, ViewCompat.MEASURED_STATE_MASK, 255);
        LIZIZ(window, z);
    }

    public static int dp2px(Context context, int i) {
        return (int) TypedValue.applyDimension(1, i, context.getResources().getDisplayMetrics());
    }

    public static void setScreenBrightness(int i, Activity activity) {
        if (i <= 0) {
            i = 0;
        }
        if (activity != null && activity.getWindow() != null) {
            Window window = activity.getWindow();
            WindowManager.LayoutParams attributes = window.getAttributes();
            attributes.screenBrightness = i / 100.0f;
            window.setAttributes(attributes);
        }
    }

    public static void changeScrollbarStyle(AbsListView absListView, Drawable drawable) throws IllegalAccessException, NoSuchFieldException, SecurityException, IllegalArgumentException {
        try {
            Field declaredField = AbsListView.class.getDeclaredField("mFastScroll");
            declaredField.setAccessible(true);
            Object obj = declaredField.get(absListView);
            Field declaredField2 = declaredField.getType().getDeclaredField("mThumbImage");
            declaredField2.setAccessible(true);
            ((ImageView) declaredField2.get(obj)).setImageDrawable(drawable);
        } catch (Exception e) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("fail to change scrollbar style ,error = ");
            sb.append(e);
            ReaderLog.e(StringBuilderCache.release(sb), new Object[0]);
        }
    }

    public static String format(Date date, String str) {
        DateFormat simpleDateFormat;
        synchronized (ReaderUtils.class) {
            HashMap<String, DateFormat> map = LIZ;
            simpleDateFormat = map.get(str);
            if (simpleDateFormat == null) {
                simpleDateFormat = new SimpleDateFormat(str, Locale.getDefault());
                map.put(str, simpleDateFormat);
            }
        }
        return simpleDateFormat.format(date);
    }

    public static void setNavigationBar(Window window, int i, int i2) {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_clearFlags(window, 134217728);
        if (i2 < 0) {
            i2 = 0;
        } else if (i2 > 255) {
            i2 = 255;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_setNavigationBarColor(window, Color.argb(i2, Color.red(i), Color.green(i), Color.blue(i)));
    }
}
