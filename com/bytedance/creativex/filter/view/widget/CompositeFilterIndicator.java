package com.bytedance.creativex.filter.view.widget;

import X.C0XNL;
import X.C1367860laf;
import X.C1367870lag;
import X.RunnableC1367880lah;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.widget.LinearLayout;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes24.dex */
public final class CompositeFilterIndicator extends LinearLayout {
    public final C1367870lag a;
    public final C1367870lag b;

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
                CatcherTrace.reportThrowable(e, "c.b.cre.fi.v.w.CompositeFilterIndicator", "com_bytedance_creativex_filter_view_widget_CompositeFilterIndicator_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CompositeFilterIndicator(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        C1367870lag c1367870lag = new C1367870lag(getContext());
        this.a = c1367870lag;
        C1367870lag c1367870lag2 = new C1367870lag(getContext());
        this.b = c1367870lag2;
        setOrientation(1);
        c1367870lag2.setTextSize(13.0f);
        addView(c1367870lag);
        addView(c1367870lag2);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CompositeFilterIndicator(Context context, AttributeSet attrs) {
        super(context, attrs);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(attrs, "attrs");
        C1367870lag c1367870lag = new C1367870lag(getContext());
        this.a = c1367870lag;
        C1367870lag c1367870lag2 = new C1367870lag(getContext());
        this.b = c1367870lag2;
        setOrientation(1);
        c1367870lag2.setTextSize(13.0f);
        addView(c1367870lag);
        addView(c1367870lag2);
    }

    public final void LIZ(C1367860laf pre, C1367860laf cur, boolean z) {
        Intrinsics.checkNotNullParameter(pre, "pre");
        Intrinsics.checkNotNullParameter(cur, "cur");
        C1367870lag c1367870lag = this.a;
        String str = pre.LIZ;
        String str2 = cur.LIZ;
        c1367870lag.getClass();
        RunnableC1367880lah runnableC1367880lah = new RunnableC1367880lah(c1367870lag, str, str2, z);
        if (c1367870lag.c != 0.0f) {
            runnableC1367880lah.run();
        } else {
            c1367870lag.d = runnableC1367880lah;
        }
        C1367870lag c1367870lag2 = this.b;
        String str3 = pre.LIZIZ;
        String str4 = cur.LIZIZ;
        c1367870lag2.getClass();
        RunnableC1367880lah runnableC1367880lah2 = new RunnableC1367880lah(c1367870lag2, str3, str4, z);
        if (c1367870lag2.c != 0.0f) {
            runnableC1367880lah2.run();
        } else {
            c1367870lag2.d = runnableC1367880lah2;
        }
        setVisibility(0);
    }
}
