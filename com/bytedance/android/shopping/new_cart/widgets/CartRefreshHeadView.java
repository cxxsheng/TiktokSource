package com.bytedance.android.shopping.new_cart.widgets;

import X.C0XNL;
import X.C357840Dtj;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.widget.FrameLayout;
import com.bytedance.android.ec.core.plugin.PluginResourcesKt;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.android.ui.ec.widget.loading.ECPullRefreshView;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS835S0100000_4;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes45.dex */
public final class CartRefreshHeadView extends FrameLayout {
    public static final int c = C357840Dtj.LIZIZ(32);
    public final Lazy a;
    public boolean b;

    public final int getAnimState() {
        return 0;
    }

    public final boolean getLoading() {
        return this.b;
    }

    private final ECPullRefreshView getSlogan() {
        Object value = this.a.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (ECPullRefreshView) value;
    }

    public final void LIZ() {
        if (this.b) {
            return;
        }
        this.b = true;
        getSlogan().setRefreshState(ECPullRefreshView.RefreshState.REFRESHING);
    }

    public final void LIZIZ() {
        if (!this.b) {
            return;
        }
        this.b = false;
        getSlogan().setRefreshState(ECPullRefreshView.RefreshState.PULL);
    }

    public final void setLoading(boolean z) {
        this.b = z;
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
                CatcherTrace.reportThrowable(e, "c.b.a.sh.new7.wid.CartRefreshHeadView", "com_bytedance_android_shopping_new_cart_widgets_CartRefreshHeadView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CartRefreshHeadView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = LazyKt__LazyJVMKt.lazy(new ALambdaS835S0100000_4(this, 51));
        PluginResourcesKt.inflate(context, R.layout.__res_0x7f0d0ced, this, true);
        LIZIZ();
        this.b = false;
        getSlogan().setRefreshState(ECPullRefreshView.RefreshState.PULL);
    }
}
