package com.bytedance.creativex.recorder.filter.core;

import X.C0R23;
import X.C0R29;
import X.C0R71;
import X.C0R72;
import X.C0R73;
import X.C0R74;
import X.C0R76;
import X.C0R77;
import X.C0R7Z;
import X.C0S6L;
import X.C0SYF;
import X.C680150QfK;
import X.C680170QfM;
import X.C689150Qtq;
import X.C692300Qyv;
import X.C694510R5y;
import X.C694790R7a;
import X.C703740RcH;
import X.InterfaceC1368210lbE;
import X.InterfaceC383470Ety;
import X.InterfaceC680210QfQ;
import X.InterfaceC687550QrG;
import X.InterfaceC687780Qrd;
import X.InterfaceC692890Qzs;
import X.InterfaceC718980S2b;
import Y.AObjectS154S0100000_16;
import Y.AObjectS286S0100000_16;
import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.als.LogicComponent;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.creativex.recorder.filter.api.SwitchDirection;
import com.bytedance.objectcontainer.ObjectContainer;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.asve.recorder.effect.IEffectController;
import com.ss.android.ugc.aweme.filter.FilterBean;
import com.ss.android.ugc.aweme.filter.repository.api.util.DataFunctionsKt;
import java.io.File;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS847S0100000_16;
import kotlin.jvm.internal.ALambdaS900S0100000_16;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes9.dex */
public class FilterLogicComponent<T extends C0R23> extends LogicComponent<T> implements InterfaceC680210QfQ, C0R23 {
    public static final /* synthetic */ KProperty<Object>[] x;
    public static final int y;
    public final ObjectContainer a;
    public final AppCompatActivity b;
    public final Function1<C0R71, C0R71> c;
    public final Function0<Boolean> d;
    public final C0R76 e;
    public final C680150QfK f;
    public final C680150QfK g;
    public final C692300Qyv<FilterBean> h;
    public final MutableLiveData<List<C0R72>> i;
    public final MutableLiveData<C0R72> j;
    public final C694510R5y<C0R29> k;
    public final C694510R5y<C689150Qtq> l;

    /* renamed from: m, reason: collision with root package name */
    public final MutableLiveData<Unit> f7484m;
    public Pair<? extends FilterBean, C0R72> n;
    public final AObjectS154S0100000_16 o;
    public final AObjectS154S0100000_16 p;
    public final Lazy q;
    public final FilterLogicComponent r;
    public final C692300Qyv<FilterBean> s;

    /* renamed from: t, reason: collision with root package name */
    public final MutableLiveData<C0R72> f7485t;
    public final MutableLiveData<List<C0R72>> u;
    public final C694510R5y<C689150Qtq> v;
    public final C694510R5y<C0R29> w;

    @Override // X.C0R23
    public final C692300Qyv Lu() {
        return this.s;
    }

    @Override // X.C0R23
    public final MutableLiveData SZ0() {
        return this.u;
    }

    @Override // X.C0R23
    public final MutableLiveData Zq() {
        return this.f7485t;
    }

