package com.ss.android.ugc.gamora.recorder.toolbar.optimize;

import X.AbstractC1394950mIM;
import X.AbstractC2274651Dts;
import X.C0R1H;
import X.C0RDW;
import X.C0RE3;
import X.C1394860mID;
import X.C1395010mIS;
import X.C1IH2;
import X.C2276541Dwv;
import X.C423810Gcq;
import X.C680150QfK;
import X.C680160QfL;
import X.C680170QfM;
import X.C685330Qng;
import X.C685460Qnt;
import X.C689040Qtf;
import X.C692300Qyv;
import X.C694510R5y;
import X.InterfaceC1394960mIN;
import X.InterfaceC383470Ety;
import X.InterfaceC680210QfQ;
import X.InterfaceC684500QmL;
import X.InterfaceC685340Qnh;
import X.InterfaceC687510QrC;
import X.InterfaceC687550QrG;
import X.InterfaceC688630Qt0;
import X.InterfaceC689590QuY;
import X.InterfaceC690920Qwh;
import X.InterfaceC692890Qzs;
import Y.AObjectS286S0100000_16;
import android.content.res.Resources;
import android.graphics.Rect;
import android.view.View;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.als.LogicComponent;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.shortvideo.performance.PerfStepMonitor;
import com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration;
import com.ss.android.ugc.aweme.toolbar.ToolbarSceneV3;
import com.ss.android.ugc.gamora.editor.toolbar.optimize.OptimizeEditToolbarLocalPosition;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS371S0000000_16;
import kotlin.jvm.internal.ALambdaS489S0200000_16;
import kotlin.jvm.internal.ALambdaS847S0100000_16;
import kotlin.jvm.internal.ALambdaS900S0100000_16;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes9.dex */
public final class OptimizedRecordToolbarComponent extends LogicComponent<InterfaceC690920Qwh> implements InterfaceC685340Qnh, InterfaceC690920Qwh, InterfaceC680210QfQ {
    public static final /* synthetic */ KProperty<Object>[] E;
    public final Lazy A;
    public final AObjectS286S0100000_16 B;
    public final AObjectS286S0100000_16 C;
    public final AObjectS286S0100000_16 D;
    public final AbstractC2274651Dts a;
    public final ObjectContainer b;
    public final int c;
    public final C0RE3 d;
    public final OptimizedRecordToolbarComponent e;
    public final C680150QfK f;
    public final C680150QfK g;
    public final C680160QfL h;
    public final C680160QfL i;
    public final MutableLiveData<Unit> j;
    public final int k;
    public final int l;

    /* renamed from: m, reason: collision with root package name */
    public final int f14037m;
    public final MutableLiveData n;
    public final MutableLiveData o;
    public final MutableLiveData p;
    public final MutableLiveData q;
    public final MutableLiveData<Boolean> r;
    public final C692300Qyv<List<C1IH2>> s;

    /* renamed from: t, reason: collision with root package name */
    public final C692300Qyv f14038t;
    public final Map<C0RDW, C1IH2> u;
    public final Map<C0RDW, MutableLiveData<Boolean>> v;
    public final Map<C0RDW, MutableLiveData<Boolean>> w;
    public final Map<C0RDW, MutableLiveData<Float>> x;
    public final Map<C0RDW, MutableLiveData<Float>> y;
    public final Map<C0RDW, MutableLiveData<Integer>> z;

    @Override // X.InterfaceC685340Qnh
    public final void CV(List<? extends C685330Qng> items) {
        Intrinsics.checkNotNullParameter(items, "items");
    }

    @Override // X.InterfaceC685340Qnh
    public final void Jd1(List<? extends C685330Qng> items) {
        Intrinsics.checkNotNullParameter(items, "items");
    }

    @Override // X.InterfaceC685340Qnh
    public final void Ku0(C685460Qnt listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
    }

    @Override // X.InterfaceC685340Qnh
    public final void L7(boolean z) {
    }

    @Override // X.InterfaceC685340Qnh
    public final void id(int i) {
    }

