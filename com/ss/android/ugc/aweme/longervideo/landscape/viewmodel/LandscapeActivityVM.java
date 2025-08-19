package com.ss.android.ugc.aweme.longervideo.landscape.viewmodel;

import X.AnonymousClass0944;
import X.C08E8;
import X.C092M;
import X.C09B0;
import X.C09CE;
import X.C09JW;
import X.C0IP2;
import X.C16EO;
import X.C1972707hK;
import X.C2311308uq;
import X.C2312108uy;
import X.C2315108vS;
import X.C2328108xY;
import X.C23688099v;
import X.C23689099w;
import X.C2372909Bk;
import X.C2373009Bl;
import X.C2376509Cu;
import X.C442020HEv;
import X.C872460Y4j;
import X.InterfaceC1684230tow;
import X.InterfaceC2373109Bm;
import X.InterfaceC2373609Br;
import android.app.Activity;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.view.KeyEvent;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelProviders;
import androidx.lifecycle.ViewModelStoreOwner;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.desc.utils.FeedDescExternalKt;
import com.ss.android.ugc.aweme.feed.helper.SafetyControlManager;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.MixStatisStruct;
import com.ss.android.ugc.aweme.feed.model.MixStruct;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.ui.QUIManager;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QArchLiveData;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QViewModel;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QViewModelKt;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QViewModelOwner;
import com.ss.android.ugc.aweme.kiwi.viewpager.AsyncQListDataSource;
import com.ss.android.ugc.aweme.kiwi.viewpager.QDataChangeType;
import com.ss.android.ugc.aweme.kiwi.viewpager.QListDataSource;
import com.ss.android.ugc.aweme.kiwi.viewpager.internal.QViewPager2Adapter;
import com.ss.android.ugc.aweme.longervideo.LandscapeClickPaymentReturnFeedData;
import com.ss.android.ugc.aweme.longervideo.landscape.common.ConstantsKt;
import com.ss.android.ugc.aweme.longervideo.landscape.common.PlaybackMode;
import com.ss.android.ugc.aweme.longervideo.landscape.home.activity.LandscapeFeedActivity;
import com.ss.android.ugc.aweme.longervideo.landscape.model.LandscapeFeedItem;
import com.ss.android.ugc.aweme.longervideo.model.LandscapeEnterParams;
import com.ss.android.ugc.aweme.longervideo.service.ILandscapeDataSource;
import com.ss.android.ugc.aweme.longervideo.service.LandscapeListData;
import com.ss.android.ugc.aweme.mix.service.IMixDataService;
import com.ss.android.ugc.aweme.mix.service.MixDataService;
import com.ss.android.ugc.aweme.profile.service.IPersonalDataService;
import com.ss.android.ugc.aweme.service.PersonalDataService;
import com.ss.android.ugc.aweme.video.simplayer.ISimPlayer;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS300S0000000_4;
import kotlin.jvm.internal.ALambdaS178S1100000_1;
import kotlin.jvm.internal.ALambdaS529S0200000_4;
import kotlin.jvm.internal.ALambdaS835S0100000_4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.TypeIntrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.GlobalScope;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableSharedFlow;
import kotlinx.coroutines.flow.SharedFlow;
import kotlinx.coroutines.flow.SharedFlowKt;

/* loaded from: classes45.dex */
public final class LandscapeActivityVM extends QViewModel {
    public static final /* synthetic */ int Y4 = 0;
    public LandscapeFeedItem A;
    public int A4;
    public final MutableLiveData<String> B;
    public final C09B0<Pair<Aweme, Aweme>> B4;
    public final MutableLiveData<Boolean> C;
    public String C1;
    public String C2;
    public boolean C3;
    public final Set<String> C4;
    public final MutableLiveData<AnonymousClass0944> D;
    public final Lazy D4;
    public final MutableLiveData<C2311308uq> E;
    public int E4;
    public final MutableLiveData<C2311308uq> F;
    public int F4;
    public final QLiveData<C092M> G;
    public volatile HashMap<String, String> G2;
    public int G3;
    public final Lazy G4;
    public String H;
    public final MutableLiveData<Boolean> H0;
    public String H1;
    public final Lazy H2;
    public boolean H3;
    public final Lazy H4;
    public String I;
    public final Lazy I4;

    /* renamed from: J, reason: collision with root package name */
    public HashMap<String, String> f11114J;
    public final Lazy J4;
    public LandscapeClickPaymentReturnFeedData K;
    public final Lazy K4;
    public String L;
    public final C09B0<Boolean> L0;
    public boolean L1;
    public final Lazy L4;
    public boolean M;
    public final Lazy M4;
    public final QArchLiveData<PlaybackMode> N;
    public final Lazy N4;

    /* renamed from: O, reason: collision with root package name */
    public final MutableLiveData<Boolean> f11115O;
    public final Lazy O4;
    public final MutableLiveData<Boolean> P;
    public final C09B0<Integer> P0;
    public final HashMap<String, String> P1;
    public boolean P2;
    public String P3;
    public final Lazy P4;
    public final MutableLiveData<String> Q;
    public final MutableLiveData<LandscapeFeedItem> Q4;
    public final MutableLiveData<Unit> R;
    public String R4;
    public final MutableLiveData<Boolean> S;
    public final MutableLiveData<Boolean> S4;
    public final MutableLiveData<Boolean> T;
    public String T1;
    public boolean T2;
    public C0IP2 T4;
    public final MutableLiveData<String> U;
    public float U4;
    public final MutableLiveData<Boolean> V;
    public final C09B0<Integer> V0;
    public int V1;
    public String V2;
    public String V3;
    public float V4;
    public final MutableLiveData<Boolean> W;
    public boolean W4;

    /* renamed from: X, reason: collision with root package name */
    public final MutableLiveData<String> f11116X;
    public final Lazy X4;

    /* renamed from: Y, reason: collision with root package name */
    public final MutableLiveData<String> f11117Y;
    public final MutableLiveData<C442020HEv> Z;
    public LandscapeEnterParams a;
    public final C09B0<Float> b1;
    public boolean b2;
    public String b4;
    public boolean d;
    public int e;
    public int f;
    public String g1;
    public int g2;
    public ILandscapeDataSource j;
    public InterfaceC2373109Bm k;
    public String k4;
    public LandscapeFeedItem l;
    public String l4;
    public final QArchLiveData<String> m4;
    public final MutableLiveData<Boolean> n4;
    public String o3;
    public final MutableLiveData<Boolean> o4;
    public String p1;
    public boolean p2;
    public final MutableLiveData<KeyEvent> p4;
    public final MutableLiveData<Boolean> q4;
    public final MutableLiveData<Boolean> r4;
    public final MutableSharedFlow<Boolean> s4;