    @Override // com.bytedance.als.LogicComponent
    public final InterfaceC383470Ety getApiComponent() {
        return this.r;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    @Override // X.C0R23
    public final C694510R5y iM0() {
        return this.w;
    }

    @Override // X.C0R23
    public final C694510R5y sw0() {
        return this.v;
    }

    @Override // X.C0R23
    public final void y20() {
        A0(this, false, true, 4);
    }

    public final InterfaceC687550QrG getCameraApiComponent() {
        return (InterfaceC687550QrG) this.f.getValue(this, x[0]);
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(FilterLogicComponent.class, "cameraApiComponent", "getCameraApiComponent()Lcom/bytedance/creativex/recorder/camera/api/CameraApiComponent;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(FilterLogicComponent.class, "recordControlApi", "getRecordControlApi()Lcom/bytedance/creativex/recorder/camera/api/RecordControlApi;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(FilterLogicComponent.class, "filterPanelApi", "getFilterPanelApi()Lcom/bytedance/creativex/recorder/filter/api/FilterPanelApi;", 0);
        Reflection.property1(propertyReference1Impl3);
        x = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3};
        y = -1;
    }

    @Override // com.bytedance.als.LogicComponent
    public void onCreate() {
        super.onCreate();
        D0(this.e.LIZIZ, true);
        getCameraApiComponent().oS0().observe((LifecycleOwner) this.q.getValue(), new AObjectS286S0100000_16(this, 7));
        getCameraApiComponent().rK0().observe(this, new AObjectS286S0100000_16(this, 8));
        getCameraApiComponent().Gu0().observe(this, new AObjectS286S0100000_16(this, 9));
        if (this.a.LIZLLL(InterfaceC692890Qzs.class)) {
            whenReadyOrThrowInternal(this.a, InterfaceC692890Qzs.class, new ALambdaS900S0100000_16(this, (FilterLogicComponent<C0R23>) 23));
        }
    }

    @Override // X.C0R23
    public final void CZ(boolean z) {
        D0("build_in", z);
    }

    @Override // X.C0R23
    public final boolean So0(String filterSourceName) {
        Intrinsics.checkNotNullParameter(filterSourceName, "filterSourceName");
        return z0(filterSourceName);
    }

    public void s0(C0R71 c0r71) {
        if (c0r71 == null) {
            getCameraApiComponent().setFilter("");
        } else {
            if (c0r71.LIZLLL == null) {
                getCameraApiComponent().setFilter(c0r71.LIZJ);
                return;
            }
            getCameraApiComponent().b6(c0r71.LIZLLL.floatValue(), c0r71.LIZJ);
        }
    }

    public final boolean z0(String str) {
        Object next;
        C0R77 c0r77;
        List<C0R72> value = this.i.getValue();
        if (value != null) {
            Iterator<T> it = value.iterator();
            while (true) {
                if (it.hasNext()) {
                    next = it.next();
                    if (Intrinsics.areEqual(((C0R72) next).LIZ, str)) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            C0R72 c0r72 = (C0R72) next;
            if (c0r72 != null && (c0r77 = c0r72.LIZLLL) != null) {
                return c0r77.LJFF();
            }
            return false;
        }
        return false;
    }

    public void t0(FilterBean filterBean, C0R77 filterLogicStore) {
        Intrinsics.checkNotNullParameter(filterBean, "filterBean");
        Intrinsics.checkNotNullParameter(filterLogicStore, "filterLogicStore");
        filterLogicStore.LJI(getCameraApiComponent().getCameraFacing(), filterBean.getId());
    }

    public static void x0(FilterLogicComponent filterLogicComponent, Pair pair) {
        C0R71 c0r71Invoke;
        if (pair == null) {
            filterLogicComponent.s0(null);
            return;
        }
        filterLogicComponent.getClass();
        float fLIZJ = ((C0R72) pair.getSecond()).LIZJ.LIZJ((FilterBean) pair.getFirst());
        String strLIZJ = DataFunctionsKt.LIZJ((FilterBean) pair.getFirst());
        C0R71 c0r71 = new C0R71((FilterBean) pair.getFirst(), (C0R72) pair.getSecond(), strLIZJ, Float.valueOf(fLIZJ));
        if (filterLogicComponent.e.LIZJ) {
            try {
                new File(strLIZJ).setLastModified(System.currentTimeMillis());
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.cre.rec1.fi.co.fil41", "app1fil13cam", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        Function1<C0R71, C0R71> function1 = filterLogicComponent.c;
        if (function1 != null && (c0r71Invoke = function1.invoke(c0r71)) != null) {
            c0r71 = c0r71Invoke;
        }
        filterLogicComponent.s0(c0r71);
    }

    @Override // X.C0R23
    public final void W30(FilterBean filterBean, int i) {
        Object next;
        C0R74 c0r74;
        Intrinsics.checkNotNullParameter(filterBean, "filterBean");
        List<C0R72> value = this.i.getValue();
        if (value != null) {
            Iterator<T> it = value.iterator();
            while (true) {
                if (it.hasNext()) {
                    next = it.next();
                    InterfaceC1368210lbE interfaceC1368210lbE = ((C0R72) next).LIZIZ;
                    int id = filterBean.getId();
                    String categoryKey = filterBean.getCategoryKey();
                    Intrinsics.checkNotNullExpressionValue(categoryKey, "getCategoryKey(...)");
                    if (interfaceC1368210lbE.LJFF(id, categoryKey) != null) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            C0R72 c0r72 = (C0R72) next;
            if (c0r72 != null && (c0r74 = c0r72.LIZJ) != null) {
                c0r74.LIZLLL(filterBean, C0S6L.LJI(filterBean, i, c0r74.LIZIZ()));
            }
        }
        Pair<? extends FilterBean, C0R72> pair = this.n;
        if (pair != null && Intrinsics.areEqual(pair.getFirst(), filterBean)) {
            x0(this, pair);
        }
    }

    @Override // X.C0R23
    public final void zV(String filterSourceName, boolean z) {
        String str;
        C0R77 c0r77;
        Intrinsics.checkNotNullParameter(filterSourceName, "filterSourceName");
        C0R72 value = this.j.getValue();
        Object obj = null;
        if (value != null) {
            str = value.LIZ;
        } else {
            str = null;
        }
        if (Intrinsics.areEqual(str, filterSourceName) && z) {
            this.n = null;
            x0(this, null);
            this.h.LJFF(null);
            this.f7484m.setValue(Unit.INSTANCE);
        }
        List<C0R72> value2 = this.i.getValue();
        if (value2 != null) {
            Iterator<T> it = value2.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Object next = it.next();
                if (Intrinsics.areEqual(((C0R72) next).LIZ, filterSourceName)) {
                    obj = next;
                    break;
                }
            }
            C0R72 c0r72 = (C0R72) obj;
            if (c0r72 != null && (c0r77 = c0r72.LIZLLL) != null) {
                c0r77.LJ(z);
            }
        }
    }

    public final void D0(String str, boolean z) {
        String str2;
        List<C0R72> value;
        boolean z2;
        InterfaceC1368210lbE interfaceC1368210lbE;
        C0R7Z c0r7zLJIIL;
        MutableLiveData mutableLiveDataLIZLLL;
        InterfaceC1368210lbE interfaceC1368210lbE2;
        C0R7Z c0r7zLJIIL2;
        MutableLiveData mutableLiveDataLIZLLL2;
        C0R72 value2 = this.j.getValue();
        Object obj = null;
        if (value2 != null) {
            str2 = value2.LIZ;
        } else {
            str2 = null;
        }
        if (!Intrinsics.areEqual(str2, str) && (value = this.i.getValue()) != null) {
            Iterator<T> it = value.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Object next = it.next();
                if (Intrinsics.areEqual(((C0R72) next).LIZ, str)) {
                    obj = next;
                    break;
                }
            }
            C0R72 c0r72 = (C0R72) obj;
            if (c0r72 != null) {
                this.j.setValue(c0r72);
                if (value2 != null && (interfaceC1368210lbE2 = value2.LIZIZ) != null && (c0r7zLJIIL2 = interfaceC1368210lbE2.LJIIL()) != null && (mutableLiveDataLIZLLL2 = c0r7zLJIIL2.LIZLLL()) != null) {
                    mutableLiveDataLIZLLL2.removeObserver(this.o);
                }
                c0r72.LIZIZ.LJIIL().LIZLLL().observe((LifecycleOwner) this.q.getValue(), this.o);
                if (value2 != null && (interfaceC1368210lbE = value2.LIZIZ) != null && (c0r7zLJIIL = interfaceC1368210lbE.LJIIL()) != null && (mutableLiveDataLIZLLL = c0r7zLJIIL.LIZLLL()) != null) {
                    mutableLiveDataLIZLLL.removeObserver(this.p);
                }
                c0r72.LIZIZ.LJIIL().LIZLLL().observe((LifecycleOwner) this.q.getValue(), this.p);
                if (value2 != null && z) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                A0(this, z2, false, 6);
            }
        }
    }

    public void u0(C0R71 leftFilter, C0R71 rightFilter, float f) {
        Intrinsics.checkNotNullParameter(leftFilter, "leftFilter");
        Intrinsics.checkNotNullParameter(rightFilter, "rightFilter");
        getCameraApiComponent().Yv0(f, TuplesKt.to(leftFilter.LIZJ, leftFilter.LIZLLL), TuplesKt.to(rightFilter.LIZJ, rightFilter.LIZLLL));
    }

    @Override // X.C0R23
    public final void M10(FilterBean leftFilter, FilterBean rightFilter, float f) {
        C0R71 c0r71Invoke;
        C0R71 c0r71Invoke2;
        Intrinsics.checkNotNullParameter(leftFilter, "leftFilter");
        Intrinsics.checkNotNullParameter(rightFilter, "rightFilter");
        C0R72 value = this.j.getValue();
        Intrinsics.checkNotNull(value);
        C0R72 c0r72 = value;
        C0R71 c0r71 = new C0R71(leftFilter, c0r72, DataFunctionsKt.LIZJ(leftFilter), Float.valueOf(c0r72.LIZJ.LIZJ(leftFilter)));
        Function1<C0R71, C0R71> function1 = this.c;
        if (function1 != null && (c0r71Invoke2 = function1.invoke(c0r71)) != null) {
            c0r71 = c0r71Invoke2;
        }
        C0R71 c0r712 = new C0R71(rightFilter, c0r72, DataFunctionsKt.LIZJ(rightFilter), Float.valueOf(c0r72.LIZJ.LIZJ(rightFilter)));
        Function1<C0R71, C0R71> function12 = this.c;
        if (function12 != null && (c0r71Invoke = function12.invoke(c0r712)) != null) {
            c0r712 = c0r71Invoke;
        }
        u0(c0r71, c0r712, f);
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0064  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void A0(com.bytedance.creativex.recorder.filter.core.FilterLogicComponent r11, boolean r12, boolean r13, int r14) {
        /*
            r10 = r13
            r0 = r14 & 2
            if (r0 == 0) goto L6
            r10 = 1
        L6:
            r9 = 0
            r5 = r11
            androidx.lifecycle.MutableLiveData<X.0R72> r0 = r5.j
            java.lang.Object r0 = r0.getValue()
            X.0R72 r0 = (X.C0R72) r0
            if (r0 == 0) goto L1c
            java.lang.String r0 = r0.LIZ
            if (r0 == 0) goto L1c
            boolean r0 = r5.z0(r0)
            if (r0 != 0) goto L6a
        L1c:
            androidx.lifecycle.MutableLiveData<X.0R72> r0 = r5.j
            java.lang.Object r1 = r0.getValue()
            X.0R72 r1 = (X.C0R72) r1
            if (r1 == 0) goto L6a
            X.0R77 r2 = r1.LIZLLL
            boolean r0 = r2 instanceof X.C0R78
            r3 = 0
            if (r0 == 0) goto L6d
            X.0R78 r2 = (X.C0R78) r2
            java.lang.String r2 = r2.LIZJ()
            X.0lbE r0 = r1.LIZIZ
            X.0R7Z r0 = r0.LJIIL()
            androidx.lifecycle.MutableLiveData r0 = r0.LIZLLL()
            java.lang.Object r0 = r0.getValue()
            java.util.List r0 = (java.util.List) r0
            if (r0 == 0) goto Ld0
            java.util.Iterator r1 = r0.iterator()
        L49:
            boolean r0 = r1.hasNext()
            if (r0 == 0) goto L6b
            java.lang.Object r6 = r1.next()
            r0 = r6
            com.ss.android.ugc.aweme.filter.FilterBean r0 = (com.ss.android.ugc.aweme.filter.FilterBean) r0
            java.lang.String r0 = r0.getResId()
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r2)
            if (r0 == 0) goto L49
        L60:
            com.ss.android.ugc.aweme.filter.FilterBean r6 = (com.ss.android.ugc.aweme.filter.FilterBean) r6
        L62:
            if (r6 == 0) goto Ld0
            r7 = 0
            r8 = r12
            r11 = r9
            r5.B0(r6, r7, r8, r9, r10, r11)
        L6a:
            return
        L6b:
            r6 = r3
            goto L60
        L6d:
            X.0QrG r0 = r5.getCameraApiComponent()
            com.ss.android.ugc.aweme.shortvideo.CameraComponentModel r0 = r0.vD0()
            com.ss.android.ugc.aweme.shortvideo.ShortVideoSegments r0 = r0.LIZ()
            if (r0 == 0) goto L81
            boolean r0 = r0.isEmpty()
            if (r0 == 0) goto Lbf
        L81:
            X.0R76 r0 = r5.e
            boolean r0 = r0.LIZ
            if (r0 == 0) goto Lbf
            int r0 = com.bytedance.creativex.recorder.filter.core.FilterLogicComponent.y
            java.lang.Integer r4 = java.lang.Integer.valueOf(r0)
        L8d:
            X.0lbE r0 = r1.LIZIZ
            X.0R7Z r0 = r0.LJIIL()
            androidx.lifecycle.MutableLiveData r0 = r0.LIZLLL()
            java.lang.Object r0 = r0.getValue()
            java.util.List r0 = (java.util.List) r0
            if (r0 == 0) goto Ld0
            java.util.Iterator r2 = r0.iterator()
        La3:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto Lbd
            java.lang.Object r6 = r2.next()
            r0 = r6
            com.ss.android.ugc.aweme.filter.FilterBean r0 = (com.ss.android.ugc.aweme.filter.FilterBean) r0
            int r1 = r0.getId()
            int r0 = r4.intValue()
            if (r1 != r0) goto La3
        Lba:
            com.ss.android.ugc.aweme.filter.FilterBean r6 = (com.ss.android.ugc.aweme.filter.FilterBean) r6
            goto L62
        Lbd:
            r6 = r3
            goto Lba
        Lbf:
            X.0QrG r0 = r5.getCameraApiComponent()
            int r0 = r0.getCameraFacing()
            int r0 = r2.LIZIZ(r0)
            java.lang.Integer r4 = java.lang.Integer.valueOf(r0)
            goto L8d
        Ld0:
            r5.n = r3
            x0(r5, r3)
            X.0Qyv<com.ss.android.ugc.aweme.filter.FilterBean> r0 = r5.h
            r0.LJFF(r3)
            androidx.lifecycle.MutableLiveData<kotlin.Unit> r1 = r5.f7484m
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            r1.setValue(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.creativex.recorder.filter.core.FilterLogicComponent.A0(com.bytedance.creativex.recorder.filter.core.FilterLogicComponent, boolean, boolean, int):void");
    }

    @Override // X.C0R23
    public final void hY0(FilterBean filter, String str, boolean z, boolean z2, boolean z3) {
        Intrinsics.checkNotNullParameter(filter, "filter");
        B0(filter, str, z, z2, z3, false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public FilterLogicComponent(ObjectContainer diContainer, AppCompatActivity activity, C0R73 buildIn, Function1<? super C0R71, C0R71> function1, Function0<Boolean> function0, Function1<? super C0R76, Unit> function12) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(buildIn, "buildIn");
        this.a = diContainer;
        this.b = activity;
        this.c = function1;
        this.d = function0;
        C0R76 c0r76 = new C0R76(0);
        this.e = c0r76;
        if (function12 != null) {
            function12.invoke(c0r76);
        }
        this.f = C680170QfM.LIZ(diContainer, InterfaceC687550QrG.class);
        this.g = C680170QfM.LIZ(diContainer, InterfaceC692890Qzs.class);
        C680170QfM.LIZIZ(diContainer, InterfaceC687780Qrd.class);
        C692300Qyv<FilterBean> c692300Qyv = new C692300Qyv<>(null);
        this.h = c692300Qyv;
        MutableLiveData<List<C0R72>> mutableLiveData = new MutableLiveData<>();
        String str = c0r76.LIZIZ;
        InterfaceC1368210lbE interfaceC1368210lbE = buildIn.LIZ;
        InterfaceC718980S2b interfaceC718980S2b = buildIn.LIZIZ;
        IEffectController effectController = getCameraApiComponent().l0().getEffectController();
        Intrinsics.checkNotNullParameter(effectController, "<this>");
        mutableLiveData.setValue(CollectionsKt__CollectionsJVMKt.listOf(new C0R72(str, interfaceC1368210lbE, C694790R7a.LIZ(interfaceC718980S2b, new C703740RcH(effectController)), buildIn.LIZJ)));
        this.i = mutableLiveData;
        MutableLiveData<C0R72> mutableLiveData2 = new MutableLiveData<>();
        this.j = mutableLiveData2;
        C694510R5y<C0R29> c694510R5y = new C694510R5y<>();
        this.k = c694510R5y;
        C694510R5y<C689150Qtq> c694510R5y2 = new C694510R5y<>();
        this.l = c694510R5y2;
        this.f7484m = new MutableLiveData<>();
        this.o = new AObjectS154S0100000_16(this, 1);
        this.p = new AObjectS154S0100000_16(this, 0);
        this.q = LazyKt__LazyJVMKt.lazy(new ALambdaS847S0100000_16((FilterLogicComponent) this, 44));
        Intrinsics.checkNotNull(this, "null cannot be cast to non-null type T of com.bytedance.creativex.recorder.filter.core.FilterLogicComponent");
        this.r = this;
        this.s = c692300Qyv;
        this.f7485t = mutableLiveData2;
        this.u = mutableLiveData;
        this.v = c694510R5y2;
        this.w = c694510R5y;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void B0(FilterBean filter, String str, boolean z, boolean z2, boolean z3, boolean z4) {
        String str2;
        ALambdaS900S0100000_16 aLambdaS900S0100000_16;
        SwitchDirection switchDirection;
        String str3;
        Intrinsics.checkNotNullParameter(filter, "filter");
        C0R72 value = this.j.getValue();
        if (value != null && (str3 = value.LIZ) != null && z0(str3)) {
            if (z2) {
                C0R72 value2 = this.j.getValue();
                if (value2 != null) {
                    this.r.zV(value2.LIZ, false);
                }
            } else {
                return;
            }
        }
        Pair<? extends FilterBean, C0R72> pair = this.n;
        if (pair != null) {
            if (Intrinsics.areEqual(pair.getFirst(), filter) && !z3) {
                return;
            }
            if (Intrinsics.areEqual(pair.getFirst(), filter) && z3) {
                z = false;
            }
        }
        C0R72 value3 = this.j.getValue();
        Intrinsics.checkNotNull(value3);
        C0R72 c0r72 = value3;
        if (!C0SYF.LJIIJJI(filter, c0r72.LIZIZ)) {
            return;
        }
        Pair<? extends FilterBean, C0R72> pair2 = this.n;
        filter.setSaveFilter2BeautySequence(!z4);
        if (str != null && str.length() != 0) {
            str2 = str;
        } else {
            str2 = "click";
        }
        filter.setEnterMethod(str2);
        Pair<? extends FilterBean, C0R72> pair3 = TuplesKt.to(filter, c0r72);
        this.n = pair3;
        x0(this, pair3);
        if (!((Boolean) ((InterfaceC692890Qzs) this.g.getValue(this, x[1])).he0().getValue()).booleanValue()) {
            getCameraApiComponent().vD0().N.a.add(pair3.getFirst().getEnName());
            getCameraApiComponent().vD0().N.b.add(pair3.getFirst().getEnName());
            getCameraApiComponent().vD0().N.c.add(String.valueOf(C0SYF.LJIIJ(pair3.getSecond().LIZJ, pair3.getFirst())));
        }
        t0(pair3.getFirst(), pair3.getSecond().LIZLLL);
        this.h.LJFF(pair3.getFirst());
        this.k.LJI(new C0R29(pair3.getFirst(), c0r72, z2, str));
        if (z) {
            Pair pair4 = null;
            if (pair2 != null && pair2.getFirst() != null) {
                pair4 = TuplesKt.to(pair2.getFirst(), pair2.getSecond());
            }
            Pair pair5 = TuplesKt.to(pair3.getFirst(), pair3.getSecond());
            if (pair4 == null) {
                switchDirection = SwitchDirection.RIGHT_TO_LEFT;
            } else {
                if (Intrinsics.areEqual(((C0R72) pair4.getSecond()).LIZ, ((C0R72) pair5.getSecond()).LIZ)) {
                    aLambdaS900S0100000_16 = new ALambdaS900S0100000_16((C0R72) pair4.getSecond(), 21);
                } else {
                    aLambdaS900S0100000_16 = new ALambdaS900S0100000_16(this, (FilterLogicComponent<C0R23>) 22);
                }
                if (((Number) aLambdaS900S0100000_16.invoke(pair4)).intValue() <= ((Number) aLambdaS900S0100000_16.invoke(pair5)).intValue()) {
                    switchDirection = SwitchDirection.RIGHT_TO_LEFT;
                } else {
                    switchDirection = SwitchDirection.LEFT_TO_RIGHT;
                }
            }
            this.l.LJI(new C689150Qtq(pair4, pair5, switchDirection));
        }
    }
}
