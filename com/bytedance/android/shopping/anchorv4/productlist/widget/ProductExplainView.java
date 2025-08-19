package com.bytedance.android.shopping.anchorv4.productlist.widget;

import X.C04FT;
import X.C0XNL;
import X.C357840Dtj;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.core.view.ViewCompat;
import com.bytedance.android.ec.core.widget.ECLottieAnimationView;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class ProductExplainView extends C04FT {
    public final ECLottieAnimationView g;

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        LIZ();
    }

    public final void LIZ() {
        if (getVisibility() == 0 && ViewCompat.isAttachedToWindow(this)) {
            if (!this.g.isAnimating()) {
                this.g.playAnimation();
                return;
            }
            return;
        }
        this.g.cancelAnimation();
    }

    @Override // android.view.View
    public void setVisibility(int i) {
        super.setVisibility(i);
        LIZ();
    }

    @Override // X.C04FT, com.bytedance.android.ec.core.widget.RoundedFrameLayout, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.b.a.sh.anc1.productlist.w.ProductExplainView", "com_bytedance_android_shopping_anchorv4_productlist_widget_ProductExplainView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ProductExplainView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(0);
        linearLayout.setBackgroundColor(-620876715);
        linearLayout.setGravity(17);
        ECLottieAnimationView eCLottieAnimationView = new ECLottieAnimationView(context);
        this.g = eCLottieAnimationView;
        eCLottieAnimationView.setAnimation("ec_live_explain_lottie.json");
        eCLottieAnimationView.loop(true);
        linearLayout.addView(eCLottieAnimationView, C357840Dtj.LIZ(10), C357840Dtj.LIZ(10));
        TextView textView = new TextView(context);
        textView.setText("讲解中");
        textView.setTextColor(-1);
        textView.setTextSize(1, 10.0f);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
        layoutParams.leftMargin = C357840Dtj.LIZ(4);
        linearLayout.addView(textView, layoutParams);
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(-1, C357840Dtj.LIZ(20));
        layoutParams2.gravity = 80;
        addView(linearLayout, layoutParams2);
    }
}
