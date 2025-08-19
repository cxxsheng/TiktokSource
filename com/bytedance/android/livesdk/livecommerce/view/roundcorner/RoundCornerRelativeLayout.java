package com.bytedance.android.livesdk.livecommerce.view.roundcorner;

import X.C0XNL;
import X.C624270OTu;
import X.InterfaceC624280OTv;
import android.content.Context;
import android.graphics.Canvas;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.widget.RelativeLayout;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public class RoundCornerRelativeLayout extends RelativeLayout implements InterfaceC624280OTv {
    public final C624270OTu a;

    @Override // X.InterfaceC624280OTv
    public final void LJFF() {
        invalidate();
    }

    @Override // X.InterfaceC624280OTv
    public final void LIZLLL(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        super.draw(canvas);
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        C624270OTu c624270OTu = this.a;
        c624270OTu.getClass();
        c624270OTu.LIZ.LIZ(canvas);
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
                CatcherTrace.reportThrowable(e, "c.b.a.li.liv.v.roundcorner.RoundCornerRelativeLayout", "com_bytedance_android_livesdk_livecommerce_view_roundcorner_RoundCornerRelativeLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RoundCornerRelativeLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        C624270OTu c624270OTu = new C624270OTu(this);
        this.a = c624270OTu;
        c624270OTu.LIZ.LIZIZ(context, attributeSet, 0);
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        C624270OTu c624270OTu = this.a;
        c624270OTu.LIZ.LIZJ(getWidth(), getHeight());
    }
}
