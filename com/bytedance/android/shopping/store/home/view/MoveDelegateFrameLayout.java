package com.bytedance.android.shopping.store.home.view;

import X.C0XNL;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public final class MoveDelegateFrameLayout extends FrameLayout {
    public View a;
    public Pair<Float, Float> b;
    public float c;
    public float d;
    public boolean e;

    public final View getDelegateView() {
        return this.a;
    }

    public final Pair<Float, Float> getOffsetLocation() {
        return this.b;
    }

    public final void setDelegateView(View view) {
        this.a = view;
    }

    public final void setOffsetLocation(Pair<Float, Float> pair) {
        this.b = pair;
    }

    public final void LIZ(MotionEvent motionEvent) {
        float fFloatValue;
        Pair<Float, Float> pair = this.b;
        float fFloatValue2 = 0.0f;
        if (pair != null) {
            fFloatValue = pair.getFirst().floatValue();
        } else {
            fFloatValue = 0.0f;
        }
        Pair<Float, Float> pair2 = this.b;
        if (pair2 != null) {
            fFloatValue2 = pair2.getSecond().floatValue();
        }
        motionEvent.offsetLocation(fFloatValue, fFloatValue2);
    }

    @Override // android.view.View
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
                CatcherTrace.reportThrowable(e, "c.b.a.sh.sto.hom.v.MoveDelegateFrameLayout", "com_bytedance_android_shopping_store_home_view_MoveDelegateFrameLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent ev) {
        Intrinsics.checkNotNullParameter(ev, "ev");
        if (this.a != null) {
            if (ev.getAction() == 2) {
                if (this.c == ev.getX() && this.d == ev.getY()) {
                    return true;
                }
                LIZ(ev);
                View view = this.a;
                if (view != null) {
                    view.dispatchTouchEvent(ev);
                }
                this.e = true;
                return true;
            }
            if (ev.getAction() == 0) {
                this.c = ev.getX();
                this.d = ev.getY();
                this.e = false;
            } else if (ev.getAction() == 1 && this.e) {
                LIZ(ev);
                View view2 = this.a;
                if (view2 != null) {
                    view2.dispatchTouchEvent(ev);
                }
                ev.setAction(3);
            }
        }
        return super.dispatchTouchEvent(ev);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MoveDelegateFrameLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }
}
