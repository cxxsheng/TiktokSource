package com.ss.android.ugc.aweme.base.ui;

import X.C0XNL;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import androidx.core.view.ViewCompat;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import defpackage.v2;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS297S0000000_1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class DashedLineView extends View {
    public final int a;
    public final int b;
    public final Lazy c;
    public boolean d;

    private final Paint getLinePaint() {
        return (Paint) this.c.getValue();
    }

    public final void setColor(int i) {
        getLinePaint().setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), i));
        invalidate();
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ba.ui.DashedLineView", "com_ss_android_ugc_aweme_base_ui_DashedLineView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        float strokeWidth;
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        getLinePaint().setStrokeWidth(getHeight());
        float paddingStart = ViewCompat.getPaddingStart(this);
        float paddingEnd = ViewCompat.getPaddingEnd(this);
        int width = getWidth() / this.b;
        if (getLinePaint().getStrokeCap() == Paint.Cap.ROUND) {
            strokeWidth = getLinePaint().getStrokeWidth() / 2.0f;
        } else {
            strokeWidth = 0.0f;
        }
        float f = paddingStart + strokeWidth;
        float height = getHeight() / 2;
        if (this.d) {
            for (int i = 0; i < width; i++) {
                canvas.drawLine(f, height, f + this.a, height, getLinePaint());
                f += this.a + this.b;
            }
            return;
        }
        canvas.drawLine(f, height, getWidth() - paddingEnd, height, getLinePaint());
    }

    public final void LIZ(int i, boolean z) {
        this.d = z;
        getLinePaint().setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), i));
        invalidate();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DashedLineView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        int iDp2px = UnitUtils.dp2px(6.0d);
        this.a = iDp2px;
        int iDp2px2 = UnitUtils.dp2px(3.0d);
        this.b = iDp2px2;
        this.c = LazyKt__LazyJVMKt.lazy(AFLambdaS297S0000000_1.get$arr$(125));
        this.d = true;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, new int[]{R.attr.__res_0x7f0404ae, R.attr.__res_0x7f0404b0, R.attr.__res_0x7f040bfd});
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
        getLinePaint().setColor(typedArrayObtainStyledAttributes.getColor(1, ViewCompat.MEASURED_STATE_MASK));
        this.b = typedArrayObtainStyledAttributes.getDimensionPixelSize(0, iDp2px2);
        this.a = typedArrayObtainStyledAttributes.getDimensionPixelSize(2, iDp2px);
        typedArrayObtainStyledAttributes.recycle();
    }
}
