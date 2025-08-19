package com.bytedance.android.xr.floating;

import X.AbstractC1822440xPr;
import X.C0XNL;
import X.C1328120kYZ;
import X.C1815130xE4;
import X.C1815230xEE;
import X.C1817510xHu;
import X.C1822360xPj;
import X.C1822370xPk;
import X.C1822380xPl;
import X.C1822400xPn;
import X.C1822420xPp;
import X.C1822430xPq;
import X.C1822620xQ9;
import X.HandlerC1822410xPo;
import X.InterfaceC1328140kYb;
import X.InterfaceC1817040xH9;
import X.InterfaceC1819490xL6;
import X.InterfaceC1822520xPz;
import X.InterfaceC1823710xRu;
import X.InterfaceC1823720xRv;
import android.R;
import android.animation.Animator;
import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.os.Bundle;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import android.view.MotionEvent;
import android.view.ScaleGestureDetector;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import androidx.core.view.animation.PathInterpolatorCompat;
import androidx.dynamicanimation.animation.FloatPropertyCompat;
import androidx.dynamicanimation.animation.SpringAnimation;
import androidx.dynamicanimation.animation.SpringForce;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.android.xr.business.floatwindow.MovedFrameLayout;
import com.bytedance.android.xr.business.preview.VideoWindowPreviewConfig$GestureType;
import com.bytedance.android.xr.business.preview.VideoWindowPreviewConfig$VideoWindowPreviewRegion;
import com.bytedance.android.xr.floating.AdsorptionMode;
import com.bytedance.android.xr.floating.IXrFloatWindow;
import com.bytedance.android.xr.floating.XrFloatingWindowView;
import com.bytedance.android.xr.floating.XrForbiddenRegion;
import com.bytedance.android.xr.impl.env.XrAppEnvImpl;
import com.bytedance.android.xr.log.XrRtcLogger;
import com.bytedance.android.xr.utils.XrHostUtils;
import com.bytedance.android.xr.xrsdk_api.base.env.IXrAppEnvApi;
import com.bytedance.android.xrtc.host.context.XQContextImpl;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.im.sdk.providedservices.ExternalIMServiceImpl;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import defpackage.v2;
import java.lang.ref.WeakReference;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS561S0200000_36;
import kotlin.jvm.internal.ALambdaS867S0100000_36;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public final class XrFloatingWindowView implements IXrFloatWindow {
    public final Context LIZ;
    public final XrFloatingWindowParam LIZIZ;
    public boolean LIZJ;
    public boolean LIZLLL;
    public boolean LJ;
    public final Lazy LJFF;
    public volatile boolean LJI;
    public volatile boolean LJII;
    public AbstractC1822440xPr LJIIIIZZ;
    public final CopyOnWriteArrayList<InterfaceC1823710xRu> LJIIIZ;
    public C1815130xE4 LJIIJ;
    public int LJIIJJI;
    public int LJIIL;
    public WeakReference<DialogFragment> LJIILIIL;
    public VideoWindowPreviewConfig$VideoWindowPreviewRegion LJIILJJIL;
    public boolean LJIILL;
    public float LJIILLIIL;
    public float LJIIZILJ;
    public final HandlerC1822410xPo LJIJ;
    public final C1822430xPq LJIJI;
    public final C1822420xPp LJIJJ;

    public class XrFloatingDisplayView extends MovedFrameLayout {
        public long p;
        public long q;
        public float r;
        public boolean s;

        /* renamed from: t, reason: collision with root package name */
        public float f7379t;
        public final ScaleGestureDetector u;
        public boolean v;
        public final /* synthetic */ XrFloatingWindowView w;

        public int LJI(boolean z) {
            return 0;
        }

        public boolean LJII() {
            return false;
        }

        public void LJIIIIZZ() {
        }

        public float getFoldPercent() {
            return 0.0f;
        }

        public float getMoveStartPercent() {
            return 0.0f;
        }

        public final float getDegree() {
            return this.r;
        }

        public final boolean getFoldWhenFirstShow() {
            return this.v;
        }

        public final boolean getHasScale() {
            return this.s;
        }

        public final long getLastSingleClickTime() {
            return this.q;
        }

        public final long getStartTime() {
            return this.p;
        }

        public final void LJFF() {
            float scaleX;
            this.s = false;
            if (getScaleX() > this.w.LIZIZ.getZoomMaxScale()) {
                LJIIIZ(this.w.LIZIZ.getZoomMaxScale(), this);
                Float fValueOf = Float.valueOf(this.w.LIZIZ.getZoomMaxScale());
                this.j = false;
                InterfaceC1823720xRv interfaceC1823720xRv = this.l;
                if (interfaceC1823720xRv != null) {
                    interfaceC1823720xRv.LJ(fValueOf);
                }
            } else if (getScaleX() < this.w.LIZIZ.getZoomMinScale()) {
                LJIIIZ(this.w.LIZIZ.getZoomMinScale(), this);
                Float fValueOf2 = Float.valueOf(this.w.LIZIZ.getZoomMinScale());
                this.j = false;
                InterfaceC1823720xRv interfaceC1823720xRv2 = this.l;
                if (interfaceC1823720xRv2 != null) {
                    interfaceC1823720xRv2.LJ(fValueOf2);
                }
            } else {
                MovedFrameLayout.LIZLLL(this);
            }
            if (getScaleX() > this.w.LIZIZ.getZoomMaxScale()) {
                scaleX = this.w.LIZIZ.getZoomMaxScale();
            } else if (getScaleX() < this.w.LIZIZ.getZoomMinScale()) {
                scaleX = this.w.LIZIZ.getZoomMinScale();
            } else {
                scaleX = getScaleX();
            }
            if (!this.w.LIZIZ.getResetSizeWhenShow()) {
                C1822370xPk.LJIIIZ(scaleX, this.w.LIZIZ.getFloatWindowScene().getStoreName());
            }
        }

        public final void setDegree(float f) {
            this.r = f;
        }

        public final void setFoldWhenFirstShow(boolean z) {
            this.v = z;
        }

        public final void setHasScale(boolean z) {
            this.s = z;
        }

        public final void setLastSingleClickTime(long j) {
            this.q = j;
        }

        public final void setStartTime(long j) {
            this.p = j;
        }

        @Override // com.bytedance.android.xr.business.floatwindow.MovedFrameLayout, com.bytedance.android.xr.business.floatwindow.RoundKornerFrameLayout, android.view.View
        public boolean onTouchEvent(MotionEvent motionEvent) {
            float rawX;
            float rawY;
            boolean zOnTouchEvent = false;
            this.v = false;
            if (getOnMoveGestureListener() == null) {
                zOnTouchEvent = super.onTouchEvent(motionEvent);
            } else {
                Function0<Boolean> onTouchChecker = getOnTouchChecker();
                if (onTouchChecker != null && !onTouchChecker.invoke().booleanValue()) {
                    zOnTouchEvent = super.onTouchEvent(motionEvent);
                } else {
                    if (this.w.LIZIZ.getSupportZoom()) {
                        try {
                            Field declaredField = this.u.getClass().getDeclaredField("mMinSpan");
                            declaredField.setAccessible(true);
                            declaredField.set(this.u, 1);
                        } catch (Throwable th) {
                            CatcherTrace.reportThrowable(th, "c.b.a.x.flo1.xrf1", "com_bytedance_android_xr_floating_XrFloatingWindowView$XrFloatingDisplayView__onTouchEvent$___twin___", "java/lang/Throwable", ProfileManager.VERSION);
                        }
                        ScaleGestureDetector scaleGestureDetector = this.u;
                        Intrinsics.checkNotNull(motionEvent);
                        scaleGestureDetector.onTouchEvent(motionEvent);
                    }
                    if (motionEvent != null) {
                        XrFloatingWindowView xrFloatingWindowView = this.w;
                        if (getVelocityTracker() == null) {
                            setVelocityTracker(VelocityTracker.obtain());
                        }
                        VelocityTracker velocityTracker = getVelocityTracker();
                        if (velocityTracker != null) {
                            velocityTracker.addMovement(motionEvent);
                        }
                        int action = motionEvent.getAction() & 255;
                        if (action != 0) {
                            if (action != 1) {
                                if (action != 2) {
                                    if (action != 3) {
                                        if (action == 5) {
                                            try {
                                                float f = 2;
                                                setTouchX((int) ((motionEvent.getRawX(0) + motionEvent.getRawX(1)) / f));
                                                setTouchY((int) ((motionEvent.getRawY(0) + motionEvent.getRawY(1)) / f));
                                            } catch (Throwable th2) {
                                                CatcherTrace.reportThrowable(th2, "c.b.a.x.flo1.xrf1", "com_bytedance_android_xr_floating_XrFloatingWindowView$XrFloatingDisplayView__onTouchEvent$___twin___", "java/lang/Throwable", ProfileManager.VERSION);
                                                XrRtcLogger.LIZ.LIZJ("XrFloatingWindowView", "two pointer crash ACTION_POINTER_DOWN");
                                            }
                                        }
                                    } else {
                                        xrFloatingWindowView.LJIILL = false;
                                        if (this.s) {
                                            LJFF();
                                        }
                                        MovedFrameLayout.LIZLLL(this);
                                    }
                                } else if (!xrFloatingWindowView.LJIILL) {
                                    if (motionEvent.getPointerCount() == 2) {
                                        try {
                                            rawX = (motionEvent.getRawX(0) + motionEvent.getRawX(1)) / 2;
                                        } catch (Throwable th3) {
                                            CatcherTrace.reportThrowable(th3, "c.b.a.x.flo1.xrf1", "com_bytedance_android_xr_floating_XrFloatingWindowView$XrFloatingDisplayView__onTouchEvent$___twin___", "java/lang/Throwable", ProfileManager.VERSION);
                                            XrRtcLogger.LIZ.LIZJ("XrFloatingWindowView", "two pointer crash X ACTION_MOVE");
                                            rawX = motionEvent.getRawX();
                                        }
                                    } else {
                                        rawX = motionEvent.getRawX();
                                    }
                                    int i = (int) rawX;
                                    if (motionEvent.getPointerCount() == 2) {
                                        try {
                                            rawY = (motionEvent.getRawY(0) + motionEvent.getRawY(1)) / 2;
                                        } catch (Throwable th4) {
                                            CatcherTrace.reportThrowable(th4, "c.b.a.x.flo1.xrf1", "com_bytedance_android_xr_floating_XrFloatingWindowView$XrFloatingDisplayView__onTouchEvent$___twin___", "java/lang/Throwable", ProfileManager.VERSION);
                                            XrRtcLogger.LIZ.LIZJ("XrFloatingWindowView", "two pointer crash Y ACTION_MOVE");
                                            rawY = motionEvent.getRawY();
                                        }
                                    } else {
                                        rawY = motionEvent.getRawY();
                                    }
                                    int i2 = (int) rawY;
                                    if (!this.j) {
                                        int touchX = i - getTouchX();
                                        int touchY = i2 - getTouchY();
                                        if (Math.abs(touchX) >= getStartTouchSlop() || Math.abs(touchY) >= getStartTouchSlop()) {
                                            this.j = true;
                                            InterfaceC1823720xRv interfaceC1823720xRv = this.l;
                                            if (interfaceC1823720xRv != null) {
                                                interfaceC1823720xRv.LJI(i, i2);
                                            }
                                        }
                                    } else {
                                        XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
                                        StringBuilder sb = StringBuilderCache.get();
                                        sb.append("ControllerView lastTouchX =");
                                        sb.append(getLastTouchX());
                                        sb.append(",rawX=");
                                        sb.append(i);
                                        xrRtcLogger.LIZJ("XrFloatingWindow", StringBuilderCache.release(sb));
                                        setLastTouchX(i);
                                        setLastTouchY(i2);
                                        InterfaceC1823720xRv interfaceC1823720xRv2 = this.l;
                                        if (interfaceC1823720xRv2 != null) {
                                            interfaceC1823720xRv2.LIZIZ(i, i2);
                                        }
                                    }
                                }
                            } else {
                                xrFloatingWindowView.LJIILL = false;
                                long jElapsedRealtime = SystemClock.elapsedRealtime();
                                if (!this.j && jElapsedRealtime - this.p < 200) {
                                    if (jElapsedRealtime - this.q <= 300) {
                                        this.q = 0L;
                                        if (!LJII()) {
                                            Iterator<InterfaceC1823710xRu> it = xrFloatingWindowView.LJIIIZ.iterator();
                                            while (it.hasNext()) {
                                                InterfaceC1823710xRu next = it.next();
                                                motionEvent.getRawX();
                                                motionEvent.getRawY();
                                                next.LIZLLL();
                                            }
                                        }
                                    } else {
                                        this.q = jElapsedRealtime;
                                        C1822620xQ9.LJFF(300L, new ALambdaS561S0200000_36(this, xrFloatingWindowView, 33));
                                    }
                                }
                                VelocityTracker velocityTracker2 = getVelocityTracker();
                                if (velocityTracker2 != null) {
                                    velocityTracker2.recycle();
                                    setVelocityTracker(null);
                                }
                                if (this.j || this.s) {
                                    if (this.s) {
                                        LJFF();
                                    } else {
                                        MovedFrameLayout.LIZLLL(this);
                                    }
                                }
                            }
                            zOnTouchEvent = true;
                        } else if (this.j) {
                            MovedFrameLayout.LIZLLL(this);
                        } else {
                            this.p = SystemClock.elapsedRealtime();
                            int rawX2 = (int) motionEvent.getRawX();
                            int rawY2 = (int) motionEvent.getRawY();
                            setTouchX(rawX2);
                            setTouchY(rawY2);
                            LJIIIIZZ();
                            zOnTouchEvent = true;
                        }
                    } else {
                        zOnTouchEvent = true;
                    }
                }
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
                    CatcherTrace.reportThrowable(e, "c.b.a.x.flo1.xrf1", "com_bytedance_android_xr_floating_XrFloatingWindowView$XrFloatingDisplayView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
                }
                return zBooleanValue;
            }
            throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
        }

        public void LJ(View view, ViewGroup.LayoutParams lp) {
            Intrinsics.checkNotNullParameter(view, "view");
            Intrinsics.checkNotNullParameter(lp, "lp");
            addView(view, lp);
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public XrFloatingDisplayView(final XrFloatingWindowView xrFloatingWindowView, Context context) {
            super(context, null, 6, 0);
            Intrinsics.checkNotNullParameter(context, "context");
            this.w = xrFloatingWindowView;
            this.f7379t = 1.0f;
            this.u = new ScaleGestureDetector(context, new ScaleGestureDetector.SimpleOnScaleGestureListener(this) { // from class: X.0xRq
                public final /* synthetic */ XrFloatingWindowView.XrFloatingDisplayView b;

                @Override // android.view.ScaleGestureDetector.SimpleOnScaleGestureListener, android.view.ScaleGestureDetector.OnScaleGestureListener
                public final boolean onScale(ScaleGestureDetector detector) {
                    Intrinsics.checkNotNullParameter(detector, "detector");
                    if (xrFloatingWindowView.LJIILL) {
                        return false;
                    }
                    this.b.setHasScale(true);
                    this.b.f7379t *= detector.getScaleFactor();
                    XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("ControllerView mScaleFactor =");
                    sb.append(this.b.f7379t);
                    sb.append(", detector.scaleFactor =");
                    sb.append(detector.getScaleFactor());
                    xrRtcLogger.LIZJ("XrFloatingWindowView", StringBuilderCache.release(sb));
                    float zoomMinScale = xrFloatingWindowView.LIZIZ.getZoomMinScale() * 0.85f;
                    float zoomMaxScale = xrFloatingWindowView.LIZIZ.getZoomMaxScale() * 1.25f;
                    if (this.b.f7379t > xrFloatingWindowView.LIZIZ.getZoomMaxScale()) {
                        this.b.f7379t = xrFloatingWindowView.LIZIZ.getZoomMaxScale() + (((this.b.f7379t - xrFloatingWindowView.LIZIZ.getZoomMaxScale()) * 1) / 2);
                    } else if (this.b.f7379t < xrFloatingWindowView.LIZIZ.getZoomMinScale()) {
                        this.b.f7379t = xrFloatingWindowView.LIZIZ.getZoomMinScale() - (((xrFloatingWindowView.LIZIZ.getZoomMinScale() - this.b.f7379t) * 1) / 2);
                    }
                    XrFloatingWindowView.XrFloatingDisplayView xrFloatingDisplayView = this.b;
                    xrFloatingDisplayView.f7379t = Math.max(zoomMinScale, Math.min(xrFloatingDisplayView.f7379t, zoomMaxScale));
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("ControllerView mScaleFactor =");
                    sb2.append(this.b.f7379t);
                    xrRtcLogger.LIZJ("XrFloatingWindow", StringBuilderCache.release(sb2));
                    XrFloatingWindowView.XrFloatingDisplayView xrFloatingDisplayView2 = this.b;
                    xrFloatingDisplayView2.setScaleX(xrFloatingDisplayView2.f7379t);
                    XrFloatingWindowView.XrFloatingDisplayView xrFloatingDisplayView3 = this.b;
                    xrFloatingDisplayView3.setScaleY(xrFloatingDisplayView3.f7379t);
                    this.b.invalidate();
                    this.b.requestLayout();
                    return false;
                }

                {
                    this.b = this;
                }
            });
            this.v = xrFloatingWindowView.LIZIZ.getFoldWhenFirstShow();
        }

        public final void LJIIIZ(float f, View view) {
            SpringForce springForce = new SpringForce();
            springForce.setDampingRatio(0.75f);
            springForce.setStiffness(1000.0f);
            SpringAnimation springAnimation = new SpringAnimation(view, new FloatPropertyCompat<View>() { // from class: X.0xRt
                {
                    super("scale");
                }

                @Override // androidx.dynamicanimation.animation.FloatPropertyCompat
                public final float getValue(View view2) {
                    View view3 = view2;
                    if (view3 != null) {
                        return view3.getScaleX();
                    }
                    return 1.0f;
                }

                @Override // androidx.dynamicanimation.animation.FloatPropertyCompat
                public final void setValue(View view2, float f2) {
                    View view3 = view2;
                    if (view3 != null) {
                        view3.setScaleX(f2);
                        view3.setScaleY(f2);
                    }
                    this.LIZ.f7379t = f2;
                }
            });
            springForce.setFinalPosition(f);
            springAnimation.setSpring(springForce);
            springAnimation.setMinimumVisibleChange(0.1f);
            springAnimation.setStartVelocity(0.0f);
            springAnimation.start();
        }

        @Override // com.bytedance.android.xr.business.floatwindow.RoundKornerFrameLayout, android.view.View
        public final void onSizeChanged(int i, int i2, int i3, int i4) {
            AbstractC1822440xPr abstractC1822440xPr;
            super.onSizeChanged(i, i2, i3, i4);
            if (this.w.LIZIZ.getSupportZoom() && i3 != 0 && i4 != 0 && (abstractC1822440xPr = this.w.LJIIIIZZ) != null) {
                abstractC1822440xPr.LJIILLIIL(null, true);
            }
        }
    }

    @Override // com.bytedance.android.xr.floating.IXrFloatWindow
    public final XrFloatingWindowParam LJIILJJIL() {
        return this.LIZIZ;
    }

    @Override // com.bytedance.android.xr.floating.IXrFloatWindow
    public final boolean isShowing() {
        return this.LJI;
    }

    @Override // com.bytedance.android.xr.floating.IXrFloatWindow
    public final View LJIILL() {
        return LJ();
    }

    @Override // com.bytedance.android.xr.floating.IXrFloatWindow
    public final ViewGroup getRootView() {
        return LJ();
    }

    public final XrFloatingDisplayView LJ() {
        return (XrFloatingDisplayView) this.LJFF.getValue();
    }

    @Override // com.bytedance.android.xr.floating.IXrFloatWindow
    public final void LJIILLIIL() {
        C1815230xEE listener = XrCallingFloatWindowController.f;
        Intrinsics.checkNotNullParameter(listener, "listener");
        if (!this.LJIIIZ.contains(listener)) {
            this.LJIIIZ.add(listener);
        }
    }

    @Override // com.bytedance.android.xr.floating.IXrFloatWindow
    public final void LJIJ() {
        C1815230xEE listener = XrCallingFloatWindowController.f;
        Intrinsics.checkNotNullParameter(listener, "listener");
        if (this.LJIIIZ.contains(listener)) {
            this.LJIIIZ.remove(listener);
        }
    }

    public final void LIZIZ() {
        if (this.LJI) {
            XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("dealActivityStart, hasBindRootView = ");
            sb.append(this.LJI);
            xrRtcLogger.LJI("XrFloatingWindowView", StringBuilderCache.release(sb));
            LIZJ(XQContextImpl.LJIIIIZZ().LJ());
        }
    }

    @Override // com.bytedance.android.xr.floating.IXrFloatWindow
    public final C1815130xE4 LJIILIIL() {
        C1815130xE4 c1815130xE4 = this.LJIIJ;
        if (c1815130xE4 == null) {
            return new C1815130xE4(this.LIZIZ.getWindowWidth(), this.LIZIZ.getWindowHeight(), this.LIZIZ.getStartPointX(), this.LIZIZ.getStartPointY());
        }
        return c1815130xE4;
    }

    @Override // com.bytedance.android.xr.floating.IXrFloatWindow
    public final void hide() {
        XrRtcLogger.LIZ.LJI("XrFloatingWindowView", "hide");
        XQContextImpl.LJIIIIZZ().LIZIZ(this.LJIJJ);
        LJ().setOnMoveGestureListener(null);
        this.LJIIIIZZ = null;
        this.LJI = false;
        this.LJII = true;
        this.LJIIJJI = -1;
        this.LJIIL = -1;
        this.LJIILIIL = null;
        this.LIZJ = false;
        this.LIZLLL = false;
        this.LJ = false;
        AbstractC1822440xPr abstractC1822440xPr = this.LJIIIIZZ;
        if (abstractC1822440xPr != null) {
            abstractC1822440xPr.LJIIJJI = true;
        }
        C1815130xE4 c1815130xE4 = this.LJIIJ;
        if (c1815130xE4 != null) {
            C1822370xPk.LJII(c1815130xE4.LIZJ, this.LIZIZ.getFloatWindowScene().getStoreName());
            C1822370xPk.LJIIIIZZ(c1815130xE4.LIZLLL, this.LIZIZ.getFloatWindowScene().getStoreName());
        }
        C1822620xQ9.LIZLLL(new ALambdaS867S0100000_36(this, 78));
        InterfaceC1819490xL6 interfaceC1819490xL6 = XrHostUtils.LIZ;
        XrHostUtils.LJI = true;
        XrHostUtils.LJII();
    }

    @Override // com.bytedance.android.xr.floating.IXrFloatWindow
    public final void show() {
        AbstractC1822440xPr foldWindowDetectListener;
        DialogFragment dialogFragmentLIZIZ;
        if (!this.LJI) {
            this.LJI = true;
            LJ().setWillNotDraw(false);
            final XrFloatingDisplayView xrFloatingDisplayViewLJ = LJ();
            if (xrFloatingDisplayViewLJ instanceof C1328120kYZ) {
                foldWindowDetectListener = new FoldWindowDetectListener((C1328120kYZ) xrFloatingDisplayViewLJ, this.LIZIZ);
            } else {
                final XrFloatingWindowParam xrFloatingWindowParam = this.LIZIZ;
                foldWindowDetectListener = new AbstractC1822440xPr(xrFloatingDisplayViewLJ, xrFloatingWindowParam) { // from class: X.0xPn
                    public VideoWindowPreviewConfig$VideoWindowPreviewRegion LJIIL;
                    public VideoWindowPreviewConfig$VideoWindowPreviewRegion LJIILIIL;
                    public Integer LJIILJJIL;
                    public boolean LJIILL;

                    @Override // X.AbstractC1821840xOt
                    public final float LJIIJJI() {
                        return 1.0f;
                    }

                    @Override // X.AbstractC1822440xPr
                    public final void LJIJI() {
                        float leftMargin;
                        Integer num = this.LJIILJJIL;
                        if (num != null) {
                            int iIntValue = num.intValue();
                            this.LIZ.getX();
                            this.LIZ.getMeasuredWidth();
                            this.LIZ.getY();
                            C1822380xPl c1822380xPl = C1822380xPl.LIZ;
                            Context context = this.LIZ.getContext();
                            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                            c1822380xPl.getClass();
                            float fLIZIZ = C1822380xPl.LIZIZ(context);
                            if (this.LJIILL) {
                                leftMargin = (fLIZIZ - this.LJIIIZ.getRightMargin()) - this.LJIIIZ.getWindowWidth();
                            } else {
                                leftMargin = this.LJIIIZ.getLeftMargin();
                            }
                            ViewPropertyAnimator viewPropertyAnimatorAnimate = this.LIZ.animate();
                            viewPropertyAnimatorAnimate.x(leftMargin);
                            viewPropertyAnimatorAnimate.y(iIntValue);
                            viewPropertyAnimatorAnimate.setInterpolator(PathInterpolatorCompat.create(0.15f, 0.12f, 0.0f, 1.0f));
                            viewPropertyAnimatorAnimate.setDuration(300L);
                            viewPropertyAnimatorAnimate.setListener(new Animator.AnimatorListener() { // from class: X.0xPx
                                public DelegateAnimatorListener _d_p;

                                @Override // android.animation.Animator.AnimatorListener
                                public final void onAnimationCancel(Animator animation) {
                                    Intrinsics.checkNotNullParameter(animation, "animation");
                                }

                                @Override // android.animation.Animator.AnimatorListener
                                public final void onAnimationRepeat(Animator animation) {
                                    Intrinsics.checkNotNullParameter(animation, "animation");
                                }

                                @Override // android.animation.Animator.AnimatorListener
                                public final void onAnimationStart(Animator animation) {
                                    Intrinsics.checkNotNullParameter(animation, "animation");
                                }

                                @Override // android.animation.Animator.AnimatorListener
                                public final void onAnimationEnd(Animator animation) {
                                    Intrinsics.checkNotNullParameter(animation, "animation");
                                    C1822400xPn c1822400xPn = this.a;
                                    InterfaceC1822520xPz interfaceC1822520xPz = c1822400xPn.LJIIJ;
                                    if (interfaceC1822520xPz != null) {
                                        interfaceC1822520xPz.LJIILJJIL(c1822400xPn.LIZ);
                                    }
                                }
                            });
                            viewPropertyAnimatorAnimate.start();
                        }
                        this.LJIILJJIL = null;
                    }

                    @Override // X.AbstractC1822440xPr
                    public final void LJIJ() {
                        boolean z;
                        Integer numValueOf;
                        float x = this.LIZ.getX();
                        float y = this.LIZ.getY();
                        float measuredWidth = x + this.LIZ.getMeasuredWidth() + x;
                        float f = 2;
                        float f2 = measuredWidth / f;
                        C1822380xPl c1822380xPl = C1822380xPl.LIZ;
                        Context context = this.LIZ.getContext();
                        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                        c1822380xPl.getClass();
                        float fLIZIZ = C1822380xPl.LIZIZ(context);
                        Context context2 = this.LIZ.getContext();
                        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                        float fLIZ = C1822380xPl.LIZ(context2);
                        if (f2 > fLIZIZ / 2.0f) {
                            z = true;
                        } else {
                            z = false;
                        }
                        this.LJIILL = z;
                        if (y < 0.0f) {
                            numValueOf = Integer.valueOf(this.LJIIIZ.getTopMargin());
                        } else if (y > fLIZ - this.LJIIIZ.getBottomMargin()) {
                            numValueOf = Integer.valueOf((int) (fLIZ - this.LJIIIZ.getBottomMargin()));
                        } else {
                            numValueOf = Integer.valueOf((int) y);
                        }
                        this.LJIILJJIL = numValueOf;
                        float f3 = 1;
                        float scaleY = ((f3 - this.LIZ.getScaleY()) * this.LIZ.getMeasuredHeight()) / f;
                        float scaleX = ((f3 - this.LIZ.getScaleX()) * this.LIZ.getMeasuredWidth()) / f;
                        ViewPropertyAnimator viewPropertyAnimatorAnimate = this.LIZ.animate();
                        viewPropertyAnimatorAnimate.x(((fLIZIZ - this.LJIIIZ.getRightMargin()) - this.LIZ.getMeasuredWidth()) + scaleX);
                        viewPropertyAnimatorAnimate.y((this.LJIIIZ.getTopMargin() - scaleY) + C1822370xPk.LIZIZ());
                        viewPropertyAnimatorAnimate.setInterpolator(PathInterpolatorCompat.create(0.15f, 0.12f, 0.0f, 1.0f));
                        viewPropertyAnimatorAnimate.setDuration(300L);
                        viewPropertyAnimatorAnimate.setListener(new Animator.AnimatorListener() { // from class: X.0xPw
                            public DelegateAnimatorListener _d_p;

                            @Override // android.animation.Animator.AnimatorListener
                            public final void onAnimationCancel(Animator animation) {
                                Intrinsics.checkNotNullParameter(animation, "animation");
                            }

                            @Override // android.animation.Animator.AnimatorListener
                            public final void onAnimationRepeat(Animator animation) {
                                Intrinsics.checkNotNullParameter(animation, "animation");
                            }

                            @Override // android.animation.Animator.AnimatorListener
                            public final void onAnimationStart(Animator animation) {
                                Intrinsics.checkNotNullParameter(animation, "animation");
                            }

                            @Override // android.animation.Animator.AnimatorListener
                            public final void onAnimationEnd(Animator animation) {
                                Intrinsics.checkNotNullParameter(animation, "animation");
                                C1822400xPn c1822400xPn = this.a;
                                InterfaceC1822520xPz interfaceC1822520xPz = c1822400xPn.LJIIJ;
                                if (interfaceC1822520xPz != null) {
                                    interfaceC1822520xPz.LJIILJJIL(c1822400xPn.LIZ);
                                }
                            }
                        });
                        viewPropertyAnimatorAnimate.start();
                        InterfaceC1822520xPz interfaceC1822520xPz = this.LJIIJ;
                        if (interfaceC1822520xPz != null) {
                            interfaceC1822520xPz.LJIILJJIL(this.LIZ);
                        }
                    }

                    @Override // X.AbstractC1821840xOt, X.InterfaceC1823720xRv
                    public final void LJ(Float f) {
                        if (!this.LIZJ) {
                            return;
                        }
                        LJIIIZ(f);
                    }

                    @Override // X.AbstractC1821840xOt
                    public final void LJIIIZ(Float f) {
                        Boolean bool;
                        XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("backToSide, isanimating = ");
                        InterfaceC1822520xPz interfaceC1822520xPz = this.LJIIJ;
                        if (interfaceC1822520xPz != null) {
                            interfaceC1822520xPz.isAnimating();
                            bool = Boolean.FALSE;
                        } else {
                            bool = null;
                        }
                        sb.append(bool);
                        C1822560xQ3.LIZLLL(xrRtcLogger, null, "FloatingWindowDetectListener", StringBuilderCache.release(sb), 1);
                        this.LIZ.animate();
                        InterfaceC1822520xPz interfaceC1822520xPz2 = this.LJIIJ;
                        if (interfaceC1822520xPz2 != null) {
                            interfaceC1822520xPz2.isAnimating();
                        }
                        LJIILLIIL(f, false);
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(xrFloatingDisplayViewLJ, xrFloatingWindowParam);
                        Intrinsics.checkNotNullParameter(xrFloatingDisplayViewLJ, "host");
                        Intrinsics.checkNotNullParameter(xrFloatingWindowParam, "params");
                        VideoWindowPreviewConfig$VideoWindowPreviewRegion videoWindowPreviewConfig$VideoWindowPreviewRegion = VideoWindowPreviewConfig$VideoWindowPreviewRegion.REGION_INIT;
                        this.LJIIL = videoWindowPreviewConfig$VideoWindowPreviewRegion;
                        this.LJIILIIL = videoWindowPreviewConfig$VideoWindowPreviewRegion;
                        this.LJIILL = true;
                    }

                    @Override // X.AbstractC1821840xOt, X.InterfaceC1823720xRv
                    public final void LJI(int i, int i2) {
                        if (!this.LIZJ) {
                            return;
                        }
                        this.LJ = i;
                        this.LJFF = i2;
                        this.LJI = this.LIZ.getTranslationX();
                        this.LJII = this.LIZ.getTranslationY();
                        InterfaceC1822520xPz interfaceC1822520xPz = this.LJIIJ;
                        if (interfaceC1822520xPz != null) {
                            interfaceC1822520xPz.LJIILIIL(this.LIZ);
                        }
                    }

                    @Override // X.AbstractC1821840xOt, X.InterfaceC1823720xRv
                    public final void LIZIZ(int i, int i2) {
                        VideoWindowPreviewConfig$VideoWindowPreviewRegion videoWindowPreviewConfig$VideoWindowPreviewRegion;
                        VideoWindowPreviewConfig$VideoWindowPreviewRegion videoWindowPreviewConfig$VideoWindowPreviewRegion2;
                        if (!this.LIZJ) {
                            return;
                        }
                        Object parent = this.LIZ.getParent();
                        Intrinsics.checkNotNull(parent, "null cannot be cast to non-null type android.view.ViewGroup");
                        int width = ((View) parent).getWidth();
                        Object parent2 = this.LIZ.getParent();
                        Intrinsics.checkNotNull(parent2, "null cannot be cast to non-null type android.view.ViewGroup");
                        int height = ((View) parent2).getHeight();
                        int width2 = (width - this.LIZ.getWidth()) / 2;
                        this.LIZ.getWidth();
                        InterfaceC1822520xPz interfaceC1822520xPz = this.LJIIJ;
                        if (interfaceC1822520xPz != null) {
                            interfaceC1822520xPz.isAnimating();
                        }
                        float x = this.LIZ.getX();
                        float y = this.LIZ.getY();
                        VideoWindowPreviewConfig$VideoWindowPreviewRegion videoWindowPreviewConfig$VideoWindowPreviewRegion3 = VideoWindowPreviewConfig$VideoWindowPreviewRegion.REGION_FREE;
                        this.LJIIL = videoWindowPreviewConfig$VideoWindowPreviewRegion3;
                        this.LJIILIIL = videoWindowPreviewConfig$VideoWindowPreviewRegion3;
                        XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("onMoveDoing, currentX = ");
                        sb.append(x);
                        sb.append(" currentY = ");
                        sb.append(y);
                        sb.append(",lastRegionHorizontal = ");
                        sb.append(this.LJIIL);
                        sb.append(", lastRegionVertical = ");
                        sb.append(this.LJIILIIL);
                        C1822560xQ3.LIZLLL(xrRtcLogger, null, "FloatingWindowDetectListener", StringBuilderCache.release(sb), 1);
                        if (x < width2) {
                            videoWindowPreviewConfig$VideoWindowPreviewRegion = VideoWindowPreviewConfig$VideoWindowPreviewRegion.REGION_ONE;
                        } else {
                            videoWindowPreviewConfig$VideoWindowPreviewRegion = VideoWindowPreviewConfig$VideoWindowPreviewRegion.REGION_FOUR;
                        }
                        if (0.0f <= y && y <= height / 2.0f) {
                            videoWindowPreviewConfig$VideoWindowPreviewRegion2 = VideoWindowPreviewConfig$VideoWindowPreviewRegion.REGION_TWO;
                        } else {
                            videoWindowPreviewConfig$VideoWindowPreviewRegion2 = VideoWindowPreviewConfig$VideoWindowPreviewRegion.REGION_THREE;
                        }
                        super.LIZIZ(i, i2);
                        this.LJIIL = videoWindowPreviewConfig$VideoWindowPreviewRegion;
                        this.LJIILIIL = videoWindowPreviewConfig$VideoWindowPreviewRegion2;
                        InterfaceC1822520xPz interfaceC1822520xPz2 = this.LJIIJ;
                        if (interfaceC1822520xPz2 != null) {
                            interfaceC1822520xPz2.LJIILL(this.LIZ, videoWindowPreviewConfig$VideoWindowPreviewRegion, videoWindowPreviewConfig$VideoWindowPreviewRegion2, VideoWindowPreviewConfig$GestureType.MOVE);
                        }
                    }

                    @Override // X.AbstractC1822440xPr
                    public final void LJIILLIIL(Float f, boolean z) {
                        final float fLIZIZ;
                        final float fLIZ;
                        boolean z2;
                        float scaleX;
                        float scaleY;
                        int bottomMargin;
                        List<XrForbiddenRegion> arrayList;
                        float x = this.LIZ.getX();
                        float measuredWidth = this.LIZ.getMeasuredWidth() + x;
                        float y = this.LIZ.getY();
                        float measuredHeight = this.LIZ.getMeasuredHeight() + y;
                        final boolean z3 = false;
                        if (x == 0.0f && measuredWidth == 0.0f && y == 0.0f && measuredHeight == 0.0f) {
                            return;
                        }
                        float f2 = 2;
                        float f3 = (x + measuredWidth) / f2;
                        float f4 = (measuredHeight + y) / f2;
                        AdsorptionMode adsorptionMode = this.LJIIIZ.getAdsorptionMode();
                        AdsorptionMode adsorptionMode2 = AdsorptionMode.FOUR_CORNERS;
                        if (adsorptionMode == adsorptionMode2) {
                            Context context = this.LIZ.getContext();
                            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                            fLIZIZ = C1822360xPj.LIZJ(context);
                        } else {
                            C1822380xPl c1822380xPl = C1822380xPl.LIZ;
                            Context context2 = this.LIZ.getContext();
                            Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                            c1822380xPl.getClass();
                            fLIZIZ = C1822380xPl.LIZIZ(context2);
                        }
                        if (this.LJIIIZ.getAdsorptionMode() == adsorptionMode2) {
                            Context context3 = this.LIZ.getContext();
                            Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
                            fLIZ = C1822360xPj.LIZIZ(context3);
                        } else {
                            C1822380xPl c1822380xPl2 = C1822380xPl.LIZ;
                            Context context4 = this.LIZ.getContext();
                            Intrinsics.checkNotNullExpressionValue(context4, "getContext(...)");
                            c1822380xPl2.getClass();
                            fLIZ = C1822380xPl.LIZ(context4);
                        }
                        if (z) {
                            z2 = this.LJIIJJI;
                        } else if (f3 >= fLIZIZ / 2.0f) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        this.LJIIJJI = z2;
                        if (f4 <= fLIZ / 2.0f) {
                            z3 = true;
                        }
                        float f5 = 1;
                        if (f != null) {
                            scaleX = f.floatValue();
                        } else {
                            scaleX = this.LIZ.getScaleX();
                        }
                        final float measuredHeight2 = ((f5 - scaleX) * this.LIZ.getMeasuredHeight()) / f2;
                        if (f != null) {
                            scaleY = f.floatValue();
                        } else {
                            scaleY = this.LIZ.getScaleY();
                        }
                        final float measuredWidth2 = ((f5 - scaleY) * this.LIZ.getMeasuredWidth()) / f2;
                        if (y < 0.0f) {
                            bottomMargin = this.LJIIIZ.getTopMargin();
                        } else if (y > fLIZ - this.LJIIIZ.getBottomMargin()) {
                            bottomMargin = (int) (fLIZ - this.LJIIIZ.getBottomMargin());
                        } else {
                            bottomMargin = (int) y;
                        }
                        final ViewPropertyAnimator viewPropertyAnimatorAnimate = this.LIZ.animate();
                        C1822380xPl c1822380xPl3 = C1822380xPl.LIZ;
                        int height = this.LIZ.getHeight();
                        if (this.LJIIIZ.getNeedUpdateForbiddenRegion().invoke().booleanValue()) {
                            arrayList = this.LJIIIZ.getForbiddenRegions();
                        } else {
                            arrayList = new ArrayList<>();
                        }
                        Function2<Integer, Boolean, Unit> function2 = new Function2<Integer, Boolean, Unit>() { // from class: com.bytedance.android.xr.floating.FloatingWindowDetectListener$checkPosition$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Unit invoke(Integer num, Boolean bool) {
                                float leftMargin;
                                float bottomMargin2;
                                int iIntValue = num.intValue();
                                boolean zBooleanValue = bool.booleanValue();
                                if (zBooleanValue) {
                                    leftMargin = ((fLIZIZ - this.LJIIIZ.getRightMargin()) - this.LIZ.getMeasuredWidth()) + measuredWidth2;
                                } else {
                                    leftMargin = this.LJIIIZ.getLeftMargin() - measuredWidth2;
                                }
                                if (this.LJIIIZ.getAdsorptionMode() == AdsorptionMode.FOUR_CORNERS) {
                                    if (z3) {
                                        bottomMargin2 = (this.LJIIIZ.getTopMargin() - measuredHeight2) + C1822370xPk.LIZIZ();
                                    } else {
                                        bottomMargin2 = (((fLIZ - this.LJIIIZ.getBottomMargin()) - this.LIZ.getMeasuredHeight()) + measuredHeight2) - C1822370xPk.LIZ();
                                    }
                                } else {
                                    bottomMargin2 = iIntValue;
                                }
                                XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append("checkPosition, getTargetY callback isRight=");
                                sb.append(zBooleanValue);
                                sb.append(", screenWidth=");
                                sb.append(fLIZIZ);
                                sb.append(", screenHeight=");
                                sb.append(fLIZ);
                                sb.append(", host.x = ");
                                sb.append(this.LIZ.getX());
                                sb.append(", host.measuredWidth=");
                                sb.append(this.LIZ.getMeasuredWidth());
                                sb.append(",host.y = ");
                                sb.append(this.LIZ.getY());
                                sb.append(", host.measuredHeight=");
                                sb.append(this.LIZ.getMeasuredHeight());
                                sb.append(",transX = ");
                                sb.append(leftMargin);
                                sb.append(", transY = ");
                                sb.append(bottomMargin2);
                                xrRtcLogger.LJI("FloatingWindowDetectListener", StringBuilderCache.release(sb));
                                viewPropertyAnimatorAnimate.x(leftMargin);
                                viewPropertyAnimatorAnimate.y(bottomMargin2);
                                viewPropertyAnimatorAnimate.setInterpolator(PathInterpolatorCompat.create(0.15f, 0.12f, 0.0f, 1.0f));
                                viewPropertyAnimatorAnimate.setDuration(300L);
                                ViewPropertyAnimator viewPropertyAnimator = viewPropertyAnimatorAnimate;
                                final C1822400xPn c1822400xPn = this;
                                viewPropertyAnimator.setListener(new Animator.AnimatorListener() { // from class: X.0xPs
                                    public DelegateAnimatorListener _d_p;

                                    @Override // android.animation.Animator.AnimatorListener
                                    public final void onAnimationCancel(Animator animation) {
                                        Intrinsics.checkNotNullParameter(animation, "animation");
                                    }

                                    @Override // android.animation.Animator.AnimatorListener
                                    public final void onAnimationRepeat(Animator animation) {
                                        Intrinsics.checkNotNullParameter(animation, "animation");
                                    }

                                    @Override // android.animation.Animator.AnimatorListener
                                    public final void onAnimationStart(Animator animation) {
                                        Intrinsics.checkNotNullParameter(animation, "animation");
                                    }

                                    @Override // android.animation.Animator.AnimatorListener
                                    public final void onAnimationEnd(Animator animation) {
                                        Intrinsics.checkNotNullParameter(animation, "animation");
                                        C1822400xPn c1822400xPn2 = c1822400xPn;
                                        InterfaceC1822520xPz interfaceC1822520xPz = c1822400xPn2.LJIIJ;
                                        if (interfaceC1822520xPz != null) {
                                            interfaceC1822520xPz.LJIILJJIL(c1822400xPn2.LIZ);
                                        }
                                    }
                                });
                                viewPropertyAnimatorAnimate.start();
                                return Unit.INSTANCE;
                            }
                        };
                        c1822380xPl3.getClass();
                        C1822380xPl.LIZJ(bottomMargin, z2, false, height, arrayList, function2);
                    }
                };
            }
            this.LJIIIIZZ = foldWindowDetectListener;
            foldWindowDetectListener.LJIIJ = this.LJIJI;
            LJ().setOnMoveGestureListener(this.LJIIIIZZ);
            XQContextImpl.LJIIIIZZ().LIZLLL(this.LJIJJ);
            Activity activityLJ = XQContextImpl.LJIIIIZZ().LJ();
            if (activityLJ != null && !this.LIZIZ.getActivityBlackList().contains(activityLJ.getLocalClassName())) {
                if (!this.LIZIZ.getCanUseDialogFragment()) {
                    InterfaceC1819490xL6 interfaceC1819490xL6 = XrHostUtils.LIZ;
                    InterfaceC1817040xH9 interfaceC1817040xH9LJ = XrHostUtils.LJ();
                    if (interfaceC1817040xH9LJ == null || !interfaceC1817040xH9LJ.LJ()) {
                        LIZ((ViewGroup) activityLJ.findViewById(R.id.content), LJ(), this.LJII);
                        return;
                    }
                }
                InterfaceC1819490xL6 interfaceC1819490xL62 = XrHostUtils.LIZ;
                InterfaceC1817040xH9 interfaceC1817040xH9LJ2 = XrHostUtils.LJ();
                if (interfaceC1817040xH9LJ2 != null && (dialogFragmentLIZIZ = interfaceC1817040xH9LJ2.LIZIZ(activityLJ)) != null) {
                    LJIIZILJ(dialogFragmentLIZIZ);
                } else {
                    LIZ((ViewGroup) activityLJ.findViewById(R.id.content), LJ(), this.LJII);
                }
            }
        }
    }

    @Override // com.bytedance.android.xr.floating.IXrFloatWindow
    public final void LJIIL(FragmentActivity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        LIZJ(activity);
    }

    @Override // com.bytedance.android.xr.floating.IXrFloatWindow
    public final void LJIJI(InterfaceC1328140kYb interfaceC1328140kYb) {
        C1328120kYZ c1328120kYZ;
        XrFloatingDisplayView xrFloatingDisplayViewLJ = LJ();
        if ((xrFloatingDisplayViewLJ instanceof C1328120kYZ) && (c1328120kYZ = (C1328120kYZ) xrFloatingDisplayViewLJ) != null) {
            c1328120kYZ.setFloatingWindowStateChangeListener(interfaceC1328140kYb);
        }
    }

    public final void LIZJ(Activity activity) {
        int iHashCode;
        View viewFindViewById;
        Message messageObtainMessage = obtainMessage(1);
        Intrinsics.checkNotNullExpressionValue(messageObtainMessage, "obtainMessage(...)");
        if (activity != null) {
            iHashCode = activity.hashCode();
        } else {
            iHashCode = 0;
        }
        this.LJIIJJI = iHashCode;
        if (activity != null) {
            viewFindViewById = activity.findViewById(R.id.content);
        } else {
            viewFindViewById = null;
        }
        messageObtainMessage.obj = viewFindViewById;
        sendMessage(messageObtainMessage);
    }

    public final void LIZLLL(DialogFragment dialogFragment) {
        View rootView;
        if (this.LJI) {
            XrRtcLogger.LIZ.LJI("XrFloatingWindowView", "dealFragmentStart");
            Message messageObtainMessage = obtainMessage(1);
            Intrinsics.checkNotNullExpressionValue(messageObtainMessage, "obtainMessage(...)");
            View view = dialogFragment.getView();
            if (view != null) {
                rootView = view.getRootView();
            } else {
                rootView = null;
            }
            messageObtainMessage.obj = rootView;
            sendMessage(messageObtainMessage);
        }
    }

    @Override // com.bytedance.android.xr.floating.IXrFloatWindow
    public final void LJFF(DialogFragment fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("hideInnerFloatWindow fragment = ");
        sb.append(fragment.hashCode());
        String strRelease = StringBuilderCache.release(sb);
        XrRtcLogger xrRtcLogger2 = XrRtcLogger.LIZ;
        C1817510xHu c1817510xHu = C1817510xHu.LIZ;
        xrRtcLogger2.LIZLLL(C1817510xHu.LIZIZ(), "XrFloatingWindowView", strRelease);
        if (fragment.hashCode() == this.LJIIL) {
            this.LJIIL = -1;
            this.LJIILIIL = null;
            LIZIZ();
        }
    }

    @Override // com.bytedance.android.xr.floating.IXrFloatWindow
    public final void LJIIZILJ(DialogFragment fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("showInnerFloatWindow fragment = ");
        sb.append(fragment.hashCode());
        sb.append(" currentBindFragmentHashCode ");
        sb.append(this.LJIIL);
        String strRelease = StringBuilderCache.release(sb);
        XrRtcLogger xrRtcLogger2 = XrRtcLogger.LIZ;
        C1817510xHu c1817510xHu = C1817510xHu.LIZ;
        xrRtcLogger2.LIZLLL(C1817510xHu.LIZIZ(), "XrFloatingWindowView", strRelease);
        if (fragment.hashCode() != this.LJIIL) {
            this.LJIIL = fragment.hashCode();
            this.LJIILIIL = new WeakReference<>(fragment);
            LIZLLL(fragment);
        }
    }

    @Override // com.bytedance.android.xr.floating.IXrFloatWindow
    public final void LJIJJ(View view, ViewGroup.LayoutParams layoutParams) {
        Intrinsics.checkNotNullParameter(view, "view");
        XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("addFloatContentView, view = ");
        sb.append(view);
        xrRtcLogger.LIZJ("XrFloatingWindowView", StringBuilderCache.release(sb));
        if (layoutParams == null) {
            layoutParams = new ViewGroup.LayoutParams(-1, -1);
        }
        C1822360xPj.LIZ(view);
        LJ().LJ(view, layoutParams);
    }

    /* JADX WARN: Type inference failed for: r0v13, types: [X.0xPq] */
    /* JADX WARN: Type inference failed for: r0v14, types: [X.0xPp] */
    public XrFloatingWindowView(Context context, XrFloatingWindowParam params) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(params, "params");
        this.LIZ = context;
        this.LIZIZ = params;
        this.LJFF = LazyKt__LazyJVMKt.lazy(new ALambdaS867S0100000_36(this, 79));
        this.LJII = true;
        this.LJIIIZ = new CopyOnWriteArrayList<>();
        this.LJIIJJI = -1;
        this.LJIIL = -1;
        this.LJIILJJIL = VideoWindowPreviewConfig$VideoWindowPreviewRegion.REGION_FOUR;
        this.LJIILLIIL = 1.0f;
        this.LJIIZILJ = 1.0f;
        this.LJIILLIIL = params.getZoomMinScale();
        this.LJIIZILJ = params.getZoomMaxScale();
        final Looper looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper();
        TransmitHandler transmitHandler = new TransmitHandler(looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper) { // from class: X.0xPo
            @Override // android.os.Handler
            public final void handleMessage(Message message) {
                try {
                    StackCarrier.replay(message);
                    LJI(message);
                } finally {
                    StackCarrier.restore();
                }
            }

            public final void LJI(Message msg) {
                ViewGroup viewGroup;
                boolean z;
                XrFloatingWindowView xrFloatingWindowView;
                C1815130xE4 c1815130xE4;
                VideoWindowPreviewConfig$VideoWindowPreviewRegion videoWindowPreviewConfig$VideoWindowPreviewRegion;
                boolean z2;
                int iLJI;
                int width;
                int iLJI2;
                Intrinsics.checkNotNullParameter(msg, "msg");
                int i = msg.what;
                if (i != 1) {
                    if (i == 2) {
                        if (this.r.LJI && (c1815130xE4 = (xrFloatingWindowView = this.r).LJIIJ) != null) {
                            int width2 = xrFloatingWindowView.LJ().getWidth();
                            int height = xrFloatingWindowView.LJ().getHeight();
                            xrFloatingWindowView.LJ().setWidth(c1815130xE4.LIZ);
                            xrFloatingWindowView.LJ().setHeight(c1815130xE4.LIZIZ);
                            if (xrFloatingWindowView.LIZIZ.getSupportZoom()) {
                                xrFloatingWindowView.LJ().requestLayout();
                                xrFloatingWindowView.LJ().setScaleX(c1815130xE4.LJ);
                                xrFloatingWindowView.LJ().setScaleY(c1815130xE4.LJ);
                            } else {
                                if (xrFloatingWindowView.LJ().getParent() == null) {
                                    return;
                                }
                                Object parent = xrFloatingWindowView.LJ().getParent();
                                Intrinsics.checkNotNull(parent, "null cannot be cast to non-null type android.view.ViewGroup");
                                int width3 = ((View) parent).getWidth();
                                int x = (int) (xrFloatingWindowView.LJ().getX() + (width2 / 2));
                                int i2 = width3 / 2;
                                if (x == i2) {
                                    videoWindowPreviewConfig$VideoWindowPreviewRegion = xrFloatingWindowView.LJIILJJIL;
                                } else if (xrFloatingWindowView.LJ().getX() + (height / 2) < i2) {
                                    videoWindowPreviewConfig$VideoWindowPreviewRegion = VideoWindowPreviewConfig$VideoWindowPreviewRegion.REGION_ONE;
                                } else {
                                    videoWindowPreviewConfig$VideoWindowPreviewRegion = VideoWindowPreviewConfig$VideoWindowPreviewRegion.REGION_FOUR;
                                }
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append("MSG_UPDATE_SIZE --> parentWidth = ");
                                sb.append(width3);
                                sb.append(", triggerLeft = ");
                                if (((int) (xrFloatingWindowView.LJ().getX() + (c1815130xE4.LIZ / 2))) < i2) {
                                    z2 = true;
                                } else {
                                    z2 = false;
                                }
                                sb.append(z2);
                                sb.append(", rootView.translationX = ");
                                sb.append(xrFloatingWindowView.LJ().getTranslationX());
                                sb.append(", it.width = ");
                                sb.append(c1815130xE4.LIZ);
                                sb.append(", rootView.width = ");
                                sb.append(xrFloatingWindowView.LJ().getWidth());
                                sb.append(", lastRegion = ");
                                sb.append(videoWindowPreviewConfig$VideoWindowPreviewRegion);
                                sb.append(", mLastRegion = ");
                                sb.append(xrFloatingWindowView.LJIILJJIL);
                                StringBuilderCache.release(sb);
                                xrFloatingWindowView.LJIILJJIL = videoWindowPreviewConfig$VideoWindowPreviewRegion;
                                AbstractC1822440xPr abstractC1822440xPr = xrFloatingWindowView.LJIIIIZZ;
                                if (abstractC1822440xPr != null) {
                                    abstractC1822440xPr.LJIILL();
                                }
                                C1815130xE4 c1815130xE42 = xrFloatingWindowView.LJIIJ;
                                if (c1815130xE42 != null) {
                                    int i3 = C1822320xPf.LIZ[videoWindowPreviewConfig$VideoWindowPreviewRegion.ordinal()];
                                    if (i3 != 1) {
                                        if (i3 != 2) {
                                            iLJI = c1815130xE4.LIZJ;
                                        } else {
                                            if (Math.abs(xrFloatingWindowView.LJ().getFoldPercent()) >= 1.0f) {
                                                Object parent2 = xrFloatingWindowView.LJ().getParent();
                                                Intrinsics.checkNotNull(parent2, "null cannot be cast to non-null type android.view.ViewGroup");
                                                width = ((View) parent2).getWidth();
                                                iLJI2 = xrFloatingWindowView.LJ().LJI(true);
                                            } else {
                                                Object parent3 = xrFloatingWindowView.LJ().getParent();
                                                Intrinsics.checkNotNull(parent3, "null cannot be cast to non-null type android.view.ViewGroup");
                                                width = ((View) parent3).getWidth();
                                                iLJI2 = c1815130xE4.LIZ;
                                            }
                                            iLJI = width - iLJI2;
                                        }
                                    } else if (Math.abs(xrFloatingWindowView.LJ().getFoldPercent()) >= 1.0f) {
                                        iLJI = (-c1815130xE4.LIZ) + xrFloatingWindowView.LJ().LJI(false);
                                    } else {
                                        iLJI = 0;
                                    }
                                    c1815130xE42.LIZJ = iLJI;
                                    xrFloatingWindowView.LJ().setTranslationX(c1815130xE42.LIZJ);
                                }
                            }
                        }
                        this.r.LJIILL = false;
                        return;
                    }
                    return;
                }
                Object obj = msg.obj;
                if (obj instanceof ViewGroup) {
                    viewGroup = (ViewGroup) obj;
                } else {
                    viewGroup = null;
                }
                if (!this.r.LJI || viewGroup == null) {
                    return;
                }
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("MSG_NEW_LIFE_CYCLE containerView != null ");
                sb2.append(true);
                sb2.append(", rootView != null ");
                if (this.r.LJ() != null) {
                    z = true;
                } else {
                    z = false;
                }
                sb2.append(z);
                StringBuilderCache.release(sb2);
                if (!this.r.LJII) {
                    C1822360xPj.LIZ(this.r.LJ());
                    XrFloatingWindowView xrFloatingWindowView2 = this.r;
                    xrFloatingWindowView2.LIZ(viewGroup, xrFloatingWindowView2.LJ(), false);
                } else {
                    XrFloatingWindowView xrFloatingWindowView3 = this.r;
                    xrFloatingWindowView3.LIZ(viewGroup, xrFloatingWindowView3.LJ(), true);
                }
            }
        };
        QmiHandler.setName2(transmitHandler, "XrFloatingWindowView_<init>_mainHandler");
        this.LJIJ = (HandlerC1822410xPo) transmitHandler;
        this.LJIJI = new InterfaceC1822520xPz() { // from class: X.0xPq
            @Override // X.InterfaceC1822520xPz
            public final void isAnimating() {
            }

            @Override // X.InterfaceC1822520xPz
            public final void LJIILIIL(View host) {
                Intrinsics.checkNotNullParameter(host, "host");
                XrFloatingWindowView xrFloatingWindowView = this.LIZ;
                if (xrFloatingWindowView.LIZJ) {
                    xrFloatingWindowView.LJ = true;
                }
            }

            @Override // X.InterfaceC1822520xPz
            public final void LJIILJJIL(View host) {
                Intrinsics.checkNotNullParameter(host, "host");
                C1815130xE4 c1815130xE4 = this.LIZ.LJIIJ;
                if (c1815130xE4 != null) {
                    c1815130xE4.LIZJ = (int) host.getTranslationX();
                }
                C1815130xE4 c1815130xE42 = this.LIZ.LJIIJ;
                if (c1815130xE42 != null) {
                    c1815130xE42.LIZLLL = (int) host.getTranslationY();
                }
            }

            @Override // X.InterfaceC1822520xPz
            public final void LJIILL(View host, VideoWindowPreviewConfig$VideoWindowPreviewRegion regionHorizontal, VideoWindowPreviewConfig$VideoWindowPreviewRegion regionVertical, VideoWindowPreviewConfig$GestureType gestureType) {
                Intrinsics.checkNotNullParameter(host, "host");
                Intrinsics.checkNotNullParameter(regionHorizontal, "regionHorizontal");
                Intrinsics.checkNotNullParameter(regionVertical, "regionVertical");
                Intrinsics.checkNotNullParameter(gestureType, "gestureType");
                this.LIZ.LJIILJJIL = regionHorizontal;
            }
        };
        this.LJIJJ = new Application.ActivityLifecycleCallbacks() { // from class: X.0xPp
            @Override // android.app.Application.ActivityLifecycleCallbacks
            public final void onActivityCreated(Activity activity, Bundle bundle) {
                Intrinsics.checkNotNullParameter(activity, "activity");
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public final void onActivityDestroyed(Activity activity) {
                Intrinsics.checkNotNullParameter(activity, "activity");
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public final void onActivityPaused(Activity activity) {
                Intrinsics.checkNotNullParameter(activity, "activity");
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public final void onActivitySaveInstanceState(Activity activity, Bundle outState) {
                Intrinsics.checkNotNullParameter(activity, "activity");
                Intrinsics.checkNotNullParameter(outState, "outState");
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public final void onActivityStarted(Activity activity) {
                Intrinsics.checkNotNullParameter(activity, "activity");
                XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onActivityStarted activity = ");
                sb.append(activity.hashCode());
                sb.append(", currentBindActivityHashCode = ");
                sb.append(this.a.LJIIJJI);
                xrRtcLogger.LJI("XrFloatingWindowView", StringBuilderCache.release(sb));
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public final void onActivityStopped(Activity activity) {
                Intrinsics.checkNotNullParameter(activity, "activity");
                XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onActivityStopped activity = ");
                sb.append(activity.hashCode());
                sb.append(", currentBindActivityHashCode = ");
                sb.append(this.a.LJIIJJI);
                xrRtcLogger.LJI("XrFloatingWindowView", StringBuilderCache.release(sb));
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public final void onActivityResumed(Activity activity) {
                int iHashCode;
                WeakReference<DialogFragment> weakReference;
                DialogFragment dialogFragment;
                DialogFragment dialogFragmentLIZIZ;
                Intrinsics.checkNotNullParameter(activity, "activity");
                Activity activityLJ = XQContextImpl.LJIIIIZZ().LJ();
                if (ExternalIMServiceImpl.createIIMServicebyMonsterPlugin(false).getUtilService().isImNotAttachXrFloatingWindowActivity(activity)) {
                    XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("onActivityResumed return directly activity = ");
                    sb.append(activity.hashCode());
                    sb.append(", realActivity: ");
                    sb.append(activityLJ);
                    xrRtcLogger.LJI("XrFloatingWindowView", StringBuilderCache.release(sb));
                    return;
                }
                XrRtcLogger xrRtcLogger2 = XrRtcLogger.LIZ;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("onActivityResumed activity = ");
                sb2.append(activity.hashCode());
                sb2.append(", realActivity: ");
                sb2.append(activityLJ);
                sb2.append(" currentBindActivityHashCode = ");
                sb2.append(this.a.LJIIJJI);
                xrRtcLogger2.LJI("XrFloatingWindowView", StringBuilderCache.release(sb2));
                IXrAppEnvApi iXrAppEnvApiLIZ = XrAppEnvImpl.LIZ();
                if (this.a.LIZIZ.getActivityBlackList().contains(activity.getLocalClassName())) {
                    C1822360xPj.LIZ(this.a.LJ());
                    return;
                }
                int i = this.a.LJIIJJI;
                if (activityLJ != null) {
                    iHashCode = activityLJ.hashCode();
                } else {
                    iHashCode = 0;
                }
                if (i != iHashCode) {
                    if (iXrAppEnvApiLIZ.LJIIJ()) {
                        return;
                    }
                    InterfaceC1819490xL6 interfaceC1819490xL6 = XrHostUtils.LIZ;
                    InterfaceC1817040xH9 interfaceC1817040xH9LJ = XrHostUtils.LJ();
                    if (interfaceC1817040xH9LJ != null && interfaceC1817040xH9LJ.LJ()) {
                        InterfaceC1817040xH9 interfaceC1817040xH9LJ2 = XrHostUtils.LJ();
                        if (interfaceC1817040xH9LJ2 != null && (dialogFragmentLIZIZ = interfaceC1817040xH9LJ2.LIZIZ(activityLJ)) != null) {
                            this.a.LJIIL = -1;
                            this.a.LJIIZILJ(dialogFragmentLIZIZ);
                            return;
                        } else {
                            this.a.LIZIZ();
                            return;
                        }
                    }
                    this.a.LIZIZ();
                    return;
                }
                XrFloatingWindowView xrFloatingWindowView = this.a;
                if (xrFloatingWindowView.LJIIL != -1 && (weakReference = xrFloatingWindowView.LJIILIIL) != null && (dialogFragment = weakReference.get()) != null) {
                    this.a.LIZLLL(dialogFragment);
                }
            }
        };
    }

    @Override // com.bytedance.android.xr.floating.IXrFloatWindow
    public void onFloatingUiEvent(int i, Object obj, String str) {
        AbstractC1822440xPr abstractC1822440xPr;
        float zoomMaxScale;
        XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onFloatingUiEvent, event = ");
        sb.append(i);
        sb.append(", extra = ");
        sb.append(obj);
        xrRtcLogger.LIZJ("XrFloatingWindowView", StringBuilderCache.release(sb));
        if (i == IXrFloatWindow.FloatingUIEvent.UPDATE_SIZE.getValue()) {
            if (!(obj instanceof XrFloatingWindowParam)) {
                return;
            }
            this.LJIILL = true;
            C1815130xE4 c1815130xE4 = this.LJIIJ;
            if (c1815130xE4 != null) {
                c1815130xE4.LIZ = ((XrFloatingWindowParam) obj).getWindowWidth();
            }
            C1815130xE4 c1815130xE42 = this.LJIIJ;
            if (c1815130xE42 != null) {
                c1815130xE42.LIZIZ = ((XrFloatingWindowParam) obj).getWindowHeight();
            }
            float scaleX = LJ().getScaleX();
            if (this.LJIIZILJ - this.LJIILLIIL == 0.0f) {
                zoomMaxScale = 1.0f;
            } else {
                XrFloatingWindowParam xrFloatingWindowParam = (XrFloatingWindowParam) obj;
                float zoomMinScale = xrFloatingWindowParam.getZoomMinScale();
                float f = this.LJIILLIIL;
                zoomMaxScale = (((scaleX - f) / (this.LJIIZILJ - f)) * (xrFloatingWindowParam.getZoomMaxScale() - xrFloatingWindowParam.getZoomMinScale())) + zoomMinScale;
            }
            XrFloatingWindowParam xrFloatingWindowParam2 = (XrFloatingWindowParam) obj;
            this.LJIILLIIL = xrFloatingWindowParam2.getZoomMinScale();
            this.LJIIZILJ = xrFloatingWindowParam2.getZoomMaxScale();
            C1815130xE4 c1815130xE43 = this.LJIIJ;
            if (c1815130xE43 != null) {
                c1815130xE43.LJ = zoomMaxScale;
            }
            Message messageObtainMessage = obtainMessage(2);
            Intrinsics.checkNotNullExpressionValue(messageObtainMessage, "obtainMessage(...)");
            messageObtainMessage.obj = LJ().getParent();
            sendMessage(messageObtainMessage);
            return;
        }
        if (i == IXrFloatWindow.FloatingUIEvent.UPDATE_FORBID_REGIONS.getValue()) {
            LJ().setLastTouchX(0);
            LJ().setLastTouchY(0);
            if (!(obj instanceof List)) {
                return;
            }
            List<XrForbiddenRegion> list = (List) obj;
            if (list.isEmpty()) {
                this.LIZIZ.setForbiddenRegions(new ArrayList());
                AbstractC1822440xPr abstractC1822440xPr2 = this.LJIIIIZZ;
                if (abstractC1822440xPr2 != null) {
                    abstractC1822440xPr2.LJIILLIIL(null, false);
                    return;
                }
                return;
            }
            if (list.get(0) instanceof XrForbiddenRegion) {
                this.LIZIZ.setForbiddenRegions(list);
                AbstractC1822440xPr abstractC1822440xPr3 = this.LJIIIIZZ;
                if (abstractC1822440xPr3 != null) {
                    abstractC1822440xPr3.LJIILLIIL(null, false);
                    return;
                }
                return;
            }
            return;
        }
        if (i != IXrFloatWindow.FloatingUIEvent.UPDATE_POSITION_FOR_KEYBOARD.getValue() || !(obj instanceof Pair)) {
            return;
        }
        Pair pair = (Pair) obj;
        if ((pair.getFirst() instanceof Boolean) && Intrinsics.areEqual(pair.getFirst(), Boolean.TRUE)) {
            this.LIZJ = true;
            C1815130xE4 c1815130xE44 = this.LJIIJ;
            if (c1815130xE44 != null) {
                int bottomMargin = c1815130xE44.LIZLLL;
                C1822380xPl c1822380xPl = C1822380xPl.LIZ;
                Context context = this.LIZ;
                c1822380xPl.getClass();
                float fLIZ = C1822380xPl.LIZ(context);
                if (bottomMargin < 0) {
                    bottomMargin = this.LIZIZ.getTopMargin();
                } else if (bottomMargin > fLIZ - this.LIZIZ.getBottomMargin()) {
                    bottomMargin = (int) (fLIZ - this.LIZIZ.getBottomMargin());
                }
                float windowHeight = (fLIZ - bottomMargin) - this.LIZIZ.getWindowHeight();
                if (pair.getSecond() instanceof Integer) {
                    Intrinsics.checkNotNull(pair.getSecond(), "null cannot be cast to non-null type kotlin.Int");
                    if (windowHeight < ((Integer) r1).intValue()) {
                        this.LIZLLL = true;
                        AbstractC1822440xPr abstractC1822440xPr4 = this.LJIIIIZZ;
                        if (abstractC1822440xPr4 != null) {
                            abstractC1822440xPr4.LJIJ();
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            }
            return;
        }
        this.LIZJ = false;
        if (this.LIZLLL && !this.LJ && (abstractC1822440xPr = this.LJIIIIZZ) != null) {
            abstractC1822440xPr.LJIJI();
        }
        this.LIZLLL = false;
        this.LJ = false;
    }

    /* JADX WARN: Removed duplicated region for block: B:54:0x014e  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0170  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x01b8  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x01d0  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZ(android.view.ViewGroup r12, com.bytedance.android.xr.floating.XrFloatingWindowView.XrFloatingDisplayView r13, boolean r14) {
        /*
            Method dump skipped, instructions count: 646
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.xr.floating.XrFloatingWindowView.LIZ(android.view.ViewGroup, com.bytedance.android.xr.floating.XrFloatingWindowView$XrFloatingDisplayView, boolean):void");
    }
}
