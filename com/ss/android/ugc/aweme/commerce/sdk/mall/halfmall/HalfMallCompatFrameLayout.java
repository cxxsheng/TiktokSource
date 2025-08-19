package com.ss.android.ugc.aweme.commerce.sdk.mall.halfmall;

import X.C0XNL;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.widget.FrameLayout;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class HalfMallCompatFrameLayout extends FrameLayout {
    public Function0<Unit> a;
    public boolean b;
    public float c;

    public final boolean getForbiddenDrag() {
        return this.b;
    }

    public final void setForbiddenDrag(boolean z) {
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com2.sd.ma.hal3.hal13", "com_ss_android_ugc_aweme_commerce_sdk_mall_halfmall_HalfMallCompatFrameLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent ev) {
        Function0<Unit> function0;
        Intrinsics.checkNotNullParameter(ev, "ev");
        if (ev.getAction() == 0) {
            this.c = ev.getY();
            if (!this.b && (function0 = this.a) != null) {
                function0.invoke();
            }
        }
        boolean zDispatchTouchEvent = false;
        if (ev.getAction() == 2) {
            float y = ev.getY() - this.c;
            this.c = ev.getY();
            if (y < 0.0f && this.b) {
                return false;
            }
        }
        if (ev.getAction() == 3 || ev.getAction() == 1) {
            this.c = 0.0f;
        }
        try {
            zDispatchTouchEvent = super.dispatchTouchEvent(ev);
            return zDispatchTouchEvent;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com2.sd.ma.hal3.hal13", "dis2toe", "java/lang/Exception", ProfileManager.VERSION);
            return zDispatchTouchEvent;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HalfMallCompatFrameLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }
}
