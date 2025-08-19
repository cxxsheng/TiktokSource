package com.ss.android.ugc.aweme.common.widget;

import X.C04AW;
import X.C0XNL;
import android.content.Context;
import android.os.Parcel;
import android.os.Parcelable;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.common.widget.AbstractLoadingLayout;
import defpackage.v2;

/* loaded from: classes12.dex */
public class AbstractLoadingLayout extends FrameLayout {
    public View a;
    public View b;
    public View c;
    public View d;
    public int e;

    public View LIZ(Context context) {
        return null;
    }

    public View LIZIZ(Context context) {
        return null;
    }

    public View LIZJ(Context context) {
        return null;
    }

    public void LIZLLL(int i) {
    }

    public final void setListener(C04AW c04aw) {
    }

    @Override // android.view.View
    public final Parcelable onSaveInstanceState() {
        SavedState savedState = new SavedState(super.onSaveInstanceState());
        savedState.a = this.e;
        return savedState;
    }

    /* loaded from: classes46.dex */
    public static class SavedState extends View.BaseSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new Parcelable.Creator<SavedState>() { // from class: X.1ED2
            @Override // android.os.Parcelable.Creator
            public final AbstractLoadingLayout.SavedState[] newArray(int i) {
                return new AbstractLoadingLayout.SavedState[i];
            }

            @Override // android.os.Parcelable.Creator
            public final AbstractLoadingLayout.SavedState createFromParcel(Parcel parcel) {
                return new AbstractLoadingLayout.SavedState(parcel);
            }
        };
        public int a;

        public SavedState(Parcelable parcelable) {
            super(parcelable);
        }

        public SavedState(Parcel parcel) {
            super(parcel);
            this.a = parcel.readInt();
        }

        @Override // android.view.View.BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i) {
            super.writeToParcel(parcel, i);
            parcel.writeInt(this.a);
        }
    }

    @Override // android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof SavedState)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        SavedState savedState = (SavedState) parcelable;
        setState(savedState.a);
        super.onRestoreInstanceState(savedState.getSuperState());
    }

    public final void setState(int i) {
        if (i != 0 && i != 1 && i != 3 && i != 2) {
            throw new IllegalArgumentException("state must be one of STATE_OK, STATE_LOADING, STATE_EMPTY and STATE_ERROR.");
        }
        if (this.e != i) {
            this.e = i;
            LIZLLL(i);
        }
    }

    public AbstractLoadingLayout(Context context) {
        super(context, null, 0);
        this.b = LIZJ(context);
        this.c = LIZ(context);
        this.d = LIZIZ(context);
        View view = this.b;
        if (view != null) {
            addView(view);
        }
        View view2 = this.c;
        if (view2 != null) {
            addView(view2);
        }
        View view3 = this.d;
        if (view3 != null) {
            addView(view3);
        }
        setState(0);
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com.w.AbstractLoadingLayout", "com_ss_android_ugc_aweme_common_widget_AbstractLoadingLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // android.view.ViewGroup
    public final void addView(View view, int i, ViewGroup.LayoutParams layoutParams) {
        if (view != this.b && view != this.c && view != this.d) {
            if (getChildCount() <= 4) {
                super.addView(view, i, layoutParams);
                this.a = view;
                return;
            }
            throw new IllegalArgumentException("LoadingLayout can only contain one direct custom child.");
        }
        super.addView(view, i, layoutParams);
    }
}
