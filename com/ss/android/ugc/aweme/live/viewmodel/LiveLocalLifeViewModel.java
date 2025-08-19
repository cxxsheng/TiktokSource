package com.ss.android.ugc.aweme.live.viewmodel;

import X.C0JYB;
import X.C1300540jq5;
import X.C1510810pJE;
import X.C1FAQ;
import X.C1FZO;
import X.C21285618Bn;
import X.C2243901ClN;
import X.C2321041FmV;
import X.C2321111Fmc;
import X.C2321471FnC;
import X.C2339811Gbg;
import X.C2340291GcS;
import X.C2340901GdR;
import X.C2340931GdU;
import X.C2340941GdV;
import X.C2341011Gdc;
import X.C2341081Gdj;
import X.C2341291Ge4;
import X.C2343101Ggz;
import X.C3290019h;
import X.C406060FpJ;
import X.C939190aRG;
import X.C965440b7b;
import X.C965460b7d;
import X.InterfaceC2243881ClL;
import X.InterfaceC2340831GdK;
import X.InterfaceC2341101Gdl;
import X.InterfaceC2341271Ge2;
import android.os.SystemClock;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.api.IRoomModuleService;
import com.bytedance.android.livesdk.chatroom.room.backend.ILiveRoomBackendUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.xbridge.event.EventCenter;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.live.anchor.LifeAnchorDynamicIconManager;
import com.ss.android.ugc.aweme.live.controller.LiveLocalLifeControllerProvider;
import com.ss.android.ugc.aweme.live.dsl.card.LiveLocalLifeCardDSLEngine;
import com.ss.android.ugc.aweme.live.goodsshelves.manager.CacheManager;
import com.ss.android.ugc.aweme.live.goodsshelves.manager.GoodsShelfCardPreloadManager;
import com.ss.android.ugc.aweme.live.goodsshelves.manager.PagedCacheManager;
import com.ss.android.ugc.aweme.live.goodsshelves.ui.GoodsShelvesDialogFragment;
import com.ss.android.ugc.aweme.live.goodsshelves.viewmodel.LiveGoodsShelvesViewModel;
import com.ss.android.ugc.aweme.live.model.LiveLocalLifeRoomInfo;
import com.ss.android.ugc.aweme.live.model.PackComponentBackendModel;
import com.ss.android.ugc.aweme.live.msgcenter.interfaces.ReleaseScene;
import com.ss.android.ugc.aweme.live.util.LiveLocalLifeUtil;
import com.ss.android.ugc.aweme.live.viewmodel.LiveLocalLifeViewModel;
import com.ss.android.ugc.aweme.poi.PoiLiveServiceDelegate;
import com.ss.android.ugc.aweme.poi.service.IPoiLiveService;
import java.lang.ref.WeakReference;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS348S0000000_50;
import kotlin.jvm.internal.AFLambdaS349S0000000_51;
import kotlin.jvm.internal.ALambdaS18S0100200_51;
import kotlin.jvm.internal.ALambdaS193S0101000_51;
import kotlin.jvm.internal.ALambdaS46S0000100_31;
import kotlin.jvm.internal.ALambdaS4S2200100_51;
import kotlin.jvm.internal.ALambdaS862S0100000_31;
import kotlin.jvm.internal.ALambdaS881S0100000_50;
import kotlin.jvm.internal.ALambdaS882S0100000_51;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes48.dex */
public final class LiveLocalLifeViewModel extends ViewModel {

    /* renamed from: O, reason: collision with root package name */
    public static String f11070O = "";
    public Map<String, Object> A;
    public Map<String, Object> B;
    public boolean C;
    public final Lazy D;
    public final Lazy E;
    public final Lazy F;
    public GoodsShelvesDialogFragment G;
    public GoodsShelvesDialogFragment H;
    public final C1300540jq5 I;

