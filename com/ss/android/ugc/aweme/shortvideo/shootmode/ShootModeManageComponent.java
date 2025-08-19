package com.ss.android.ugc.aweme.shortvideo.shootmode;

import X.C083P;
import X.C0R57;
import X.C1339120kqJ;
import X.C1G59;
import X.C20224513y4;
import X.C680150QfK;
import X.C680170QfM;
import X.C685920Qod;
import X.C687490QrA;
import X.C687530QrE;
import X.C692300Qyv;
import X.C694440R5r;
import X.C694510R5y;
import X.C701330RWe;
import X.InterfaceC383470Ety;
import X.InterfaceC680210QfQ;
import X.InterfaceC687120QqZ;
import X.InterfaceC687500QrB;
import X.InterfaceC687510QrC;
import X.InterfaceC688720Qt9;
import X.InterfaceC688860QtN;
import X.InterfaceC690560Qw7;
import Y.AObjectS286S0100000_16;
import com.bytedance.als.LogicComponent;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.services.composer.common.Creation;
import com.ss.android.ugc.aweme.services.composer.feature.FeatureConfig;
import com.ss.android.ugc.aweme.services.composer.feature.camera.features.FeatureCameraTab;
import com.ss.android.ugc.aweme.shootmode.CameraShootMode;
import com.ss.android.ugc.aweme.shootmode.CameraShootModeKt;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.util.ToolsLogUtil;
import com.ss.ugc.aweme.creation.camera.CameraComposer;
import com.ss.ugc.aweme.creation.camera.Mode;
import io.reactivex.subjects.ReplaySubject;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Pair;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS371S0000000_16;
import kotlin.jvm.internal.ALambdaS847S0100000_16;
import kotlin.jvm.internal.ALambdaS900S0100000_16;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes9.dex */
public final class ShootModeManageComponent extends LogicComponent<InterfaceC687510QrC> implements InterfaceC687510QrC, InterfaceC680210QfQ {
    public static final /* synthetic */ KProperty<Object>[] p;
    public final ObjectContainer a;
    public final HashMap<CameraShootMode, InterfaceC687120QqZ> b;
    public final List<InterfaceC687120QqZ> c;
    public final HashMap<CameraShootMode, InterfaceC687500QrB> d;
    public final C680150QfK e;
    public final C680150QfK f;
    public CameraShootMode g;
    public final ShootModeManageComponent h;
    public CameraShootMode i;
    public boolean j;
    public final Lazy k;
    public final C692300Qyv<C687530QrE> l;

    /* renamed from: m, reason: collision with root package name */
    public final C694510R5y<List<InterfaceC687120QqZ>> f12540m;
    public final ReplaySubject<Pair<InterfaceC687120QqZ, Boolean>> n;
    public final Lazy o;

    @Override // X.InterfaceC687510QrC
    public final C692300Qyv D11() {
        return this.l;
    }

    @Override // X.InterfaceC687510QrC
    public final C694510R5y SF() {
        return this.f12540m;
    }

    @Override // X.InterfaceC687510QrC
    public final CameraShootMode d2() {
        return this.i;
    }

