package com.ss.android.ugc.aweme.feed.long_press_panel.ui.framework;

import X.C0XNL;
import X.C1090820eNp;
import X.InterfaceC1090800eNn;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.os.Bundle;
import android.os.Parcelable;
import android.view.MotionEvent;
import android.view.animation.Interpolator;
import androidx.interpolator.view.animation.FastOutSlowInInterpolator;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.feed.long_press_panel.model.LongPressPanelParams;
import com.ss.android.ugc.aweme.feed.long_press_panel.ui.framework.LongPressPanelExpandableCommonItemView;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import defpackage.v2;
import kotlin.Unit;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import t.TimonTransmit;

/* loaded from: classes18.dex */
public final class LongPressPanelExpandableCommonItemView extends LongPressPanelCommonItemView {
    public static final /* synthetic */ int A = 0;
    public InterfaceC1090800eNn r;
    public Interpolator s;

    /* renamed from: t, reason: collision with root package name */
    public long f9909t;
    public float u;
    public State v;
    public ValueAnimator w;
    public Function1<? super Boolean, Unit> x;
    public long y;
    public final int z;

    public final long getAnimDuration() {
        return this.f9909t;
    }

    public final Interpolator getAnimInterpolator() {
        return this.s;
    }

    public final InterfaceC1090800eNn getOnExpansionUpdateListener() {
        return this.r;
    }

    public final State getState() {
        return this.v;
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class State {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ State[] $VALUES;
        public static final State COLLAPSED;
        public static final State COLLAPSING;
        public static final State EXPANDED;
        public static final State EXPANDING;

        public static EnumEntries<State> getEntries() {
            return $ENTRIES;
        }

        public static State[] values() {
            return (State[]) $VALUES.clone();
        }

        static {
            State state = new State("COLLAPSED", 0);
            COLLAPSED = state;
            State state2 = new State("COLLAPSING", 1);
            COLLAPSING = state2;
            State state3 = new State("EXPANDED", 2);
            EXPANDED = state3;
            State state4 = new State("EXPANDING", 3);
            EXPANDING = state4;
            State[] stateArr = {state, state2, state3, state4};
            $VALUES = stateArr;
            $ENTRIES = EnumEntriesKt.enumEntries(stateArr);
        }

        public static State valueOf(String str) {
            return (State) Enum.valueOf(State.class, str);
        }

        public State(String str, int i) {
        }
    }

    @Override // android.view.View
    public final Parcelable onSaveInstanceState() {
        Parcelable parcelableOnSaveInstanceState = super.onSaveInstanceState();
        Bundle bundle = new Bundle();
        bundle.putParcelable("super_state", parcelableOnSaveInstanceState);
        bundle.putFloat("expansion", this.u);
        return bundle;
    }

    public final void setAnimDuration(long j) {
        this.f9909t = j;
    }

    public final void setOnExpansionUpdateListener(InterfaceC1090800eNn interfaceC1090800eNn) {
        this.r = interfaceC1090800eNn;
    }

    public final void setAnimInterpolator(Interpolator interpolator) {
        Intrinsics.checkNotNullParameter(interpolator, "<set-?>");
        this.s = interpolator;
    }

    public final void setExpandListener(Function1<? super Boolean, Unit> listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.x = listener;
    }

    public final void g2(boolean z) {
        State state = this.v;
        if (state != State.COLLAPSED && state != State.COLLAPSING) {
            q2(0.0f, z);
        }
    }

    @Override // android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        ValueAnimator valueAnimator = this.w;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
    }

    public final void h2(boolean z) {
        State state = this.v;
        if (state != State.EXPANDED && state != State.EXPANDING) {
            q2(1.0f, z);
        }
    }

