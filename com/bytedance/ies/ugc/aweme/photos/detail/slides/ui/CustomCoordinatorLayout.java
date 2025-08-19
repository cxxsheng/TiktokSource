package com.bytedance.ies.ugc.aweme.photos.detail.slides.ui;

import X.C0XNL;
import X.InterfaceC2296101EnN;
import android.content.Context;
import android.util.AttributeSet;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.ViewConfiguration;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.aweme.photos.detail.slides.ui.CustomCoordinatorLayout;
import com.bytedance.ies.ugc.aweme.photos.service.PhotosScaleService;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.SimpleOnGestureListenerProxy;
import defpackage.v2;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes46.dex */
public final class CustomCoordinatorLayout extends CoordinatorLayout {
    public InterfaceC2296101EnN a;
    public int b;
    public boolean c;
    public final GestureDetector d;
    public final GestureDetector e;
    public String f;
    public boolean g;

    public final void setGestureListener(InterfaceC2296101EnN listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.a = listener;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (motionEvent != null) {
            this.e.onTouchEvent(motionEvent);
        }
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.ie.u.aw.ph.de.sli.ui.cus36", "com_bytedance_ies_ugc_aweme_photos_detail_slides_ui_CustomCoordinatorLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent ev) {
        boolean z;
        Intrinsics.checkNotNullParameter(ev, "ev");
        boolean zOnTouchEvent = this.d.onTouchEvent(ev);
        if (this.b < 0) {
            this.b = ViewConfiguration.get(getContext()).getScaledTouchSlop();
        }
        int actionMasked = ev.getActionMasked();
        if (actionMasked != 0) {
            if (actionMasked != 1 && actionMasked != 3) {
                if (actionMasked == 5) {
                    InterfaceC2296101EnN interfaceC2296101EnN = this.a;
                    if (interfaceC2296101EnN != null) {
                        interfaceC2296101EnN.onPointerDown();
                    }
                    this.g = false;
                    this.c = false;
                }
            } else {
                InterfaceC2296101EnN interfaceC2296101EnN2 = this.a;
                if (interfaceC2296101EnN2 != null) {
                    interfaceC2296101EnN2.LJIJJ();
                }
            }
        } else {
            this.g = false;
            this.c = false;
        }
        boolean zLJIILIIL = PhotosScaleService.INSTANCE.LJIILIIL(1, this.f);
        if ((zOnTouchEvent || this.g) && this.c) {
            z = true;
        } else {
            z = false;
        }
        if (zLJIILIIL && z) {
            this.g = true;
            MotionEvent motionEventObtain = MotionEvent.obtain(ev);
            motionEventObtain.setAction(3);
            super.dispatchTouchEvent(motionEventObtain);
            return true;
        }
        try {
            return super.dispatchTouchEvent(ev);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ie.u.aw.ph.de.sli.ui.cus36", "dis2toe", "java/lang/Throwable", ProfileManager.VERSION);
            Object objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
            Result.m1869exceptionOrNullimpl(objCreateFailure);
            return false;
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public CustomCoordinatorLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CustomCoordinatorLayout(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.b = -1;
        this.d = new GestureDetector(context, new SimpleOnGestureListenerProxy() { // from class: X.1EnO
            @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
            public final boolean onSingleTapUp(MotionEvent e) {
                Intrinsics.checkNotNullParameter(e, "e");
                return false;
            }

            @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
            public final boolean onDown(MotionEvent e) {
                Intrinsics.checkNotNullParameter(e, "e");
                InterfaceC2296101EnN interfaceC2296101EnN = this.a.a;
                if (interfaceC2296101EnN != null) {
                    interfaceC2296101EnN.LJIJ();
                    return false;
                }
                return false;
            }

            @Override // com.ss.android.SimpleOnGestureListenerProxy, android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
            public final boolean onScroll(MotionEvent motionEvent, MotionEvent e2, float f, float f2) {
                Intrinsics.checkNotNullParameter(e2, "e2");
                InterfaceC2296101EnN interfaceC2296101EnN = this.a.a;
                if (interfaceC2296101EnN != null) {
                    interfaceC2296101EnN.LJIL(e2, f, f2);
                    return false;
                }
                return false;
            }

            @Override // com.ss.android.SimpleOnGestureListenerProxy, android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
            public final boolean onFling(MotionEvent motionEvent, MotionEvent e2, float f, float f2) {
                InterfaceC2296101EnN interfaceC2296101EnN;
                Intrinsics.checkNotNullParameter(e2, "e2");
                boolean zLJIJJLI = false;
                if (motionEvent == null) {
                    return false;
                }
                float y = e2.getY() - motionEvent.getY();
                float x = e2.getX() - motionEvent.getX();
                if (y > 150.0f && Math.abs(x) / y < 1.0f) {
                    CustomCoordinatorLayout customCoordinatorLayout = this.a;
                    InterfaceC2296101EnN interfaceC2296101EnN2 = customCoordinatorLayout.a;
                    if (interfaceC2296101EnN2 != null) {
                        zLJIJJLI = interfaceC2296101EnN2.LJIJJLI();
                    }
                    customCoordinatorLayout.c = zLJIJJLI;
                    return true;
                }
                if (Math.abs(y) > 150.0f && Math.abs(x) / Math.abs(y) < 1.0f && (interfaceC2296101EnN = this.a.a) != null) {
                    interfaceC2296101EnN.LJIJI("pull_up");
                }
                return false;
            }
        });
        this.e = new GestureDetector(context, new SimpleOnGestureListenerProxy() { // from class: X.1EnP
            @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
            public final boolean onDown(MotionEvent e) {
                Intrinsics.checkNotNullParameter(e, "e");
                return false;
            }

            @Override // com.ss.android.SimpleOnGestureListenerProxy, android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
            public final boolean onScroll(MotionEvent motionEvent, MotionEvent e2, float f, float f2) {
                Intrinsics.checkNotNullParameter(e2, "e2");
                return false;
            }

            @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
            public final boolean onSingleTapUp(MotionEvent e) {
                Intrinsics.checkNotNullParameter(e, "e");
                return false;
            }

            @Override // com.ss.android.SimpleOnGestureListenerProxy, android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
            public final boolean onFling(MotionEvent motionEvent, MotionEvent e2, float f, float f2) {
                Intrinsics.checkNotNullParameter(e2, "e2");
                if (motionEvent == null) {
                    return false;
                }
                float y = e2.getY() - motionEvent.getY();
                float x = e2.getX() - motionEvent.getX();
                if (x <= 150.0f || y <= (-this.a.b) || Math.abs(y) / x >= 1.0f) {
                    return false;
                }
                InterfaceC2296101EnN interfaceC2296101EnN = this.a.a;
                if (interfaceC2296101EnN != null) {
                    interfaceC2296101EnN.LJIJI("slide_right");
                    return true;
                }
                return true;
            }
        });
    }
}
