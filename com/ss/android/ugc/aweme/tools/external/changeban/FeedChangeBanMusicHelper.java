package com.ss.android.ugc.aweme.tools.external.changeban;

import Y.AUListenerS189S0100000_1;
import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.app.Activity;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.ies.dmt.ui.widget.DmtButton;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import java.util.UUID;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS326S0000000_28;
import kotlin.jvm.internal.ALambdaS859S0100000_28;
import kotlin.jvm.internal.ALambdaS888S0100000_4;
import kotlin.jvm.internal.ALambdaS912S0100000_28;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes22.dex */
public final class FeedChangeBanMusicHelper {
    public static final String LJIILJJIL;
    public final Activity LIZ;
    public final VideoItemParams LIZIZ;
    public View LIZJ;
    public ViewGroup LIZLLL;
    public ViewGroup LJ;
    public View LJFF;
    public TextView LJI;
    public DmtButton LJII;
    public ViewGroup LJIIIIZZ;
    public int LJIIIZ;
    public int LJIIJ;
    public int LJIIJJI;
    public Aweme LJIIL;
    public String LJIILIIL;

    static {
        String string = UUID.randomUUID().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        LJIILJJIL = string;
    }

    public final void LIZJ() {
        this.LJIIIZ = 1;
        AnimatorSet animatorSet = new AnimatorSet();
        ALambdaS912S0100000_28 aLambdaS912S0100000_28 = new ALambdaS912S0100000_28(this, 595);
        ALambdaS859S0100000_28 aLambdaS859S0100000_28 = new ALambdaS859S0100000_28(this, 965);
        AFLambdaS326S0000000_28 aFLambdaS326S0000000_28 = AFLambdaS326S0000000_28.get$arr$(652);
        getClass();
        AnimatorSet.Builder builderAfter = animatorSet.play(LIZ(0.0f, 1.0f, 100L, aLambdaS859S0100000_28, aFLambdaS326S0000000_28, aLambdaS912S0100000_28)).after(50L);
        ALambdaS912S0100000_28 aLambdaS912S0100000_282 = new ALambdaS912S0100000_28(this, 596);
        AFLambdaS326S0000000_28 aFLambdaS326S0000000_282 = AFLambdaS326S0000000_28.get$arr$(651);
        AFLambdaS326S0000000_28 aFLambdaS326S0000000_283 = AFLambdaS326S0000000_28.get$arr$(652);
        getClass();
        builderAfter.after(LIZ(1.0f, 0.0f, 50L, aFLambdaS326S0000000_282, aFLambdaS326S0000000_283, aLambdaS912S0100000_282));
        AnimatorSet animatorSet2 = new AnimatorSet();
        float f = this.LJIIJ;
        float f2 = this.LJIIJJI;
        ALambdaS888S0100000_4 aLambdaS888S0100000_4 = new ALambdaS888S0100000_4(this, 751);
        AFLambdaS326S0000000_28 aFLambdaS326S0000000_284 = AFLambdaS326S0000000_28.get$arr$(651);
        AFLambdaS326S0000000_28 aFLambdaS326S0000000_285 = AFLambdaS326S0000000_28.get$arr$(652);
        getClass();
        AnimatorSet.Builder builderWith = animatorSet2.play(LIZ(f, f2, 200L, aFLambdaS326S0000000_284, aFLambdaS326S0000000_285, aLambdaS888S0100000_4)).with(animatorSet);
        ALambdaS888S0100000_4 aLambdaS888S0100000_42 = new ALambdaS888S0100000_4(this, 752);
        AFLambdaS326S0000000_28 aFLambdaS326S0000000_286 = AFLambdaS326S0000000_28.get$arr$(651);
        AFLambdaS326S0000000_28 aFLambdaS326S0000000_287 = AFLambdaS326S0000000_28.get$arr$(652);
        getClass();
        AnimatorSet.Builder builderWith2 = builderWith.with(LIZ(0.0f, 180.0f, 200L, aFLambdaS326S0000000_286, aFLambdaS326S0000000_287, aLambdaS888S0100000_42));
        ALambdaS888S0100000_4 aLambdaS888S0100000_43 = new ALambdaS888S0100000_4(this, 753);
        AFLambdaS326S0000000_28 aFLambdaS326S0000000_288 = AFLambdaS326S0000000_28.get$arr$(651);
        AFLambdaS326S0000000_28 aFLambdaS326S0000000_289 = AFLambdaS326S0000000_28.get$arr$(652);
        getClass();
        builderWith2.with(LIZ(17.0f, 8.0f, 200L, aFLambdaS326S0000000_288, aFLambdaS326S0000000_289, aLambdaS888S0100000_43));
        animatorSet2.start();
    }

