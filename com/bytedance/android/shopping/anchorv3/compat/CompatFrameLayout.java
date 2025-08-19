package com.bytedance.android.shopping.anchorv3.compat;

import X.C08KV;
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

/* loaded from: classes45.dex */
public final class CompatFrameLayout extends FrameLayout {
    public C08KV a;
    public Function0<Unit> b;
    public boolean c;
    public float d;

    public final boolean getForbiddenDrag() {
        return this.c;
    }

    public final C08KV getTouchInterceptor() {
        return this.a;
    }

    public final void setForbiddenDrag(boolean z) {
        this.c = z;
    }

    public final void setTouchInterceptor(C08KV c08kv) {
        this.a = c08kv;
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
                CatcherTrace.reportThrowable(e, "c.b.a.sh.anc.com10.com151", "com_bytedance_android_shopping_anchorv3_compat_CompatFrameLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent ev) {
        Integer numValueOf;
        Function0<Unit> function0;
        Intrinsics.checkNotNullParameter(ev, "ev");
        C08KV c08kv = this.a;
        if (c08kv != null) {
            numValueOf = Integer.valueOf(c08kv.LIZ(ev, this));
        } else {
            numValueOf = null;
        }
        boolean zDispatchTouchEvent = false;
        if (numValueOf != null && numValueOf.intValue() == 2) {
            try {
                zDispatchTouchEvent = super.dispatchTouchEvent(ev);
                return zDispatchTouchEvent;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.sh.anc.com10.com151", "dis2toe", "java/lang/Exception", ProfileManager.VERSION);
                return zDispatchTouchEvent;
            }
        }
        if (numValueOf != null && numValueOf.intValue() == 1) {
            return false;
        }
        if (ev.getAction() == 0) {
            this.d = ev.getY();
            if (!this.c && (function0 = this.b) != null) {
                function0.invoke();
            }
        }
        if (ev.getAction() == 2) {
            float y = ev.getY() - this.d;
            this.d = ev.getY();
            if (y < 0.0f && this.c) {
                return false;
            }
        }
        if (ev.getAction() == 3 || ev.getAction() == 1) {
            this.d = 0.0f;
        }
        try {
            zDispatchTouchEvent = super.dispatchTouchEvent(ev);
            return zDispatchTouchEvent;
        } catch (Exception e2) {
            CatcherTrace.reportThrowable(e2, "c.b.a.sh.anc.com10.com151", "dis2toe", "java/lang/Exception", ProfileManager.VERSION);
            return zDispatchTouchEvent;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CompatFrameLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }
}
