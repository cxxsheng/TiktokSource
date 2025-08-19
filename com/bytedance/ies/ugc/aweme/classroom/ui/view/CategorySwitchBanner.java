package com.bytedance.ies.ugc.aweme.classroom.ui.view;

import X.C0XNL;
import X.C829390WYs;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.util.Property;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import defpackage.v2;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.internal.AFLambdaS318S0000000_20;
import kotlin.jvm.internal.ALambdaS851S0100000_20;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes14.dex */
public final class CategorySwitchBanner extends ConstraintLayout {
    public CharSequence a;
    public boolean b;
    public final Lazy c;
    public final Lazy d;
    public final Lazy e;

    private final int getDefaultCategoryColor() {
        return getDefaultBaseColor();
    }

    private final Drawable getDefaultHintIcon() {
        return (Drawable) this.e.getValue();
    }

    private final int getDefaultHintTextColor() {
        return ((Number) this.d.getValue()).intValue();
    }

    public final int getDefaultBaseColor() {
        return ((Number) this.c.getValue()).intValue();
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.b.ie.u.aw.cla.ui.v.CategorySwitchBanner", "com_bytedance_ies_ugc_aweme_classroom_ui_view_CategorySwitchBanner_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public static Animator D1(final CategorySwitchBanner categorySwitchBanner) {
        Pair pair;
        boolean z = categorySwitchBanner.b;
        Float fValueOf = Float.valueOf(180.0f);
        if (z) {
            pair = TuplesKt.to(fValueOf, Float.valueOf(360.0f));
        } else {
            pair = TuplesKt.to(Float.valueOf(0.0f), fValueOf);
        }
        float fFloatValue = ((Number) pair.getFirst()).floatValue();
        float fFloatValue2 = ((Number) pair.getSecond()).floatValue();
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(categorySwitchBanner, R.id.oqv);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
            return null;
        }
        if (!categorySwitchBanner.b) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setRotation(0.0f);
        }
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, (Property<View, Float>) View.ROTATION, fFloatValue, fFloatValue2);
        objectAnimatorOfFloat.setInterpolator(new AccelerateDecelerateInterpolator());
        objectAnimatorOfFloat.setDuration(300L);
        final boolean z2 = categorySwitchBanner.b;
        TimonTransmit.android_animation_Animator_addListener(objectAnimatorOfFloat, new AnimatorListenerAdapter(z2) { // from class: X.0WYq
            public DelegateAnimatorListener _d_p;
            public final boolean a;

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationCancel(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                this.b.b = this.a;
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                this.b.b = !this.a;
            }

            {
                this.a = z2;
            }
        });
        return objectAnimatorOfFloat;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public CategorySwitchBanner(Context ctx, AttributeSet attributeSet) {
        this(ctx, attributeSet, 0);
        Intrinsics.checkNotNullParameter(ctx, "ctx");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CategorySwitchBanner(Context ctx, AttributeSet attributeSet, int i) throws Throwable {
        super(ctx, attributeSet, i);
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        this.a = "";
        this.c = LazyKt__LazyJVMKt.lazy(AFLambdaS318S0000000_20.get$arr$(72));
        this.d = LazyKt__LazyJVMKt.lazy(new ALambdaS851S0100000_20(this, 187));
        this.e = LazyKt__LazyJVMKt.lazy(new ALambdaS851S0100000_20(this, 186));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(getContext()), R.layout.__res_0x7f0d069c, this, true);
        TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, new int[]{R.attr.__res_0x7f040314, R.attr.__res_0x7f040315, R.attr.__res_0x7f040317, R.attr.__res_0x7f040657, R.attr.__res_0x7f040658, R.attr.__res_0x7f040659});
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
        String string = typedArrayObtainStyledAttributes.getString(0);
        this.a = string == null ? "切换章节" : string;
        int color = typedArrayObtainStyledAttributes.getColor(2, getDefaultCategoryColor());
        boolean z = typedArrayObtainStyledAttributes.getBoolean(1, false);
        String text = typedArrayObtainStyledAttributes.getText(4);
        text = text == null ? "点击切换" : text;
        int color2 = typedArrayObtainStyledAttributes.getColor(5, getDefaultHintTextColor());
        Drawable drawable = typedArrayObtainStyledAttributes.getDrawable(3);
        drawable = drawable == null ? getDefaultHintIcon() : drawable;
        typedArrayObtainStyledAttributes.recycle();
        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.oqs);
        if (textView != null) {
            textView.setText(this.a);
            textView.setTextColor(color);
            C829390WYs.LIZ(textView, z);
        }
        TextView textView2 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.oqu);
        if (textView2 != null) {
            textView2.setText(text);
            textView2.setTextColor(color2);
        }
        AppCompatImageView appCompatImageView = (AppCompatImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.oqv);
        if (appCompatImageView != null) {
            appCompatImageView.setImageDrawable(drawable);
        }
    }
}
