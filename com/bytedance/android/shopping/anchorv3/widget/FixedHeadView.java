package com.bytedance.android.shopping.anchorv3.widget;

import X.C0XNL;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.plugin.PluginResourcesKt;
import com.bytedance.android.ec.core.widget.LoadMoreStatusView;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS838S0100000_7;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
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

    private final LoadMoreStatusView getStatusView() {
        return (LoadMoreStatusView) this.a.getValue();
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
                CatcherTrace.reportThrowable(e, "c.b.a.sh.anc.w.FixedHeadView", "com_bytedance_android_shopping_anchorv3_widget_FixedHeadView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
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
    public FixedHeadView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = LazyKt__LazyJVMKt.lazy(new ALambdaS838S0100000_7(this, 212));
        this.b = LazyKt__LazyJVMKt.lazy(new ALambdaS838S0100000_7(this, 211));
        PluginResourcesKt.inflate(context, R.layout.__res_0x7f0d0ca3, this, true);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this, new ViewGroup.LayoutParams(-1, -2));
    }
}
