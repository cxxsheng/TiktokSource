package com.ss.android.ugc.gamora.recorder.dockbar.v3;

import X.AbstractC2274651Dts;
import X.AbstractC682440Qj1;
import X.AbstractC682460Qj3;
import X.AbstractC682480Qj5;
import X.C0GU8;
import X.C2276541Dwv;
import X.C470500IQj;
import X.C680150QfK;
import X.C680160QfL;
import X.C680170QfM;
import X.C682450Qj2;
import X.C682470Qj4;
import X.C682490Qj6;
import X.C690140QvR;
import X.C692300Qyv;
import X.C694510R5y;
import X.C705340Rer;
import X.InterfaceC383470Ety;
import X.InterfaceC419010GOi;
import X.InterfaceC680210QfQ;
import X.InterfaceC684500QmL;
import X.InterfaceC684770Qmm;
import X.InterfaceC685800QoR;
import X.InterfaceC686280QpD;
import X.InterfaceC687510QrC;
import X.InterfaceC687550QrG;
import X.InterfaceC688550Qss;
import X.InterfaceC688630Qt0;
import X.InterfaceC689590QuY;
import X.InterfaceC692890Qzs;
import Y.AObjectS286S0100000_16;
import android.view.View;
import bytekn.foundation.logger.Log;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.services.composer.common.Creation;
import com.ss.android.ugc.aweme.services.composer.feature.FeatureConfig;
import com.ss.android.ugc.aweme.services.composer.feature.camera.PageCamera;
import com.ss.android.ugc.aweme.services.composer.feature.camera.features.FeatureCamera;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.gamora.recorder.dockbar.v3.RecordDockBarSlotItemStyle;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS314S0000000_16;
import kotlin.jvm.internal.AFLambdaS371S0000000_16;
import kotlin.jvm.internal.ALambdaS26S0010000_16;
import kotlin.jvm.internal.ALambdaS489S0200000_16;
import kotlin.jvm.internal.ALambdaS541S0200000_16;
import kotlin.jvm.internal.ALambdaS847S0100000_16;
import kotlin.jvm.internal.ALambdaS900S0100000_16;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes9.dex */
public final class RecordDockBarSlotComponent extends AbstractC682480Qj5<InterfaceC684770Qmm, AbstractC682440Qj1, RecordDockBarScene, C682450Qj2, C470500IQj> implements InterfaceC684770Qmm, InterfaceC686280QpD, InterfaceC680210QfQ {
    public static final /* synthetic */ KProperty<Object>[] x;
    public final ObjectContainer d;
    public final AbstractC2274651Dts e;
    public final C682470Qj4<RecordDockBarSlotItemId> f;
    public boolean g;
    public final C680150QfK h;
    public final C680160QfL i;
    public final C680160QfL j;
    public final C680160QfL k;
    public final C680160QfL l;

    /* renamed from: m, reason: collision with root package name */
    public Function1<? super List<View>, Unit> f13993m;
    public final Lazy n;
    public int o;
    public final int p;
    public final int q;
    public final int r;
    public final Function0<RecordDockBarScene> s;

    /* renamed from: t, reason: collision with root package name */
    public final Function0<C682450Qj2> f13994t;
    public final Function0<C470500IQj> u;
    public final C694510R5y<Unit> v;
    public final C694510R5y w;

    @Override // com.bytedance.als.ui.UIStateComponent, com.bytedance.als.LogicComponent
    public final InterfaceC383470Ety getApiComponent() {
        return this;
    }

    @Override // com.bytedance.als.ui.UISlotComponent
    public final int getHideAnimationRes() {
        return 0;
    }

    @Override // com.bytedance.als.ui.UISlotComponent
    public final int getShowAnimationRes() {
        return 0;
    }

    @Override // X.InterfaceC684770Qmm
    public final C705340Rer<Unit> Hf() {
        return this.w;
    }

    @Override // X.InterfaceC684770Qmm
    public final void WT0() {
        t0();
    }

    @Override // com.bytedance.als.ui.UIStateComponent
    public final Function0<C682450Qj2> getDefaultStates() {
        return this.f13994t;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.d;
    }

    @Override // com.bytedance.als.ui.UIStateComponent
    public final Function0<C470500IQj> getSceneActions() {
        return this.u;
    }

    @Override // com.bytedance.als.ui.UISlotComponent
    public final Function0<RecordDockBarScene> getSceneInstance() {
        return this.s;
    }

    public final void onNoTouchEvent() {
        this.v.LJI(Unit.INSTANCE);
    }

    @Override // X.InterfaceC684770Qmm
    public final void be() {
        setState(AFLambdaS371S0000000_16.get$arr$(547));
    }

    public final ShortVideoContext getShortVideoContext() {
        return (ShortVideoContext) this.l.getValue(this, x[4]);
    }

