package com.bytedance.android.shopping.feed.view;

import X.C0DLD;
import X.C0DU9;
import X.C0XNL;
import X.C1886380z4z;
import X.C345790DaI;
import X.C357840Dtj;
import X.InterfaceC1435905cw;
import Y.ACListenerS16S0200000_2;
import android.content.Context;
import android.text.SpannableStringBuilder;
import android.text.style.ForegroundColorSpan;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.imagex.ImageHelper;
import com.bytedance.android.ec.core.opt.asyncInflate.ShoppingAsyncInflater;
import com.bytedance.android.ec.model.response.anchorv3.CouponUrgeInfo;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.android.shopping.feed.resourcecard.view.countdownview.CouponCountDownViewV2;
import com.bytedance.android.ui.ec.widget.ecdraweeview.ECDraweeView;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class CouponView extends FrameLayout {
    public final TextView a;
    public final ECDraweeView b;
    public final TextView c;
    public final CouponCountDownViewV2 d;
    public final TextView e;
    public final ImageView f;
    public final View g;
    public final ConstraintLayout h;
    public InterfaceC1435905cw i;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public CouponView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 4);
        Intrinsics.checkNotNullParameter(context, "context");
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
                CatcherTrace.reportThrowable(e, "c.b.a.sh.f.v.CouponView", "com_bytedance_android_shopping_feed_view_CouponView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final SpannableStringBuilder LIZIZ(String str) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(getContext().getString(R.string.__res_0x7f112882, str));
        spannableStringBuilder.setSpan(new ForegroundColorSpan(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), R.color.__res_0x7f060af5)), 0, spannableStringBuilder.toString().length(), 33);
        spannableStringBuilder.setSpan(new ForegroundColorSpan(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), R.color.__res_0x7f060af6)), 2, spannableStringBuilder.toString().length() - 3, 33);
        return spannableStringBuilder;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public CouponView(Context context, AttributeSet attributeSet, int i) {
        attributeSet = (i & 2) != 0 ? null : attributeSet;
        Intrinsics.checkNotNullParameter(context, "context");
        super(context, attributeSet, 0);
        ShoppingAsyncInflater.Companion.get(context).getView(R.layout.__res_0x7f0d0d16, this, true);
        this.a = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.e_1_res_0x7f0a268a);
        this.b = (ECDraweeView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.e_m_res_0x7f0a267b);
        this.e = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.e_9_res_0x7f0a2692);
        this.c = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.dqi);
        this.d = (CouponCountDownViewV2) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.e_6_res_0x7f0a268f);
        this.f = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.e_7_res_0x7f0a2690);
        this.g = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.e_5_res_0x7f0a268e);
        this.h = (ConstraintLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.e_5_res_0x7f0a263e);
    }

    public final void LIZ(CouponUrgeInfo couponUrgeInfo, boolean z, InterfaceC1435905cw interfaceC1435905cw) {
        Intrinsics.checkNotNullParameter(couponUrgeInfo, "couponUrgeInfo");
        this.i = interfaceC1435905cw;
        ECDraweeView eCDraweeView = this.b;
        if (eCDraweeView != null) {
            ImageHelper.LIZIZ(eCDraweeView, couponUrgeInfo.getBgImg(), new C1886380z4z("ec_goods_feed", "ec_goods_feed_default"), null, null, null, null);
        }
        TextView textView = this.a;
        if (textView != null) {
            textView.setText(C345790DaI.LIZ(Long.valueOf(couponUrgeInfo.getPrice())));
        }
        SpannableStringBuilder spannableStringBuilderLIZIZ = LIZIZ(C345790DaI.LIZ(Long.valueOf(couponUrgeInfo.getPrice())));
        TextView textView2 = this.c;
        if (textView2 != null) {
            textView2.setText(spannableStringBuilderLIZIZ);
        }
        if (couponUrgeInfo.getExpireTime() != 1) {
            CouponCountDownViewV2 couponCountDownViewV2 = this.d;
            if (couponCountDownViewV2 != null) {
                couponCountDownViewV2.setVisibility(0);
            }
            CouponCountDownViewV2 couponCountDownViewV22 = this.d;
            if (couponCountDownViewV22 != null) {
                long expireTime = couponUrgeInfo.getExpireTime();
                C0DLD c0dld = new C0DLD() { // from class: X.0DKO
                    @Override // X.C0DLD
                    public final void LIZ() {
                        ConstraintLayout constraintLayout = this.LIZ.h;
                        if (constraintLayout != null) {
                            constraintLayout.setVisibility(8);
                        }
                    }
                };
                couponCountDownViewV22.e = Long.valueOf(expireTime);
                couponCountDownViewV22.f = c0dld;
                couponCountDownViewV22.LIZIZ();
            }
        }
        if (z) {
            TextView textView3 = this.e;
            if (textView3 != null) {
                C0DU9.LJ(textView3, false, 0, 0, 0, 0);
            }
            ImageView imageView = this.f;
            if (imageView != null) {
                imageView.setVisibility(0);
            }
            View view = this.g;
            if (view != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, new ACListenerS16S0200000_2(this, spannableStringBuilderLIZIZ, 159));
            }
        } else {
            ImageView imageView2 = this.f;
            if (imageView2 != null) {
                imageView2.setVisibility(8);
            }
            TextView textView4 = this.e;
            if (textView4 != null) {
                C0DU9.LJ(textView4, false, 0, 0, C357840Dtj.LIZIZ(12), 0);
            }
        }
        ConstraintLayout constraintLayout = this.h;
        if (constraintLayout != null && constraintLayout.getVisibility() == 0) {
            String string = LIZIZ(C345790DaI.LIZ(Long.valueOf(couponUrgeInfo.getPrice()))).toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            interfaceC1435905cw.LIZ(string);
        }
    }
}
