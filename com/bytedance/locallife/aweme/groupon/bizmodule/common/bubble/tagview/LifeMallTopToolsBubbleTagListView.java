package com.bytedance.locallife.aweme.groupon.bizmodule.common.bubble.tagview;

import X.AbstractC1467605i3;
import X.C0XNL;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS354S0000000_2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes23.dex */
public final class LifeMallTopToolsBubbleTagListView extends AbstractC1467605i3 {
    public Function0<Unit> d;

    @Override // X.AbstractC1467605i3
    public final void LIZJ() {
        LIZLLL(AFLambdaS354S0000000_2.get$arr$(92), AFLambdaS354S0000000_2.get$arr$(93));
        LIZLLL(AFLambdaS354S0000000_2.get$arr$(94), AFLambdaS354S0000000_2.get$arr$(95));
    }

    public final void setCountDownEndCallback(Function0<Unit> function0) {
        this.d = function0;
    }

    @Override // X.AbstractC1467605i3, X.InterfaceC1467505i2
    public final void LIZ(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        Function0<Unit> function0 = this.d;
        if (function0 != null) {
            function0.invoke();
        }
    }

    @Override // X.AbstractC1467605i3, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.b.lo.aw.groupon.bi.com.bub.tag12.LifeMallTopToolsBubbleTagListView", "com_bytedance_locallife_aweme_groupon_bizmodule_common_bubble_tagview_LifeMallTopToolsBubbleTagListView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LifeMallTopToolsBubbleTagListView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }
}
