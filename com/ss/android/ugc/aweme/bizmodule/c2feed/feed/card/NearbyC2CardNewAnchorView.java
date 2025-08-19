package com.ss.android.ugc.aweme.bizmodule.c2feed.feed.card;

import X.AbstractC997870bxu;
import X.C0XNL;
import X.C997880bxv;
import android.content.Context;
import android.graphics.drawable.GradientDrawable;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.ugc.aweme.NearbyVideoAttribute;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public final class NearbyC2CardNewAnchorView extends AbstractC997870bxu {
    @Override // X.AbstractC997870bxu, X.InterfaceC997790bxm
    public View getView() {
        return this;
    }

    @Override // X.AbstractC997870bxu
    public final void LJ() {
        int iLIZ;
        NearbyVideoAttribute nearbyVideoAttribute;
        NearbyVideoAttribute.NearbyTags nearbyTags = null;
        if (!LIZLLL()) {
            setBackground(null);
            return;
        }
        Aweme mAweme = getMAweme();
        if (mAweme != null && (nearbyVideoAttribute = mAweme.nearbyVideoAttribute) != null) {
            nearbyTags = nearbyVideoAttribute.grouponBottomTag;
        }
        Integer numLIZIZ = C997880bxv.LIZIZ(nearbyTags);
        if (numLIZIZ != null) {
            iLIZ = numLIZIZ.intValue();
        } else {
            iLIZ = C997880bxv.LIZ(0.5f);
        }
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setOrientation(GradientDrawable.Orientation.TOP_BOTTOM);
        gradientDrawable.setColors(new int[]{0, iLIZ});
        setBackground(gradientDrawable);
    }

    @Override // X.AbstractC997870bxu, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.bi.c2.f.car.NearbyC2CardNewAnchorView", "com_ss_android_ugc_aweme_bizmodule_c2feed_feed_card_NearbyC2CardNewAnchorView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NearbyC2CardNewAnchorView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        View.inflate(context, R.layout.__res_0x7f0d2671, this);
        setTvRightTag((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._266_res_0x7f0abd43));
        setTvAnchor((DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._1n__res_0x7f0ab3ff));
        setIcAnchor((SmartImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.kw4));
        setTvName((DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.ob2));
        setIcGroup((SmartImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.kxs));
        setSplit((SmartImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.ytt));
        setOrientation(0);
    }
}
