package com.bytedance.android.shopping.orderlist.common.widgets.state;

import X.C0XNL;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.plugin.PluginResourcesKt;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS832S0100000_1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class OrderCommonRefreshSloganView extends LinearLayout {
    public final Lazy a;
    public final Lazy b;
    public final String c;
    public boolean d;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public OrderCommonRefreshSloganView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 4);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    private final OrderCommonDoubleColorBallAnimationView getBallView() {
        return (OrderCommonDoubleColorBallAnimationView) this.a.getValue();
    }

    private final TextView getHintText() {
        return (TextView) this.b.getValue();
    }

    private final void setHintContent(String str) {
        if (Intrinsics.areEqual(this.c, str)) {
            return;
        }
        getHintText().setText(str);
    }

    public final void LIZ(String text) {
        Intrinsics.checkNotNullParameter(text, "text");
        if (!this.d) {
            this.d = true;
            getBallView().setVisibility(0);
            getBallView().LIZIZ();
        }
        setHintContent(text);
    }

    public final void LIZIZ(String text) {
        Intrinsics.checkNotNullParameter(text, "text");
        this.d = false;
        getBallView().setVisibility(8);
        getBallView().LIZJ();
        setHintContent(text);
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
                CatcherTrace.reportThrowable(e, "c.b.a.sh.ord1.com.wid.sta3.OrderCommonRefreshSloganView", "com_bytedance_android_shopping_orderlist_common_widgets_state_OrderCommonRefreshSloganView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public OrderCommonRefreshSloganView(Context context, AttributeSet attributeSet, int i) {
        attributeSet = (i & 2) != 0 ? null : attributeSet;
        Intrinsics.checkNotNullParameter(context, "context");
        super(context, attributeSet, 0);
        this.a = LazyKt__LazyJVMKt.lazy(new ALambdaS832S0100000_1(this, 39));
        this.b = LazyKt__LazyJVMKt.lazy(new ALambdaS832S0100000_1(this, 40));
        setGravity(17);
        setOrientation(0);
        PluginResourcesKt.inflate(context, R.layout.__res_0x7f0d2762, this, true);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this, new ViewGroup.LayoutParams(-1, -1));
        this.c = "";
    }
}
