package com.bytedance.creativex.recorder.gesture;

import X.AbstractC696150RCg;
import X.AbstractC707570RiS;
import X.C0R03;
import X.C0R68;
import X.C0R6D;
import X.C0RCH;
import X.C0RCJ;
import X.C680150QfK;
import X.C680170QfM;
import X.C694510R5y;
import X.C696160RCh;
import X.C696210RCm;
import X.InterfaceC419010GOi;
import X.InterfaceC680210QfQ;
import X.InterfaceC686840Qq7;
import X.InterfaceC687550QrG;
import X.InterfaceC692890Qzs;
import X.InterfaceC696110RCc;
import X.InterfaceC696120RCd;
import X.InterfaceC696140RCf;
import X.InterfaceC707600RiV;
import android.content.Context;
import android.view.MotionEvent;
import android.view.ScaleGestureDetector;
import com.bytedance.bpea.cert.token.TokenCert;
import com.bytedance.creativex.recorder.gesture.CameraGestureImpl;
import com.bytedance.creativex.recorder.gesture.api.GestureEventType;
import com.bytedance.objectcontainer.ObjectContainer;
import java.util.Collection;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.CopyOnWriteArraySet;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS314S0000000_16;
import kotlin.jvm.internal.ALambdaS847S0100000_16;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.ranges.RangesKt___RangesKt;
import kotlin.reflect.KProperty;

/* loaded from: classes9.dex */
public final class CameraGestureImpl implements C0RCH, InterfaceC680210QfQ {
    public static final /* synthetic */ KProperty<Object>[] q;
    public final Context a;
    public final boolean b;
    public final ObjectContainer c;
    public final C694510R5y<AbstractC696150RCg> d;
    public final boolean e;
    public final CopyOnWriteArrayList<InterfaceC696120RCd> f;
    public final CopyOnWriteArraySet<C0R6D> g;
    public final Lazy h;
    public final CopyOnWriteArraySet<InterfaceC696110RCc> i;
    public C0RCJ j;
    public final C680150QfK k;
    public final C680150QfK l;

