package com.bytedance.android.livesdk.livecommerce.promotion.card.module;

import X.C0XNL;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.widget.FrameLayout;
import com.bytedance.android.ec.model.live.ligo.DynamicRegion;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.android.shopping.api.ligo.api.ILigoContext;
import com.bytedance.android.shopping.api.ligo.api.ILigoViewManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class ListItemBottomCarryNewView extends FrameLayout {
    public Lazy<? extends ILigoViewManager> a;
    public ILigoContext<?> b;
    public DynamicRegion c;

    public final void LIZ() {
        Lazy<? extends ILigoViewManager> lazy;
        ILigoViewManager value;
        Lazy<? extends ILigoViewManager> lazy2 = this.a;
        if (lazy2 != null && lazy2.isInitialized() && (lazy = this.a) != null && (value = lazy.getValue()) != null) {
            value.LIZ(this);
        }
        setVisibility(8);
    }

    public final void LIZIZ() {
        Lazy<? extends ILigoViewManager> lazy;
        ILigoViewManager value;
        Lazy<? extends ILigoViewManager> lazy2 = this.a;
        if (lazy2 != null && lazy2.isInitialized() && (lazy = this.a) != null && (value = lazy.getValue()) != null) {
            value.unload(this);
        }
        setVisibility(8);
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
                CatcherTrace.reportThrowable(e, "c.b.a.li.liv.pro17.car.mod.ListItemBottomCarryNewView", "com_bytedance_android_livesdk_livecommerce_promotion_card_module_ListItemBottomCarryNewView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ListItemBottomCarryNewView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }
}
