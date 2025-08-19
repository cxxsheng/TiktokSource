package com.ss.android.ugc.aweme.interaction.comment.mutual.widget;

import X.AnonymousClass0938;
import X.C2151708Oi;
import Y.ACListenerS18S0200000_4;
import android.view.View;
import android.view.ViewPropertyAnimator;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.view.animation.RotateAnimation;
import android.widget.ImageView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes45.dex */
public final class FoldableArrowVH extends AnonymousClass0938 {
    public final Function0<Unit> a;
    public final Function1<FoldableArrowVH, Unit> b;
    public State c;
    public final ImageView d;
    public RotateAnimation e;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class State {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ State[] $VALUES;
        public static final State DOWN;
        public static final State LOADING;
        public static final State UP;

        public static EnumEntries<State> getEntries() {
            return $ENTRIES;
        }

        public static State[] values() {
            return (State[]) $VALUES.clone();
        }

        static {
            State state = new State("LOADING", 0);
            LOADING = state;
            State state2 = new State("UP", 1);
            UP = state2;
            State state3 = new State("DOWN", 2);
            DOWN = state3;
            State[] stateArr = {state, state2, state3};
            $VALUES = stateArr;
            $ENTRIES = EnumEntriesKt.enumEntries(stateArr);
        }

        public static State valueOf(String str) {
            return (State) Enum.valueOf(State.class, str);
        }

        public State(String str, int i) {
        }
    }

    public final void h2(State state) {
        ViewPropertyAnimator viewPropertyAnimatorAnimate;
        ViewPropertyAnimator viewPropertyAnimatorRotationBy;
        ViewPropertyAnimator duration;
        ViewPropertyAnimator viewPropertyAnimatorAnimate2;
        ViewPropertyAnimator viewPropertyAnimatorRotationBy2;
        ViewPropertyAnimator duration2;
        State state2 = this.c;
        if (state2 == state) {
            return;
        }
        this.c = state;
        int i = C2151708Oi.LIZ[state.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i == 3) {
                    ImageView imageView = this.d;
                    if (imageView != null) {
                        imageView.setImageResource(R.drawable.__res_0x7f082baa);
                    }
                    RotateAnimation rotateAnimation = this.e;
                    if (rotateAnimation != null) {
                        rotateAnimation.cancel();
                    }
                    ImageView imageView2 = this.d;
                    if (imageView2 != null) {
                        imageView2.clearAnimation();
                    }
                    RotateAnimation rotateAnimation2 = new RotateAnimation(0.0f, -360.0f, 1, 0.5f, 1, 0.5f);
                    rotateAnimation2.setDuration(350L);
                    rotateAnimation2.setRepeatCount(UserPublishActiveness.INVALID_VALUE);
                    rotateAnimation2.setInterpolator(new AccelerateDecelerateInterpolator());
                    rotateAnimation2.setFillAfter(true);
                    this.e = rotateAnimation2;
                    ImageView imageView3 = this.d;
                    if (imageView3 != null) {
                        imageView3.setAnimation(rotateAnimation2);
                    }
                    RotateAnimation rotateAnimation3 = this.e;
                    if (rotateAnimation3 != null) {
                        rotateAnimation3.start();
                        return;
                    }
                    return;
                }
                throw new NoWhenBranchMatchedException();
            }
            RotateAnimation rotateAnimation4 = this.e;
            if (rotateAnimation4 != null) {
                rotateAnimation4.cancel();
            }
            ImageView imageView4 = this.d;
            if (imageView4 != null) {
                imageView4.clearAnimation();
            }
            if (state2 == State.UP) {
                ImageView imageView5 = this.d;
                if (imageView5 == null || (viewPropertyAnimatorAnimate2 = imageView5.animate()) == null || (viewPropertyAnimatorRotationBy2 = viewPropertyAnimatorAnimate2.rotationBy(180.0f)) == null || (duration2 = viewPropertyAnimatorRotationBy2.setDuration(150L)) == null) {
                    return;
                }
                duration2.start();
                return;
            }
            ImageView imageView6 = this.d;
            if (imageView6 != null) {
                imageView6.setImageResource(R.drawable.__res_0x7f082ace);
            }
            ImageView imageView7 = this.d;
            if (imageView7 == null) {
                return;
            }
            imageView7.setRotation(0.0f);
            return;
        }
        RotateAnimation rotateAnimation5 = this.e;
        if (rotateAnimation5 != null) {
            rotateAnimation5.cancel();
        }
        ImageView imageView8 = this.d;
        if (imageView8 != null) {
            imageView8.clearAnimation();
        }
        if (state2 == State.DOWN) {
            ImageView imageView9 = this.d;
            if (imageView9 == null || (viewPropertyAnimatorAnimate = imageView9.animate()) == null || (viewPropertyAnimatorRotationBy = viewPropertyAnimatorAnimate.rotationBy(180.0f)) == null || (duration = viewPropertyAnimatorRotationBy.setDuration(150L)) == null) {
                return;
            }
            duration.start();
            return;
        }
        ImageView imageView10 = this.d;
        if (imageView10 != null) {
            imageView10.setImageResource(R.drawable.__res_0x7f082ace);
        }
        ImageView imageView11 = this.d;
        if (imageView11 == null) {
            return;
        }
        imageView11.setRotation(180.0f);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public FoldableArrowVH(View v, Function0<Unit> function0, Function1<? super FoldableArrowVH, Unit> function1) {
        super(v);
        Intrinsics.checkNotNullParameter(v, "v");
        this.a = function0;
        this.b = function1;
        this.d = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(v, R.id.icon);
        View itemView = this.itemView;
        Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(itemView, new ACListenerS18S0200000_4(itemView, this, 208));
    }
}
