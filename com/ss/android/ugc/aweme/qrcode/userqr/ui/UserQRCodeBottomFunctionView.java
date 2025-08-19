package com.ss.android.ugc.aweme.qrcode.userqr.ui;

import X.C0XNL;
import X.C838450Wo4;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.utils.ViewExtensionFunctionsKt;
import defpackage.v2;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS851S0100000_20;
import kotlin.jvm.internal.ALambdaS904S0100000_20;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public final class UserQRCodeBottomFunctionView extends RelativeLayout implements View.OnTouchListener {
    public ImageView a;
    public final Lazy b;
    public final Lazy c;
    public DmtTextView d;

    public final ImageView getIvAnim() {
        return (ImageView) this.b.getValue();
    }

    public final View getIvAnimCircle() {
        return (View) this.c.getValue();
    }

    public final String getBtnText() {
        CharSequence text;
        String string;
        DmtTextView dmtTextView = this.d;
        if (dmtTextView == null || (text = dmtTextView.getText()) == null || (string = text.toString()) == null) {
            return "";
        }
        return string;
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.qr.userqr.ui.UserQRCodeBottomFunctionView", "com_ss_android_ugc_aweme_qrcode_userqr_ui_UserQRCodeBottomFunctionView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void setBtnText(String text) {
        Intrinsics.checkNotNullParameter(text, "text");
        DmtTextView dmtTextView = this.d;
        if (dmtTextView != null) {
            dmtTextView.setText(text);
        }
        DmtTextView dmtTextView2 = this.d;
        if (dmtTextView2 != null) {
            dmtTextView2.setContentDescription("");
        }
        StringBuilder sb = new StringBuilder();
        sb.append(text);
        sb.append(getContext().getResources().getString(R.string.__res_0x7f110ec0));
        setContentDescription(sb);
    }

    public final void setData(C838450Wo4 param) {
        ImageView imageView;
        Intrinsics.checkNotNullParameter(param, "param");
        String str = param.LIZ;
        if (str == null) {
            return;
        }
        int i = param.LIZIZ;
        if (i != 0 && (imageView = this.a) != null) {
            imageView.setImageResource(i);
        }
        DmtTextView dmtTextView = this.d;
        if (dmtTextView != null) {
            dmtTextView.setText(str);
        }
        DmtTextView dmtTextView2 = this.d;
        if (dmtTextView2 != null) {
            dmtTextView2.setContentDescription("");
        }
        StringBuilder sb = new StringBuilder();
        sb.append(str);
        sb.append(getContext().getResources().getString(R.string.__res_0x7f110ec0));
        setContentDescription(sb);
        ViewExtensionFunctionsKt.onDebounceClick(1000L, this, new ALambdaS904S0100000_20(param, 286));
    }

    public UserQRCodeBottomFunctionView(Context context, AttributeSet attributeSet) throws Throwable {
        GradientDrawable gradientDrawable;
        super(context, attributeSet);
        this.b = LazyKt__LazyJVMKt.lazy(new ALambdaS851S0100000_20(this, 640));
        this.c = LazyKt__LazyJVMKt.lazy(new ALambdaS851S0100000_20(this, 641));
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(getContext()), R.layout.__res_0x7f0d2c31, this, true);
        this.a = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.m3b);
        this.d = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id._2a7_res_0x7f0ab838);
        ImageView imageView = this.a;
        Drawable background = imageView != null ? imageView.getBackground() : null;
        if ((background instanceof GradientDrawable) && (gradientDrawable = (GradientDrawable) background) != null) {
            gradientDrawable.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor1(getContext(), R.color.__res_0x7f060078));
        }
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(this, this);
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View v, MotionEvent event) {
        Intrinsics.checkNotNullParameter(v, "v");
        Intrinsics.checkNotNullParameter(event, "event");
        int action = event.getAction();
        if (action != 0) {
            if (action == 1) {
                v.animate().scaleX(1.0f).scaleY(1.0f).alpha(1.0f).start();
            }
        } else {
            v.animate().scaleX(0.9f).scaleY(0.9f).alpha(0.75f).start();
        }
        return super.onTouchEvent(event);
    }
}
