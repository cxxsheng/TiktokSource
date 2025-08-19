package com.bytedance.android.shopping.widget.banner;

import X.C0XNL;
import X.InterfaceC1671106Zm;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.ViewConfiguration;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public class BannerRecyclerView extends RecyclerView {
    public final int a;
    public int b;
    public float c;
    public float d;
    public InterfaceC1671106Zm e;

    public final InterfaceC1671106Zm getScrollByDragListener() {
        return this.e;
    }

    public final void setInterceptAngle(int i) {
        this.b = i;
    }

    public final void setScrollByDragListener(InterfaceC1671106Zm interfaceC1671106Zm) {
        this.e = interfaceC1671106Zm;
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
                CatcherTrace.reportThrowable(e, "c.b.a.sh.w.ban.BannerRecyclerView", "com_bytedance_android_shopping_widget_banner_BannerRecyclerView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent e) {
        InterfaceC1671106Zm interfaceC1671106Zm;
        Intrinsics.checkNotNullParameter(e, "e");
        int actionMasked = e.getActionMasked();
        if (actionMasked != 0) {
            if (actionMasked == 2) {
                float fAbs = Math.abs(e.getX() - this.c);
                float fAbs2 = Math.abs(e.getY() - this.d);
                float f = this.a;
                if ((fAbs >= f || fAbs2 >= f) && fAbs2 / fAbs > Math.tan((this.b * 3.141592653589793d) / 180) && this.b > 0) {
                    getParent().requestDisallowInterceptTouchEvent(false);
                    setNestedScrollingEnabled(true);
                }
                if (fAbs >= this.a && fAbs > fAbs2 && (interfaceC1671106Zm = this.e) != null) {
                    interfaceC1671106Zm.LIZ();
                }
            }
        } else {
            this.c = e.getX();
            this.d = e.getY();
            if (this.b > 0) {
                getParent().requestDisallowInterceptTouchEvent(true);
                setNestedScrollingEnabled(false);
            }
        }
        Boolean boolValueOf = Boolean.valueOf(super.onInterceptTouchEvent(e));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZIZ(zBooleanValue, e, this);
                    return zBooleanValue;
                }
            } catch (Exception e2) {
                CatcherTrace.reportThrowable(e2, "c.b.a.sh.w.ban.BannerRecyclerView", "com_bytedance_android_shopping_widget_banner_BannerRecyclerView_com_bytedance_android_replay_business_touch_TouchEventLancet_onInterceptTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public BannerRecyclerView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BannerRecyclerView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = ViewConfiguration.get(context).getScaledTouchSlop();
    }
}
