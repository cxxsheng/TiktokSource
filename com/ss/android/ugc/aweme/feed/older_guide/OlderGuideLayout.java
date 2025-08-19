package com.ss.android.ugc.aweme.feed.older_guide;

import X.C0XNL;
import X.InterfaceC1965107g6;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.widget.RelativeLayout;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes45.dex */
public final class OlderGuideLayout extends RelativeLayout {
    public InterfaceC1965107g6 a;
    public boolean b;
    public float c;
    public boolean d;

    public final boolean getHasScrolled() {
        return this.d;
    }

    public final boolean getPointInClickArea() {
        return this.b;
    }

    public final InterfaceC1965107g6 getViewPager() {
        return this.a;
    }

    public final void setHasScrolled$common_feed_release(boolean z) {
        this.d = z;
    }

    public final void setPointInClickArea(boolean z) {
        this.b = z;
    }

    public final void setViewPager(InterfaceC1965107g6 interfaceC1965107g6) {
        this.a = interfaceC1965107g6;
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        boolean z = false;
        if (!this.b) {
            InterfaceC1965107g6 interfaceC1965107g6 = this.a;
            if (motionEvent != null && interfaceC1965107g6 != null) {
                int action = motionEvent.getAction();
                if (action != 0) {
                    if (action != 1) {
                        if (action != 2) {
                            if (action == 3 && interfaceC1965107g6.LIZJ()) {
                                interfaceC1965107g6.LJ();
                            }
                        } else {
                            float y = motionEvent.getY() - this.c;
                            this.c = motionEvent.getY();
                            if (y != 0.0f) {
                                if (!interfaceC1965107g6.LIZJ()) {
                                    interfaceC1965107g6.LIZLLL();
                                }
                                interfaceC1965107g6.LIZIZ(y);
                                this.d = true;
                            }
                        }
                    } else if (interfaceC1965107g6.LIZJ()) {
                        interfaceC1965107g6.LJ();
                    }
                } else {
                    this.c = motionEvent.getY();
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.old11.OlderGuideLayout", "com_ss_android_ugc_aweme_feed_older_guide_OlderGuideLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OlderGuideLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }
}
