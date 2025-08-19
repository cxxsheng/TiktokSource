package com.bytedance.common.utility;

import X.C21572219Nt;
import android.app.Activity;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Looper;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.util.TypedValue;
import android.view.TouchDelegate;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.TextView;
import android.widget.Toast;
import androidx.core.view.ViewCompat;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.setting.SettingManager;
import com.ss.android.ugc.aweme.setting.model.AwemeSettings;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.xiaomi.mipush.sdk.Constants;
import t.TimonTransmit;

/* loaded from: classes40.dex */
public final class UIUtils {
    public static ToastHook sToastHook;
    public static final boolean API_ET_20 = true;
    public static String sScreenResolution = "";
    public static int mDpi = -1;
    public static EllipsisMeasureResult sTempEllipsisResult = new EllipsisMeasureResult();

    public static class EllipsisMeasureResult {
        public String ellipsisStr;
        public int length;
    }

    /* loaded from: classes14.dex */
    public interface ToastHook {
        boolean showToast(Context context, int i, CharSequence charSequence, long j, int i2);
    }

    public static void displayToast(Context context, int i) {
        com_bytedance_common_utility_UIUtils_com_ss_android_ugc_aweme_lancet_ResourceLancet_displayToast(context, i);
    }

    public static int floatToIntBig(float f) {
        return (int) (f + 0.999f);
    }

    public static int setColorAlpha(int i, int i2) {
        if (i2 > 255) {
            i2 = 255;
        } else if (i2 < 0) {
            i2 = 0;
        }
        return (i & ViewCompat.MEASURED_SIZE_MASK) | (i2 * ViewCompat.MEASURED_STATE_TOO_SMALL);
    }

    public static boolean visibilityValid(int i) {
        return i == 0 || i == 8 || i == 4;
    }

    public static boolean isInUIThread() {
        if (Looper.myLooper() == GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()) {
            return true;
        }
        return false;
    }

    public static void assertInUIThread() {
        if (Looper.myLooper() == GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()) {
            return;
        }
        Logger.alertErrorInfo("not in UI thread");
    }

    public static void setToastHook(ToastHook toastHook) {
        sToastHook = toastHook;
    }

    public static boolean clearAnimation(View view) {
        if (view != null && view.getAnimation() != null) {
            view.clearAnimation();
            return true;
        }
        return false;
    }

    public static boolean isViewVisible(View view) {
        if (view == null || view.getVisibility() != 0) {
            return false;
        }
        return true;
    }

    public static int getDiggBuryWidth(Context context) {
        return ((context.getResources().getDisplayMetrics().widthPixels * 1375) / 10000) + ((int) dip2Px(context, 20.0f));
    }

    public static int getDpi(Context context) {
        if (mDpi == -1 && context != null) {
            mDpi = context.getApplicationContext().getResources().getDisplayMetrics().densityDpi;
        }
        return mDpi;
    }

    public static int getIndexInParent(View view) {
        if (view != null && view.getParent() != null) {
            ViewParent parent = view.getParent();
            if (parent instanceof ViewGroup) {
                return ((ViewGroup) parent).indexOfChild(view);
            }
        }
        return -1;
    }

    public static int getScreenHeight(Context context) {
        DisplayMetrics displayMetrics;
        if (context == null || (displayMetrics = context.getResources().getDisplayMetrics()) == null) {
            return 0;
        }
        return displayMetrics.heightPixels;
    }

    public static int getScreenWidth(Context context) {
        DisplayMetrics displayMetrics;
        if (context == null || (displayMetrics = context.getResources().getDisplayMetrics()) == null) {
            return 0;
        }
        return displayMetrics.widthPixels;
    }

