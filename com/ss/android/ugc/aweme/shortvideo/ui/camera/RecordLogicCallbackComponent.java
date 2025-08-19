package com.ss.android.ugc.aweme.shortvideo.ui.camera;

import X.C0GR3;
import X.C0GR4;
import X.C0R6J;
import X.C2268221DjV;
import X.C687850Qrk;
import X.C689870Qv0;
import X.C693630R2o;
import X.C693970R3w;
import X.C694510R5y;
import X.InterfaceC383470Ety;
import X.InterfaceC429680GmJ;
import X.InterfaceC429720GmN;
import X.InterfaceC500130Jce;
import X.InterfaceC688480Qsl;
import X.InterfaceC688550Qss;
import X.InterfaceC689680Quh;
import X.InterfaceC690560Qw7;
import X.InterfaceC694480R5v;
import android.content.Intent;
import android.view.KeyEvent;
import android.widget.FrameLayout;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.als.LogicComponent;
import com.bytedance.creativex.camerakit.camera.session.ICaptureSessionProtoService;
import com.bytedance.jedi.arch.JediBooleanEvent;
import com.bytedance.jedi.arch.JediUnitEvent;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.utils.CreativeLoginDSLKt;
import com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListByIdsListener;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.jvm.internal.ALambdaS847S0100000_16;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes9.dex */
public final class RecordLogicCallbackComponent extends LogicComponent<InterfaceC688550Qss> implements InterfaceC688550Qss, InterfaceC694480R5v {
    public ObjectContainer a;
    public FrameLayout e;
    public Effect f;
    public boolean g;
    public String h;
    public String i;
    public final RecordLogicCallbackComponent b = this;
    public final Lazy c = LazyKt__LazyJVMKt.lazy(new ALambdaS847S0100000_16(this, 715));
    public final Lazy d = LazyKt__LazyJVMKt.lazy(new ALambdaS847S0100000_16(this, 716));
    public final MutableLiveData<C687850Qrk> j = new MutableLiveData<>();
    public final MutableLiveData<JediUnitEvent> k = new MutableLiveData<>();
    public final MutableLiveData<JediBooleanEvent> l = new MutableLiveData<>();

    /* renamed from: m, reason: collision with root package name */
    public final MutableLiveData<C693630R2o<Pair<Boolean, Boolean>>> f12586m = new MutableLiveData<>();
    public final MutableLiveData<JediBooleanEvent> n = new MutableLiveData<>();
    public final C694510R5y<JediUnitEvent> o = new C694510R5y<>();
    public final MutableLiveData<ShortVideoContext> p = new MutableLiveData<>();
    public final MutableLiveData<JediUnitEvent> q = new MutableLiveData<>();
    public final MutableLiveData<JediUnitEvent> r = new MutableLiveData<>();
    public final MutableLiveData<InterfaceC689680Quh> s = new MutableLiveData<>();

    /* renamed from: t, reason: collision with root package name */
    public final MutableLiveData<JediUnitEvent> f12587t = new MutableLiveData<>();
    public final MutableLiveData<JediUnitEvent> u = new MutableLiveData<>();
    public final MutableLiveData<JediUnitEvent> v = new MutableLiveData<>();
    public final MutableLiveData<JediUnitEvent> w = new MutableLiveData<>();
    public final MutableLiveData<Long> x = new MutableLiveData<>();
    public final MutableLiveData<JediUnitEvent> y = new MutableLiveData<>();
    public final MutableLiveData<JediUnitEvent> z = new MutableLiveData<>();
    public final MutableLiveData<JediUnitEvent> A = new MutableLiveData<>();
    public final MutableLiveData<JediUnitEvent> B = new MutableLiveData<>();
    public final MutableLiveData<JediUnitEvent> C = new MutableLiveData<>();
    public final MutableLiveData<JediUnitEvent> D = new MutableLiveData<>();
    public final MutableLiveData<JediUnitEvent> E = new MutableLiveData<>();
    public final MutableLiveData<JediUnitEvent> F = new MutableLiveData<>();
    public final MutableLiveData<Unit> G = new MutableLiveData<>();
    public final MutableLiveData<Long> H = new MutableLiveData<>();
    public final MutableLiveData<Pair<Boolean, Boolean>> I = new MutableLiveData<>();

