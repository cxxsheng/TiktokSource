package com.ss.android.ugc.aweme.commerce.sdk.assistant.list;

import X.C0XNL;
import android.content.Context;
import android.os.SystemClock;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.view.MotionEvent;
import androidx.recyclerview.widget.LinearSmoothScroller;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes42.dex */
public final class LLMRecyclerView extends RecyclerView {
    public static final /* synthetic */ int d = 0;
    public boolean a;
    public long b;
    public Runnable c;

    public LLMRecyclerView() {
        throw null;
    }

    public final boolean LJIJJLI() {
        if (this.a || SystemClock.elapsedRealtime() - this.b < 1000) {
            return false;
        }
        return true;
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.View, android.view.ViewParent
    public final void requestLayout() {
        super.requestLayout();
        if (!isLayoutRequested()) {
            TimonTransmit.android_view_View_post(this, new Runnable() { // from class: X.1Ace
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.a.requestLayout();
                }
            });
        }
    }

    public final void LJJ(final float f) {
        RecyclerView.Adapter adapter;
        int itemCount;
        final Context context = getContext();
        if (context == null || (adapter = getAdapter()) == null || !LJIJJLI() || (itemCount = adapter.getItemCount() - 1) < 0 || !canScrollVertically(1)) {
            return;
        }
        LinearSmoothScroller linearSmoothScroller = new LinearSmoothScroller(context) { // from class: X.0lQn
            @Override // androidx.recyclerview.widget.LinearSmoothScroller
            public final int getVerticalSnapPreference() {
                return 1;
            }

            @Override // androidx.recyclerview.widget.LinearSmoothScroller
            public final float calculateSpeedPerPixel(DisplayMetrics displayMetrics) {
                return super.calculateSpeedPerPixel(displayMetrics) * f;
            }
        };
        linearSmoothScroller.setTargetPosition(itemCount);
        RecyclerView.LayoutManager layoutManager = getLayoutManager();
        if (layoutManager != null) {
            layoutManager.startSmoothScroll(linearSmoothScroller);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent ev) {
        Intrinsics.checkNotNullParameter(ev, "ev");
        int action = ev.getAction();
        if (action != 0) {
            if (action == 1 || action == 3) {
                this.a = false;
                this.b = SystemClock.elapsedRealtime();
            }
        } else {
            this.a = true;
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com2.sd.ass1.lis.LLMRecyclerView", "com_ss_android_ugc_aweme_commerce_sdk_assistant_list_LLMRecyclerView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LLMRecyclerView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public final void LJJI(final float f, boolean z) {
        if (z) {
            this.b = 0L;
            Runnable runnable = this.c;
            if (runnable != null) {
                TimonTransmit.android_view_View_removeCallbacks(this, runnable);
                this.c = null;
            }
            Runnable runnable2 = new Runnable() { // from class: X.1Acc
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.a.LJJ(f);
                    this.a.c = null;
                }
            };
            this.c = runnable2;
            TimonTransmit.android_view_View_post(this, runnable2);
            return;
        }
        if (!LJIJJLI() || this.c != null) {
            return;
        }
        Runnable runnable3 = new Runnable() { // from class: X.1Acd
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.LJJ(f);
                this.a.c = null;
            }
        };
        this.c = runnable3;
        TimonTransmit.android_view_View_post(this, runnable3);
    }
}
