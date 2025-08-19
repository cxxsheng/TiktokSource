package com.ss.android.ugc.tools.view.widget.statusview;

import X.AbstractC1229104kg;
import X.C0XNL;
import X.C1260504pk;
import X.C1476405jT;
import X.C1476505jU;
import android.content.Context;
import android.view.MotionEvent;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.tools.net.NetworkState;
import defpackage.v2;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes23.dex */
public final class AVNetErrorMultiStatusView extends AbstractC1229104kg {
    public AVNetErrorMultiStatusView() {
        throw null;
    }

    @Override // X.AbstractC1229104kg
    public final void LIZ() {
        Pair pair;
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        C1476505jU c1476505jU = C1476405jT.LIZIZ;
        c1476505jU.getClass();
        c1476505jU.getClass();
        int i = C1260504pk.LIZ[NetworkState.UNKNOWN.ordinal()];
        if (i != 1) {
            if (i != 2) {
                pair = TuplesKt.to(Integer.valueOf(R.string.__res_0x7f116598), Integer.valueOf(R.string.__res_0x7f116597));
            } else {
                pair = TuplesKt.to(Integer.valueOf(R.string.__res_0x7f111e9a), Integer.valueOf(R.string.__res_0x7f116596));
            }
        } else {
            pair = TuplesKt.to(Integer.valueOf(R.string.__res_0x7f111e9a), Integer.valueOf(R.string.__res_0x7f111e98));
        }
        Pair pair2 = TuplesKt.to(context.getString(((Number) pair.getFirst()).intValue()), context.getString(((Number) pair.getSecond()).intValue()));
        pair2.getFirst();
        pair2.getSecond();
        throw null;
    }

    public final void setVerticalAlign(float f) {
        throw null;
    }

    @Override // X.AbstractC1229104kg, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.t.v.w.sta92.AVNetErrorMultiStatusView", "com_ss_android_ugc_tools_view_widget_statusview_AVNetErrorMultiStatusView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }
}
