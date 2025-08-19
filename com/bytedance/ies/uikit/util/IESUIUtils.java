package com.bytedance.ies.uikit.util;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Point;
import android.graphics.drawable.Drawable;
import android.view.KeyCharacterMap;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Toast;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.util.HoneyCombMR2V13Compat;
import com.bytedance.common.util.JellyBeanV16Compat;
import com.bytedance.common.utility.ICustomToast;
import com.bytedance.common.utility.Logger;
import com.bytedance.common.utility.StringUtils;
import com.bytedance.ies.im.core.exp.ImSdkSlowDbOpCostLimitSettings;
import com.bytedance.ies.uikit.toast.ICustomViewToast;
import com.bytedance.ies.uikit.toast.IDurationToast;
import com.bytedance.ies.uikit.toast.IViewInflatedListener;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;

/* loaded from: classes22.dex */
public class IESUIUtils {
    public static final int getNavigationBarHeight(Context context) {
        int dimensionPixelSize = 0;
        if (context == null) {
            return 0;
        }
        boolean zDeviceHasKey = KeyCharacterMap.deviceHasKey(3);
        int iCom_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier(context.getResources(), "navigation_bar_height", "dimen", "android");
        if (zDeviceHasKey && iCom_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier <= 0) {
            return 0;
        }
        try {
            dimensionPixelSize = context.getResources().getDimensionPixelSize(iCom_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier);
            return dimensionPixelSize;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ie.uik.uti.IESUIUtils", "getNavigationBarHeight", "java/lang/Throwable", ProfileManager.VERSION);
            return dimensionPixelSize;
        }
    }

    public static boolean isChildWidthCountLTParentWidth(ViewGroup viewGroup) {
        if (viewGroup == null || viewGroup.getChildCount() == 0) {
            return false;
        }
        int childCount = viewGroup.getChildCount();
        int width = viewGroup.getWidth();
        int width2 = 0;
        for (int i = 0; i < childCount; i++) {
            width2 += viewGroup.getChildAt(i).getWidth();
        }
        if (width2 <= width) {
            return false;
        }
        return true;
    }

    public static boolean isMaterialNotification(Context context) {
        if (context == null) {
            return false;
        }
        TypedArray typedArrayObtainStyledAttributes = null;
        try {
            try {
                int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(context.getResources(), R.color.__res_0x7f06151c);
                typedArrayObtainStyledAttributes = context.obtainStyledAttributes(R.style.__res_0x7f1200b5, new int[]{android.R.attr.textColor, android.R.attr.textSize});
                if (iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor == typedArrayObtainStyledAttributes.getColor(0, 0)) {
                    try {
                        typedArrayObtainStyledAttributes.recycle();
                        return true;
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.b.ie.uik.uti.IESUIUtils", "isMaterialNotification", "java/lang/Throwable", ProfileManager.VERSION);
                        return true;
                    }
                }
                typedArrayObtainStyledAttributes.recycle();
                return false;
            } catch (Throwable th2) {
                CatcherTrace.reportThrowable(th2, "c.b.ie.uik.uti.IESUIUtils", "isMaterialNotification", "java/lang/Throwable", ProfileManager.VERSION);
                if (typedArrayObtainStyledAttributes != null) {
                    typedArrayObtainStyledAttributes.recycle();
                    return false;
                }
                return false;
            }
        } catch (Throwable th3) {
            CatcherTrace.reportThrowable(th3, "c.b.ie.uik.uti.IESUIUtils", "isMaterialNotification", "java/lang/Throwable", ProfileManager.VERSION);
            return false;
        }
    }

    public static void setViewBackground(View view, Drawable drawable) {
        JellyBeanV16Compat.setViewBackground(view, drawable);
    }

    public static void displayToast(Context context, int i) {
        if (context == null) {
            return;
        }
        displayToast(context, context.getString(i));
    }

    public static boolean isRecycleViewCanScroll(RecyclerView recyclerView, RecyclerView.Adapter adapter) {
        if (recyclerView == null || adapter == null) {
            return false;
        }
        if (adapter.getItemCount() <= recyclerView.getChildCount() && !isChildWidthCountLTParentWidth(recyclerView)) {
            return false;
        }
        return true;
    }

    public static final String getDisplayCount(long j, String str) {
        if (j > ImSdkSlowDbOpCostLimitSettings.DEFAULT) {
            String str2 = String.format("%.1f", Double.valueOf((j * 1.0d) / 10000.0d));
            if ('0' == str2.charAt(str2.length() - 1)) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(str2.substring(0, str2.length() - 2));
                sb.append(str);
                return StringBuilderCache.release(sb);
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(str2);
            sb2.append(str);
            return StringBuilderCache.release(sb2);
        }
        return String.valueOf(j);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void displayToast(Context context, String str) {
        if (context != 0 && !StringUtils.isEmpty(str)) {
            if (context instanceof ICustomToast) {
                ((ICustomToast) context).showCustomToast(str);
                return;
            }
            try {
                Toast toastMakeText = Toast.makeText(context, str, 0);
                if (toastMakeText == null) {
                    return;
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_toastShow_com_ss_android_ugc_aweme_lancet_DesignBugFixLancet_show(toastMakeText);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.ie.uik.uti.IESUIUtils", "dis1toa", "java/lang/Exception", ProfileManager.VERSION);
                Logger.throwException(e);
            }
        }
    }

    public static void displayToast(Context context, int i, long j) {
        if (context == null) {
            return;
        }
        displayToast(context, context.getString(i), j);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void displayToast(Context context, int i, IViewInflatedListener iViewInflatedListener) {
        if (context != 0 && i > 0 && (context instanceof ICustomViewToast)) {
            ((ICustomViewToast) context).showCustomViewToast(i, iViewInflatedListener);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void displayToast(Context context, String str, long j) {
        if (context != 0 && !StringUtils.isEmpty(str)) {
            if (context instanceof IDurationToast) {
                ((IDurationToast) context).showCustomToast(str, j);
                return;
            }
            try {
                Toast toastMakeText = Toast.makeText(context, str, 0);
                if (toastMakeText == null) {
                    return;
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_toastShow_com_ss_android_ugc_aweme_lancet_DesignBugFixLancet_show(toastMakeText);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.ie.uik.uti.IESUIUtils", "dis1toa", "java/lang/Exception", ProfileManager.VERSION);
                Logger.throwException(e);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void displayToast(Context context, int i, IViewInflatedListener iViewInflatedListener, int i2) {
        if (context != 0 && i > 0 && (context instanceof ICustomViewToast)) {
            ((ICustomViewToast) context).showCustomViewToast(i, iViewInflatedListener, i2);
        }
    }

    public static float viewInScreenRate(Context context, View view, int i, Point point, int[] iArr) {
        int measuredHeight;
        if (view == null) {
            return 0.0f;
        }
        HoneyCombMR2V13Compat.getDisplaySize(context, point);
        int i2 = point.y;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(view, iArr);
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams != null) {
            measuredHeight = layoutParams.height;
        } else {
            measuredHeight = view.getMeasuredHeight();
        }
        int i3 = iArr[1] - i;
        int i4 = i3 + measuredHeight;
        if (i4 <= i2) {
            i2 = i4;
        }
        if (i3 > 0) {
            i2 -= i3;
        }
        return i2 / measuredHeight;
    }
}
