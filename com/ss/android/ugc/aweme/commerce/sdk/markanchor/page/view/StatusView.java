package com.ss.android.ugc.aweme.commerce.sdk.markanchor.page.view;

import X.C0XNL;
import Y.ACListenerS40S0100000_2;
import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.drawable.DoubleColorBallAnimationView;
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
public final class StatusView extends FrameLayout {
    public final Map<Integer, View> a;
    public Function0<Unit> b;

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        ((LinkedHashMap) this.a).clear();
        super.onDetachedFromWindow();
    }

    public final void setRetryAction(Function0<Unit> action) {
        Intrinsics.checkNotNullParameter(action, "action");
        this.b = action;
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com2.sd.markanchor.pag.v.StatusView", "com_ss_android_ugc_aweme_commerce_sdk_markanchor_page_view_StatusView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void setECStatus(int i) {
        DoubleColorBallAnimationView doubleColorBallAnimationView;
        Iterator it = ((LinkedHashMap) this.a).entrySet().iterator();
        while (it.hasNext()) {
            View view = (View) ((Map.Entry) it.next()).getValue();
            if (view != null) {
                view.setVisibility(4);
            }
        }
        View view2 = (View) ((LinkedHashMap) this.a).get(Integer.valueOf(i));
        if (view2 != null) {
            view2.setVisibility(0);
            if (i == 0 && (doubleColorBallAnimationView = (DoubleColorBallAnimationView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.ei8)) != null && (!doubleColorBallAnimationView.isAnimating())) {
                doubleColorBallAnimationView.startAnimate();
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StatusView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = new LinkedHashMap();
    }

    public static void LIZ(StatusView statusView, View view, int i) {
        if ((i & 1) != 0) {
            view = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(statusView);
        ((LinkedHashMap) statusView.a).clear();
        Map<Integer, View> map = statusView.a;
        if (view == null) {
            view = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(statusView.getContext()), R.layout.__res_0x7f0d0769, statusView, false);
            Intrinsics.checkNotNullExpressionValue(view, "inflate(...)");
        }
        map.put(0, view);
        Map<Integer, View> map2 = statusView.a;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(statusView.getContext()), R.layout.__res_0x7f0d0766, statusView, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        map2.put(1, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        Map<Integer, View> map3 = statusView.a;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(statusView.getContext()), R.layout.__res_0x7f0d0767, statusView, false);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2, R.id.mey), new ACListenerS40S0100000_2(statusView, 1646));
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2);
        map3.put(2, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2);
        Iterator it = ((LinkedHashMap) statusView.a).entrySet().iterator();
        while (it.hasNext()) {
            View view2 = (View) ((Map.Entry) it.next()).getValue();
            if (view2 != null) {
                view2.setVisibility(4);
                statusView.addView(view2);
            }
        }
    }
}
