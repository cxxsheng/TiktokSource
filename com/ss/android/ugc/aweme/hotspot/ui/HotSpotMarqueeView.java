package com.ss.android.ugc.aweme.hotspot.ui;

import X.C0XNL;
import android.content.Context;
import android.graphics.LinearGradient;
import android.graphics.Shader;
import android.util.AttributeSet;
import android.view.MotionEvent;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.feed.widget.MarqueeView;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public final class HotSpotMarqueeView extends MarqueeView {
    @Override // com.ss.android.ugc.aweme.feed.widget.MarqueeView
    public final void LIZIZ() {
        float fDip2Px = UIUtils.dip2Px(getContext(), 25.0f) / getWidth();
        this.a.setShader(new LinearGradient(0.0f, 0.0f, getWidth(), 0.0f, new int[]{0, -1, -1, 0}, new float[]{0.0f, fDip2Px, 1 - fDip2Px, 1.0f}, Shader.TileMode.CLAMP));
        super.LIZIZ();
    }

    @Override // com.ss.android.ugc.aweme.feed.widget.MarqueeView, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.hot.ui.HotSpotMarqueeView", "com_ss_android_ugc_aweme_hotspot_ui_HotSpotMarqueeView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HotSpotMarqueeView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        LinearGradient linearGradient;
        super.onSizeChanged(i, i2, i3, i4);
        float fDip2Px = UIUtils.dip2Px(getContext(), 25.0f);
        float f = i;
        float f2 = fDip2Px / f;
        if (this.h == 0) {
            linearGradient = new LinearGradient(0.0f, 0.0f, f, 0.0f, new int[]{0, -1, -1, 0}, new float[]{0.0f, f2, 1 - f2, 1.0f}, Shader.TileMode.CLAMP);
        } else {
            linearGradient = new LinearGradient(f - fDip2Px, 0.0f, f, 0.0f, -1, 0, Shader.TileMode.CLAMP);
        }
        this.a.setShader(linearGradient);
    }
}
