package com.ss.android.ugc.aweme.playable.interactive.view;

import X.C0XNL;
import X.C2227308hI;
import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.graphics.Bitmap;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.core.ScaleType;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import defpackage.v2;
import java.util.ArrayList;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS835S0100000_4;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import t.TimonTransmit;

/* loaded from: classes45.dex */
public final class InteractiveCapsuleView extends ConstraintLayout {
    public final Lazy a;
    public final Lazy b;
    public final Lazy c;
    public final Lazy d;
    public final Lazy e;

    private final ConstraintLayout getCapsuleHolder() {
        Object value = this.a.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (ConstraintLayout) value;
    }

    private final SmartImageView getCapsuleIcon() {
        Object value = this.c.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (SmartImageView) value;
    }

    private final TextView getCapsuleSubtitle() {
        Object value = this.e.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (TextView) value;
    }

    private final TextView getCapsuleTitle() {
        Object value = this.d.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (TextView) value;
    }

    public final LinearLayout getCapsuleContainer() {
        Object value = this.b.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (LinearLayout) value;
    }

    public final ObjectAnimator D1() {
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(getCapsuleContainer(), "translationY", getCapsuleHolder().getHeight() - UnitUtils.dp2px(119.0d));
        objectAnimatorOfFloat.setDuration(150L);
        return objectAnimatorOfFloat;
    }

    public final ObjectAnimator E1() {
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(getCapsuleContainer(), "translationY", getCapsuleHolder().getHeight() - UnitUtils.dp2px(139.0d));
        objectAnimatorOfFloat.setDuration(50L);
        return objectAnimatorOfFloat;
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pla5.int5.v.InteractiveCapsuleView", "com_ss_android_ugc_aweme_playable_interactive_view_InteractiveCapsuleView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void L1(final Function0<Unit> function0) {
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(getCapsuleContainer(), "translationY", getCapsuleHolder().getHeight() - UnitUtils.dp2px(159.0d));
        objectAnimatorOfFloat.setDuration(100L);
        AnimatorSet animatorSet = new AnimatorSet();
        ArrayList arrayList = new ArrayList();
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(getCapsuleContainer(), "translationY", getCapsuleHolder().getHeight() - UnitUtils.dp2px(89.0d));
        objectAnimatorOfFloat2.setDuration(100L);
        arrayList.add(objectAnimatorOfFloat2);
        ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(getCapsuleContainer(), "alpha", 1.0f, 0.0f);
        objectAnimatorOfFloat3.setDuration(100L);
        TimonTransmit.android_animation_Animator_addListener(objectAnimatorOfFloat3, new Animator.AnimatorListener() { // from class: X.09BT
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationCancel(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationRepeat(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationStart(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                this.a.getCapsuleContainer().setVisibility(8);
                function0.invoke();
            }
        });
        arrayList.add(objectAnimatorOfFloat3);
        animatorSet.playTogether(CollectionsKt___CollectionsKt.toList(arrayList));
        AnimatorSet animatorSet2 = new AnimatorSet();
        animatorSet2.playSequentially(objectAnimatorOfFloat, animatorSet);
        animatorSet2.start();
    }

    public final void I1(CoroutineScope coroutineScope, Function0<Unit> animationEndCallback) {
        Intrinsics.checkNotNullParameter(animationEndCallback, "animationEndCallback");
        if (coroutineScope == null) {
            return;
        }
        BuildersKt__Builders_commonKt.launch$default(coroutineScope, null, null, new InteractiveCapsuleView$startCapsuleAnimation$1(this, animationEndCallback, null), 3, null);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InteractiveCapsuleView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.NONE;
        this.a = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS835S0100000_4(this, 615));
        this.b = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS835S0100000_4(this, 614));
        this.c = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS835S0100000_4(this, 616));
        this.d = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS835S0100000_4(this, 618));
        this.e = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS835S0100000_4(this, 617));
        LayoutInflater.from(context).inflate(R.layout.__res_0x7f0d1d87, this);
    }

    public final void H1(UrlModel urlModel, String str, String str2) {
        TextView capsuleTitle = getCapsuleTitle();
        if (str == null) {
            str = getResources().getString(R.string.__res_0x7f115422);
            Intrinsics.checkNotNullExpressionValue(str, "getString(...)");
        }
        capsuleTitle.setText(str);
        if (str2 != null && str2.length() != 0) {
            getCapsuleSubtitle().setText(str2);
        } else {
            getCapsuleSubtitle().setVisibility(8);
        }
        LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(C2227308hI.LIZ(urlModel));
        lightenImageRequestBuilderLoad.autoPlayAnimations(true);
        lightenImageRequestBuilderLoad.placeholder(R.drawable.__res_0x7f0828fb);
        lightenImageRequestBuilderLoad.actualImageScaleType(ScaleType.CENTER_CROP);
        lightenImageRequestBuilderLoad.bitmapConfig(Bitmap.Config.ARGB_8888);
        lightenImageRequestBuilderLoad.into(getCapsuleIcon());
        lightenImageRequestBuilderLoad.callerId("InteractiveLoadingMaskView");
        lightenImageRequestBuilderLoad.display();
    }
}