    /* renamed from: J, reason: collision with root package name */
    public final MutableLiveData<Unit> f12584J = new MutableLiveData<>();
    public final MutableLiveData<Effect> K = new MutableLiveData<>();
    public final MutableLiveData<Effect> L = new MutableLiveData<>();
    public final MutableLiveData<Pair<Boolean, Boolean>> M = new MutableLiveData<>();
    public final MutableLiveData<Unit> N = new MutableLiveData<>();

    /* renamed from: O, reason: collision with root package name */
    public final MutableLiveData<IFetchEffectListByIdsListener> f12585O = new MutableLiveData<>();
    public final Lazy P = LazyKt__LazyJVMKt.lazy(new ALambdaS847S0100000_16(this, 717));
    public final MutableLiveData<Boolean> Q = new MutableLiveData<>(Boolean.valueOf(CreativeLoginDSLKt.LJFF()));
    public final C693970R3w R = new InterfaceC500130Jce() { // from class: X.0R3w
        @Override // X.InterfaceC500130Jce
        public final void LIZ(int i, boolean z, int i2) {
            if (i == 1 && z) {
                this.a.Q.setValue(Boolean.TRUE);
                C2268221DjV.LIZ().getAccountService().unregisterLoginOrLogoutListener(this);
            }
        }
    };

    @Override // X.InterfaceC688550Qss
    public final void Zd0() {
    }

    @Override // X.InterfaceC688550Qss
    public final void dm0() {
    }

    @Override // X.InterfaceC688550Qss
    public final MutableLiveData CB() {
        return this.s;
    }

    @Override // X.InterfaceC688550Qss
    public final MutableLiveData HW() {
        return this.C;
    }

    @Override // X.InterfaceC688550Qss
    public final MutableLiveData Hj0() {
        return this.u;
    }

    @Override // X.InterfaceC688550Qss
    public final MutableLiveData IP() {
        return this.A;
    }

    @Override // X.InterfaceC688550Qss
    public final MutableLiveData IU() {
        return this.r;
    }

    @Override // X.InterfaceC688550Qss
    public final MutableLiveData J9() {
        return this.l;
    }

    @Override // X.InterfaceC688550Qss
    public final MutableLiveData JW0() {
        return this.H;
    }

    @Override // X.InterfaceC688550Qss
    public final MutableLiveData KU() {
        return this.N;
    }

    @Override // X.InterfaceC688550Qss
    public final boolean MC0() {
        return this.g;
    }

    @Override // X.InterfaceC688550Qss
    public final MutableLiveData OP() {
        return this.n;
    }

    @Override // X.InterfaceC688550Qss
    public final MutableLiveData Py0() {
        return this.q;
    }

    @Override // X.InterfaceC688550Qss
    public final MutableLiveData R01() {
        return this.y;
    }

    @Override // X.InterfaceC688550Qss
    public final MutableLiveData Wr0() {
        return this.Q;
    }

    @Override // X.InterfaceC688550Qss
    public final MutableLiveData X6() {
        return this.k;
    }

    @Override // X.InterfaceC688550Qss
    public final MutableLiveData Xg1() {
        return this.f12587t;
    }

    @Override // X.InterfaceC688550Qss
    public final MutableLiveData aR0() {
        return this.p;
    }

    @Override // X.InterfaceC688550Qss
    public final MutableLiveData b50() {
        return this.L;
    }

    @Override // X.InterfaceC688550Qss
    public final Effect br0() {
        return this.f;
    }

    @Override // X.InterfaceC688550Qss
    public final C694510R5y cp0() {
        return this.o;
    }

    @Override // X.InterfaceC688550Qss
    public final MutableLiveData ep0() {
        return this.F;
    }

    @Override // X.InterfaceC688550Qss
    public final String fj0() {
        return this.h;
    }

    @Override // com.bytedance.als.LogicComponent
    public final InterfaceC383470Ety getApiComponent() {
        return this.b;
    }

    @Override // X.InterfaceC688550Qss
    public final String h51() {
        return this.i;
    }

    @Override // X.InterfaceC688550Qss
    public final MutableLiveData iO0() {
        return this.B;
    }

