package com.ss.android.ugc.aweme.interaction.clonex.compose;

import X.C0XNL;
import X.C1783520wP5;
import X.InterfaceC1774560wAd;
import X.RunnableC1774550wAc;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.HorizontalScrollView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes30.dex */
public final class InteractHorizontalScrollView extends HorizontalScrollView implements View.OnTouchListener {
    public boolean a;
    public InterfaceC1774560wAd b;
    public final RunnableC1774550wAc c;

    public final boolean getEnableScroll() {
        return this.a;
    }

    public final InterfaceC1774560wAd getOnScrollListener() {
        return this.b;
    }

    public final void setEnableScroll(boolean z) {
        this.a = z;
    }

    public final void setOnScrollListener(InterfaceC1774560wAd interfaceC1774560wAd) {
        this.b = interfaceC1774560wAd;
    }

    public final void setScrolling(boolean z) {
        InterfaceC1774560wAd interfaceC1774560wAd = this.b;
        if (interfaceC1774560wAd != null) {
            interfaceC1774560wAd.LIZ(z);
        }
    }

    @Override // android.widget.HorizontalScrollView, android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        boolean z;
        if (this.a && super.onInterceptTouchEvent(motionEvent)) {
            z = true;
        } else {
            z = false;
        }
        Boolean boolValueOf = Boolean.valueOf(z);
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZIZ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.int1.clo4.com28.InteractHorizontalScrollView", "com_ss_android_ugc_aweme_interaction_clonex_compose_InteractHorizontalScrollView_com_bytedance_android_replay_business_touch_TouchEventLancet_onInterceptTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // android.widget.HorizontalScrollView, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.int1.clo4.com28.InteractHorizontalScrollView", "com_ss_android_ugc_aweme_interaction_clonex_compose_InteractHorizontalScrollView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v2, types: [X.0wAc] */
    public InteractHorizontalScrollView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(this, this);
        this.a = true;
        this.c = new Runnable() { // from class: X.0wAc
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.setScrolling(false);
            }
        };
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (!this.a) {
            return true;
        }
        int action = event.getAction();
        if (action != 0) {
            if (action == 1 || action == 3) {
                TimonTransmit.android_view_View_removeCallbacks(this, this.c);
                TimonTransmit.android_view_View_postOnAnimationDelayed(this, this.c, 50L);
            }
        } else {
            setScrolling(true);
            C1783520wP5.LIZ("InteractHorizontalScrollView ", "ACTION_DOWN");
        }
        return super.onTouchEvent(event);
    }

    @Override // android.view.View
    public final void onScrollChanged(int i, int i2, int i3, int i4) {
        super.onScrollChanged(i, i2, i3, i4);
        TimonTransmit.android_view_View_removeCallbacks(this, this.c);
        TimonTransmit.android_view_View_postOnAnimationDelayed(this, this.c, 50L);
    }
}
