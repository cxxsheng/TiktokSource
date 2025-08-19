package com.bytedance.bdp.bdpbase.util;

import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Color;
import android.graphics.Point;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.util.TypedValue;
import android.view.Display;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.WindowManager;
import androidx.core.view.ViewCompat;
import com.GlobalProxyLancet;
import com.bytedance.bdp.bdpbase.util.DevicesUtil;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import java.util.ArrayList;
import java.util.Locale;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* loaded from: classes4.dex */
public class UIUtils {
    public static boolean isKeyboardActive(int i) {
        return i > 100;
    }

    public static int getStatusBarHeight(Context context) {
        return DevicesUtil.getStatusBarHeight(context);
    }

    public static boolean isColor(String str) {
        return Pattern.matches("^#([0-9a-fA-F]{8}|[0-9a-fA-F]{6}|[0-9a-fA-F]{3})$", str);
    }

    public static int getOriginTitleBarHeight(Context context) {
        return (int) context.getResources().getDimension(R.dimen.__res_0x7f0707c6);
    }

    public static int getTitleBarHeight(Context context) {
        return getOriginTitleBarHeight(context) + getStatusBarHeight(context);
    }

    public static boolean isScreenOriatationPortrait(Context context) {
        if (context.getResources().getConfiguration().orientation == 1) {
            return true;
        }
        return false;
    }

    public static final boolean isViewVisible(View view) {
        if (view == null || view.getVisibility() != 0) {
            return false;
        }
        return true;
    }

    public static int getBottomNavBarHeight(Activity activity) {
        int iCom_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier(activity.getResources(), "navigation_bar_height", "dimen", "android");
        if (iCom_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier != 0) {
            return activity.getResources().getDimensionPixelSize(iCom_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier);
        }
        return getBottomStatusHeight(activity);
    }

    public static int getDeviceHeight(Context context) {
        WindowManager windowManager = (WindowManager) context.getSystemService("window");
        if (windowManager != null) {
            Point point = new Point();
            windowManager.getDefaultDisplay().getSize(point);
            return point.y;
        }
        return -1;
    }

    public static int getDeviceWidth(Context context) {
        WindowManager windowManager = (WindowManager) context.getSystemService("window");
        if (windowManager != null) {
            Point point = new Point();
            windowManager.getDefaultDisplay().getSize(point);
            return point.x;
        }
        return -1;
    }

    public static int getRealScreenHeight(Activity activity) {
        int screenHeightWithNavBar = getScreenHeightWithNavBar(activity.getApplicationContext());
        if (isNavigationBarExist(activity)) {
            return screenHeightWithNavBar - getBottomNavBarHeight(activity);
        }
        return screenHeightWithNavBar;
    }

    public static final int getScreenHeight(Context context) {
        DisplayMetrics displayMetrics;
        if (context == null || (displayMetrics = context.getResources().getDisplayMetrics()) == null) {
            return 0;
        }
        return displayMetrics.heightPixels;
    }

    public static final int getScreenWidth(Context context) {
        DisplayMetrics displayMetrics;
        if (context == null || (displayMetrics = context.getResources().getDisplayMetrics()) == null) {
            return 0;
        }
        return displayMetrics.widthPixels;
    }