    @Override // X.InterfaceC688550Qss
    public final MutableLiveData jP() {
        return this.G;
    }

    @Override // X.InterfaceC688550Qss
    public final MutableLiveData m50() {
        return this.D;
    }

    @Override // X.InterfaceC688550Qss
    public final MutableLiveData mu() {
        return this.f12584J;
    }

    @Override // X.InterfaceC688550Qss
    public final MutableLiveData ob0() {
        return this.I;
    }

    @Override // X.InterfaceC688550Qss
    public final MutableLiveData s4() {
        return this.j;
    }

    @Override // X.InterfaceC688550Qss
    public final FrameLayout sJ() {
        return this.e;
    }

    @Override // X.InterfaceC688550Qss
    public final MutableLiveData sa() {
        return this.f12586m;
    }

    @Override // X.InterfaceC688550Qss
    public final MutableLiveData tv0() {
        return this.z;
    }

    @Override // X.InterfaceC688550Qss
    public final MutableLiveData wD() {
        return this.x;
    }

    @Override // X.InterfaceC688550Qss
    public final MutableLiveData wT0() {
        return this.v;
    }

    @Override // X.InterfaceC688550Qss
    public final MutableLiveData xR() {
        return this.w;
    }

    @Override // X.InterfaceC688550Qss
    public final MutableLiveData zG() {
        return this.K;
    }

    @Override // X.InterfaceC688550Qss
    public final MutableLiveData zc0() {
        return this.E;
    }

    @Override // X.InterfaceC694500R5x
    public final void resetRecordFragment() {
        this.N.setValue(Unit.INSTANCE);
    }

    @Override // X.InterfaceC688550Qss
    public final void yc0() {
        this.f12584J.setValue(Unit.INSTANCE);
    }

    @Override // X.C0RZJ
    public final void Mi() {
        this.k.setValue(new JediUnitEvent());
    }

    @Override // X.C0R6I
    public final C0R6J i() {
        return ((InterfaceC690560Qw7) this.d.getValue()).aE();
    }

    @Override // X.InterfaceC688550Qss
    public final ICaptureSessionProtoService l0() {
        return ((InterfaceC690560Qw7) this.d.getValue()).l0();
    }

    @Override // X.InterfaceC688550Qss
    public final C689870Qv0<Boolean> nI() {
        return (C689870Qv0) this.P.getValue();
    }

