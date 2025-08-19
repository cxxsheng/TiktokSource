package com.ss.android.ugc.aweme.message2.viewpager;

import X.C0XNL;
import X.InterfaceC836510Wkw;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.widget.RelativeLayout;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.message2.settings.IMViewPagerScrollingSettings;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public final class ViewPagerContainer extends RelativeLayout {
    public int a;
    public int b;
    public InterfaceC836510Wkw c;

    public final void setViewPagerTouchListener(InterfaceC836510Wkw listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.c = listener;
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.mes11.vie4.ViewPagerContainer", "com_ss_android_ugc_aweme_message2_viewpager_ViewPagerContainer_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent ev) {
        Intrinsics.checkNotNullParameter(ev, "ev");
        int action = ev.getAction();
        if (action == 0) {
            this.a = (int) ev.getX();
            this.b = (int) ev.getY();
        } else if (action == 2) {
            int x = (int) ev.getX();
            int y = (int) ev.getY();
            int iAbs = Math.abs(x - this.a);
            if (Math.abs(y - this.b) == 0 && iAbs > 0) {
                InterfaceC836510Wkw interfaceC836510Wkw = this.c;
                if (interfaceC836510Wkw != null) {
                    interfaceC836510Wkw.LIZJ();
                }
            } else if (iAbs != 0 && r0 / iAbs < Math.tan(Math.toRadians(((Number) IMViewPagerScrollingSettings.LIZ.getValue()).doubleValue()))) {
                InterfaceC836510Wkw interfaceC836510Wkw2 = this.c;
                if (interfaceC836510Wkw2 != null) {
                    interfaceC836510Wkw2.LIZJ();
                }
            } else {
                InterfaceC836510Wkw interfaceC836510Wkw3 = this.c;
                if (interfaceC836510Wkw3 != null) {
                    interfaceC836510Wkw3.LIZIZ();
                }
            }
        } else if (action == 1) {
            this.a = 0;
            this.b = 0;
            InterfaceC836510Wkw interfaceC836510Wkw4 = this.c;
            if (interfaceC836510Wkw4 != null) {
                interfaceC836510Wkw4.LIZ();
            }
        }
        return super.dispatchTouchEvent(ev);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ViewPagerContainer(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(attributeSet, "attributeSet");
    }
}
