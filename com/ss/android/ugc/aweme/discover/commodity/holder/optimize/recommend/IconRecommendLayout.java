package com.ss.android.ugc.aweme.discover.commodity.holder.optimize.recommend;

import X.C0XNL;
import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.lighten.loader.SmartCircleImageView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.discover.commodity.view.AutoSizeLinearLayout;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes15.dex */
public final class IconRecommendLayout extends AutoSizeLinearLayout {
    public final LinearLayout e;
    public final SmartCircleImageView f;
    public final FrameLayout g;
    public final DuxTextView h;
    public final DuxTextView i;
    public final DuxTextView j;
    public final ImageView k;
    public Integer l;

    public final void setUiMode(Integer num) {
        this.l = num;
    }

    @Override // com.ss.android.ugc.aweme.discover.commodity.view.AutoSizeLinearLayout, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.com5.hol.opt.rec2.ico2", "com_ss_android_ugc_aweme_discover_commodity_holder_optimize_recommend_IconRecommendLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:157:0x0260  */
    /* JADX WARN: Type inference failed for: r1v10, types: [int] */
    /* JADX WARN: Type inference failed for: r1v4, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r3v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r3v5, types: [int] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZ(com.ss.android.ugc.aweme.discover.model.IconRecommendendArea r18) {
        /*
            Method dump skipped, instructions count: 942
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.discover.commodity.holder.optimize.recommend.IconRecommendLayout.LIZ(com.ss.android.ugc.aweme.discover.model.IconRecommendendArea):void");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public IconRecommendLayout(Context context, AttributeSet attrs) {
        super(context, attrs);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(attrs, "attrs");
        LayoutInflater.from(context).inflate(R.layout.__res_0x7f0d2f59, this);
        this.e = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.k1d);
        this.f = (SmartCircleImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.k0r);
        this.g = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.k0s);
        this.h = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.u_o);
        this.i = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.qel);
        this.j = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.h5a);
        this.k = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.kxi);
    }

    @Override // com.ss.android.ugc.aweme.discover.commodity.view.AutoSizeLinearLayout, android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int measuredWidth;
        int measuredWidth2;
        DuxTextView duxTextView;
        DuxTextView duxTextView2;
        DuxTextView duxTextView3 = this.i;
        if (duxTextView3 != null) {
            duxTextView3.measure(0, 0);
        }
        DuxTextView duxTextView4 = this.i;
        if (duxTextView4 != null) {
            measuredWidth = duxTextView4.getMeasuredWidth();
        } else {
            measuredWidth = 0;
        }
        super.onMeasure(i, i2);
        DuxTextView duxTextView5 = this.i;
        if (duxTextView5 != null) {
            Intrinsics.checkNotNull(duxTextView5);
            if (duxTextView5.getVisibility() != 8) {
                DuxTextView duxTextView6 = this.i;
                if (duxTextView6 != null) {
                    measuredWidth2 = duxTextView6.getMeasuredWidth();
                } else {
                    measuredWidth2 = 0;
                }
                if (measuredWidth2 < measuredWidth && (duxTextView = this.h) != null && duxTextView.getVisibility() == 0 && (duxTextView2 = this.h) != null) {
                    duxTextView2.setVisibility(8);
                }
                DuxTextView duxTextView7 = this.i;
                Intrinsics.checkNotNull(duxTextView7);
                duxTextView7.getLayoutParams().width = -2;
                super.onMeasure(i, i2);
            }
        }
    }
}
