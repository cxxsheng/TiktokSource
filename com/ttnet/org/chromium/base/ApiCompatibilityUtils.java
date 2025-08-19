package com.ttnet.org.chromium.base;

import android.app.Activity;
import android.app.ActivityManager;
import android.app.ActivityOptions;
import android.app.Application;
import android.content.ContentResolver;
import android.content.Context;
import android.content.Intent;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.ImageDecoder;
import android.graphics.drawable.Drawable;
import android.hardware.display.DisplayManager;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.StrictMode;
import android.os.UserManager;
import android.provider.MediaStore;
import android.text.Html;
import android.text.Spanned;
import android.text.TextUtils;
import android.view.Display;
import android.view.View;
import android.view.Window;
import android.view.inputmethod.InputMethodSubtype;
import android.view.textclassifier.TextClassifier;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.core.widget.ImageViewCompat;
import com.GlobalProxyLancet;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.helios.statichook.api.Result;
import java.io.UnsupportedEncodingException;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes43.dex */
public class ApiCompatibilityUtils {
    public static int com_ttnet_org_chromium_base_ApiCompatibilityUtils_488189042_android_content_Context_checkPermission(Context context, String str, int i, int i2) {
        if (HeliosOptimize.shouldSkip(102607, context)) {
            return context.checkPermission(str, i, i2);
        }
        Object[] objArr = {str, Integer.valueOf(i), Integer.valueOf(i2)};
        if (HeliosOptimize.shouldSkip(102607, context, objArr)) {
            return context.checkPermission(str, i, i2);
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "(Ljava/lang/String;II)I");
        extraInfo.proxyCallerToken = "auto_cert_".concat(String.valueOf(488189042));
        extraInfo.setHashTokenValue(488189042);
        extraInfo.psm = 0;
        Result resultPreInvoke = heliosApiHook.preInvoke(102607, "android/content/Context", "checkPermission", context, objArr, "int", extraInfo);
        return resultPreInvoke.isIntercept() ? ((Integer) resultPreInvoke.getReturnValue()).intValue() : context.checkPermission(str, i, i2);
    }

    public static int compareBoolean(boolean z, boolean z2) {
        if (z == z2) {
            return 0;
        }
        return z ? 1 : -1;
    }

    public static int compareLong(long j, long j2) {
        if (j < j2) {
            return -1;
        }
        return j == j2 ? 0 : 1;
    }

    public static boolean isPasswordInputType(int i) {
        int i2 = i & 4095;
        return i2 == 129 || i2 == 225 || i2 == 18;
    }

    /* loaded from: classes40.dex */
    public static class ApisP {
        public static String getProcessName() {
            return Application.getProcessName();
        }

        public static Bitmap getBitmapByUri(ContentResolver contentResolver, Uri uri) {
            return ImageDecoder.decodeBitmap(ImageDecoder.createSource(contentResolver, uri));
        }
    }

    /* loaded from: classes3.dex */
    public static class ApisQ {
        public static boolean isRunningInUserTestHarness() {
            return ActivityManager.isRunningInUserTestHarness();
        }

        public static List<Integer> getTargetableDisplayIds(Activity activity) {
            DisplayManager displayManager;
            ArrayList arrayList = new ArrayList();
            if (activity == null || (displayManager = (DisplayManager) activity.getSystemService("display")) == null) {
                return arrayList;
            }
            Display[] displays = displayManager.getDisplays();
            ActivityManager activityManager = (ActivityManager) activity.getSystemService("activity");
            for (Display display : displays) {
                if (display.getState() == 2 && activityManager.isActivityStartAllowedOnDisplay(activity, display.getDisplayId(), new Intent(activity, activity.getClass()))) {
                    arrayList.add(Integer.valueOf(display.getDisplayId()));
                }
            }
            return arrayList;
        }
    }

    public static boolean isDemoUser() {
        if (Build.VERSION.SDK_INT >= 25 && ApisN.isDemoUser()) {
            return true;
        }
        return false;
    }

    public static boolean isRunningInUserTestHarness() {
        if (Build.VERSION.SDK_INT >= 29) {
            return ApisQ.isRunningInUserTestHarness();
        }
        return false;
    }

    public static class ApisN {
        public static boolean isDemoUser() {
            return ((UserManager) ContextUtils.getApplicationContext().getSystemService("user")).isDemoUser();
        }

        public static String getLocale(InputMethodSubtype inputMethodSubtype) {
            return inputMethodSubtype.getLanguageTag();
        }

        public static boolean isInMultiWindowMode(Activity activity) {
            return activity.isInMultiWindowMode();
        }

        public static String toHtml(Spanned spanned, int i) {
            return Html.toHtml(spanned, i);
        }
    }

    public static Intent getNotificationSettingsIntent() {
        Intent intent = new Intent();
        String packageName = ContextUtils.getApplicationContext().getPackageName();
        if (Build.VERSION.SDK_INT >= 26) {
            ApisO.initNotificationSettingsIntent(intent, packageName);
            return intent;
        }
        intent.setAction("android.settings.ACTION_APP_NOTIFICATION_SETTINGS");
        intent.putExtra("app_package", packageName);
        intent.putExtra("app_uid", ContextUtils.getApplicationContext().getApplicationInfo().uid);
        return intent;
    }