    public final void LIZLLL() {
        this.LJIIIZ = 0;
        AnimatorSet animatorSet = new AnimatorSet();
        AnimatorSet.Builder builderPlay = animatorSet.play(LIZ(1.0f, 0.0f, 100L, new ALambdaS859S0100000_28(this, 966), new ALambdaS859S0100000_28(this, 967), new ALambdaS912S0100000_28(this, 597)));
        ALambdaS912S0100000_28 aLambdaS912S0100000_28 = new ALambdaS912S0100000_28(this, 598);
        ALambdaS859S0100000_28 aLambdaS859S0100000_28 = new ALambdaS859S0100000_28(this, 968);
        AFLambdaS326S0000000_28 aFLambdaS326S0000000_28 = AFLambdaS326S0000000_28.get$arr$(652);
        getClass();
        builderPlay.after(LIZ(0.0f, 1.0f, 100L, aLambdaS859S0100000_28, aFLambdaS326S0000000_28, aLambdaS912S0100000_28));
        AnimatorSet animatorSet2 = new AnimatorSet();
        float f = this.LJIIJJI;
        float f2 = this.LJIIJ;
        ALambdaS888S0100000_4 aLambdaS888S0100000_4 = new ALambdaS888S0100000_4(this, 754);
        AFLambdaS326S0000000_28 aFLambdaS326S0000000_282 = AFLambdaS326S0000000_28.get$arr$(651);
        AFLambdaS326S0000000_28 aFLambdaS326S0000000_283 = AFLambdaS326S0000000_28.get$arr$(652);
        getClass();
        AnimatorSet.Builder builderWith = animatorSet2.play(LIZ(f, f2, 200L, aFLambdaS326S0000000_282, aFLambdaS326S0000000_283, aLambdaS888S0100000_4)).with(animatorSet);
        ALambdaS888S0100000_4 aLambdaS888S0100000_42 = new ALambdaS888S0100000_4(this, 755);
        AFLambdaS326S0000000_28 aFLambdaS326S0000000_284 = AFLambdaS326S0000000_28.get$arr$(651);
        AFLambdaS326S0000000_28 aFLambdaS326S0000000_285 = AFLambdaS326S0000000_28.get$arr$(652);
        getClass();
        AnimatorSet.Builder builderWith2 = builderWith.with(LIZ(8.0f, 17.0f, 200L, aFLambdaS326S0000000_284, aFLambdaS326S0000000_285, aLambdaS888S0100000_42));
        ALambdaS888S0100000_4 aLambdaS888S0100000_43 = new ALambdaS888S0100000_4(this, 756);
        AFLambdaS326S0000000_28 aFLambdaS326S0000000_286 = AFLambdaS326S0000000_28.get$arr$(651);
        AFLambdaS326S0000000_28 aFLambdaS326S0000000_287 = AFLambdaS326S0000000_28.get$arr$(652);
        getClass();
        builderWith2.with(LIZ(180.0f, 0.0f, 200L, aFLambdaS326S0000000_286, aFLambdaS326S0000000_287, aLambdaS888S0100000_43));
        animatorSet2.start();
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        String str = this.LJIILIIL;
        if (str == null) {
            Intrinsics.throwUninitializedPropertyAccessException("enterFrom");
            str = null;
        }
        eventMapBuilderNewBuilder.appendParam("enter_from", str);
        eventMapBuilderNewBuilder.appendParam("enter_method", "video_bottom");
        TrackerAttributionWrapper.mobClickHelperOnEventV3("click_music_mute_detail", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.tools.external.changeban.FeedChangeBanMusicHelper", "com.ss.android.ugc.aweme.tools.external.changeban.FeedChangeBanMusicHelper", "mobChangeBanMusicDetail", "()V", "0");
    }

    public FeedChangeBanMusicHelper(FragmentActivity fragmentActivity, VideoItemParams videoItemParams) {
        Intrinsics.checkNotNullParameter(videoItemParams, "videoItemParams");
        this.LIZ = fragmentActivity;
        this.LIZIZ = videoItemParams;
        this.LJIIIZ = 1;
    }

    public static ValueAnimator LIZ(float f, float f2, long j, final Function0 function0, final Function0 function02, Function1 function1) {
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(f, f2);
        valueAnimatorOfFloat.setDuration(j).setInterpolator(new AccelerateDecelerateInterpolator());
        valueAnimatorOfFloat.addUpdateListener(new AUListenerS189S0100000_1(function1, 261));
        TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfFloat, new Animator.AnimatorListener() { // from class: X.04YU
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
            public final void onAnimationEnd(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                function02.invoke();
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationStart(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                function0.invoke();
            }
        });
        Intrinsics.checkNotNull(valueAnimatorOfFloat);
        return valueAnimatorOfFloat;
    }
}
