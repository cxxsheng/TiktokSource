package com.ss.android.ugc.aweme.listen.v2.widget;

import X.C0BD3;
import X.C0XNL;
import android.content.Context;
import android.graphics.Typeface;
import android.util.AttributeSet;
import android.view.MotionEvent;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes52.dex */
public final class AudioModeSwitchV1 extends C0BD3 {
    @Override // X.C0BD3, android.widget.TextView, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.lis1.v2.w.AudioModeSwitchV1", "com_ss_android_ugc_aweme_listen_v2_widget_AudioModeSwitchV1_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // X.C0BD3
    public final void LIZ(boolean z, boolean z2) {
        String str;
        super.LIZ(z, z2);
        if (isChecked()) {
            str = "打开画面";
        } else {
            str = "关闭画面";
        }
        setText(str);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AudioModeSwitchV1(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        setBackgroundResource(R.drawable.__res_0x7f0842c6);
        setTextColor(-1);
        setTextSize(1, 13.0f);
        setTypeface(Typeface.create("PingFang SC", 0));
    }
}
