package com.bytedance.dux.toast;

import X.C1920870zyc;
import X.C1EI8;
import X.C2337151GTu;
import Y.ACListenerS60S0200000_49;
import android.app.Activity;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;
import androidx.core.content.ContextCompat;
import androidx.core.graphics.drawable.DrawableCompat;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleEventObserver;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.ProcessLifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.ug.expore.LowMauUserOptServiceImpl;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.api.DuxComponent;
import com.bytedance.dux.drawable.DoubleColorBallAnimationView;
import com.bytedance.dux.toast.DuxToast;
import com.bytedance.dux.tools.DuxUnitExtensionKt;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.experiment.ToastOptConfigAb;
import com.ss.android.ugc.aweme.lancet.DuxToastLancet;
import java.lang.ref.WeakReference;

/* loaded from: classes46.dex */
public class DuxToast {
    public static int style;
    public static final DuxComponent LABEL = DuxComponent.TOAST;
    public static final LifecycleEventObserver lifecycleEventObserver = new LifecycleEventObserver() { // from class: X.09A2
        @Override // androidx.lifecycle.LifecycleEventObserver
        public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
            WeakReference<Toast> weakReference;
            if (event == Lifecycle.Event.ON_STOP && (weakReference = DuxToast.lastShownToast) != null && weakReference.get() != null) {
                DuxToast.lastShownToast.get().cancel();
            }
        }
    };
    public static WeakReference<Toast> lastShownToast = new WeakReference<>(null);
    public static WeakReference<PopupToast> lastShownPopup = new WeakReference<>(null);

    /* loaded from: classes23.dex */
    public interface onLoadingCancelListener {
        void LIZ(PopupToast popupToast);
    }

    public static void showSystemToast(Context context, int i, Drawable drawable, int i2, CharSequence charSequence, int i3, Drawable drawable2, int i4, int i5, int i6, int i7, int i8) {
        com_bytedance_dux_toast_DuxToast_com_ss_android_ugc_aweme_lancet_DuxToastLancet_showSystemToast(context, i, drawable, i2, charSequence, i3, drawable2, i4, i5, i6, i7, i8);
    }

    public static void showSystemToast(Context context, View view) {
        showSystemToast(context, view, 17, 0, 0, 1);
    }

    public static Drawable buildContainerBgDrawable(boolean z, int i) {
        GradientDrawable gradientDrawable = new GradientDrawable();
        if (i <= 0) {
            if (!z) {
                i = 56;
            } else {
                i = 12;
            }
        }
        gradientDrawable.setCornerRadius(DuxUnitExtensionKt.dp2px(i));
        gradientDrawable.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#E6393B44"));
        return gradientDrawable;
    }

    public static void showCustomToast(Context context, View view) {
        PopupToast popupToast = new PopupToast(context, view);
        popupToast.showToast(0, 0, 17, popupToast.LIZ);
        lastShownPopup = new WeakReference<>(popupToast);
    }

    public static void showFailToast(Context context, String str) {
        Drawable drawable = ContextCompat.getDrawable(context, R.drawable.__res_0x7f08300d);
        if (drawable == null) {
            return;
        }
        DrawableCompat.wrap(drawable);
        DrawableCompat.setTint(drawable, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.__res_0x7f060096));
        showToast(context, str, drawable);
    }

    public static void showSuccessToast(Context context, String str) {
        Drawable drawable = ContextCompat.getDrawable(context, R.drawable.__res_0x7f082b8f);
        if (drawable == null) {
            return;
        }
        DrawableCompat.wrap(drawable);
        DrawableCompat.setTint(drawable, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.__res_0x7f060096));
        showToast(context, str, drawable);
    }

    public static void showText(Context context, int i) {
        showSystemToast(context, 0, null, i, null, 0, null);
    }

    public static void showText(Context context, CharSequence charSequence) {
        showSystemToast(context, 0, null, 0, charSequence, 0, null);
    }

    public static PopupToast showDoubleBallLoadingToast(Context context, CharSequence charSequence) {
        DoubleColorBallAnimationView doubleColorBallAnimationView;
        View viewInflate = LayoutInflater.from(context).inflate(R.layout.__res_0x7f0d0bf6, (ViewGroup) null);
        PopupToast popupToast = new PopupToast(context, viewInflate);
        popupToast.showToast();
        try {
            if (!popupToast.LJIIIZ && (doubleColorBallAnimationView = (DoubleColorBallAnimationView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.fnp)) != null && doubleColorBallAnimationView.LIZJ()) {
                doubleColorBallAnimationView.setVisibility(0);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.du.toa.dux6", "sdou1balloatoa", "java/lang/Exception", ProfileManager.VERSION);
        }
        lastShownPopup = new WeakReference<>(popupToast);
        return popupToast;
    }

    public static PopupToast showCustomToast(Context context, View view, int i) {
        PopupToast popupToast = new PopupToast(context, view);
        popupToast.showToast();
        lastShownPopup = new WeakReference<>(popupToast);
        return popupToast;
    }

    public static void showText(Context context, int i, int i2) {
        showSystemToast(context, 0, null, i, null, i2, null);
    }

    public static void showToast(Context context, int i, int i2) {
        showSystemToast(context, i2, null, i, null, 0, null);
    }

    public static void showText(Context context, CharSequence charSequence, int i) {
        showSystemToast(context, 0, null, 0, charSequence, i, null);
    }

    public static void showToast(Context context, CharSequence charSequence, int i) {
        showSystemToast(context, i, null, 0, charSequence, 0, null);
    }

    public static void showFailToast(Context context, Drawable drawable, String str) {
        DrawableCompat.wrap(drawable);
        DrawableCompat.setTint(drawable, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.__res_0x7f060096));
        showToast(context, str, drawable);
    }

    public static void showSuccessToast(Context context, Drawable drawable, String str) {
        DrawableCompat.wrap(drawable);
        DrawableCompat.setTint(drawable, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.__res_0x7f060096));
        showToast(context, str, drawable);
    }

    public static void showToast(Context context, int i, Drawable drawable) {
        showSystemToast(context, 0, drawable, i, null, 0, null);
    }

    public static PopupToast showDoubleBallLoadingToast(Context context, CharSequence charSequence, onLoadingCancelListener onloadingcancellistener) {
        DoubleColorBallAnimationView doubleColorBallAnimationView;
        View viewInflate = LayoutInflater.from(context).inflate(R.layout.__res_0x7f0d0bf6, (ViewGroup) null);
        PopupToast popupToast = new PopupToast(context, viewInflate);
        popupToast.showToast();
        try {
            if (!popupToast.LJIIIZ && (doubleColorBallAnimationView = (DoubleColorBallAnimationView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.fnp)) != null && doubleColorBallAnimationView.LIZJ()) {
                doubleColorBallAnimationView.setVisibility(0);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.du.toa.dux6", "sdou1balloatoa", "java/lang/Exception", ProfileManager.VERSION);
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.c_x_res_0x7f0a19ab);
        popupToast.allowClickable();
        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(0);
        ViewExtensionsKt.LIZJ(DuxUnitExtensionKt.dp2px(44), DuxUnitExtensionKt.dp2px(44), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new ACListenerS60S0200000_49(onloadingcancellistener, popupToast, 5));
        lastShownPopup = new WeakReference<>(popupToast);
        return popupToast;
    }

    public static void showToast(Context context, CharSequence charSequence, Drawable drawable) {
        showSystemToast(context, 0, drawable, 0, charSequence, 0, null);
    }

    public static void showText(Context context, CharSequence charSequence, Drawable drawable) {
        showSystemToast(context, 0, null, 0, charSequence, 0, drawable);
    }

    public static void showText(Context context, CharSequence charSequence, int i, int i2, int i3) {
        showSystemToast(context, 0, null, 0, charSequence, 0, null, i, i2, i3);
    }

    public static void showSystemToast(Context context, View view, int i, int i2, int i3, int i4) {
        Toast toast = new Toast(context.getApplicationContext());
        toast.setDuration(i4);
        toast.setGravity(i, i2, i3);
        toast.setView(view);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_toastShow_com_ss_android_ugc_aweme_lancet_DesignBugFixLancet_show(toast);
        lastShownToast = new WeakReference<>(toast);
        ProcessLifecycleOwner.get().getLifecycle().addObserver(lifecycleEventObserver);
    }

    public static void showSystemToast(Context context, int i, Drawable drawable, int i2, CharSequence charSequence, int i3, Drawable drawable2) {
        showSystemToast(context, i, drawable, i2, charSequence, i3, drawable2, 17, 0, 0, -1, 1);
    }

    public static void showText(Context context, CharSequence charSequence, int i, int i2, int i3, int i4, int i5) {
        showSystemToast(context, 0, null, 0, charSequence, 0, null, i, i2, i3, i4, i5);
    }

    public static void showText(Context context, CharSequence charSequence, Drawable drawable, int i, int i2, int i3, int i4, int i5) {
        showSystemToast(context, 0, null, 0, charSequence, 0, drawable, i, i2, i3, i4, i5);
    }

    public static void showSystemToast(Context context, int i, Drawable drawable, int i2, CharSequence charSequence, int i3, Drawable drawable2, int i4, int i5, int i6) {
        showSystemToast(context, i, drawable, i2, charSequence, i3, drawable2, i4, i5, i6, -1, 1);
    }

    public static void com_bytedance_dux_toast_DuxToast_com_ss_android_ugc_aweme_lancet_DuxToastLancet_showSystemToast(Context context, int i, Drawable drawable, int i2, CharSequence charSequence, int i3, Drawable drawable2, int i4, int i5, int i6, int i7, int i8) {
        CharSequence string;
        boolean z;
        Activity currentActivity = AppMonitor.INSTANCE.getCurrentActivity();
        if (i2 != 0) {
            string = context.getText(i2).toString();
        } else {
            string = charSequence;
        }
        if (string != null) {
            C2337151GTu.LIZIZ(i8, "system", string);
        }
        if (i == 0 && drawable == null) {
            z = false;
        } else {
            z = true;
        }
        C1920870zyc c1920870zycLIZ = ToastOptConfigAb.LIZ(i4, currentActivity, z);
        if (c1920870zycLIZ.LIZIZ) {
            if (currentActivity != null) {
                C1EI8.LIZ(currentActivity, i, drawable, i2, charSequence, i3, drawable2, i8);
                return;
            }
        } else if (currentActivity != null) {
            LowMauUserOptServiceImpl.LJIIIIZZ().LIZLLL(DuxToastLancet.getToastStyle(z), i4, i8, string, c1920870zycLIZ.LIZ);
        }
        com_bytedance_dux_toast_DuxToast__showSystemToast$___twin___(context, i, drawable, i2, charSequence, i3, drawable2, i4, i5, i6, i7, i8);
    }

    public static void com_bytedance_dux_toast_DuxToast__showSystemToast$___twin___(Context context, int i, Drawable drawable, int i2, CharSequence charSequence, int i3, Drawable drawable2, int i4, int i5, int i6, int i7, int i8) {
        try {
            View viewInflate = LayoutInflater.from(context).inflate(R.layout.__res_0x7f0d0c26, (ViewGroup) null);
            ImageView imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.icon);
            LinearLayout linearLayout = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id._0r7_res_0x7f0aae49);
            TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.text);
            textView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.ConstTextInverse));
            if (i2 != 0) {
                textView.setText(i2);
            } else {
                textView.setText(charSequence);
            }
            if (i3 != 0) {
                textView.setCompoundDrawablesWithIntrinsicBounds(i3, 0, 0, 0);
            } else {
                textView.setCompoundDrawablesWithIntrinsicBounds(drawable2, (Drawable) null, (Drawable) null, (Drawable) null);
            }
            if (i == 0) {
                if (drawable != null) {
                    imageView.setImageDrawable(drawable);
                    linearLayout.setBackground(buildContainerBgDrawable(true, i7));
                } else {
                    imageView.setVisibility(8);
                    linearLayout.setMinimumHeight(0);
                    linearLayout.setMinimumWidth(0);
                    int iDp2px = DuxUnitExtensionKt.dp2px(10);
                    int iDp2px2 = DuxUnitExtensionKt.dp2px(16);
                    linearLayout.setPadding(iDp2px2, iDp2px, iDp2px2, iDp2px);
                    linearLayout.setBackground(buildContainerBgDrawable(false, i7));
                }
            } else {
                imageView.setImageResource(i);
                linearLayout.setBackground(buildContainerBgDrawable(true, i7));
            }
            if (style == 1) {
                showCustomToast(context, viewInflate);
            } else {
                showSystemToast(context, viewInflate, i4, i5, i6, i8);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.du.toa.dux6", "com_bytedance_dux_toast_DuxToast__showSystemToast$___twin___", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }
}