    @Override // X.InterfaceC685340Qnh
    public final void ue(C685330Qng item) {
        Intrinsics.checkNotNullParameter(item, "item");
    }

    @Override // X.C0UCM
    public final MutableLiveData K40() {
        return this.n;
    }

    @Override // com.bytedance.als.LogicComponent
    public final InterfaceC383470Ety getApiComponent() {
        return this.e;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.b;
    }

    @Override // X.C0UCM
    public final int getPageType() {
        return this.f14037m;
    }

    @Override // X.C0UCM
    public final MutableLiveData gq0() {
        return this.p;
    }

    @Override // X.InterfaceC685340Qnh
    public final C689040Qtf<List<C1IH2>> l7() {
        return this.f14038t;
    }

    @Override // X.C0UCM
    public final LiveData<Boolean> no() {
        return this.o;
    }

    @Override // X.InterfaceC685340Qnh
    public final MutableLiveData vM() {
        return this.j;
    }

    @Override // X.InterfaceC685340Qnh
    public final List<C685330Qng> getItems() {
        return CollectionsKt__CollectionsKt.emptyList();
    }

    public final ShortVideoContext getShortVideoContext() {
        return (ShortVideoContext) this.f.getValue(this, E[0]);
    }

    @Override // X.C0UCM
    public final boolean hasMore() {
        return Intrinsics.areEqual(this.d.LIZ.getValue(), Boolean.TRUE);
    }

    @Override // X.InterfaceC685340Qnh
    public final void o9() {
        Cd0(0, false);
    }

    public final AbstractC1394950mIM t0() {
        return (AbstractC1394950mIM) this.A.getValue();
    }

    @Override // X.C0UCM
    public final boolean u6() {
        return this.d.LJIILL.invoke().booleanValue();
    }

