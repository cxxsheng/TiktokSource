package com.ss.android.ugc.aweme.teen.homepage.ui;

import X.C0XNL;
import X.C2337808z7;
import X.InterfaceC2337908z8;
import android.content.Context;
import android.util.AttributeSet;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import android.widget.RelativeLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.teen.base.utils.UiExtKt;
import com.ss.android.ugc.aweme.teen.commonfeed.api.events.TeenLongPressEvent;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes45.dex */
public final class LongPressGuideLayout extends RelativeLayout implements GestureDetector.OnGestureListener {
    public GestureDetector a;
    public InterfaceC2337908z8 b;

    @Override // android.view.GestureDetector.OnGestureListener
    public final boolean onDown(MotionEvent e) {
        Intrinsics.checkNotNullParameter(e, "e");
        return true;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public final void onShowPress(MotionEvent e) {
        Intrinsics.checkNotNullParameter(e, "e");
    }

    public final GestureDetector getGestureDetector() {
        return this.a;
    }

    public final InterfaceC2337908z8 getPageListener() {
        return this.b;
    }

    public final void setPageListener(InterfaceC2337908z8 interfaceC2337908z8) {
        this.b = interfaceC2337908z8;
    }

    public final void setGestureDetector(GestureDetector gestureDetector) {
        Intrinsics.checkNotNullParameter(gestureDetector, "<set-?>");
        this.a = gestureDetector;
    }

    public final void setPageEnabledListener(InterfaceC2337908z8 listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.b = listener;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public final void onLongPress(MotionEvent e) {
        Intrinsics.checkNotNullParameter(e, "e");
        EventBusWrapper.post(new TeenLongPressEvent(""));
        UiExtKt.LJIJJ(this);
        setVisibility(8);
        InterfaceC2337908z8 interfaceC2337908z8 = this.b;
        if (interfaceC2337908z8 != null) {
            interfaceC2337908z8.LIZ();
        }
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public final boolean onSingleTapUp(MotionEvent e) {
        Intrinsics.checkNotNullParameter(e, "e");
        callOnClick();
        setVisibility(8);
        InterfaceC2337908z8 interfaceC2337908z8 = this.b;
        if (interfaceC2337908z8 != null) {
            interfaceC2337908z8.LIZ();
            return true;
        }
        return true;
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        Boolean boolValueOf = Boolean.valueOf(this.a.onTouchEvent(event));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, event, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.te.ho.ui.LongPressGuideLayout", "com_ss_android_ugc_aweme_teen_homepage_ui_LongPressGuideLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LongPressGuideLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "LongPressGuideLayout_<init>");
        this.a = new GestureDetector(context, this, transmitHandler);
    }

    @Override // android.view.View
    public final void onVisibilityChanged(View changedView, int i) {
        Intrinsics.checkNotNullParameter(changedView, "changedView");
        super.onVisibilityChanged(changedView, i);
        if (i == 8) {
            C2337808z7.LIZ.remove(-1);
        }
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public final boolean onFling(MotionEvent motionEvent, MotionEvent e2, float f, float f2) {
        Intrinsics.checkNotNullParameter(e2, "e2");
        setVisibility(8);
        InterfaceC2337908z8 interfaceC2337908z8 = this.b;
        if (interfaceC2337908z8 != null) {
            interfaceC2337908z8.LIZ();
            return true;
        }
        return true;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public final boolean onScroll(MotionEvent motionEvent, MotionEvent e2, float f, float f2) {
        Intrinsics.checkNotNullParameter(e2, "e2");
        setVisibility(8);
        InterfaceC2337908z8 interfaceC2337908z8 = this.b;
        if (interfaceC2337908z8 != null) {
            interfaceC2337908z8.LIZ();
            return true;
        }
        return true;
    }
}
