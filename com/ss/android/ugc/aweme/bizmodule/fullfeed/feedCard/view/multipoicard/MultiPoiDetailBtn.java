package com.ss.android.ugc.aweme.bizmodule.fullfeed.feedCard.view.multipoicard;

import X.C0XNL;
import X.InterfaceC1010170cHk;
import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.appcompat.widget.AppCompatImageView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.basic.experiment.NearbyMultiPoiCardUIExperiment;
import com.ss.android.ugc.aweme.bizmodule.fullfeed.feedCard.module.NearbyMultiPoiCardBgStyleHelper;
import defpackage.v2;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public final class MultiPoiDetailBtn extends FrameLayout implements InterfaceC1010170cHk {
    public View a;
    public DmtTextView b;
    public AppCompatImageView c;

    @Override // android.view.View
    public final void onFinishInflate() {
        super.onFinishInflate();
        setBackgroundResource(R.drawable.__res_0x7f084992);
        this.a = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.dsc);
        this.b = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._29j_res_0x7f0abda7);
        this.c = (AppCompatImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.nhv);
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.bi.fu.fee3.v.mul60.MultiPoiDetailBtn", "com_ss_android_ugc_aweme_bizmodule_fullfeed_feedCard_view_multipoicard_MultiPoiDetailBtn_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MultiPoiDetailBtn(Context context, AttributeSet attributeSet) throws Throwable {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d26d4, this, true);
    }

    @Override // X.InterfaceC1010170cHk
    public final void LIZ(int i, int i2) {
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            if (i == 0) {
                if (NearbyMultiPoiCardUIExperiment.LIZIZ()) {
                    ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                    marginLayoutParams.topMargin = (int) UIUtils.dip2Px(getContext(), 20.0f);
                    marginLayoutParams.bottomMargin = (int) UIUtils.dip2Px(getContext(), 20.0f);
                } else {
                    Lazy lazy = NearbyMultiPoiCardBgStyleHelper.LIZ;
                    if (NearbyMultiPoiCardBgStyleHelper.LJIIIIZZ(Integer.valueOf(i2))) {
                        ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParams;
                        marginLayoutParams2.topMargin = (int) UIUtils.dip2Px(getContext(), 34.0f);
                        marginLayoutParams2.bottomMargin = (int) UIUtils.dip2Px(getContext(), 12.0f);
                    } else if (NearbyMultiPoiCardBgStyleHelper.LJIIIZ(Integer.valueOf(i2))) {
                        ViewGroup.MarginLayoutParams marginLayoutParams3 = (ViewGroup.MarginLayoutParams) layoutParams;
                        marginLayoutParams3.topMargin = (int) UIUtils.dip2Px(getContext(), 30.0f);
                        marginLayoutParams3.bottomMargin = (int) UIUtils.dip2Px(getContext(), 16.0f);
                    } else {
                        ViewGroup.MarginLayoutParams marginLayoutParams4 = (ViewGroup.MarginLayoutParams) layoutParams;
                        marginLayoutParams4.topMargin = (int) UIUtils.dip2Px(getContext(), 24.0f);
                        marginLayoutParams4.bottomMargin = (int) UIUtils.dip2Px(getContext(), 24.0f);
                    }
                }
            } else {
                Lazy lazy2 = NearbyMultiPoiCardBgStyleHelper.LIZ;
                if (NearbyMultiPoiCardBgStyleHelper.LJIIIIZZ(Integer.valueOf(i2))) {
                    ViewGroup.MarginLayoutParams marginLayoutParams5 = (ViewGroup.MarginLayoutParams) layoutParams;
                    marginLayoutParams5.topMargin = (int) UIUtils.dip2Px(getContext(), 20.0f);
                    marginLayoutParams5.bottomMargin = (int) UIUtils.dip2Px(getContext(), 16.0f);
                } else {
                    ViewGroup.MarginLayoutParams marginLayoutParams6 = (ViewGroup.MarginLayoutParams) layoutParams;
                    marginLayoutParams6.topMargin = (int) UIUtils.dip2Px(getContext(), 16.0f);
                    marginLayoutParams6.bottomMargin = (int) UIUtils.dip2Px(getContext(), 16.0f);
                }
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this, layoutParams);
        }
    }
}
