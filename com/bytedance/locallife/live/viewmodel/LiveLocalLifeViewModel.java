package com.bytedance.locallife.live.viewmodel;

import X.C0JY8;
import X.C1300530jq4;
import X.C1510820pJF;
import X.C1FAP;
import X.C2243891ClM;
import X.C2321051FmW;
import X.C2321211Fmm;
import X.C2321321Fmx;
import X.C2339791Gbe;
import X.C2339871Gbm;
import X.C2340301GcT;
import X.C2340481Gcl;
import X.C2340891GdQ;
import X.C2340921GdT;
import X.C2340951GdW;
import X.C2341021Gdd;
import X.C2341281Ge3;
import X.C2341361GeB;
import X.C2341531GeS;
import X.C5828028x;
import X.C939180aRF;
import X.C965430b7a;
import X.C965450b7c;
import X.InterfaceC2243871ClK;
import X.InterfaceC2340831GdK;
import X.InterfaceC2341091Gdk;
import X.InterfaceC2341261Ge1;
import android.os.SystemClock;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.api.IRoomModuleService;
import com.bytedance.android.livesdk.chatroom.room.backend.ILiveRoomBackendUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.locallife.live.controller.LiveLocalLifeControllerProvider;
import com.bytedance.locallife.live.dsl.card.LiveLocalLifeCardDSLEngine;
import com.bytedance.locallife.live.goodsshelves.manager.GoodsShelfCardPreloadManager;
import com.bytedance.locallife.live.goodsshelves.manager.PagedCacheManager;
import com.bytedance.locallife.live.goodsshelves.ui.GoodsShelvesDialogFragment;
import com.bytedance.locallife.live.goodsshelves.viewmodel.LiveGoodsShelvesViewModel;
import com.bytedance.locallife.live.model.LiveLocalLifeRoomInfo;
import com.bytedance.locallife.live.model.PackComponentBackendModel;
import com.bytedance.locallife.live.msgcenter.interfaces.ReleaseScene;
import com.bytedance.locallife.live.tracker.LiveLocalLifeCardTracker;
import com.bytedance.locallife.live.viewmodel.LiveLocalLifeViewModel;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.lang.ref.WeakReference;
import java.util.LinkedHashMap;
import java.util.Map;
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
    public static String f8018O = "";
    public Map<String, Object> A;
    public Map<String, Object> B;
    public boolean C;
    public final Lazy D;
    public final Lazy E;
    public final Lazy F;
    public GoodsShelvesDialogFragment G;
    public GoodsShelvesDialogFragment H;
    public final C1300530jq4 I;

    /* renamed from: J, reason: collision with root package name */
    public final C2243891ClM f8019J;
    public C2340921GdT K;
    public volatile C2340951GdW L;
    public boolean M;
    public String N;
    public final String a;
    public boolean b;
    public MutableLiveData<C2341281Ge3> d;
    public final LiveLocalLifeCardDSLEngine f;
    public MutableLiveData<C1FAP> h;
    public boolean j;
    public boolean k;
    public boolean l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f8020m;
    public boolean n;
    public boolean q;
    public final C2340301GcT r;
    public final InterfaceC2341261Ge1 s;

    /* renamed from: t, reason: collision with root package name */
    public final Lazy f8021t;
    public final Lazy u;
    public final Lazy v;
    public final C2321211Fmm w;
    public final Lazy x;
    public InterfaceC2341091Gdk y;
    public Map<Integer, Map<String, String>> z;
    public final Map<Number, LiveGoodsShelvesViewModel> c = new LinkedHashMap();
    public final Lazy e = LazyKt__LazyJVMKt.lazy(new ALambdaS882S0100000_51(this, 207));
    public final C2339791Gbe g = new C2339791Gbe();
    public final MutableLiveData<C1510820pJF> i = new MutableLiveData<>(new C1510820pJF(2));
    public String o = "none";
    public String p = "";

    public final LiveLocalLifeRoomInfo il1() {
        return C2340481Gcl.LIZLLL(this.a);
    }

    public final void Zk1() {
        C2321321Fmx.LJII(new ALambdaS882S0100000_51(this, 206));
    }

    public final C2321051FmW cl1() {
        return (C2321051FmW) this.v.getValue();
    }

    public final MutableLiveData<C2341281Ge3> el1() {
        if (this.d == null) {
            this.d = new MutableLiveData<>();
        }
        return this.d;
    }

    public final C2341021Gdd fl1() {
        return (C2341021Gdd) this.e.getValue();
    }

    public final LiveLocalLifeCardTracker gl1() {
        return (LiveLocalLifeCardTracker) this.E.getValue();
    }

    public final GoodsShelfCardPreloadManager jl1() {
        return (GoodsShelfCardPreloadManager) this.u.getValue();
    }

    public final C2340891GdQ kl1() {
        return (C2340891GdQ) this.D.getValue();
    }

    public final boolean ll1() {
        if (dl1(1) != null) {
            return true;
        }
        return false;
    }

    public final C2341531GeS hl1() {
        if (this.l) {
            return null;
        }
        String uniqueKey = this.a;
        Intrinsics.checkNotNullParameter(uniqueKey, "uniqueKey");
        C2341531GeS c2341531GeS = C2341531GeS.LJIIIIZZ;
        if (c2341531GeS != null) {
            Intrinsics.checkNotNull(c2341531GeS);
            return c2341531GeS;
        }
        C2341531GeS c2341531GeS2 = new C2341531GeS(uniqueKey);
        C2341531GeS.LJIIIIZZ = c2341531GeS2;
        return c2341531GeS2;
    }

    public final void bl1() throws NumberFormatException {
        long j;
        ILiveRoomBackendUtils liveRoomBackendUtils;
        String roomId;
        if (!C939180aRF.LIZ()) {
            return;
        }
        try {
            roomId = il1().getRoomId();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.lo.l.vie1.liv328", "gbac2d", "java/lang/Exception", ProfileManager.VERSION);
        }
        if (roomId != null) {
            j = Long.parseLong(roomId);
        } else {
            j = 0;
        }
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        IRoomModuleService iRoomModuleService = (IRoomModuleService) ServiceManager.getService(IRoomModuleService.class);
        if (iRoomModuleService != null && (liveRoomBackendUtils = iRoomModuleService.getLiveRoomBackendUtils()) != null) {
            ILiveRoomBackendUtils.DefaultImpls.runBackend$default(liveRoomBackendUtils, j, null, PackComponentBackendModel.class, new ALambdaS46S0000100_31(j, 0), null, new ALambdaS18S0100200_51(this, jElapsedRealtime, j, 0), null, LiveLocalLifeControllerProvider.LIZ(String.valueOf(j), this.a).LJIILIIL(), null, true, false, false, 2128, null);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x00c7  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onExitRoom() {
        /*
            Method dump skipped, instructions count: 254
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.locallife.live.viewmodel.LiveLocalLifeViewModel.onExitRoom():void");
    }

    public final void al1(int i) {
        if (this.L != null) {
            return;
        }
        C2321321Fmx.LJII(new ALambdaS193S0101000_51(this, i, 4));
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
        C2341281Ge3 value;
        C965450b7c c965450b7cLJ;
        C965430b7a c965430b7aLIZ;
        Intrinsics.checkNotNullParameter(from, "from");
        MutableLiveData<C2341281Ge3> mutableLiveDataEl1 = el1();
        if (mutableLiveDataEl1 != null && (value = mutableLiveDataEl1.getValue()) != null && (c965450b7cLJ = value.LJ()) != null && (c965430b7aLIZ = c965450b7cLJ.LIZ()) != null) {
            String strLIZ = c965430b7aLIZ.LIZ();
            if (strLIZ == null) {
                strLIZ = "";
            }
            Map<String, String> mapLIZIZ = c965430b7aLIZ.LIZIZ();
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

    /* JADX WARN: Type inference failed for: r0v33, types: [X.0jq4] */
    public LiveLocalLifeViewModel(String str) {
        InterfaceC2341261Ge1 c2341361GeB;
        this.a = str;
        this.f = new LiveLocalLifeCardDSLEngine(str);
        this.r = new C2340301GcT(str);
        if (C5828028x.LIZ()) {
            c2341361GeB = new PagedCacheManager(str);
        } else {
            c2341361GeB = new C2341361GeB(str);
        }
        this.s = c2341361GeB;
        this.f8021t = LazyKt__LazyJVMKt.lazy(new ALambdaS862S0100000_31(this, 253));
        this.u = LazyKt__LazyJVMKt.lazy(new ALambdaS881S0100000_50(this, 113));
        this.v = LazyKt__LazyJVMKt.lazy(AFLambdaS348S0000000_50.get$arr$(279));
        this.w = new C2321211Fmm(new WeakReference(this));
        this.x = LazyKt__LazyJVMKt.lazy(AFLambdaS349S0000000_51.get$arr$(145));
        this.D = LazyKt__LazyJVMKt.lazy(new ALambdaS882S0100000_51(this, 209));
        this.E = LazyKt__LazyJVMKt.lazy(new ALambdaS882S0100000_51(this, 208));
        this.F = LazyKt__LazyJVMKt.lazy(AFLambdaS349S0000000_51.get$arr$(144));
        this.I = new InterfaceC2243871ClK() { // from class: X.0jq4
            @Override // X.InterfaceC2243871ClK
            public final void LIZIZ(ReleaseScene scene) {
                Intrinsics.checkNotNullParameter(scene, "scene");
            }

            @Override // X.InterfaceC2243871ClK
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
                        if (C2340471Gck.LIZJ(entry.getValue())) {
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

            @Override // X.InterfaceC2243871ClK
            public final void LIZJ(C2243891ClM subscriber, String str2) {
                Intrinsics.checkNotNullParameter(subscriber, "subscriber");
            }

            @Override // X.InterfaceC2243871ClK
            public final void LIZLLL(C2243891ClM subscriber, String str2) {
                Intrinsics.checkNotNullParameter(subscriber, "subscriber");
            }

            @Override // X.InterfaceC2243871ClK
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
        this.f8019J = new C2243891ClM("event_live_maybe_exit_to_preview", null, new C0JY8() { // from class: X.1Gbp
            /* JADX WARN: Removed duplicated region for block: B:11:0x001b A[PHI: r4
              0x001b: PHI (r4v2 java.lang.Object) = (r4v0 java.lang.Object), (r4v3 java.lang.Object) binds: [B:10:0x0019, B:8:0x0016] A[DONT_GENERATE, DONT_INLINE]] */
            @Override // X.C0JY8
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void LIZ(java.lang.String r8, java.util.Map<java.lang.String, ? extends java.lang.Object> r9, java.util.Map<java.lang.String, ? extends java.lang.Object> r10) {
                /*
                    r7 = this;
                    java.lang.String r0 = "eventName"
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
                    com.bytedance.locallife.live.viewmodel.LiveLocalLifeViewModel r0 = r7.LIZ
                    boolean r0 = r0.l
                    if (r0 == 0) goto Lc
                    return
                Lc:
                    java.lang.String r5 = ""
                    if (r9 == 0) goto L18
                    java.lang.String r0 = "source"
                    java.lang.Object r4 = r9.get(r0)
                    if (r4 != 0) goto L1b
                L18:
                    r4 = r5
                    if (r9 == 0) goto L24
                L1b:
                    java.lang.String r0 = "special_params"
                    java.lang.Object r0 = r9.get(r0)
                    if (r0 == 0) goto L24
                    r5 = r0
                L24:
                    X.0zlJ r2 = com.bytedance.locallife.live.util.LiveLifeSaaSUtil.LJ()
                    java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
                    java.lang.String r0 = "maybe exit to preview "
                    r1.append(r0)
                    r1.append(r4)
                    r6 = 32
                    r1.append(r6)
                    r1.append(r5)
                    java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
                    java.lang.String r3 = "LiveLocalLifeViewModel"
                    r2.i(r3, r0)
                    com.bytedance.locallife.live.viewmodel.LiveLocalLifeViewModel r0 = r7.LIZ
                    java.lang.String r0 = r0.o
                    boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r4, r0)
                    if (r0 == 0) goto La0
                    com.bytedance.locallife.live.viewmodel.LiveLocalLifeViewModel r0 = r7.LIZ
                    java.lang.String r0 = r0.p
                    boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r5, r0)
                    if (r0 == 0) goto La0
                    com.bytedance.locallife.live.viewmodel.LiveLocalLifeViewModel r0 = r7.LIZ
                    boolean r0 = r0.f8020m
                    if (r0 != 0) goto L87
                    X.0zlJ r2 = com.bytedance.locallife.live.util.LiveLifeSaaSUtil.LJ()
                    java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
                    java.lang.String r0 = "fail exiting to preview due to not resumed "
                    r1.append(r0)
                    r1.append(r4)
                    r1.append(r6)
                    r1.append(r5)
                    java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
                    r2.i(r3, r0)
                    com.bytedance.locallife.live.viewmodel.LiveLocalLifeViewModel r1 = r7.LIZ
                    java.lang.String r0 = "open_schema"
                    r1.o = r0
                    java.lang.String r0 = "checkWhenOnResume"
                    r1.p = r0
                    return
                L87:
                    java.lang.Class<com.bytedance.android.livesdkapi.service.ILiveService> r0 = com.bytedance.android.livesdkapi.service.ILiveService.class
                    com.bytedance.android.live.base.IService r0 = com.bytedance.android.live.utility.ServiceManager.LJIIJ(r0)
                    com.bytedance.android.livesdkapi.service.IMiddlewareLiveService r0 = (com.bytedance.android.livesdkapi.service.IMiddlewareLiveService) r0
                    com.bytedance.android.livesdkapi.service.ICurrentInteractionUiAction r1 = r0.getCurrentInteractionUiAction()
                    com.bytedance.locallife.live.viewmodel.LiveLocalLifeViewModel r0 = r7.LIZ
                    com.bytedance.locallife.live.model.LiveLocalLifeRoomInfo r0 = r0.il1()
                    java.lang.String r0 = r0.getRoomId()
                    r1.excActionBySetting(r0)
                La0:
                    return
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C2339901Gbp.LIZ(java.lang.String, java.util.Map, java.util.Map):void");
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
            FragmentActivity fragmentActivityLIZ = C2339871Gbm.LIZ(this.a);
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
    /* JADX WARN: Removed duplicated region for block: B:30:0x0061  */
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
    public final void ol1(java.lang.String r15, java.lang.Long r16, X.C2341301Ge5 r17) {
        /*
            Method dump skipped, instructions count: 779
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.locallife.live.viewmodel.LiveLocalLifeViewModel.ol1(java.lang.String, java.lang.Long, X.1Ge5):void");
    }

    public final void Yk1(String str, long j, String str2, InterfaceC2340831GdK interfaceC2340831GdK) {
        C2321321Fmx.LJII(new ALambdaS4S2200100_51(this, str, j, str2, interfaceC2340831GdK, 0));
    }
}
