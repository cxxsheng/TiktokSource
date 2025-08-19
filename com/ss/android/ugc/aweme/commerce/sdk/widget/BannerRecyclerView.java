package com.ss.android.ugc.aweme.commerce.sdk.widget;

import X.C0XNL;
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

/* loaded from: classes12.dex */
public class BannerRecyclerView extends RecyclerView {
    public final int a;
    public float b;
    public float c;
    public boolean d;

    public final void setNeedIntercept(boolean z) {
        this.d = z;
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com2.sd.w.BannerRecyclerView", "com_ss_android_ugc_aweme_commerce_sdk_widget_BannerRecyclerView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent e) {
        Intrinsics.checkNotNullParameter(e, "e");
        int actionMasked = e.getActionMasked();
        if (actionMasked != 0) {
            if (actionMasked == 2) {
                float fAbs = Math.abs(e.getX() - this.b);
                float fAbs2 = Math.abs(e.getY() - this.c);
                float f = this.a;
                if (fAbs >= f || fAbs2 >= f) {
                    double d = fAbs2;
                    if (Math.sqrt((d * d) + (fAbs * fAbs)) > fAbs * 2 && this.d) {
                        getParent().requestDisallowInterceptTouchEvent(false);
                        setNestedScrollingEnabled(true);
                    }
                }
            }
        } else {
            this.b = e.getX();
            this.c = e.getY();
            if (this.d) {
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
                CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.com2.sd.w.BannerRecyclerView", "com_ss_android_ugc_aweme_commerce_sdk_widget_BannerRecyclerView_com_bytedance_android_replay_business_touch_TouchEventLancet_onInterceptTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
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
        this.d = true;
    }
}
