package com.ss.android.ugc.aweme.commerce.sdk.commentlist.widget;

import X.C0XNL;
import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.widget.DoubleColorBallAnimationView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes23.dex */
public final class CommonLoadingStatusView extends FrameLayout {
    public Map<Integer, View> a;
    public int b;
    public Function0<Unit> c;
    public Function0<Unit> d;

    public final Map<Integer, View> getStatusViews() {
        return this.a;
    }

    public final void LIZ() {
        if (this.b == -1) {
            return;
        }
        setVisibility(8);
        View view = this.a.get(Integer.valueOf(this.b));
        if (view != null) {
            view.setVisibility(4);
        }
        this.b = -1;
    }

    public final void setEmptyAction(Function0<Unit> action) {
        Intrinsics.checkNotNullParameter(action, "action");
        this.d = action;
    }

    public final void setRetryAction(Function0<Unit> action) {
        Intrinsics.checkNotNullParameter(action, "action");
        this.c = action;
    }

    public final void setStatusViews(Map<Integer, View> map) {
        Intrinsics.checkNotNullParameter(map, "<set-?>");
        this.a = map;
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com2.sd.com33.w.CommonLoadingStatusView", "com_ss_android_ugc_aweme_commerce_sdk_commentlist_widget_CommonLoadingStatusView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void setECStatus(int i) {
        DoubleColorBallAnimationView doubleColorBallAnimationView;
        View view;
        int i2 = this.b;
        if (i2 >= 0 && (view = this.a.get(Integer.valueOf(i2))) != null) {
            view.setVisibility(4);
        }
        View view2 = this.a.get(Integer.valueOf(i));
        if (view2 != null) {
            view2.setVisibility(0);
            this.b = i;
            if (i == 0 && (doubleColorBallAnimationView = (DoubleColorBallAnimationView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.ei8)) != null && (!doubleColorBallAnimationView.LIZ())) {
                doubleColorBallAnimationView.LIZIZ();
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CommonLoadingStatusView(Context context, AttributeSet attributeSet) throws Throwable {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = new LinkedHashMap();
        this.b = -1;
        LIZIZ(null, null);
    }

    public final void LIZIZ(View view, View view2) throws Throwable {
        this.a.clear();
        Map<Integer, View> map = this.a;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(getContext()), R.layout.__res_0x7f0d0768, this, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        map.put(0, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        this.a.put(1, view);
        this.a.put(2, view2);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(this);
        Iterator<Integer> it = this.a.keySet().iterator();
        while (it.hasNext()) {
            View view3 = this.a.get(Integer.valueOf(it.next().intValue()));
            if (view3 != null) {
                view3.setVisibility(4);
                addView(view3);
            }
        }
    }
}