    /* renamed from: J, reason: collision with root package name */
    public final C2243901ClN f11071J;
    public C2340931GdU K;
    public volatile C2340941GdV L;
    public boolean M;
    public String N;
    public final String a;
    public boolean b;
    public MutableLiveData<C2341291Ge4> d;
    public final LiveLocalLifeCardDSLEngine f;
    public MutableLiveData<C1FAQ> h;
    public boolean j;
    public boolean k;
    public boolean l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f11072m;
    public boolean n;
    public boolean q;
    public final C2340291GcS r;
    public final InterfaceC2341271Ge2 s;

    /* renamed from: t, reason: collision with root package name */
    public final Lazy f11073t;
    public final Lazy u;
    public final Lazy v;
    public final C2321111Fmc w;
    public final Lazy x;
    public InterfaceC2341101Gdl y;
    public Map<Integer, Map<String, String>> z;
    public final Map<Number, LiveGoodsShelvesViewModel> c = new LinkedHashMap();
    public final Lazy e = LazyKt__LazyJVMKt.lazy(new ALambdaS882S0100000_51(this, 293));
    public final C2339811Gbg g = new C2339811Gbg();
    public final MutableLiveData<C1510810pJE> i = new MutableLiveData<>(new C1510810pJE(2));
    public String o = "none";
    public String p = "";

    public final LiveLocalLifeRoomInfo il1() {
        return LiveLocalLifeUtil.LJFF(this.a);
    }

    public final void Zk1() {
        C1FZO.LJII(new ALambdaS882S0100000_51(this, 292));
    }

    public final C2321041FmV cl1() {
        return (C2321041FmV) this.v.getValue();
    }

    public final MutableLiveData<C2341291Ge4> el1() {
        if (this.d == null) {
            this.d = new MutableLiveData<>();
        }
        return this.d;
    }

    public final C2341011Gdc fl1() {
        return (C2341011Gdc) this.e.getValue();
    }

    public final C2343101Ggz gl1() {
        return (C2343101Ggz) this.E.getValue();
    }

    public final GoodsShelfCardPreloadManager jl1() {
        return (GoodsShelfCardPreloadManager) this.u.getValue();
    }

    public final C2340901GdR kl1() {
        return (C2340901GdR) this.D.getValue();
    }

    public final boolean ll1() {
        if (dl1(1) != null) {
            return true;
        }
        return false;
    }

    public final C2321471FnC hl1() {
        if (this.l) {
            return null;
        }
        String uniqueKey = this.a;
        Intrinsics.checkNotNullParameter(uniqueKey, "uniqueKey");
        C2321471FnC c2321471FnC = C2321471FnC.LJIIIIZZ;
        if (c2321471FnC != null) {
            Intrinsics.checkNotNull(c2321471FnC);
            return c2321471FnC;
        }
        C2321471FnC c2321471FnC2 = new C2321471FnC(uniqueKey);
        C2321471FnC.LJIIIIZZ = c2321471FnC2;
        return c2321471FnC2;
    }

    public final void bl1() throws NumberFormatException {
        long j;
        ILiveRoomBackendUtils liveRoomBackendUtils;
        String roomId;
        if (!C939190aRG.LIZ()) {
            return;
        }
        try {
            roomId = il1().getRoomId();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.l.vie1.liv328", "gbac2d", "java/lang/Exception", ProfileManager.VERSION);
        }
        if (roomId != null) {
            j = Long.parseLong(roomId);
        } else {
            j = 0;
        }
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        IRoomModuleService iRoomModuleService = (IRoomModuleService) ServiceManager.getService(IRoomModuleService.class);
        if (iRoomModuleService != null && (liveRoomBackendUtils = iRoomModuleService.getLiveRoomBackendUtils()) != null) {
            ILiveRoomBackendUtils.DefaultImpls.runBackend$default(liveRoomBackendUtils, j, null, PackComponentBackendModel.class, new ALambdaS46S0000100_31(j, 2), null, new ALambdaS18S0100200_51(this, jElapsedRealtime, j, 1), null, LiveLocalLifeControllerProvider.LIZ(String.valueOf(j), this.a).LJIILIIL(), null, true, false, false, 2128, null);
        }
    }

