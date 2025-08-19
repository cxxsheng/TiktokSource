package com.ss.android.ugc.gamora.recorder.speed;

import X.AbstractC2274651Dts;
import X.C0R1H;
import X.C1382280lxv;
import X.C2268221DjV;
import X.C680150QfK;
import X.C680160QfL;
import X.C680170QfM;
import X.C682890Qjk;
import X.C692300Qyv;
import X.C694510R5y;
import X.InterfaceC383470Ety;
import X.InterfaceC680210QfQ;
import X.InterfaceC682880Qjj;
import X.InterfaceC684500QmL;
import X.InterfaceC685240QnX;
import X.InterfaceC687550QrG;
import X.RunnableC682860Qjh;
import X.RunnableC682870Qji;
import Y.AObjectS286S0100000_16;
import android.content.res.Resources;
import com.bytedance.als.DistinctMutableLiveState;
import com.bytedance.als.LogicComponent;
import com.bytedance.objectcontainer.ObjectContainer;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.utils.ThreadExtensionKt;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.gamora.recorder.speed.RecordSpeedComponent;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.jvm.internal.ALambdaS847S0100000_16;
import kotlin.jvm.internal.ALambdaS900S0100000_16;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes9.dex */
public final class RecordSpeedComponent extends LogicComponent<InterfaceC685240QnX> implements InterfaceC685240QnX, InterfaceC680210QfQ {
    public static final /* synthetic */ KProperty<Object>[] v;
    public final AbstractC2274651Dts a;
    public final ObjectContainer b;
    public final RecordSpeedComponent c;
    public final InterfaceC684500QmL d;
    public final C680160QfL e;
    public final C680150QfK f;
    public final C680150QfK g;
    public final DistinctMutableLiveState<Boolean> h;
    public final DistinctMutableLiveState<Boolean> i;
    public final DistinctMutableLiveState<Integer> j;
    public final C692300Qyv<Integer> k;
    public final C694510R5y<Boolean> l;

    /* renamed from: m, reason: collision with root package name */
    public final C694510R5y<Pair<Boolean, String>> f14033m;
    public final Lazy n;
    public RunnableC682860Qjh o;
    public RunnableC682870Qji p;
    public final C692300Qyv q;
    public final C694510R5y r;
    public final C694510R5y s;

    /* renamed from: t, reason: collision with root package name */
    public final C694510R5y f14034t;
    public final DistinctMutableLiveState u;

    @Override // X.InterfaceC685240QnX
    public final C694510R5y FB() {
        return this.r;
    }

    @Override // X.InterfaceC685240QnX
    public final C694510R5y Nb0() {
        return this.s;
    }

    @Override // com.bytedance.als.LogicComponent
    public final InterfaceC383470Ety getApiComponent() {
        return this.c;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.b;
    }

    @Override // X.InterfaceC685240QnX
    public final C692300Qyv ru0() {
        return this.q;
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(RecordSpeedComponent.class, "quickUploadApiComponent", "getQuickUploadApiComponent()Lcom/ss/android/ugc/aweme/familiar/quickupload/QuickUploadApi;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(RecordSpeedComponent.class, "cameraApiComponent", "getCameraApiComponent()Lcom/bytedance/creativex/recorder/camera/api/CameraApiComponent;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(RecordSpeedComponent.class, "shortVideoContext", "getShortVideoContext()Lcom/ss/android/ugc/aweme/shortvideo/ShortVideoContext;", 0);
        Reflection.property1(propertyReference1Impl3);
        v = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3};
    }

