package com.ss.ugc.android.editor.track.widget;

import X.C0XNL;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class MoveViewGroup extends View {
    public float a;
    public Function2<? super Float, ? super Float, Unit> b;
    public Function1<? super Float, Unit> c;
    public Function1<? super Float, Unit> d;
    public boolean e;
    public float f;
    public float g;

    public final Function1<Float, Unit> getOnMoveDownListener() {
        return this.d;
    }

    public final Function2<Float, Float, Unit> getOnMoveListener() {
        return this.b;
    }

    public final Function1<Float, Unit> getOnMoveUpListener() {
        return this.c;
    }

    public final void setOnMoveDownListener(Function1<? super Float, Unit> function1) {
        this.d = function1;
    }

    public final void setOnMoveListener(Function2<? super Float, ? super Float, Unit> function2) {
        this.b = function2;
    }

    public final void setOnMoveUpListener(Function1<? super Float, Unit> function1) {
        this.c = function1;
    }

    public final void setTouchAble(boolean z) {
        this.e = z;
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        boolean z;
        Integer numValueOf;
        if (!this.e) {
            z = false;
        } else {
            if (motionEvent != null && (numValueOf = Integer.valueOf(motionEvent.getAction())) != null) {
                if (numValueOf.intValue() == 0) {
                    this.f = motionEvent.getRawX();
                    this.a = motionEvent.getX();
                    this.g = motionEvent.getRawX();
                    Function1<? super Float, Unit> function1 = this.d;
                    if (function1 != null) {
                        function1.invoke(Float.valueOf(this.a));
                    }
                } else if (numValueOf.intValue() == 2) {
                    Function2<? super Float, ? super Float, Unit> function2 = this.b;
                    if (function2 != null) {
                        function2.invoke(Float.valueOf(motionEvent.getRawX() - this.g), Float.valueOf(motionEvent.getRawX()));
                    }
                    this.g = motionEvent.getRawX();
                } else if (numValueOf.intValue() == 1) {
                    float rawX = motionEvent.getRawX();
                    Function1<? super Float, Unit> function12 = this.c;
                    if (function12 != null) {
                        function12.invoke(Float.valueOf(rawX - this.f));
                    }
                }
            }
            z = true;
        }
        Boolean boolValueOf = Boolean.valueOf(z);
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.u.a.ed.tr.w.MoveViewGroup", "com_ss_ugc_android_editor_track_widget_MoveViewGroup_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MoveViewGroup(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.e = true;
    }
}