    @Override // X.AbstractC682480Qj5
    public final void s0() {
        setState(AFLambdaS371S0000000_16.get$arr$(548));
    }

    public final InterfaceC689590QuY u0() {
        return (InterfaceC689590QuY) this.j.getValue(this, x[2]);
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(RecordDockBarSlotComponent.class, "recordUiApiComponent", "getRecordUiApiComponent()Lcom/ss/android/ugc/aweme/shortvideo/component/RecordUIApiComponent;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(RecordDockBarSlotComponent.class, "bottomTabRootApi", "getBottomTabRootApi()Lcom/ss/android/ugc/aweme/shortvideo/shootmode/NewBottomTabRootApi;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(RecordDockBarSlotComponent.class, "oldBottomTabRootApi", "getOldBottomTabRootApi()Lcom/ss/android/ugc/gamora/recorder/bottom/root/RecordBottomRootApiComponent;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(RecordDockBarSlotComponent.class, "shootModeManageApi", "getShootModeManageApi()Lcom/ss/android/ugc/aweme/shortvideo/shootmode/ShootModeManageApi;", 0);
        Reflection.property1(propertyReference1Impl4);
        PropertyReference1Impl propertyReference1Impl5 = new PropertyReference1Impl(RecordDockBarSlotComponent.class, "shortVideoContext", "getShortVideoContext()Lcom/ss/android/ugc/aweme/shortvideo/ShortVideoContext;", 0);
        Reflection.property1(propertyReference1Impl5);
        x = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4, propertyReference1Impl5};
    }

    public final void t0() {
        Object next;
        Object next2;
        List<U> list = this.b;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Object obj : list) {
            RecordDockBarSlotItemStyle.LOCATION location = ((AbstractC682440Qj1) obj).LJI().getLocation();
            Object arrayList = linkedHashMap.get(location);
            if (arrayList == null) {
                arrayList = new ArrayList();
                linkedHashMap.put(location, arrayList);
            }
            ((List) arrayList).add(obj);
        }
        for (Object obj2 : linkedHashMap.keySet()) {
            List list2 = (List) linkedHashMap.get(obj2);
            if (list2 != null) {
                String name = null;
                if (obj2 == RecordDockBarSlotItemStyle.LOCATION.LEFT) {
                    Iterator it = list2.iterator();
                    while (true) {
                        if (it.hasNext()) {
                            next = it.next();
                            if (((AbstractC682440Qj1) next).LJIIL()) {
                                break;
                            }
                        } else {
                            next = null;
                            break;
                        }
                    }
                    AbstractC682440Qj1 abstractC682440Qj1 = (AbstractC682440Qj1) next;
                    Log log = Log.INSTANCE;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("adjustShowingItem left ");
                    if (abstractC682440Qj1 != null) {
                        name = abstractC682440Qj1.getClass().getName();
                    }
                    sb.append(name);
                    log.d("RecordDockBarSlotComponent", StringBuilderCache.release(sb));
                    setState(new ALambdaS489S0200000_16(abstractC682440Qj1, this, 416));
                } else {
                    Iterator it2 = list2.iterator();
                    while (true) {
                        if (it2.hasNext()) {
                            next2 = it2.next();
                            if (((AbstractC682440Qj1) next2).LJIIL()) {
                                break;
                            }
                        } else {
                            next2 = null;
                            break;
                        }
                    }
                    AbstractC682440Qj1 abstractC682440Qj12 = (AbstractC682440Qj1) next2;
                    Log log2 = Log.INSTANCE;
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("adjustShowingItem right ");
                    if (abstractC682440Qj12 != null) {
                        name = abstractC682440Qj12.getClass().getName();
                    }
                    sb2.append(name);
                    log2.d("RecordDockBarSlotComponent", StringBuilderCache.release(sb2));
                    setState(new ALambdaS489S0200000_16(abstractC682440Qj12, this, 417));
                }
            }
        }
    }

