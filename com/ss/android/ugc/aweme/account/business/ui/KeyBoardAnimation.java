package com.ss.android.ugc.aweme.account.business.ui;

import X.C0VLJ;
import Y.AUListenerS208S0200000_1;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import kotlin.jvm.internal.ALambdaS138S0400000_19;
import kotlin.jvm.internal.ALambdaS279S0300000_4;
import kotlin.jvm.internal.ALambdaS544S0200000_19;
import kotlin.jvm.internal.ALambdaS850S0100000_19;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes13.dex */
public final class KeyBoardAnimation {
    public final AnimatorSet LIZ;
    public final AnimatorSet LIZIZ;
    public boolean LIZJ;

    public KeyBoardAnimation(View title, View viewBelowTitle, View titleInBar, View titleBarSplit) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(viewBelowTitle, "viewBelowTitle");
        Intrinsics.checkNotNullParameter(titleInBar, "titleInBar");
        Intrinsics.checkNotNullParameter(titleBarSplit, "titleBarSplit");
        AnimatorSet animatorSet = new AnimatorSet();
        this.LIZ = animatorSet;
        AnimatorSet animatorSet2 = new AnimatorSet();
        this.LIZIZ = animatorSet2;
        ViewGroup.LayoutParams layoutParams = title.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
        ConstraintLayout.LayoutParams layoutParams2 = (ConstraintLayout.LayoutParams) layoutParams;
        ViewGroup.LayoutParams layoutParams3 = viewBelowTitle.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams3, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
        ConstraintLayout.LayoutParams layoutParams4 = (ConstraintLayout.LayoutParams) layoutParams3;
        int i = ((ViewGroup.MarginLayoutParams) layoutParams2).topMargin;
        ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(i, ((i - ((ViewGroup.MarginLayoutParams) layoutParams4).topMargin) - title.getHeight()) - UnitUtils.dp2px(14.0d));
        valueAnimatorOfInt.setDuration(300L);
        valueAnimatorOfInt.addUpdateListener(new AUListenerS208S0200000_1(layoutParams2, title, 13));
        C0VLJ c0vlj = new C0VLJ();
        c0vlj.a = new ALambdaS138S0400000_19(title, layoutParams4, viewBelowTitle, this, 5);
        TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfInt, c0vlj);
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(title, "alpha", 1.0f, 0.0f);
        objectAnimatorOfFloat.setDuration(150L);
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(titleBarSplit, "alpha", 0.0f, 1.0f);
        objectAnimatorOfFloat2.setDuration(300L);
        C0VLJ c0vlj2 = new C0VLJ();
        c0vlj2.b = new ALambdaS850S0100000_19(titleBarSplit, 374);
        TimonTransmit.android_animation_Animator_addListener(objectAnimatorOfFloat2, c0vlj2);
        ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(titleInBar, "scaleX", 0.0f, 1.0f);
        objectAnimatorOfFloat3.setDuration(300L);
        C0VLJ c0vlj3 = new C0VLJ();
        c0vlj3.b = new ALambdaS850S0100000_19(titleInBar, 371);
        TimonTransmit.android_animation_Animator_addListener(objectAnimatorOfFloat3, c0vlj3);
        ObjectAnimator objectAnimatorOfFloat4 = ObjectAnimator.ofFloat(titleInBar, "scaleY", 0.0f, 1.0f);
        objectAnimatorOfFloat4.setDuration(300L);
        animatorSet.play(valueAnimatorOfInt).with(objectAnimatorOfFloat).with(objectAnimatorOfFloat2).with(objectAnimatorOfFloat3).with(objectAnimatorOfFloat4);
        ObjectAnimator objectAnimatorOfFloat5 = ObjectAnimator.ofFloat(titleInBar, "scaleX", 1.0f, 0.0f);
        objectAnimatorOfFloat5.setDuration(300L);
        C0VLJ c0vlj4 = new C0VLJ();
        c0vlj4.a = new ALambdaS544S0200000_19(titleInBar, this, 43);
        TimonTransmit.android_animation_Animator_addListener(objectAnimatorOfFloat5, c0vlj4);
        ObjectAnimator objectAnimatorOfFloat6 = ObjectAnimator.ofFloat(titleInBar, "scaleY", 1.0f, 0.0f);
        objectAnimatorOfFloat6.setDuration(300L);
        ObjectAnimator objectAnimatorOfFloat7 = ObjectAnimator.ofFloat(titleBarSplit, "alpha", 1.0f, 0.0f);
        objectAnimatorOfFloat7.setDuration(300L);
        C0VLJ c0vlj5 = new C0VLJ();
        c0vlj5.a = new ALambdaS850S0100000_19(titleBarSplit, 373);
        TimonTransmit.android_animation_Animator_addListener(objectAnimatorOfFloat7, c0vlj5);
        ValueAnimator valueAnimatorOfInt2 = ValueAnimator.ofInt(((((ViewGroup.MarginLayoutParams) layoutParams2).topMargin - ((ViewGroup.MarginLayoutParams) layoutParams4).topMargin) - title.getHeight()) - UnitUtils.dp2px(14.0d), ((ViewGroup.MarginLayoutParams) layoutParams2).topMargin);
        valueAnimatorOfInt2.setDuration(300L);
        valueAnimatorOfInt2.addUpdateListener(new AUListenerS208S0200000_1(layoutParams2, title, 12));
        C0VLJ c0vlj6 = new C0VLJ();
        c0vlj6.b = new ALambdaS279S0300000_4(title, layoutParams4, viewBelowTitle, 2);
        TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfInt2, c0vlj6);
        ObjectAnimator objectAnimatorOfFloat8 = ObjectAnimator.ofFloat(title, "alpha", 0.0f, 0.0f, 1.0f);
        objectAnimatorOfFloat8.setDuration(300L);
        C0VLJ c0vlj7 = new C0VLJ();
        c0vlj7.b = new ALambdaS850S0100000_19(title, 372);
        TimonTransmit.android_animation_Animator_addListener(objectAnimatorOfFloat8, c0vlj7);
        animatorSet2.play(objectAnimatorOfFloat5).with(objectAnimatorOfFloat6).with(objectAnimatorOfFloat7).with(valueAnimatorOfInt2).with(objectAnimatorOfFloat8);
    }
}
