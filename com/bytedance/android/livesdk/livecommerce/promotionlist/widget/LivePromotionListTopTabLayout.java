package com.bytedance.android.livesdk.livecommerce.promotionlist.widget;

import X.C0XNL;
import X.C617070O2c;
import X.C622090OLk;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import com.bytedance.android.ec.common.api.jump.model.BaseParamsKt;
import com.bytedance.android.ec.core.opt.asynctask.AsyncTaskKt;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.android.ui.base.widget.tablayout.ECTabLayout;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class LivePromotionListTopTabLayout extends ECTabLayout implements ECTabLayout.BaseOnTabSelectedListener<ECTabLayout.Tab> {
    public C622090OLk a;

    @Override // com.bytedance.android.ui.base.widget.tablayout.ECTabLayout.BaseOnTabSelectedListener
    public final void onTabReselected(ECTabLayout.Tab tab) {
    }

    @Override // com.bytedance.android.ui.base.widget.tablayout.ECTabLayout.BaseOnTabSelectedListener
    public final void onTabSelected(ECTabLayout.Tab tab) {
        C617070O2c c617070O2c;
        View customView = null;
        if (tab != null) {
            customView = tab.getCustomView();
        }
        if ((customView instanceof C617070O2c) && (c617070O2c = (C617070O2c) customView) != null) {
            c617070O2c.E1(true);
        }
    }

    @Override // com.bytedance.android.ui.base.widget.tablayout.ECTabLayout.BaseOnTabSelectedListener
    public final void onTabUnselected(ECTabLayout.Tab tab) {
        C617070O2c c617070O2c;
        View customView = null;
        if (tab != null) {
            customView = tab.getCustomView();
        }
        if ((customView instanceof C617070O2c) && (c617070O2c = (C617070O2c) customView) != null) {
            c617070O2c.E1(false);
        }
    }

    @Override // com.bytedance.android.ui.base.widget.tablayout.ECTabLayout, android.widget.HorizontalScrollView, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.b.a.li.liv.pro23.w.LivePromotionListTopTabLayout", "com_bytedance_android_livesdk_livecommerce_promotionlist_widget_LivePromotionListTopTabLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LivePromotionListTopTabLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // com.bytedance.android.ui.base.widget.tablayout.ECTabLayout.BaseOnTabSelectedListener
    public final void onTabSelected(ECTabLayout.Tab tab, final boolean z) {
        C617070O2c c617070O2c;
        if (this.a != null) {
            AsyncTaskKt.asyncEventWithoutLibra("livesdk_list_switch_action", new Runnable() { // from class: X.0OI6
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    String str;
                    C622230OLy c622230OLy = new C622230OLy("livesdk_list_switch_action", BaseParamsKt.orEmpty(this.a.a));
                    c622230OLy.LIZJ("area_type", "list_head");
                    if (z) {
                        str = "click";
                    } else {
                        str = "slide";
                    }
                    c622230OLy.LIZJ("enter_type", str);
                    c622230OLy.LJII(null);
                }
            });
        }
        View customView = null;
        if (tab != null) {
            customView = tab.getCustomView();
        }
        if ((customView instanceof C617070O2c) && (c617070O2c = (C617070O2c) customView) != null) {
            c617070O2c.E1(true);
        }
    }

    @Override // com.bytedance.android.ui.base.widget.tablayout.ECTabLayout
    public final void setScrollPosition(int i, float f, boolean z, boolean z2) {
        super.setScrollPosition(i, Math.min((float) (f * 1.04d), 1.0f), z, z2);
    }
}
