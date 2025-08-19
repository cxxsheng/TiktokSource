package com.bytedance.android.xr.floating;

import X.C1814120xCR;
import X.C1815130xE4;
import X.C1815230xEE;
import X.C1820910xNO;
import X.C1822360xPj;
import X.C1822370xPk;
import X.C1822380xPl;
import X.C1822640xQB;
import X.C19590911e4;
import X.InterfaceC1328140kYb;
import X.InterfaceC1819490xL6;
import X.InterfaceC1823710xRu;
import X.RunnableC1823630xRm;
import X.RunnableC1823640xRn;
import X.ViewTreeObserverOnGlobalLayoutListenerC1328150kYc;
import Y.AUListenerS220S0100000_36;
import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.content.Context;
import android.os.Build;
import android.view.ScaleGestureDetector;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.FrameLayout;
import androidx.core.view.animation.PathInterpolatorCompat;
import androidx.dynamicanimation.animation.FloatPropertyCompat;
import androidx.dynamicanimation.animation.SpringAnimation;
import androidx.dynamicanimation.animation.SpringForce;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.android.xferrari.context.XQContext;
import com.bytedance.android.xr.floating.IXrFloatWindow;
import com.bytedance.android.xr.floating.XrFloatingWindow;
import com.bytedance.android.xr.log.XrRtcLogger;
import com.bytedance.android.xr.utils.XrDeviceUtils;
import com.bytedance.android.xr.utils.XrHostUtils;
import com.bytedance.android.xr.xrsdk_api.base.permission.PermissionRequestCallback;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.helios.statichook.window.WindowViewHook;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes31.dex */
public final class XrFloatingWindow implements IXrFloatWindow {
    public final Context LIZ;
    public final XrFloatingWindowParam LIZIZ;
    public final CopyOnWriteArrayList<InterfaceC1823710xRu> LIZJ;
    public WindowManager.LayoutParams LIZLLL;
    public final FrameLayout LJ;
    public final ControllerView LJFF;
    public WindowManager.LayoutParams LJI;
    public boolean LJII;
    public boolean LJIIIIZZ;
    public boolean LJIIIZ;
    public boolean LJIIJ;
    public boolean LJIIJJI;
    public boolean LJIIL;
    public boolean LJIILIIL;
    public float LJIILJJIL;
    public float LJIILL;
    public final Lazy LJIILLIIL;
    public final RunnableC1823640xRn LJIIZILJ;
    public volatile boolean LJIJ;
    public final RunnableC1823630xRm LJIJI;
    public final Lazy LJIJJ;
    public final AUListenerS220S0100000_36 LJIJJLI;
    public final AUListenerS220S0100000_36 LJIL;
    public final AUListenerS220S0100000_36 LJJ;
    public final AUListenerS220S0100000_36 LJJI;
    public int LJJIFFI;
    public int LJJII;

    @Override // com.bytedance.android.xr.floating.IXrFloatWindow
    public final void LJFF(DialogFragment fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
    }

    @Override // com.bytedance.android.xr.floating.IXrFloatWindow
    public final void LJIIL(FragmentActivity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
    }

    @Override // com.bytedance.android.xr.floating.IXrFloatWindow
    public final void LJIIZILJ(DialogFragment fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
    }

    public final class ControllerView extends FrameLayout {
        public float a;
        public float b;
        public float c;
        public boolean d;
        public long e;
        public long f;
        public float g;
        public boolean h;
        public boolean i;
        public float j;
        public AnimatorSet k;
        public final ScaleGestureDetector l;

        /* renamed from: m, reason: collision with root package name */
        public final /* synthetic */ XrFloatingWindow f7377m;

        public final float getDegree() {
            return this.g;
        }

        public final boolean getHasScale() {
            return this.h;
        }

        public final long getLastSingleClickTime() {
            return this.f;
        }

        public final AnimatorSet getMoveToBoundsAnimator() {
            return this.k;
        }

        public final boolean getMoving() {
            return this.d;
        }

        public final long getStartTime() {
            return this.e;
        }

        public final float getStartX() {
            return this.b;
        }

        public final float getStartY() {
            return this.c;
        }

        public final float getTouchSlop() {
            return this.a;
        }

        public final boolean getUseTwoPointerMove() {
            return this.i;
        }

        public final void setDegree(float f) {
            this.g = f;
        }

        public final void setHasScale(boolean z) {
            this.h = z;
        }

        public final void setLastSingleClickTime(long j) {
            this.f = j;
        }

        public final void setMoveToBoundsAnimator(AnimatorSet animatorSet) {
            this.k = animatorSet;
        }

        public final void setMoving(boolean z) {
            this.d = z;
        }

        public final void setStartTime(long j) {
            this.e = j;
        }

        public final void setStartX(float f) {
            this.b = f;
        }

        public final void setStartY(float f) {
            this.c = f;
        }

        public final void setTouchSlop(float f) {
            this.a = f;
        }

        public final void setUseTwoPointerMove(boolean z) {
            this.i = z;
        }

