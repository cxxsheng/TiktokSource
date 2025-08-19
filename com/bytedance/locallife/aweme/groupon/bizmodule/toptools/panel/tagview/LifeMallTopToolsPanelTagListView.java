package com.bytedance.locallife.aweme.groupon.bizmodule.toptools.panel.tagview;

import X.AbstractC1467605i3;
import X.C0XNL;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import kotlin.jvm.internal.AFLambdaS353S0000000_1;
import kotlin.jvm.internal.AFLambdaS354S0000000_2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes23.dex */
public final class LifeMallTopToolsPanelTagListView extends AbstractC1467605i3 {
    @Override // X.AbstractC1467605i3
    public final void LIZJ() {
        LIZLLL(AFLambdaS354S0000000_2.get$arr$(97), AFLambdaS353S0000000_1.get$arr$(39));
        LIZLLL(AFLambdaS354S0000000_2.get$arr$(98), AFLambdaS354S0000000_2.get$arr$(99));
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
                CatcherTrace.reportThrowable(e, "c.b.lo.aw.groupon.bi.top3.pa.tag12.LifeMallTopToolsPanelTagListView", "com_bytedance_locallife_aweme_groupon_bizmodule_toptools_panel_tagview_LifeMallTopToolsPanelTagListView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LifeMallTopToolsPanelTagListView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }
}
