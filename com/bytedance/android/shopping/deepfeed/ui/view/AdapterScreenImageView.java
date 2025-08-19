package com.bytedance.android.shopping.deepfeed.ui.view;

import X.C0XNL;
import X.C1108004Ex;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.ViewGroup;
import androidx.appcompat.widget.AppCompatImageView;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.lancet.ImageStopLossLanect;
import defpackage.v2;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class AdapterScreenImageView extends AppCompatImageView {
    public final C1108004Ex a;
    public final float[] b;

    @Override // android.widget.ImageView, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ImageStopLossLanect.clearImage(this);
    }

    @Override // androidx.appcompat.widget.AppCompatImageView, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.b.a.sh.deepfeed.ui.v.AdapterScreenImageView", "com_bytedance_android_shopping_deepfeed_ui_view_AdapterScreenImageView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public AdapterScreenImageView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // android.widget.ImageView, android.view.View
    public final void onMeasure(int i, int i2) {
        Pair<Integer, Integer> pairLIZJ;
        ViewGroup.MarginLayoutParams marginLayoutParams;
        C1108004Ex c1108004Ex;
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams) != null && (c1108004Ex = this.a) != null) {
            c1108004Ex.LIZ(marginLayoutParams, this.b);
        }
        C1108004Ex c1108004Ex2 = this.a;
        if (c1108004Ex2 != null && (pairLIZJ = c1108004Ex2.LIZJ(i, i2)) != null) {
            super.onMeasure(pairLIZJ.getFirst().intValue(), pairLIZJ.getSecond().intValue());
        } else {
            super.onMeasure(i, i2);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AdapterScreenImageView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = C1108004Ex.LIZJ;
        this.b = new float[]{typedArrayObtainStyledAttributes.getDimension(1, 0.0f), typedArrayObtainStyledAttributes.getDimension(3, 0.0f), typedArrayObtainStyledAttributes.getDimension(2, 0.0f), typedArrayObtainStyledAttributes.getDimension(0, 0.0f)};
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, new int[]{R.attr.__res_0x7f04049f, R.attr.__res_0x7f0404a0, R.attr.__res_0x7f0404a1, R.attr.__res_0x7f0404a2}, 0, 0);
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
        typedArrayObtainStyledAttributes.recycle();
    }
}
