package com.ss.android.ugc.aweme.skylight;

import X.C0XNL;
import X.InterfaceC2183711ARq;
import android.content.Context;
import android.util.AttributeSet;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewParent;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.skylight.HomeSkylightMaskView;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes42.dex */
public final class HomeSkylightMaskView extends View {
    public boolean a;
    public float b;
    public float c;
    public float d;
    public float e;
    public boolean f;
    public boolean g;
    public boolean h;

    public final void setFakeCanScrollHorizontally(boolean z) {
        this.h = z;
    }

    @Override // android.view.View
    public final boolean canScrollHorizontally(int i) {
        if (this.h && this.f && this.g) {
            return true;
        }
        return false;
    }

    public final void setOnSkyLightGestureListener(final InterfaceC2183711ARq listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        final GestureDetector gestureDetector = new GestureDetector(getContext(), new GestureDetector.OnGestureListener() { // from class: X.1ARp
            @Override // android.view.GestureDetector.OnGestureListener
            public final boolean onFling(MotionEvent motionEvent, MotionEvent e2, float f, float f2) {
                Intrinsics.checkNotNullParameter(e2, "e2");
                return false;
            }

            @Override // android.view.GestureDetector.OnGestureListener
            public final void onShowPress(MotionEvent e) {
                Intrinsics.checkNotNullParameter(e, "e");
            }

            @Override // android.view.GestureDetector.OnGestureListener
            public final void onLongPress(MotionEvent e) {
                Intrinsics.checkNotNullParameter(e, "e");
                listener.LJIIIIZZ();
            }

            @Override // android.view.GestureDetector.OnGestureListener
            public final boolean onSingleTapUp(MotionEvent e) {
                Intrinsics.checkNotNullParameter(e, "e");
                return listener.LIZ();
            }

            @Override // android.view.GestureDetector.OnGestureListener
            public final boolean onDown(MotionEvent e) {
                Intrinsics.checkNotNullParameter(e, "e");
                HomeSkylightMaskView homeSkylightMaskView = this.a;
                e.getX();
                homeSkylightMaskView.getClass();
                HomeSkylightMaskView homeSkylightMaskView2 = this.a;
                e.getY();
                homeSkylightMaskView2.getClass();
                this.a.b = e.getRawX();
                this.a.c = e.getRawY();
                this.a.d = e.getRawX();
                this.a.e = e.getRawY();
                this.a.a = false;
                return listener.LJII();
            }

            @Override // android.view.GestureDetector.OnGestureListener
            public final boolean onScroll(MotionEvent motionEvent, MotionEvent e2, float f, float f2) {
                Intrinsics.checkNotNullParameter(e2, "e2");
                if (motionEvent == null) {
                    return false;
                }
                this.a.a = true;
                boolean zLIZLLL = listener.LIZLLL(e2.getRawX() - this.a.d, e2.getRawY() - this.a.e);
                this.a.d = e2.getRawX();
                this.a.e = e2.getRawY();
                return zLIZLLL;
            }
        });
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(this, new View.OnTouchListener() { // from class: X.1ARo
            /* JADX WARN: Removed duplicated region for block: B:18:0x0029  */
            /* JADX WARN: Removed duplicated region for block: B:24:0x004f  */
            @Override // android.view.View.OnTouchListener
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final boolean onTouch(android.view.View r5, android.view.MotionEvent r6) {
                /*
                    r4 = this;
                    r2 = 1
                    if (r6 == 0) goto L20
                    int r0 = r6.getAction()
                    if (r0 != 0) goto L29
                    com.ss.android.ugc.aweme.skylight.HomeSkylightMaskView r1 = r4.a
                    boolean r0 = r1.h
                    if (r0 == 0) goto L27
                    boolean r0 = r1.f
                    if (r0 == 0) goto L27
                    boolean r0 = r1.g
                    if (r0 == 0) goto L27
                    android.view.ViewParent r0 = r1.getParent()
                    if (r0 == 0) goto L20
                    r0.requestDisallowInterceptTouchEvent(r2)
                L20:
                    android.view.GestureDetector r0 = r3
                    boolean r0 = r0.onTouchEvent(r6)
                    return r0
                L27:
                    if (r6 == 0) goto L20
                L29:
                    int r0 = r6.getAction()
                    if (r0 != r2) goto L4f
                    com.ss.android.ugc.aweme.skylight.HomeSkylightMaskView r0 = r4.a
                    boolean r0 = r0.a
                    if (r0 == 0) goto L4d
                    X.1ARq r3 = r2
                    float r2 = r6.getRawX()
                    com.ss.android.ugc.aweme.skylight.HomeSkylightMaskView r0 = r4.a
                    float r0 = r0.b
                    float r2 = r2 - r0
                    float r1 = r6.getRawY()
                    com.ss.android.ugc.aweme.skylight.HomeSkylightMaskView r0 = r4.a
                    float r0 = r0.c
                    float r1 = r1 - r0
                    r3.LJIIIZ(r2, r1)
                    goto L20
                L4d:
                    if (r6 == 0) goto L20
                L4f:
                    int r1 = r6.getAction()
                    r0 = 3
                    if (r1 != r0) goto L20
                    X.1ARq r0 = r2
                    r0.onCancelEvent()
                    goto L20
                */
                throw new UnsupportedOperationException("Method not decompiled: X.ViewOnTouchListenerC2183691ARo.onTouch(android.view.View, android.view.MotionEvent):boolean");
            }
        });
        this.f = true;
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        boolean zOnTouchEvent;
        ViewParent parent;
        if (!this.h) {
            zOnTouchEvent = super.onTouchEvent(motionEvent);
        } else {
            if (motionEvent != null && motionEvent.getAction() == 0 && this.h && this.f && this.g && (parent = getParent()) != null) {
                parent.requestDisallowInterceptTouchEvent(true);
            }
            zOnTouchEvent = true;
        }
        Boolean boolValueOf = Boolean.valueOf(zOnTouchEvent);
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sky.HomeSkylightMaskView", "com_ss_android_ugc_aweme_skylight_HomeSkylightMaskView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HomeSkylightMaskView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }
}