    public static int getStatusBarHeight(Context context) {
        int iCom_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier;
        if (context == null || (iCom_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier(context.getResources(), "status_bar_height", "dimen", "android")) <= 0) {
            return 0;
        }
        return context.getResources().getDimensionPixelSize(iCom_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier);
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
                CatcherTrace.reportThrowable(e, "c.b.com.uti1.UIUtils", "detachFromParent", "java/lang/Exception", ProfileManager.VERSION);
                Logger.throwException(e);
            }
        }
    }

    public static String getScreenResolution(Context context) {
        if (StringUtils.isEmpty(sScreenResolution) && context != null) {
            int screenWidth = getScreenWidth(context);
            int screenHeight = getScreenHeight(context);
            if (screenWidth > 0 && screenHeight > 0) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(screenWidth);
                sb.append("*");
                sb.append(screenHeight);
                sScreenResolution = StringBuilderCache.release(sb);
            }
        }
        return sScreenResolution;
    }

    public static void displayToast(Context context, String str) {
        displayToast(context, 0, str);
    }

    public static void setText(TextView textView, CharSequence charSequence) {
        if (textView != null && !TextUtils.isEmpty(charSequence)) {
            textView.setText(charSequence);
        }
    }

    public static void setViewMinHeight(View view, int i) {
        if (view == null || view.getMinimumHeight() == i) {
            return;
        }
        view.setMinimumHeight(i);
    }

    public static float dip2Px(Context context, float f) {
        if (context != null) {
            return (f * context.getResources().getDisplayMetrics().density) + 0.5f;
        }
        return 0.0f;
    }

    public static int getRatioOfScreen(Context context, float f) {
        if (context.getResources().getDisplayMetrics() == null) {
            return 0;
        }
        return (int) (r0.widthPixels * f);
    }

    public static int px2dip(Context context, float f) {
        if (context != null) {
            return (int) ((f / context.getResources().getDisplayMetrics().density) + 0.5f);
        }
        return 0;
    }

    public static void setTextViewMaxLines(TextView textView, int i) {
        if (textView == null || i <= 0 || textView.getMaxLines() == i) {
            return;
        }
        boolean z = true;
        if (i != 1) {
            z = false;
        }
        textView.setSingleLine(z);
        textView.setMaxLines(i);
    }

    public static void setTopMargin(View view, float f) {
        if (view == null) {
            return;
        }
        updateLayoutMargin(view, -3, (int) TypedValue.applyDimension(1, f, view.getContext().getResources().getDisplayMetrics()), -3, -3);
    }

    public static void setTxtAndAdjustVisible(TextView textView, CharSequence charSequence) {
        if (textView == null) {
            return;
        }
        if (TextUtils.isEmpty(charSequence)) {
            setViewVisibility(textView, 8);
        } else {
            setViewVisibility(textView, 0);
            textView.setText(charSequence);
        }
    }

    public static void setViewBackgroundWithPadding(View view, int i) {
        if (view == null) {
            return;
        }
        int paddingLeft = view.getPaddingLeft();
        int paddingRight = view.getPaddingRight();
        int paddingTop = view.getPaddingTop();
        int paddingBottom = view.getPaddingBottom();
        view.setBackgroundResource(i);
        view.setPadding(paddingLeft, paddingTop, paddingRight, paddingBottom);
    }

    public static void setViewVisibility(View view, int i) {
        if (view != null && view.getVisibility() != i && visibilityValid(i)) {
            view.setVisibility(i);
        }
    }

    public static float sp2px(Context context, float f) {
        if (context != null) {
            return TypedValue.applyDimension(2, f, context.getResources().getDisplayMetrics());
        }
        return 0.0f;
    }

    public static void requestOrienation(Activity activity, boolean z) {
        if (activity != null && !activity.isFinishing()) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_OrientationLancet_setRequestedOrientation(activity, !z ? 1 : 0);
            if (z) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_setFlags(activity.getWindow(), 1024, 1024);
            } else {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_clearFlags(activity.getWindow(), 1024);
            }
        }
    }

    public static void setViewBackgroundWithPadding(View view, Drawable drawable) {
        if (view == null) {
            return;
        }
        int paddingLeft = view.getPaddingLeft();
        int paddingRight = view.getPaddingRight();
        int paddingTop = view.getPaddingTop();
        int paddingBottom = view.getPaddingBottom();
        view.setBackgroundDrawable(drawable);
        view.setPadding(paddingLeft, paddingTop, paddingRight, paddingBottom);
    }

    public static void com_bytedance_common_utility_UIUtils_com_ss_android_ugc_aweme_lancet_ResourceLancet_displayToast(Context context, int i) {
        String string;
        if (context == null) {
            return;
        }
        if (SettingManager.inst().getGlobalTips() != null) {
            string = AwemeSettings.GlobalTips.buildGlobalTipsMap(SettingManager.inst().getGlobalTips()).get(i);
        } else {
            string = null;
        }
        if (TextUtils.isEmpty(string)) {
            string = context.getString(i);
        }
        if ((context instanceof Activity) && ((Activity) context).isFinishing()) {
            C21572219Nt c21572219Nt = new C21572219Nt();
            c21572219Nt.LIZ(context, string);
            try {
                Toast toast = c21572219Nt.LIZ;
                if (toast != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_toastShow_com_ss_android_ugc_aweme_lancet_DesignBugFixLancet_show(toast);
                    return;
                }
                return;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.ie.dm.ui.toa.dmt5", "s", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                return;
            }
        }
        DmtToast.makeNeutralToast(context, string).show();
    }

    public static int[] getLocationInAncestor(View view, View view2) {
        if (view != null && view2 != null) {
            int[] iArr = new int[2];
            float[] fArr = {0.0f, 0.0f};
            fArr[0] = fArr[0] + view.getLeft();
            fArr[1] = fArr[1] + view.getTop();
            ViewParent parent = view.getParent();
            while (parent instanceof View) {
                View view3 = (View) parent;
                if (parent == view2) {
                    iArr[0] = (int) (fArr[0] + 0.5f);
                    iArr[1] = (int) (fArr[1] + 0.5f);
                    return iArr;
                }
                fArr[0] = fArr[0] - view3.getScrollX();
                fArr[1] = fArr[1] - GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(view3);
                fArr[0] = fArr[0] + view3.getLeft();
                fArr[1] = fArr[1] + view3.getTop();
                parent = view3.getParent();
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("ancestorView:");
            sb.append(view2);
            sb.append(" is not the ancestor of child : ");
            sb.append(view);
            Logger.alertErrorInfo(StringBuilderCache.release(sb));
            return null;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("invalid params: child:");
        sb2.append(view);
        sb2.append(",ancestor:");
        sb2.append(view2);
        Logger.alertErrorInfo(StringBuilderCache.release(sb2));
        return null;
    }

    public static void displayToastWithIcon(Context context, int i, String str) {
        displayToast(context, i, str);
    }

    public static void displayToast(Context context, String str, int i) {
        displayToastInternal(context, 0, str, 0, i);
    }

    public static void displayToastWithIcon(Context context, int i, int i2) {
        displayToast(context, i, context.getString(i2));
    }

    public static void displayLongTimeToast(Context context, int i, int i2) {
        if (context == null) {
            return;
        }
        String string = context.getString(i2);
        if (StringUtils.isEmpty(string)) {
            return;
        }
        displayToastInternal(context, i, string, 1, 17);
    }

    public static void displayToast(Context context, int i, String str) {
        displayToastInternal(context, i, str, 0, 17);
    }

    public static void setClickListener(boolean z, View view, View.OnClickListener onClickListener) {
        if (view == null) {
            return;
        }
        if (z) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, onClickListener);
            view.setClickable(true);
        } else {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, null);
            view.setClickable(false);
        }
    }

    public static void setLayoutParams(View view, int i, int i2) {
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams == null) {
            return;
        }
        if (i != Integer.MIN_VALUE) {
            layoutParams.width = i;
        }
        if (i2 != Integer.MIN_VALUE) {
            layoutParams.height = i2;
        }
    }

    public static void updateLayout(View view, int i, int i2) {
        ViewGroup.LayoutParams layoutParams;
        if (view != null && (layoutParams = view.getLayoutParams()) != null) {
            if (layoutParams.width == i && layoutParams.height == i2) {
                return;
            }
            if (i != -3) {
                layoutParams.width = i;
            }
            if (i2 != -3) {
                layoutParams.height = i2;
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, layoutParams);
        }
    }

    public static void displayToast(Context context, int i, int i2) {
        displayToast(context, context.getString(i), i2);
    }

    public static void setViewBackgroundWithPadding(View view, Resources resources, int i) {
        if (view == null) {
            return;
        }
        int paddingLeft = view.getPaddingLeft();
        int paddingRight = view.getPaddingRight();
        int paddingTop = view.getPaddingTop();
        int paddingBottom = view.getPaddingBottom();
        view.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(resources, i));
        view.setPadding(paddingLeft, paddingTop, paddingRight, paddingBottom);
    }

    public static void getLocationInUpView(View view, View view2, int[] iArr, boolean z) {
        if (view != null && view2 != null && iArr != null && iArr.length >= 2) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationInWindow(view, iArr);
            int i = iArr[0];
            int i2 = iArr[1];
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationInWindow(view2, iArr);
            int width = iArr[0] - i;
            int height = iArr[1] - i2;
            if (z) {
                width += view2.getWidth() / 2;
                height += view2.getHeight() / 2;
            }
            iArr[0] = width;
            iArr[1] = height;
        }
    }

    public static void expandClickRegion(final View view, final int i, final int i2, final int i3, final int i4) {
        TimonTransmit.android_view_View_post(view, new Runnable() { // from class: com.bytedance.common.utility.UIUtils.2
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                Rect rect = new Rect();
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getHitRect(view, rect);
                rect.top += i2;
                rect.bottom += i4;
                rect.left += i;
                rect.right += i3;
                TouchDelegate touchDelegate = new TouchDelegate(rect, view);
                if (View.class.isInstance(view.getParent())) {
                    ((View) view.getParent()).setTouchDelegate(touchDelegate);
                }
            }
        });
    }

    public static void updateLayoutMargin(View view, int i, int i2, int i3, int i4) {
        ViewGroup.LayoutParams layoutParams;
        if (view != null && (layoutParams = view.getLayoutParams()) != null && (layoutParams instanceof ViewGroup.MarginLayoutParams)) {
            updateMargin(view, (ViewGroup.MarginLayoutParams) layoutParams, i, i2, i3, i4);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void displayToastInternal(final Context context, final int i, final String str, int i2, final int i3) {
        final int i4 = i2;
        if (context != 0 && !StringUtils.isEmpty(str)) {
            if (!isInUIThread()) {
                TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
                QmiHandler.setName2(transmitHandler, "UIUtils_displayToastInternal");
                transmitHandler.post(new Runnable() { // from class: com.bytedance.common.utility.UIUtils.1
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public void run() {
                        UIUtils.displayToastInternal(context, i, str, i4, i3);
                    }
                });
                return;
            }
            ToastHook toastHook = sToastHook;
            if (toastHook != null && toastHook.showToast(context, i, str, i4, i3)) {
                return;
            }
            if (context instanceof ICustomToast) {
                if (i4 == 1) {
                    ((ICustomToast) context).showCustomLongToast(i, str);
                    return;
                }
                ICustomToast iCustomToast = (ICustomToast) context;
                if (i4 == 0) {
                    i4 = Constants.ASSEMBLE_PUSH_RETRY_INTERVAL;
                }
                iCustomToast.showCustomToast(i, str, i4, i3);
                return;
            }
            try {
                Toast toastMakeText = Toast.makeText(context, str, i4);
                if (toastMakeText == null) {
                    return;
                }
                toastMakeText.setGravity(i3, 0, 0);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_toastShow_com_ss_android_ugc_aweme_lancet_DesignBugFixLancet_show(toastMakeText);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.com.uti1.UIUtils", "displayToastInternal", "java/lang/Exception", ProfileManager.VERSION);
                Logger.throwException(e);
            }
        }
    }

    public static void ellipseSingleLineStr(String str, int i, Paint paint, int i2, EllipsisMeasureResult ellipsisMeasureResult) {
        if (i > i2 && !StringUtils.isEmpty(str)) {
            int iFloatToIntBig = floatToIntBig(paint.measureText(str));
            if (iFloatToIntBig <= i) {
                ellipsisMeasureResult.ellipsisStr = str;
                ellipsisMeasureResult.length = iFloatToIntBig;
                return;
            }
            StringBuilder sb = new StringBuilder();
            int iBreakText = paint.breakText(str, 0, str.length(), true, i - i2, null);
            if (iBreakText < 1) {
                ellipsisMeasureResult.ellipsisStr = "";
                ellipsisMeasureResult.length = 0;
                return;
            } else {
                sb.append(str.substring(0, iBreakText));
                sb.append((char) 8230);
                ellipsisMeasureResult.ellipsisStr = sb.toString();
                ellipsisMeasureResult.length = i;
                return;
            }
        }
        ellipsisMeasureResult.ellipsisStr = "";
        ellipsisMeasureResult.length = 0;
    }

    public static void updateMargin(View view, ViewGroup.MarginLayoutParams marginLayoutParams, int i, int i2, int i3, int i4) {
        if (view != null && marginLayoutParams != null) {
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