    @Override // android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        Bundle bundle;
        if ((parcelable instanceof Bundle) && (bundle = (Bundle) parcelable) != null) {
            this.u = bundle.getFloat("expansion");
            super.onRestoreInstanceState(bundle.getParcelable("super_state"));
        } else {
            super.onRestoreInstanceState(parcelable);
        }
    }

    public final void setState(State state) {
        Intrinsics.checkNotNullParameter(state, "state");
        int i = C1090820eNp.LIZ[state.ordinal()];
        if (i != 1) {
            if (i == 2) {
                this.u = 1.0f;
                return;
            }
            return;
        }
        this.u = 0.0f;
    }

    @Override // com.ss.android.ugc.aweme.feed.long_press_panel.ui.framework.LongPressPanelCommonItemView, androidx.constraintlayout.widget.ConstraintLayout, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.lon1.ui.fra1.LongPressPanelExpandableCommonItemView", "com_ss_android_ugc_aweme_feed_long_press_panel_ui_framework_LongPressPanelExpandableCommonItemView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void setExpansionInternal(float f) {
        State state;
        float f2 = f - this.u;
        if (f == 0.0f) {
            Function1<? super Boolean, Unit> function1 = this.x;
            if (function1 != null) {
                function1.invoke(Boolean.FALSE);
            }
            state = State.COLLAPSED;
        } else if (f == 1.0f) {
            Function1<? super Boolean, Unit> function12 = this.x;
            if (function12 != null) {
                function12.invoke(Boolean.TRUE);
            }
            state = State.EXPANDED;
        } else if (f2 > 0.0f) {
            state = State.EXPANDING;
        } else {
            state = State.COLLAPSING;
        }
        this.v = state;
        this.u = f;
        requestLayout();
        InterfaceC1090800eNn interfaceC1090800eNn = this.r;
        if (interfaceC1090800eNn != null) {
            float f3 = this.u;
            State state2 = this.v;
            if (state2 != State.COLLAPSED) {
                State state3 = State.EXPANDED;
            }
            interfaceC1090800eNn.LIZ(f3, state2);
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.long_press_panel.ui.framework.LongPressPanelCommonItemView, androidx.constraintlayout.widget.ConstraintLayout, android.view.View
    public final void onMeasure(int i, int i2) throws Resources.NotFoundException, NumberFormatException {
        super.onMeasure(i, i2);
        int measuredHeight = getMeasuredHeight();
        setMeasuredDimension(getMeasuredWidth(), measuredHeight - (measuredHeight - MathKt__MathJVMKt.roundToInt(measuredHeight * this.u)));
    }

    public final void q2(final float f, boolean z) {
        ValueAnimator valueAnimator = this.w;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.w = null;
        }
        if (!z) {
            setExpansionInternal(f);
            return;
        }
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(this.u, f);
        valueAnimatorOfFloat.setDuration(this.f9909t);
        valueAnimatorOfFloat.setInterpolator(this.s);
        valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.ss.android.ugc.aweme.feed.long_press_panel.ui.framework.LongPressPanelExpandableCommonItemView$setExpansion$1$1

            /* renamed from: com.ss.android.ugc.aweme.feed.long_press_panel.ui.framework.LongPressPanelExpandableCommonItemView$setExpansion$1$1$1, reason: invalid class name */
            public /* synthetic */ class AnonymousClass1 extends FunctionReferenceImpl implements Function1<Float, Unit> {
                public AnonymousClass1(Object obj) {
                    super(1, obj, LongPressPanelExpandableCommonItemView.class, "setExpansionInternal", "setExpansionInternal(F)V", 0);
                }

                public final void invoke(float f) {
                    ((LongPressPanelExpandableCommonItemView) this.receiver).setExpansionInternal(f);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(Float f) {
                    invoke(f.floatValue());
                    return Unit.INSTANCE;
                }
            }

            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator va) {
                Intrinsics.checkNotNullParameter(va, "va");
                LongPressPanelExpandableCommonItemView longPressPanelExpandableCommonItemView = this.a;
                Object animatedValue = va.getAnimatedValue();
                Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
                float fFloatValue = ((Float) animatedValue).floatValue();
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.a);
                longPressPanelExpandableCommonItemView.getClass();
                long jCurrentTimeMillis = System.currentTimeMillis();
                long j = jCurrentTimeMillis - longPressPanelExpandableCommonItemView.y;
                longPressPanelExpandableCommonItemView.y = jCurrentTimeMillis;
                if (j >= longPressPanelExpandableCommonItemView.z) {
                    anonymousClass1.invoke(Float.valueOf(fFloatValue));
                }
            }
        });
        TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfFloat, new AnimatorListenerAdapter(f) { // from class: X.0eNo
            public DelegateAnimatorListener _d_p;
            public final float a;
            public boolean b;

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationCancel(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                super.onAnimationCancel(animation);
                this.b = true;
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                super.onAnimationEnd(animation);
                if (!this.b) {
                    float f2 = this.a;
                    LongPressPanelExpandableCommonItemView longPressPanelExpandableCommonItemView = this.c;
                    if (f2 != longPressPanelExpandableCommonItemView.u) {
                        longPressPanelExpandableCommonItemView.setExpansionInternal(f2);
                    }
                }
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationStart(Animator animation) {
                LongPressPanelExpandableCommonItemView.State state;
                Intrinsics.checkNotNullParameter(animation, "animation");
                super.onAnimationStart(animation);
                LongPressPanelExpandableCommonItemView longPressPanelExpandableCommonItemView = this.c;
                if (this.a == 0.0f) {
                    state = LongPressPanelExpandableCommonItemView.State.COLLAPSING;
                } else {
                    state = LongPressPanelExpandableCommonItemView.State.EXPANDING;
                }
                longPressPanelExpandableCommonItemView.v = state;
            }

            {
                this.a = f;
            }
        });
        valueAnimatorOfFloat.start();
        this.w = valueAnimatorOfFloat;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LongPressPanelExpandableCommonItemView(Context context, boolean z, LongPressPanelParams.Companion.StyleMode styleMode) {
        super(context, null, z, styleMode);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(styleMode, "styleMode");
        this.s = new FastOutSlowInInterpolator();
        this.f9909t = 500L;
        this.v = State.COLLAPSED;
        this.z = 16;
    }
}
