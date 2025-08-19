package com.ss.android.ugc.aweme.ad.container.api.view;

import X.C04GD;
import X.C0XNL;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.commercialize.uikit.RoundedFrameLayout;
import defpackage.v2;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS832S0100000_1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public class QponAdvancedFrameLayout extends RoundedFrameLayout {
    public float b;
    public C04GD c;
    public final Lazy d;

    public final C04GD getOnScrollListener() {
        return this.c;
    }

    public final int getScaledTouchSlop() {
        return ((Number) this.d.getValue()).intValue();
    }

    public final void setOnScrollListener(C04GD c04gd) {
        this.c = c04gd;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public QponAdvancedFrameLayout(Context context) {
        super(context, null);
        Intrinsics.checkNotNullParameter(context, "context");
        this.d = LazyKt__LazyJVMKt.lazy(new ALambdaS832S0100000_1(this, 89));
    }

    @Override // com.ss.android.ugc.aweme.commercialize.uikit.RoundedFrameLayout, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ad.con.api.v.QponAdvancedFrameLayout", "com_ss_android_ugc_aweme_ad_container_api_view_QponAdvancedFrameLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        boolean zOnInterceptTouchEvent;
        C04GD c04gd;
        if (motionEvent == null) {
            zOnInterceptTouchEvent = super.onInterceptTouchEvent(motionEvent);
        } else {
            int action = motionEvent.getAction();
            if (action != 0) {
                if (action == 2) {
                    if (motionEvent.getY() - this.b >= getScaledTouchSlop()) {
                        C04GD c04gd2 = this.c;
                        if (c04gd2 != null) {
                            c04gd2.onScroll(1);
                        }
                    } else if (this.b - motionEvent.getY() >= getScaledTouchSlop() && (c04gd = this.c) != null) {
                        c04gd.onScroll(2);
                    }
                }
            } else {
                this.b = motionEvent.getY();
            }
            zOnInterceptTouchEvent = super.onInterceptTouchEvent(motionEvent);
        }
        Boolean boolValueOf = Boolean.valueOf(zOnInterceptTouchEvent);
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZIZ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ad.con.api.v.QponAdvancedFrameLayout", "com_ss_android_ugc_aweme_ad_container_api_view_QponAdvancedFrameLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onInterceptTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public QponAdvancedFrameLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        this.d = LazyKt__LazyJVMKt.lazy(new ALambdaS832S0100000_1(this, 89));
    }
}
