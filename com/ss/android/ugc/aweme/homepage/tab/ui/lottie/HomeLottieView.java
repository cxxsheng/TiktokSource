package com.ss.android.ugc.aweme.homepage.tab.ui.lottie;

import X.C0XNL;
import X.C1BXN;
import X.C2307681FEl;
import X.InterfaceC2211051BYu;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.widget.FrameLayout;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes42.dex */
public final class HomeLottieView extends FrameLayout {
    public final InterfaceC2211051BYu a;

    public int getRightPadding() {
        return this.a.LJIJJLI();
    }

    public void setAnimation(C2307681FEl params) {
        Intrinsics.checkNotNullParameter(params, "params");
        this.a.LJIL(params);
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ho.tab.ui.lot.hom64", "com_ss_android_ugc_aweme_homepage_tab_ui_lottie_HomeLottieView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HomeLottieView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        InterfaceC2211051BYu interfaceC2211051BYuC8 = C1BXN.LIZIZ.c8(context, this);
        this.a = interfaceC2211051BYuC8;
        interfaceC2211051BYuC8.initView();
    }
}