    public static void removeParentView(View view) {
        if (view == null) {
            return;
        }
        try {
            ViewParent parent = view.getParent();
            if (parent instanceof ViewGroup) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView((ViewGroup) parent, view);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.bd.bdp.uti.UIUtils", "removeParentView", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void detachFromParent(View view) {
        if (view != null && view.getParent() != null) {
            ViewParent parent = view.getParent();
            if (!(parent instanceof ViewGroup)) {
                return;
            }
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView((ViewGroup) parent, view);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.bd.bdp.uti.UIUtils", "detachFromParent", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
    }

    public static void dismissDialogSafety(Dialog dialog) {
        Context context = dialog.getContext();
        if (context == null) {
            return;
        }
        if (context instanceof Activity) {
            Activity activity = (Activity) context;
            if (activity.isFinishing() || activity.isDestroyed()) {
                return;
            }
        }
        if (!dialog.isShowing()) {
            return;
        }
        try {
            dialog.dismiss();
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.bd.bdp.uti.UIUtils", "dismissDialogSafety", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    public static int getBottomStatusHeight(Activity activity) {
        int screenHeightWithNavBar = getScreenHeightWithNavBar(activity);
        int screenHeight = getScreenHeight(activity);
        if (activity.getResources().getConfiguration().orientation == 1 && DevicesUtil.tryCheckNotchInScreenInTop(activity) == DevicesUtil.NotchResult.RET_TRUE) {
            screenHeight += DevicesUtil.getStatusBarHeight(activity);
        }
        return screenHeightWithNavBar - screenHeight;
    }

    public static int getScreenHeightWithNavBar(Context context) {
        Display defaultDisplay = ((WindowManager) context.getSystemService("window")).getDefaultDisplay();
        DisplayMetrics displayMetrics = new DisplayMetrics();
        int i = 0;
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("android.view.Display").getMethod("getRealMetrics", DisplayMetrics.class), defaultDisplay, new Object[]{displayMetrics});
            i = displayMetrics.heightPixels;
            return i;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.bd.bdp.uti.UIUtils", "getScreenHeightWithNavBar", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return i;
        }
    }

    public static int getScreenWidthWithNavBar(Context context) {
        Display defaultDisplay = ((WindowManager) context.getSystemService("window")).getDefaultDisplay();
        DisplayMetrics displayMetrics = new DisplayMetrics();
        int i = 0;
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("android.view.Display").getMethod("getRealMetrics", DisplayMetrics.class), defaultDisplay, new Object[]{displayMetrics});
            i = displayMetrics.widthPixels;
            return i;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.bd.bdp.uti.UIUtils", "getScreenWidthWithNavBar", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return i;
        }
    }

    public static ArrayList<Integer> LIZ(String str) {
        int iRound;
        ArrayList<Integer> arrayList = new ArrayList<>();
        try {
            Matcher matcher = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile("\\d{1,3}\\.?\\d*").matcher(str);
            int i = 0;
            while (matcher.find()) {
                i++;
                if (i == 4) {
                    float f = Float.parseFloat(matcher.group(0));
                    if (f <= 1.0f && f >= 0.0f) {
                        iRound = Math.round(f * 255.0f);
                    } else {
                        throw new IllegalArgumentException();
                    }
                } else {
                    iRound = Integer.parseInt(matcher.group(0));
                    if (iRound < 0 || iRound > 255) {
                        throw new IllegalArgumentException();
                    }
                }
                arrayList.add(Integer.valueOf(iRound));
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.bd.bdp.uti.UIUtils", "parseColorValue", "java/lang/Throwable", ProfileManager.VERSION);
        }
        return arrayList;
    }

    /* JADX WARN: Code restructure failed: missing block: B:25:0x003a, code lost:
    
        r1 = ((android.content.ContextWrapper) r1).getBaseContext();
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static android.app.Activity getActivity(android.view.View r3) {
        /*
            android.content.Context r1 = r3.getContext()
            boolean r0 = r1 instanceof android.app.Activity
            if (r0 == 0) goto Lb
            android.app.Activity r1 = (android.app.Activity) r1
            return r1
        Lb:
            android.view.View r3 = r3.getRootView()
            r2 = 0
            if (r3 != 0) goto L13
            return r2
        L13:
            android.content.Context r1 = r3.getContext()
            boolean r0 = r1 instanceof android.app.Activity
            if (r0 == 0) goto L1e
            android.app.Activity r1 = (android.app.Activity) r1
            return r1
        L1e:
            r0 = 16908290(0x1020002, float:2.3877235E-38)
            android.view.View r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(r3, r0)
            if (r0 != 0) goto L28
            return r2
        L28:
            android.content.Context r1 = r0.getContext()
        L2c:
            if (r1 != 0) goto L2f
            return r2
        L2f:
            boolean r0 = r1 instanceof android.app.Activity
            if (r0 == 0) goto L36
            android.app.Activity r1 = (android.app.Activity) r1
            return r1
        L36:
            boolean r0 = r1 instanceof android.content.ContextWrapper
            if (r0 == 0) goto L2f
            android.content.ContextWrapper r1 = (android.content.ContextWrapper) r1
            android.content.Context r1 = r1.getBaseContext()
            goto L2c
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.bdp.bdpbase.util.UIUtils.getActivity(android.view.View):android.app.Activity");
    }

    public static boolean isNavigationBarExist(Activity activity) {
        ViewGroup viewGroup = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(activity.getWindow());
        for (int i = 0; i < viewGroup.getChildCount(); i++) {
            try {
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.bd.bdp.uti.UIUtils", "isNavigationBarExist", "java/lang/Exception", ProfileManager.VERSION);
            }
            if (viewGroup.getChildAt(i).getId() != -1 && "navigationBarBackground".equals(activity.getResources().getResourceEntryName(viewGroup.getChildAt(i).getId()))) {
                return true;
            }
        }
        return false;
    }

    public static int parseColor(String str) throws IllegalColorException {
        try {
            String lowerCase = str.toLowerCase(Locale.ENGLISH);
            if (lowerCase.matches("^rgb\\(( *\\d{1,3} *,){2} *\\d{1,3} *\\)")) {
                ArrayList<Integer> arrayListLIZ = LIZ(lowerCase);
                return Color.rgb(arrayListLIZ.get(0).intValue(), arrayListLIZ.get(1).intValue(), arrayListLIZ.get(2).intValue());
            }
            if (lowerCase.matches("^rgba\\(( *\\d{1,3} *,){3} *[01](\\.\\d+)? *\\)")) {
                ArrayList<Integer> arrayListLIZ2 = LIZ(lowerCase);
                return Color.argb(arrayListLIZ2.get(3).intValue(), arrayListLIZ2.get(0).intValue(), arrayListLIZ2.get(1).intValue(), arrayListLIZ2.get(2).intValue());
            }
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(lowerCase);
        } catch (IllegalArgumentException e) {
            CatcherTrace.reportThrowable(e, "c.b.bd.bdp.uti.UIUtils", "pacol", "java/lang/IllegalArgumentException", ProfileManager.VERSION);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("illegal color ");
            sb.append(str);
            throw new IllegalColorException(StringBuilderCache.release(sb));
        }
    }

    public static void setActivityOrientation(Activity activity, int i) {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_OrientationLancet_setRequestedOrientation(activity, i);
    }

    public static ColorStateList toColorStateList(int i, int i2) {
        return toColorStateList(i, i2, i2, i);
    }

    public static float dip2Px(Context context, float f) {
        return (f * context.getResources().getDisplayMetrics().density) + 0.5f;
    }

    public static int parseRGBAColor(String str, String str2) {
        return parseColor(rgbaToFullARGBStr(str, str2), str2);
    }

    public static int px2dip(Context context, float f) {
        return (int) ((f / context.getResources().getDisplayMetrics().density) + 0.5f);
    }

    public static float sp2Px(Context context, float f) {
        return (f * context.getResources().getDisplayMetrics().scaledDensity) + 0.5f;
    }

    public static int sp2px(Context context, float f) {
        return (int) TypedValue.applyDimension(2, f, context.getResources().getDisplayMetrics());
    }

    public static void attachToDecorView(Activity activity, View view) {
        if (activity != null && view != null) {
            detachFromParent(view);
            View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(activity.getWindow());
            if (viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView instanceof ViewGroup) {
                ((ViewGroup) viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView).addView(view, new ViewGroup.LayoutParams(-1, -1));
            }
        }
    }

    public static int getColorFormHexString(String str, String str2) {
        if (str2 == null) {
            str2 = "#000000";
        }
        try {
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(rgbaToFullARGBStr(str, str2));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.bd.bdp.uti.UIUtils", "getColorFormHexString", "java/lang/Exception", ProfileManager.VERSION);
            return ViewCompat.MEASURED_STATE_MASK;
        }
    }

    public static String getString(Context context, int i) {
        if (context == null) {
            return "";
        }
        return context.getApplicationContext().getResources().getString(i);
    }

    public static int parseColor(String str, String str2) {
        if (!TextUtils.isEmpty(str)) {
            try {
                return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(str);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.bd.bdp.uti.UIUtils", "pacol", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(str2);
    }

    public static float px2Sp(Context context, float f) {
        return (int) ((f / context.getResources().getDisplayMetrics().scaledDensity) + 0.5f);
    }

    public static final boolean setViewVisibility(View view, int i) {
        if (view == null || view.getVisibility() == i || (i != 0 && i != 8 && i != 4)) {
            return false;
        }
        view.setVisibility(i);
        return true;
    }

    public static Drawable getMaterialLoadingDrawable(Context context, View view) {
        TypedArray typedArrayObtainStyledAttributes;
        if (context == null || (typedArrayObtainStyledAttributes = context.obtainStyledAttributes(android.R.style.Widget.Material.Light.ProgressBar.Large, new int[]{android.R.attr.indeterminateDrawable})) == null) {
            return null;
        }
        Drawable drawable = typedArrayObtainStyledAttributes.getDrawable(0);
        typedArrayObtainStyledAttributes.recycle();
        if (drawable == null) {
            return null;
        }
        return drawable.mutate();
    }

    public static String rgbaToFullARGBStr(String str, String str2) {
        if (str == null) {
            return str2;
        }
        int length = str.length();
        StringBuilder sb = new StringBuilder("#");
        if (length == 7) {
            if (str.charAt(0) == '#') {
                return str;
            }
        } else if (length == 9) {
            if (str.charAt(0) == '#') {
                sb.append(str.substring(7, 9));
                sb.append(str.substring(1, 7));
                return sb.toString();
            }
        } else if ((length == 4 || length == 5) && str.charAt(0) == '#') {
            if (length == 5) {
                sb.append(str.charAt(4));
                sb.append(str.charAt(4));
            }
            sb.append(str.charAt(1));
            sb.append(str.charAt(1));
            sb.append(str.charAt(2));
            sb.append(str.charAt(2));
            sb.append(str.charAt(3));
            sb.append(str.charAt(3));
            return sb.toString();
        }
        return str2;
    }

    public static String getString(Context context, int i, Object... objArr) {
        if (context == null) {
            return "";
        }
        return context.getApplicationContext().getResources().getString(i, objArr);
    }

    public static ColorStateList toColorStateList(int i, int i2, int i3, int i4) {
        return new ColorStateList(new int[][]{new int[]{android.R.attr.state_pressed, android.R.attr.state_enabled}, new int[]{android.R.attr.state_enabled, android.R.attr.state_focused}, new int[]{android.R.attr.state_enabled}, new int[]{android.R.attr.state_focused}, new int[]{android.R.attr.state_window_focused}, new int[0]}, new int[]{i2, i3, i, i3, i4, i});
    }

    public static void updateLayoutMargin(View view, int i, int i2, int i3, int i4) {
        ViewGroup.LayoutParams layoutParams;
        if (view != null && (layoutParams = view.getLayoutParams()) != null && (layoutParams instanceof ViewGroup.MarginLayoutParams)) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
            if (marginLayoutParams.leftMargin == i && marginLayoutParams.topMargin == i2 && marginLayoutParams.rightMargin == i3 && marginLayoutParams.bottomMargin == i4) {
                return;
            }
            if (i != -3) {
                marginLayoutParams.leftMargin = i;
            }
            if (i2 != -3) {
                marginLayoutParams.topMargin = i2;
            }
            if (i3 != -3) {
                marginLayoutParams.rightMargin = i3;
            }
            if (i4 != -3) {
                marginLayoutParams.bottomMargin = i4;
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, marginLayoutParams);
        }
    }
}
