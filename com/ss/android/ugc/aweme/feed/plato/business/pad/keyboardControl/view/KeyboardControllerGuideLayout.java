package com.ss.android.ugc.aweme.feed.plato.business.pad.keyboardControl.view;

import X.C0XNL;
import X.InterfaceC1965107g6;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.widget.FrameLayout;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes45.dex */
public final class KeyboardControllerGuideLayout extends FrameLayout {
    public InterfaceC1965107g6 a;
    public float b;
    public float c;

    public final InterfaceC1965107g6 getViewPager() {
        return this.a;
    }

    public final void setViewPager(InterfaceC1965107g6 interfaceC1965107g6) {
        this.a = interfaceC1965107g6;
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        InterfaceC1965107g6 interfaceC1965107g6;
        InterfaceC1965107g6 interfaceC1965107g62;
        InterfaceC1965107g6 interfaceC1965107g63;
        InterfaceC1965107g6 interfaceC1965107g64;
        if (motionEvent != null) {
            int action = motionEvent.getAction();
            if (action != 0) {
                if (action != 1) {
                    if (action != 2) {
                        if (action == 3 && (interfaceC1965107g63 = this.a) != null && interfaceC1965107g63.LIZJ() && (interfaceC1965107g64 = this.a) != null) {
                            interfaceC1965107g64.LJ();
                        }
                    } else {
                        float y = motionEvent.getY() - this.c;
                        this.c = motionEvent.getY();
                        if (y != 0.0f || this.b != 0.0f) {
                            InterfaceC1965107g6 interfaceC1965107g65 = this.a;
                            if (interfaceC1965107g65 != null && !interfaceC1965107g65.LIZJ() && (interfaceC1965107g62 = this.a) != null) {
                                interfaceC1965107g62.LIZLLL();
                            }
                            InterfaceC1965107g6 interfaceC1965107g66 = this.a;
                            if (interfaceC1965107g66 != null) {
                                interfaceC1965107g66.LIZIZ(y);
                            }
                            this.b += y;
                        }
                    }
                } else {
                    InterfaceC1965107g6 interfaceC1965107g67 = this.a;
                    if (interfaceC1965107g67 != null && interfaceC1965107g67.LIZJ() && (interfaceC1965107g6 = this.a) != null) {
                        interfaceC1965107g6.LJ();
                    }
                    this.b = 0.0f;
                    setVisibility(8);
                }
            } else {
                this.c = motionEvent.getY();
                InterfaceC1965107g6 interfaceC1965107g68 = this.a;
                if (interfaceC1965107g68 != null) {
                    interfaceC1965107g68.LIZLLL();
                }
            }
        }
        if (Boolean.TRUE != null) {
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    Intrinsics.checkNotNullExpressionValue(this, "This.get()");
                    v2.LIZJ(true, motionEvent, this);
                    return true;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.pla1.bu.pad1.key.v.KeyboardControllerGuideLayout", "com_ss_android_ugc_aweme_feed_plato_business_pad_keyboardControl_view_KeyboardControllerGuideLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return true;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public KeyboardControllerGuideLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }
}
