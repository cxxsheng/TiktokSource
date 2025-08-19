package com.bytedance.android.shopping.anchorv4.widgets;

import X.C0XNL;
import X.C331420CsD;
import X.C337430D4o;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Outline;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewOutlineProvider;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.android.shopping.anchorv3.compat.UserInteractFrameLayout;
import com.bytedance.android.shopping.anchorv4.components.TopGuideGaussComponent;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import kotlin.Lazy;

/* loaded from: classes53.dex */
public class TopRoundFrameLayout extends UserInteractFrameLayout {
    public int c;
    public C337430D4o d;

    public float getRadius() {
        return this.c;
    }

    @Override // com.bytedance.android.shopping.anchorv3.compat.UserInteractFrameLayout, android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
    }

    public void setBorderRadius(int i) {
        this.c = i;
        LIZ(getWidth(), getHeight());
        invalidate();
    }

    @Override // com.bytedance.android.shopping.anchorv3.compat.UserInteractFrameLayout, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.sh.anc1.wid.TopRoundFrameLayout", "com_bytedance_android_shopping_anchorv4_widgets_TopRoundFrameLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public TopRoundFrameLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public final void LIZ(int i, int i2) {
        Lazy<Boolean> lazy = TopGuideGaussComponent.e;
        if (C331420CsD.LIZ()) {
            setOutlineProvider(new ViewOutlineProvider() { // from class: X.0D4p
                @Override // android.view.ViewOutlineProvider
                public final void getOutline(View view, Outline outline) {
                    outline.setRoundRect(0, 0, this.LIZ.getWidth(), this.LIZ.getHeight(), this.LIZ.c);
                }
            });
            setClipToOutline(true);
        } else {
            if (this.d == null) {
                this.d = new C337430D4o();
            }
            setClipToOutline(true);
            C337430D4o c337430D4o = this.d;
            c337430D4o.LIZ = this.c;
            c337430D4o.LIZIZ = i;
            c337430D4o.LIZJ = i2;
            setOutlineProvider(c337430D4o);
        }
        C337430D4o c337430D4o2 = this.d;
        if (c337430D4o2 != null) {
            c337430D4o2.LIZ = this.c;
            c337430D4o2.LIZIZ = i;
            c337430D4o2.LIZJ = i2;
        }
    }

    public TopRoundFrameLayout(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet, new int[]{R.attr.__res_0x7f040837, R.attr.rounded_radius}, i, 0);
        if (typedArrayObtainStyledAttributes.hasValue(1)) {
            this.c = typedArrayObtainStyledAttributes.getDimensionPixelOffset(1, 0);
        }
        typedArrayObtainStyledAttributes.recycle();
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        LIZ(i, i2);
    }
}
