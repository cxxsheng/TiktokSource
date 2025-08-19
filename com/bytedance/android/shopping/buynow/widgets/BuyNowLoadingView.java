package com.bytedance.android.shopping.buynow.widgets;

import X.C0XNL;
import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.imagex.ImageHelper;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.android.shopping.buynow.components.SkeletonMode;
import com.bytedance.android.ui.base.widget.round.RoundConstraintLayout;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.drawee.view.SimpleDraweeView;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class BuyNowLoadingView extends RoundConstraintLayout {
    public static final /* synthetic */ int h = 0;
    public final BuyNowDoubleColorBallAnimationView c;
    public final SimpleDraweeView d;
    public final SimpleDraweeView e;
    public final SimpleDraweeView f;
    public final SimpleDraweeView g;

    public final void E1() {
        this.c.LIZJ();
        setVisibility(8);
        this.d.setVisibility(8);
        this.e.setVisibility(8);
        this.f.setVisibility(8);
        this.g.setVisibility(8);
    }

    @Override // com.bytedance.android.ui.base.widget.round.RoundConstraintLayout, androidx.constraintlayout.widget.ConstraintLayout, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.b.a.sh.buy.wid.BuyNowLoadingView", "com_bytedance_android_shopping_buynow_widgets_BuyNowLoadingView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public BuyNowLoadingView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BuyNowLoadingView(Context context, AttributeSet attributeSet, int i) throws Throwable {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d05f4, this, true);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.py1);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.c = (BuyNowDoubleColorBallAnimationView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.t1i);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.d = (SimpleDraweeView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._3rx_res_0x7f0ac12f);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        this.e = (SimpleDraweeView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.vj__res_0x7f0a8d68);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
        this.f = (SimpleDraweeView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.e60);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, "findViewById(...)");
        this.g = (SimpleDraweeView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5;
    }

    public final void D1(boolean z, boolean z2, SkeletonMode skeletonMode) {
        setVisibility(0);
        if (z2) {
            this.c.LIZIZ();
        }
        if (z) {
            if (skeletonMode == SkeletonMode.ONLY_PAY) {
                this.f.setVisibility(0);
                ImageHelper imageHelper = ImageHelper.INSTANCE;
                SimpleDraweeView simpleDraweeView = this.f;
                imageHelper.getClass();
                ImageHelper.LIZ(simpleDraweeView, R.drawable.__res_0x7f080ee3);
                return;
            }
            if (skeletonMode == SkeletonMode.CONTINUE_PAY) {
                this.g.setVisibility(0);
                ImageHelper imageHelper2 = ImageHelper.INSTANCE;
                SimpleDraweeView simpleDraweeView2 = this.g;
                imageHelper2.getClass();
                ImageHelper.LIZ(simpleDraweeView2, R.drawable.__res_0x7f0816ab);
                return;
            }
            if (skeletonMode == SkeletonMode.ULTIMATE) {
                this.e.setVisibility(0);
                ImageHelper imageHelper3 = ImageHelper.INSTANCE;
                SimpleDraweeView simpleDraweeView3 = this.e;
                imageHelper3.getClass();
                ImageHelper.LIZ(simpleDraweeView3, R.drawable.__res_0x7f0873fc);
                return;
            }
            this.d.setVisibility(0);
            ImageHelper imageHelper4 = ImageHelper.INSTANCE;
            SimpleDraweeView simpleDraweeView4 = this.d;
            imageHelper4.getClass();
            ImageHelper.LIZ(simpleDraweeView4, R.drawable.__res_0x7f080ee2);
            return;
        }
        if (skeletonMode == SkeletonMode.ONLY_PAY) {
            this.f.setVisibility(8);
            return;
        }
        if (skeletonMode == SkeletonMode.CONTINUE_PAY) {
            this.g.setVisibility(8);
        } else if (skeletonMode == SkeletonMode.ULTIMATE) {
            this.e.setVisibility(8);
        } else {
            this.d.setVisibility(8);
        }
    }
}