    public final void s0() throws Resources.NotFoundException {
        if (this.a.findSceneByTag("RecordSpeedGroupScene") != null) {
            return;
        }
        this.a.add(R.id.voj, (Scene) this.n.getValue(), "RecordSpeedGroupScene");
        C1382280lxv.LIZIZ(this.a, "RecordSpeedGroupScene");
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onCreate() {
        super.onCreate();
        this.h.observe(this, new AObjectS286S0100000_16(this, 847));
        this.d.RP().observe(this, new AObjectS286S0100000_16(this, 848));
        if (this.b.LIZLLL(InterfaceC682880Qjj.class)) {
            whenReadyOrThrowInternal(this.b, InterfaceC682880Qjj.class, new ALambdaS900S0100000_16(this, 1360));
        }
        ((C0R1H) this.f.getValue(this, v[1])).aP().observe(this, new AObjectS286S0100000_16(this, 849));
    }

    @Override // X.InterfaceC685240QnX
    public final void Mo(boolean z) {
        this.h.LJFF(Boolean.valueOf(z));
    }

    @Override // X.InterfaceC685240QnX
    public final void vX0(boolean z) {
        this.i.LJFF(Boolean.valueOf(z));
    }

    @Override // X.InterfaceC685240QnX
    public final void Io0(String disableToast, boolean z) {
        Intrinsics.checkNotNullParameter(disableToast, "disableToast");
        this.f14033m.LJI(new Pair<>(Boolean.valueOf(z), disableToast));
    }

    @Override // X.InterfaceC685240QnX
    public final void tc1(int i, boolean z) {
        if (z) {
            Integer value = this.j.getValue();
            Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
            if (value.intValue() * i > 0) {
                int iAbs = Math.abs(i);
                Integer value2 = this.j.getValue();
                Intrinsics.checkNotNullExpressionValue(value2, "getValue(...)");
                if (iAbs <= Math.abs(value2.intValue())) {
                    return;
                }
            }
        }
        this.j.LJFF(Integer.valueOf(i));
    }

    public RecordSpeedComponent(AbstractC2274651Dts parent, ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = parent;
        this.b = diContainer;
        this.c = this;
        this.d = (InterfaceC684500QmL) diContainer.LJII(null, InterfaceC684500QmL.class);
        this.e = C680170QfM.LIZIZ(diContainer, InterfaceC682880Qjj.class);
        this.f = C680170QfM.LIZ(diContainer, InterfaceC687550QrG.class);
        this.g = C680170QfM.LIZ(diContainer, ShortVideoContext.class);
        this.h = new DistinctMutableLiveState<>(Boolean.valueOf(C2268221DjV.LIZ().LJIJJLI().getSpeedPanelOpen(false)));
        DistinctMutableLiveState<Boolean> distinctMutableLiveState = new DistinctMutableLiveState<>(Boolean.valueOf(C2268221DjV.LIZ().LJIJJLI().getSpeedPanelOpen(false)));
        this.i = distinctMutableLiveState;
        this.j = new DistinctMutableLiveState<>(0);
        C692300Qyv<Integer> c692300Qyv = new C692300Qyv<>(null);
        this.k = c692300Qyv;
        C694510R5y<Boolean> c694510R5y = new C694510R5y<>();
        this.l = c694510R5y;
        C694510R5y<Pair<Boolean, String>> c694510R5y2 = new C694510R5y<>();
        this.f14033m = c694510R5y2;
        C694510R5y c694510R5y3 = new C694510R5y();
        this.n = LazyKt__LazyJVMKt.lazy(new ALambdaS847S0100000_16(this, 1281));
        this.q = c692300Qyv;
        this.r = c694510R5y;
        this.s = c694510R5y2;
        this.f14034t = c694510R5y3;
        this.u = distinctMutableLiveState;
    }

    /* JADX WARN: Type inference failed for: r2v17, types: [X.0Qjh, java.lang.Runnable] */
    /* JADX WARN: Type inference failed for: r2v3, types: [X.0Qji, java.lang.Runnable] */
    public final void t0(boolean z, boolean z2, final boolean z3) {
        if (z) {
            C680160QfL c680160QfL = this.e;
            KProperty<?>[] kPropertyArr = v;
            InterfaceC682880Qjj interfaceC682880Qjj = (InterfaceC682880Qjj) c680160QfL.getValue(this, kPropertyArr[0]);
            if (interfaceC682880Qjj == null || !interfaceC682880Qjj.Vj()) {
                InterfaceC682880Qjj interfaceC682880Qjj2 = (InterfaceC682880Qjj) this.e.getValue(this, kPropertyArr[0]);
                if (interfaceC682880Qjj2 != null) {
                    interfaceC682880Qjj2.jM0();
                }
                if (C682890Qjk.LIZ.LIZ()) {
                    RunnableC682870Qji runnableC682870Qji = this.p;
                    if (runnableC682870Qji != null) {
                        ThreadExtensionKt.LIZ(runnableC682870Qji);
                    }
                    if (this.h.getValue().booleanValue()) {
                        ?? r2 = new Runnable() { // from class: X.0Qjh
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() throws Resources.NotFoundException {
                                this.a.s0();
                                if (z3 && !((Scene) this.a.n.getValue()).isVisible()) {
                                    RecordSpeedComponent recordSpeedComponent = this.a;
                                    recordSpeedComponent.a.show((Scene) recordSpeedComponent.n.getValue(), R.anim.fade_in);
                                } else {
                                    C1382280lxv.LJ(this.a.a, "RecordSpeedGroupScene");
                                }
                            }
                        };
                        this.o = r2;
                        ThreadExtensionKt.LIZJ(0L, r2);
                        this.k.LJFF(0);
                        if (z2) {
                            this.l.LJI(Boolean.TRUE);
                            return;
                        }
                        return;
                    }
                    return;
                }
            }
        }
        RunnableC682860Qjh runnableC682860Qjh = this.o;
        if (runnableC682860Qjh != null) {
            ThreadExtensionKt.LIZ(runnableC682860Qjh);
        }
        if (this.a.findSceneByTag("RecordSpeedGroupScene") == null) {
            return;
        }
        ?? r22 = new Runnable() { // from class: X.0Qji
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() throws Resources.NotFoundException {
                this.a.s0();
                if (z3 && !((Scene) this.a.n.getValue()).isVisible()) {
                    RecordSpeedComponent recordSpeedComponent = this.a;
                    recordSpeedComponent.a.hide((Scene) recordSpeedComponent.n.getValue(), R.anim.__res_0x7f01048f);
                } else {
                    C1382280lxv.LIZIZ(this.a.a, "RecordSpeedGroupScene");
                }
            }
        };
        this.p = r22;
        ThreadExtensionKt.LIZJ(0L, r22);
        this.k.LJFF(8);
        if (z2) {
            this.l.LJI(Boolean.FALSE);
        }
    }
}
