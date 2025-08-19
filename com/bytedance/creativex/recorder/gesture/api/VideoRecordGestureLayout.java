package com.bytedance.creativex.recorder.gesture.api;

import X.C0XNL;
import X.C1FYK;
import X.C1FYM;
import X.C1FYP;
import X.C1FYS;
import X.C1FYZ;
import X.InterfaceC707620RiX;
import android.content.Context;
import android.os.Looper;
import android.os.SystemClock;
import android.util.AttributeSet;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.ScaleGestureDetector;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.FrameLayout;
import androidx.core.view.GestureDetectorCompat;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.timon.scenecontext.SceneContextTracker;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import defpackage.v2;
import java.lang.reflect.Field;

/* loaded from: classes47.dex */
public class VideoRecordGestureLayout extends FrameLayout implements GestureDetector.OnGestureListener, GestureDetector.OnDoubleTapListener, ScaleGestureDetector.OnScaleGestureListener, View.OnTouchListener {
    public C1FYZ a;
    public InterfaceC707620RiX b;
    public GestureDetectorCompat c;
    public ScaleGestureDetector d;
    public C1FYP e;
    public C1FYK f;
    public float g;
    public float h;
    public float i;
    public float j;
    public float k;
    public float l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f7490m;

    @Override // android.view.GestureDetector.OnDoubleTapListener
    public final boolean onDoubleTap(MotionEvent motionEvent) {
        return false;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public final boolean onDown(MotionEvent motionEvent) {
        return true;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public final void onShowPress(MotionEvent motionEvent) {
    }

    public C1FYZ getOnGestureListener() {
        return this.a;
    }

    public ScaleGestureDetector getScaleGestureDetector() {
        return this.d;
    }

    public void setOnGestureListener(C1FYZ c1fyz) {
        this.a = c1fyz;
    }

    public void setOnInterceptListener(InterfaceC707620RiX interfaceC707620RiX) {
        this.b = interfaceC707620RiX;
    }

    public void setSloppyExtra(int i) {
        this.e.LJIIJJI = i;
    }

    @Override // android.view.ScaleGestureDetector.OnScaleGestureListener
    public final boolean onScaleBegin(ScaleGestureDetector scaleGestureDetector) {
        C1FYZ c1fyz = this.a;
        if (c1fyz != null && c1fyz.onScaleBegin(scaleGestureDetector)) {
            return true;
        }
        return false;
    }

    @Override // android.view.ScaleGestureDetector.OnScaleGestureListener
    public final void onScaleEnd(ScaleGestureDetector scaleGestureDetector) {
        C1FYZ c1fyz = this.a;
        if (c1fyz != null) {
            c1fyz.onScaleEnd(this.g);
        }
    }

    @Override // android.view.GestureDetector.OnDoubleTapListener
    public final boolean onSingleTapConfirmed(MotionEvent motionEvent) {
        C1FYZ c1fyz = this.a;
        if (c1fyz != null && c1fyz.onSingleTapConfirmed(motionEvent)) {
            return true;
        }
        return false;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public final void onLongPress(MotionEvent motionEvent) {
        boolean zPush = SceneContextTracker.push(this, "onLongPress", "view");
        C1FYZ c1fyz = this.a;
        if (c1fyz != null) {
            c1fyz.LIZJ(motionEvent, this);
        }
        SceneContextTracker.pop(zPush);
    }

    @Override // android.view.ScaleGestureDetector.OnScaleGestureListener
    public final boolean onScale(ScaleGestureDetector scaleGestureDetector) {
        C1FYZ c1fyz = this.a;
        if (c1fyz != null) {
            boolean zOnScale = c1fyz.onScale(scaleGestureDetector);
            if (zOnScale) {
                this.g = scaleGestureDetector.getScaleFactor();
            }
            return zOnScale;
        }
        return false;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public final boolean onSingleTapUp(MotionEvent motionEvent) {
        this.i = motionEvent.getX();
        this.j = motionEvent.getY();
        C1FYZ c1fyz = this.a;
        if (c1fyz != null && c1fyz.onSingleTapUp(motionEvent)) {
            return true;
        }
        return false;
    }

    @Override // android.view.GestureDetector.OnDoubleTapListener
    public final boolean onDoubleTapEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() != 1) {
            return false;
        }
        int measuredWidth = getMeasuredWidth();
        int measuredHeight = getMeasuredHeight();
        int i = measuredWidth / 10;
        int i2 = measuredHeight / 10;
        if (this.a == null) {
            return false;
        }
        float x = motionEvent.getX() - this.i;
        float y = motionEvent.getY() - this.j;
        if ((x * x) + (y * y) >= this.h) {
            return false;
        }
        float f = i;
        if (motionEvent.getX() >= f && measuredWidth - motionEvent.getX() >= f) {
            float f2 = i2;
            if (motionEvent.getY() >= f2 && measuredHeight - motionEvent.getY() >= f2) {
                return this.a.onDoubleClick(motionEvent);
            }
        }
        return false;
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        boolean zOnInterceptTouchEvent;
        if (motionEvent.getAction() == 0) {
            this.k = motionEvent.getX();
            this.l = motionEvent.getY();
            zOnInterceptTouchEvent = false;
        } else {
            InterfaceC707620RiX interfaceC707620RiX = this.b;
            if (interfaceC707620RiX != null && interfaceC707620RiX.LIZ(motionEvent, this.k, this.l)) {
                zOnInterceptTouchEvent = true;
            } else {
                zOnInterceptTouchEvent = super.onInterceptTouchEvent(motionEvent);
            }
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
                CatcherTrace.reportThrowable(e, "c.b.cre.rec1.ges.api.vid138", "com_bytedance_creativex_recorder_gesture_api_VideoRecordGestureLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onInterceptTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        ScaleGestureDetector scaleGestureDetector = this.d;
        if (scaleGestureDetector != null) {
            scaleGestureDetector.onTouchEvent(motionEvent);
        }
        this.e.LIZJ(motionEvent);
        this.f.LIZJ(motionEvent);
        if ((motionEvent.getAction() & 255) == 0) {
            this.f7490m = false;
        }
        if (motionEvent.getPointerCount() > 1) {
            this.f7490m = true;
        }
        if (!this.f7490m) {
            this.c.onTouchEvent(motionEvent);
        } else {
            long jUptimeMillis = SystemClock.uptimeMillis();
            this.c.onTouchEvent(MotionEvent.obtain(jUptimeMillis, jUptimeMillis, 3, 0.0f, 0.0f, 0));
        }
        if (Boolean.TRUE != null) {
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(true, motionEvent, this);
                    return true;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.cre.rec1.ges.api.vid138", "com_bytedance_creativex_recorder_gesture_api_VideoRecordGestureLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return true;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        C1FYZ c1fyz = this.a;
        if (c1fyz == null) {
            return false;
        }
        c1fyz.onTouchEvent(motionEvent);
        int action = motionEvent.getAction();
        if (action != 0) {
            if (action != 1 && action != 3) {
                if (action != 5) {
                    if (action == 6) {
                        this.a.onPointerUp();
                    }
                    return false;
                }
                this.a.onPointerDown();
                return false;
            }
            this.a.onUp(motionEvent);
            return false;
        }
        this.a.onDown(motionEvent);
        return false;
    }

    public VideoRecordGestureLayout(Context context, AttributeSet attributeSet) {
        TransmitHandler transmitHandler;
        super(context, attributeSet, 0);
        this.g = 1.0f;
        C1FYS c1fys = new C1FYS() { // from class: X.1FYa
            @Override // X.C1FYS, X.C1FYR
            public final void LIZ(C1FYP c1fyp) {
                float fLJI = c1fyp.LJI();
                C1FYZ c1fyz = this.LIZ.a;
                if (c1fyz != null) {
                    c1fyz.onRotationEnd(fLJI);
                }
            }

            @Override // X.C1FYS, X.C1FYR
            public final boolean LIZIZ(C1FYP c1fyp) {
                float fLJI = c1fyp.LJI();
                C1FYZ c1fyz = this.LIZ.a;
                if (c1fyz != null) {
                    c1fyz.onRotation(fLJI);
                    return true;
                }
                return true;
            }

            @Override // X.C1FYS, X.C1FYR
            public final void LIZJ(C1FYP c1fyp) {
                C1FYZ c1fyz = this.LIZ.a;
                if (c1fyz != null) {
                    c1fyz.onRotationBegin(c1fyp);
                }
            }
        };
        C1FYM c1fym = new C1FYM() { // from class: X.1FYb
            @Override // X.C1FYM
            public final boolean onMove(C1FYK c1fyk) {
                C1FYZ c1fyz = this.LIZ.a;
                if (c1fyz != null) {
                    c1fyz.onMove(c1fyk);
                    return true;
                }
                return true;
            }

            @Override // X.C1FYM
            public final void onMoveEnd(C1FYK c1fyk) {
                C1FYZ c1fyz = this.LIZ.a;
                if (c1fyz != null) {
                    c1fyz.onMoveEnd(c1fyk);
                }
            }

            @Override // X.C1FYM
            public final void onMoveBegin(C1FYK c1fyk, float f, float f2) {
                C1FYZ c1fyz = this.LIZ.a;
                if (c1fyz != null) {
                    c1fyz.onMoveBegin(c1fyk, f, f2);
                }
            }
        };
        this.e = new C1FYP(context, c1fys);
        this.f = new C1FYK(context, c1fym);
        TransmitHandler transmitHandler2 = null;
        if (GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper() != Looper.myLooper()) {
            transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
            QmiHandler.setName2(transmitHandler, "VideoRecordGestureLayout_initLayout");
        } else {
            transmitHandler = null;
        }
        GestureDetectorCompat gestureDetectorCompat = new GestureDetectorCompat(context, this, transmitHandler);
        this.c = gestureDetectorCompat;
        gestureDetectorCompat.setOnDoubleTapListener(this);
        if (GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper() != Looper.myLooper()) {
            transmitHandler2 = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
            QmiHandler.setName2(transmitHandler2, "VideoRecordGestureLayout_initLayout");
        }
        this.d = new ScaleGestureDetector(context, this, transmitHandler2);
        float scaledDoubleTapSlop = ViewConfiguration.get(getContext()).getScaledDoubleTapSlop();
        this.h = scaledDoubleTapSlop * scaledDoubleTapSlop;
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(this, this);
        try {
            Field declaredField = this.d.getClass().getDeclaredField("mSpanSlop");
            declaredField.setAccessible(true);
            int iIntValue = ((Integer) declaredField.get(this.d)).intValue();
            Field declaredField2 = this.d.getClass().getDeclaredField("mMinSpan");
            declaredField2.setAccessible(true);
            declaredField2.set(this.d, Integer.valueOf(iIntValue * 6));
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.cre.rec1.ges.api.vid138", "inlay", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
        }
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public final boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        C1FYZ c1fyz = this.a;
        if (c1fyz != null && c1fyz.onFling(motionEvent, motionEvent2, f, f2)) {
            return true;
        }
        return false;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public final boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        C1FYZ c1fyz;
        if (motionEvent == null || motionEvent2 == null || (c1fyz = this.a) == null) {
            return false;
        }
        c1fyz.onScroll(motionEvent, motionEvent2, f, f2);
        return true;
    }
}
