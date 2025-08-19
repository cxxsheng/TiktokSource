package com.ss.android.ugc.aweme.bullet.views;

import X.C0XNL;
import X.C1898650zOm;
import X.InterfaceC1898660zOn;
import X.InterfaceC1898670zOo;
import android.content.Context;
import android.content.res.Configuration;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes32.dex */
public final class ScreenRotationSensorView extends View implements InterfaceC1898660zOn {
    public InterfaceC1898670zOo a;

    @Override // X.InterfaceC1898660zOn
    public void setSensor(InterfaceC1898670zOo sensor) {
        Intrinsics.checkNotNullParameter(sensor, "sensor");
        this.a = sensor;
    }

    @Override // android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        InterfaceC1898670zOo interfaceC1898670zOo = this.a;
        if (interfaceC1898670zOo != null) {
            ((C1898650zOm) interfaceC1898670zOo).LIZ.dismiss();
        }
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.bul.vie3.ScreenRotationSensorView", "com_ss_android_ugc_aweme_bullet_views_ScreenRotationSensorView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public ScreenRotationSensorView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }
}
