package com.bytedance.android.shopping.mall.homepage.card.common;

import X.C0XNL;
import X.C346350DbC;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.ViewOutlineProvider;
import com.bytedance.android.ec.hybrid.list.view.ECPredictHeightLayout;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public class ECRoundedLinearLayout extends ECPredictHeightLayout {
    public float b;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ECRoundedLinearLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 4, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        int i = (this.b > 0.0f ? 1 : (this.b == 0.0f ? 0 : -1));
        super.dispatchDraw(canvas);
    }

    public final void setRadius(float f) {
        C346350DbC c346350DbC;
        this.b = f;
        if (f > 0.0f) {
            ViewOutlineProvider outlineProvider = getOutlineProvider();
            if ((outlineProvider instanceof C346350DbC) && (c346350DbC = (C346350DbC) outlineProvider) != null) {
                c346350DbC.LIZ = f;
            }
        }
    }

    @Override // com.bytedance.android.ec.hybrid.list.view.ECPredictHeightLayout, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.b.a.sh.ma.ho.car.com.ECRoundedLinearLayout", "com_bytedance_android_shopping_mall_homepage_card_common_ECRoundedLinearLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ECRoundedLinearLayout(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet, new int[]{R.attr.__res_0x7f040837, R.attr.rounded_radius}, i, 0);
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
        if (typedArrayObtainStyledAttributes.hasValue(1)) {
            this.b = typedArrayObtainStyledAttributes.getDimensionPixelOffset(1, 0);
        }
        typedArrayObtainStyledAttributes.recycle();
    }

    public /* synthetic */ ECRoundedLinearLayout(Context context, AttributeSet attributeSet, int i, int i2) {
        this(context, (i & 2) != 0 ? null : attributeSet, 0);
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        float f = this.b;
        int i5 = (f > 0.0f ? 1 : (f == 0.0f ? 0 : -1));
        if (f > 0.0f) {
            setClipToOutline(true);
            setOutlineProvider(new C346350DbC(this.b, i, i2));
        }
    }
}
