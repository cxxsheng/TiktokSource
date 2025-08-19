package com.ss.android.ugc.aweme.mate.feedcard.ui;

import X.C0XNL;
import X.C927803dB;
import X.InterfaceC19352610gj;
import X.InterfaceC19364210ib;
import X.InterfaceC19389510mg;
import android.content.Context;
import android.content.res.Configuration;
import android.graphics.drawable.Drawable;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.dux.button.DuxButton;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.drawee.drawable.ScalingUtils;
import com.facebook.drawee.generic.GenericDraweeHierarchy;
import com.facebook.drawee.generic.RoundingParams;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.ui.SmartAvatarBorderView;
import com.ss.android.ugc.aweme.bigcard.AbsFeedCardView;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.utils.ViewExtensionFunctionsKt;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import defpackage.v2;
import kotlin.jvm.internal.ALambdaS922S0100000_38;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes33.dex */
public final class MateObdFeedAddMateCardView extends AbsFeedCardView {
    public final View d;
    public final DuxButton e;
    public final View f;
    public final ImageView g;
    public final TextView h;
    public final TextView i;
    public final DuxButton j;
    public final DuxButton k;
    public final ViewGroup l;

    /* renamed from: m, reason: collision with root package name */
    public InterfaceC19389510mg f11180m;
    public final String n;

    @Override // com.ss.android.ugc.aweme.bigcard.AbsFeedCardView
    public final void LJIILJJIL() {
    }

    @Override // com.ss.android.ugc.aweme.bigcard.AbsFeedCardView
    public final boolean LJIILLIIL() {
        return true;
    }

    @Override // com.ss.android.ugc.aweme.bigcard.AbsFeedCardView
    public View getMCardView() {
        return this.d;
    }

    @Override // com.ss.android.ugc.aweme.bigcard.AbsFeedCardView
    public ImageView getMCloseBtn() {
        return this.g;
    }

    @Override // com.ss.android.ugc.aweme.bigcard.AbsFeedCardView
    public View getMNegativeBtn() {
        return this.f;
    }

    @Override // com.ss.android.ugc.aweme.bigcard.AbsFeedCardView
    public DuxButton getMPositiveBtn() {
        return this.e;
    }

    @Override // com.ss.android.ugc.aweme.bigcard.AbsFeedCardView
    public String getMTag() {
        return this.n;
    }

    @Override // com.ss.android.ugc.aweme.bigcard.AbsFeedCardView
    public final void LJIILIIL() {
        InterfaceC19389510mg interfaceC19389510mg = this.f11180m;
        if (interfaceC19389510mg != null) {
            interfaceC19389510mg.onClickClose();
        }
    }

    @Override // com.ss.android.ugc.aweme.bigcard.AbsFeedCardView
    public final void LJIILL() {
        InterfaceC19389510mg interfaceC19389510mg = this.f11180m;
        if (interfaceC19389510mg != null) {
            interfaceC19389510mg.LIZ();
        }
    }

    @Override // com.ss.android.ugc.aweme.bigcard.AbsFeedCardView
    public final InterfaceC19364210ib LJIIIIZZ() {
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        return new UIParams(context);
    }

    @Override // com.ss.android.ugc.aweme.bigcard.AbsFeedCardView
    public String getMEnterFrom() {
        return getMHelper().getEventType();
    }

    @Override // com.ss.android.ugc.aweme.bigcard.AbsFeedCardView
    public final void LJIIL() {
        ViewExtensionFunctionsKt.onDebounceClick(500L, getMPositiveBtn(), new ALambdaS922S0100000_38(this, 568));
    }

    public final void LJIIZILJ() {
        int i = UIParams.LJ;
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        if (C927803dB.LIZ(context)) {
            TextView textView = this.h;
            int i2 = UIParams.LJI;
            UIUtils.updateLayoutMargin(textView, i2, UIParams.LJIIIIZZ, i2, 0);
            UIUtils.updateLayoutMargin(this.i, i2, UIParams.LJIIJ, i2, 0);
            UIUtils.setTopMargin(this.k, 12.0f);
            UIUtils.setTopMargin(this.j, 12.0f);
            return;
        }
        TextView textView2 = this.h;
        int i3 = UIParams.LJFF;
        UIUtils.updateLayoutMargin(textView2, i3, UIParams.LJII, i3, 0);
        UIUtils.updateLayoutMargin(this.i, i3, UIParams.LJIIIZ, i3, 0);
        UIUtils.setTopMargin(this.k, 20.0f);
        UIUtils.setTopMargin(this.j, 20.0f);
    }

    @Override // com.ss.android.ugc.aweme.bigcard.AbsFeedCardView, X.InterfaceC19365510io
    public final void LIZ(Configuration newConfig) {
        Intrinsics.checkNotNullParameter(newConfig, "newConfig");
        super.LIZ(newConfig);
        TimonTransmit.android_view_View_post(this, new Runnable() { // from class: X.10mf
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.LJIIZILJ();
            }
        });
    }

    @Override // com.ss.android.ugc.aweme.bigcard.AbsFeedCardView, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.mat1.fee73.ui.MateObdFeedAddMateCardView", "com_ss_android_ugc_aweme_mate_feedcard_ui_MateObdFeedAddMateCardView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MateObdFeedAddMateCardView(Context context, InterfaceC19352610gj helper) {
        super(context, helper);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(helper, "helper");
        LayoutInflater.from(context).inflate(R.layout.__res_0x7f0d133b, this);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.n_s_res_0x7f0a5fb8);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.d = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._6w_res_0x7f0a0577);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.e = (DuxButton) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.s4d);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        this.f = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.mov);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
        this.g = (ImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        this.h = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._6y_res_0x7f0a0579);
        this.i = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._6x_res_0x7f0a0578);
        this.j = (DuxButton) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.s4d);
        this.k = (DuxButton) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._6w_res_0x7f0a0577);
        this.l = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.avatar_container);
        this.n = "MateObdFeedAddMateCardView";
    }

    public static void LJIJ(SmartAvatarBorderView smartAvatarBorderView, User user, int i) {
        smartAvatarBorderView.setBorderColor(R.color.ConstTextInverse);
        smartAvatarBorderView.setBorderWidth(4);
        RoundingParams roundingParams = smartAvatarBorderView.getHierarchy().getRoundingParams();
        if (roundingParams != null) {
            roundingParams.setPadding(0.0f);
        }
        GenericDraweeHierarchy hierarchy = smartAvatarBorderView.getHierarchy();
        Drawable drawable = ContextCompat.getDrawable(smartAvatarBorderView.getContext(), R.drawable.__res_0x7f082114);
        ScalingUtils.ScaleType scaleType = ScalingUtils.ScaleType.FIT_XY;
        hierarchy.setPlaceholderImage(drawable, scaleType);
        smartAvatarBorderView.getHierarchy().setFailureImage(ContextCompat.getDrawable(smartAvatarBorderView.getContext(), R.drawable.__res_0x7f082115), scaleType);
        if (user != null) {
            smartAvatarBorderView.LJI(user.getAvatarMedium(), i, i, "MateObdFeedAddMateCardView", false);
        }
    }
}
