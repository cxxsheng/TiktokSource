package com.bytedance.ies.ugc.aweme.photos.ui.scale.photodraweeview;

import X.C1H11;
import X.C1H12;
import X.C2355041H0p;
import X.C2355051H0q;
import X.InterfaceC1664930tJo;
import X.InterfaceC1665970tLU;
import X.RunnableC2355131H0y;
import android.graphics.Matrix;
import android.graphics.RectF;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.view.animation.Interpolator;
import androidx.core.view.GestureDetectorCompat;
import androidx.viewpager.widget.ViewPager;
import com.GlobalProxyLancet;
import com.bytedance.android.horizon.view.HandyViewPager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.aweme.photos.ui.scale.photodraweeview.Attacher;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import com.facebook.drawee.generic.GenericDraweeHierarchy;
import com.facebook.drawee.view.DraweeView;
import java.lang.ref.WeakReference;
import java.lang.reflect.Field;
import java.util.Locale;
import t.TimonTransmit;

/* loaded from: classes48.dex */
public final class Attacher implements View.OnTouchListener, InterfaceC1665970tLU {
    public C1H12 a;
    public final C2355041H0p h;
    public final GestureDetectorCompat i;
    public final WeakReference<DraweeView<GenericDraweeHierarchy>> p;
    public C1H11 q;
    public View.OnLongClickListener r;
    public InterfaceC1665970tLU s;
    public final float[] b = new float[9];
    public final RectF c = new RectF();
    public final Interpolator d = new AccelerateDecelerateInterpolator();
    public final float e = 1.0f;
    public final float f = 999.0f;
    public final long g = 200;
    public boolean j = false;
    public final boolean k = true;
    public int l = 2;

    /* renamed from: m, reason: collision with root package name */
    public final Matrix f7808m = new Matrix();
    public int n = -1;
    public int o = -1;

    /* renamed from: t, reason: collision with root package name */
    public float f7809t = 3.0f;
    public boolean u = false;
    public float v = 1.0f;
    public InterfaceC1664930tJo w = null;

    @Override // X.InterfaceC1665970tLU
    public final void LJII(float f, MotionEvent motionEvent) {
    }

    @Override // X.InterfaceC1665970tLU
    public final void onTap() {
    }

    @Override // X.InterfaceC1665970tLU
    public final void LJIIJ() {
        InterfaceC1665970tLU interfaceC1665970tLU = this.s;
        if (interfaceC1665970tLU != null) {
            interfaceC1665970tLU.LJIIJ();
        }
    }

    @Override // X.InterfaceC1665970tLU
    public final void LJIILLIIL() {
        InterfaceC1665970tLU interfaceC1665970tLU = this.s;
        if (interfaceC1665970tLU != null) {
            interfaceC1665970tLU.LJIILLIIL();
        }
    }

    public final DraweeView<GenericDraweeHierarchy> LJ() {
        return this.p.get();
    }

    public final void LIZ() {
        DraweeView<GenericDraweeHierarchy> draweeViewLJ = LJ();
        if (draweeViewLJ != null && LIZIZ()) {
            draweeViewLJ.invalidate();
        }
    }

    public final float LJIIIZ() {
        this.f7808m.getValues(this.b);
        float fPow = (float) Math.pow(this.b[0], 2.0d);
        this.f7808m.getValues(this.b);
        return (float) Math.sqrt(fPow + ((float) Math.pow(this.b[3], 2.0d)));
    }