        /* JADX WARN: Removed duplicated region for block: B:22:0x00a7  */
        /* JADX WARN: Removed duplicated region for block: B:66:0x01cc  */
        @Override // android.view.View
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final boolean onTouchEvent(android.view.MotionEvent r19) throws java.lang.IllegalAccessException, java.lang.NoSuchFieldException, java.lang.SecurityException, java.lang.IllegalArgumentException {
            /*
                Method dump skipped, instructions count: 854
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.xr.floating.XrFloatingWindow.ControllerView.onTouchEvent(android.view.MotionEvent):boolean");
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ControllerView(final XrFloatingWindow xrFloatingWindow, Context context) {
            super(context);
            Intrinsics.checkNotNullParameter(context, "context");
            this.f7377m = xrFloatingWindow;
            this.j = 1.0f;
            this.a = ViewConfiguration.get(context).getScaledTouchSlop();
            this.l = new ScaleGestureDetector(context, new ScaleGestureDetector.SimpleOnScaleGestureListener() { // from class: X.0xRr
                @Override // android.view.ScaleGestureDetector.SimpleOnScaleGestureListener, android.view.ScaleGestureDetector.OnScaleGestureListener
                public final boolean onScale(ScaleGestureDetector detector) {
                    Intrinsics.checkNotNullParameter(detector, "detector");
                    if (xrFloatingWindow.LJIIL) {
                        XrRtcLogger.LIZ.LJI("XrFloatingWindow", "ControllerView useTwoPointerMove false");
                        return false;
                    }
                    this.setHasScale(true);
                    this.j *= detector.getScaleFactor();
                    XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("ControllerView mScaleFactor =");
                    sb.append(this.j);
                    sb.append(", detector.scaleFactor =");
                    sb.append(detector.getScaleFactor());
                    xrRtcLogger.LJI("XrFloatingWindow", StringBuilderCache.release(sb));
                    float zoomMinScale = xrFloatingWindow.LIZIZ.getZoomMinScale() * 0.85f;
                    float zoomMaxScale = xrFloatingWindow.LIZIZ.getZoomMaxScale() * 1.25f;
                    XrFloatingWindow.ControllerView controllerView = this;
                    controllerView.j = Math.max(zoomMinScale, Math.min(controllerView.j, zoomMaxScale));
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("ControllerView mScaleFactor =");
                    sb2.append(this.j);
                    xrRtcLogger.LJI("XrFloatingWindow", StringBuilderCache.release(sb2));
                    xrFloatingWindow.LIZJ().setScaleX(this.j);
                    xrFloatingWindow.LIZJ().setScaleY(this.j);
                    return true;
                }
            });
        }

        public final void LIZIZ(float f, FloatingView floatingView) {
            SpringForce springForce = new SpringForce();
            springForce.setDampingRatio(0.75f);
            springForce.setStiffness(1000.0f);
            SpringAnimation springAnimation = new SpringAnimation(floatingView, (FloatPropertyCompat<FloatingView>) new FloatPropertyCompat<View>() { // from class: X.0xRs
                {
                    super("scale");
                }

                @Override // androidx.dynamicanimation.animation.FloatPropertyCompat
                public final float getValue(View view) {
                    View view2 = view;
                    if (view2 != null) {
                        return view2.getScaleX();
                    }
                    return 1.0f;
                }

                @Override // androidx.dynamicanimation.animation.FloatPropertyCompat
                public final void setValue(View view, float f2) {
                    View view2 = view;
                    if (view2 != null) {
                        view2.setScaleX(f2);
                        view2.setScaleY(f2);
                    }
                    this.LIZ.j = f2;
                }
            });
            springForce.setFinalPosition(f);
            springAnimation.setSpring(springForce);
            springAnimation.setMinimumVisibleChange(0.1f);
            springAnimation.setStartVelocity(0.0f);
            springAnimation.start();
        }

        public static void LIZ(ControllerView controllerView, boolean z, Float f, int i) {
            float scaleY;
            float scaleX;
            float scaleX2;
            float scaleY2;
            boolean z2;
            boolean z3;
            float leftMargin;
            float bottomMargin;
            final float leftMargin2;
            final float bottomMargin2;
            final Float f2 = f;
            if ((i & 1) != 0) {
                z = false;
            }
            if ((i & 2) != 0) {
                f2 = null;
            }
            controllerView.getClass();
            XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("checkPositionForZoom, floatingView.scaleX=");
            sb.append(controllerView.f7377m.LIZJ().getScaleX());
            xrRtcLogger.LJI("XrFloatingWindow", StringBuilderCache.release(sb));
            float x = controllerView.f7377m.LIZJ().getX();
            float y = controllerView.f7377m.LIZJ().getY();
            float f3 = 2;
            float measuredWidth = ((controllerView.f7377m.LIZJ().getMeasuredWidth() + x) + x) / f3;
            float measuredHeight = ((controllerView.f7377m.LIZJ().getMeasuredHeight() + y) + y) / f3;
            Context context = controllerView.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            int iLIZJ = C1822360xPj.LIZJ(context);
            Context context2 = controllerView.getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
            int iLIZIZ = C1822360xPj.LIZIZ(context2);
            float f4 = 1;
            if (f2 != null) {
                scaleY = f2.floatValue();
            } else {
                scaleY = controllerView.f7377m.LIZJ().getScaleY();
            }
            float measuredHeight2 = ((f4 - scaleY) * controllerView.f7377m.LIZJ().getMeasuredHeight()) / f3;
            if (f2 != null) {
                scaleX = f2.floatValue();
            } else {
                scaleX = controllerView.f7377m.LIZJ().getScaleX();
            }
            float measuredWidth2 = ((f4 - scaleX) * controllerView.f7377m.LIZJ().getMeasuredWidth()) / f3;
            float f5 = x + measuredWidth2;
            float measuredWidth3 = controllerView.f7377m.LIZJ().getMeasuredWidth();
            if (f2 != null) {
                scaleX2 = f2.floatValue();
            } else {
                scaleX2 = controllerView.f7377m.LIZJ().getScaleX();
            }
            float f6 = (measuredWidth3 * scaleX2) + f5;
            float f7 = y + measuredHeight2;
            float measuredHeight3 = controllerView.f7377m.LIZJ().getMeasuredHeight();
            if (f2 != null) {
                scaleY2 = f2.floatValue();
            } else {
                scaleY2 = controllerView.f7377m.LIZJ().getScaleY();
            }
            float f8 = (measuredHeight3 * scaleY2) + f7;
            if (controllerView.f7377m.LIZIZ.getSupportAdsorption()) {
                if (z) {
                    z2 = controllerView.f7377m.LJII;
                } else if (measuredWidth >= iLIZJ / 2.0f) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                XrFloatingWindow xrFloatingWindow = controllerView.f7377m;
                xrFloatingWindow.LJII = z2;
                if (measuredHeight <= iLIZIZ / 2.0f) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                xrFloatingWindow.LJIIIIZZ = z3;
                if (z2) {
                    leftMargin = ((iLIZJ - xrFloatingWindow.LIZIZ.getRightMargin()) - controllerView.f7377m.LIZJ().getMeasuredWidth()) + measuredWidth2;
                } else {
                    leftMargin = xrFloatingWindow.LIZIZ.getLeftMargin() - measuredWidth2;
                }
                if (controllerView.f7377m.LJIIIIZZ) {
                    bottomMargin = (r4.LIZIZ.getTopMargin() - measuredHeight2) + C1822370xPk.LIZIZ();
                } else {
                    bottomMargin = (((iLIZIZ - r4.LIZIZ.getBottomMargin()) - controllerView.f7377m.LIZJ().getMeasuredHeight()) + measuredHeight2) - C1822370xPk.LIZ();
                }
                if (z2) {
                    leftMargin2 = ((iLIZJ - controllerView.f7377m.LIZIZ.getRightMargin()) - controllerView.f7377m.LIZJ().getMeasuredWidth()) + (measuredWidth2 * f3);
                } else {
                    leftMargin2 = controllerView.f7377m.LIZIZ.getLeftMargin();
                }
                if (controllerView.f7377m.LJIIIIZZ) {
                    bottomMargin2 = r1.LIZIZ.getTopMargin() + C1822370xPk.LIZIZ();
                } else {
                    bottomMargin2 = (((iLIZIZ - r1.LIZIZ.getBottomMargin()) - controllerView.f7377m.LIZJ().getMeasuredHeight()) + (f3 * measuredHeight2)) - C1822370xPk.LIZ();
                }
                controllerView.k = new AnimatorSet();
                ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(controllerView.f7377m.LIZJ().getX(), leftMargin);
                valueAnimatorOfFloat.addUpdateListener(controllerView.f7377m.LJIL);
                AnimatorSet animatorSet = controllerView.k;
                if (animatorSet != null) {
                    animatorSet.playTogether(valueAnimatorOfFloat);
                }
                ValueAnimator valueAnimatorOfFloat2 = ValueAnimator.ofFloat(controllerView.f7377m.LIZJ().getY(), bottomMargin);
                valueAnimatorOfFloat2.addUpdateListener(controllerView.f7377m.LJJI);
                AnimatorSet animatorSet2 = controllerView.k;
                if (animatorSet2 != null) {
                    animatorSet2.playTogether(valueAnimatorOfFloat2);
                }
                AnimatorSet animatorSet3 = controllerView.k;
                if (animatorSet3 != null) {
                    final XrFloatingWindow xrFloatingWindow2 = controllerView.f7377m;
                    TimonTransmit.android_animation_Animator_addListener(animatorSet3, new Animator.AnimatorListener() { // from class: X.0xRp
                        public DelegateAnimatorListener _d_p;

                        @Override // android.animation.Animator.AnimatorListener
                        public final void onAnimationRepeat(Animator animation) {
                            Intrinsics.checkNotNullParameter(animation, "animation");
                        }

                        @Override // android.animation.Animator.AnimatorListener
                        public final void onAnimationStart(Animator animation) {
                            Intrinsics.checkNotNullParameter(animation, "animation");
                        }

                        @Override // android.animation.Animator.AnimatorListener
                        public final void onAnimationCancel(Animator animation) {
                            float scaleY3;
                            float scaleX3;
                            Intrinsics.checkNotNullParameter(animation, "animation");
                            XrFloatingWindow xrFloatingWindow3 = xrFloatingWindow2;
                            WindowManager.LayoutParams layoutParams = xrFloatingWindow3.LJI;
                            if (layoutParams != null) {
                                float measuredWidth4 = xrFloatingWindow3.LIZJ().getMeasuredWidth();
                                Float f9 = f2;
                                if (f9 != null) {
                                    scaleX3 = f9.floatValue();
                                } else {
                                    scaleX3 = xrFloatingWindow2.LIZJ().getScaleX();
                                }
                                layoutParams.width = (int) (measuredWidth4 * scaleX3);
                            }
                            XrFloatingWindow xrFloatingWindow4 = xrFloatingWindow2;
                            WindowManager.LayoutParams layoutParams2 = xrFloatingWindow4.LJI;
                            if (layoutParams2 != null) {
                                float measuredHeight4 = xrFloatingWindow4.LIZJ().getMeasuredHeight();
                                Float f10 = f2;
                                if (f10 != null) {
                                    scaleY3 = f10.floatValue();
                                } else {
                                    scaleY3 = xrFloatingWindow2.LIZJ().getScaleY();
                                }
                                layoutParams2.height = (int) (measuredHeight4 * scaleY3);
                            }
                            XrFloatingWindow xrFloatingWindow5 = xrFloatingWindow2;
                            WindowManager.LayoutParams layoutParams3 = xrFloatingWindow5.LJI;
                            if (layoutParams3 != null) {
                                layoutParams3.x = (int) leftMargin2;
                                layoutParams3.y = (int) bottomMargin2;
                            }
                            WindowManager windowManagerLIZLLL = xrFloatingWindow5.LIZLLL();
                            XrFloatingWindow xrFloatingWindow6 = xrFloatingWindow2;
                            windowManagerLIZLLL.updateViewLayout(xrFloatingWindow6.LJFF, xrFloatingWindow6.LJI);
                        }

                        @Override // android.animation.Animator.AnimatorListener
                        public final void onAnimationEnd(Animator animation) {
                            float scaleY3;
                            float scaleX3;
                            Intrinsics.checkNotNullParameter(animation, "animation");
                            XrFloatingWindow xrFloatingWindow3 = xrFloatingWindow2;
                            WindowManager.LayoutParams layoutParams = xrFloatingWindow3.LJI;
                            if (layoutParams != null) {
                                float measuredWidth4 = xrFloatingWindow3.LIZJ().getMeasuredWidth();
                                Float f9 = f2;
                                if (f9 != null) {
                                    scaleX3 = f9.floatValue();
                                } else {
                                    scaleX3 = xrFloatingWindow2.LIZJ().getScaleX();
                                }
                                layoutParams.width = (int) (measuredWidth4 * scaleX3);
                            }
                            XrFloatingWindow xrFloatingWindow4 = xrFloatingWindow2;
                            WindowManager.LayoutParams layoutParams2 = xrFloatingWindow4.LJI;
                            if (layoutParams2 != null) {
                                float measuredHeight4 = xrFloatingWindow4.LIZJ().getMeasuredHeight();
                                Float f10 = f2;
                                if (f10 != null) {
                                    scaleY3 = f10.floatValue();
                                } else {
                                    scaleY3 = xrFloatingWindow2.LIZJ().getScaleY();
                                }
                                layoutParams2.height = (int) (measuredHeight4 * scaleY3);
                            }
                            XrFloatingWindow xrFloatingWindow5 = xrFloatingWindow2;
                            WindowManager.LayoutParams layoutParams3 = xrFloatingWindow5.LJI;
                            if (layoutParams3 != null) {
                                layoutParams3.x = (int) leftMargin2;
                                layoutParams3.y = (int) bottomMargin2;
                            }
                            try {
                                WindowManager windowManagerLIZLLL = xrFloatingWindow5.LIZLLL();
                                XrFloatingWindow xrFloatingWindow6 = xrFloatingWindow2;
                                windowManagerLIZLLL.updateViewLayout(xrFloatingWindow6.LJFF, xrFloatingWindow6.LJI);
                            } catch (Throwable th) {
                                CatcherTrace.reportThrowable(th, "c.b.a.x.flo1.XrFloatingWindow$ControllerView$checkPositionForZoom$1", "onAnimationEnd", "java/lang/Throwable", ProfileManager.VERSION);
                            }
                        }
                    });
                }
                AnimatorSet animatorSet4 = controllerView.k;
                if (animatorSet4 != null) {
                    animatorSet4.setInterpolator(PathInterpolatorCompat.create(0.15f, 0.12f, 0.0f, 1.0f));
                }
                AnimatorSet animatorSet5 = controllerView.k;
                if (animatorSet5 != null) {
                    animatorSet5.setDuration(400L);
                }
                AnimatorSet animatorSet6 = controllerView.k;
                if (animatorSet6 != null) {
                    animatorSet6.start();
                }
            } else {
                if (f5 < controllerView.f7377m.LIZIZ.getLeftMargin()) {
                    ValueAnimator valueAnimatorOfFloat3 = ValueAnimator.ofFloat(controllerView.f7377m.LIZJ().getX(), controllerView.f7377m.LIZIZ.getLeftMargin() - measuredWidth2);
                    valueAnimatorOfFloat3.addUpdateListener(controllerView.f7377m.LJIL);
                    AnimatorSet animatorSet7 = controllerView.k;
                    if (animatorSet7 != null) {
                        animatorSet7.playTogether(valueAnimatorOfFloat3);
                    }
                } else if (f6 > iLIZJ - controllerView.f7377m.LIZIZ.getRightMargin()) {
                    controllerView.f7377m.LIZIZ.getRightMargin();
                    controllerView.f7377m.LIZJ().getMeasuredWidth();
                    Intrinsics.checkNotNull(controllerView.f7377m.LIZLLL);
                    ValueAnimator valueAnimatorOfFloat4 = ValueAnimator.ofFloat(r0.x, ((iLIZJ - controllerView.f7377m.LIZIZ.getRightMargin()) - controllerView.f7377m.LIZJ().getMeasuredWidth()) + measuredWidth2);
                    Intrinsics.checkNotNullExpressionValue(valueAnimatorOfFloat4, "ofFloat(...)");
                    valueAnimatorOfFloat4.addUpdateListener(controllerView.f7377m.LJIL);
                    AnimatorSet animatorSet8 = controllerView.k;
                    if (animatorSet8 != null) {
                        animatorSet8.playTogether(valueAnimatorOfFloat4);
                    }
                }
                C1822380xPl c1822380xPl = C1822380xPl.LIZ;
                Context context3 = controllerView.getContext();
                Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
                c1822380xPl.getClass();
                float fLIZ = C1822380xPl.LIZ(context3);
                if (f7 < controllerView.f7377m.LIZIZ.getTopMargin()) {
                    ValueAnimator valueAnimatorOfFloat5 = ValueAnimator.ofFloat(controllerView.f7377m.LIZJ().getY(), (controllerView.f7377m.LIZIZ.getTopMargin() - measuredHeight2) + C1822370xPk.LIZIZ());
                    valueAnimatorOfFloat5.addUpdateListener(controllerView.f7377m.LJJI);
                    AnimatorSet animatorSet9 = controllerView.k;
                    if (animatorSet9 != null) {
                        animatorSet9.playTogether(valueAnimatorOfFloat5);
                    }
                } else if (f8 > fLIZ - controllerView.f7377m.LIZIZ.getBottomMargin()) {
                    ValueAnimator valueAnimatorOfFloat6 = ValueAnimator.ofFloat(controllerView.f7377m.LIZJ().getY(), (((fLIZ - controllerView.f7377m.LIZIZ.getBottomMargin()) - controllerView.f7377m.LIZJ().getMeasuredHeight()) + measuredHeight2) - C1822370xPk.LIZ());
                    valueAnimatorOfFloat6.addUpdateListener(controllerView.f7377m.LJJI);
                    AnimatorSet animatorSet10 = controllerView.k;
                    if (animatorSet10 != null) {
                        animatorSet10.playTogether(valueAnimatorOfFloat6);
                    }
                }
                AnimatorSet animatorSet11 = controllerView.k;
                if (animatorSet11 != null) {
                    animatorSet11.setInterpolator(PathInterpolatorCompat.create(0.15f, 0.12f, 0.0f, 1.0f));
                }
                AnimatorSet animatorSet12 = controllerView.k;
                if (animatorSet12 != null) {
                    animatorSet12.setDuration(400L);
                }
                AnimatorSet animatorSet13 = controllerView.k;
                if (animatorSet13 != null) {
                    animatorSet13.start();
                }
            }
            AnimatorSet animatorSet14 = controllerView.k;
            if (animatorSet14 != null) {
                animatorSet14.setInterpolator(PathInterpolatorCompat.create(0.15f, 0.12f, 0.0f, 1.0f));
            }
            AnimatorSet animatorSet15 = controllerView.k;
            if (animatorSet15 != null) {
                animatorSet15.setDuration(400L);
            }
            AnimatorSet animatorSet16 = controllerView.k;
            if (animatorSet16 != null) {
                animatorSet16.start();
            }
        }
    }

    public class FloatingView extends FrameLayout {
        public float a;
        public float b;
        public float c;
        public boolean d;
        public long e;
        public long f;
        public float g;
        public float h;
        public float i;
        public AnimatorSet j;
        public Integer k;
        public boolean l;

        /* renamed from: m, reason: collision with root package name */
        public boolean f7378m;
        public final /* synthetic */ XrFloatingWindow n;

        public int LIZJ(boolean z) {
            return 0;
        }

        public void LIZLLL() {
        }

        public boolean LJ() {
            return false;
        }

        public float getFoldPercent() {
            return 0.0f;
        }

        public float getMoveStartPercent() {
            return 0.0f;
        }

        public final float getDegree() {
            return this.i;
        }

        public final boolean getFoldWhenFirstShow() {
            return this.f7378m;
        }

        public final long getLastSingleClickTime() {
            return this.f;
        }

        public final AnimatorSet getMoveToBoundsAnimator() {
            return this.j;
        }

        public final boolean getMoving() {
            return this.d;
        }

        public final float getScale() {
            return this.g;
        }

        public final float getSpacing() {
            return this.h;
        }

        public final long getStartTime() {
            return this.e;
        }

        public final float getStartX() {
            return this.b;
        }

        public final float getStartY() {
            return this.c;
        }

        public final float getTouchSlop() {
            return this.a;
        }

        public final void setDegree(float f) {
            this.i = f;
        }

        public final void setFoldWhenFirstShow(boolean z) {
            this.f7378m = z;
        }

        public final void setLastSingleClickTime(long j) {
            this.f = j;
        }

        public final void setMoveToBoundsAnimator(AnimatorSet animatorSet) {
            this.j = animatorSet;
        }

        public final void setMoving(boolean z) {
            this.d = z;
        }

        public final void setScale(float f) {
            this.g = f;
        }

        public final void setSpacing(float f) {
            this.h = f;
        }

        public final void setStartTime(long j) {
            this.e = j;
        }

        public final void setStartX(float f) {
            this.b = f;
        }

        public final void setStartY(float f) {
            this.c = f;
        }

        public final void setTouchSlop(float f) {
            this.a = f;
        }

        /* JADX WARN: Removed duplicated region for block: B:37:0x00ce  */
        @Override // android.view.View
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public boolean onTouchEvent(android.view.MotionEvent r12) {
            /*
                Method dump skipped, instructions count: 396
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.xr.floating.XrFloatingWindow.FloatingView.onTouchEvent(android.view.MotionEvent):boolean");
        }

        public void LIZ(View view, ViewGroup.LayoutParams lp) {
            Intrinsics.checkNotNullParameter(view, "view");
            Intrinsics.checkNotNullParameter(lp, "lp");
            addView(view, lp);
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public FloatingView(XrFloatingWindow xrFloatingWindow, Context context) {
            super(context);
            Intrinsics.checkNotNullParameter(context, "context");
            this.n = xrFloatingWindow;
            this.g = 1.0f;
            this.a = ViewConfiguration.get(context).getScaledTouchSlop();
            this.l = true;
            this.f7378m = xrFloatingWindow.LIZIZ.getFoldWhenFirstShow();
        }

        @Override // android.view.View
        public final void onSizeChanged(int i, int i2, int i3, int i4) {
            ControllerView controllerView;
            super.onSizeChanged(i, i2, i3, i4);
            XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onSizeChanged, w=");
            sb.append(i);
            sb.append(",h= ");
            sb.append(i2);
            sb.append(", oldw=");
            sb.append(i3);
            sb.append(", oldh=");
            sb.append(i4);
            xrRtcLogger.LJI("XrFloatingWindow", StringBuilderCache.release(sb));
            if (this.n.LIZIZ.getSupportZoom() && i3 != 0 && i4 != 0 && (controllerView = this.n.LJFF) != null) {
                ControllerView.LIZ(controllerView, true, null, 2);
            }
        }

        public static void LIZIZ(final FloatingView floatingView, boolean z, boolean z2, int i) {
            final boolean z3;
            int bottomMargin;
            List<XrForbiddenRegion> arrayList;
            final boolean z4 = z2;
            final boolean z5 = z;
            boolean z6 = true;
            if ((i & 1) != 0) {
                z3 = true;
            } else {
                z3 = false;
            }
            if ((i & 2) != 0) {
                z5 = false;
            }
            if ((i & 4) != 0) {
                z4 = false;
            }
            Intrinsics.checkNotNull(floatingView.n.LIZLLL);
            float left = r0.x + floatingView.n.LIZJ().getLeft();
            float measuredWidth = floatingView.n.LIZJ().getMeasuredWidth() + left;
            Intrinsics.checkNotNull(floatingView.n.LIZLLL);
            float top = r0.y + floatingView.n.LIZJ().getTop();
            float measuredHeight = floatingView.n.LIZJ().getMeasuredHeight() + top;
            float f = (left + measuredWidth) / 2;
            C1822380xPl c1822380xPl = C1822380xPl.LIZ;
            Context context = floatingView.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            c1822380xPl.getClass();
            final float fLIZIZ = C1822380xPl.LIZIZ(context);
            Context context2 = floatingView.getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
            final float fLIZ = C1822380xPl.LIZ(context2);
            floatingView.j = new AnimatorSet();
            if (floatingView.n.LIZIZ.getSupportAdsorption()) {
                float f2 = fLIZIZ / 2.0f;
                if (f == f2) {
                    z6 = floatingView.n.LJII;
                } else if (f <= f2) {
                    z6 = false;
                }
                XrFloatingWindow xrFloatingWindow = floatingView.n;
                xrFloatingWindow.LJII = z6;
                if (top < 0.0f) {
                    bottomMargin = xrFloatingWindow.LIZIZ.getTopMargin();
                } else if (top > fLIZ - xrFloatingWindow.LIZIZ.getBottomMargin()) {
                    bottomMargin = (int) (fLIZ - floatingView.n.LIZIZ.getBottomMargin());
                } else {
                    bottomMargin = (int) top;
                }
                int height = floatingView.n.LIZJ().getHeight();
                if (floatingView.n.LIZIZ.getNeedUpdateForbiddenRegion().invoke().booleanValue()) {
                    arrayList = floatingView.n.LIZIZ.getForbiddenRegions();
                } else {
                    arrayList = new ArrayList<>();
                }
                final XrFloatingWindow xrFloatingWindow2 = floatingView.n;
                C1822380xPl.LIZJ(bottomMargin, z6, false, height, arrayList, new Function2<Integer, Boolean, Unit>() { // from class: com.bytedance.android.xr.floating.XrFloatingWindow$FloatingView$checkPosition$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Unit invoke(Integer num, Boolean bool) {
                        Integer numValueOf;
                        boolean z7;
                        float leftMargin;
                        float rightMargin;
                        float windowWidth;
                        boolean z8;
                        boolean z9;
                        boolean z10;
                        boolean z11;
                        int iIntValue = num.intValue();
                        boolean zBooleanValue = bool.booleanValue();
                        XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
                        StringBuilder sb = new StringBuilder("checkPosition, getTargetY callback, realTargetY=");
                        sb.append(iIntValue);
                        sb.append(", isRight=");
                        sb.append(zBooleanValue);
                        sb.append(", screenWidth=");
                        sb.append(fLIZIZ);
                        sb.append(", screenHeight=");
                        sb.append(fLIZ);
                        sb.append(", params.windowWidth=");
                        sb.append(xrFloatingWindow2.LIZIZ.getWindowWidth());
                        sb.append(", params.windowHeight=");
                        sb.append(xrFloatingWindow2.LIZIZ.getWindowHeight());
                        sb.append(",params.rightMargin=");
                        sb.append(xrFloatingWindow2.LIZIZ.getRightMargin());
                        sb.append(", params.leftMargin=");
                        sb.append(xrFloatingWindow2.LIZIZ.getLeftMargin());
                        sb.append(",windowLayoutParams.y=");
                        WindowManager.LayoutParams layoutParams = xrFloatingWindow2.LIZLLL;
                        if (layoutParams != null) {
                            numValueOf = Integer.valueOf(layoutParams.y);
                        } else {
                            numValueOf = null;
                        }
                        sb.append(numValueOf);
                        sb.append(", realTargetY=");
                        sb.append(iIntValue);
                        sb.append(", floatingView.top=");
                        sb.append(xrFloatingWindow2.LIZJ().getTop());
                        sb.append(", isPadLandscapeMode=");
                        sb.append(XrDeviceUtils.LIZ());
                        xrRtcLogger.LJI("XrFloatingWindow", sb.toString());
                        float moveStartPercent = xrFloatingWindow2.LIZJ().getMoveStartPercent();
                        if (Math.abs(moveStartPercent) > 0.0f) {
                            z7 = true;
                        } else {
                            z7 = false;
                        }
                        if ((!z3 || !xrFloatingWindow2.LIZJ().LJ()) && !floatingView.getFoldWhenFirstShow()) {
                            if (xrFloatingWindow2.LIZIZ.getSupportFold() && !xrFloatingWindow2.LIZIZ.getSupportZoom() && z7 && ((z8 = z4) || z5)) {
                                C1822640xQB c1822640xQB = C1822640xQB.LIZ;
                                if (moveStartPercent > 0.0f) {
                                    z9 = true;
                                } else {
                                    z9 = false;
                                }
                                c1822640xQB.getClass();
                                C1822640xQB.LIZ(false, zBooleanValue, z9, z8);
                            }
                            if (zBooleanValue) {
                                rightMargin = fLIZIZ - xrFloatingWindow2.LIZIZ.getRightMargin();
                                windowWidth = xrFloatingWindow2.LIZIZ.getWindowWidth();
                                leftMargin = rightMargin - windowWidth;
                            } else {
                                leftMargin = xrFloatingWindow2.LIZIZ.getLeftMargin();
                            }
                        } else {
                            if (xrFloatingWindow2.LIZIZ.getSupportFold() && !xrFloatingWindow2.LIZIZ.getSupportZoom() && !z7 && ((z10 = z4) || z5)) {
                                C1822640xQB c1822640xQB2 = C1822640xQB.LIZ;
                                if (moveStartPercent > 0.0f) {
                                    z11 = true;
                                } else {
                                    z11 = false;
                                }
                                c1822640xQB2.getClass();
                                C1822640xQB.LIZ(true, zBooleanValue, z11, z10);
                            }
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("checkPosition need fold isRight=");
                            sb2.append(zBooleanValue);
                            xrRtcLogger.LJI("XrFloatingWindow", StringBuilderCache.release(sb2));
                            windowWidth = floatingView.LIZJ(zBooleanValue);
                            if (zBooleanValue) {
                                rightMargin = fLIZIZ;
                                leftMargin = rightMargin - windowWidth;
                            } else {
                                leftMargin = (-floatingView.getWidth()) + windowWidth;
                            }
                        }
                        Intrinsics.checkNotNull(xrFloatingWindow2.LIZLLL);
                        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(r0.x, leftMargin);
                        valueAnimatorOfFloat.addUpdateListener(xrFloatingWindow2.LJIJJLI);
                        AnimatorSet moveToBoundsAnimator = floatingView.getMoveToBoundsAnimator();
                        if (moveToBoundsAnimator != null) {
                            moveToBoundsAnimator.playTogether(valueAnimatorOfFloat);
                        }
                        int top2 = iIntValue - xrFloatingWindow2.LIZJ().getTop();
                        if (fLIZ - top2 < xrFloatingWindow2.LIZIZ.getWindowHeight()) {
                            top2 = (int) ((fLIZ - xrFloatingWindow2.LIZIZ.getWindowHeight()) - C1814120xCR.LIZ(20).floatValue());
                        }
                        if (XrDeviceUtils.LIZ()) {
                            int iMin = (int) (Math.min(fLIZ, fLIZIZ) - xrFloatingWindow2.LIZIZ.getWindowHeight());
                            floatingView.getClass();
                            while (top2 > iMin) {
                                top2 /= 2;
                            }
                        }
                        Intrinsics.checkNotNull(xrFloatingWindow2.LIZLLL);
                        ValueAnimator valueAnimatorOfFloat2 = ValueAnimator.ofFloat(r0.y, top2);
                        valueAnimatorOfFloat2.addUpdateListener(xrFloatingWindow2.LJJ);
                        AnimatorSet moveToBoundsAnimator2 = floatingView.getMoveToBoundsAnimator();
                        if (moveToBoundsAnimator2 != null) {
                            moveToBoundsAnimator2.playTogether(valueAnimatorOfFloat2);
                        }
                        return Unit.INSTANCE;
                    }
                });
            } else {
                if (left < floatingView.n.LIZIZ.getLeftMargin()) {
                    Intrinsics.checkNotNull(floatingView.n.LIZLLL);
                    ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(r0.x, floatingView.n.LIZIZ.getLeftMargin() - floatingView.n.LIZJ().getLeft());
                    Intrinsics.checkNotNullExpressionValue(valueAnimatorOfFloat, "ofFloat(...)");
                    valueAnimatorOfFloat.addUpdateListener(floatingView.n.LJIJJLI);
                    AnimatorSet animatorSet = floatingView.j;
                    Intrinsics.checkNotNull(animatorSet);
                    animatorSet.playTogether(valueAnimatorOfFloat);
                } else if (measuredWidth > fLIZIZ - floatingView.n.LIZIZ.getRightMargin()) {
                    Intrinsics.checkNotNull(floatingView.n.LIZLLL);
                    ValueAnimator valueAnimatorOfFloat2 = ValueAnimator.ofFloat(r0.x, (fLIZIZ - floatingView.n.LIZIZ.getRightMargin()) - floatingView.n.LIZJ().getRight());
                    Intrinsics.checkNotNullExpressionValue(valueAnimatorOfFloat2, "ofFloat(...)");
                    valueAnimatorOfFloat2.addUpdateListener(floatingView.n.LJIJJLI);
                    AnimatorSet animatorSet2 = floatingView.j;
                    Intrinsics.checkNotNull(animatorSet2);
                    animatorSet2.playTogether(valueAnimatorOfFloat2);
                }
                Context context3 = floatingView.getContext();
                Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
                float fLIZ2 = C1822380xPl.LIZ(context3);
                if (top < floatingView.n.LIZIZ.getTopMargin()) {
                    Intrinsics.checkNotNull(floatingView.n.LIZLLL);
                    ValueAnimator valueAnimatorOfFloat3 = ValueAnimator.ofFloat(r0.y, floatingView.n.LIZIZ.getTopMargin() - floatingView.n.LIZJ().getTop());
                    Intrinsics.checkNotNullExpressionValue(valueAnimatorOfFloat3, "ofFloat(...)");
                    valueAnimatorOfFloat3.addUpdateListener(floatingView.n.LJJ);
                    AnimatorSet animatorSet3 = floatingView.j;
                    if (animatorSet3 != null) {
                        animatorSet3.playTogether(valueAnimatorOfFloat3);
                    }
                } else if (measuredHeight > fLIZ2 - floatingView.n.LIZIZ.getBottomMargin()) {
                    Intrinsics.checkNotNull(floatingView.n.LIZLLL);
                    ValueAnimator valueAnimatorOfFloat4 = ValueAnimator.ofFloat(r0.y, (fLIZ2 - floatingView.n.LIZJ().getMeasuredHeight()) - floatingView.n.LIZIZ.getBottomMargin());
                    Intrinsics.checkNotNullExpressionValue(valueAnimatorOfFloat4, "ofFloat(...)");
                    valueAnimatorOfFloat4.addUpdateListener(floatingView.n.LJJ);
                    AnimatorSet animatorSet4 = floatingView.j;
                    if (animatorSet4 != null) {
                        animatorSet4.playTogether(valueAnimatorOfFloat4);
                    }
                }
            }
            AnimatorSet animatorSet5 = floatingView.j;
            if (animatorSet5 != null) {
                animatorSet5.setInterpolator(PathInterpolatorCompat.create(0.15f, 0.12f, 0.0f, 1.0f));
            }
            AnimatorSet animatorSet6 = floatingView.j;
            if (animatorSet6 != null) {
                animatorSet6.setDuration(400L);
            }
            AnimatorSet animatorSet7 = floatingView.j;
            if (animatorSet7 != null) {
                animatorSet7.start();
            }
        }
    }

    @Override // com.bytedance.android.xr.floating.IXrFloatWindow
    public final XrFloatingWindowParam LJIILJJIL() {
        return this.LIZIZ;
    }

    @Override // com.bytedance.android.xr.floating.IXrFloatWindow
    public final boolean isShowing() {
        return this.LJIILIIL;
    }

    @Override // com.bytedance.android.xr.floating.IXrFloatWindow
    public final View LJIILL() {
        return LIZJ();
    }

    @Override // com.bytedance.android.xr.floating.IXrFloatWindow
    public final ViewGroup getRootView() {
        FrameLayout frameLayout = this.LJ;
        Intrinsics.checkNotNull(frameLayout);
        return frameLayout;
    }

    public final FloatingView LIZJ() {
        return (FloatingView) this.LJIJJ.getValue();
    }

    public final WindowManager LIZLLL() {
        return (WindowManager) this.LJIILLIIL.getValue();
    }

    @Override // com.bytedance.android.xr.floating.IXrFloatWindow
    public final void LJIILLIIL() {
        C1815230xEE listener = XrCallingFloatWindowController.f;
        Intrinsics.checkNotNullParameter(listener, "listener");
        if (!this.LIZJ.contains(listener)) {
            this.LIZJ.add(listener);
        }
    }

    @Override // com.bytedance.android.xr.floating.IXrFloatWindow
    public final void LJIJ() {
        C1815230xEE listener = XrCallingFloatWindowController.f;
        Intrinsics.checkNotNullParameter(listener, "listener");
        if (this.LIZJ.contains(listener)) {
            this.LIZJ.remove(listener);
        }
    }

    @Override // com.bytedance.android.xr.floating.IXrFloatWindow
    public final C1815130xE4 LJIILIIL() {
        int startPointX;
        int startPointY;
        int windowWidth = this.LIZIZ.getWindowWidth();
        int windowHeight = this.LIZIZ.getWindowHeight();
        WindowManager.LayoutParams layoutParams = this.LIZLLL;
        if (layoutParams != null) {
            startPointX = layoutParams.x;
        } else {
            startPointX = this.LIZIZ.getStartPointX();
        }
        WindowManager.LayoutParams layoutParams2 = this.LIZLLL;
        if (layoutParams2 != null) {
            startPointY = layoutParams2.y;
        } else {
            startPointY = this.LIZIZ.getStartPointY();
        }
        return new C1815130xE4(windowWidth, windowHeight, startPointX, startPointY);
    }

    public final void LJ() {
        if (this.LJIILIIL) {
            return;
        }
        this.LIZLLL = LIZIZ(this.LIZIZ);
        try {
            WindowManager windowManagerLIZLLL = LIZLLL();
            FrameLayout frameLayout = this.LJ;
            WindowManager.LayoutParams layoutParams = this.LIZLLL;
            WindowViewHook.onWindowViewAdded(new Object[]{frameLayout, layoutParams});
            windowManagerLIZLLL.addView(frameLayout, layoutParams);
            if (this.LIZIZ.getSupportZoom()) {
                LIZ();
                WindowManager windowManagerLIZLLL2 = LIZLLL();
                ControllerView controllerView = this.LJFF;
                WindowManager.LayoutParams layoutParams2 = this.LJI;
                WindowViewHook.onWindowViewAdded(new Object[]{controllerView, layoutParams2});
                windowManagerLIZLLL2.addView(controllerView, layoutParams2);
            }
            Iterator<InterfaceC1823710xRu> it = this.LIZJ.iterator();
            while (it.hasNext()) {
                it.next().onWindowShow();
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.x.flo1.xrf", "rea1s", "java/lang/Exception", ProfileManager.VERSION);
        }
        synchronized (this) {
            XQContext.INSTANCE.getMainHandler().postDelayed(this.LJIIZILJ, 1000L);
        }
        this.LJIILIIL = true;
    }

    @Override // com.bytedance.android.xr.floating.IXrFloatWindow
    public final void show() {
        XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("show, isShowing = ");
        sb.append(this.LJIILIIL);
        sb.append("， permission = ");
        sb.append(C19590911e4.LJFF(this.LIZ));
        xrRtcLogger.LJI("XrFloatingWindow", StringBuilderCache.release(sb));
        if (C19590911e4.LJFF(this.LIZ)) {
            LJ();
        } else {
            C1820910xNO.LJIIIZ(this.LIZ, "", "", false, new PermissionRequestCallback() { // from class: com.bytedance.android.xr.floating.XrFloatingWindow.show.1
                @Override // com.bytedance.android.xr.xrsdk_api.base.permission.PermissionRequestCallback
                public void onGranted() {
                    super.onGranted();
                    XrFloatingWindow.this.LJ();
                }
            });
        }
    }

    public final void LIZ() {
        float fLJ;
        int y;
        this.LJI = new WindowManager.LayoutParams();
        if (C19590911e4.LJFF(this.LIZ)) {
            if (Build.VERSION.SDK_INT >= 26) {
                WindowManager.LayoutParams layoutParams = this.LJI;
                if (layoutParams != null) {
                    layoutParams.type = 2038;
                }
            } else {
                WindowManager.LayoutParams layoutParams2 = this.LJI;
                if (layoutParams2 != null) {
                    layoutParams2.type = 2003;
                }
            }
        } else {
            WindowManager.LayoutParams layoutParams3 = this.LJI;
            if (layoutParams3 != null) {
                layoutParams3.type = 99;
            }
        }
        WindowManager.LayoutParams layoutParams4 = this.LJI;
        if (layoutParams4 != null) {
            layoutParams4.flags = 32;
            layoutParams4.flags = 16778120;
            layoutParams4.gravity = 8388659;
            layoutParams4.format = -3;
        }
        if (this.LIZIZ.getResetSizeWhenShow()) {
            fLJ = 1.0f;
        } else {
            fLJ = C1822370xPk.LJ(this.LIZIZ.getFloatWindowScene().getStoreName());
        }
        float f = LIZJ().getLayoutParams().width * fLJ;
        float f2 = LIZJ().getLayoutParams().height * fLJ;
        WindowManager.LayoutParams layoutParams5 = this.LJI;
        if (layoutParams5 != null) {
            layoutParams5.x = (int) (LIZJ().getX() + (((1 - fLJ) * LIZJ().getLayoutParams().width) / 2));
        }
        WindowManager.LayoutParams layoutParams6 = this.LJI;
        if (layoutParams6 != null) {
            if (this.LIZIZ.getSupportAdsorption() && this.LIZIZ.getAdsorptionMode() == AdsorptionMode.FOUR_CORNERS) {
                y = (int) LIZJ().getY();
                layoutParams6.y = y;
            } else {
                float y2 = LIZJ().getY();
                float f3 = 1 - fLJ;
                int height = LIZJ().getHeight();
                y = (int) (y2 + ((f3 * height) / 2));
                layoutParams6.y = y;
            }
        }
        WindowManager.LayoutParams layoutParams7 = this.LJI;
        if (layoutParams7 != null) {
            layoutParams7.width = (int) f;
            layoutParams7.height = (int) f2;
        }
    }

    @Override // com.bytedance.android.xr.floating.IXrFloatWindow
    public final void hide() {
        XQContext xQContext;
        XrRtcLogger.LIZ.LJI("XrFloatingWindow", "hide, isShowing = " + this.LJIILIIL);
        if (!this.LJIILIIL) {
            return;
        }
        if (this.LIZIZ.getSupportZoom()) {
            C1822370xPk.LJII((int) LIZJ().getX(), this.LIZIZ.getFloatWindowScene().getStoreName());
            C1822370xPk.LJIIIIZZ((int) LIZJ().getY(), this.LIZIZ.getFloatWindowScene().getStoreName());
        } else {
            WindowManager.LayoutParams layoutParams = this.LIZLLL;
            if (layoutParams != null) {
                C1822370xPk.LJII(layoutParams.x, this.LIZIZ.getFloatWindowScene().getStoreName());
                C1822370xPk.LJIIIIZZ(layoutParams.y, this.LIZIZ.getFloatWindowScene().getStoreName());
            }
        }
        try {
            ControllerView controllerView = this.LJFF;
            if (controllerView != null) {
                WindowManager windowManagerLIZLLL = LIZLLL();
                WindowViewHook.onWindowViewRemoved(new Object[]{controllerView});
                windowManagerLIZLLL.removeView(controllerView);
            }
            WindowManager windowManagerLIZLLL2 = LIZLLL();
            FrameLayout frameLayout = this.LJ;
            WindowViewHook.onWindowViewRemoved(new Object[]{frameLayout});
            windowManagerLIZLLL2.removeView(frameLayout);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.x.flo1.xrf", "hi", "java/lang/Exception", ProfileManager.VERSION);
        }
        synchronized (this) {
            xQContext = XQContext.INSTANCE;
            QmiHandler.removeCallbacks2(xQContext.getMainHandler(), this.LJIIZILJ);
        }
        if (this.LJIJ) {
            this.LJIJ = false;
            QmiHandler.removeCallbacks2(xQContext.getMainHandler(), this.LJIJI);
        }
        this.LJIILIIL = false;
        this.LJII = true;
        this.LJIIIIZZ = true;
        this.LJIIIZ = false;
        this.LJIIJ = false;
        this.LJIIJJI = false;
        InterfaceC1819490xL6 interfaceC1819490xL6 = XrHostUtils.LIZ;
        XrHostUtils.LJI = true;
        XrHostUtils.LJII();
    }

    @Override // com.bytedance.android.xr.floating.IXrFloatWindow
    public final void LJIJI(InterfaceC1328140kYb interfaceC1328140kYb) {
        ViewTreeObserverOnGlobalLayoutListenerC1328150kYc viewTreeObserverOnGlobalLayoutListenerC1328150kYc;
        FloatingView floatingViewLIZJ = LIZJ();
        if ((floatingViewLIZJ instanceof ViewTreeObserverOnGlobalLayoutListenerC1328150kYc) && (viewTreeObserverOnGlobalLayoutListenerC1328150kYc = (ViewTreeObserverOnGlobalLayoutListenerC1328150kYc) floatingViewLIZJ) != null) {
            viewTreeObserverOnGlobalLayoutListenerC1328150kYc.setFloatingWindowStateChangeListener(interfaceC1328140kYb);
        }
    }

    public final WindowManager.LayoutParams LIZIZ(XrFloatingWindowParam xrFloatingWindowParam) {
        int i;
        XrRtcLogger.LIZ.LIZJ("XrFloatingWindow", "createWindowLayoutParams, params = " + xrFloatingWindowParam);
        WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams();
        if (xrFloatingWindowParam.getSupportZoom()) {
            layoutParams.x = 0;
            layoutParams.y = 0;
        } else if (xrFloatingWindowParam.getResetToStartWhenShow()) {
            layoutParams.x = xrFloatingWindowParam.getStartPointX();
            layoutParams.y = xrFloatingWindowParam.getStartPointY();
        } else {
            layoutParams.x = C1822370xPk.LJFF(xrFloatingWindowParam.getStartPointX(), xrFloatingWindowParam.getFloatWindowScene().getStoreName());
            layoutParams.y = C1822370xPk.LJI(xrFloatingWindowParam.getStartPointY(), xrFloatingWindowParam.getFloatWindowScene().getStoreName());
        }
        if (LIZJ().getFoldWhenFirstShow()) {
            C1822380xPl c1822380xPl = C1822380xPl.LIZ;
            Context context = this.LIZ;
            c1822380xPl.getClass();
            layoutParams.x = (int) (C1822380xPl.LIZIZ(context) - LIZJ().LIZJ(true));
        }
        if (xrFloatingWindowParam.getSupportZoom()) {
            XQContext xQContext = XQContext.INSTANCE;
            layoutParams.width = C1822370xPk.LIZLLL(xQContext.getContextSecurity());
            layoutParams.height = C1822370xPk.LIZJ(xQContext.getContextSecurity());
        } else {
            layoutParams.width = xrFloatingWindowParam.getWindowWidth();
            layoutParams.height = xrFloatingWindowParam.getWindowHeight();
        }
        layoutParams.gravity = 8388659;
        layoutParams.format = -3;
        if (C19590911e4.LJFF(this.LIZ)) {
            if (Build.VERSION.SDK_INT >= 26) {
                layoutParams.type = 2038;
            } else {
                layoutParams.type = 2003;
            }
        } else {
            layoutParams.type = 99;
        }
        layoutParams.flags |= Integer.MIN_VALUE;
        if (xrFloatingWindowParam.getSupportZoom()) {
            i = 16779160;
        } else {
            i = 16778120;
        }
        layoutParams.flags = i;
        if (LIZJ() instanceof ViewTreeObserverOnGlobalLayoutListenerC1328150kYc) {
            try {
                Class clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("android.view.WindowManager$LayoutParams");
                Field field = clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName.getField("privateFlags");
                field.setInt(layoutParams, clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName.getField("PRIVATE_FLAG_NO_MOVE_ANIMATION").getInt(layoutParams) | field.getInt(layoutParams));
                Result.m1866constructorimpl(Unit.INSTANCE);
                return layoutParams;
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.x.flo1.xrf", "cwilayp", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th));
            }
        }
        return layoutParams;
    }

    @Override // com.bytedance.android.xr.floating.IXrFloatWindow
    public final void LJIJJ(final View view, final ViewGroup.LayoutParams layoutParams) {
        Intrinsics.checkNotNullParameter(view, "view");
        XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("addFloatContentView, view = ");
        sb.append(view);
        xrRtcLogger.LJI("XrFloatingWindow", StringBuilderCache.release(sb));
        if (layoutParams == null) {
            layoutParams = new ViewGroup.LayoutParams(-1, -1);
        }
        TimonTransmit.android_view_View_post(LIZJ(), new Runnable() { // from class: X.0xRo
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                if (this.a.LJIILIIL) {
                    C1822360xPj.LIZ(view);
                    this.a.LIZJ().LIZ(view, layoutParams);
                    return;
                }
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("view = ");
                sb2.append(view);
                sb2.append(" view.parent = ");
                sb2.append(view.getParent());
                sb2.append(" floatingView = ");
                sb2.append(this.a.LIZJ());
                C1819650xLM.LIZ("XrFloatingViewPostError", StringBuilderCache.release(sb2), true);
            }
        });
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x00f8  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x011e  */
    /* JADX WARN: Type inference failed for: r0v5, types: [X.0xRn] */
    /* JADX WARN: Type inference failed for: r0v6, types: [X.0xRm] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public XrFloatingWindow(android.content.Context r10, com.bytedance.android.xr.floating.XrFloatingWindowParam r11) {
        /*
            Method dump skipped, instructions count: 351
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.xr.floating.XrFloatingWindow.<init>(android.content.Context, com.bytedance.android.xr.floating.XrFloatingWindowParam):void");
    }

    @Override // com.bytedance.android.xr.floating.IXrFloatWindow
    public void onFloatingUiEvent(int i, Object obj, String str) {
        float leftMargin;
        int topMargin;
        boolean z;
        Integer numValueOf;
        boolean z2;
        float rightMargin;
        WindowManager.LayoutParams layoutParams;
        int iLIZJ;
        XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onFloatingUiEvent, event = ");
        sb.append(i);
        sb.append(", extra = ");
        sb.append(obj);
        xrRtcLogger.LJI("XrFloatingWindow", StringBuilderCache.release(sb));
        if (i == IXrFloatWindow.FloatingUIEvent.UPDATE_FORBID_REGIONS.getValue()) {
            if (!(obj instanceof List)) {
                return;
            }
            List<XrForbiddenRegion> list = (List) obj;
            if (list.isEmpty()) {
                this.LIZIZ.setForbiddenRegions(new ArrayList());
            } else if (list.get(0) instanceof XrForbiddenRegion) {
                this.LIZIZ.setForbiddenRegions(list);
            }
            int iLIZJ2 = C1822360xPj.LIZJ(this.LIZ);
            int iLIZIZ = C1822360xPj.LIZIZ(this.LIZ);
            if (this.LIZIZ.getSupportZoom()) {
                this.LIZIZ.setWindowWidth(iLIZJ2);
                this.LIZIZ.setWindowHeight(iLIZIZ);
                WindowManager.LayoutParams layoutParamsLIZIZ = LIZIZ(this.LIZIZ);
                this.LIZLLL = layoutParamsLIZIZ;
                try {
                    LIZLLL().updateViewLayout(this.LJ, layoutParamsLIZIZ);
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.x.flo1.xrf", "oflouie", "java/lang/Exception", ProfileManager.VERSION);
                }
                FrameLayout frameLayout = this.LJ;
                if (frameLayout != null) {
                    frameLayout.invalidate();
                }
                ControllerView controllerView = this.LJFF;
                if (controllerView != null) {
                    ControllerView.LIZ(controllerView, false, null, 3);
                }
            } else if (this.LIZLLL != null) {
                FloatingView.LIZIZ(LIZJ(), false, false, 7);
            }
            this.LJJIFFI = iLIZIZ;
            this.LJJII = iLIZJ2;
            if (Intrinsics.areEqual(str, "background")) {
                this.LJIJ = true;
                XQContext.INSTANCE.getMainHandler().postDelayed(this.LJIJI, 2000L);
                return;
            } else {
                if (!Intrinsics.areEqual(str, "activity_resume") || !this.LJIJ) {
                    return;
                }
                this.LJIJ = false;
                QmiHandler.removeCallbacks2(XQContext.INSTANCE.getMainHandler(), this.LJIJI);
                return;
            }
        }
        float zoomMaxScale = 1.0f;
        if (i == IXrFloatWindow.FloatingUIEvent.UPDATE_SIZE.getValue()) {
            if (!(obj instanceof XrFloatingWindowParam)) {
                return;
            }
            if (this.LIZIZ.getSupportZoom()) {
                if (this.LJIILIIL) {
                    this.LJIIL = true;
                    LIZ();
                    LIZLLL().updateViewLayout(this.LJFF, this.LJI);
                    float scaleX = LIZJ().getScaleX();
                    if (this.LJIILL - this.LJIILJJIL != 0.0f && scaleX != 1.0f) {
                        XrFloatingWindowParam xrFloatingWindowParam = (XrFloatingWindowParam) obj;
                        float zoomMinScale = xrFloatingWindowParam.getZoomMinScale();
                        float f = this.LJIILJJIL;
                        zoomMaxScale = zoomMinScale + (((scaleX - f) / (this.LJIILL - f)) * (xrFloatingWindowParam.getZoomMaxScale() - xrFloatingWindowParam.getZoomMinScale()));
                    }
                    XrFloatingWindowParam xrFloatingWindowParam2 = (XrFloatingWindowParam) obj;
                    this.LJIILJJIL = xrFloatingWindowParam2.getZoomMinScale();
                    this.LJIILL = xrFloatingWindowParam2.getZoomMaxScale();
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(LIZJ(), new FrameLayout.LayoutParams(xrFloatingWindowParam2.getWindowWidth(), xrFloatingWindowParam2.getWindowHeight()));
                    LIZJ().requestLayout();
                    LIZJ().setScaleX(zoomMaxScale);
                    LIZJ().setScaleY(zoomMaxScale);
                    return;
                }
                return;
            }
            WindowManager.LayoutParams layoutParams2 = this.LIZLLL;
            if (layoutParams2 != null) {
                layoutParams2.width = ((XrFloatingWindowParam) obj).getWindowWidth();
            }
            WindowManager.LayoutParams layoutParams3 = this.LIZLLL;
            if (layoutParams3 != null) {
                layoutParams3.height = ((XrFloatingWindowParam) obj).getWindowHeight();
            }
            if (this.LJIILIIL && (layoutParams = this.LIZLLL) != null) {
                float foldPercent = LIZJ().getFoldPercent();
                if (foldPercent == 0.0f) {
                    try {
                        LIZLLL().updateViewLayout(this.LJ, layoutParams);
                    } catch (Exception e2) {
                        CatcherTrace.reportThrowable(e2, "c.b.a.x.flo1.xrf", "oflouie", "java/lang/Exception", ProfileManager.VERSION);
                    }
                    FrameLayout frameLayout2 = this.LJ;
                    if (frameLayout2 != null) {
                        frameLayout2.invalidate();
                    }
                    FloatingView.LIZIZ(LIZJ(), false, false, 7);
                    return;
                }
                if (foldPercent <= 0.0f) {
                    iLIZJ = (-((XrFloatingWindowParam) obj).getWindowWidth()) + LIZJ().LIZJ(false);
                } else {
                    iLIZJ = C1822360xPj.LIZJ(this.LIZ) - LIZJ().LIZJ(true);
                }
                layoutParams.x = iLIZJ;
                try {
                    LIZLLL().updateViewLayout(this.LJ, layoutParams);
                    Result.m1866constructorimpl(Unit.INSTANCE);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.a.x.flo1.xrf", "oflouie", "java/lang/Throwable", ProfileManager.VERSION);
                    Result.m1866constructorimpl(ResultKt.createFailure(th));
                }
                XQContext.INSTANCE.getMainHandler().post(new Runnable() { // from class: X.0xRx
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        XrFloatingWindow.FloatingView.LIZIZ(this.a.LIZJ(), false, false, 7);
                    }
                });
                return;
            }
            return;
        }
        if (i == IXrFloatWindow.FloatingUIEvent.ADAPT_FOR_PAD_ROTATION.getValue()) {
            if ((obj instanceof Boolean) && ((Boolean) XrDeviceUtils.LIZ.getValue()).booleanValue() && ((Boolean) XrDeviceUtils.LIZIZ.getValue()).booleanValue() && this.LIZLLL != null) {
                TimonTransmit.android_view_View_post(LIZJ(), new Runnable() { // from class: X.0xRy
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        XrFloatingWindow.FloatingView.LIZIZ(this.a.LIZJ(), false, false, 7);
                    }
                });
                return;
            }
            return;
        }
        if (i != IXrFloatWindow.FloatingUIEvent.UPDATE_POSITION_FOR_KEYBOARD.getValue() || !(obj instanceof Pair)) {
            return;
        }
        Pair pair = (Pair) obj;
        if ((pair.getFirst() instanceof Boolean) && Intrinsics.areEqual(pair.getFirst(), Boolean.TRUE)) {
            this.LJIIIZ = true;
            if (this.LIZLLL != null) {
                float top = r0.y + LIZJ().getTop();
                C1822380xPl c1822380xPl = C1822380xPl.LIZ;
                Context context = this.LIZ;
                c1822380xPl.getClass();
                float fLIZ = C1822380xPl.LIZ(context);
                if (top < 0.0f) {
                    topMargin = this.LIZIZ.getTopMargin();
                } else {
                    if (top > fLIZ - this.LIZIZ.getBottomMargin()) {
                        top = fLIZ - this.LIZIZ.getBottomMargin();
                    }
                    topMargin = (int) top;
                }
                float windowHeight = (fLIZ - topMargin) - this.LIZIZ.getWindowHeight();
                if (pair.getSecond() instanceof Integer) {
                    Intrinsics.checkNotNull(pair.getSecond(), "null cannot be cast to non-null type kotlin.Int");
                    if (windowHeight < ((Integer) r1).intValue()) {
                        this.LJIIJ = true;
                        FloatingView floatingViewLIZJ = LIZJ();
                        Intrinsics.checkNotNull(floatingViewLIZJ.n.LIZLLL);
                        float left = r0.x + floatingViewLIZJ.n.LIZJ().getLeft();
                        Intrinsics.checkNotNull(floatingViewLIZJ.n.LIZLLL);
                        float top2 = r0.y + floatingViewLIZJ.n.LIZJ().getTop();
                        floatingViewLIZJ.n.LIZJ().getMeasuredHeight();
                        float measuredWidth = (left + (floatingViewLIZJ.n.LIZJ().getMeasuredWidth() + left)) / 2;
                        Context context2 = floatingViewLIZJ.getContext();
                        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                        float fLIZIZ = C1822380xPl.LIZIZ(context2);
                        Context context3 = floatingViewLIZJ.getContext();
                        Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
                        float fLIZ2 = C1822380xPl.LIZ(context3);
                        if (measuredWidth >= fLIZIZ / 2.0f) {
                            z = true;
                        } else {
                            z = false;
                        }
                        floatingViewLIZJ.l = z;
                        if (top2 < 0.0f) {
                            numValueOf = Integer.valueOf(floatingViewLIZJ.n.LIZIZ.getTopMargin());
                        } else if (top2 > fLIZ2 - floatingViewLIZJ.n.LIZIZ.getBottomMargin()) {
                            numValueOf = Integer.valueOf((int) (fLIZ2 - floatingViewLIZJ.n.LIZIZ.getBottomMargin()));
                        } else {
                            numValueOf = Integer.valueOf((int) top2);
                        }
                        floatingViewLIZJ.k = numValueOf;
                        float foldPercent2 = floatingViewLIZJ.getFoldPercent();
                        if (foldPercent2 == 0.0f) {
                            rightMargin = (fLIZIZ - floatingViewLIZJ.n.LIZIZ.getRightMargin()) - floatingViewLIZJ.n.LIZIZ.getWindowWidth();
                        } else {
                            if (foldPercent2 > 0.0f) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("goDefaultPosition need fold due to foldPercent=");
                            sb2.append(foldPercent2);
                            sb2.append(", isRight=");
                            sb2.append(z2);
                            xrRtcLogger.LJI("XrFloatingWindow", StringBuilderCache.release(sb2));
                            float fLIZJ = floatingViewLIZJ.LIZJ(z2);
                            if (z2) {
                                rightMargin = fLIZIZ - fLIZJ;
                            } else {
                                rightMargin = fLIZJ + (-floatingViewLIZJ.getWidth());
                            }
                        }
                        Intrinsics.checkNotNull(floatingViewLIZJ.n.LIZLLL);
                        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(r0.x, rightMargin);
                        valueAnimatorOfFloat.addUpdateListener(floatingViewLIZJ.n.LJIJJLI);
                        AnimatorSet animatorSet = floatingViewLIZJ.j;
                        if (animatorSet != null) {
                            animatorSet.playTogether(valueAnimatorOfFloat);
                        }
                        int iLIZIZ2 = C1822370xPk.LIZIZ();
                        if (XrDeviceUtils.LIZ()) {
                            while (iLIZIZ2 > ((int) (Math.min(fLIZ2, fLIZIZ) - floatingViewLIZJ.n.LIZIZ.getWindowHeight()))) {
                                iLIZIZ2 /= 2;
                            }
                        }
                        Intrinsics.checkNotNull(floatingViewLIZJ.n.LIZLLL);
                        ValueAnimator valueAnimatorOfFloat2 = ValueAnimator.ofFloat(r0.y, iLIZIZ2);
                        valueAnimatorOfFloat2.addUpdateListener(floatingViewLIZJ.n.LJJ);
                        AnimatorSet animatorSet2 = floatingViewLIZJ.j;
                        if (animatorSet2 != null) {
                            animatorSet2.playTogether(valueAnimatorOfFloat2);
                        }
                        AnimatorSet animatorSet3 = floatingViewLIZJ.j;
                        if (animatorSet3 != null) {
                            animatorSet3.setInterpolator(PathInterpolatorCompat.create(0.15f, 0.12f, 0.0f, 1.0f));
                        }
                        AnimatorSet animatorSet4 = floatingViewLIZJ.j;
                        if (animatorSet4 != null) {
                            animatorSet4.setDuration(400L);
                        }
                        AnimatorSet animatorSet5 = floatingViewLIZJ.j;
                        if (animatorSet5 != null) {
                            animatorSet5.start();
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
        this.LJIIIZ = false;
        if (this.LJIIJ && !this.LJIIJJI && this.LIZLLL != null) {
            FloatingView floatingViewLIZJ2 = LIZJ();
            Integer num = floatingViewLIZJ2.k;
            if (num != null) {
                XrFloatingWindow xrFloatingWindow = floatingViewLIZJ2.n;
                int iIntValue = num.intValue();
                Intrinsics.checkNotNull(xrFloatingWindow.LIZLLL);
                xrFloatingWindow.LIZJ().getLeft();
                xrFloatingWindow.LIZJ().getMeasuredWidth();
                Intrinsics.checkNotNull(xrFloatingWindow.LIZLLL);
                xrFloatingWindow.LIZJ().getTop();
                C1822380xPl c1822380xPl2 = C1822380xPl.LIZ;
                Context context4 = floatingViewLIZJ2.getContext();
                Intrinsics.checkNotNullExpressionValue(context4, "getContext(...)");
                c1822380xPl2.getClass();
                float fLIZIZ2 = C1822380xPl.LIZIZ(context4);
                Context context5 = floatingViewLIZJ2.getContext();
                Intrinsics.checkNotNullExpressionValue(context5, "getContext(...)");
                float fLIZ3 = C1822380xPl.LIZ(context5);
                float foldPercent3 = floatingViewLIZJ2.getFoldPercent();
                if (foldPercent3 == 0.0f) {
                    if (floatingViewLIZJ2.l) {
                        leftMargin = (fLIZIZ2 - xrFloatingWindow.LIZIZ.getRightMargin()) - xrFloatingWindow.LIZIZ.getWindowWidth();
                    } else {
                        leftMargin = xrFloatingWindow.LIZIZ.getLeftMargin();
                    }
                } else {
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("goScreenBottom need fold due to foldPercent=");
                    sb3.append(foldPercent3);
                    sb3.append(" is Right=");
                    sb3.append(floatingViewLIZJ2.l);
                    xrRtcLogger.LJI("XrFloatingWindow", StringBuilderCache.release(sb3));
                    float fLIZJ2 = floatingViewLIZJ2.LIZJ(floatingViewLIZJ2.l);
                    if (floatingViewLIZJ2.l) {
                        leftMargin = fLIZIZ2 - fLIZJ2;
                    } else {
                        leftMargin = fLIZJ2 + (-floatingViewLIZJ2.getWidth());
                    }
                }
                Intrinsics.checkNotNull(xrFloatingWindow.LIZLLL);
                ValueAnimator valueAnimatorOfFloat3 = ValueAnimator.ofFloat(r0.x, leftMargin);
                valueAnimatorOfFloat3.addUpdateListener(xrFloatingWindow.LJIJJLI);
                AnimatorSet animatorSet6 = floatingViewLIZJ2.j;
                if (animatorSet6 != null) {
                    animatorSet6.playTogether(valueAnimatorOfFloat3);
                }
                if (XrDeviceUtils.LIZ()) {
                    while (iIntValue > ((int) (Math.min(fLIZ3, fLIZIZ2) - xrFloatingWindow.LIZIZ.getWindowHeight()))) {
                        iIntValue /= 2;
                    }
                }
                Intrinsics.checkNotNull(xrFloatingWindow.LIZLLL);
                ValueAnimator valueAnimatorOfFloat4 = ValueAnimator.ofFloat(r0.y, iIntValue);
                valueAnimatorOfFloat4.addUpdateListener(xrFloatingWindow.LJJ);
                AnimatorSet animatorSet7 = floatingViewLIZJ2.j;
                if (animatorSet7 != null) {
                    animatorSet7.playTogether(valueAnimatorOfFloat4);
                }
                AnimatorSet animatorSet8 = floatingViewLIZJ2.j;
                if (animatorSet8 != null) {
                    animatorSet8.setInterpolator(PathInterpolatorCompat.create(0.15f, 0.12f, 0.0f, 1.0f));
                }
                AnimatorSet animatorSet9 = floatingViewLIZJ2.j;
                if (animatorSet9 != null) {
                    animatorSet9.setDuration(400L);
                }
                AnimatorSet animatorSet10 = floatingViewLIZJ2.j;
                if (animatorSet10 != null) {
                    animatorSet10.start();
                }
            }
            floatingViewLIZJ2.k = null;
        }
        this.LJIIJ = false;
        this.LJIIJJI = false;
    }
}
