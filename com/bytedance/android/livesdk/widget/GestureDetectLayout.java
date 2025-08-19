package com.bytedance.android.livesdk.widget;

import X.C06OH;
import X.C0XNL;
import X.InterfaceC1551705vc;
import android.content.Context;
import android.os.SystemClock;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.FrameLayout;
import androidx.core.view.NestedScrollingParent2;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.livesdk.config.SSettingKey;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import java.lang.ref.Reference;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes34.dex */
public class GestureDetectLayout extends FrameLayout implements NestedScrollingParent2 {
    public boolean a;
    public boolean b;
    public boolean c;
    public int d;
    public int e;
    public int f;
    public int g;
    public final List<View.OnTouchListener> h;
    public final List<View.OnTouchListener> i;
    public List<WeakReference<C06OH>> j;
    public InterfaceC1551705vc k;
    public final float l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f6937m;
    public float n;
    public boolean o;
    public boolean p;
    public Boolean q;
    public C06OH r;
    public boolean s;

    @Override // androidx.core.view.NestedScrollingParent2
    public final void onNestedScroll(View view, int i, int i2, int i3, int i4, int i5) {
    }

    @Override // androidx.core.view.NestedScrollingParent2
    public final void onNestedScrollAccepted(View view, View view2, int i, int i2) {
    }

    @Override // androidx.core.view.NestedScrollingParent2
    public final boolean onStartNestedScroll(View view, View view2, int i, int i2) {
        return false;
    }

    @Override // androidx.core.view.NestedScrollingParent2
    public final void onStopNestedScroll(View view, int i) {
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        LJ(false);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        LJ(false);
    }

    @Override // android.view.View
    public final boolean performClick() {
        C06OH c06oh = this.r;
        if (c06oh != null && c06oh.LIZLLL(this)) {
            return true;
        }
        return super.performClick();
    }

    @Override // android.view.View
    public final void onWindowFocusChanged(boolean z) {
        super.onWindowFocusChanged(z);
    }

    public void setEnableSlide(boolean z) {
        this.f6937m = z;
    }

    public void setIsAnchor(Boolean bool) {
        this.q = bool;
    }

    public void setIsInMultiAnchorLink(boolean z) {
        this.c = z;
    }

    public void setIsInPk(boolean z) {
        this.a = z;
    }

    public void setIsInPkGame(boolean z) {
        this.b = z;
    }

    public void setMultiAnchorBottomY(int i) {
        this.g = i;
    }

    public void setMultiAnchorTopY(int i) {
        this.f = i;
    }

    public void setPkBottomY(int i) {
        this.e = i;
    }

    public void setPkTopY(int i) {
        this.d = i;
    }

    public void setSlideAction(InterfaceC1551705vc interfaceC1551705vc) {
        this.k = interfaceC1551705vc;
    }

    public final void LIZIZ(View.OnTouchListener onTouchListener) {
        if (onTouchListener != null && !this.i.contains(onTouchListener)) {
            this.i.add(onTouchListener);
        }
    }

