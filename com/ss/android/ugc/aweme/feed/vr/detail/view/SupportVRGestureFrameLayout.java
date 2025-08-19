package com.ss.android.ugc.aweme.feed.vr.detail.view;

import X.C0XNL;
import X.C2340308zW;
import X.InterfaceC2340408zX;
import X.InterfaceC2340508zY;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.ViewConfiguration;
import android.widget.FrameLayout;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScopeKt;

/* loaded from: classes45.dex */
public final class SupportVRGestureFrameLayout extends FrameLayout {
    public final int a;
    public float b;
    public float c;
    public VRDetailClickState d;
    public InterfaceC2340508zY e;
    public InterfaceC2340408zX f;

    public final int getTouchSlop() {
        return this.a;
    }

    public final void LIZ() {
        if (this.d == VRDetailClickState.WAITING_DOUBLE_CHECK) {
            setClickState(VRDetailClickState.PERFORM_SINGLE_CLICK);
        }
    }

    public final void setEventListener(InterfaceC2340508zY l) {
        Intrinsics.checkNotNullParameter(l, "l");
        this.e = l;
    }

    public final void setTouchDispatcher(InterfaceC2340408zX d) {
        Intrinsics.checkNotNullParameter(d, "d");
        this.f = d;
    }

    private final void setClickState(VRDetailClickState vRDetailClickState) {
        InterfaceC2340508zY interfaceC2340508zY;
        int i = C2340308zW.LIZ[vRDetailClickState.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i == 3 && (interfaceC2340508zY = this.e) != null) {
                    interfaceC2340508zY.LIZ();
                }
            } else {
                InterfaceC2340508zY interfaceC2340508zY2 = this.e;
                if (interfaceC2340508zY2 != null) {
                    interfaceC2340508zY2.LIZLLL();
                }
            }
        } else {
            BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.MainScope(), null, null, new SupportVRGestureFrameLayout$clickState$1(this, null), 3, null);
        }
        this.d = vRDetailClickState;
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (Boolean.TRUE != null) {
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    Intrinsics.checkNotNullExpressionValue(this, "This.get()");
                    v2.LIZIZ(true, motionEvent, this);
                    return true;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.vr.de.v.SupportVRGestureFrameLayout", "com_ss_android_ugc_aweme_feed_vr_detail_view_SupportVRGestureFrameLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onInterceptTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return true;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Integer numValueOf;
        VRDetailClickState vRDetailClickState;
        VRDetailClickState vRDetailClickState2;
        VRDetailClickState vRDetailClickState3;
        InterfaceC2340408zX interfaceC2340408zX = this.f;
        if (interfaceC2340408zX != null) {
            interfaceC2340408zX.LIZ(motionEvent);
        }
        if (motionEvent != null) {
            numValueOf = Integer.valueOf(motionEvent.getActionMasked());
        } else {
            numValueOf = null;
        }
        if (numValueOf != null) {
            if (numValueOf.intValue() == 1) {
                int i = C2340308zW.LIZ[this.d.ordinal()];
                if (i != 2) {
                    if (i != 4) {
                        vRDetailClickState3 = this.d;
                    } else {
                        vRDetailClickState3 = VRDetailClickState.WAITING_DOUBLE_CHECK;
                    }
                } else {
                    vRDetailClickState3 = VRDetailClickState.INITIAL;
                }
                setClickState(vRDetailClickState3);
            } else if (numValueOf.intValue() == 0) {
                this.b = motionEvent.getX();
                this.c = motionEvent.getY();
                int i2 = C2340308zW.LIZ[this.d.ordinal()];
                if (i2 != 1) {
                    if (i2 != 5) {
                        vRDetailClickState2 = this.d;
                    } else {
                        vRDetailClickState2 = VRDetailClickState.FIRST_DOWN;
                    }
                } else {
                    vRDetailClickState2 = VRDetailClickState.PERFORM_DOUBLE_CLICK;
                }
                setClickState(vRDetailClickState2);
            } else if (numValueOf.intValue() == 2 && (Math.abs(motionEvent.getX() - this.b) >= this.a || Math.abs(motionEvent.getY() - this.c) >= this.a)) {
                if (C2340308zW.LIZ[this.d.ordinal()] == 4) {
                    vRDetailClickState = VRDetailClickState.INITIAL;
                } else {
                    vRDetailClickState = this.d;
                }
                setClickState(vRDetailClickState);
            }
        }
        if (Boolean.TRUE != null) {
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(true, motionEvent, this);
                    return true;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.vr.de.v.SupportVRGestureFrameLayout", "com_ss_android_ugc_aweme_feed_vr_detail_view_SupportVRGestureFrameLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return true;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SupportVRGestureFrameLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = ViewConfiguration.get(getContext()).getScaledTouchSlop();
        this.d = VRDetailClickState.INITIAL;
    }
}
