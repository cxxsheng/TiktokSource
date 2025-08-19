package com.ss.android.ugc.aweme.commerce.sdk.eckolvideo.widget;

import X.C0XNL;
import X.C618600O7z;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.commerce.sdk.widget.ECLoadMoreStatusView;
import defpackage.v2;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS832S0100000_1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class FixedHeadView extends ConstraintLayout {
    public final Lazy a;
    public final Lazy b;
    public int c;

    public final int getAnimState() {
        return this.c;
    }

    private final TextView getStatusText() {
        return (TextView) this.b.getValue();
    }

    private final ECLoadMoreStatusView getStatusView() {
        return (ECLoadMoreStatusView) this.a.getValue();
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com2.sd.eck.w.FixedHeadView", "com_ss_android_ugc_aweme_commerce_sdk_eckolvideo_widget_FixedHeadView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void setRefreshStatus(int i) {
        if (i != 0) {
            if (i != 1 && i != 2) {
                if (i == 3 || i == 4) {
                    getStatusView().showECLoading();
                    getStatusText().setVisibility(4);
                }
            } else {
                getStatusView().setECStatus(-1);
                getStatusText().setVisibility(0);
            }
        } else {
            getStatusView().setECStatus(-1);
            getStatusText().setVisibility(4);
        }
        this.c = i;
    }

    public final void E1(int i, int i2) {
        getStatusView().getLayoutParams().height = i2;
        getStatusView().getLayoutParams().width = i;
    }

    public final void D1(int i, int i2) {
        ViewGroup.LayoutParams layoutParams = getStatusView().getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
        ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin = i2;
        ViewGroup.LayoutParams layoutParams2 = getStatusView().getLayoutParams();
        Intrinsics.checkNotNull(layoutParams2, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
        ((ViewGroup.MarginLayoutParams) layoutParams2).topMargin = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FixedHeadView(Context context, AttributeSet attributeSet, int i) throws Exception {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = LazyKt__LazyJVMKt.lazy(new ALambdaS832S0100000_1(this, 133));
        this.b = LazyKt__LazyJVMKt.lazy(new ALambdaS832S0100000_1(this, 132));
        C618600O7z.LIZ(context, R.layout.__res_0x7f0d07a2, this, true);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this, new ViewGroup.LayoutParams(-1, -2));
    }
}
