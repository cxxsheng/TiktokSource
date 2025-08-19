package com.ss.android.ugc.aweme.profile.tab.adapter.awemelist.widget;

import X.C0XNL;
import X.C3105012e;
import X.C838960Wot;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.base.widget.FixedRatioFrameLayout;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public final class FixRatioRoundFrameLayout extends FixedRatioFrameLayout {
    public final C838960Wot g;
    public float h;

    @Override // com.ss.android.ugc.aweme.base.widget.FixedRatioFrameLayout, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pr.tab.ada.awe113.w.FixRatioRoundFrameLayout", "com_ss_android_ugc_aweme_profile_tab_adapter_awemelist_widget_FixRatioRoundFrameLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void setRadius(float f) {
        if (f >= 0.0f && this.h != f) {
            this.h = f;
            if (!getClipToOutline()) {
                setClipToOutline(true);
            }
            C838960Wot c838960Wot = this.g;
            if (c838960Wot != null) {
                c838960Wot.LIZ = f;
            }
            setOutlineProvider(c838960Wot);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FixRatioRoundFrameLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.e = C3105012e.LIZ;
        this.g = new C838960Wot();
    }
}