    public static String getProcessName() {
        if (Build.VERSION.SDK_INT >= 28) {
            return ApisP.getProcessName();
        }
        try {
            return (String) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("android.app.ActivityThread").getMethod("currentProcessName", new Class[0]), null, new Object[0]);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    public static class ApisO {
        public static void disableSmartSelectionTextClassifier(TextView textView) {
            textView.setTextClassifier(TextClassifier.NO_OP);
        }

        public static Bundle createLaunchDisplayIdActivityOptions(int i) {
            ActivityOptions activityOptionsMakeBasic = ActivityOptions.makeBasic();
            activityOptionsMakeBasic.setLaunchDisplayId(i);
            return activityOptionsMakeBasic.toBundle();
        }

        public static void initNotificationSettingsIntent(Intent intent, String str) {
            intent.setAction("android.settings.APP_NOTIFICATION_SETTINGS");
            intent.putExtra("android.provider.extra.APP_PACKAGE", str);
        }
    }

    public static <T> T requireNonNull(T t2) {
        if (t2 != null) {
            return t2;
        }
        throw null;
    }

    public static Bundle createLaunchDisplayIdActivityOptions(int i) {
        if (Build.VERSION.SDK_INT >= 26) {
            return ApisO.createLaunchDisplayIdActivityOptions(i);
        }
        return null;
    }

    public static void disableSmartSelectionTextClassifier(TextView textView) {
        if (Build.VERSION.SDK_INT >= 26) {
            ApisO.disableSmartSelectionTextClassifier(textView);
        }
    }

    public static byte[] getBytesUtf8(String str) {
        try {
            return str.getBytes("UTF-8");
        } catch (UnsupportedEncodingException e) {
            throw new IllegalStateException(e);
        }
    }

    public static String getLocale(InputMethodSubtype inputMethodSubtype) {
        if (Build.VERSION.SDK_INT >= 24) {
            return ApisN.getLocale(inputMethodSubtype);
        }
        return inputMethodSubtype.getLocale();
    }

    public static boolean isInMultiWindowMode(Activity activity) {
        if (Build.VERSION.SDK_INT >= 24) {
            return ApisN.isInMultiWindowMode(activity);
        }
        return false;
    }

    public static List<Integer> getTargetableDisplayIds(Activity activity) {
        if (Build.VERSION.SDK_INT >= 29) {
            return ApisQ.getTargetableDisplayIds(activity);
        }
        return new ArrayList();
    }

    public static void setPasswordEditTextContentDescription(EditText editText) {
        if (Build.VERSION.SDK_INT < 24 && isPasswordInputType(editText.getInputType()) && !TextUtils.isEmpty(editText.getHint())) {
            editText.setContentDescription(editText.getHint());
        }
    }

    public static class ApisLmr1 {
        public static void setAccessibilityTraversalBefore(View view, int i) {
            view.setAccessibilityTraversalBefore(i);
        }
    }

    public static void setAccessibilityTraversalBefore(View view, int i) {
        ApisLmr1.setAccessibilityTraversalBefore(view, i);
    }

    public static void setImageTintList(ImageView imageView, ColorStateList colorStateList) {
        ImageViewCompat.setImageTintList(imageView, colorStateList);
    }

    public static void setStatusBarIconColor(View view, boolean z) {
        ApisM.setStatusBarIconColor(view, z);
    }

    public static int getColor(Resources resources, int i) {
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(resources, i);
    }

    public static Drawable getDrawable(Resources resources, int i) {
        return getDrawableForDensity(resources, i, 0);
    }

    public static void setTextAppearance(TextView textView, int i) {
        textView.setTextAppearance(textView.getContext(), i);
    }

    public static class ApisM {
        public static void setStatusBarIconColor(View view, boolean z) {
            int i;
            int iCom_ss_android_ugc_aweme_lancet_WindowFlagLancet_getSystemUiVisibility = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_getSystemUiVisibility(view);
            if (z) {
                i = iCom_ss_android_ugc_aweme_lancet_WindowFlagLancet_getSystemUiVisibility | 8192;
            } else {
                i = iCom_ss_android_ugc_aweme_lancet_WindowFlagLancet_getSystemUiVisibility & (-8193);
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_setSystemUiVisibility(view, i);
        }
    }

    public static Bitmap getBitmapByUri(ContentResolver contentResolver, Uri uri) {
        if (Build.VERSION.SDK_INT >= 28) {
            return ApisP.getBitmapByUri(contentResolver, uri);
        }
        return MediaStore.Images.Media.getBitmap(contentResolver, uri);
    }

    public static <T> T requireNonNull(T t2, String str) {
        if (t2 != null) {
            return t2;
        }
        throw new NullPointerException(str);
    }

    public static String toHtml(Spanned spanned, int i) {
        if (Build.VERSION.SDK_INT >= 24) {
            return ApisN.toHtml(spanned, i);
        }
        return Html.toHtml(spanned);
    }

    public static void setStatusBarColor(Window window, int i) {
        if (Build.VERSION.SDK_INT < 26 && i == -16777216 && window.getNavigationBarColor() == -16777216) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_clearFlags(window, Integer.MIN_VALUE);
        } else {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_addFlags(window, Integer.MIN_VALUE);
        }
        window.setStatusBarColor(i);
    }

    public static Drawable getDrawableForDensity(Resources resources, int i, int i2) {
        StrictMode.ThreadPolicy threadPolicyAllowThreadDiskReads = StrictMode.allowThreadDiskReads();
        try {
            if (i2 == 0) {
                return resources.getDrawable(i, null);
            }
            return resources.getDrawableForDensity(i, i2, null);
        } finally {
            StrictMode.setThreadPolicy(threadPolicyAllowThreadDiskReads);
        }
    }

    public static int checkPermission(Context context, String str, int i, int i2) {
        try {
            return com_ttnet_org_chromium_base_ApiCompatibilityUtils_488189042_android_content_Context_checkPermission(context, str, i, i2);
        } catch (RuntimeException unused) {
            return -1;
        }
    }
}
