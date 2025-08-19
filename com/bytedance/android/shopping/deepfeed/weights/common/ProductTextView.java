package com.bytedance.android.shopping.deepfeed.weights.common;

import X.C0N46;
import X.C0N47;
import X.C0XNL;
import X.C1108004Ex;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Typeface;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.ViewGroup;
import androidx.appcompat.widget.AppCompatTextView;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class ProductTextView extends AppCompatTextView {
    public final C1108004Ex a;
    public final float[] b;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ProductTextView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 4, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public final void setWeight(Integer num) {
        if (num != null) {
            num.intValue();
            ConcurrentHashMap<String, C0N47> concurrentHashMap = C0N46.LIZ;
            Context context = getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            Typeface typefaceLIZLLL = C0N46.LIZLLL("DouyinNumberABC-Medium", num, context);
            if (typefaceLIZLLL != null) {
                setTypeface(typefaceLIZLLL);
            }
        }
    }

    @Override // androidx.appcompat.widget.AppCompatTextView, android.widget.TextView, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.b.a.sh.deepfeed.wei.com.ProductTextView", "com_bytedance_android_shopping_deepfeed_weights_common_ProductTextView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // androidx.appcompat.widget.AppCompatTextView, android.widget.TextView, android.view.View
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
    public ProductTextView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = C1108004Ex.LIZJ;
        this.b = new float[]{typedArrayObtainStyledAttributes.getDimension(1, 0.0f), typedArrayObtainStyledAttributes.getDimension(3, 0.0f), typedArrayObtainStyledAttributes.getDimension(2, 0.0f), typedArrayObtainStyledAttributes.getDimension(0, 0.0f)};
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, new int[]{R.attr.__res_0x7f04049f, R.attr.__res_0x7f0404a0, R.attr.__res_0x7f0404a1, R.attr.__res_0x7f0404a2, R.attr.__res_0x7f0404a5}, 0, 0);
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
        setWeight(Integer.valueOf(typedArrayObtainStyledAttributes.getInt(4, 400)));
        typedArrayObtainStyledAttributes.recycle();
    }

    public /* synthetic */ ProductTextView(Context context, AttributeSet attributeSet, int i, int i2) {
        this(context, (i & 2) != 0 ? null : attributeSet, 0);
    }
}
