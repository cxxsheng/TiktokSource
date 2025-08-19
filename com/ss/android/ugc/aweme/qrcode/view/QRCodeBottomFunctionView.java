package com.ss.android.ugc.aweme.qrcode.view;

import X.C0XNL;
import X.C831770WdI;
import X.C834310WhO;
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
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS835S0100000_4;
import kotlin.jvm.internal.ALambdaS888S0100000_4;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes45.dex */
public final class QRCodeBottomFunctionView extends RelativeLayout implements View.OnTouchListener {
    public ImageView a;
    public final Lazy b;
    public final Lazy c;
    public DmtTextView d;
    public final C834310WhO e;

    private final ImageView getIvAnim() {
        return (ImageView) this.b.getValue();
    }

    private final View getIvAnimCircle() {
        return (View) this.c.getValue();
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.qr.v.QRCodeBottomFunctionView", "com_ss_android_ugc_aweme_qrcode_view_QRCodeBottomFunctionView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public QRCodeBottomFunctionView(Context context, AttributeSet attributeSet) throws Throwable {
        GradientDrawable gradientDrawable;
        super(context, attributeSet);
        this.b = LazyKt__LazyJVMKt.lazy(new ALambdaS835S0100000_4(this, 634));
        this.c = LazyKt__LazyJVMKt.lazy(new ALambdaS835S0100000_4(this, 635));
        this.e = new C834310WhO();
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(getContext()), R.layout.__res_0x7f0d2c30, this, true);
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
                this.e.getClass();
                v.animate().scaleX(1.0f).scaleY(1.0f).alpha(1.0f).start();
            }
        } else {
            this.e.getClass();
            v.animate().scaleX(0.9f).scaleY(0.9f).alpha(0.75f).start();
        }
        return super.onTouchEvent(event);
    }

    public final void LIZ(String str, Integer num, Integer num2, Function0 function0) {
        GradientDrawable gradientDrawable;
        ImageView imageView;
        if (str != null && num != null) {
            num.intValue();
            if (num.intValue() != 0 && (imageView = this.a) != null) {
                imageView.setImageResource(num.intValue());
            }
            DmtTextView dmtTextView = this.d;
            if (dmtTextView != null) {
                dmtTextView.setText(str);
            }
            if (num2 != null) {
                ImageView imageView2 = this.a;
                Drawable background = null;
                if (imageView2 != null) {
                    background = imageView2.getBackground();
                }
                if ((background instanceof GradientDrawable) && (gradientDrawable = (GradientDrawable) background) != null) {
                    gradientDrawable.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor1(getContext(), num2.intValue()));
                }
            }
            C831770WdI.LIZLLL(getContext(), this, 0.0f);
            DmtTextView dmtTextView2 = this.d;
            if (dmtTextView2 != null) {
                dmtTextView2.setContentDescription("");
            }
            StringBuilder sb = new StringBuilder();
            sb.append(str);
            sb.append(getContext().getResources().getString(R.string.__res_0x7f110ec0));
            setContentDescription(sb);
            ViewExtensionFunctionsKt.onDebounceClick(1000L, this, new ALambdaS888S0100000_4(function0, (Function0<Unit>) 661));
        }
    }
}
