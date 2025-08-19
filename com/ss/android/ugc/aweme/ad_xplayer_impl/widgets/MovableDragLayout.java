package com.ss.android.ugc.aweme.ad_xplayer_impl.widgets;

import X.C0XNL;
import android.content.Context;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes23.dex */
public class MovableDragLayout extends FrameLayout {
    public final float a;
    public State b;
    public final float c;
    public float d;
    public float e;
    public int f;
    public int g;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class State {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ State[] $VALUES;
        public static final State DETECT;
        public static final State INIT;
        public static final State MOVE;

        public static EnumEntries<State> getEntries() {
            return $ENTRIES;
        }

        public static State[] values() {
            return (State[]) $VALUES.clone();
        }

        static {
            State state = new State("INIT", 0);
            INIT = state;
            State state2 = new State("DETECT", 1);
            DETECT = state2;
            State state3 = new State("MOVE", 2);
            MOVE = state3;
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

    @Override // android.view.View
    public void setTranslationX(float f) {
        super.setTranslationX(f);
        setPivotX(this.c - getX());
    }

    @Override // android.view.View
    public void setTranslationY(float f) {
        super.setTranslationY(f);
        setPivotY(this.c - getY());
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        boolean zOnInterceptTouchEvent;
        if (motionEvent == null) {
            zOnInterceptTouchEvent = super.onInterceptTouchEvent(motionEvent);
        } else {
            int actionMasked = motionEvent.getActionMasked();
            if (actionMasked != 0) {
                if (actionMasked == 2 && this.b == State.DETECT && Math.abs(motionEvent.getRawY() - this.e) > this.a) {
                    this.b = State.MOVE;
                    zOnInterceptTouchEvent = true;
                }
            } else {
                this.d = motionEvent.getRawY();
                this.e = motionEvent.getRawY();
                this.b = State.DETECT;
            }
            zOnInterceptTouchEvent = super.onInterceptTouchEvent(motionEvent);
        }
        Boolean boolValueOf = Boolean.valueOf(zOnInterceptTouchEvent);
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZIZ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ad_.wid.MovableDragLayout", "com_ss_android_ugc_aweme_ad_xplayer_impl_widgets_MovableDragLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onInterceptTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        boolean zOnTouchEvent;
        if (motionEvent == null) {
            zOnTouchEvent = super.onTouchEvent(motionEvent);
        } else {
            int actionMasked = motionEvent.getActionMasked();
            if (actionMasked != 1) {
                if (actionMasked != 2) {
                    if (actionMasked == 3) {
                        requestLayout();
                    }
                } else if (this.b == State.MOVE) {
                    float rawY = motionEvent.getRawY() - this.d;
                    Object parent = getParent();
                    Intrinsics.checkNotNull(parent, "null cannot be cast to non-null type android.view.View");
                    int i = this.f;
                    int height = ((View) parent).getHeight() - this.g;
                    float translationY = getTranslationY() + rawY;
                    float top = getTop() + translationY;
                    float height2 = getHeight() + top;
                    float f = i;
                    if (top < f) {
                        translationY -= top - f;
                    } else {
                        float f2 = height;
                        if (height2 > f2) {
                            translationY -= height2 - f2;
                        }
                    }
                    setTranslationY(translationY);
                    this.d = motionEvent.getRawY();
                    requestLayout();
                }
            } else {
                this.b = State.INIT;
                requestLayout();
            }
            zOnTouchEvent = true;
        }
        Boolean boolValueOf = Boolean.valueOf(zOnTouchEvent);
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    Intrinsics.checkNotNullExpressionValue(this, "This.get()");
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ad_.wid.MovableDragLayout", "com_ss_android_ugc_aweme_ad_xplayer_impl_widgets_MovableDragLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MovableDragLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = UIUtils.dip2Px(getContext(), 2.0f);
        this.b = State.INIT;
        DisplayMetrics displayMetrics = getContext().getResources().getDisplayMetrics();
        this.c = (displayMetrics.widthPixels > displayMetrics.heightPixels ? r0 : r1) / 2.0f;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MovableDragLayout(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = UIUtils.dip2Px(getContext(), 2.0f);
        this.b = State.INIT;
        DisplayMetrics displayMetrics = getContext().getResources().getDisplayMetrics();
        this.c = (displayMetrics.widthPixels > displayMetrics.heightPixels ? r0 : r1) / 2.0f;
    }
}
