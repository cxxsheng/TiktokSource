package com.ss.android.ugc.aweme.closefriends.runtime.widget;

import X.C0XNL;
import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Outline;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewOutlineProvider;
import android.widget.FrameLayout;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes45.dex */
public class RoundedFrameLayout extends FrameLayout {
    public float a;

    public final float getRadius() {
        return this.a;
    }

    @Override // android.view.View, android.view.ViewParent
    public final void requestLayout() {
        super.requestLayout();
        invalidateOutline();
    }

    public final void setRadius(float f) {
        this.a = f;
        invalidateOutline();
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.clo.ru.w.RoundedFrameLayout", "com_ss_android_ugc_aweme_closefriends_runtime_widget_RoundedFrameLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RoundedFrameLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, new int[]{R.attr.radius, com.ss.android.ugc.aweme.R.attr.__res_0x7f04093b, com.ss.android.ugc.aweme.R.attr.roundBottomLeft, com.ss.android.ugc.aweme.R.attr.roundBottomRight, com.ss.android.ugc.aweme.R.attr.roundTopLeft, com.ss.android.ugc.aweme.R.attr.roundTopRight, com.ss.android.ugc.aweme.R.attr.roundedCornerRadius, com.ss.android.ugc.aweme.R.attr.__res_0x7f040e08});
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
        float dimension = typedArrayObtainStyledAttributes.getDimension(0, 0.0f);
        typedArrayObtainStyledAttributes.recycle();
        setRadius(dimension);
        setOutlineProvider(new ViewOutlineProvider() { // from class: X.08L0
            @Override // android.view.ViewOutlineProvider
            public final void getOutline(View view, Outline outline) {
                Intrinsics.checkNotNullParameter(outline, "outline");
                outline.setRoundRect(0, 0, this.LIZ.getWidth(), this.LIZ.getHeight(), Math.max(0.0f, this.LIZ.getRadius()));
            }
        });
        setClipToOutline(true);
    }
}