    public final void s0() {
        this.u.setValue(new JediUnitEvent());
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onCreate() {
        super.onCreate();
        C2268221DjV.LIZ().getAccountService().registerLoginOrLogoutListener(this.R);
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onDestroy() {
        super.onDestroy();
        C2268221DjV.LIZ().getAccountService().unregisterLoginOrLogoutListener(this.R);
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0048  */
    @Override // X.InterfaceC694500R5x
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean I() {
        /*
            r4 = this;
            X.0Qv0 r3 = r4.nI()
            com.bytedance.objectcontainer.ObjectContainer r2 = r3.LIZ
            r1 = 0
            if (r2 == 0) goto L48
            java.lang.Class<X.0GOi> r0 = X.InterfaceC419010GOi.class
            java.lang.Object r1 = r2.LJII(r1, r0)
            java.lang.String r0 = "this.get(ALSInternalLazy…ApiComponent::class.java)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            X.0GOi r1 = (X.InterfaceC419010GOi) r1
            java.lang.Class<X.0Qt9> r0 = X.InterfaceC688720Qt9.class
            X.0Ety r0 = r1.B41(r0)
            X.0Qt9 r0 = (X.InterfaceC688720Qt9) r0
            if (r0 == 0) goto L48
            X.0Qle r1 = r0.Q1()
            java.util.HashMap<X.0Qle, kotlin.jvm.functions.Function0<T>> r0 = r3.LIZJ
            boolean r0 = r0.containsKey(r1)
            if (r0 == 0) goto L45
            java.util.HashMap<X.0Qle, kotlin.jvm.functions.Function0<T>> r0 = r3.LIZJ
            java.lang.Object r0 = r0.get(r1)
            kotlin.jvm.functions.Function0 r0 = (kotlin.jvm.functions.Function0) r0
            if (r0 == 0) goto L3c
            java.lang.Object r0 = r0.invoke()
            if (r0 != 0) goto L3e
        L3c:
            T r0 = r3.LIZIZ
        L3e:
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            return r0
        L45:
            T r0 = r3.LIZIZ
            goto L3e
        L48:
            T r0 = r3.LIZIZ
            goto L3e
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.shortvideo.ui.camera.RecordLogicCallbackComponent.I():boolean");
    }

    @Override // X.C0RZJ
    public final void Di(boolean z) {
        this.l.setValue(new JediBooleanEvent(z));
    }

    @Override // X.C0RZJ
    public final void Ni(boolean z) {
        this.n.setValue(new JediBooleanEvent(z));
    }

    @Override // X.InterfaceC688550Qss
    public final void S30(Effect effect) {
        Intrinsics.checkNotNullParameter(effect, "effect");
        this.L.setValue(effect);
    }

    @Override // X.InterfaceC688550Qss
    public final void xE0(Effect effect) {
        Intrinsics.checkNotNullParameter(effect, "effect");
        this.K.setValue(effect);
    }

    @Override // X.C0GX3
    public final void LJJIJIIJIL(C0GR3 listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        ((InterfaceC688480Qsl) this.c.getValue()).mt().LJ(listener.hashCode());
    }

    @Override // X.C0GX3
    public final void LJJLIL(final C0GR3 listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        ((InterfaceC688480Qsl) this.c.getValue()).mt().LIZ(listener.hashCode(), new InterfaceC429720GmN() { // from class: X.0R3v
            @Override // X.InterfaceC429660GmH
            public final void LLIIII() {
            }

            @Override // X.InterfaceC429660GmH
            public final AbstractC694000R3z getPriority() {
                return C0R40.LIZIZ;
            }

            @Override // X.InterfaceC429720GmN
            public final boolean onKeyUp(int i, KeyEvent keyEvent) {
                return listener.onKeyDown(i, keyEvent);
            }
        });
    }

    @Override // X.C0GX3
    public final void LJL(final C0GR3 listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        ((InterfaceC688480Qsl) this.c.getValue()).mt().LIZ(listener.hashCode(), new InterfaceC429720GmN() { // from class: X.0R3u
            @Override // X.InterfaceC429660GmH
            public final void LLIIII() {
            }

            @Override // X.InterfaceC429660GmH
            public final AbstractC694000R3z getPriority() {
                return C693990R3y.LIZIZ;
            }

            @Override // X.InterfaceC429720GmN
            public final boolean onKeyUp(int i, KeyEvent keyEvent) {
                return listener.onKeyDown(i, keyEvent);
            }
        });
    }

    @Override // X.C0GX3
    public final void LLIIZ(final C0GR4 listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        ((InterfaceC688480Qsl) this.c.getValue()).lI().LIZ(listener.hashCode(), new InterfaceC429680GmJ() { // from class: X.0R3x
            @Override // X.InterfaceC429660GmH
            public final void LLIIII() {
            }

            @Override // X.InterfaceC429660GmH
            public final AbstractC694000R3z getPriority() {
                return C0R40.LIZIZ;
            }

            @Override // X.InterfaceC429680GmJ
            public final boolean onActivityResult(int i, int i2, Intent intent) {
                return listener.onActivityResult(i, i2, intent);
            }
        });
    }

    @Override // X.C0GX3
    public final void X(C0GR4 listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        ((InterfaceC688480Qsl) this.c.getValue()).lI().LJ(listener.hashCode());
    }

    @Override // X.C0RZJ
    public final void Ci(boolean z, boolean z2) {
        this.f12586m.setValue(new C693630R2o<>(new Pair(Boolean.valueOf(z), Boolean.valueOf(z2))));
    }

    @Override // X.InterfaceC694500R5x
    public final void exitRecordFragment(boolean z, boolean z2) {
        this.M.setValue(TuplesKt.to(Boolean.valueOf(z), Boolean.valueOf(z2)));
    }

    @Override // X.InterfaceC688550Qss
    public final void oF0(boolean z, boolean z2) {
        this.I.setValue(TuplesKt.to(Boolean.valueOf(z), Boolean.valueOf(z2)));
    }
}