    @Override // X.InterfaceC685340Qnh
    public final int bh() {
        Integer value = this.d.LIZLLL.getValue();
        if (value != null) {
            return value.intValue();
        }
        return 0;
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(OptimizedRecordToolbarComponent.class, "shortVideoContext", "getShortVideoContext()Lcom/ss/android/ugc/aweme/shortvideo/ShortVideoContext;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(OptimizedRecordToolbarComponent.class, "cameraApiComponent", "getCameraApiComponent()Lcom/bytedance/creativex/recorder/camera/api/CameraApiComponent;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(OptimizedRecordToolbarComponent.class, "bottomTabRootApi", "getBottomTabRootApi()Lcom/ss/android/ugc/gamora/recorder/bottom/root/RecordBottomRootApiComponent;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(OptimizedRecordToolbarComponent.class, "shootModeManageApi", "getShootModeManageApi()Lcom/ss/android/ugc/aweme/shortvideo/shootmode/ShootModeManageApi;", 0);
        Reflection.property1(propertyReference1Impl4);
        PropertyReference1Impl propertyReference1Impl5 = new PropertyReference1Impl(OptimizedRecordToolbarComponent.class, "musicRecommendStickerViewModel", "getMusicRecommendStickerViewModel()Lcom/ss/android/ugc/gamora/recorder/recommendsticker/MusicRecommendStickerViewModel;", 0);
        Reflection.property1(propertyReference1Impl5);
        E = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4, propertyReference1Impl5};
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.C0UCM
    public final int Pj1() {
        List<C1395010mIS> listLJIIIIZZ;
        InterfaceC1394960mIN interfaceC1394960mIN = this.d.LJFF.LIZ;
        int i = 0;
        if (interfaceC1394960mIN != null && (listLJIIIIZZ = interfaceC1394960mIN.LJIIIIZZ()) != null && (!(listLJIIIIZZ instanceof Collection) || !listLJIIIIZZ.isEmpty())) {
            Iterator<T> it = listLJIIIIZZ.iterator();
            i = 0;
            while (it.hasNext()) {
                Float f = (Float) in0(((C1395010mIS) it.next()).a).getValue();
                if (f != null && f.floatValue() > 0.0f && (i = i + 1) < 0) {
                    CollectionsKt__CollectionsKt.throwCountOverflow();
                }
            }
        }
        return i;
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onResume() {
        List<AbsToolbarItemConfiguration> allConfigs;
        super.onResume();
        InterfaceC1394960mIN interfaceC1394960mIN = this.d.LJFF.LIZ;
        if (interfaceC1394960mIN != null && (allConfigs = interfaceC1394960mIN.getAllConfigs()) != null) {
            ArrayList arrayList = new ArrayList();
            for (Object obj : allConfigs) {
                if (C1394860mID.LIZ(this.d.LJIIIZ, (AbsToolbarItemConfiguration) obj)) {
                    arrayList.add(obj);
                }
            }
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                WF0(true, ((AbsToolbarItemConfiguration) it.next()).LJJIJIL(), null);
            }
        }
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onCreate() throws Resources.NotFoundException {
        C692300Qyv c692300QyvD11;
        C694510R5y c694510R5yR0;
        super.onCreate();
        this.a.add(this.c, t0(), "ToolbarSceneV3");
        if (this.b.LIZLLL(InterfaceC684500QmL.class)) {
            whenReadyOrThrowInternal(this.b, InterfaceC684500QmL.class, new ALambdaS900S0100000_16(this, 1366));
        }
        if (this.b.LIZLLL(InterfaceC692890Qzs.class)) {
            whenReadyOrThrowInternal(this.b, InterfaceC692890Qzs.class, new ALambdaS900S0100000_16(this, 1367));
        }
        C680160QfL c680160QfL = this.h;
        KProperty<?>[] kPropertyArr = E;
        InterfaceC689590QuY interfaceC689590QuY = (InterfaceC689590QuY) c680160QfL.getValue(this, kPropertyArr[2]);
        if (interfaceC689590QuY != null && (c694510R5yR0 = interfaceC689590QuY.R0()) != null) {
            c694510R5yR0.observe(this, new AObjectS286S0100000_16(this, 861));
        }
        InterfaceC687510QrC interfaceC687510QrC = (InterfaceC687510QrC) this.i.getValue(this, kPropertyArr[3]);
        if (interfaceC687510QrC != null && (c692300QyvD11 = interfaceC687510QrC.D11()) != null) {
            c692300QyvD11.observe(this, new AObjectS286S0100000_16(this, 862));
        }
        if (this.b.LIZLLL(InterfaceC688630Qt0.class)) {
            whenReadyOrThrowInternal(this.b, InterfaceC688630Qt0.class, new ALambdaS900S0100000_16(this, 1368));
        }
        if ((getShortVideoContext().LJLLLL() || getShortVideoContext().b.a == 1 || getShortVideoContext().b.a == 2) && this.b.LIZLLL(InterfaceC692890Qzs.class)) {
            whenReadyOrThrowInternal(this.b, InterfaceC692890Qzs.class, new ALambdaS900S0100000_16(this, 1369));
        }
        if (((C0R1H) this.g.getValue(this, kPropertyArr[1])).Rc()) {
            ((C0R1H) this.g.getValue(this, kPropertyArr[1])).Xi1(5);
        }
        PerfStepMonitor.LIZ.path("creative_tools_pref_path_record_first_frame", AFLambdaS371S0000000_16.get$arr$(565));
    }

    @Override // X.C0UCM
    public final void vx0(boolean z) {
        gq(z, false);
    }

    @Override // X.C0UCM
    public final C0RDW B4(int i) {
        return this.d.LJIIIIZZ.B4(i);
    }

    @Override // X.C0UCM
    public final MutableLiveData Bf1(C0RDW position) {
        Intrinsics.checkNotNullParameter(position, "position");
        return s0(this.v, position, null);
    }

    @Override // X.C0UCM
    public final MutableLiveData SK0(OptimizeEditToolbarLocalPosition position) {
        Intrinsics.checkNotNullParameter(position, "position");
        return s0(this.z, position, null);
    }

    @Override // X.C0UCM
    public final MutableLiveData bd1(C0RDW position) {
        Intrinsics.checkNotNullParameter(position, "position");
        return s0(this.w, position, null);
    }

    @Override // X.C0UCM
    public final MutableLiveData in0(C0RDW position) {
        Intrinsics.checkNotNullParameter(position, "position");
        return s0(this.x, position, Float.valueOf(0.0f));
    }

    @Override // X.C0UCM
    public final void of1(OptimizedRecordToolbarLocalPosition position) {
        Intrinsics.checkNotNullParameter(position, "position");
        Map<C0RDW, MutableLiveData<Float>> map = this.y;
        Float fValueOf = Float.valueOf(1.0f);
        s0(map, position, fValueOf).setValue(fValueOf);
    }

    @Override // X.InterfaceC686280QpD
    public final void provideRotateViews(Function1<? super List<View>, Unit> provider) {
        ToolbarSceneV3 toolbarSceneV3;
        Intrinsics.checkNotNullParameter(provider, "provider");
        AbstractC1394950mIM abstractC1394950mIMT0 = t0();
        if ((abstractC1394950mIMT0 instanceof ToolbarSceneV3) && (toolbarSceneV3 = (ToolbarSceneV3) abstractC1394950mIMT0) != null) {
            toolbarSceneV3.provideRotateViews(provider);
        }
    }

    @Override // X.C0UCM
    public final MutableLiveData x00(C0RDW position) {
        Intrinsics.checkNotNullParameter(position, "position");
        return s0(this.y, position, Float.valueOf(1.0f));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.C0UCM
    public final boolean p50(C0RDW position) {
        int iLJIIIZ;
        Integer num;
        Intrinsics.checkNotNullParameter(position, "position");
        if (!Intrinsics.areEqual(this.n.getValue(), Boolean.TRUE)) {
            InterfaceC1394960mIN interfaceC1394960mIN = this.d.LJFF.LIZ;
            if (interfaceC1394960mIN != null) {
                iLJIIIZ = interfaceC1394960mIN.LJIIIZ(position);
            } else {
                iLJIIIZ = -1;
            }
            if (iLJIIIZ < 0 || (num = (Integer) this.q.getValue()) == null || iLJIIIZ >= num.intValue()) {
                return false;
            }
        }
        return true;
    }

    @Override // X.C0UCM
    public final void J71(C0RDW position, float f) {
        Intrinsics.checkNotNullParameter(position, "position");
        s0(this.x, position, Float.valueOf(0.0f)).setValue(Float.valueOf(f));
    }

    @Override // X.C0UCM
    public final void WA(OptimizeEditToolbarLocalPosition position, int i) {
        Intrinsics.checkNotNullParameter(position, "position");
        s0(this.z, position, null).setValue(Integer.valueOf(i));
    }

    @Override // X.C0UCM
    public final void cl(C0RDW position, boolean z) {
        Intrinsics.checkNotNullParameter(position, "position");
        s0(this.v, position, null).setValue(Boolean.valueOf(z));
    }

    @Override // X.C0UCM
    public final void jI(C0RDW position, boolean z) {
        Intrinsics.checkNotNullParameter(position, "position");
        s0(this.w, position, null).setValue(Boolean.valueOf(z));
    }

    @Override // X.InterfaceC685340Qnh
    public final void gq(boolean z, boolean z2) {
        if (z2) {
            if (!t0().isVisible()) {
                this.a.show(t0());
            }
            Cd0(0, z);
            return;
        }
        this.a.hide(t0());
    }

    @Override // X.C0UCM
    public final void Cd0(Integer num, boolean z) {
        if (Intrinsics.areEqual(this.d.LIZJ.getValue(), Boolean.valueOf(z))) {
            return;
        }
        if (z && !Intrinsics.areEqual(this.d.LIZ.getValue(), Boolean.TRUE)) {
            return;
        }
        this.d.LIZJ.setValue(Boolean.valueOf(z));
        t0().LLJJJIL(z);
        if (num == null || num.intValue() != 0) {
            CreativeMonitorExperiment.LJII("edit_bar_slide", new ALambdaS489S0200000_16(this, num, 429));
        }
    }

    @Override // X.C0UCM
    public final void WF0(boolean z, C0RDW c0rdw, Long l) {
        AbstractC1394950mIM.LLJJL(t0(), z, c0rdw, l, 8);
    }

    public final MutableLiveData s0(Map map, Object obj, Object obj2) {
        MutableLiveData mutableLiveData;
        MutableLiveData mutableLiveData2 = (MutableLiveData) map.get(obj);
        if (mutableLiveData2 == null) {
            if (obj2 == null) {
                mutableLiveData = new MutableLiveData();
            } else {
                mutableLiveData = new MutableLiveData(obj2);
            }
            map.put(obj, mutableLiveData);
            return mutableLiveData;
        }
        return mutableLiveData2;
    }

    @Override // X.C0UCM
    public final void vR0(final SmartImageView view, final AbsToolbarItemConfiguration config, final List configs) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(configs, "configs");
        if (config.LJJIJIL() == OptimizedRecordToolbarLocalPosition.REVERSE_POSITION) {
            this.u.put(config.LJJIJIL(), new C1IH2() { // from class: X.0QxG
                @Override // X.C1IH2
                public final boolean LIZJ(float f, float f2) {
                    Iterator<AbsToolbarItemConfiguration> it = configs.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            break;
                        }
                        AbsToolbarItemConfiguration next = it.next();
                        if (Intrinsics.areEqual(next.LJJIJIL(), config.LJJIJIL())) {
                            if (next.LJJJI()) {
                                int[] iArr = {0, 0};
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(view, iArr);
                                int i = iArr[0];
                                if (new Rect(i, iArr[1], view.getWidth() + i, iArr[1] + view.getHeight()).contains((int) f, (int) f2)) {
                                    return view.performClick();
                                }
                            }
                        }
                    }
                    return false;
                }
            });
            ArrayList arrayList = new ArrayList();
            Iterator it = ((LinkedHashMap) this.u).values().iterator();
            while (it.hasNext()) {
                arrayList.add(it.next());
            }
            this.s.LJFF(arrayList);
        }
    }

    public OptimizedRecordToolbarComponent(AbstractC2274651Dts parentScene, ObjectContainer diContainer, C0RE3 componentConf) {
        Intrinsics.checkNotNullParameter(parentScene, "parentScene");
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        Intrinsics.checkNotNullParameter(componentConf, "componentConf");
        this.a = parentScene;
        this.b = diContainer;
        this.c = R.id.voj;
        this.d = componentConf;
        this.e = this;
        this.f = C680170QfM.LIZ(diContainer, ShortVideoContext.class);
        this.g = C680170QfM.LIZ(diContainer, InterfaceC687550QrG.class);
        this.h = C680170QfM.LIZIZ(diContainer, InterfaceC689590QuY.class);
        this.i = C680170QfM.LIZIZ(diContainer, InterfaceC687510QrC.class);
        this.j = new MutableLiveData<>();
        C423810Gcq.LIZ(24.0d);
        this.k = C2276541Dwv.LIZIZ();
        this.l = C2276541Dwv.LIZJ();
        C2276541Dwv.LIZ();
        this.f14037m = 1;
        this.n = componentConf.LIZJ;
        this.o = componentConf.LIZ;
        this.p = componentConf.LIZIZ;
        this.q = componentConf.LIZLLL;
        this.r = new MutableLiveData<>();
        C692300Qyv<List<C1IH2>> c692300Qyv = new C692300Qyv<>(CollectionsKt__CollectionsKt.emptyList());
        this.s = c692300Qyv;
        this.f14038t = c692300Qyv;
        this.u = new LinkedHashMap();
        this.v = new LinkedHashMap();
        this.w = new LinkedHashMap();
        new LinkedHashMap();
        this.x = new LinkedHashMap();
        this.y = new LinkedHashMap();
        this.z = new LinkedHashMap();
        this.A = LazyKt__LazyJVMKt.lazy(new ALambdaS847S0100000_16(this, 1286));
        this.B = new AObjectS286S0100000_16(this, 858);
        this.C = new AObjectS286S0100000_16(this, 865);
        this.D = new AObjectS286S0100000_16(this, 857);
    }
}
