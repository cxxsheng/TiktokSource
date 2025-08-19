package com.ss.android.ugc.aweme.view;

import X.C0XNL;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.widget.FrameLayout;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.tools.utils.UIUtils;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class RadiusLayout extends FrameLayout {
    public float[] a;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public RadiusLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        Path path = new Path();
        path.addRoundRect(new RectF(getPaddingLeft(), getPaddingTop(), getWidth() - getPaddingRight(), getHeight() - getPaddingBottom()), this.a, Path.Direction.CW);
        canvas.clipPath(path);
        super.dispatchDraw(canvas);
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.v.RadiusLayout", "com_ss_android_ugc_aweme_view_RadiusLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void setRoundDp(float f) {
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        float fDip2Px = UIUtils.dip2Px(context, f);
        this.a = new float[]{fDip2Px, fDip2Px, fDip2Px, fDip2Px, fDip2Px, fDip2Px, fDip2Px, fDip2Px};
        invalidate();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RadiusLayout(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, new int[]{R.attr.__res_0x7f04034b, R.attr.__res_0x7f040443, R.attr.__res_0x7f040444, R.attr.__res_0x7f040445, R.attr.__res_0x7f040446, R.attr.__res_0x7f0407ec, R.attr.__res_0x7f0407ee, R.attr.__res_0x7f0407ef, R.attr.__res_0x7f0407f0, R.attr.__res_0x7f0407f2, R.attr.__res_0x7f04093b, R.attr.__res_0x7f040a90, R.attr.__res_0x7f040a94, R.attr.__res_0x7f040a95, R.attr.__res_0x7f040a96, R.attr.__res_0x7f040a99, R.attr.__res_0x7f040a9a, R.attr.__res_0x7f040a9b, R.attr.__res_0x7f040a9d, R.attr.__res_0x7f040c12, R.attr.__res_0x7f040c16, R.attr.__res_0x7f040c17, R.attr.__res_0x7f040c1c}, 0, 0);
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
        float fDip2Px = UIUtils.dip2Px(context, typedArrayObtainStyledAttributes.getDimensionPixelSize(10, 12));
        this.a = new float[]{fDip2Px, fDip2Px, fDip2Px, fDip2Px, fDip2Px, fDip2Px, fDip2Px, fDip2Px};
        typedArrayObtainStyledAttributes.recycle();
    }
}
