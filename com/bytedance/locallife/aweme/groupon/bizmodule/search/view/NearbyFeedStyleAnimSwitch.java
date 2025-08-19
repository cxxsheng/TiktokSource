package com.bytedance.locallife.aweme.groupon.bizmodule.search.view;

import X.C0XNL;
import X.C987640bhP;
import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes45.dex */
public final class NearbyFeedStyleAnimSwitch extends FrameLayout {
    public final View a;
    public final LinearLayout b;
    public final TextView c;
    public final LinearLayout d;
    public final TextView e;
    public boolean f;
    public boolean g;
    public String h;
    public String i;

    public final String getC2Title() {
        return this.i;
    }

    public final String getFullTitle() {
        return this.h;
    }

    public final LinearLayout getLlSwitchC2Container() {
        return this.d;
    }

    public final LinearLayout getLlSwitchFullContainer() {
        return this.b;
    }

    public final boolean getShowGradientBorder() {
        return this.f;
    }

    public final void LIZ() {
        if (this.f) {
            if (this.g) {
                setBackgroundResource(R.drawable.__res_0x7f0849d1);
                this.a.setBackgroundResource(R.drawable.__res_0x7f0849d3);
                return;
            } else {
                setBackgroundResource(R.drawable.__res_0x7f0849d1);
                this.a.setBackgroundResource(R.drawable.__res_0x7f0849d2);
                return;
            }
        }
        setBackgroundResource(R.drawable.__res_0x7f0849d0);
        this.a.setBackground(null);
    }

    public final void setActivityEnable(boolean z) {
        this.g = z;
        LIZ();
    }

    public final void setShowGradientBorder(boolean z) {
        this.f = z;
        LIZ();
    }

    public final void setC2Title(String str) {
        this.i = str;
        if (str != null && str.length() != 0) {
            this.e.setText(str);
        }
    }

    public final void setFullTitle(String str) {
        this.h = str;
        if (str != null && str.length() != 0) {
            this.c.setText(str);
        }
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
                CatcherTrace.reportThrowable(e, "c.b.lo.aw.groupon.bi.sea.v.NearbyFeedStyleAnimSwitch", "com_bytedance_locallife_aweme_groupon_bizmodule_search_view_NearbyFeedStyleAnimSwitch_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NearbyFeedStyleAnimSwitch(Context context, AttributeSet attributeSet) throws Throwable {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        int iLIZ = C987640bhP.LIZ(2);
        C987640bhP.LIZ(36);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this, new ViewGroup.LayoutParams(-2, C987640bhP.LIZ(36)));
        setBackgroundResource(R.drawable.__res_0x7f0849cf);
        setPadding(iLIZ, iLIZ, iLIZ, iLIZ);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d2684, this, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        this.a = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        addView(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        this.b = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.pmv);
        this.c = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._2q5_res_0x7f0ababd);
        this.d = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.pmu);
        this.e = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._2q4_res_0x7f0ababc);
    }
}
