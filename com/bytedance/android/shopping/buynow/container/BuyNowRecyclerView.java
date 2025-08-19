package com.bytedance.android.shopping.buynow.container;

import X.C0XNL;
import X.C344830DXa;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.android.ec.core.abtest.ECSettingKeys;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class BuyNowRecyclerView extends RecyclerView {
    public float a;
    public boolean b;
    public final C344830DXa c;

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent ev) {
        boolean z;
        Intrinsics.checkNotNullParameter(ev, "ev");
        if (ev.getAction() == 1) {
            z = true;
        } else {
            z = false;
        }
        if (!z && ev.getAction() != 3) {
            if (ev.getAction() == 0) {
                this.a = 0.0f;
                this.b = true;
            }
        } else {
            this.b = false;
        }
        float f = this.a;
        if (f != 0.0f) {
            ev.offsetLocation(0.0f, f);
        }
        return super.dispatchTouchEvent(ev);
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.b.a.sh.buy.con.BuyNowRecyclerView", "com_bytedance_android_shopping_buynow_container_BuyNowRecyclerView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent e) {
        boolean zOnInterceptTouchEvent;
        Boolean boolLIZIZ;
        Intrinsics.checkNotNullParameter(e, "e");
        C344830DXa c344830DXa = this.c;
        if (c344830DXa != null && (boolLIZIZ = c344830DXa.LIZIZ(e)) != null) {
            zOnInterceptTouchEvent = boolLIZIZ.booleanValue();
        } else {
            zOnInterceptTouchEvent = super.onInterceptTouchEvent(e);
        }
        Boolean boolValueOf = Boolean.valueOf(zOnInterceptTouchEvent);
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZIZ(zBooleanValue, e, this);
                    return zBooleanValue;
                }
            } catch (Exception e2) {
                CatcherTrace.reportThrowable(e2, "c.b.a.sh.buy.con.BuyNowRecyclerView", "com_bytedance_android_shopping_buynow_container_BuyNowRecyclerView_com_bytedance_android_replay_business_touch_TouchEventLancet_onInterceptTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BuyNowRecyclerView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        if (ECSettingKeys.getECOM_SKU_BUY_SCROLL_CONFLICT_OPT()) {
            this.c = new C344830DXa(this);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        if (this.b && i4 != i2) {
            this.a = i4 - i2;
        }
    }
}