    /* renamed from: t, reason: collision with root package name */
    public final MutableLiveData<LandscapeFeedItem> f11119t;
    public final MutableLiveData<Boolean> t4;
    public final MutableLiveData u;
    public String u1;
    public String u2;
    public Boolean u4;
    public LandscapeFeedItem v;
    public int v1;
    public String v2;
    public final MutableLiveData<Boolean> v4;
    public final MutableSharedFlow<Boolean> w;
    public final HashMap<String, Float> w4;
    public final SharedFlow<Boolean> x;
    public String x1;
    public String x2;
    public final LandscapeActivityVM$personalDataCache$1 x4;
    public String y;
    public String y1;
    public String y2;
    public int y4;
    public Fragment z;
    public int z4;
    public String b = "";
    public String c = "0";
    public int g = -1;
    public boolean h = true;
    public final C2376509Cu i = new C2376509Cu();

    /* renamed from: m, reason: collision with root package name */
    public final Lazy f11118m = LazyKt__LazyJVMKt.lazy(new ALambdaS835S0100000_4(this, 454));
    public final C2373009Bl n = new C2373009Bl();
    public final Lazy o = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(702));
    public final MutableLiveData<Pair<Integer, Boolean>> p = new MutableLiveData<>();
    public final MutableLiveData<List<LandscapeFeedItem>> q = new MutableLiveData<>();
    public final MutableLiveData<List<LandscapeFeedItem>> r = new MutableLiveData<>();
    public final MutableLiveData<Boolean> s = new MutableLiveData<>();

    public final boolean Hl1() {
        int i = this.z4;
        if (i < 0 || i > fl1() - 1) {
            return true;
        }
        return false;
    }

    public final void Il1() {
        LandscapeFeedItem landscapeFeedItem = this.A;
        if (landscapeFeedItem != null) {
            Kl1(jl1().LJIILLIIL(landscapeFeedItem));
        }
    }

    public final ISimPlayer LLIIJLIL() {
        Object value = this.D4.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (ISimPlayer) value;
    }

    public final int fl1() {
        return jl1().LJIJ();
    }

    public final boolean hasNext() {
        if (this.z4 < fl1() - 1) {
            return true;
        }
        return false;
    }

    public final C2372909Bk jl1() {
        return (C2372909Bk) this.f11118m.getValue();
    }

    public final List<LandscapeFeedItem> ml1() {
        return jl1().getList();
    }

    public final boolean tl1() {
        return ((Boolean) this.H4.getValue()).booleanValue();
    }

    public final boolean yl1() {
        return ((Boolean) this.I4.getValue()).booleanValue();
    }

    public final boolean zl1() {
        return ((Boolean) this.L4.getValue()).booleanValue();
    }

    public final boolean Bl1() {
        Integer value = this.P0.getValue();
        if (value == null || value.intValue() <= 0) {
            return false;
        }
        return true;
    }

    public final Aweme getCurrentAweme() {
        LandscapeFeedItem landscapeFeedItemLl1;
        if (Hl1() || fl1() < 1 || (landscapeFeedItemLl1 = ll1(this.z4)) == null) {
            return null;
        }
        return landscapeFeedItemLl1.getAweme();
    }

    public final InterfaceC1684230tow gl1() {
        QUIManager qUIManager;
        C2312108uy c2312108uyHl1 = hl1();
        if (c2312108uyHl1 != null && (qUIManager = c2312108uyHl1.a) != null) {
            return C872460Y4j.LIZIZ(qUIManager);
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.viewmodel.QViewModel, androidx.lifecycle.ViewModel
    public final void onCleared() {
        this.x4.clear();
        ((HashSet) this.C4).clear();
        InterfaceC2373609Br<Integer, QModel> interfaceC2373609Br = jl1().LIZLLL;
        if (interfaceC2373609Br != null) {
            interfaceC2373609Br.release();
        }
        super.onCleared();
    }

    public final boolean xl1() {
        if (((Boolean) this.J4.getValue()).booleanValue() && this.C3) {
            return true;
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean OK() {
        C2312108uy c2312108uy;
        if (Bl1()) {
            return true;
        }
        Fragment fragment = this.z;
        if (fragment != 0) {
            try {
                c2312108uy = (C2312108uy) ViewModelProviders.of(fragment, ((QViewModelOwner) fragment).getFactory()).get(C2312108uy.class);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.lon.lan.vie1.lan10", "isany1disho5", "java/lang/Throwable", ProfileManager.VERSION);
            }
        } else {
            c2312108uy = null;
        }
        if (c2312108uy != null && c2312108uy.Yk1()) {
            return true;
        }
        return false;
    }

    public final HashMap<String, String> Zk1() {
        String str;
        int i;
        HashMap<String, String> map = new HashMap<>();
        if (this.d) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        map.put("is_fitscreen", str);
        if (this.E4 == 0) {
            i = this.e;
        } else {
            i = 0;
        }
        map.put("is_one_finger", String.valueOf(i));
        map.put("screen_mode_status", C09CE.LJFF(this.f));
        return map;
    }

    public final C2312108uy hl1() {
        ViewModelStoreOwner viewModelStoreOwner = this.z;
        if (viewModelStoreOwner != null) {
            try {
                return (C2312108uy) new ViewModelProvider(viewModelStoreOwner, ((QViewModelOwner) viewModelStoreOwner).getFactory()).get(C2312108uy.class);
            } catch (IllegalStateException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.lon.lan.vie1.lan10", "gcufrvm", "java/lang/IllegalStateException", ProfileManager.VERSION);
            }
        }
        return null;
    }

    public final String nl1() {
        Aweme aweme;
        String aid;
        if (Hl1() || !hasNext() || (aweme = ll1(this.z4 + 1).getAweme()) == null || (aid = aweme.getAid()) == null) {
            return "illegal";
        }
        return aid;
    }

    public final boolean Al1() {
        Integer value = this.P0.getValue();
        if (value == null || value.intValue() != 2) {
            Integer value2 = this.P0.getValue();
            if (value2 == null || value2.intValue() != 3) {
                Integer value3 = this.P0.getValue();
                if (value3 == null || value3.intValue() != 5) {
                    Integer value4 = this.P0.getValue();
                    if (value4 != null && value4.intValue() == 8) {
                        return true;
                    }
                    return false;
                }
                return true;
            }
            return true;
        }
        return true;
    }

    public final void loadMore() {
        Boolean boolValueOf;
        InterfaceC2373609Br<Integer, QModel> interfaceC2373609Br;
        if (Al1()) {
            this.f11115O.setValue(Boolean.TRUE);
            return;
        }
        C2372909Bk c2372909BkJl1 = jl1();
        c2372909BkJl1.getClass();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("DataCenter: doLoadMore!  loading(");
        sb.append(c2372909BkJl1.LJFF);
        sb.append(") dataSource?.hasMore(");
        QListDataSource qListDataSource = c2372909BkJl1.LIZJ;
        if (qListDataSource != null) {
            boolValueOf = Boolean.valueOf(qListDataSource.hasMore());
        } else {
            boolValueOf = null;
        }
        sb.append(boolValueOf);
        sb.append(')');
        StringBuilderCache.release(sb);
        QListDataSource qListDataSource2 = c2372909BkJl1.LIZJ;
        if ((qListDataSource2 != null && !qListDataSource2.hasMore()) || c2372909BkJl1.LJFF || (interfaceC2373609Br = c2372909BkJl1.LIZLLL) == null) {
            return;
        }
        c2372909BkJl1.LJFF = true;
        interfaceC2373609Br.LJFF();
    }

    public LandscapeActivityVM() {
        MutableLiveData<LandscapeFeedItem> mutableLiveData = new MutableLiveData<>();
        this.f11119t = mutableLiveData;
        this.u = mutableLiveData;
        MutableSharedFlow<Boolean> mutableSharedFlowMutableSharedFlow$default = SharedFlowKt.MutableSharedFlow$default(0, 0, null, 7, null);
        this.w = mutableSharedFlowMutableSharedFlow$default;
        this.x = FlowKt.asSharedFlow(mutableSharedFlowMutableSharedFlow$default);
        this.B = new MutableLiveData<>();
        this.C = new MutableLiveData<>();
        this.D = new MutableLiveData<>();
        this.E = new MutableLiveData<>();
        this.F = new MutableLiveData<>();
        this.G = new QLiveData<>();
        this.H = "";
        this.I = "";
        this.L = "";
        this.N = new QArchLiveData<>();
        this.f11115O = new MutableLiveData<>();
        this.P = new MutableLiveData<>();
        this.Q = new MutableLiveData<>();
        this.R = new MutableLiveData<>();
        this.S = new MutableLiveData<>();
        this.T = new MutableLiveData<>();
        this.U = new MutableLiveData<>();
        new MutableLiveData();
        this.V = new MutableLiveData<>();
        this.W = new MutableLiveData<>();
        new MutableLiveData();
        this.f11116X = new MutableLiveData<>();
        this.f11117Y = new MutableLiveData<>();
        this.Z = new MutableLiveData<>();
        new MutableLiveData();
        this.H0 = new MutableLiveData<>(Boolean.FALSE);
        this.L0 = new C09B0<>();
        C09B0<Integer> c09b0 = new C09B0<>();
        this.P0 = c09b0;
        this.V0 = c09b0;
        this.b1 = new C09B0<>();
        this.g1 = "";
        this.p1 = "";
        this.u1 = "";
        this.x1 = "";
        this.y1 = "";
        this.C1 = "";
        this.H1 = "";
        this.P1 = new HashMap<>();
        this.T1 = "";
        this.g2 = -1;
        this.y2 = "";
        this.C2 = "";
        this.H2 = FeedDescExternalKt.LIZLLL(AFLambdaS300S0000000_4.get$arr$(700));
        this.V2 = "";
        this.o3 = "";
        this.G3 = 1;
        this.m4 = new QArchLiveData<>("");
        this.n4 = new MutableLiveData<>();
        this.o4 = new MutableLiveData<>();
        this.p4 = new MutableLiveData<>();
        this.q4 = new MutableLiveData<>();
        this.r4 = new MutableLiveData<>();
        this.s4 = SharedFlowKt.MutableSharedFlow$default(0, 1, null, 4, null);
        this.t4 = new MutableLiveData<>();
        this.v4 = new MutableLiveData<>();
        this.w4 = new HashMap<>();
        this.x4 = new LandscapeActivityVM$personalDataCache$1();
        this.z4 = -1;
        this.A4 = -1;
        this.B4 = new C09B0<>();
        this.C4 = new HashSet();
        this.D4 = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(703));
        this.E4 = 2;
        this.F4 = -1;
        this.G4 = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(701));
        this.H4 = LazyKt__LazyJVMKt.lazy(new ALambdaS835S0100000_4(this, 455));
        this.I4 = LazyKt__LazyJVMKt.lazy(new ALambdaS835S0100000_4(this, 461));
        this.J4 = LazyKt__LazyJVMKt.lazy(new ALambdaS835S0100000_4(this, 458));
        this.K4 = LazyKt__LazyJVMKt.lazy(new ALambdaS835S0100000_4(this, 460));
        this.L4 = LazyKt__LazyJVMKt.lazy(new ALambdaS835S0100000_4(this, 462));
        this.M4 = LazyKt__LazyJVMKt.lazy(new ALambdaS835S0100000_4(this, 456));
        this.N4 = LazyKt__LazyJVMKt.lazy(new ALambdaS835S0100000_4(this, 463));
        this.O4 = LazyKt__LazyJVMKt.lazy(new ALambdaS835S0100000_4(this, 459));
        this.P4 = LazyKt__LazyJVMKt.lazy(new ALambdaS835S0100000_4(this, 457));
        this.Q4 = new MutableLiveData<>();
        this.S4 = new MutableLiveData<>();
        this.U4 = -1.0f;
        this.V4 = -1.0f;
        this.X4 = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(704));
    }

    public final void Gl1(boolean z) {
        this.T.postValue(Boolean.valueOf(!z));
    }

    public final LandscapeFeedItem kl1(String aId) {
        Intrinsics.checkNotNullParameter(aId, "aId");
        return jl1().LJJIII(aId);
    }

    public final LandscapeFeedItem ll1(int i) {
        LandscapeFeedItem landscapeFeedItemLJIILIIL = jl1().LJIILIIL(i);
        Intrinsics.checkNotNull(landscapeFeedItemLJIILIIL);
        return landscapeFeedItemLJIILIIL;
    }

    public final boolean vl1(String id) {
        Intrinsics.checkNotNullParameter(id, "id");
        return ((HashSet) this.C4).contains(id);
    }

    public final boolean Dl1(LandscapeFeedItem landscapeFeedItem) {
        if (!this.C3 || !xl1() || cl1(landscapeFeedItem)) {
            return false;
        }
        pl1(landscapeFeedItem, new ALambdaS529S0200000_4(this, landscapeFeedItem, 80));
        return true;
    }

    public final boolean El1(LandscapeFeedItem landscapeFeedItem) {
        if (!this.C3 || !yl1() || cl1(landscapeFeedItem)) {
            return false;
        }
        pl1(landscapeFeedItem, new ALambdaS529S0200000_4(this, landscapeFeedItem, 81));
        return true;
    }

    public final void Ll1(String value) {
        String aid;
        Intrinsics.checkNotNullParameter(value, "value");
        HashMap<String, String> map = this.P1;
        Aweme currentAweme = getCurrentAweme();
        if (currentAweme == null || (aid = currentAweme.getAid()) == null) {
            aid = "";
        }
        map.put(aid, value);
    }

    public final void Nl1(boolean z) {
        BuildersKt__Builders_commonKt.launch$default(QViewModelKt.getViewModelScope(this), null, null, new LandscapeActivityVM$setUserPanelError$1(this, z, null), 3, null);
    }

    public final void Ol1(int i) {
        if (i <= 0) {
            return;
        }
        Integer value = this.P0.getValue();
        if (value == null || value.intValue() <= 0) {
            this.P0.setValue(Integer.valueOf(i));
        }
    }

    public final void Pl1(PlaybackMode mode) {
        Intrinsics.checkNotNullParameter(mode, "mode");
        this.N.setValue(mode);
        ConstantsKt.LIZ().storeInt("landscape_playback_mode", mode.getIndex());
    }

    public final boolean cl1(LandscapeFeedItem landscapeFeedItem) {
        LandscapeFeedItem landscapeFeedItem2 = this.A;
        if (landscapeFeedItem2 == null || !landscapeFeedItem2.getNeedDelete()) {
            return false;
        }
        landscapeFeedItem.setNeedDelete(true);
        this.l = landscapeFeedItem;
        return true;
    }

    public final float ol1(String aid) {
        Intrinsics.checkNotNullParameter(aid, "aid");
        if (!this.w4.containsKey(aid)) {
            return 0.0f;
        }
        Float f = this.w4.get(aid);
        Intrinsics.checkNotNull(f);
        return f.floatValue();
    }

    public final void ql1(int i) {
        Integer value;
        if (i <= 0 && (value = this.P0.getValue()) != null && value.intValue() > 0) {
            this.P0.setValue(Integer.valueOf(i));
        }
    }

    public final boolean Fl1(LandscapeFeedItem landscapeFeedItem) {
        if (landscapeFeedItem == null) {
            landscapeFeedItem = this.A;
        }
        if (C2315108vS.LJII(landscapeFeedItem)) {
            if (this.N.getValue() == PlaybackMode.COMPLETE_PAUSE) {
                return true;
            }
            return false;
        }
        if (this.G3 == PlaybackMode.COMPLETE_PAUSE.getIndex()) {
            return true;
        }
        return false;
    }

    public final void Jl1(LandscapeFeedItem item) {
        Intrinsics.checkNotNullParameter(item, "item");
        if (!jl1().LJII) {
            return;
        }
        this.Q4.setValue(item);
        int iLJIILLIIL = jl1().LJIILLIIL(item);
        this.v = this.A;
        this.A = item;
        Kl1(iLJIILLIIL);
    }

    public final void Ql1(LandscapeFeedItem item) {
        Intrinsics.checkNotNullParameter(item, "item");
        if (!Hl1() && !Dl1(item) && !El1(item)) {
            if (this.C3 && ((Boolean) this.M4.getValue()).booleanValue() && !cl1(item)) {
                pl1(item, null);
            } else {
                bl1(item);
            }
        }
    }

    public final void Yk1(LandscapeFeedItem item) {
        final Ref.IntRef intRef = new Ref.IntRef();
        int i = this.z4 + 1;
        intRef.element = i;
        if (i > fl1()) {
            intRef.element = fl1();
        }
        if (intRef.element < 0) {
            intRef.element = 0;
        }
        C2372909Bk c2372909BkJl1 = jl1();
        int i2 = intRef.element;
        Runnable runnable = new Runnable() { // from class: X.09Bq
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.Cl1(intRef.element, null);
            }
        };
        c2372909BkJl1.getClass();
        Intrinsics.checkNotNullParameter(item, "item");
        List<LandscapeFeedItem> listLJIIL = c2372909BkJl1.LJIIL();
        listLJIIL.add(i2, item);
        c2372909BkJl1.LJJIFFI(listLJIIL, QDataChangeType.ADD, runnable);
    }

    public final boolean al1(LandscapeFeedItem landscapeFeedItem) {
        if (landscapeFeedItem == null) {
            landscapeFeedItem = this.A;
        }
        if (C2315108vS.LJII(landscapeFeedItem)) {
            if (this.N.getValue() == PlaybackMode.AUTO_NEXT) {
                return true;
            }
            return false;
        }
        if (this.G3 == PlaybackMode.AUTO_NEXT.getIndex()) {
            return true;
        }
        return false;
    }

    public final void dl1(LandscapeFeedItem item) {
        MixStruct mixInfo;
        long j;
        Intrinsics.checkNotNullParameter(item, "item");
        Aweme aweme = item.getAweme();
        if (aweme != null && (mixInfo = aweme.getMixInfo()) != null) {
            IMixDataService iMixDataServiceLIZJ = MixDataService.LIZJ();
            String mixId = aweme.getMixId();
            Intrinsics.checkNotNullExpressionValue(mixId, "getMixId(...)");
            MixStatisStruct mixStatisStruct = mixInfo.statis;
            if (mixStatisStruct != null) {
                j = mixStatisStruct.currentEpisode;
            } else {
                j = 1;
            }
            jl1().LJJ(iMixDataServiceLIZJ.LIZ(mixId, mixInfo, j, CollectionsKt__CollectionsJVMKt.listOf(aweme), null));
            this.v = this.A;
            this.A = item;
        }
    }

    public final void el1(LandscapeFeedItem item) {
        IPersonalDataService iPersonalDataServiceLIZIZ;
        Intrinsics.checkNotNullParameter(item, "item");
        Aweme aweme = item.getAweme();
        if (aweme == null) {
            return;
        }
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IPersonalDataService.class, false);
        if (serviceFromMap != null) {
            iPersonalDataServiceLIZIZ = (IPersonalDataService) serviceFromMap;
        } else {
            iPersonalDataServiceLIZIZ = PersonalDataService.LIZIZ();
        }
        jl1().LJJ(iPersonalDataServiceLIZIZ.LIZ(aweme, "output", CollectionsKt__CollectionsJVMKt.listOf(aweme), this.g1, true, true));
        this.v = this.A;
        this.A = item;
    }

    public final String il1(String str) {
        String str2 = this.R4;
        if (str2 != null && str2.length() != 0) {
            if (Intrinsics.areEqual(this.R4, str)) {
                return this.T1;
            }
            HashMap<String, String> map = this.P1;
            if (str == null) {
                str = "";
            }
            String str3 = map.get(str);
            if (str3 != null) {
                return str3;
            }
            return "";
        }
        this.R4 = str;
        return this.T1;
    }

    public final boolean ul1(String str) {
        String aid;
        if (str == null || Hl1() || fl1() < 1) {
            return false;
        }
        Aweme aweme = ll1(0).getAweme();
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        return Intrinsics.areEqual(aid, str);
    }

    public final boolean wl1(String str) {
        String aid;
        if (str == null || Hl1() || fl1() < 1) {
            return false;
        }
        Aweme aweme = ll1(fl1() - 1).getAweme();
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        return Intrinsics.areEqual(aid, str);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void Ml1(int i) {
        String str;
        String aid;
        if (this.A4 == i) {
            return;
        }
        C2372909Bk c2372909BkJl1 = jl1();
        if (i >= 0) {
            if (i <= c2372909BkJl1.LJIJ() - 1) {
                MutableLiveData<String> mutableLiveData = this.Q;
                String str2 = null;
                try {
                    Aweme aweme = ll1(i).getAweme();
                    if (aweme != null) {
                        aid = aweme.getAid();
                    } else {
                        aid = null;
                    }
                    Result.m1866constructorimpl(aid);
                    str = aid;
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.lon.lan.vie1.lan10", "setarpos", "java/lang/Throwable", ProfileManager.VERSION);
                    Object objCreateFailure = ResultKt.createFailure(th);
                    Result.m1866constructorimpl(objCreateFailure);
                    str = objCreateFailure;
                }
                if (!Result.m1872isFailureimpl(str)) {
                    str2 = str;
                }
                mutableLiveData.setValue(str2);
                this.A4 = i;
                return;
            }
        } else {
            c2372909BkJl1.getClass();
        }
        this.A4 = i;
    }

    public final boolean sl1(LandscapeFeedItem landscapeFeedItem) {
        String desc;
        Aweme aweme;
        if (Hl1()) {
            return false;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("isCurrentItem: item(");
        String desc2 = null;
        if (landscapeFeedItem != null && (aweme = landscapeFeedItem.getAweme()) != null) {
            desc = aweme.getDesc();
        } else {
            desc = null;
        }
        sb.append(desc);
        sb.append(") current(");
        Aweme aweme2 = ll1(this.z4).getAweme();
        if (aweme2 != null) {
            desc2 = aweme2.getDesc();
        }
        sb.append(desc2);
        sb.append(')');
        StringBuilderCache.release(sb);
        return Intrinsics.areEqual(ll1(this.z4), landscapeFeedItem);
    }

    public final void bl1(final LandscapeFeedItem item) {
        String aid;
        String aid2;
        Aweme aweme;
        this.s.setValue(Boolean.TRUE);
        C2372909Bk c2372909BkJl1 = jl1();
        int i = this.z4;
        Runnable runnable = new Runnable() { // from class: X.0900
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.Jl1(item);
                this.a.s.setValue(Boolean.FALSE);
            }
        };
        c2372909BkJl1.getClass();
        Intrinsics.checkNotNullParameter(item, "item");
        if (i >= 0 && i < c2372909BkJl1.getList().size()) {
            LinkedHashSet<String> linkedHashSet = c2372909BkJl1.LJIIIIZZ;
            LandscapeFeedItem landscapeFeedItemLJIILIIL = c2372909BkJl1.LJIILIIL(i);
            QViewPager2Adapter qViewPager2Adapter = null;
            if (landscapeFeedItemLJIILIIL != null && (aweme = landscapeFeedItemLJIILIIL.getAweme()) != null) {
                aid = aweme.getAid();
            } else {
                aid = null;
            }
            TypeIntrinsics.asMutableCollection(linkedHashSet).remove(aid);
            LinkedHashSet<String> linkedHashSet2 = c2372909BkJl1.LJIIIIZZ;
            Aweme aweme2 = item.getAweme();
            if (aweme2 == null || (aid2 = aweme2.getAid()) == null) {
                aid2 = "";
            }
            linkedHashSet2.add(aid2);
            c2372909BkJl1.LJIIIZ = c2372909BkJl1.LJIILIIL(i);
            List<LandscapeFeedItem> listLJIIL = c2372909BkJl1.LJIIL();
            listLJIIL.set(i, item);
            List<? extends QModel> listLJIIJJI = c2372909BkJl1.LJIIJJI(QDataChangeType.UPDATE, listLJIIL, c2372909BkJl1.LJIIL());
            int iIndexOf = listLJIIJJI.indexOf(item);
            if (iIndexOf >= 0) {
                QViewPager2Adapter qViewPager2Adapter2 = c2372909BkJl1.LIZ;
                if (qViewPager2Adapter2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("adapter");
                    qViewPager2Adapter2 = null;
                }
                qViewPager2Adapter2.getClass();
                C09JW<QModel> c09jw = qViewPager2Adapter2.a;
                c09jw.LJ.set(iIndexOf, item);
                c09jw.LIZ.onChanged(iIndexOf, 1, null);
                QViewPager2Adapter qViewPager2Adapter3 = c2372909BkJl1.LIZ;
                if (qViewPager2Adapter3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("adapter");
                } else {
                    qViewPager2Adapter = qViewPager2Adapter3;
                }
                qViewPager2Adapter.submitList(listLJIIJJI, runnable);
            }
        }
        this.f11119t.setValue(item);
    }

    public final void rl1(LandscapeFeedActivity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intent intent = activity.getIntent();
        ILandscapeDataSource iLandscapeDataSource = (ILandscapeDataSource) LazyKt__LazyJVMKt.lazy(new ALambdaS178S1100000_1((Activity) activity, "landscape_data_source", 32)).getValue();
        if (iLandscapeDataSource != null) {
            AsyncQListDataSource asyncQListDataSource = iLandscapeDataSource.getAsyncQListDataSource();
            if (asyncQListDataSource != null) {
                asyncQListDataSource.LJI(activity);
            }
        } else {
            iLandscapeDataSource = null;
        }
        this.j = iLandscapeDataSource;
        this.k = (InterfaceC2373109Bm) LazyKt__LazyJVMKt.lazy(new ALambdaS178S1100000_1((Activity) activity, "landscape_data_listener", 33)).getValue();
        String stringExtra = intent.getStringExtra("from_page");
        String str = "";
        if (stringExtra == null) {
            stringExtra = "";
        }
        this.p1 = stringExtra;
        String stringExtra2 = intent.getStringExtra("url_query");
        if (stringExtra2 == null) {
            stringExtra2 = "";
        }
        this.x1 = stringExtra2;
        String stringExtra3 = intent.getStringExtra("enter_from");
        if (stringExtra3 == null) {
            stringExtra3 = this.p1;
        }
        this.g1 = stringExtra3;
        String stringExtra4 = intent.getStringExtra("landscape_source_page");
        if (stringExtra4 == null) {
            stringExtra4 = this.p1;
        }
        this.y1 = stringExtra4;
        this.V1 = intent.getIntExtra("landscape_follow_from", 0);
        this.b2 = intent.getBooleanExtra("is_from_lvp_feed", false);
        this.g2 = intent.getIntExtra("landscape_follow_from_previous_page", -1);
        String stringExtra5 = intent.getStringExtra("source_id");
        if (stringExtra5 == null) {
            stringExtra5 = "";
        }
        this.o3 = stringExtra5;
        this.V2 = intent.getStringExtra("mix_id");
        this.p2 = intent.getBooleanExtra("from_channel_mix", false);
        this.H3 = intent.getBooleanExtra("landscape_enable_cache", false);
        boolean booleanExtra = intent.getBooleanExtra("can_scroll", false);
        this.C3 = booleanExtra;
        C2328108xY.LIZIZ = booleanExtra;
        int intExtra = intent.getIntExtra("landscape_play_mode", 1);
        this.G3 = intExtra;
        QArchLiveData<PlaybackMode> qArchLiveData = this.N;
        boolean z = this.C3;
        PlaybackMode.Companion.getClass();
        qArchLiveData.setValue(C23689099w.LIZ(z, C23688099v.LIZIZ(intExtra)));
        String stringExtra6 = intent.getStringExtra("enter_method");
        if (stringExtra6 == null) {
            stringExtra6 = "";
        }
        this.T1 = stringExtra6;
        String stringExtra7 = intent.getStringExtra("landscape_enter_type");
        if (stringExtra7 == null) {
            stringExtra7 = "";
        }
        this.C1 = stringExtra7;
        this.P3 = intent.getStringExtra("feed_group_id");
        this.V3 = intent.getStringExtra("feed_author_id");
        String stringExtra8 = intent.getStringExtra("ancestor_page");
        if (stringExtra8 == null) {
            stringExtra8 = "";
        }
        this.u1 = stringExtra8;
        this.v1 = intent.getIntExtra("meta_req_from", 0);
        String stringExtra9 = intent.getStringExtra("landscape_previous_page");
        if (stringExtra9 == null) {
            stringExtra9 = "";
        }
        this.k4 = stringExtra9;
        String stringExtra10 = intent.getStringExtra("entrance");
        if (stringExtra10 == null) {
            stringExtra10 = "";
        }
        this.l4 = stringExtra10;
        String stringExtra11 = intent.getStringExtra("entrance_aweme_id");
        if (stringExtra11 == null) {
            stringExtra11 = "";
        }
        this.b = stringExtra11;
        String stringExtra12 = intent.getStringExtra("related_aweme_source");
        if (stringExtra12 == null) {
            stringExtra12 = "";
        }
        this.c = stringExtra12;
        String stringExtra13 = intent.getStringExtra("from_group_id");
        if (stringExtra13 == null) {
            stringExtra13 = "";
        }
        this.L = stringExtra13;
        String stringExtra14 = intent.getStringExtra("task_refer");
        if (stringExtra14 == null) {
            stringExtra14 = "";
        }
        this.y2 = stringExtra14;
        String stringExtra15 = intent.getStringExtra("tracker_params");
        if (stringExtra15 == null) {
            stringExtra15 = "";
        }
        BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), null, new LandscapeActivityVM$trackerParams$1(this, stringExtra15, null), 2, null);
        this.C2 = stringExtra15;
        this.P2 = intent.getBooleanExtra("landscape_direct_clean_mode", false);
        this.L1 = intent.getBooleanExtra("landscape_remove_dislike", false);
        this.T2 = intent.getBooleanExtra("is_from_pinchview", false);
        String stringExtra16 = intent.getStringExtra("from_uid");
        if (stringExtra16 == null) {
            stringExtra16 = "";
        }
        this.y = stringExtra16;
        String stringExtra17 = intent.getStringExtra("playlet_schema_transfer_params");
        if (stringExtra17 == null) {
            stringExtra17 = "";
        }
        this.u2 = stringExtra17;
        intent.getStringExtra("playlet_schema_biz_param");
        String stringExtra18 = intent.getStringExtra("search_params");
        if (stringExtra18 == null) {
            stringExtra18 = "";
        }
        this.v2 = stringExtra18;
        String stringExtra19 = intent.getStringExtra("dcm");
        if (stringExtra19 != null) {
            str = stringExtra19;
        }
        this.x2 = str;
        this.g = intent.getIntExtra("show_order", -1);
        if (Build.VERSION.SDK_INT >= 33) {
            this.a = (LandscapeEnterParams) intent.getParcelableExtra("landscape_enter_params", LandscapeEnterParams.class);
        } else {
            this.a = (LandscapeEnterParams) intent.getParcelableExtra("landscape_enter_params");
        }
    }

    public final void Kl1(int i) {
        String aid;
        Boolean boolValueOf;
        InterfaceC2373609Br<Integer, QModel> interfaceC2373609Br;
        String aid2;
        Aweme aweme;
        String aid3;
        LandscapeListData inputListData;
        List<Aweme> list;
        Aweme aweme2;
        String aid4;
        LandscapeListData inputListData2;
        List<Aweme> list2;
        Aweme aweme3;
        String aid5;
        float fFloatValue;
        int i2 = this.z4;
        this.z4 = i;
        if (i >= 0 && i <= fl1() - 1) {
            Aweme aweme4 = ll1(this.z4).getAweme();
            String value = this.B.getValue();
            if (aweme4 != null) {
                aid = aweme4.getAid();
            } else {
                aid = null;
            }
            if (!Intrinsics.areEqual(value, aid)) {
                int i3 = this.z4;
                if (i2 != i3) {
                    if (i2 > i3) {
                        this.F4 = 0;
                    } else {
                        this.F4 = 1;
                    }
                }
                MutableLiveData<String> mutableLiveData = this.B;
                if (aweme4 != null) {
                    aid2 = aweme4.getAid();
                } else {
                    aid2 = null;
                }
                mutableLiveData.setValue(aid2);
                int i4 = this.z4;
                if (i2 >= 0 && i4 >= 0 && i2 <= fl1() - 1 && i4 <= fl1() - 1 && i2 != i4) {
                    LandscapeFeedItem landscapeFeedItemLl1 = ll1(i2);
                    LandscapeFeedItem landscapeFeedItemLl12 = ll1(i4);
                    Aweme aweme5 = landscapeFeedItemLl1.getAweme();
                    if (aweme5 != null && (aweme = landscapeFeedItemLl12.getAweme()) != null) {
                        this.B4.postValue(TuplesKt.to(aweme5, aweme));
                        InterfaceC2373109Bm interfaceC2373109Bm = this.k;
                        if (interfaceC2373109Bm != null) {
                            Bundle bundle = (Bundle) this.G4.getValue();
                            HashMap<String, Float> map = this.w4;
                            Aweme aweme6 = landscapeFeedItemLl1.getAweme();
                            if (aweme6 != null) {
                                aid5 = aweme6.getAid();
                            } else {
                                aid5 = null;
                            }
                            Float f = map.get(aid5);
                            if (f != null) {
                                fFloatValue = f.floatValue();
                            } else {
                                fFloatValue = 0.0f;
                            }
                            bundle.putFloat("video_progress", fFloatValue);
                            bundle.putBoolean("is_panel_show", Bl1());
                            interfaceC2373109Bm.LIZIZ(landscapeFeedItemLl1, landscapeFeedItemLl12, bundle);
                        }
                        String str = "";
                        if (i4 > i2) {
                            String str2 = this.g1;
                            ILandscapeDataSource iLandscapeDataSource = this.j;
                            if (iLandscapeDataSource != null && (inputListData2 = iLandscapeDataSource.getInputListData()) != null && (list2 = inputListData2.LIZ) != null && (aweme3 = (Aweme) CollectionsKt___CollectionsKt.firstOrNull((List) list2)) != null) {
                                aid4 = aweme3.getAid();
                            } else {
                                aid4 = null;
                            }
                            HashMap<String, String> mapZk1 = Zk1();
                            EventMapBuilder eventMapBuilder = new EventMapBuilder();
                            eventMapBuilder.appendParam("enter_from", str2);
                            eventMapBuilder.appendParam("from_group_id", aweme5.getAid());
                            eventMapBuilder.appendParam("from_author_id", aweme5.getAuthorUid());
                            eventMapBuilder.appendParam("to_group_id", aweme.getAid());
                            eventMapBuilder.appendParam("to_author_id", aweme.getAuthorUid());
                            if (aid4 != null) {
                                str = aid4;
                            }
                            eventMapBuilder.appendParam("ancestor_group_id", str);
                            eventMapBuilder.appendParam("log_pb", C1972707hK.LIZ.LIZIZ(C16EO.LJJIJ(aweme5)));
                            eventMapBuilder.appendParam((HashMap<? extends String, ? extends String>) mapZk1);
                            TrackerAttributionWrapper.mobClickHelperOnEventV3("landscape_mode_slide_up", eventMapBuilder.builder(), "com.ss.android.ugc.aweme.longervideo.landscape.mob.MobHelper", "com.ss.android.ugc.aweme.longervideo.landscape.mob.MobHelper", "logSlideUp", "(Lcom/ss/android/ugc/aweme/feed/model/Aweme;Lcom/ss/android/ugc/aweme/feed/model/Aweme;Ljava/lang/String;Ljava/lang/String;Ljava/util/HashMap;)V", "0");
                        } else {
                            String str3 = this.g1;
                            ILandscapeDataSource iLandscapeDataSource2 = this.j;
                            if (iLandscapeDataSource2 != null && (inputListData = iLandscapeDataSource2.getInputListData()) != null && (list = inputListData.LIZ) != null && (aweme2 = (Aweme) CollectionsKt___CollectionsKt.firstOrNull((List) list)) != null) {
                                aid3 = aweme2.getAid();
                            } else {
                                aid3 = null;
                            }
                            HashMap<String, String> mapZk12 = Zk1();
                            EventMapBuilder eventMapBuilder2 = new EventMapBuilder();
                            eventMapBuilder2.appendParam("enter_from", str3);
                            eventMapBuilder2.appendParam("from_group_id", aweme5.getAid());
                            eventMapBuilder2.appendParam("from_author_id", aweme5.getAuthorUid());
                            eventMapBuilder2.appendParam("to_group_id", aweme.getAid());
                            eventMapBuilder2.appendParam("to_author_id", aweme.getAuthorUid());
                            if (aid3 != null) {
                                str = aid3;
                            }
                            eventMapBuilder2.appendParam("ancestor_group_id", str);
                            eventMapBuilder2.appendParam((HashMap<? extends String, ? extends String>) mapZk12);
                            eventMapBuilder2.appendParam("log_pb", C1972707hK.LIZ.LIZIZ(C16EO.LJJIJ(aweme5)));
                            TrackerAttributionWrapper.mobClickHelperOnEventV3("landscape_mode_slide_down", eventMapBuilder2.builder(), "com.ss.android.ugc.aweme.longervideo.landscape.mob.MobHelper", "com.ss.android.ugc.aweme.longervideo.landscape.mob.MobHelper", "logSlideDown", "(Lcom/ss/android/ugc/aweme/feed/model/Aweme;Lcom/ss/android/ugc/aweme/feed/model/Aweme;Ljava/lang/String;Ljava/lang/String;Ljava/util/HashMap;)V", "0");
                        }
                    }
                }
            }
            int i5 = this.z4;
            if (this.C3) {
                if (fl1() - i5 <= 4 && fl1() > 0) {
                    loadMore();
                }
                if (i5 < 4 && fl1() > 0) {
                    if (Al1()) {
                        this.P.setValue(Boolean.TRUE);
                        return;
                    }
                    C2372909Bk c2372909BkJl1 = jl1();
                    c2372909BkJl1.getClass();
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("DataCenter: doLoadLatest!  loading(");
                    sb.append(c2372909BkJl1.LJ);
                    sb.append(") dataSource?.hasPre(");
                    QListDataSource qListDataSource = c2372909BkJl1.LIZJ;
                    if (qListDataSource != null) {
                        boolValueOf = Boolean.valueOf(qListDataSource.hasPre());
                    } else {
                        boolValueOf = null;
                    }
                    sb.append(boolValueOf);
                    sb.append(')');
                    StringBuilderCache.release(sb);
                    QListDataSource qListDataSource2 = c2372909BkJl1.LIZJ;
                    if ((qListDataSource2 != null && !qListDataSource2.hasPre()) || c2372909BkJl1.LJ || (interfaceC2373609Br = c2372909BkJl1.LIZLLL) == null) {
                        return;
                    }
                    c2372909BkJl1.LJ = true;
                    interfaceC2373609Br.LJ();
                }
            }
        }
    }

    public final void Rl1(float f, String aid) {
        Intrinsics.checkNotNullParameter(aid, "aid");
        this.w4.put(aid, Float.valueOf(f));
    }

    public final void Cl1(int i, Boolean bool) {
        if (this.y4 == 0 && i != this.z4 && i < fl1()) {
            this.p.setValue(TuplesKt.to(Integer.valueOf(i), bool));
        }
    }

    public final void Sl1(final Aweme aweme, final String str) {
        int i;
        if (Intrinsics.areEqual("homepage_hot", str)) {
            i = 0;
        } else {
            i = -1;
        }
        if (str == null) {
            return;
        }
        SafetyControlManager safetyControlManager = SafetyControlManager.LIZ;
        C08E8 c08e8 = new C08E8() { // from class: X.08E9
            /* JADX WARN: Removed duplicated region for block: B:25:0x0069  */
            @Override // X.C08E8
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void LIZ(java.lang.String r12) {
                /*
                    r11 = this;
                    com.ss.android.ugc.aweme.feed.model.Aweme r0 = r1
                    r3 = 0
                    if (r0 == 0) goto L26
                    java.lang.String r0 = r0.getAid()
                L9:
                    boolean r0 = android.text.TextUtils.equals(r0, r12)
                    if (r0 != 0) goto L28
                    com.ss.android.ugc.aweme.feed.helper.SafetyControlManager r0 = com.ss.android.ugc.aweme.feed.helper.SafetyControlManager.LIZ
                    java.lang.String r1 = "videoPlayCheck aid different : currentAid = "
                    com.ss.android.ugc.aweme.feed.model.Aweme r0 = r1
                    if (r0 == 0) goto L1b
                    java.lang.String r3 = r0.getAid()
                L1b:
                    java.lang.String r0 = ", playCheckAid = "
                    java.lang.String r1 = O.O.C(r1, r3, r0, r12)
                    r0 = 0
                    com.ss.android.ugc.aweme.feed.helper.SafetyControlManager.LJII(r1, r0)
                    return
                L26:
                    r0 = r3
                    goto L9
                L28:
                    boolean r0 = android.text.TextUtils.isEmpty(r12)
                    if (r0 != 0) goto L87
                    com.ss.android.ugc.aweme.longervideo.landscape.viewmodel.LandscapeActivityVM r0 = r2
                    androidx.lifecycle.MutableLiveData<java.lang.String> r0 = r0.f11116X
                    r0.postValue(r12)
                    com.ss.android.ugc.aweme.feed.adapter.FeedRecallHelper r0 = com.ss.android.ugc.aweme.feed.adapter.FeedRecallHelper.LIZ
                    com.ss.android.ugc.aweme.feed.adapter.FeedRecallHelper.LJIIIIZZ(r12)
                    java.lang.String r4 = "safety_check_recall"
                    com.ss.android.ugc.aweme.app.event.EventMapBuilder r2 = com.ss.android.ugc.aweme.app.event.EventMapBuilder.newBuilder()
                    java.lang.String r0 = "group_id"
                    r2.appendParam(r0, r12)
                    java.lang.String r1 = "enter_from"
                    java.lang.String r0 = r3
                    r2.appendParam(r1, r0)
                    com.ss.android.ugc.aweme.feed.model.Aweme r1 = r1
                    if (r1 == 0) goto L8a
                    com.ss.ugc.aweme.VideoSafetyControl r0 = r1.videoSafetyCheckControl
                    if (r0 == 0) goto L8a
                    com.ss.ugc.aweme.VideoSafetyControl r0 = r1.videoSafetyCheckControl
                    if (r0 == 0) goto L88
                    int r0 = r0.potentialRiskLevel
                L5a:
                    java.lang.Integer r1 = java.lang.Integer.valueOf(r0)
                L5e:
                    java.lang.String r0 = "risk_level"
                    r2.appendParam(r0, r1)
                    X.0Ycn r1 = X.C1972707hK.LIZ
                    com.ss.android.ugc.aweme.feed.model.Aweme r0 = r1
                    if (r0 == 0) goto L6d
                    java.lang.String r3 = r0.getRequestId()
                L6d:
                    java.lang.String r1 = r1.LIZIZ(r3)
                    java.lang.String r0 = "log_pb"
                    r2.appendParam(r0, r1)
                    java.util.Map r5 = r2.builder()
                    java.lang.String r6 = "com.ss.android.ugc.aweme.longervideo.landscape.viewmodel.LandscapeActivityVM"
                    java.lang.String r7 = "com.ss.android.ugc.aweme.longervideo.landscape.viewmodel.LandscapeActivityVM$videoPlayCheck$1"
                    java.lang.String r8 = "onNeedRecallAid"
                    java.lang.String r9 = "(Ljava/lang/String;)V"
                    java.lang.String r10 = "0"
                    com.ss.android.ugc.aweme.common.TrackerAttributionWrapper.mobClickHelperOnEventV3(r4, r5, r6, r7, r8, r9, r10)
                L87:
                    return
                L88:
                    r1 = r3
                    goto L5e
                L8a:
                    r0 = -1
                    goto L5a
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C08E9.LIZ(java.lang.String):void");
            }
        };
        safetyControlManager.getClass();
        SafetyControlManager.LJIIL(aweme, str, i, c08e8);
    }

    public final void pl1(LandscapeFeedItem landscapeFeedItem, Function0<Unit> function0) {
        ILandscapeDataSource iLandscapeDataSource;
        InterfaceC2373609Br<Integer, QModel> interfaceC2373609Br;
        QListDataSource qListDataSource = jl1().LIZJ;
        if ((qListDataSource instanceof ILandscapeDataSource) && (iLandscapeDataSource = (ILandscapeDataSource) qListDataSource) != null) {
            if (iLandscapeDataSource.checkItemValid(landscapeFeedItem.getAweme())) {
                int iLJIILLIIL = jl1().LJIILLIIL(landscapeFeedItem);
                if (iLJIILLIIL >= 0) {
                    Cl1(iLJIILLIIL, null);
                    return;
                }
                if (function0 != null) {
                    function0.invoke();
                }
                C2372909Bk c2372909BkJl1 = jl1();
                if (c2372909BkJl1.LJI || (interfaceC2373609Br = c2372909BkJl1.LIZLLL) == null) {
                    return;
                }
                c2372909BkJl1.LJI = true;
                interfaceC2373609Br.LIZ(false);
                return;
            }
            landscapeFeedItem.setNeedDelete(true);
            this.l = landscapeFeedItem;
            Yk1(landscapeFeedItem);
        }
    }
}
