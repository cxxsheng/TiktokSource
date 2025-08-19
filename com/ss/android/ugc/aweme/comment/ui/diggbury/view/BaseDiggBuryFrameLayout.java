package com.ss.android.ugc.aweme.comment.ui.diggbury.view;

import X.C0XNL;
import X.C1041280d5v;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.comment.constants.CommentColorMode;
import com.ss.android.ugc.aweme.comment.viewmodel.CommentColorViewModel;
import defpackage.v2;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public abstract class BaseDiggBuryFrameLayout extends FrameLayout {
    public View a;
    public CommentColorMode b;
    public boolean c;
    public boolean d;
    public boolean e;
    public State f;

    public abstract void LIZIZ(long j, boolean z, boolean z2);

    public View getIconView() {
        return null;
    }

    public abstract int getRootViewId();

    public final CommentColorMode getColorMode() {
        return this.b;
    }

    public final State getCurrState() {
        return this.f;
    }

    public final View getMRootView() {
        return this.a;
    }

    public final boolean getShouldShowDiggCountInFakeAction() {
        return this.e;
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* loaded from: classes13.dex */
    public static final class State {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ State[] $VALUES;
        public static final State Disabled;
        public static final State Enabled;

        public static EnumEntries<State> getEntries() {
            return $ENTRIES;
        }

        public static State[] values() {
            return (State[]) $VALUES.clone();
        }

        static {
            State state = new State("Enabled", 0);
            Enabled = state;
            State state2 = new State("Disabled", 1);
            Disabled = state2;
            State[] stateArr = {state, state2};
            $VALUES = stateArr;
            $ENTRIES = EnumEntriesKt.enumEntries(stateArr);
        }

        public static State valueOf(String str) {
            return (State) Enum.valueOf(State.class, str);
        }

        public State(String str, int i) {
        }
    }

    public void LIZ() {
        this.a = FrameLayout.inflate(getContext(), getRootViewId(), this);
        setClipChildren(false);
        setClipToPadding(false);
    }

    public final void setActive(boolean z) {
        this.d = z;
    }

    public final void setFakeAction(boolean z) {
        this.c = z;
    }

    public final void setMRootView(View view) {
        this.a = view;
    }

    public final void setShouldShowDiggCountInFakeAction(boolean z) {
        this.e = z;
    }

    public final void setColorMode(CommentColorMode commentColorMode) {
        Intrinsics.checkNotNullParameter(commentColorMode, "<set-?>");
        this.b = commentColorMode;
    }

    public final void setCurrState(State state) {
        Intrinsics.checkNotNullParameter(state, "<set-?>");
        this.f = state;
    }

    @Override // android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com4.ui.dig18.v.BaseDiggBuryFrameLayout", "com_ss_android_ugc_aweme_comment_ui_diggbury_view_BaseDiggBuryFrameLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public BaseDiggBuryFrameLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public final void LIZJ(long j, boolean z, boolean z2) {
        State state;
        if (z) {
            state = State.Enabled;
        } else {
            state = State.Disabled;
        }
        this.f = state;
        LIZIZ(j, z, z2);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BaseDiggBuryFrameLayout(Context context, AttributeSet attributeSet, int i) {
        FragmentActivity fragmentActivity;
        CommentColorMode commentColorModeYk1;
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        Context context2 = getContext();
        if (context2 instanceof FragmentActivity) {
            fragmentActivity = (FragmentActivity) context2;
        } else {
            fragmentActivity = null;
        }
        CommentColorViewModel commentColorViewModelLIZIZ = C1041280d5v.LIZIZ(fragmentActivity);
        this.b = (commentColorViewModelLIZIZ == null || (commentColorModeYk1 = commentColorViewModelLIZIZ.Yk1()) == null) ? CommentColorMode.MODE_LIGHT : commentColorModeYk1;
        this.f = State.Disabled;
        LIZ();
    }
}
