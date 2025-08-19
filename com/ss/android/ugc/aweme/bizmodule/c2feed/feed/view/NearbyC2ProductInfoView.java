package com.ss.android.ugc.aweme.bizmodule.c2feed.feed.view;

import X.C0XNL;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class NearbyC2ProductInfoView extends ConstraintLayout {
    public DuxTextView a;
    public SmartImageView b;
    public NearbyC2ProductPriceInfoViewV4 c;

    public final NearbyC2ProductPriceInfoViewV4 getPriceInfoView() {
        return this.c;
    }

    public final DuxTextView getProductBrand() {
        return this.a;
    }

    public final SmartImageView getProductIv() {
        return this.b;
    }

    public final void setPriceInfoView(NearbyC2ProductPriceInfoViewV4 nearbyC2ProductPriceInfoViewV4) {
        this.c = nearbyC2ProductPriceInfoViewV4;
    }

    public final void setProductBrand(DuxTextView duxTextView) {
        this.a = duxTextView;
    }

    public final void setProductIv(SmartImageView smartImageView) {
        this.b = smartImageView;
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.bi.c2.f.v.NearbyC2ProductInfoView", "com_ss_android_ugc_aweme_bizmodule_c2feed_feed_view_NearbyC2ProductInfoView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public NearbyC2ProductInfoView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NearbyC2ProductInfoView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        View.inflate(context, R.layout.__res_0x7f0d26a0, this);
        this.c = (NearbyC2ProductPriceInfoViewV4) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.uml);
        this.b = (SmartImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.ut__res_0x7f0a88b3);
        this.a = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.uuj);
    }
}
