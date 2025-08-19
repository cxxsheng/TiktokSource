package com.bytedance.android.livesdk.livecommerce.promotion.cardV2.widget;

import X.C0ONX;
import X.C0XNL;
import X.C1886380z4z;
import android.content.Context;
import android.graphics.Bitmap;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.abtest.ECSettingKeys;
import com.bytedance.android.ec.core.imagex.ImageExtensionsKt;
import com.bytedance.android.ec.core.plugin.PluginResourcesKt;
import com.bytedance.android.ec.core.utils.ECFrescoBindConfig;
import com.bytedance.android.ec.core.utils.ECLiveImageUtils;
import com.bytedance.android.ec.core.widget.ECExplainingView;
import com.bytedance.android.ec.core.widget.ECLottieAnimationView;
import com.bytedance.android.ec.core.widget.ECNetImageView;
import com.bytedance.android.ec.core.widget.RoundedFrameLayout;
import com.bytedance.android.ec.sdk.helper.ECAppInfoService;
import com.bytedance.android.livesdk.livecommerce.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.android.ui.ec.widget.ecdraweeview.ECDraweeView;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.drawee.drawable.ScalingUtils;
import com.facebook.drawee.view.SimpleDraweeView;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;

/* loaded from: classes7.dex */
public class ECPromotionImageView extends RoundedFrameLayout {
    public int a;
    public ECDraweeView b;
    public ECNetImageView c;
    public TextView d;
    public LinearLayout e;
    public ECExplainingView f;
    public ECLottieAnimationView g;
    public LinearLayout h;
    public View i;
    public TextView j;
    public ECNetImageView k;
    public ECFrescoBindConfig l;

    /* renamed from: m, reason: collision with root package name */
    public String f6837m;

    public View getExplaingingLayout() {
        return this.h;
    }

    public final void LIZ() {
        this.d.setVisibility(8);
        this.e.setVisibility(8);
        this.h.setVisibility(8);
    }

    public int getImageRadius() {
        int i = this.a;
        if (i >= 0) {
            return i;
        }
        if (ECAppInfoService.INSTANCE.isHuoshan()) {
            return 8;
        }
        return 2;
    }

    public void setAnimation(String str) {
        this.f6837m = str;
    }

    public void setPromotionImageBindConfig(ECFrescoBindConfig eCFrescoBindConfig) {
        this.l = eCFrescoBindConfig;
    }

    public void setCallerContext(C1886380z4z c1886380z4z) {
        ImageExtensionsKt.LJJIIZ(this.b, c1886380z4z);
    }

    public void setImageBitmap(Bitmap bitmap) {
        this.b.setImageBitmap(bitmap);
    }

    public void setForceRadius(int i) {
        this.a = i;
        setRadius(UtilityKotlinExtentionsKt.LIZJ(Integer.valueOf(i)));
    }

    public void setBottomBannerInfo(C0ONX c0onx) {
        this.k.setVisibility(0);
        this.j.setText(c0onx.LJFF());
        ECLiveImageUtils.bindImageToTargetSize((SimpleDraweeView) this.k, c0onx.LJ(), true);
    }

    @Override // com.bytedance.android.ec.core.widget.RoundedFrameLayout, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.b.a.li.liv.pro17.car6.w.ECPromotionImageView", "com_bytedance_android_livesdk_livecommerce_promotion_cardV2_widget_ECPromotionImageView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public ECPromotionImageView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.a = -1;
        this.f6837m = "ec_live_explain_lottie.json";
        PluginResourcesKt.inflate(context, R.layout.__res_0x7f0d348b, this, true);
        this.b = (ECDraweeView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.kv2);
        this.c = (ECNetImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.kv1);
        this.d = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.xh6);
        this.e = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.ph2);
        this.f = (ECExplainingView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.gzb);
        this.h = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.h3o);
        this.g = (ECLottieAnimationView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.h3n);
        this.i = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._4ov_res_0x7f0ac6fe);
        this.k = (ECNetImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.hkw);
        this.j = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._1_x_res_0x7f0ab78d);
        this.h.setVisibility(8);
        ECAppInfoService eCAppInfoService = ECAppInfoService.INSTANCE;
        if (eCAppInfoService.isHuoshan()) {
            this.e.setBackgroundResource(R.drawable.__res_0x7f081a3c);
            this.i.setBackgroundResource(R.drawable.__res_0x7f0819ed);
        } else if (eCAppInfoService.isDouyinAndDefault()) {
            this.e.setVisibility(8);
            this.d.setTextSize(1, 13.0f);
        } else {
            this.e.setBackgroundResource(R.drawable.__res_0x7f081a3b);
            this.i.setBackgroundResource(R.drawable.__res_0x7f0819ec);
        }
        if (ECSettingKeys.getEC_PROMOTION_CARD_REMOVE_MASK()) {
            this.i.setVisibility(8);
            ECDraweeView eCDraweeView = this.b;
            if (eCDraweeView != null) {
                eCDraweeView.setBackgroundDrawable(null);
                this.b.setPlaceholderImage(R.color.__res_0x7f061a07, ScalingUtils.ScaleType.CENTER_INSIDE);
            }
        }
        setRadius(UtilityKotlinExtentionsKt.LIZJ(Integer.valueOf(this.a)));
    }
}
