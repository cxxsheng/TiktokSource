package com.ss.android.ugc.aweme.discover.commodity.holder.optimize.recommend;

import X.C0XNL;
import X.C0YN2;
import X.C290220BIz;
import X.C938603ev;
import X.InterfaceC877240YMt;
import android.content.Context;
import android.content.res.Configuration;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.discover.model.CommonInfo;
import defpackage.v2;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes15.dex */
public final class SearchDoubleLineTextContainer extends LinearLayout {
    public int a;
    public float b;
    public int c;
    public int d;
    public boolean e;
    public boolean f;
    public Function0<Unit> g;

    public final InterfaceC877240YMt getListener() {
        return null;
    }

    public final void setListener(InterfaceC877240YMt interfaceC877240YMt) {
    }

    public final int getCouponLeftAndRightPadding() {
        return this.d;
    }

    public final int getCouponLineHeight() {
        return this.c;
    }

    public final float getCouponTextSize() {
        return this.b;
    }

    public final boolean getMatchParent() {
        return this.e;
    }

    public final void setCouponLeftAndRightPadding(int i) {
        this.d = i;
    }

    public final void setCouponLineHeight(int i) {
        this.c = i;
    }

    public final void setCouponTextSize(float f) {
        this.b = f;
    }

    public final void setMatchParent(boolean z) {
        this.e = z;
    }

    @Override // android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        this.f = true;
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.com5.hol.opt.rec2.SearchDoubleLineTextContainer", "com_ss_android_ugc_aweme_discover_commodity_holder_optimize_recommend_SearchDoubleLineTextContainer_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public SearchDoubleLineTextContainer(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        this.b = C938603ev.LIZ(10);
        this.c = (int) C938603ev.LIZ(14);
        this.d = (int) C938603ev.LIZ(3);
        this.f = true;
        setOrientation(0);
    }

    public final void LIZ(CommonInfo commonInfo, Integer num) {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(this);
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        C290220BIz c290220BIz = new C290220BIz(context);
        c290220BIz.LIZ(commonInfo, false, true, num);
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        layoutParams.height = C0YN2.LJI(c290220BIz).LIZIZ;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this, layoutParams);
        addView(c290220BIz, new LinearLayout.LayoutParams(-2, -2));
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        Function0<Unit> function0 = this.g;
        if (function0 != null) {
            function0.invoke();
        }
        super.onLayout(z, i, i2, i3, i4);
    }
}