    /* renamed from: m, reason: collision with root package name */
    public InterfaceC686840Qq7 f7489m;
    public final Lazy n;
    public final Lazy o;
    public final Lazy p;

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.c;
    }

    public final InterfaceC687550QrG LIZIZ() {
        return (InterfaceC687550QrG) this.k.getValue(this, q[0]);
    }

    @Override // X.C0RCH
    public final InterfaceC707600RiV zf() {
        return (InterfaceC707600RiV) this.p.getValue();
    }

    public final InterfaceC686840Qq7 LIZJ() {
        InterfaceC686840Qq7 interfaceC686840Qq7 = this.f7489m;
        if (interfaceC686840Qq7 == null) {
            Object objLJII = this.c.LJII(null, InterfaceC419010GOi.class);
            Intrinsics.checkNotNullExpressionValue(objLJII, "this.get(ALSInternalLazy…ApiComponent::class.java)");
            InterfaceC686840Qq7 interfaceC686840Qq72 = (InterfaceC686840Qq7) ((InterfaceC419010GOi) objLJII).B41(InterfaceC686840Qq7.class);
            this.f7489m = interfaceC686840Qq72;
            return interfaceC686840Qq72;
        }
        return interfaceC686840Qq7;
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(CameraGestureImpl.class, "cameraApiComponent", "getCameraApiComponent()Lcom/bytedance/creativex/recorder/camera/api/CameraApiComponent;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(CameraGestureImpl.class, "recordControlApi", "getRecordControlApi()Lcom/bytedance/creativex/recorder/camera/api/RecordControlApi;", 0);
        Reflection.property1(propertyReference1Impl2);
        q = new KProperty[]{propertyReference1Impl, propertyReference1Impl2};
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean LJI() {
        boolean z = false;
        if (Intrinsics.areEqual(LIZIZ().sz0().LIZLLL(), Boolean.FALSE)) {
            return false;
        }
        LIZIZ().Ah1(false);
        InterfaceC687550QrG interfaceC687550QrGLIZIZ = LIZIZ();
        TokenCert tokenCert = C696210RCm.LJIIIIZZ;
        if (!((Boolean) ((InterfaceC692890Qzs) this.l.getValue(this, q[1])).isRecording().getValue()).booleanValue() && this.e) {
            z = true;
        }
        interfaceC687550QrGLIZIZ.RD(true, tokenCert, "double_click", z);
        return true;
    }

    @Override // X.C0RCH
    public final void Bf(InterfaceC696110RCc intercept) {
        Intrinsics.checkNotNullParameter(intercept, "intercept");
        this.i.remove(intercept);
    }

    @Override // X.C0RCH
    public final void Cf(InterfaceC696110RCc interceptor) {
        Intrinsics.checkNotNullParameter(interceptor, "interceptor");
        this.i.add(interceptor);
    }

    @Override // X.C0RCH
    public final void Me(InterfaceC696120RCd interceptor) {
        Intrinsics.checkNotNullParameter(interceptor, "interceptor");
        this.f.remove(interceptor);
    }

    @Override // X.C0RCH
    public final void p3(C0R68 interceptor) {
        Intrinsics.checkNotNullParameter(interceptor, "interceptor");
        this.g.add(interceptor);
    }

    public final boolean LIZLLL(ScaleGestureDetector scaleGestureDetector) {
        if (!LIZIZ().l0().getCameraController().LIZLLL()) {
            return false;
        }
        return LIZIZ().f11(scaleGestureDetector);
    }

    @Override // X.C0RCH
    public final void O6(InterfaceC696140RCf intercept) {
        Intrinsics.checkNotNullParameter(intercept, "intercept");
        ((CopyOnWriteArraySet) this.h.getValue()).add(intercept);
    }

    @Override // X.C0RCH
    public final void ja(InterfaceC696120RCd interceptor) {
        Intrinsics.checkNotNullParameter(interceptor, "interceptor");
        if (!this.f.contains(interceptor)) {
            this.f.add(interceptor);
        }
    }

    @Override // X.C0RCH
    public final void yf(C696160RCh intercept) {
        Intrinsics.checkNotNullParameter(intercept, "intercept");
        ((CopyOnWriteArraySet) this.h.getValue()).remove(intercept);
    }

    @Override // X.C0RCH
    public final void Af(C0R03 gestureApiComponent) {
        Intrinsics.checkNotNullParameter(gestureApiComponent, "gestureApiComponent");
        if (this.b) {
            gestureApiComponent.Nv0(19, new AbstractC707570RiS() { // from class: X.0RCM
                public float a;
                public float b;
                public float c;

                @Override // X.C1FYZ
                public final C0RCS scene() {
                    return new C0RCS() { // from class: X.0RCY
                    };
                }

                @Override // X.AbstractC707580RiT, X.C1FYZ
                public final boolean onUp(MotionEvent motionEvent) {
                    this.b = 0.0f;
                    this.c = 0.0f;
                    return false;
                }

                @Override // X.AbstractC707580RiT, X.C1FYZ
                public final boolean onDown(MotionEvent motionEvent) {
                    float x;
                    float y = 0.0f;
                    if (motionEvent != null) {
                        x = motionEvent.getX();
                    } else {
                        x = 0.0f;
                    }
                    this.b = x;
                    if (motionEvent != null) {
                        y = motionEvent.getY();
                    }
                    this.c = y;
                    return false;
                }

                @Override // X.AbstractC707580RiT, X.C1FYZ
                public final boolean onFling(MotionEvent motionEvent, MotionEvent e2, float f, float f2) {
                    float y;
                    InterfaceC696110RCc next;
                    float x;
                    Intrinsics.checkNotNullParameter(e2, "e2");
                    Iterator it = ((CopyOnWriteArraySet) this.d.h.getValue()).iterator();
                    while (it.hasNext()) {
                        if (((InterfaceC696140RCf) it.next()).intercept()) {
                            return false;
                        }
                    }
                    Iterator<InterfaceC696110RCc> it2 = this.d.i.iterator();
                    do {
                        y = 0.0f;
                        if (it2.hasNext()) {
                            next = it2.next();
                            if (motionEvent != null) {
                                x = motionEvent.getX();
                                y = motionEvent.getY();
                            } else {
                                x = 0.0f;
                            }
                        } else {
                            if (motionEvent == null || Math.abs(motionEvent.getX() - e2.getX()) <= Math.abs(motionEvent.getY() - e2.getY())) {
                                return false;
                            }
                            boolean zLJFF = this.d.LJFF(f, this.a);
                            this.a = 0.0f;
                            return zLJFF;
                        }
                    } while (!next.LIZ(x, y));
                    return false;
                }

                @Override // X.AbstractC707580RiT, X.C1FYZ
                public final boolean onScroll(MotionEvent motionEvent, MotionEvent e2, float f, float f2) {
                    Intrinsics.checkNotNullParameter(e2, "e2");
                    if (motionEvent == null) {
                        return false;
                    }
                    Iterator it = ((CopyOnWriteArraySet) this.d.h.getValue()).iterator();
                    while (it.hasNext()) {
                        if (((InterfaceC696140RCf) it.next()).intercept()) {
                            return false;
                        }
                    }
                    Iterator<InterfaceC696110RCc> it2 = this.d.i.iterator();
                    while (it2.hasNext()) {
                        if (it2.next().LIZ(this.b, this.c)) {
                            return false;
                        }
                    }
                    int iAbs = (int) Math.abs(motionEvent.getX() - e2.getX());
                    int iAbs2 = (int) Math.abs(motionEvent.getY() - e2.getY());
                    if (iAbs <= ((Number) this.d.n.getValue()).intValue() || iAbs <= iAbs2) {
                        return false;
                    }
                    this.d.getClass();
                    float fIntValue = this.a + (f / ((Number) this.d.o.getValue()).intValue());
                    this.a = fIntValue;
                    float fCoerceIn = RangesKt___RangesKt.coerceIn(fIntValue, -1.0f, 1.0f);
                    this.a = fCoerceIn;
                    return this.d.LJ(fCoerceIn);
                }
            });
            gestureApiComponent.Nv0(20, new AbstractC707570RiS() { // from class: X.0RCQ
                @Override // X.C1FYZ
                public final C0RCS scene() {
                    return new C0RCS() { // from class: X.0RCV
                    };
                }

                public final boolean LJIIL(MotionEvent motionEvent, MotionEvent motionEvent2) {
                    if (motionEvent == null || motionEvent2 == null || !this.a.LIZIZ().Of1().isExposureSeekBarShowing() || Math.abs(motionEvent.getX() - motionEvent2.getX()) >= Math.abs(motionEvent.getY() - motionEvent2.getY())) {
                        return false;
                    }
                    return true;
                }

                @Override // X.AbstractC707580RiT, X.C1FYZ
                public final boolean onFling(MotionEvent motionEvent, MotionEvent e2, float f, float f2) {
                    Intrinsics.checkNotNullParameter(e2, "e2");
                    return LJIIL(motionEvent, e2);
                }

                @Override // X.AbstractC707580RiT, X.C1FYZ
                public final boolean onScroll(MotionEvent motionEvent, MotionEvent e2, float f, float f2) {
                    Intrinsics.checkNotNullParameter(e2, "e2");
                    if (LJIIL(motionEvent, e2)) {
                        this.a.LIZIZ().setExposureSeekBarProgress(f2);
                        return true;
                    }
                    return false;
                }
            });
            gestureApiComponent.Nv0(21, new AbstractC707570RiS() { // from class: X.0RCR
                @Override // X.C1FYZ
                public final C0RCS scene() {
                    return new C0RCS() { // from class: X.0RCW
                    };
                }

                @Override // X.AbstractC707580RiT, X.C1FYZ
                public final boolean onSingleTapConfirmed(MotionEvent e) {
                    Intrinsics.checkNotNullParameter(e, "e");
                    Iterator<InterfaceC696110RCc> it = this.a.i.iterator();
                    while (it.hasNext()) {
                        if (it.next().LIZ(e.getX(), e.getY())) {
                            return false;
                        }
                    }
                    return this.a.LIZ(e);
                }
            });
            gestureApiComponent.Nv0(22, new AbstractC707570RiS() { // from class: X.0RCK
                @Override // X.C1FYZ
                public final C0RCS scene() {
                    return new C0RCS() { // from class: X.0QqF
                    };
                }

                @Override // X.AbstractC707580RiT, X.C1FYZ
                public final boolean onDoubleClick(MotionEvent motionEvent) {
                    if (motionEvent == null) {
                        return false;
                    }
                    return this.a.LJI();
                }
            });
            gestureApiComponent.Nv0(23, new AbstractC707570RiS() { // from class: X.0RCO
                @Override // X.AbstractC707580RiT, X.C1FYZ
                public final boolean onScaleBegin(ScaleGestureDetector scaleGestureDetector) {
                    return scaleGestureDetector != null;
                }

                @Override // X.C1FYZ
                public final C0RCS scene() {
                    return new C0RCS() { // from class: X.0RCX
                    };
                }

                @Override // X.AbstractC707580RiT, X.C1FYZ
                public final boolean onScaleEnd(float f) {
                    CameraGestureImpl cameraGestureImpl = this.a;
                    cameraGestureImpl.LIZIZ().cameraScaleEnd();
                    cameraGestureImpl.d.LJI(new C696100RCb(GestureEventType.SCALE_END));
                    return true;
                }

                @Override // X.AbstractC707580RiT, X.C1FYZ
                public final boolean onScale(ScaleGestureDetector scaleGestureDetector) {
                    if (scaleGestureDetector == null) {
                        return false;
                    }
                    Iterator<InterfaceC696110RCc> it = this.a.i.iterator();
                    while (it.hasNext()) {
                        if (it.next().LIZ(scaleGestureDetector.getFocusX(), scaleGestureDetector.getFocusY())) {
                            return false;
                        }
                    }
                    return this.a.LIZLLL(scaleGestureDetector);
                }
            });
        }
    }

    public final boolean LJ(float f) {
        CopyOnWriteArrayList<InterfaceC696120RCd> copyOnWriteArrayList = this.f;
        if (!(copyOnWriteArrayList instanceof Collection) || !copyOnWriteArrayList.isEmpty()) {
            Iterator<InterfaceC696120RCd> it = copyOnWriteArrayList.iterator();
            while (it.hasNext()) {
                if (!(!it.next().LIZIZ())) {
                    return true;
                }
            }
        }
        InterfaceC686840Qq7 interfaceC686840Qq7LIZJ = LIZJ();
        if (interfaceC686840Qq7LIZJ == null) {
            return false;
        }
        return interfaceC686840Qq7LIZJ.Ya(f);
    }

    public final boolean LIZ(MotionEvent motionEvent) {
        if (!LIZIZ().l0().getCameraController().LIZLLL()) {
            return false;
        }
        CopyOnWriteArraySet<C0R6D> copyOnWriteArraySet = this.g;
        if (!(copyOnWriteArraySet instanceof Collection) || !copyOnWriteArraySet.isEmpty()) {
            Iterator<C0R6D> it = copyOnWriteArraySet.iterator();
            while (it.hasNext()) {
                if (!(!it.next().LJFF(motionEvent))) {
                    return false;
                }
            }
        }
        LIZIZ().dp0(motionEvent.getX(), motionEvent.getY());
        return true;
    }

    public final boolean LJFF(float f, float f2) {
        CopyOnWriteArrayList<InterfaceC696120RCd> copyOnWriteArrayList = this.f;
        if (!(copyOnWriteArrayList instanceof Collection) || !copyOnWriteArrayList.isEmpty()) {
            Iterator<InterfaceC696120RCd> it = copyOnWriteArrayList.iterator();
            while (it.hasNext()) {
                if (!(!it.next().LIZ())) {
                    return true;
                }
            }
        }
        C0RCJ c0rcj = this.j;
        if (c0rcj != null) {
            c0rcj.LIZ();
        }
        InterfaceC686840Qq7 interfaceC686840Qq7LIZJ = LIZJ();
        if (interfaceC686840Qq7LIZJ == null) {
            return false;
        }
        return interfaceC686840Qq7LIZJ.S0(f, f2);
    }

    public CameraGestureImpl(Context context, boolean z, ObjectContainer diContainer, C694510R5y<AbstractC696150RCg> gestureEvent, boolean z2) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        Intrinsics.checkNotNullParameter(gestureEvent, "gestureEvent");
        this.a = context;
        this.b = z;
        this.c = diContainer;
        this.d = gestureEvent;
        this.e = z2;
        this.f = new CopyOnWriteArrayList<>();
        this.g = new CopyOnWriteArraySet<>();
        this.h = LazyKt__LazyJVMKt.lazy(AFLambdaS314S0000000_16.get$arr$(27));
        this.i = new CopyOnWriteArraySet<>();
        this.k = C680170QfM.LIZ(diContainer, InterfaceC687550QrG.class);
        this.l = C680170QfM.LIZ(diContainer, InterfaceC692890Qzs.class);
        this.n = LazyKt__LazyJVMKt.lazy(new ALambdaS847S0100000_16(this, 53));
        this.o = LazyKt__LazyJVMKt.lazy(new ALambdaS847S0100000_16(this, 54));
        this.p = LazyKt__LazyJVMKt.lazy(new ALambdaS847S0100000_16(this, 52));
    }
}