    public final void onExitRoom() {
        C2321471FnC c2321471FnCHl1;
        Map<String, C2341081Gdj> map;
        Collection<C2341081Gdj> collectionValues;
        this.d = null;
        this.h = null;
        this.f.LIZJ();
        this.g.LIZJ();
        ((LinkedHashMap) this.c).clear();
        ((Set) this.x.getValue()).clear();
        Map<Integer, Map<String, String>> map2 = this.z;
        if (map2 != null) {
            map2.clear();
        }
        C2340901GdR c2340901GdRKl1 = kl1();
        c2340901GdRKl1.LIZIZ = 0L;
        c2340901GdRKl1.LIZJ = null;
        c2340901GdRKl1.LIZLLL = 0L;
        c2340901GdRKl1.LJ = null;
        c2340901GdRKl1.LJFF = 0;
        c2340901GdRKl1.LJI = null;
        c2340901GdRKl1.LJII = false;
        Map<String, Object> map3 = this.A;
        if (map3 != null) {
            map3.clear();
        }
        Map<String, Object> map4 = this.B;
        if (map4 != null) {
            map4.clear();
        }
        LifeAnchorDynamicIconManager lifeAnchorDynamicIconManager = (LifeAnchorDynamicIconManager) this.F.getValue();
        lifeAnchorDynamicIconManager.LIZLLL = null;
        lifeAnchorDynamicIconManager.LJ = 0;
        C406060FpJ c406060FpJ = lifeAnchorDynamicIconManager.LIZJ;
        if (c406060FpJ != null && (map = c406060FpJ.LIZ) != null && (collectionValues = map.values()) != null) {
            boolean z = false;
            for (C2341081Gdj c2341081Gdj : collectionValues) {
                if (c2341081Gdj.LIZJ() > c2341081Gdj.LIZLLL()) {
                    c2341081Gdj.LJII(c2341081Gdj.LIZJ());
                    z = true;
                }
            }
            if (z) {
                lifeAnchorDynamicIconManager.LIZIZ(lifeAnchorDynamicIconManager.LIZJ);
            }
        }
        GoodsShelvesDialogFragment goodsShelvesDialogFragment = this.G;
        if (goodsShelvesDialogFragment != null) {
            goodsShelvesDialogFragment.dismissAllowingStateLoss();
        }
        this.G = null;
        GoodsShelvesDialogFragment goodsShelvesDialogFragment2 = this.H;
        if (goodsShelvesDialogFragment2 != null) {
            goodsShelvesDialogFragment2.dismissAllowingStateLoss();
        }
        this.H = null;
        try {
            if (ABManager.getInstance().getIntValue(true, "live_local_life_view_model_leak", 31744, 1) != 1 && (c2321471FnCHl1 = hl1()) != null) {
                c2321471FnCHl1.LJI();
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.l.ex.liv394", "gva", "java/lang/Throwable", ProfileManager.VERSION);
        }
        cl1().LIZIZ();
        C2321111Fmc c2321111Fmc = this.w;
        EventCenter.unregisterJsEventSubscriber("event_shopping_add_cart_animation", c2321111Fmc.LIZ);
        EventCenter.unregisterJsEventSubscriber("event_shopping_add_cart_change_count", c2321111Fmc.LIZ);
        EventCenter.unregisterJsEventSubscriber("event_shopping_sku_add_cart_finish", c2321111Fmc.LIZ);
        this.L = null;
        IPoiLiveService iPoiLiveServiceLJIL = PoiLiveServiceDelegate.LJIL();
        if (iPoiLiveServiceLJIL != null) {
            iPoiLiveServiceLJIL.LJIIIIZZ(this.a);
        }
    }

    public final void al1(int i) {
        if (this.L != null) {
            return;
        }
        C1FZO.LJII(new ALambdaS193S0101000_51(this, i, 10));
    }

    public final LiveGoodsShelvesViewModel nl1(Number key) {
        Intrinsics.checkNotNullParameter(key, "key");
        return (LiveGoodsShelvesViewModel) ((LinkedHashMap) this.c).get(key);
    }

    public final LiveGoodsShelvesViewModel dl1(Number key) {
        Intrinsics.checkNotNullParameter(key, "key");
        LiveGoodsShelvesViewModel liveGoodsShelvesViewModelNl1 = nl1(key);
        if (liveGoodsShelvesViewModelNl1 == null) {
            return nl1(2);
        }
        return liveGoodsShelvesViewModelNl1;
    }

    public final String ml1(String from) {
        C2341291Ge4 value;
        C965460b7d c965460b7dLJ;
        C965440b7b c965440b7bLIZ;
        Intrinsics.checkNotNullParameter(from, "from");
        MutableLiveData<C2341291Ge4> mutableLiveDataEl1 = el1();
        if (mutableLiveDataEl1 != null && (value = mutableLiveDataEl1.getValue()) != null && (c965460b7dLJ = value.LJ()) != null && (c965440b7bLIZ = c965460b7dLJ.LIZ()) != null) {
            String strLIZ = c965440b7bLIZ.LIZ();
            if (strLIZ == null) {
                strLIZ = "";
            }
            Map<String, String> mapLIZIZ = c965440b7bLIZ.LIZIZ();
            if (mapLIZIZ != null && (!mapLIZIZ.isEmpty())) {
                String str = mapLIZIZ.get(from);
                if (str != null) {
                    return str;
                }
                return strLIZ;
            }
        }
        return "";
    }

    /* JADX WARN: Type inference failed for: r0v33, types: [X.0jq5] */
    public LiveLocalLifeViewModel(String str) {
        InterfaceC2341271Ge2 cacheManager;
        this.a = str;
        this.f = new LiveLocalLifeCardDSLEngine(str);
        this.r = new C2340291GcS(str);
        if (C3290019h.LIZ()) {
            cacheManager = new PagedCacheManager(str);
        } else {
            cacheManager = new CacheManager(str);
        }
        this.s = cacheManager;
        this.f11073t = LazyKt__LazyJVMKt.lazy(new ALambdaS862S0100000_31(this, 396));
        this.u = LazyKt__LazyJVMKt.lazy(new ALambdaS881S0100000_50(this, 226));
        this.v = LazyKt__LazyJVMKt.lazy(AFLambdaS348S0000000_50.get$arr$(375));
        this.w = new C2321111Fmc(new WeakReference(this));
        this.x = LazyKt__LazyJVMKt.lazy(AFLambdaS348S0000000_50.get$arr$(376));
        this.D = LazyKt__LazyJVMKt.lazy(new ALambdaS882S0100000_51(this, 295));
        this.E = LazyKt__LazyJVMKt.lazy(new ALambdaS882S0100000_51(this, 294));
        this.F = LazyKt__LazyJVMKt.lazy(AFLambdaS349S0000000_51.get$arr$(193));
        this.I = new InterfaceC2243881ClL() { // from class: X.0jq5
            @Override // X.InterfaceC2243881ClL
            public final void LIZJ(ReleaseScene scene) {
                Intrinsics.checkNotNullParameter(scene, "scene");
            }

            @Override // X.InterfaceC2243881ClL
            public final Object getData(String str2) {
                Map<String, String> map;
                Map<String, String> map2;
                if (Intrinsics.areEqual(str2, "all_data")) {
                    Map<Integer, Map<String, String>> map3 = this.LIZ.z;
                    if (map3 == null || (map2 = map3.get(1)) == null) {
                        return null;
                    }
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    for (Map.Entry<String, String> entry : map2.entrySet()) {
                        if (C2340461Gcj.LIZJ(entry.getValue())) {
                            linkedHashMap.put(entry.getKey(), entry.getValue());
                        }
                    }
                    return linkedHashMap;
                }
                Map<Integer, Map<String, String>> map4 = this.LIZ.z;
                if (map4 == null || (map = map4.get(1)) == null) {
                    return null;
                }
                return map.get(str2);
            }

            @Override // X.InterfaceC2243881ClL
            public final void LIZIZ(C2243901ClN subscriber, String str2) {
                Intrinsics.checkNotNullParameter(subscriber, "subscriber");
            }

            @Override // X.InterfaceC2243881ClL
            public final void LIZLLL(C2243901ClN subscriber, String str2) {
                Intrinsics.checkNotNullParameter(subscriber, "subscriber");
            }

            @Override // X.InterfaceC2243881ClL
            public final void LIZ(Boolean bool, Object updateData, String dataName) {
                Map<String, String> map;
                Intrinsics.checkNotNullParameter(dataName, "dataName");
                Intrinsics.checkNotNullParameter(updateData, "updateData");
                LiveLocalLifeViewModel liveLocalLifeViewModel = this.LIZ;
                if (liveLocalLifeViewModel.z == null) {
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    linkedHashMap.put(1, new LinkedHashMap());
                    liveLocalLifeViewModel.z = linkedHashMap;
                }
                Map<Integer, Map<String, String>> map2 = this.LIZ.z;
                if (map2 != null && (map = map2.get(1)) != null) {
                    map.put(dataName, updateData.toString());
                }
            }
        };
        this.f11071J = new C2243901ClN("event_live_maybe_exit_to_preview", null, new C0JYB() { // from class: X.1Gbq
            /* JADX WARN: Removed duplicated region for block: B:11:0x001b A[PHI: r3
              0x001b: PHI (r3v2 java.lang.Object) = (r3v0 java.lang.Object), (r3v3 java.lang.Object) binds: [B:10:0x0019, B:8:0x0016] A[DONT_GENERATE, DONT_INLINE]] */
            @Override // X.C0JYB
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void LIZ(java.lang.String r7, java.util.Map<java.lang.String, ? extends java.lang.Object> r8, java.util.Map<java.lang.String, ? extends java.lang.Object> r9) {
                /*
                    r6 = this;
                    java.lang.String r0 = "eventName"
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
                    com.ss.android.ugc.aweme.live.viewmodel.LiveLocalLifeViewModel r0 = r6.LIZ
                    boolean r0 = r0.l
                    if (r0 == 0) goto Lc
                    return
                Lc:
                    java.lang.String r4 = ""
                    if (r8 == 0) goto L18
                    java.lang.String r0 = "source"
                    java.lang.Object r3 = r8.get(r0)
                    if (r3 != 0) goto L1b
                L18:
                    r3 = r4
                    if (r8 == 0) goto L24
                L1b:
                    java.lang.String r0 = "special_params"
                    java.lang.Object r0 = r8.get(r0)
                    if (r0 == 0) goto L24
                    r4 = r0
                L24:
                    java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
                    java.lang.String r0 = "maybe exit to preview "
                    r1.append(r0)
                    r1.append(r3)
                    r5 = 32
                    r1.append(r5)
                    r1.append(r4)
                    java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
                    java.lang.String r2 = "LiveLocalLifeViewModel"
                    com.ss.android.agilelogger.ALog.i(r2, r0)
                    com.ss.android.ugc.aweme.live.viewmodel.LiveLocalLifeViewModel r0 = r6.LIZ
                    java.lang.String r0 = r0.o
                    boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r3, r0)
                    if (r0 == 0) goto L98
                    com.ss.android.ugc.aweme.live.viewmodel.LiveLocalLifeViewModel r0 = r6.LIZ
                    java.lang.String r0 = r0.p
                    boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r4, r0)
                    if (r0 == 0) goto L98
                    com.ss.android.ugc.aweme.live.viewmodel.LiveLocalLifeViewModel r0 = r6.LIZ
                    boolean r0 = r0.f11072m
                    if (r0 != 0) goto L7f
                    java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
                    java.lang.String r0 = "fail exiting to preview due to not resumed "
                    r1.append(r0)
                    r1.append(r3)
                    r1.append(r5)
                    r1.append(r4)
                    java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
                    com.ss.android.agilelogger.ALog.i(r2, r0)
                    com.ss.android.ugc.aweme.live.viewmodel.LiveLocalLifeViewModel r1 = r6.LIZ
                    java.lang.String r0 = "open_schema"
                    r1.o = r0
                    java.lang.String r0 = "checkWhenOnResume"
                    r1.p = r0
                    return
                L7f:
                    java.lang.Class<com.bytedance.android.livesdkapi.service.ILiveService> r0 = com.bytedance.android.livesdkapi.service.ILiveService.class
                    com.bytedance.android.live.base.IService r0 = com.bytedance.android.live.utility.ServiceManager.LJIIJ(r0)
                    com.bytedance.android.livesdkapi.service.IMiddlewareLiveService r0 = (com.bytedance.android.livesdkapi.service.IMiddlewareLiveService) r0
                    com.bytedance.android.livesdkapi.service.ICurrentInteractionUiAction r1 = r0.getCurrentInteractionUiAction()
                    com.ss.android.ugc.aweme.live.viewmodel.LiveLocalLifeViewModel r0 = r6.LIZ
                    com.ss.android.ugc.aweme.live.model.LiveLocalLifeRoomInfo r0 = r0.il1()
                    java.lang.String r0 = r0.getRoomId()
                    r1.excActionBySetting(r0)
                L98:
                    return
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C2339911Gbq.LIZ(java.lang.String, java.util.Map, java.util.Map):void");
            }
        });
    }

    public final void pl1(String moduleName, String actionParams) {
        String localClassName;
        Intrinsics.checkNotNullParameter(moduleName, "moduleName");
        Intrinsics.checkNotNullParameter(actionParams, "actionParams");
        this.o = moduleName;
        this.p = actionParams;
        if (Intrinsics.areEqual(moduleName, "open_goods_detail") && !StringsKt__StringsKt.contains$default((CharSequence) actionParams, (CharSequence) "poi/goodsdetail", false, 2, (Object) null)) {
            this.o = "open_schema";
        }
        if (Intrinsics.areEqual(this.o, "open_goods_detail")) {
            FragmentActivity fragmentActivityLIZ = C21285618Bn.LIZ(this.a);
            if (fragmentActivityLIZ == null || (localClassName = fragmentActivityLIZ.getLocalClassName()) == null) {
                localClassName = "";
            }
            this.p = localClassName;
        }
        if (Intrinsics.areEqual(this.o, "open_schema") && !StringsKt__StringsKt.contains$default((CharSequence) this.p, (CharSequence) "_popup", false, 2, (Object) null)) {
            this.p = "checkWhenOnResume";
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:105:0x020f  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x0228  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x02d6  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x02da  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x02dd  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x02e0  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x02e3  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x02e6  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x02e9  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x02ec  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x02ef  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x02f2  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x02f5  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x02f8  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x02fb  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x02fe  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x0301  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x0304  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x0307  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0045 A[Catch: Exception -> 0x0054, PHI: r2 r3
      0x0045: PHI (r2v14 org.json.JSONObject) = (r2v12 org.json.JSONObject), (r2v17 org.json.JSONObject) binds: [B:22:0x0043, B:18:0x003e] A[DONT_GENERATE, DONT_INLINE]
      0x0045: PHI (r3v21 java.lang.String) = (r3v19 java.lang.String), (r3v22 java.lang.String) binds: [B:22:0x0043, B:18:0x003e] A[DONT_GENERATE, DONT_INLINE], TryCatch #0 {Exception -> 0x0054, blocks: (B:9:0x0015, B:11:0x0022, B:13:0x002a, B:15:0x0032, B:17:0x003a, B:23:0x0045, B:25:0x004d), top: B:148:0x0015 }] */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0061 A[PHI: r3
      0x0061: PHI (r3v20 java.lang.String) = (r3v19 java.lang.String), (r3v21 java.lang.String), (r3v21 java.lang.String) binds: [B:22:0x0043, B:24:0x004b, B:27:0x0053] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:33:0x006d  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0078  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00ae  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00d6  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00e6  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00f1  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0137  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0142  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x014d  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0158  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x016b  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0178  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0189  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x019a  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x01a5  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x01b0  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x01b9  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x01f6  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void ol1(java.lang.String r15, java.lang.Long r16, X.C2341311Ge6 r17) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 779
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.live.viewmodel.LiveLocalLifeViewModel.ol1(java.lang.String, java.lang.Long, X.1Ge6):void");
    }

    public final void Yk1(String str, long j, String str2, InterfaceC2340831GdK interfaceC2340831GdK) {
        C1FZO.LJII(new ALambdaS4S2200100_51(this, str, j, str2, interfaceC2340831GdK, 1));
    }
}
