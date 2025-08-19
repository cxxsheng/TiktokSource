package com.ss.android.ugc.aweme.commerce.sdk.widget;

import X.C0XNL;
import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.airbnb.lottie.LottieAnimationView;
import com.bytedance.android.ec.host.api.ui.IECStatusView;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class ECLoadMoreStatusView extends FrameLayout implements IECStatusView {
    public String a;
    public FrameLayout.LayoutParams b;
    public int c;
    public int d;
    public Map<Integer, View> e;
    public int f;

    public static /* synthetic */ void getRepeatMode$annotations() {
    }

    public final FrameLayout.LayoutParams getLoadLayoutParams() {
        return this.b;
    }

    public final String getLottieFileName() {
        return this.a;
    }

    public final int getRepeatCount() {
        return this.d;
    }

    public final int getRepeatMode() {
        return this.c;
    }

    public final Map<Integer, View> getStatusViews() {
        return this.e;
    }

    @Override // com.bytedance.android.ec.host.api.ui.IECStatusView
    public final void showECLoading() {
        setVisibility(0);
        setECStatus(0);
    }

    @Override // com.bytedance.android.ec.host.api.ui.IECStatusView
    public final boolean isECReset() {
        if (this.f == -1) {
            return true;
        }
        return false;
    }

    @Override // com.bytedance.android.ec.host.api.ui.IECStatusView
    public final void showECEmpty() {
        setVisibility(0);
        setECStatus(1);
    }

    @Override // com.bytedance.android.ec.host.api.ui.IECStatusView
    public final void showECError() {
        setVisibility(0);
        setECStatus(2);
    }

    @Override // com.bytedance.android.ec.host.api.ui.IECStatusView
    public final void resetEC() {
        if (this.f == -1) {
            return;
        }
        setVisibility(8);
        View view = this.e.get(Integer.valueOf(this.f));
        if (view != null) {
            view.setVisibility(4);
        }
        this.f = -1;
    }

    public final void setRepeatCount(int i) {
        this.d = i;
    }

    public final void setRepeatMode(int i) {
        this.c = i;
    }

    public final void setLoadLayoutParams(FrameLayout.LayoutParams layoutParams) {
        Intrinsics.checkNotNullParameter(layoutParams, "<set-?>");
        this.b = layoutParams;
    }

    public final void setLottieFileName(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.a = str;
    }

    public final void setStatusViews(Map<Integer, View> map) {
        Intrinsics.checkNotNullParameter(map, "<set-?>");
        this.e = map;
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com2.sd.w.ECLoadMoreStatusView", "com_ss_android_ugc_aweme_commerce_sdk_widget_ECLoadMoreStatusView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // com.bytedance.android.ec.host.api.ui.IECStatusView
    public void setECStatus(int i) {
        LottieAnimationView lottieAnimationView;
        View view;
        int i2 = this.f;
        if (i2 >= 0 && (view = this.e.get(Integer.valueOf(i2))) != null) {
            view.setVisibility(4);
        }
        View view2 = this.e.get(Integer.valueOf(i));
        if (view2 != null) {
            view2.setVisibility(0);
            this.f = i;
            if (i == 0 && (lottieAnimationView = (LottieAnimationView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.ts__res_0x7f0a821f)) != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(lottieAnimationView, this.b);
                lottieAnimationView.setVisibility(0);
                lottieAnimationView.setAnimation(this.a);
                lottieAnimationView.setRepeatMode(this.c);
                lottieAnimationView.setRepeatCount(this.d);
                lottieAnimationView.playAnimation();
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ECLoadMoreStatusView(Context context, AttributeSet attributeSet) throws Throwable {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = "commerce_anim_load_more_lottie.json";
        this.b = new FrameLayout.LayoutParams(-2, -2);
        this.c = 1;
        this.d = -1;
        this.e = new LinkedHashMap();
        this.f = -1;
        LIZ(null, null, null);
    }

    @Override // com.bytedance.android.ec.host.api.ui.IECStatusView
    public final void setEmptyViewAndErrorView(Context context, View view, View view2) throws Throwable {
        Intrinsics.checkNotNullParameter(context, "context");
        LIZ(null, view, view2);
    }

    public final void LIZ(View view, View view2, View view3) throws Throwable {
        this.e.clear();
        Map<Integer, View> map = this.e;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(getContext()), R.layout.__res_0x7f0d077b, this, false);
        LottieAnimationView lottieAnimationView = (LottieAnimationView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.ts__res_0x7f0a821f);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(lottieAnimationView, this.b);
        lottieAnimationView.setVisibility(0);
        lottieAnimationView.setAnimation(this.a);
        lottieAnimationView.setRepeatMode(this.c);
        lottieAnimationView.setRepeatCount(this.d);
        lottieAnimationView.playAnimation();
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "apply(...)");
        map.put(0, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        this.e.put(1, view2);
        this.e.put(2, view3);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(this);
        Iterator<Integer> it = this.e.keySet().iterator();
        while (it.hasNext()) {
            View view4 = this.e.get(Integer.valueOf(it.next().intValue()));
            if (view4 != null) {
                view4.setVisibility(4);
                addView(view4);
            }
        }
    }
}