    @Override // X.AbstractC682480Qj5, com.bytedance.als.ui.UISlotComponent, com.bytedance.als.LogicComponent
    public final void onCreate() {
        Creation creation;
        FeatureConfig featureConfig;
        PageCamera pageCamera;
        FeatureCamera feature;
        C692300Qyv c692300QyvRP;
        C694510R5y c694510R5yLU;
        super.onCreate();
        this.g = false;
        Iterator it = ((ArrayList) this.b).iterator();
        while (it.hasNext()) {
            AbstractC682440Qj1 abstractC682440Qj1 = (AbstractC682440Qj1) it.next();
            ALambdaS541S0200000_16 aLambdaS541S0200000_16 = new ALambdaS541S0200000_16(this, abstractC682440Qj1, 132);
            abstractC682440Qj1.getClass();
            abstractC682440Qj1.a = aLambdaS541S0200000_16;
        }
        whenReady(this, C0GU8.class, new ALambdaS900S0100000_16(this, 1287));
        if (this.d.LIZLLL(InterfaceC687550QrG.class)) {
            whenReadyOrThrowInternal(this.d, InterfaceC687550QrG.class, new ALambdaS900S0100000_16(this, 1282));
        }
        if (this.d.LIZLLL(InterfaceC684500QmL.class)) {
            whenReadyOrThrowInternal(this.d, InterfaceC684500QmL.class, new ALambdaS900S0100000_16(this, 1283));
        }
        if (this.d.LIZLLL(InterfaceC688630Qt0.class)) {
            whenReadyOrThrowInternal(this.d, InterfaceC688630Qt0.class, new ALambdaS900S0100000_16(this, 1284));
        }
        if (this.d.LIZLLL(InterfaceC688550Qss.class)) {
            whenReadyOrThrowInternal(this.d, InterfaceC688550Qss.class, new ALambdaS900S0100000_16(this, 1285));
        }
        InterfaceC684500QmL interfaceC684500QmL = (InterfaceC684500QmL) this.d.LJIILIIL(null, InterfaceC684500QmL.class);
        if (interfaceC684500QmL != null && (c694510R5yLU = interfaceC684500QmL.LU()) != null) {
            c694510R5yLU.observe(this, new AObjectS286S0100000_16(this, 728));
        }
        Object objLJII = this.d.LJII(null, InterfaceC419010GOi.class);
        Intrinsics.checkNotNullExpressionValue(objLJII, "this.get(ALSInternalLazy…ApiComponent::class.java)");
        InterfaceC684500QmL interfaceC684500QmL2 = (InterfaceC684500QmL) ((InterfaceC419010GOi) objLJII).B41(InterfaceC684500QmL.class);
        if (interfaceC684500QmL2 != null && (c692300QyvRP = interfaceC684500QmL2.RP()) != null) {
            c692300QyvRP.observe(this, new AObjectS286S0100000_16(this, 729));
        }
        if (this.d.LIZLLL(InterfaceC692890Qzs.class)) {
            whenReadyOrThrowInternal(this.d, InterfaceC692890Qzs.class, new ALambdaS900S0100000_16(this, 1286));
        }
        ShortVideoContext shortVideoContext = getShortVideoContext();
        if (shortVideoContext == null || (creation = shortVideoContext.U6) == null || (featureConfig = creation.getFeatureConfig()) == null || (pageCamera = featureConfig.getPageCamera()) == null || (feature = pageCamera.getFeature()) == null || !Intrinsics.areEqual(feature.getDisableRecordDockerTips(), Boolean.TRUE)) {
            C690140QvR.LIZIZ(this, new ALambdaS847S0100000_16(this, 1223));
        }
    }

