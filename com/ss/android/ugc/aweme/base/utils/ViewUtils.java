package com.ss.android.ugc.aweme.base.utils;

import X.C1077670e2c;
import Y.ATListenerS630S0100000_24;
import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.ContextWrapper;
import android.graphics.Rect;
import android.graphics.drawable.GradientDrawable;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewTreeObserver;
import android.view.Window;
import android.widget.TextView;
import androidx.core.view.ViewCompat;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.heytap.mcssdk.constant.MessageConstant;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.setting.OpenOptimizeTakePhotoMaxH;

/* loaded from: classes18.dex */
public class ViewUtils {
    public static ATListenerS630S0100000_24 LJIIIIZZ() {
        return new ATListenerS630S0100000_24(null, 6);
    }

    public static void LJ(View view) {
        if (view != null && LJI(view)) {
            view.setVisibility(8);
        }
    }

    public static boolean LJI(View view) {
        if (view != null && view.getVisibility() == 0) {
            return true;
        }
        return false;
    }

    public static void LJIILLIIL(View view) {
        if (view != null && !LJI(view)) {
            view.setVisibility(0);
        }
    }

    public static Activity getActivity(View view) {
        if (view != null) {
            for (Context context = view.getContext(); context != null; context = ((ContextWrapper) context).getBaseContext()) {
                if (context instanceof Activity) {
                    return (Activity) context;
                }
                if (!(context instanceof ContextWrapper)) {
                    break;
                }
            }
        }
        return null;
    }

    public static Rect LIZLLL(View view) {
        Rect rect = new Rect();
        int[] iArr = new int[2];
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(view, iArr);
        int i = iArr[0];
        rect.set(i, iArr[1], view.getWidth() + i, iArr[1] + view.getHeight());
        return rect;
    }

    public static void LJFF(Dialog dialog) {
        Window window;
        if (dialog != null && (window = dialog.getWindow()) != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_setFlags(window, 1024, 1024);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_setSystemUiVisibility(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window), MessageConstant.MessageType.MESSAGE_LAUNCH_ALARM);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ba.ut.ViewUtils", "histabar", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
    }

    public static void LJIIIZ(Activity activity) {
        int iCom_ss_android_ugc_aweme_lancet_WindowFlagLancet_getSystemUiVisibility = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_getSystemUiVisibility(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(activity.getWindow()));
        if ((iCom_ss_android_ugc_aweme_lancet_WindowFlagLancet_getSystemUiVisibility & 8192) != 8192) {
            ALog.i("ViewUtils", "setLightStatusBar");
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_setSystemUiVisibility(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(activity.getWindow()), iCom_ss_android_ugc_aweme_lancet_WindowFlagLancet_getSystemUiVisibility | 8192);
        }
    }

    public static void LJIIL(Activity activity) {
        Window window = activity.getWindow();
        if (window.getStatusBarColor() == 0) {
            return;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_clearFlags(window, 67108864);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_setSystemUiVisibility(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window), OpenOptimizeTakePhotoMaxH.OPTION_H);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_addFlags(window, Integer.MIN_VALUE);
        window.setStatusBarColor(0);
    }

    public static Activity getActivity(Context context) {
        while (context != null) {
            if (context instanceof Activity) {
                return (Activity) context;
            }
            if (!(context instanceof ContextWrapper)) {
                break;
            }
            context = ((ContextWrapper) context).getBaseContext();
        }
        return null;
    }

    public static boolean LJII(View view) {
        Rect rect = new Rect();
        if (view != null && ViewCompat.isAttachedToWindow(view)) {
            View view2 = view;
            while (view2.getVisibility() == 0 && view2.getAlpha() >= 1.0E-6f) {
                if (view2.getId() != 16908290) {
                    Object parent = view2.getParent();
                    if (parent instanceof View) {
                        view2 = (View) parent;
                    }
                }
                if (view.getGlobalVisibleRect(rect) && !rect.isEmpty()) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return false;
    }

    public static void LIZ(final View view, final ViewTreeObserver.OnGlobalLayoutListener onGlobalLayoutListener) {
        if (view != null) {
            final ViewTreeObserver viewTreeObserver = view.getViewTreeObserver();
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnGlobalLayoutListener(viewTreeObserver, new ViewTreeObserver.OnGlobalLayoutListener() { // from class: X.0e2b
                @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
                public final void onGlobalLayout() {
                    if (!viewTreeObserver.isAlive()) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnGlobalLayoutListener(view.getViewTreeObserver(), this);
                    } else {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnGlobalLayoutListener(viewTreeObserver, this);
                    }
                    onGlobalLayoutListener.onGlobalLayout();
                }
            });
        }
    }

    public static C1077670e2c LIZIZ(float f, int i) {
        return LIZJ(i, -1, 0, new float[]{f, f, f, f});
    }

    public static void LJIIJJI(TextView textView, CharSequence charSequence) {
        if (TextUtils.isEmpty(charSequence)) {
            LJIILIIL(textView, 8);
        } else {
            LJIILIIL(textView, 0);
            LJIIJ(textView, charSequence);
        }
    }

    public static void LJIILIIL(View view, int i) {
        if (view == null || view.getVisibility() == i) {
            return;
        }
        if (i == 0 && view.getAlpha() < Float.MIN_VALUE) {
            view.setAlpha(1.0f);
        }
        view.setVisibility(i);
    }

    public static void LJIILJJIL(boolean z, View... viewArr) {
        int i;
        for (View view : viewArr) {
            if (z) {
                i = 0;
            } else {
                i = 8;
            }
            LJIILIIL(view, i);
        }
    }

    public static void LJIILL(boolean z, View... viewArr) {
        int i;
        for (View view : viewArr) {
            if (view != null) {
                if (z) {
                    i = 0;
                } else {
                    i = 8;
                }
                view.setVisibility(i);
            }
        }
    }

    public static void LJIIJ(TextView textView, CharSequence charSequence) {
        if (textView == null) {
            return;
        }
        if (TextUtils.isEmpty(textView.getText())) {
            if (!TextUtils.isEmpty(charSequence)) {
                textView.setText(charSequence);
            }
        } else {
            if (textView.getText().equals(charSequence)) {
                return;
            }
            textView.setText(charSequence);
        }
    }

    /* JADX WARN: Type inference failed for: r0v8, types: [X.0e2c, android.graphics.drawable.GradientDrawable] */
    public static C1077670e2c LIZJ(int i, int i2, int i3, float[] fArr) {
        float f = fArr[1];
        float f2 = fArr[2];
        float f3 = fArr[3];
        float[] fArr2 = {fArr[0], fArr[0], f, f, f2, f2, f3, f3};
        ?? r0 = new GradientDrawable() { // from class: X.0e2c
            @Override // android.graphics.drawable.GradientDrawable, android.graphics.drawable.Drawable
            public final int getOpacity() {
                return -3;
            }
        };
        r0.setColor(i);
        r0.setCornerRadii(fArr2);
        if (i2 >= 0 && i3 != 0) {
            r0.setStroke(i2, i3);
        }
        return r0;
    }
}
