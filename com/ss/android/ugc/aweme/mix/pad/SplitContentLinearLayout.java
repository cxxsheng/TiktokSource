package com.ss.android.ugc.aweme.mix.pad;

import X.C0XNL;
import X.C1IK1;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.widget.LinearLayout;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class SplitContentLinearLayout extends LinearLayout implements C1IK1 {
    public boolean a;
    public boolean b;

    @Override // X.C1IK1
    public final boolean LIZ() {
        return this.b;
    }

    public final boolean getCanDragHorizontal() {
        return this.b;
    }

    public final boolean getCanDragVertical() {
        return this.a;
    }

    public final void setCanDragHorizontal(boolean z) {
        this.b = z;
    }

    public final void setCanDragVertical(boolean z) {
        this.a = z;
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.mix1.pad1.SplitContentLinearLayout", "com_ss_android_ugc_aweme_mix_pad_SplitContentLinearLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SplitContentLinearLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = true;
        this.b = true;
    }
}
