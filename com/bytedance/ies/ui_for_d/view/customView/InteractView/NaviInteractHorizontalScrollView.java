package com.bytedance.ies.ui_for_d.view.customView.InteractView;

import X.C0BIT;
import X.C0BIU;
import X.C0XNL;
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

/* loaded from: classes52.dex */
public final class NaviInteractHorizontalScrollView extends HorizontalScrollView implements View.OnTouchListener {
    public boolean a;
    public C0BIU b;
    public final C0BIT c;

    public final boolean getEnableScroll() {
        return this.a;
    }

    public final C0BIU getOnScrollListener() {
        return this.b;
    }

    public final void setEnableScroll(boolean z) {
        this.a = z;
    }

    public final void setOnScrollListener(C0BIU c0biu) {
        this.b = c0biu;
    }

    public final void setScrolling(boolean z) {
        C0BIU c0biu = this.b;
        if (c0biu != null) {
            c0biu.LIZ(z);
        }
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
                CatcherTrace.reportThrowable(e, "c.b.ie.ui_.v.cus13.int111.nav12", "com_bytedance_ies_ui_for_d_view_customView_InteractView_NaviInteractHorizontalScrollView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x001b  */
    @Override // android.widget.HorizontalScrollView, android.view.ViewGroup
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean onInterceptTouchEvent(android.view.MotionEvent r7) {
        /*
            r6 = this;
            java.lang.String r5 = "c.b.ie.ui_.v.cus13.int111.nav12"
            java.lang.String r4 = "1"
            boolean r0 = r6.a     // Catch: java.lang.IllegalArgumentException -> L10
            if (r0 == 0) goto L1b
            boolean r0 = super.onInterceptTouchEvent(r7)     // Catch: java.lang.IllegalArgumentException -> L10
            if (r0 == 0) goto L1b
            r0 = 1
            goto L1c
        L10:
            r2 = move-exception
            java.lang.String r1 = "java/lang/IllegalArgumentException"
            java.lang.String r0 = "com_bytedance_ies_ui_for_d_view_customView_InteractView_NaviInteractHorizontalScrollView__onInterceptTouchEvent$___twin___"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r2, r5, r0, r1, r4)
            boolean r0 = r6.a
            goto L1c
        L1b:
            r0 = 0
        L1c:
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
            if (r0 == 0) goto L41
            boolean r3 = r0.booleanValue()
            X.0XNM r0 = com.bytedance.android.replay.ReplayContext.LJFF     // Catch: java.lang.Exception -> L38
            boolean r0 = r0.LIZIZ     // Catch: java.lang.Exception -> L38
            if (r0 == 0) goto L40
            X.0XNL r0 = X.C0XNL.LIZLLL     // Catch: java.lang.Exception -> L38
            boolean r0 = r0.LIZIZ()     // Catch: java.lang.Exception -> L38
            if (r0 == 0) goto L40
            defpackage.v2.LIZIZ(r3, r7, r6)     // Catch: java.lang.Exception -> L38
            return r3
        L38:
            r2 = move-exception
            java.lang.String r1 = "com_bytedance_ies_ui_for_d_view_customView_InteractView_NaviInteractHorizontalScrollView_com_bytedance_android_replay_business_touch_TouchEventLancet_onInterceptTouchEvent"
            java.lang.String r0 = "java/lang/Exception"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r2, r5, r1, r0, r4)
        L40:
            return r3
        L41:
            java.lang.NullPointerException r1 = new java.lang.NullPointerException
            java.lang.String r0 = "null cannot be cast to non-null type kotlin.Boolean"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.ies.ui_for_d.view.customView.InteractView.NaviInteractHorizontalScrollView.onInterceptTouchEvent(android.view.MotionEvent):boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v2, types: [X.0BIT] */
    public NaviInteractHorizontalScrollView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(this, this);
        this.a = true;
        this.c = new Runnable() { // from class: X.0BIT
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
