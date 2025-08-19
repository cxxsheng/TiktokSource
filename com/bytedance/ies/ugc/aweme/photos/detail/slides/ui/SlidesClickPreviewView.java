package com.bytedance.ies.ugc.aweme.photos.detail.slides.ui;

import X.C0XNL;
import X.InterfaceC1076330e0S;
import X.RunnableC1076300e0P;
import android.content.Context;
import android.os.Handler;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.ViewConfiguration;
import android.widget.FrameLayout;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class SlidesClickPreviewView extends FrameLayout {
    public final int a;
    public final int b;
    public float c;
    public boolean d;
    public InterfaceC1076330e0S e;
    public boolean f;
    public final RunnableC1076300e0P g;

    public final void setIsTouchable(boolean z) {
        this.f = z;
    }

    public final void setProgressBarGestureListener(InterfaceC1076330e0S listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.e = listener;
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
                CatcherTrace.reportThrowable(e, "c.b.ie.u.aw.ph.de.sli.ui.SlidesClickPreviewView", "com_bytedance_ies_ugc_aweme_photos_detail_slides_ui_SlidesClickPreviewView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent ev) {
        Intrinsics.checkNotNullParameter(ev, "ev");
        InterfaceC1076330e0S interfaceC1076330e0S = this.e;
        if (interfaceC1076330e0S != null && interfaceC1076330e0S.LJLI()) {
            int actionMasked = ev.getActionMasked();
            if (actionMasked != 0) {
                if (actionMasked != 1) {
                    if (actionMasked != 2) {
                        if (actionMasked != 3) {
                            if (!this.d && !super.dispatchTouchEvent(ev)) {
                                return false;
                            }
                            return true;
                        }
                    } else {
                        if (Math.abs(ev.getRawX() - this.c) > this.a) {
                            if (!this.f) {
                                return false;
                            }
                            InterfaceC1076330e0S interfaceC1076330e0S2 = this.e;
                            if (interfaceC1076330e0S2 != null) {
                                interfaceC1076330e0S2.onMove(ev);
                            }
                            this.d = true;
                        }
                        super.dispatchTouchEvent(ev);
                        return this.d;
                    }
                }
                if (this.d) {
                    InterfaceC1076330e0S interfaceC1076330e0S3 = this.e;
                    if (interfaceC1076330e0S3 != null) {
                        ev.getActionMasked();
                        interfaceC1076330e0S3.LJIILIIL(ev);
                    }
                    Handler handler = getHandler();
                    if (handler != null) {
                        QmiHandler.removeCallbacks2(handler, this.g);
                    }
                }
                if (!this.d && !super.dispatchTouchEvent(ev)) {
                    return false;
                }
                return true;
            }
            this.c = ev.getRawX();
            ev.getRawY();
            InterfaceC1076330e0S interfaceC1076330e0S4 = this.e;
            if (interfaceC1076330e0S4 != null) {
                interfaceC1076330e0S4.onDown(ev);
            }
            Handler handler2 = getHandler();
            if (handler2 != null) {
                handler2.postDelayed(this.g, this.b);
            }
            this.d = false;
            return super.dispatchTouchEvent(ev);
        }
        return super.dispatchTouchEvent(ev);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v6, types: [X.0e0P] */
    public SlidesClickPreviewView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = ViewConfiguration.get(context).getScaledTouchSlop();
        this.b = ViewConfiguration.getLongPressTimeout();
        this.f = true;
        this.g = new Runnable() { // from class: X.0e0P
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                InterfaceC1076330e0S interfaceC1076330e0S = this.a.e;
                if (interfaceC1076330e0S != null) {
                    interfaceC1076330e0S.onLongPress();
                }
                this.a.d = true;
            }
        };
    }
}