    public GestureDetectLayout(Context context) {
        super(context);
        this.h = new ArrayList();
        this.i = new ArrayList();
        this.j = new ArrayList();
        this.l = 35.0f;
        this.f6937m = false;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void requestDisallowInterceptTouchEvent(boolean z) {
        super.requestDisallowInterceptTouchEvent(z);
        if (z && !this.s) {
            LJ(false);
            this.s = true;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:17:0x0030, code lost:
    
        r1.remove();
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final synchronized void LIZLLL(X.C06OH r3) {
        /*
            r2 = this;
            monitor-enter(r2)
            java.util.List<java.lang.ref.WeakReference<X.06OH>> r0 = r2.j     // Catch: java.lang.Throwable -> L37
            if (r0 == 0) goto L35
            java.util.ArrayList r0 = (java.util.ArrayList) r0     // Catch: java.lang.Throwable -> L37
            boolean r0 = r0.isEmpty()     // Catch: java.lang.Throwable -> L37
            if (r0 != 0) goto L35
            X.06OH r0 = r2.r     // Catch: java.lang.Throwable -> L37
            if (r0 != r3) goto L14
            r0 = 0
            r2.r = r0     // Catch: java.lang.Throwable -> L37
        L14:
            java.util.List<java.lang.ref.WeakReference<X.06OH>> r0 = r2.j     // Catch: java.lang.Throwable -> L37
            java.util.ArrayList r0 = (java.util.ArrayList) r0     // Catch: java.lang.Throwable -> L37
            java.util.Iterator r1 = r0.iterator()     // Catch: java.lang.Throwable -> L37
        L1c:
            boolean r0 = r1.hasNext()     // Catch: java.lang.Throwable -> L37
            if (r0 == 0) goto L33
            java.lang.Object r0 = r1.next()     // Catch: java.lang.Throwable -> L37
            java.lang.ref.WeakReference r0 = (java.lang.ref.WeakReference) r0     // Catch: java.lang.Throwable -> L37
            if (r0 == 0) goto L1c
            java.lang.Object r0 = r0.get()     // Catch: java.lang.Throwable -> L37
            if (r0 != r3) goto L1c
            r1.remove()     // Catch: java.lang.Throwable -> L37
        L33:
            monitor-exit(r2)
            return
        L35:
            monitor-exit(r2)
            return
        L37:
            r0 = move-exception
            monitor-exit(r2)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.widget.GestureDetectLayout.LIZLLL(X.06OH):void");
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x0029, code lost:
    
        ((java.util.ArrayList) r2.j).add(new java.lang.ref.WeakReference(r3));
        r2.j = com.bytedance.android.livesdk.widget.GestureBehaviorSort.LIZ(r2.j);
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final synchronized void LIZ(X.C06OH r3) {
        /*
            r2 = this;
            monitor-enter(r2)
            java.util.List<java.lang.ref.WeakReference<X.06OH>> r0 = r2.j     // Catch: java.lang.Throwable -> L3f
            if (r0 != 0) goto Lc
            java.util.ArrayList r0 = new java.util.ArrayList     // Catch: java.lang.Throwable -> L3f
            r0.<init>()     // Catch: java.lang.Throwable -> L3f
            r2.j = r0     // Catch: java.lang.Throwable -> L3f
        Lc:
            java.util.List<java.lang.ref.WeakReference<X.06OH>> r0 = r2.j     // Catch: java.lang.Throwable -> L3f
            java.util.ArrayList r0 = (java.util.ArrayList) r0     // Catch: java.lang.Throwable -> L3f
            java.util.Iterator r1 = r0.iterator()     // Catch: java.lang.Throwable -> L3f
        L14:
            boolean r0 = r1.hasNext()     // Catch: java.lang.Throwable -> L3f
            if (r0 == 0) goto L29
            java.lang.Object r0 = r1.next()     // Catch: java.lang.Throwable -> L3f
            java.lang.ref.WeakReference r0 = (java.lang.ref.WeakReference) r0     // Catch: java.lang.Throwable -> L3f
            if (r0 == 0) goto L14
            java.lang.Object r0 = r0.get()     // Catch: java.lang.Throwable -> L3f
            if (r0 != r3) goto L14
            goto L3d
        L29:
            java.util.List<java.lang.ref.WeakReference<X.06OH>> r1 = r2.j     // Catch: java.lang.Throwable -> L3f
            java.lang.ref.WeakReference r0 = new java.lang.ref.WeakReference     // Catch: java.lang.Throwable -> L3f
            r0.<init>(r3)     // Catch: java.lang.Throwable -> L3f
            java.util.ArrayList r1 = (java.util.ArrayList) r1     // Catch: java.lang.Throwable -> L3f
            r1.add(r0)     // Catch: java.lang.Throwable -> L3f
            java.util.List<java.lang.ref.WeakReference<X.06OH>> r0 = r2.j     // Catch: java.lang.Throwable -> L3f
            java.util.ArrayList r0 = com.bytedance.android.livesdk.widget.GestureBehaviorSort.LIZ(r0)     // Catch: java.lang.Throwable -> L3f
            r2.j = r0     // Catch: java.lang.Throwable -> L3f
        L3d:
            monitor-exit(r2)
            return
        L3f:
            r0 = move-exception
            monitor-exit(r2)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.widget.GestureDetectLayout.LIZ(X.06OH):void");
    }

    public final boolean LIZJ(MotionEvent motionEvent) {
        C06OH c06oh;
        int actionMasked = motionEvent.getActionMasked();
        List<WeakReference<C06OH>> list = this.j;
        boolean zLIZJ = false;
        if (list != null && !((ArrayList) list).isEmpty()) {
            Iterator it = ((ArrayList) this.j).iterator();
            MotionEvent motionEventObtain = null;
            while (it.hasNext()) {
                Reference reference = (Reference) it.next();
                if (reference != null && (c06oh = (C06OH) reference.get()) != null) {
                    if (zLIZJ) {
                        if (actionMasked != 0) {
                            if (motionEventObtain == null) {
                                long jUptimeMillis = SystemClock.uptimeMillis();
                                motionEventObtain = MotionEvent.obtain(jUptimeMillis, jUptimeMillis, 3, 0.0f, 0.0f, 0);
                            }
                            c06oh.LIZJ(motionEventObtain, this);
                        }
                    } else {
                        zLIZJ = c06oh.LIZJ(motionEvent, this);
                        if (zLIZJ) {
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("dispatchTouchEvent-performDispatchTouchEvent behavior is ");
                            sb.append(c06oh);
                            ALogger.i("GestureDetectLayout", StringBuilderCache.release(sb));
                            this.r = c06oh;
                        }
                    }
                }
            }
        }
        return zLIZJ;
    }

    public final void LJ(boolean z) {
        C06OH c06oh;
        List<WeakReference<C06OH>> list = this.j;
        if (list != null && !((ArrayList) list).isEmpty()) {
            Iterator it = ((ArrayList) this.j).iterator();
            while (it.hasNext()) {
                Reference reference = (Reference) it.next();
                if (reference != null && (c06oh = (C06OH) reference.get()) != null) {
                    long jUptimeMillis = SystemClock.uptimeMillis();
                    MotionEvent motionEventObtain = MotionEvent.obtain(jUptimeMillis, jUptimeMillis, 3, 0.0f, 0.0f, 0);
                    if (z) {
                        c06oh.LIZ(motionEventObtain, this);
                    } else {
                        c06oh.LIZIZ(motionEventObtain, this);
                    }
                    motionEventObtain.recycle();
                }
            }
        }
        this.r = null;
        this.s = false;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        for (int size = ((ArrayList) this.h).size() - 1; size >= 0; size--) {
            ((View.OnTouchListener) ((ArrayList) this.h).get(size)).onTouch(this, motionEvent);
        }
        if (motionEvent != null && motionEvent.getAction() == 0 && new SSettingKey<Boolean>() { // from class: X.06OI
            {
                Boolean bool = Boolean.TRUE;
            }
        }.getValue().booleanValue()) {
            boolean zDispatchTouchEvent = super.dispatchTouchEvent(motionEvent);
            boolean zLIZJ = LIZJ(motionEvent);
            if (zDispatchTouchEvent || zLIZJ) {
                return true;
            }
            return false;
        }
        if (LIZJ(motionEvent) || super.dispatchTouchEvent(motionEvent)) {
            return true;
        }
        return false;
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        C06OH c06oh;
        int actionMasked = motionEvent.getActionMasked();
        int actionMasked2 = motionEvent.getActionMasked();
        C06OH c06oh2 = this.r;
        if (c06oh2 != null) {
            c06oh2.LIZIZ(motionEvent, this);
        } else {
            List<WeakReference<C06OH>> list = this.j;
            if (list != null && !((ArrayList) list).isEmpty()) {
                Iterator it = ((ArrayList) this.j).iterator();
                MotionEvent motionEventObtain = null;
                boolean zLIZIZ = false;
                while (it.hasNext()) {
                    Reference reference = (Reference) it.next();
                    if (reference != null && (c06oh = (C06OH) reference.get()) != null) {
                        if (zLIZIZ) {
                            if (actionMasked2 != 0) {
                                if (motionEventObtain == null) {
                                    long jUptimeMillis = SystemClock.uptimeMillis();
                                    motionEventObtain = MotionEvent.obtain(jUptimeMillis, jUptimeMillis, 3, 0.0f, 0.0f, 0);
                                }
                                c06oh.LIZIZ(motionEventObtain, this);
                            }
                        } else {
                            zLIZIZ = c06oh.LIZIZ(motionEvent, this);
                            if (zLIZIZ) {
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append("onTouchEvent-performTouchEvent behavior is ");
                                sb.append(c06oh);
                                ALogger.i("GestureDetectLayout", StringBuilderCache.release(sb));
                                this.r = c06oh;
                            }
                        }
                    }
                }
            }
        }
        if (actionMasked == 1 || actionMasked == 3) {
            LJ(false);
        }
        for (int size = ((ArrayList) this.i).size() - 1; size >= 0; size--) {
            ((View.OnTouchListener) ((ArrayList) this.i).get(size)).onTouch(this, motionEvent);
        }
        if (Boolean.TRUE != null) {
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(true, motionEvent, this);
                    return true;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.li.w.ges2", "com_bytedance_android_livesdk_widget_GestureDetectLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return true;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:66:0x0104  */
    @Override // android.view.ViewGroup
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean onInterceptTouchEvent(android.view.MotionEvent r20) {
        /*
            Method dump skipped, instructions count: 349
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.widget.GestureDetectLayout.onInterceptTouchEvent(android.view.MotionEvent):boolean");
    }

    public GestureDetectLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.h = new ArrayList();
        this.i = new ArrayList();
        this.j = new ArrayList();
        this.l = 35.0f;
        this.f6937m = false;
        this.l = ViewConfiguration.get(getContext()).getScaledTouchSlop();
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, androidx.core.view.NestedScrollingParent
    public final boolean onNestedPreFling(View view, float f, float f2) {
        try {
            return super.onNestedPreFling(view, f, f2);
        } catch (AbstractMethodError e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.w.ges2", "onespre1fli", "java/lang/AbstractMethodError", ProfileManager.VERSION);
            return false;
        }
    }

    @Override // android.view.View
    public final void setPadding(int i, int i2, int i3, int i4) {
        super.setPadding(i, i2, i3, i4);
        new Exception();
    }

    @Override // android.view.View
    public final void setPaddingRelative(int i, int i2, int i3, int i4) {
        super.setPaddingRelative(i, i2, i3, i4);
        new Exception();
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, androidx.core.view.NestedScrollingParent
    public final boolean onNestedFling(View view, float f, float f2, boolean z) {
        try {
            return super.onNestedFling(view, f, f2, z);
        } catch (AbstractMethodError e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.w.ges2", "onesfli", "java/lang/AbstractMethodError", ProfileManager.VERSION);
            return false;
        }
    }

    @Override // androidx.core.view.NestedScrollingParent2
    public final void onNestedPreScroll(View view, int i, int i2, int[] iArr, int i3) {
        InterfaceC1551705vc interfaceC1551705vc;
        if (this.f6937m && Math.abs(i) > this.l && Math.abs(i2) < this.l && i3 == 0 && (interfaceC1551705vc = this.k) != null) {
            interfaceC1551705vc.LIZ(i);
            if (iArr != null && iArr.length > 0) {
                iArr[0] = i;
            }
        }
    }
}