    @Override // com.bytedance.als.LogicComponent
    public final InterfaceC383470Ety getApiComponent() {
        return this.h;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    @Override // X.InterfaceC687510QrC
    public final ReplaySubject<Pair<InterfaceC687120QqZ, Boolean>> jY() {
        return this.n;
    }

    @Override // X.InterfaceC687510QrC
    public final boolean Kd1() {
        CameraShootMode cameraShootMode = this.i;
        if (cameraShootMode != CameraShootMode.SHOOT_MODE_TEXT && cameraShootMode != CameraShootMode.SHOOT_MODE_STORY_TEXT) {
            return false;
        }
        return true;
    }

    @Override // X.InterfaceC687510QrC
    public final boolean MS0() {
        CameraShootMode cameraShootMode = this.i;
        if (cameraShootMode != CameraShootMode.SHOOT_MODE_PHOTO && cameraShootMode != CameraShootMode.SHOOT_MODE_PHOTO_M) {
            return false;
        }
        return true;
    }

    @Override // X.InterfaceC687510QrC
    public final boolean Ul() {
        if (this.i == CameraShootMode.SHOOT_MODE_LIVE) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC687510QrC
    public final boolean ex0() {
        if (this.i == CameraShootMode.SHOOT_MODE_PHOTO_M) {
            return true;
        }
        return false;
    }

    public final ShortVideoContext getShortVideoContext() {
        return (ShortVideoContext) this.e.getValue(this, p[0]);
    }

    @Override // X.InterfaceC687510QrC
    public final boolean ob() {
        if (!ex0() && lD0()) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC687510QrC
    public final boolean pX0() {
        if (this.i == CameraShootMode.SHOOT_MODE_NOW_CAMERA) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC687510QrC
    public final boolean pY() {
        CameraShootMode cameraShootMode = this.i;
        if (cameraShootMode != CameraShootMode.SHOOT_MODE_PHOTO && cameraShootMode != CameraShootMode.SHOOT_MODE_PHOTO_M) {
            return false;
        }
        return true;
    }

    public final InterfaceC690560Qw7 t0() {
        return (InterfaceC690560Qw7) this.f.getValue(this, p[1]);
    }

    @Override // X.InterfaceC687510QrC
    public final boolean y40() {
        if (this.i == CameraShootMode.SHOOT_MODE_QUICK) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC687510QrC
    public final boolean F00() {
        if (this.i != CameraShootMode.SHOOT_MODE_QUICK && !V91(null) && !C687490QrA.LIZ(this.i)) {
            return false;
        }
        return true;
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(ShootModeManageComponent.class, "shortVideoContext", "getShortVideoContext()Lcom/ss/android/ugc/aweme/shortvideo/ShortVideoContext;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(ShootModeManageComponent.class, "cameraApiComponent", "getCameraApiComponent()Lcom/ss/android/ugc/aweme/shortvideo/ui/component/DMTCameraApiComponent;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(ShootModeManageComponent.class, "switchRootApi", "getSwitchRootApi()Lcom/ss/android/ugc/aweme/shortvideo/record/RecordRootSwitchApiComponent;", 0);
        Reflection.property1(propertyReference1Impl3);
        p = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3};
    }

    @Override // X.InterfaceC687510QrC
    public final boolean lD0() {
        CameraShootMode cameraShootMode = this.i;
        if (cameraShootMode != CameraShootMode.SHOOT_MODE_TEXT && cameraShootMode != CameraShootMode.SHOOT_MODE_MV && cameraShootMode != CameraShootMode.SHOOT_MODE_LITE_THEME && cameraShootMode != CameraShootMode.SHOOT_MODE_ALBUM && cameraShootMode != CameraShootMode.SHOOT_MODE_NOW_CAMERA && cameraShootMode != CameraShootMode.SHOOT_MODE_INSPIRE && cameraShootMode != CameraShootMode.SHOOT_MODE_CREATION_ALBUM && cameraShootMode != CameraShootMode.SHOOT_MODE_STORY_TEXT) {
            return true;
        }
        return false;
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onCreate() {
        super.onCreate();
        this.l.observe(this, new AObjectS286S0100000_16(this, 264));
        if (this.a.LIZLLL(InterfaceC688860QtN.class)) {
            whenReadyOrThrowInternal(this.a, InterfaceC688860QtN.class, new ALambdaS900S0100000_16(this, 622));
        }
    }

    @Override // X.InterfaceC687510QrC
    public final List<InterfaceC687120QqZ> BH0() {
        List listLIZIZ;
        CameraComposer camera;
        Mode mode;
        Boolean inMainShoot;
        List<String> list;
        FeatureConfig featureConfig;
        if (((ArrayList) this.c).isEmpty()) {
            String str = "";
            if (C701330RWe.LJIIZILJ(getShortVideoContext())) {
                FeatureCameraTab featureCameraTabLJIIJ = C701330RWe.LJIIJ(getShortVideoContext());
                if (featureCameraTabLJIIJ == null) {
                    listLIZIZ = CollectionsKt__CollectionsKt.emptyList();
                } else {
                    ArrayList arrayList = new ArrayList();
                    Creation creation = getShortVideoContext().U6;
                    if (creation != null && (featureConfig = creation.getFeatureConfig()) != null) {
                        inMainShoot = featureConfig.getInMainShoot();
                    } else {
                        inMainShoot = null;
                    }
                    if (Intrinsics.areEqual(inMainShoot, Boolean.TRUE)) {
                        String shootWay = getShortVideoContext().getEditReportModel().getShootWay();
                        if (shootWay != null) {
                            str = shootWay;
                        }
                        List listLIZIZ2 = C083P.LIZIZ(str);
                        for (Object obj : listLIZIZ2) {
                            C20224513y4.LIZ(obj, arrayList);
                            if (featureCameraTabLJIIJ.getModeSortMap().keySet().contains(obj) && (list = featureCameraTabLJIIJ.getModeSortMap().get(obj)) != null) {
                                for (Object obj2 : list) {
                                    arrayList.remove(obj2);
                                    arrayList.add(obj2);
                                }
                            }
                        }
                        C1339120kqJ c1339120kqJ = C1339120kqJ.LIZIZ;
                        StringBuilder sb = new StringBuilder("getSortListFromTabConfig: sort list ");
                        ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
                        Iterator it = arrayList.iterator();
                        while (it.hasNext()) {
                            arrayList2.add(it.next());
                        }
                        sb.append(arrayList2);
                        sb.append(", main tab list ");
                        ArrayList arrayList3 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listLIZIZ2, 10));
                        Iterator it2 = listLIZIZ2.iterator();
                        while (it2.hasNext()) {
                            arrayList3.add(it2.next());
                        }
                        sb.append(arrayList3);
                        ToolsLogUtil.i(c1339120kqJ, "shoot_mode", sb.toString());
                        listLIZIZ = arrayList;
                    } else {
                        for (Map.Entry<String, List<String>> entry : featureCameraTabLJIIJ.getModeSortMap().entrySet()) {
                            arrayList.add(entry.getKey());
                            Iterator<T> it3 = entry.getValue().iterator();
                            while (it3.hasNext()) {
                                arrayList.add(it3.next());
                            }
                        }
                        C1339120kqJ c1339120kqJ2 = C1339120kqJ.LIZIZ;
                        StringBuilder sb2 = new StringBuilder("getSortListFromTabConfig: sort list ");
                        ArrayList arrayList4 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
                        Iterator it4 = arrayList.iterator();
                        while (it4.hasNext()) {
                            arrayList4.add(it4.next());
                        }
                        sb2.append(arrayList4);
                        ToolsLogUtil.i(c1339120kqJ2, "shoot_mode", sb2.toString());
                        listLIZIZ = arrayList;
                    }
                }
            } else {
                String shootWay2 = getShortVideoContext().getEditReportModel().getShootWay();
                if (shootWay2 != null) {
                    str = shootWay2;
                }
                listLIZIZ = C083P.LIZIZ(str);
            }
            Iterator it5 = listLIZIZ.iterator();
            while (it5.hasNext()) {
                CameraShootMode cameraShootModeFindCameraShootModeByLabel = CameraShootModeKt.findCameraShootModeByLabel((String) it5.next());
                if (cameraShootModeFindCameraShootModeByLabel != null && this.b.containsKey(cameraShootModeFindCameraShootModeByLabel)) {
                    List<InterfaceC687120QqZ> list2 = this.c;
                    InterfaceC687120QqZ interfaceC687120QqZ = this.b.get(cameraShootModeFindCameraShootModeByLabel);
                    Intrinsics.checkNotNull(interfaceC687120QqZ);
                    ((ArrayList) list2).add(interfaceC687120QqZ);
                }
            }
            HashMap<CameraShootMode, InterfaceC687120QqZ> map = this.b;
            ArrayList arrayList5 = new ArrayList(map.size());
            Iterator<Map.Entry<CameraShootMode, InterfaceC687120QqZ>> it6 = map.entrySet().iterator();
            while (it6.hasNext()) {
                arrayList5.add(it6.next().getValue());
            }
            ArrayList arrayList6 = new ArrayList();
            Iterator it7 = arrayList5.iterator();
            while (it7.hasNext()) {
                Object next = it7.next();
                if (!listLIZIZ.contains(((InterfaceC687120QqZ) next).LIZIZ().getLabel())) {
                    arrayList6.add(next);
                }
            }
            ((ArrayList) this.c).addAll(arrayList6);
            Creation creation2 = getShortVideoContext().U6;
            if (creation2 != null && (camera = creation2.getCamera()) != null && (mode = camera.getMode()) != null) {
                CollectionsKt__MutableCollectionsKt.removeAll((List) this.c, (Function1) new ALambdaS900S0100000_16(mode, 621));
            }
        }
        C1339120kqJ c1339120kqJ3 = C1339120kqJ.LIZIZ;
        StringBuilder sb3 = new StringBuilder("getShootModeUI ");
        List<InterfaceC687120QqZ> list3 = this.c;
        ArrayList arrayList7 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list3, 10));
        Iterator it8 = ((ArrayList) list3).iterator();
        while (it8.hasNext()) {
            arrayList7.add(((InterfaceC687120QqZ) it8.next()).LIZIZ().getLabel());
        }
        sb3.append(arrayList7);
        ToolsLogUtil.d(c1339120kqJ3, "shoot_mode", sb3.toString());
        return this.c;
    }

    @Override // X.InterfaceC687510QrC
    public final InterfaceC687120QqZ IU0(CameraShootMode shootMode) {
        Intrinsics.checkNotNullParameter(shootMode, "shootMode");
        return this.b.get(shootMode);
    }

    @Override // X.InterfaceC687510QrC
    public final boolean DH0(CameraShootMode cameraShootMode) {
        CameraShootMode cameraShootModeLIZIZ;
        InterfaceC687120QqZ interfaceC687120QqZ = this.b.get(cameraShootMode);
        if (interfaceC687120QqZ != null) {
            cameraShootModeLIZIZ = interfaceC687120QqZ.LIZIZ();
        } else {
            cameraShootModeLIZIZ = null;
        }
        if (cameraShootModeLIZIZ == CameraShootMode.SHOOT_MODE_PHOTO_M) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC687510QrC
    public final void LLZZZIL(C0R57 event) {
        Intrinsics.checkNotNullParameter(event, "event");
        ((C694440R5r) this.o.getValue()).onEvent(event);
    }

    @Override // X.InterfaceC687510QrC
    public final boolean V91(CameraShootMode cameraShootMode) {
        CameraShootMode cameraShootModeLIZLLL;
        HashMap<CameraShootMode, InterfaceC687120QqZ> map = this.b;
        if (cameraShootMode == null) {
            cameraShootMode = this.i;
        }
        InterfaceC687120QqZ interfaceC687120QqZ = map.get(cameraShootMode);
        if (interfaceC687120QqZ != null) {
            cameraShootModeLIZLLL = interfaceC687120QqZ.LIZLLL();
        } else {
            cameraShootModeLIZLLL = null;
        }
        if (cameraShootModeLIZLLL == CameraShootMode.SHOOT_MODE_SPLIT) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC687510QrC
    public final boolean FB0(CameraShootMode shootMode) {
        Intrinsics.checkNotNullParameter(shootMode, "shootMode");
        if (C687490QrA.LIZ(shootMode)) {
            if (s0(this.b, AFLambdaS371S0000000_16.get$arr$(250)) != null) {
                return true;
            }
            return false;
        }
        HashMap<CameraShootMode, InterfaceC687120QqZ> map = this.b;
        ArrayList arrayList = new ArrayList(map.size());
        Iterator<Map.Entry<CameraShootMode, InterfaceC687120QqZ>> it = map.entrySet().iterator();
        while (it.hasNext()) {
            arrayList.add(it.next().getValue().LIZIZ());
        }
        return arrayList.contains(shootMode);
    }

    @Override // X.InterfaceC687510QrC
    public final boolean Oc0(CameraShootMode cameraShootMode) {
        CameraShootMode cameraShootMode2;
        InterfaceC687120QqZ interfaceC687120QqZ;
        if (cameraShootMode == null) {
            cameraShootMode2 = this.i;
        } else {
            cameraShootMode2 = cameraShootMode;
        }
        CameraShootMode cameraShootModeLIZLLL = null;
        if (C687490QrA.LIZ(cameraShootMode2)) {
            Map.Entry entryS0 = s0(this.b, AFLambdaS371S0000000_16.get$arr$(251));
            if (entryS0 != null && (interfaceC687120QqZ = (InterfaceC687120QqZ) entryS0.getValue()) != null) {
                cameraShootModeLIZLLL = interfaceC687120QqZ.LIZLLL();
            }
            if (cameraShootModeLIZLLL == CameraShootMode.SHOOT_MODE_SNAP || cameraShootModeLIZLLL == CameraShootMode.SHOOT_MODE_STORY) {
                return true;
            }
            return false;
        }
        HashMap<CameraShootMode, InterfaceC687120QqZ> map = this.b;
        if (cameraShootMode == null) {
            cameraShootMode = this.i;
        }
        InterfaceC687120QqZ interfaceC687120QqZ2 = map.get(cameraShootMode);
        if (interfaceC687120QqZ2 != null) {
            cameraShootModeLIZLLL = interfaceC687120QqZ2.LIZLLL();
        }
        if (cameraShootModeLIZLLL == CameraShootMode.SHOOT_MODE_SNAP || cameraShootModeLIZLLL == CameraShootMode.SHOOT_MODE_STORY) {
            return true;
        }
        return false;
    }

    public final boolean u0(String str) {
        if (!Intrinsics.areEqual(str, CameraShootMode.SHOOT_MODE_TEXT.getUiTag()) && !Intrinsics.areEqual(str, CameraShootMode.SHOOT_MODE_MV.getUiTag()) && !Intrinsics.areEqual(str, CameraShootMode.SHOOT_MODE_PHOTO_M.getUiTag()) && !Intrinsics.areEqual(str, CameraShootMode.SHOOT_MODE_LIVE.getUiTag()) && !Intrinsics.areEqual(str, CameraShootMode.SHOOT_MODE_INSPIRE.getUiTag()) && !Intrinsics.areEqual(str, CameraShootMode.SHOOT_MODE_CREATION_ALBUM.getUiTag()) && !Intrinsics.areEqual(str, CameraShootMode.SHOOT_MODE_STORY_TEXT.getUiTag()) && !C701330RWe.LJJIIJZLJL(getShortVideoContext())) {
            return false;
        }
        return true;
    }

    public static Map.Entry s0(Map map, Function1 predicate) {
        Intrinsics.checkNotNullParameter(map, "<this>");
        Intrinsics.checkNotNullParameter(predicate, "predicate");
        for (Map.Entry entry : map.entrySet()) {
            if (((Boolean) predicate.invoke(entry)).booleanValue()) {
                return entry;
            }
        }
        return null;
    }

    @Override // X.InterfaceC687510QrC
    public final void Rv0(CameraShootMode shootMode, InterfaceC687500QrB component) {
        String uiTag;
        Intrinsics.checkNotNullParameter(shootMode, "shootMode");
        Intrinsics.checkNotNullParameter(component, "component");
        this.d.put(shootMode, component);
        if (this.i == shootMode) {
            InterfaceC687500QrB interfaceC687500QrB = this.d.get(shootMode);
            if (interfaceC687500QrB != null) {
                C687530QrE value = this.l.getValue();
                Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
                interfaceC687500QrB.LLLZIIL(value);
            }
            C1339120kqJ c1339120kqJ = C1339120kqJ.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            CameraShootMode cameraShootMode = this.g;
            if (cameraShootMode != null) {
                uiTag = cameraShootMode.getUiTag();
            } else {
                uiTag = null;
            }
            sb.append(uiTag);
            sb.append(" onUnSelected, ");
            sb.append(shootMode.getUiTag());
            sb.append(" onSelected, changeType=0");
            C1G59.LJIILJJIL(c1339120kqJ, "shoot_mode", StringBuilderCache.release(sb));
            this.g = this.i;
        }
    }

    public ShootModeManageComponent(ObjectContainer diContainer, HashMap<CameraShootMode, InterfaceC687120QqZ> shootModeUIMap) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        Intrinsics.checkNotNullParameter(shootModeUIMap, "shootModeUIMap");
        this.a = diContainer;
        this.b = shootModeUIMap;
        this.c = new ArrayList();
        this.d = new HashMap<>();
        this.e = C680170QfM.LIZ(diContainer, ShortVideoContext.class);
        this.f = C680170QfM.LIZ(diContainer, InterfaceC690560Qw7.class);
        C680170QfM.LIZ(diContainer, InterfaceC688720Qt9.class);
        this.h = this;
        CameraShootMode defaultShootMode = getShortVideoContext().C2;
        Intrinsics.checkNotNullExpressionValue(defaultShootMode, "defaultShootMode");
        this.i = defaultShootMode;
        this.k = LazyKt__LazyJVMKt.lazy(new ALambdaS847S0100000_16(this, 656));
        this.l = new C692300Qyv<>(new C687530QrE((CameraShootMode) null, this.i, 0, 12));
        this.f12540m = new C694510R5y<>();
        ReplaySubject<Pair<InterfaceC687120QqZ, Boolean>> replaySubjectCreate = ReplaySubject.create();
        Intrinsics.checkNotNullExpressionValue(replaySubjectCreate, "create(...)");
        this.n = replaySubjectCreate;
        this.o = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new ALambdaS847S0100000_16(this, 658));
    }

    public final boolean x0(ShortVideoContext shortVideoContext, String str, String str2) {
        if (!shortVideoContext.Q6) {
            return false;
        }
        if ((!u0(str) && !u0(str2)) || (!u0(str) && u0(str2))) {
            return false;
        }
        if (u0(str) && !u0(str2)) {
            return true;
        }
        if (u0(str)) {
            u0(str2);
            return false;
        }
        return false;
    }

    @Override // X.InterfaceC687510QrC
    public final void pG(int i, CameraShootMode shootMode, boolean z) {
        String uiTag;
        Intrinsics.checkNotNullParameter(shootMode, "shootMode");
        this.i = shootMode;
        getShortVideoContext().y2 = shootMode;
        C687530QrE c687530QrE = new C687530QrE(this.g, shootMode, z, i);
        InterfaceC687500QrB interfaceC687500QrB = this.d.get(this.g);
        if (interfaceC687500QrB != null) {
            interfaceC687500QrB.q0(c687530QrE);
        }
        InterfaceC687500QrB interfaceC687500QrB2 = this.d.get(shootMode);
        if (interfaceC687500QrB2 != null) {
            interfaceC687500QrB2.LLLZIIL(c687530QrE);
        }
        this.l.LJFF(c687530QrE);
        C1339120kqJ c1339120kqJ = C1339120kqJ.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        CameraShootMode cameraShootMode = this.g;
        if (cameraShootMode != null) {
            uiTag = cameraShootMode.getUiTag();
        } else {
            uiTag = null;
        }
        sb.append(uiTag);
        sb.append(" onUnSelected, ");
        sb.append(shootMode.getUiTag());
        sb.append(" onSelected, changeType=");
        sb.append(i);
        C1G59.LJIILJJIL(c1339120kqJ, "shoot_mode", StringBuilderCache.release(sb));
        this.g = this.i;
    }

    @Override // X.InterfaceC687510QrC
    public final void YT0(CameraShootMode shootMode, C685920Qod ui, boolean z) {
        CameraComposer camera;
        Mode mode;
        Intrinsics.checkNotNullParameter(shootMode, "shootMode");
        Intrinsics.checkNotNullParameter(ui, "ui");
        if (this.b.containsKey(shootMode)) {
            return;
        }
        this.b.put(shootMode, ui);
        if (z) {
            ((ArrayList) this.c).clear();
            this.f12540m.LJI(BH0());
            return;
        }
        boolean z2 = true;
        if (!((ArrayList) this.c).isEmpty()) {
            Creation creation = getShortVideoContext().U6;
            if (creation != null && (camera = creation.getCamera()) != null && (mode = camera.getMode()) != null && (((!mode.getAllowMode().isEmpty()) && !mode.getAllowMode().contains(shootMode.getLabel())) || mode.getBlockMode().contains(shootMode.getLabel()))) {
                return;
            }
            if (this.i != shootMode) {
                z2 = false;
            }
            C1339120kqJ c1339120kqJ = C1339120kqJ.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("registerShootModeUIAsync ");
            sb.append(shootMode.getLabel());
            sb.append(", landing=");
            sb.append(z2);
            ToolsLogUtil.d(c1339120kqJ, "shoot_mode", StringBuilderCache.release(sb));
            ((ArrayList) this.c).add(ui);
            this.n.onNext(new Pair<>(ui, Boolean.valueOf(z2)));
            return;
        }
        C1339120kqJ c1339120kqJ2 = C1339120kqJ.LIZIZ;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("registerShootModeUI ");
        sb2.append(shootMode.getLabel());
        ToolsLogUtil.d(c1339120kqJ2, "shoot_mode", StringBuilderCache.release(sb2));
    }
}
