package com.bytedance.dux.toast;

import X.C1CMM;
import Y.ACListenerS16S0200000_2;
import android.content.Context;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.dux.api.DuxComponent;
import com.bytedance.dux.drawable.CircleProgressDrawable;
import com.bytedance.dux.toast.DuxToast;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes23.dex */
public final class CircleLoadingDialog {
    public final PopupToast LIZ;
    public final TextView LIZIZ;
    public final CircleProgressDrawable LIZJ;
    public final TextView LIZLLL;
    public final View LJ;
    public int LJFF;

    static {
        DuxComponent duxComponent = DuxComponent.DIALOG;
    }

    public final void LIZ() {
        this.LIZ.hidePopupToast();
    }

    public final void LIZLLL() {
        this.LIZ.showToast();
        DuxToast.lastShownPopup = new WeakReference<>(this.LIZ);
    }

    public final void LIZIZ(CharSequence value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this.LIZLLL.setText(value);
    }

    public final void setAllowOutsideClick(boolean z) {
        if (z) {
            this.LIZ.allowClickable();
        } else {
            this.LIZ.LIZ();
        }
    }

    public final void LIZJ(int i) {
        this.LJFF = i;
        this.LIZJ.setProgress(i);
        TextView textView = this.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(i);
        sb.append('%');
        textView.setText(StringBuilderCache.release(sb));
    }

    public final void setCancelVisible(boolean z) {
        if (z) {
            this.LJ.setVisibility(0);
        } else {
            this.LJ.setVisibility(8);
        }
    }

    public CircleLoadingDialog(Context context, DuxToast.onLoadingCancelListener onloadingcancellistener) throws Throwable {
        Intrinsics.checkNotNullParameter(context, "context");
        C1CMM c1cmmLIZ = C1CMM.LJFF.LIZ(false);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d0bed, null, false);
        PopupToast popupToast = new PopupToast(context, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        this.LIZ = popupToast;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.xwy);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        TextView textView = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        this.LIZIZ = textView;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.kif);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        ImageView imageView = (ImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        CircleProgressDrawable circleProgressDrawable = new CircleProgressDrawable(context);
        this.LIZJ = circleProgressDrawable;
        imageView.setImageDrawable(circleProgressDrawable);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.text);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        TextView textView2 = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        this.LIZLLL = textView2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.c_x_res_0x7f0a19ab);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
        this.LJ = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        if (onloadingcancellistener != null) {
            ViewExtensionsKt.LJIIIIZZ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4);
            popupToast.allowClickable();
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, new ACListenerS16S0200000_2(onloadingcancellistener, this, 203));
        if (c1cmmLIZ != null) {
            Float fLJ = c1cmmLIZ.LJ();
            if (fLJ != null) {
                textView2.setTextSize(1, fLJ.floatValue());
            }
            Float fLIZJ = c1cmmLIZ.LIZJ();
            if (fLIZJ != null) {
                float fFloatValue = fLIZJ.floatValue();
                ViewGroup.LayoutParams layoutParams = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4.getLayoutParams();
                if (layoutParams != null) {
                    layoutParams.width = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, fFloatValue, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                    layoutParams.height = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, fFloatValue, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, layoutParams);
                } else {
                    throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
                }
            }
            textView.setTextSize(1, 13.0f);
            ViewGroup.LayoutParams layoutParams2 = imageView.getLayoutParams();
            if (layoutParams2 != null) {
                float f = 40;
                layoutParams2.width = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                layoutParams2.height = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(imageView, layoutParams2);
                return;
            }
            throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
        }
    }
}
