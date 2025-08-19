package com.bytedance.android.xr.business.floatwindow;

import X.C0XNL;
import X.C2220741Bp7;
import android.content.Context;
import android.graphics.Canvas;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.widget.RelativeLayout;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public class RoundKornerRelativeLayout extends RelativeLayout {
    public final C2220741Bp7 a;

    public final float getCornerRadius() {
        return this.a.LJ;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(final Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        this.a.LIZIZ(canvas, new Function1<Canvas, Unit>() { // from class: com.bytedance.android.xr.business.floatwindow.RoundKornerRelativeLayout.dispatchDraw.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Canvas canvas2) {
                Canvas it = canvas2;
                Intrinsics.checkNotNullParameter(it, "it");
                RoundKornerRelativeLayout.super.dispatchDraw(it);
                RoundKornerRelativeLayout.this.getClass();
                return Unit.INSTANCE;
            }
        });
    }

    public final void setCornerRadius(float f) {
        this.a.LIZJ(f);
        invalidate();
    }

    public final void setHeight(int i) {
        getLayoutParams().height = i;
        requestLayout();
    }

    public final void setWidth(int i) {
        getLayoutParams().width = i;
        requestLayout();
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        C2220741Bp7 c2220741Bp7 = this.a;
        if (c2220741Bp7.LJ > 0.0f) {
            c2220741Bp7.LIZIZ(canvas, new Function1<Canvas, Unit>() { // from class: com.bytedance.android.xr.business.floatwindow.RoundKornerRelativeLayout.draw.1
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(Canvas canvas2) {
                    Canvas it = canvas2;
                    Intrinsics.checkNotNullParameter(it, "it");
                    RoundKornerRelativeLayout.super.draw(it);
                    return Unit.INSTANCE;
                }
            });
        } else {
            super.draw(canvas);
        }
    }

    @Override // android.view.View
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
                CatcherTrace.reportThrowable(e, "c.b.a.x.bu.fl.RoundKornerRelativeLayout", "com_bytedance_android_xr_business_floatwindow_RoundKornerRelativeLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public RoundKornerRelativeLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RoundKornerRelativeLayout(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = new C2220741Bp7(0.0f);
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        this.a.LIZLLL(i, i2);
    }
}
