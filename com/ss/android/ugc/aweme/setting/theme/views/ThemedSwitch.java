package com.ss.android.ugc.aweme.setting.theme.views;

import X.C0XNL;
import X.InterfaceC511610JvA;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import androidx.appcompat.widget.SwitchCompat;
import androidx.core.content.ContextCompat;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes23.dex */
public final class ThemedSwitch extends SwitchCompat implements InterfaceC511610JvA {
    @Override // X.InterfaceC511610JvA
    public final void onThemeChanged(int i) {
        if (i == 1) {
            setThumbTintList(ContextCompat.getColorStateList(getContext(), R.color.__res_0x7f0607e9));
            setTrackTintList(ContextCompat.getColorStateList(getContext(), R.color.__res_0x7f0607eb));
        } else {
            setThumbTintList(ContextCompat.getColorStateList(getContext(), R.color.__res_0x7f0607ea));
            setTrackTintList(ContextCompat.getColorStateList(getContext(), R.color.__res_0x7f0607ed));
        }
    }

    @Override // androidx.appcompat.widget.SwitchCompat, android.widget.TextView, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.set.the.vie3.ThemedSwitch", "com_ss_android_ugc_aweme_setting_theme_views_ThemedSwitch_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ThemedSwitch(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
    }
}
