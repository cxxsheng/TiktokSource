package com.ss.android.ugc.aweme.sticker.vote;

import X.C0XNL;
import X.InterfaceC1361505Ek;
import X.InterfaceC1667750tOM;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.widget.ProgressBar;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes23.dex */
public final class DispathTouchEventView extends ProgressBar {
    public InterfaceC1667750tOM a;
    public InterfaceC1361505Ek b;

    public final InterfaceC1361505Ek getClickListener() {
        return this.b;
    }

    public final InterfaceC1667750tOM getListener() {
        return this.a;
    }

    public final void setClickListener(InterfaceC1361505Ek interfaceC1361505Ek) {
        this.b = interfaceC1361505Ek;
    }

    public final void setListener(InterfaceC1667750tOM interfaceC1667750tOM) {
        this.a = interfaceC1667750tOM;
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.st.vot2.DispathTouchEventView", "com_ss_android_ugc_aweme_sticker_vote_DispathTouchEventView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DispathTouchEventView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
    }
}