    @Override // X.InterfaceC684770Qmm
    public final boolean PJ0(float f) {
        if (f >= this.o) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC684770Qmm
    public final void Ts0(boolean z) {
        setState(new ALambdaS26S0010000_16(z, 71));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.InterfaceC684770Qmm
    public final void TM0(AbstractC682460Qj3<RecordDockBarSlotItemId> handler) {
        Intrinsics.checkNotNullParameter(handler, "handler");
        C682470Qj4<RecordDockBarSlotItemId> c682470Qj4 = this.f;
        c682470Qj4.getClass();
        AbstractC682460Qj3 abstractC682460Qj3 = c682470Qj4.LIZ;
        if (abstractC682460Qj3 == null) {
            c682470Qj4.LIZ = handler;
            return;
        }
        while (abstractC682460Qj3.LIZ != null) {
            abstractC682460Qj3 = abstractC682460Qj3.LIZ;
            if (abstractC682460Qj3 == null) {
                return;
            }
        }
        if (abstractC682460Qj3 == null) {
            return;
        }
        abstractC682460Qj3.LIZ = handler;
    }

    @Override // X.InterfaceC686280QpD
    public final void provideRotateViews(Function1<? super List<View>, Unit> provider) {
        Intrinsics.checkNotNullParameter(provider, "provider");
        this.f13993m = provider;
        Iterator it = ((ArrayList) this.b).iterator();
        while (it.hasNext()) {
            ((AbstractC682440Qj1) it.next()).LJIIIZ(provider);
        }
    }

    @Override // X.InterfaceC684770Qmm
    public final boolean OD(RecordDockBarSlotItemId slotItemId) {
        Intrinsics.checkNotNullParameter(slotItemId, "slotItemId");
        AbstractC682440Qj1 first = getState().LIZIZ.getFirst();
        if (first == null || first.LJIIJJI() != slotItemId) {
            AbstractC682440Qj1 first2 = getState().LIZJ.getFirst();
            if (first2 != null && first2.LJIIJJI() == slotItemId) {
                return true;
            }
            return false;
        }
        return true;
    }

    public final void x0(RecordDockBarSlotItemId slotItemId, String desc) {
        Object next;
        Intrinsics.checkNotNullParameter(slotItemId, "slotItemId");
        Intrinsics.checkNotNullParameter(desc, "desc");
        Iterator it = ((ArrayList) this.b).iterator();
        do {
            next = null;
            if (!it.hasNext()) {
                break;
            } else {
                next = it.next();
            }
        } while (((AbstractC682440Qj1) next).LJIIJJI() != slotItemId);
        AbstractC682440Qj1 abstractC682440Qj1 = (AbstractC682440Qj1) next;
        if (OD(slotItemId) && abstractC682440Qj1 != null) {
            abstractC682440Qj1.LJIIJ(desc);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RecordDockBarSlotComponent(ObjectContainer diContainer, AbstractC2274651Dts parentScene, Function1<? super C682490Qj6<AbstractC682440Qj1>, Unit> init) {
        super(parentScene, init);
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        Intrinsics.checkNotNullParameter(parentScene, "parentScene");
        Intrinsics.checkNotNullParameter(init, "init");
        this.d = diContainer;
        this.e = parentScene;
        this.f = new C682470Qj4<>();
        this.g = true;
        this.h = C680170QfM.LIZ(diContainer, InterfaceC684500QmL.class);
        this.i = C680170QfM.LIZIZ(diContainer, InterfaceC685800QoR.class);
        this.j = C680170QfM.LIZIZ(diContainer, InterfaceC689590QuY.class);
        this.k = C680170QfM.LIZIZ(diContainer, InterfaceC687510QrC.class);
        this.l = C680170QfM.LIZIZ(diContainer, ShortVideoContext.class);
        this.n = LazyKt__LazyJVMKt.lazy(AFLambdaS314S0000000_16.get$arr$(851));
        this.o = UserPublishActiveness.INVALID_VALUE;
        this.p = C2276541Dwv.LIZIZ();
        this.q = C2276541Dwv.LIZJ();
        this.r = C2276541Dwv.LIZ();
        this.s = new ALambdaS847S0100000_16(this, 1225);
        this.f13994t = new Function0<C682450Qj2>() { // from class: com.ss.android.ugc.gamora.recorder.dockbar.v3.RecordDockBarSlotComponent$defaultStates$1
            {
                super(0);
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ C682450Qj2 invoke() {
                RecordDockBarSlotComponent recordDockBarSlotComponent = this.this$0;
                recordDockBarSlotComponent.getClass();
                Ref.ObjectRef objectRef = new Ref.ObjectRef();
                Ref.ObjectRef objectRef2 = new Ref.ObjectRef();
                List<U> list = recordDockBarSlotComponent.b;
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                Iterator it = ((ArrayList) list).iterator();
                while (it.hasNext()) {
                    Object next = it.next();
                    RecordDockBarSlotItemStyle.LOCATION location = ((AbstractC682440Qj1) next).LJI().getLocation();
                    Object arrayList = linkedHashMap.get(location);
                    if (arrayList == null) {
                        arrayList = new ArrayList();
                        linkedHashMap.put(location, arrayList);
                    }
                    ((List) arrayList).add(next);
                }
                for (Object obj : linkedHashMap.keySet()) {
                    List list2 = (List) linkedHashMap.get(obj);
                    if (list2 != null) {
                        T t2 = 0;
                        T t3 = 0;
                        if (obj == RecordDockBarSlotItemStyle.LOCATION.LEFT) {
                            Iterator it2 = list2.iterator();
                            while (true) {
                                if (!it2.hasNext()) {
                                    break;
                                }
                                Object next2 = it2.next();
                                if (((AbstractC682440Qj1) next2).LJIIL()) {
                                    t2 = next2;
                                    break;
                                }
                            }
                            objectRef.element = t2;
                        } else {
                            Iterator it3 = list2.iterator();
                            while (true) {
                                if (!it3.hasNext()) {
                                    break;
                                }
                                Object next3 = it3.next();
                                if (((AbstractC682440Qj1) next3).LJIIL()) {
                                    t3 = next3;
                                    break;
                                }
                            }
                            objectRef2.element = t3;
                        }
                    }
                }
                Pair pair = TuplesKt.to(objectRef.element, objectRef2.element);
                List listEmptyList = CollectionsKt__CollectionsKt.emptyList();
                Object first = pair.getFirst();
                Boolean bool = Boolean.FALSE;
                return new C682450Qj2(listEmptyList, new Pair(first, bool), new Pair(pair.getSecond(), bool), true, false);
            }
        };
        this.u = new ALambdaS847S0100000_16(this, 1224);
        C694510R5y<Unit> c694510R5y = new C694510R5y<>();
        this.v = c694510R5y;
        this.w = c694510R5y;
    }
}
