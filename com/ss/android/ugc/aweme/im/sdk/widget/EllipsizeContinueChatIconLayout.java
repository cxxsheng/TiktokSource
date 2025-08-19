package com.ss.android.ugc.aweme.im.sdk.widget;

import X.C0XNL;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import kotlin.Unit;
import kotlin.jvm.functions.Function5;

/* loaded from: classes12.dex */
public final class EllipsizeContinueChatIconLayout extends EllipsizeLayout {
    public Function5<? super Boolean, ? super Integer, ? super Integer, ? super Integer, ? super Integer, Unit> a;

    public final Function5<Boolean, Integer, Integer, Integer, Integer, Unit> getOnLayoutChangedListener() {
        return this.a;
    }

    public final void setOnLayoutChangedListener(Function5<? super Boolean, ? super Integer, ? super Integer, ? super Integer, ? super Integer, Unit> function5) {
        this.a = function5;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.widget.EllipsizeLayout, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.w.EllipsizeContinueChatIconLayout", "com_ss_android_ugc_aweme_im_sdk_widget_EllipsizeContinueChatIconLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public EllipsizeContinueChatIconLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        Function5<? super Boolean, ? super Integer, ? super Integer, ? super Integer, ? super Integer, Unit> function5 = this.a;
        if (function5 != null) {
            function5.invoke(Boolean.valueOf(z), Integer.valueOf(i), Integer.valueOf(i2), Integer.valueOf(i3), Integer.valueOf(i4));
        }
    }
}