    public final boolean LJIILIIL() {
        if (Float.parseFloat(String.format(Locale.ENGLISH, "%.1f", Float.valueOf(LJIIIZ()))) != this.e) {
            return true;
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0039  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x004d  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x005c  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0075  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean LIZIZ() {
        /*
            r10 = this;
            android.graphics.Matrix r0 = r10.f7808m
            android.graphics.RectF r7 = r10.LIZJ(r0)
            r6 = 0
            if (r7 != 0) goto La
            return r6
        La:
            float r3 = r7.height()
            float r9 = r7.width()
            com.facebook.drawee.view.DraweeView r2 = r10.LJ()
            if (r2 == 0) goto L87
            int r1 = r2.getHeight()
            int r0 = r2.getPaddingTop()
            int r1 = r1 - r0
            int r0 = r2.getPaddingBottom()
            int r1 = r1 - r0
        L26:
            float r4 = (float) r1
            int r0 = (r3 > r4 ? 1 : (r3 == r4 ? 0 : -1))
            r8 = 1073741824(0x40000000, float:2.0)
            r5 = 0
            if (r0 > 0) goto L77
            float r4 = r4 - r3
            float r4 = r4 / r8
            float r1 = r7.top
        L32:
            float r4 = r4 - r1
        L33:
            com.facebook.drawee.view.DraweeView r2 = r10.LJ()
            if (r2 == 0) goto L75
            int r1 = r2.getWidth()
            int r0 = r2.getPaddingLeft()
            int r1 = r1 - r0
            int r0 = r2.getPaddingRight()
            int r1 = r1 - r0
        L47:
            float r3 = (float) r1
            int r0 = (r9 > r3 ? 1 : (r9 == r3 ? 0 : -1))
            r2 = 1
            if (r0 > 0) goto L5c
            float r3 = r3 - r9
            float r3 = r3 / r8
            float r0 = r7.left
            float r5 = r3 - r0
            r0 = 2
            r10.l = r0
        L56:
            android.graphics.Matrix r0 = r10.f7808m
            r0.postTranslate(r5, r4)
            return r2
        L5c:
            float r1 = r7.left
            int r0 = (r1 > r5 ? 1 : (r1 == r5 ? 0 : -1))
            if (r0 <= 0) goto L66
            float r5 = -r1
            r10.l = r6
            goto L56
        L66:
            float r1 = r7.right
            int r0 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r0 >= 0) goto L71
            float r5 = r3 - r1
            r10.l = r2
            goto L56
        L71:
            r0 = -1
            r10.l = r0
            goto L56
        L75:
            r1 = 0
            goto L47
        L77:
            float r1 = r7.top
            int r0 = (r1 > r5 ? 1 : (r1 == r5 ? 0 : -1))
            if (r0 <= 0) goto L7f
            float r4 = -r1
            goto L33
        L7f:
            float r1 = r7.bottom
            int r0 = (r1 > r4 ? 1 : (r1 == r4 ? 0 : -1))
            if (r0 < 0) goto L32
            r4 = 0
            goto L33
        L87:
            r1 = 0
            goto L26
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.ies.ugc.aweme.photos.ui.scale.photodraweeview.Attacher.LIZIZ():boolean");
    }

    @Override // X.InterfaceC1665970tLU
    public final void LJI(C2355051H0q c2355051H0q) {
        InterfaceC1665970tLU interfaceC1665970tLU = this.s;
        if (interfaceC1665970tLU != null) {
            interfaceC1665970tLU.LJI(c2355051H0q);
        }
    }

    public final RectF LIZJ(Matrix matrix) {
        DraweeView<GenericDraweeHierarchy> draweeViewLJ = LJ();
        if (draweeViewLJ != null) {
            int i = this.o;
            if (i == -1 && this.n == -1) {
                return null;
            }
            this.c.set(0.0f, 0.0f, i, this.n);
            ((GenericDraweeHierarchy) draweeViewLJ.getHierarchy()).getActualImageBounds(this.c);
            matrix.mapRect(this.c);
            return this.c;
        }
        return null;
    }

    public Attacher(DraweeView<GenericDraweeHierarchy> draweeView) {
        this.p = new WeakReference<>(draweeView);
        draweeView.getContext();
        this.h = new C2355041H0p(draweeView.getContext(), this);
        GestureDetectorCompat gestureDetectorCompat = new GestureDetectorCompat(draweeView.getContext(), new GestureDetector.SimpleOnGestureListener() { // from class: X.1H10
            @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
            public final void onLongPress(MotionEvent motionEvent) {
                super.onLongPress(motionEvent);
                Attacher attacher = this.a;
                View.OnLongClickListener onLongClickListener = attacher.r;
                if (onLongClickListener != null) {
                    onLongClickListener.onLongClick(attacher.LJ());
                }
            }
        });
        this.i = gestureDetectorCompat;
        gestureDetectorCompat.setOnDoubleTapListener(new GestureDetector.OnDoubleTapListener(this) { // from class: X.1H0v
            public Attacher a;

            @Override // android.view.GestureDetector.OnDoubleTapListener
            public final boolean onDoubleTapEvent(MotionEvent motionEvent) {
                return false;
            }

            {
                this.a = this;
            }

            @Override // android.view.GestureDetector.OnDoubleTapListener
            public final boolean onDoubleTap(MotionEvent motionEvent) {
                C1H11 c1h11;
                Attacher attacher = this.a;
                if (attacher != null && (c1h11 = attacher.q) != null) {
                    c1h11.LJII(attacher.LJIIIZ(), motionEvent);
                    return true;
                }
                return false;
            }

            @Override // android.view.GestureDetector.OnDoubleTapListener
            public final boolean onSingleTapConfirmed(MotionEvent motionEvent) {
                Attacher attacher = this.a;
                if (attacher == null) {
                    return false;
                }
                if (attacher.LJIIIZ() != 1.0f) {
                    try {
                        this.a.LJIIIZ();
                        float x = motionEvent.getX();
                        float y = motionEvent.getY();
                        if (this.a.LJ() == null) {
                            return false;
                        }
                        Attacher attacher2 = this.a;
                        if (attacher2.q != null) {
                            attacher2.LIZIZ();
                            RectF rectFLIZJ = attacher2.LIZJ(attacher2.f7808m);
                            if (rectFLIZJ != null && rectFLIZJ.contains(x, y)) {
                                rectFLIZJ.width();
                                rectFLIZJ.height();
                                this.a.q.LJIIJJI();
                                return true;
                            }
                        }
                        C1H11 c1h11 = this.a.q;
                        if (c1h11 == null) {
                            return false;
                        }
                        motionEvent.getX();
                        motionEvent.getY();
                        c1h11.LJIIIZ();
                        return true;
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.b.ie.u.aw.ph.ui.sca16.pho1.def33", "onSingleTapConfirmed", "java/lang/Exception", ProfileManager.VERSION);
                    }
                } else {
                    Attacher attacher3 = this.a;
                    if (attacher3.q != null) {
                        attacher3.LJ();
                        C1H11 c1h112 = this.a.q;
                        motionEvent.getX();
                        motionEvent.getY();
                        c1h112.LJIIIZ();
                        return true;
                    }
                }
                return false;
            }
        });
    }

    public final int LJIIJJI(float f) {
        InterfaceC1664930tJo interfaceC1664930tJo;
        RectF rectFLIZJ = LIZJ(this.f7808m);
        if (rectFLIZJ != null && (interfaceC1664930tJo = this.w) != null) {
            int top = interfaceC1664930tJo.LIZJ().getTop();
            int i = (int) rectFLIZJ.top;
            if (f > 0.0f && (Math.abs(i) < top || Math.abs(i) - f < top)) {
                return 1;
            }
            int bottom = this.w.LIZJ().getBottom();
            int i2 = (int) rectFLIZJ.bottom;
            if (f < 0.0f) {
                if (i2 < bottom || i2 + f < bottom) {
                    return -1;
                }
                return 0;
            }
            return 0;
        }
        return 0;
    }

    @Override // X.InterfaceC1665970tLU
    public final void LJFF(C2355051H0q c2355051H0q) {
        InterfaceC1665970tLU interfaceC1665970tLU = this.s;
        if (interfaceC1665970tLU != null) {
            interfaceC1665970tLU.LJFF(c2355051H0q);
        }
        DraweeView<GenericDraweeHierarchy> draweeViewLJ = LJ();
        if (draweeViewLJ != null && LJIIIZ() < this.e) {
            LIZIZ();
            RectF rectFLIZJ = LIZJ(this.f7808m);
            if (rectFLIZJ != null) {
                TimonTransmit.android_view_View_post(draweeViewLJ, new RunnableC2355131H0y(this, LJIIIZ(), this.e, rectFLIZJ.centerX(), rectFLIZJ.centerY()));
                LJIIJ();
            }
        }
        DraweeView<GenericDraweeHierarchy> draweeViewLJ2 = LJ();
        if (draweeViewLJ2 != null && LJIIIZ() > this.f7809t) {
            LIZIZ();
            RectF rectFLIZJ2 = LIZJ(this.f7808m);
            if (rectFLIZJ2 != null) {
                if (this.u) {
                    TimonTransmit.android_view_View_post(draweeViewLJ2, new RunnableC2355131H0y(this, LJIIIZ(), this.f7809t, c2355051H0q.LIZIZ, c2355051H0q.LIZJ));
                } else {
                    TimonTransmit.android_view_View_post(draweeViewLJ2, new RunnableC2355131H0y(this, LJIIIZ(), this.f7809t, rectFLIZJ2.centerX(), rectFLIZJ2.centerY()));
                }
                LJIILLIIL();
            }
        }
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        boolean z;
        boolean z2;
        boolean z3;
        VelocityTracker velocityTracker;
        int i;
        ViewParent parent;
        int actionMasked = motionEvent.getActionMasked();
        boolean z4 = false;
        if (actionMasked != 0) {
            if ((actionMasked == 1 || actionMasked == 3) && (parent = view.getParent()) != null) {
                parent.requestDisallowInterceptTouchEvent(false);
            }
        } else {
            ViewParent parent2 = view.getParent();
            if (parent2 != null) {
                parent2.requestDisallowInterceptTouchEvent(true);
            }
        }
        C2355041H0p c2355041H0p = this.h;
        C2355051H0q c2355051H0q = c2355041H0p.LIZJ;
        boolean z5 = c2355051H0q.LJIIIIZZ;
        boolean z6 = c2355041H0p.LJFF;
        c2355051H0q.LIZJ(motionEvent);
        int actionMasked2 = motionEvent.getActionMasked();
        if (actionMasked2 != 0) {
            if (actionMasked2 != 1 && actionMasked2 != 3) {
                if (actionMasked2 == 6) {
                    int actionIndex = motionEvent.getActionIndex();
                    if (motionEvent.getPointerId(actionIndex) == c2355041H0p.LJIIIIZZ) {
                        if (actionIndex == 0) {
                            i = 1;
                        } else {
                            i = 0;
                        }
                        c2355041H0p.LJIIIIZZ = motionEvent.getPointerId(i);
                        c2355041H0p.LJI = motionEvent.getX(i);
                        c2355041H0p.LJII = motionEvent.getY(i);
                    }
                }
            } else {
                c2355041H0p.LJIIIIZZ = -1;
            }
        } else {
            c2355041H0p.LJIIIIZZ = motionEvent.getPointerId(0);
        }
        int i2 = c2355041H0p.LJIIIIZZ;
        if (i2 == -1) {
            i2 = 0;
        }
        c2355041H0p.LJIIIZ = motionEvent.findPointerIndex(i2);
        if (actionMasked2 != 0) {
            if (actionMasked2 != 1) {
                if (actionMasked2 != 2) {
                    if (actionMasked2 == 3 && (velocityTracker = c2355041H0p.LJ) != null) {
                        velocityTracker.recycle();
                        c2355041H0p.LJ = null;
                    }
                } else {
                    float fLIZIZ = c2355041H0p.LIZIZ(motionEvent);
                    float fLIZJ = c2355041H0p.LIZJ(motionEvent);
                    float f = fLIZIZ - c2355041H0p.LJI;
                    float f2 = fLIZJ - c2355041H0p.LJII;
                    if (!c2355041H0p.LJFF) {
                        if (Math.sqrt((f * f) + (f2 * f2)) >= c2355041H0p.LIZ) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        c2355041H0p.LJFF = z3;
                    }
                    if (c2355041H0p.LJFF) {
                        c2355041H0p.LIZLLL.LJIILJJIL(motionEvent, f, f2);
                        c2355041H0p.LJI = fLIZIZ;
                        c2355041H0p.LJII = fLIZJ;
                        VelocityTracker velocityTracker2 = c2355041H0p.LJ;
                        if (velocityTracker2 != null) {
                            velocityTracker2.addMovement(motionEvent);
                        }
                    }
                }
            } else {
                if (c2355041H0p.LJFF && c2355041H0p.LJ != null) {
                    c2355041H0p.LJI = c2355041H0p.LIZIZ(motionEvent);
                    c2355041H0p.LJII = c2355041H0p.LIZJ(motionEvent);
                    c2355041H0p.LJ.addMovement(motionEvent);
                    c2355041H0p.LJ.computeCurrentVelocity(1000);
                    float xVelocity = c2355041H0p.LJ.getXVelocity();
                    float yVelocity = c2355041H0p.LJ.getYVelocity();
                    if (Math.max(Math.abs(xVelocity), Math.abs(yVelocity)) >= c2355041H0p.LIZIZ) {
                        c2355041H0p.LIZLLL.LJIIL(c2355041H0p.LJI, c2355041H0p.LJII, -xVelocity, -yVelocity);
                    }
                }
                VelocityTracker velocityTracker3 = c2355041H0p.LJ;
                if (velocityTracker3 != null) {
                    velocityTracker3.recycle();
                    c2355041H0p.LJ = null;
                }
            }
        } else {
            VelocityTracker velocityTrackerObtain = VelocityTracker.obtain();
            c2355041H0p.LJ = velocityTrackerObtain;
            if (velocityTrackerObtain != null) {
                velocityTrackerObtain.addMovement(motionEvent);
            }
            c2355041H0p.LJI = c2355041H0p.LIZIZ(motionEvent);
            c2355041H0p.LJII = c2355041H0p.LIZJ(motionEvent);
            c2355041H0p.LJFF = false;
        }
        if (!z5 && !this.h.LIZJ.LJIIIIZZ) {
            z = true;
        } else {
            z = false;
        }
        if (!z6 && !this.h.LJFF) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (z && z2) {
            z4 = true;
        }
        this.j = z4;
        if (this.i.onTouchEvent(motionEvent)) {
            return true;
        }
        return LJIILIIL();
    }

    @Override // X.InterfaceC1665970tLU
    public final void LIZLLL(float f, float f2, float f3) {
        LJIIIIZZ(f, f2, f3, 0.0f, 0.0f);
    }

    @Override // X.InterfaceC1665970tLU
    public final void LJIILJJIL(MotionEvent motionEvent, float f, float f2) {
        DraweeView<GenericDraweeHierarchy> draweeViewLJ = LJ();
        InterfaceC1665970tLU interfaceC1665970tLU = this.s;
        if (interfaceC1665970tLU != null) {
            interfaceC1665970tLU.LJIILJJIL(motionEvent, f, f2);
        }
        if (draweeViewLJ != null && !this.h.LIZJ.LJIIIIZZ) {
            if (LJIIJJI(f2) != 0) {
                f2 = 0.0f;
            }
            Matrix matrix = this.f7808m;
            float f3 = this.v;
            matrix.postTranslate(f * f3, f2 * f3);
            LIZ();
            ViewParent parent = draweeViewLJ.getParent();
            if (parent == null) {
                return;
            }
            if (this.k && !this.h.LIZJ.LJIIIIZZ && !this.j) {
                C1H12 c1h12 = this.a;
                if (c1h12 != null) {
                    c1h12.intercept();
                    return;
                }
                int i = this.l;
                if (i != 2) {
                    if (i == 0) {
                        if (f < 1.0f) {
                            return;
                        }
                    } else if (i != 1 || f > -1.0f) {
                        return;
                    }
                }
                parent.requestDisallowInterceptTouchEvent(false);
                while (!(parent instanceof ViewPager) && !(parent instanceof HandyViewPager) && (parent = parent.getParent()) != null) {
                    try {
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.b.ie.u.aw.ph.ui.sca16.pho1.Attacher", "onDrag", "java/lang/Throwable", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
                    }
                }
                Field declaredField = ViewPager.class.getDeclaredField("mInitialMotionX");
                Field declaredField2 = ViewPager.class.getDeclaredField("mInitialMotionY");
                Field declaredField3 = ViewPager.class.getDeclaredField("mLastMotionX");
                Field declaredField4 = ViewPager.class.getDeclaredField("mLastMotionY");
                declaredField.setAccessible(true);
                declaredField2.setAccessible(true);
                declaredField3.setAccessible(true);
                declaredField4.setAccessible(true);
                float scaledPagingTouchSlop = ViewConfiguration.get(((ViewGroup) parent).getContext()).getScaledPagingTouchSlop();
                declaredField.set(parent, Float.valueOf((motionEvent.getRawX() - scaledPagingTouchSlop) + 1.0f));
                declaredField3.set(parent, Float.valueOf((motionEvent.getRawX() - scaledPagingTouchSlop) - 1.0f));
                declaredField2.set(parent, Float.valueOf(motionEvent.getY()));
                declaredField4.set(parent, Float.valueOf(motionEvent.getY()));
                if (LJIIIZ() > 1.0f) {
                    ((ViewGroup) parent).onInterceptTouchEvent(MotionEvent.obtain(motionEvent.getDownTime(), motionEvent.getEventTime(), motionEvent.getAction(), motionEvent.getRawX(), motionEvent.getY(), motionEvent.getMetaState()));
                    return;
                } else {
                    EnsureManager.ensureNotReachHere("attacher scale <= 1.0f can not switch viewpager");
                    return;
                }
            }
            parent.requestDisallowInterceptTouchEvent(true);
        }
    }

    @Override // X.InterfaceC1665970tLU
    public final void LJIIL(float f, float f2, float f3, float f4) {
        InterfaceC1665970tLU interfaceC1665970tLU;
        if (LJ() != null && (interfaceC1665970tLU = this.s) != null) {
            interfaceC1665970tLU.LJIIL(f, f2, f3, f4);
        }
    }

    public final void LJIILL(float f, float f2, float f3, boolean z) {
        DraweeView<GenericDraweeHierarchy> draweeViewLJ = LJ();
        if (draweeViewLJ != null && f >= this.e && f <= this.f) {
            if (z) {
                TimonTransmit.android_view_View_post(draweeViewLJ, new RunnableC2355131H0y(this, LJIIIZ(), f, f2, f3));
            } else {
                this.f7808m.setScale(f, f, f2, f3);
                LIZ();
            }
        }
    }

    @Override // X.InterfaceC1665970tLU
    public final void LJIIIIZZ(float f, float f2, float f3, float f4, float f5) {
        if (LJIIIZ() < this.f || f < 1.0f) {
            InterfaceC1665970tLU interfaceC1665970tLU = this.s;
            if (interfaceC1665970tLU != null) {
                interfaceC1665970tLU.LJIIIIZZ(f, f2, f3, f4, f5);
            }
            this.f7808m.postScale(f, f, f2, f3);
            LIZ();
        }
    }
}
