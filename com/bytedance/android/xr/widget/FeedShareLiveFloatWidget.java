package com.bytedance.android.xr.widget;

import X.C0XNL;
import X.InterfaceC1823720xRv;
import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.android.xr.business.floatwindow.MovedFrameLayout;
import com.bytedance.android.xr.widget.FeedShareLiveFloatWidget;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.tools.utils.UIUtils;
import defpackage.v2;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public final class FeedShareLiveFloatWidget extends MovedFrameLayout {
    public int p;
    public int q;
    public float r;
    public boolean s;

    @Override // android.view.View
    public void setVisibility(int i) {
        boolean z;
        if (i == 0) {
            z = true;
        } else {
            z = false;
        }
        this.s = z;
        super.setVisibility(i);
    }

    public final void LJ(boolean z) {
        if (z && this.s) {
            setVisibility(0);
        } else {
            super.setVisibility(8);
        }
    }

    @Override // com.bytedance.android.xr.business.floatwindow.MovedFrameLayout, com.bytedance.android.xr.business.floatwindow.RoundKornerFrameLayout, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.b.a.x.w.FeedShareLiveFloatWidget", "com_bytedance_android_xr_widget_FeedShareLiveFloatWidget_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FeedShareLiveFloatWidget(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        LayoutInflater.from(getContext()).inflate(R.layout.__res_0x7f0d453b, this);
        setOnMoveGestureListener(new InterfaceC1823720xRv() { // from class: X.0x9Y
            @Override // X.InterfaceC1823720xRv
            public final void LIZ(boolean z) {
            }

            @Override // X.InterfaceC1823720xRv
            public final void LIZJ() {
            }

            @Override // X.InterfaceC1823720xRv
            public final void LIZLLL(float f) {
            }

            @Override // X.InterfaceC1823720xRv
            public final void LJFF(Function0<Unit> function0) {
            }

            @Override // X.InterfaceC1823720xRv
            public final void LJ(Float f) {
                FeedShareLiveFloatWidget feedShareLiveFloatWidget = this.LIZ;
                feedShareLiveFloatWidget.p = 0;
                feedShareLiveFloatWidget.q = 0;
                feedShareLiveFloatWidget.getClass();
                this.LIZ.r = 0.0f;
            }

            @Override // X.InterfaceC1823720xRv
            public final void LJI(int i, int i2) {
                FeedShareLiveFloatWidget feedShareLiveFloatWidget = this.LIZ;
                feedShareLiveFloatWidget.p = i;
                feedShareLiveFloatWidget.q = i2;
                this.getTranslationX();
                feedShareLiveFloatWidget.getClass();
                this.LIZ.r = this.getTranslationY();
            }

            @Override // X.InterfaceC1823720xRv
            public final void LIZIZ(int i, int i2) {
                FeedShareLiveFloatWidget feedShareLiveFloatWidget = this.LIZ;
                if (feedShareLiveFloatWidget.q == 0 && feedShareLiveFloatWidget.p == 0) {
                    LJI(i, i2);
                    return;
                }
                float f = (i2 - r1) + feedShareLiveFloatWidget.r;
                float f2 = i2;
                if (f2 >= UIUtils.dip2Px(40.0f) && f2 <= UIUtils.getScreenHeight(this.LIZ.getContext()) - UIUtils.dip2Px(50.0f)) {
                    this.setTranslationY(f);
                }
            }
        });
        this.s = getVisibility() == 0;
    }
}
