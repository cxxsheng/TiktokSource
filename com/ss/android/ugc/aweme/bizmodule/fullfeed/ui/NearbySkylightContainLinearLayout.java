package com.ss.android.ugc.aweme.bizmodule.fullfeed.ui;

import X.C0XNL;
import X.C981540bXZ;
import X.InterfaceC999890c1A;
import android.content.Context;
import android.util.AttributeSet;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.ViewConfiguration;
import android.widget.LinearLayout;
import bytekn.foundation.logger.Log;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.SimpleOnGestureListenerProxy;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public final class NearbySkylightContainLinearLayout extends LinearLayout {
    public final int a;
    public InterfaceC999890c1A b;
    public C981540bXZ c;
    public final GestureDetector d;

    public final void setGestureCallback(InterfaceC999890c1A interfaceC999890c1A) {
        this.b = interfaceC999890c1A;
    }

    public final void setBackFromSecondPageRecognition(C981540bXZ recongnition) {
        Intrinsics.checkNotNullParameter(recongnition, "recongnition");
        this.c = recongnition;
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.bi.fu.ui.NearbySkylightContainLinearLayout", "com_ss_android_ugc_aweme_bizmodule_fullfeed_ui_NearbySkylightContainLinearLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        C981540bXZ c981540bXZ;
        if (motionEvent != null) {
            GestureDetector gestureDetector = this.d;
            if (gestureDetector != null) {
                gestureDetector.onTouchEvent(motionEvent);
            }
            if (motionEvent != null && motionEvent.getAction() == 1 && (c981540bXZ = this.c) != null) {
                Log.INSTANCE.d("NearbyFullRecognition", "click");
                c981540bXZ.LIZ = true;
            }
        }
        Boolean boolValueOf = Boolean.valueOf(super.onInterceptTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZIZ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.bi.fu.ui.NearbySkylightContainLinearLayout", "com_ss_android_ugc_aweme_bizmodule_fullfeed_ui_NearbySkylightContainLinearLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onInterceptTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NearbySkylightContainLinearLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.d = new GestureDetector(context, new SimpleOnGestureListenerProxy() { // from class: X.0c0b
            @Override // com.ss.android.SimpleOnGestureListenerProxy, android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
            public final boolean onFling(MotionEvent motionEvent, MotionEvent e2, float f, float f2) {
                Intrinsics.checkNotNullParameter(e2, "e2");
                if (motionEvent != null) {
                    float x = motionEvent.getX() - e2.getX();
                    float y = motionEvent.getY() - e2.getY();
                    if (y > this.a.a && Math.abs(y) > Math.abs(x)) {
                        com.bytedance.android.ug.Log.d("Diamond", "on Fling Up");
                        InterfaceC999890c1A interfaceC999890c1A = this.a.b;
                        if (interfaceC999890c1A != null) {
                            interfaceC999890c1A.LIZ();
                        }
                    }
                }
                return super.onFling(motionEvent, e2, f, f2);
            }
        });
        this.a = ViewConfiguration.get(context).getScaledTouchSlop();
    }
}
