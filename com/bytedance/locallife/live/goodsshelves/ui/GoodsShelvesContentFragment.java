package com.bytedance.locallife.live.goodsshelves.ui;

import X.AbstractC1511000pJX;
import X.AbstractC1511050pJc;
import X.AbstractC2342361Gfn;
import X.AnonymousClass0290;
import X.C1511300pK1;
import X.C165T;
import X.C1905980zab;
import X.C1907580zdB;
import X.C1917330zsu;
import X.C1GSS;
import X.C1GT9;
import X.C207611165u;
import X.C2234608iT;
import X.C2236851Ca0;
import X.C2321321Fmx;
import X.C2321541FnJ;
import X.C2339871Gbm;
import X.C2340451Gci;
import X.C2340481Gcl;
import X.C2340811GdI;
import X.C2340981GdZ;
import X.C2341531GeS;
import X.C2341721Gel;
import X.C2341851Gey;
import X.C2341901Gf3;
import X.C2342041GfH;
import X.C2342261Gfd;
import X.C2342321Gfj;
import X.C5825028u;
import X.C5828028x;
import X.InterfaceC1511430pKE;
import X.InterfaceC20787516Fy;
import X.InterfaceC2342691GgK;
import Y.AObserverS277S0100000_51;
import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.os.SystemClock;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.animation.Animation;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.android.anniex.lite.AnnieXLiteFragment;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.ies.bullet.service.popup.ui.AbsPopupFragment;
import com.bytedance.locallife.biz.common.utils.HostServiceUtilsKt;
import com.bytedance.locallife.live.dsl.shelf.LiveLocalLifeShelfDSLEngine;
import com.bytedance.locallife.live.goodsshelves.bean.ClassifyTabData;
import com.bytedance.locallife.live.goodsshelves.bean.LiveGoodsShelvesCard;
import com.bytedance.locallife.live.goodsshelves.bean.LiveGoodsShelvesResponse;
import com.bytedance.locallife.live.goodsshelves.bean.LynxTopbarData;
import com.bytedance.locallife.live.goodsshelves.bean.NewTopBarData;
import com.bytedance.locallife.live.goodsshelves.bean.Tab;
import com.bytedance.locallife.live.goodsshelves.repository.GoodsShelvesRepository;
import com.bytedance.locallife.live.goodsshelves.topbar.creator.LynxTopBarCreator;
import com.bytedance.locallife.live.goodsshelves.viewmodel.LiveGoodsShelvesViewModel;
import com.bytedance.locallife.live.lynx.LiveLocalLifeFullScreenLynxDialog;
import com.bytedance.locallife.live.message.LiveLocalLifeMessage;
import com.bytedance.locallife.live.msgcenter.MsgCenter;
import com.bytedance.locallife.live.util.LiveLifeSaaSUtil;
import com.bytedance.locallife.live.viewmodel.LiveLocalLifeViewModel;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scalpel.scenemanager.core.SceneInterface;
import com.coremedia.iso.boxes.UserBox;
import com.google.gson.reflect.TypeToken;
import com.ss.android.ugc.aweme.R;
import io.reactivex.disposables.Disposable;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.ALambdaS868S0100000_37;
import kotlin.jvm.internal.ALambdaS882S0100000_51;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import org.json.JSONObject;

/* loaded from: classes48.dex */
public final class GoodsShelvesContentFragment extends Fragment implements SceneInterface {
    public static final /* synthetic */ int C = 0;
    public final GoodsShelvesContentFragment$fragmentLifecycleListener$1 A;
    public final C165T B;
    public final String c;
    public final LiveGoodsShelvesViewModel d;
    public String e;
    public final Lazy f;
    public C1907580zdB g;
    public Boolean h;
    public long j;
    public long k;
    public boolean l;

    /* renamed from: m, reason: collision with root package name */
    public LiveGoodsShelvesResponse f8004m;
    public LinearLayout n;
    public TextView o;
    public final Lazy p;
    public LinearLayout q;
    public FrameLayout r;
    public FrameLayout s;

    /* renamed from: t, reason: collision with root package name */
    public final Lazy f8005t;
    public final AbstractC2342361Gfn u;
    public View v;
    public final C2341901Gf3 w;
    public C1GSS x;
    public int y;
    public long z;

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/bytedance/locallife/live/goodsshelves/ui/GoodsShelvesContentFragment";
    }

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "GoodsShelvesContentFragment";
    }

    public GoodsShelvesContentFragment() {
        this("", new LiveGoodsShelvesViewModel(""));
    }

    public final View getLoadingView() {
        return (View) this.f.getValue();
    }

    public final C2234608iT zV() {
        return (C2234608iT) this.p.getValue();
    }

    public final void onJoinMemberStatusChangeEvent() {
        LiveLocalLifeViewModel liveLocalLifeViewModelLIZ = C1511300pK1.LIZ(this.c);
        if (liveLocalLifeViewModelLIZ != null && liveLocalLifeViewModelLIZ.l) {
            return;
        }
        LiveLocalLifeMessage liveLocalLifeMessage = new LiveLocalLifeMessage();
        liveLocalLifeMessage.type = -1;
        C2341851Gey c2341851Gey = new C2341851Gey(-1, -1L, null, null, null, null, null, null, null, false);
        c2341851Gey.LJIIJ = "member_status_changed";
        liveLocalLifeMessage.messageBody = c2341851Gey;
        wV(this, 1, 0, null, liveLocalLifeMessage, 14);
    }

    @Override // androidx.fragment.app.Fragment
    public final void onPause() throws NoSuchMethodException, SecurityException {
        long j;
        LiveGoodsShelvesViewModel liveGoodsShelvesViewModelDl1;
        super.onPause();
        if (Intrinsics.areEqual(this.d.j.getValue(), Boolean.FALSE)) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            LiveLocalLifeViewModel liveLocalLifeViewModelLIZ = C1511300pK1.LIZ(this.c);
            if (liveLocalLifeViewModelLIZ != null && (liveGoodsShelvesViewModelDl1 = liveLocalLifeViewModelLIZ.dl1(C1GT9.LIZ(this.x))) != null) {
                j = liveGoodsShelvesViewModelDl1.r;
            } else {
                j = 0;
            }
            C2342261Gfd.LJ(jCurrentTimeMillis - j, "others", this.d.B);
        }
    }

    public final int vV() {
        List<LiveGoodsShelvesCard> card_list;
        LynxTopbarData lynxTopbarData;
        NewTopBarData newShelf;
        ClassifyTabData classifyTabs;
        List<Tab> tabs;
        Object next;
        List<String> productList;
        if (C5828028x.LIZ()) {
            LiveGoodsShelvesResponse liveGoodsShelvesResponse = this.f8004m;
            if (liveGoodsShelvesResponse != null && (lynxTopbarData = liveGoodsShelvesResponse.getLynxTopbarData()) != null && (newShelf = lynxTopbarData.getNewShelf()) != null && (classifyTabs = newShelf.getClassifyTabs()) != null && (tabs = classifyTabs.getTabs()) != null) {
                Iterator<T> it = tabs.iterator();
                while (true) {
                    if (it.hasNext()) {
                        next = it.next();
                        if (((Tab) next).getId() == 1) {
                            break;
                        }
                    } else {
                        next = null;
                        break;
                    }
                }
                Tab tab = (Tab) next;
                if (tab != null && (productList = tab.getProductList()) != null) {
                    return productList.size();
                }
            }
            LiveGoodsShelvesResponse liveGoodsShelvesResponse2 = this.f8004m;
            if (liveGoodsShelvesResponse2 == null) {
                return 0;
            }
            return liveGoodsShelvesResponse2.getTotal();
        }
        LiveGoodsShelvesResponse liveGoodsShelvesResponse3 = this.f8004m;
        if (liveGoodsShelvesResponse3 == null || (card_list = liveGoodsShelvesResponse3.getCard_list()) == null) {
            return 0;
        }
        return card_list.size();
    }

    @Override // androidx.fragment.app.Fragment
    public final void onResume() throws NoSuchMethodException, SecurityException {
        LiveLocalLifeViewModel liveLocalLifeViewModelLIZ;
        super.onResume();
        if (this.l) {
            this.d.j.setValue(Boolean.FALSE);
            this.d.r = System.currentTimeMillis();
            LiveGoodsShelvesResponse liveGoodsShelvesResponse = this.f8004m;
            if (liveGoodsShelvesResponse != null && liveGoodsShelvesResponse.getLive_room_type() == 0) {
                return;
            }
            if (!C5825028u.LIZ()) {
                C2234608iT c2234608iTZV = zV();
                c2234608iTZV.getClass();
                if ((LiveLifeSaaSUtil.LJFF().isLocationEnabled() && !c2234608iTZV.LJ) || ((liveLocalLifeViewModelLIZ = C1511300pK1.LIZ(this.c)) != null && liveLocalLifeViewModelLIZ.C)) {
                    LiveLocalLifeViewModel liveLocalLifeViewModelLIZ2 = C1511300pK1.LIZ(this.c);
                    if (liveLocalLifeViewModelLIZ2 != null) {
                        liveLocalLifeViewModelLIZ2.C = false;
                    }
                    wV(this, 1, 0, null, null, 30);
                }
            }
            C2234608iT c2234608iTZV2 = zV();
            if (c2234608iTZV2.LJ != LiveLifeSaaSUtil.LJFF().isLocationEnabled()) {
                c2234608iTZV2.LJ = LiveLifeSaaSUtil.LJFF().isLocationEnabled();
                MsgCenter msgCenter = MsgCenter.a;
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                linkedHashMap.put("has_permission", Boolean.valueOf(c2234608iTZV2.LJ));
                msgCenter.LJFF(new C2236851Ca0("event_lls_live_location_permission_change", linkedHashMap, null, 4));
            }
            LynxTopBarCreator lynxTopBarCreator = zV().LIZ;
            lynxTopBarCreator.getClass();
            C2321541FnJ c2321541FnJ = (C2321541FnJ) lynxTopBarCreator.LIZ;
            if (c2321541FnJ != null) {
                c2321541FnJ.onEvent("shelfTopbarResume", null);
            }
            if (getParentFragment() instanceof GoodsShelvesDialogFragment) {
                Fragment parentFragment = getParentFragment();
                Intrinsics.checkNotNull(parentFragment, "null cannot be cast to non-null type com.bytedance.locallife.live.goodsshelves.ui.GoodsShelvesDialogFragment");
                C2321541FnJ c2321541FnJ2 = ((GoodsShelvesDialogFragment) parentFragment).getTopBrandLynxViewManager().LJI;
                if (c2321541FnJ2 != null) {
                    c2321541FnJ2.onEvent("shelfTopbarResume", null);
                }
            }
        }
        this.d.z = HostServiceUtilsKt.LJIIL().LJIL(this);
        LiveGoodsShelvesViewModel liveGoodsShelvesViewModel = this.d;
        C1GSS c1gss = this.x;
        if (c1gss == null) {
            c1gss = new C1GSS();
        }
        liveGoodsShelvesViewModel.Zk1(c1gss);
    }

    @Override // androidx.fragment.app.Fragment
    public final void onDestroy() {
        C2341531GeS c2341531GeSHl1;
        C2341531GeS c2341531GeSHl12;
        FragmentActivity fragmentActivityLIZIZ;
        FragmentManager supportFragmentManager;
        super.onDestroy();
        LiveLocalLifeViewModel liveLocalLifeViewModelLIZ = C1511300pK1.LIZ(this.c);
        if (liveLocalLifeViewModelLIZ == null || !liveLocalLifeViewModelLIZ.il1().isAlwaysPinV2()) {
            AV("livehead_info_json");
            AV("pin_cards");
        }
        LiveLocalLifeViewModel liveLocalLifeViewModelLIZ2 = C1511300pK1.LIZ(this.c);
        if (liveLocalLifeViewModelLIZ2 != null) {
            Number key = C1GT9.LIZ(this.x);
            Intrinsics.checkNotNullParameter(key, "key");
            liveLocalLifeViewModelLIZ2.c.remove(key);
        }
        C1907580zdB c1907580zdB = this.g;
        if (c1907580zdB != null) {
            c1907580zdB.LIZLLL();
        }
        HostServiceUtilsKt.LJIJI().LIZ(this.B);
        C207611165u.LIZJ(this);
        C2341901Gf3 c2341901Gf3 = this.w;
        c2341901Gf3.LIZ = null;
        c2341901Gf3.LIZIZ = null;
        MsgCenter msgCenter = MsgCenter.a;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("live_life_shelf_data_source_");
        sb.append(C1GT9.LIZ(this.x));
        String dataSourceName = StringBuilderCache.release(sb);
        Intrinsics.checkNotNullParameter(dataSourceName, "dataSourceName");
        if (!Intrinsics.areEqual(dataSourceName, "common_data_source")) {
            MsgCenter.c.a.remove(dataSourceName);
        }
        ((C2342321Gfj) this.f8005t.getValue()).LIZ();
        LiveLocalLifeViewModel liveLocalLifeViewModelLIZ3 = C1511300pK1.LIZ(this.c);
        if (liveLocalLifeViewModelLIZ3 != null) {
            liveLocalLifeViewModelLIZ3.Zk1();
        }
        LiveLocalLifeViewModel liveLocalLifeViewModelLIZ4 = C1511300pK1.LIZ(this.c);
        if (liveLocalLifeViewModelLIZ4 != null) {
            liveLocalLifeViewModelLIZ4.L = null;
        }
        T t2 = zV().LIZ.LIZ;
        if (t2 != 0) {
            C2321321Fmx.LIZ(t2);
        }
        FragmentTransaction fragmentTransactionBeginTransaction = getChildFragmentManager().beginTransaction();
        fragmentTransactionBeginTransaction.remove(this.u);
        fragmentTransactionBeginTransaction.commitAllowingStateLoss();
        if (C5825028u.LIZ() && (fragmentActivityLIZIZ = C2339871Gbm.LIZIZ()) != null && (supportFragmentManager = fragmentActivityLIZIZ.getSupportFragmentManager()) != null) {
            supportFragmentManager.unregisterFragmentLifecycleCallbacks(this.A);
        }
        this.h = null;
        this.j = -1L;
        this.l = false;
        this.y = 0;
        this.e = null;
        this.g = null;
        this.f8004m = null;
        setCouponMigrationInfo(null);
        this.z = 0L;
        LiveGoodsShelvesViewModel liveGoodsShelvesViewModel = this.d;
        Iterator it = ((ArrayList) liveGoodsShelvesViewModel.v).iterator();
        while (it.hasNext()) {
            Disposable disposable = (Disposable) it.next();
            if (!disposable.isDisposed()) {
                disposable.dispose();
            }
        }
        Iterator<T> it2 = liveGoodsShelvesViewModel.dl1().iterator();
        while (it2.hasNext()) {
            C2340451Gci.LIZLLL((String) it2.next());
        }
        liveGoodsShelvesViewModel.dl1().clear();
        LiveLocalLifeShelfDSLEngine liveLocalLifeShelfDSLEngine = liveGoodsShelvesViewModel.F;
        liveLocalLifeShelfDSLEngine.getClass();
        if (AnonymousClass0290.LIZ()) {
            C2321541FnJ c2321541FnJ = liveLocalLifeShelfDSLEngine.LIZIZ;
            if (c2321541FnJ != null) {
                List<AbstractC1511000pJX> list = c2321541FnJ.l;
                if (list != null) {
                    list.clear();
                }
                List<AbstractC1511050pJc> list2 = c2321541FnJ.k;
                if (list2 != null) {
                    list2.clear();
                }
                Iterator<InterfaceC1511430pKE> it3 = liveLocalLifeShelfDSLEngine.LJIIL.iterator();
                boolean z = true;
                while (it3.hasNext()) {
                    if (it3.next().LIZIZ()) {
                        z = false;
                    }
                }
                if (z) {
                    LiveLocalLifeViewModel liveLocalLifeViewModelLIZ5 = C1511300pK1.LIZ(liveLocalLifeShelfDSLEngine.LIZ.a);
                    if (liveLocalLifeViewModelLIZ5 != null && (c2341531GeSHl12 = liveLocalLifeViewModelLIZ5.hl1()) != null) {
                        c2341531GeSHl12.LJFF(c2321541FnJ);
                    }
                } else {
                    LiveLocalLifeViewModel liveLocalLifeViewModelLIZ6 = C1511300pK1.LIZ(liveLocalLifeShelfDSLEngine.LIZ.a);
                    if (liveLocalLifeViewModelLIZ6 != null && (c2341531GeSHl1 = liveLocalLifeViewModelLIZ6.hl1()) != null) {
                        Context context = c2321541FnJ.getContext();
                        Intrinsics.checkNotNullExpressionValue(context, "it.context");
                        c2341531GeSHl1.LJ(context);
                    }
                    c2321541FnJ.LIZLLL();
                }
            }
            liveLocalLifeShelfDSLEngine.LIZLLL = false;
            ((LinkedHashMap) liveLocalLifeShelfDSLEngine.LJIILIIL).clear();
            liveLocalLifeShelfDSLEngine.LJIIL.clear();
        }
        liveGoodsShelvesViewModel.bl1().clear();
        ((ArrayList) liveGoodsShelvesViewModel.v).clear();
        liveGoodsShelvesViewModel.r = 0L;
        liveGoodsShelvesViewModel.il1(0L);
        liveGoodsShelvesViewModel.f8013t = 0L;
        Map<String, String> map = liveGoodsShelvesViewModel.x;
        if (map != null) {
            map.clear();
        }
        liveGoodsShelvesViewModel.A = true;
        liveGoodsShelvesViewModel.C = false;
        liveGoodsShelvesViewModel.E = "2";
        liveGoodsShelvesViewModel.b = new MutableLiveData<>();
        liveGoodsShelvesViewModel.c = new MutableLiveData<>();
        Boolean bool = Boolean.FALSE;
        liveGoodsShelvesViewModel.d = new MutableLiveData<>(bool);
        liveGoodsShelvesViewModel.e = new MutableLiveData<>(bool);
        liveGoodsShelvesViewModel.f = new MutableLiveData<>(bool);
        liveGoodsShelvesViewModel.g = new MutableLiveData<>();
        liveGoodsShelvesViewModel.h = new MutableLiveData<>();
        liveGoodsShelvesViewModel.i = new MutableLiveData<>(bool);
        liveGoodsShelvesViewModel.j = new MutableLiveData<>(bool);
        liveGoodsShelvesViewModel.k = new MutableLiveData<>();
        liveGoodsShelvesViewModel.f8012m = new MutableLiveData<>();
        liveGoodsShelvesViewModel.n = new MutableLiveData<>();
        liveGoodsShelvesViewModel.o = new MutableLiveData<>();
        liveGoodsShelvesViewModel.p = new MutableLiveData<>();
        liveGoodsShelvesViewModel.q = new MutableLiveData<>(new LinkedHashSet());
        liveGoodsShelvesViewModel.Q = false;
        liveGoodsShelvesViewModel.R = false;
        liveGoodsShelvesViewModel.U = false;
        liveGoodsShelvesViewModel.V.setValue(bool);
        if (C5828028x.LIZ()) {
            liveGoodsShelvesViewModel.L = null;
            liveGoodsShelvesViewModel.M = null;
            liveGoodsShelvesViewModel.N = new MutableLiveData<>(bool);
            liveGoodsShelvesViewModel.P = new MutableLiveData<>(bool);
            GoodsShelvesRepository goodsShelvesRepository = liveGoodsShelvesViewModel.G;
            Iterator<Disposable> it4 = goodsShelvesRepository.LIZLLL.iterator();
            while (it4.hasNext()) {
                Disposable next = it4.next();
                if (next != null && !next.isDisposed()) {
                    next.dispose();
                }
            }
            LiveLocalLifeShelfDSLEngine liveLocalLifeShelfDSLEngine2 = goodsShelvesRepository.LIZIZ.F;
            C2341721Gel dataReceiver = goodsShelvesRepository.LJIIJJI;
            liveLocalLifeShelfDSLEngine2.getClass();
            Intrinsics.checkNotNullParameter(dataReceiver, "dataReceiver");
            if (AnonymousClass0290.LIZ()) {
                liveLocalLifeShelfDSLEngine2.LJIIL.remove(dataReceiver);
            }
            ((LinkedHashMap) goodsShelvesRepository.LJFF).clear();
        }
    }

    public final void AV(String str) {
        MsgCenter.a.LJFF(new C2236851Ca0("live_life_set_data", MapsKt__MapsKt.mutableMapOf(TuplesKt.to("data", ""), TuplesKt.to("data_name", str), TuplesKt.to("data_source_name", "locallife_live_env_params_data_source")), null, 4));
    }

    @Subscribe
    public final void onReceiveLiveLocalLifeMessage(LiveLocalLifeMessage message) {
        Intrinsics.checkNotNullParameter(message, "message");
        String str = message.uniqueKey;
        if (str != null && !Intrinsics.areEqual(str, this.c)) {
            return;
        }
        if (message.type == 3) {
            wV(this, 1, 4, null, message, 12);
        } else {
            this.d.h.setValue(message);
        }
    }

    public final void setCouponMigrationInfo(C1GSS c1gss) {
        this.x = c1gss;
        this.u.setCouponMigrationInfo(c1gss);
        MsgCenter msgCenter = MsgCenter.a;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("live_life_shelf_data_source_");
        sb.append(C1GT9.LIZ(c1gss));
        String dataSourceName = StringBuilderCache.release(sb);
        C2341901Gf3 dataSource = this.w;
        Intrinsics.checkNotNullParameter(dataSourceName, "dataSourceName");
        Intrinsics.checkNotNullParameter(dataSource, "dataSource");
        if (!Intrinsics.areEqual(dataSourceName, "common_data_source")) {
            MsgCenter.c.a.put(dataSourceName, dataSource);
        }
    }

    public final List<Fragment> xV(FragmentManager fragmentManager) {
        List<Fragment> fragments;
        int size;
        if (fragmentManager == null || (fragments = fragmentManager.getFragments()) == null || fragments.isEmpty()) {
            return null;
        }
        ListIterator<Fragment> listIterator = fragments.listIterator(fragments.size());
        while (true) {
            if (!listIterator.hasPrevious()) {
                break;
            }
            if (listIterator.previous() instanceof GoodsShelvesDialogFragment) {
                int iNextIndex = listIterator.nextIndex();
                if (iNextIndex < 0 || (size = (fragments.size() - iNextIndex) - 1) < 0) {
                    return null;
                }
                return CollectionsKt___CollectionsKt.takeLast(fragments, size);
            }
        }
        return null;
    }

    public final void BV(boolean z) {
        String string;
        String str;
        Object obj;
        String str2 = C2342041GfH.LIZ;
        if (!z && (str2 == null || str2.length() == 0)) {
            return;
        }
        if (z) {
            string = UUID.randomUUID().toString();
            str2 = string;
        } else {
            string = null;
        }
        C2342041GfH.LIZ = string;
        if (z) {
            str = "show";
        } else {
            str = "hide";
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("show_type", str);
        if (str2 == null) {
            str2 = "";
        }
        linkedHashMap.put(UserBox.TYPE, str2);
        C1GSS c1gss = this.x;
        if (c1gss == null || (obj = c1gss.LIZIZ) == null) {
            obj = 1;
        }
        linkedHashMap.put("page_type", obj);
        MsgCenter.a.LJFF(new C2236851Ca0("live_life_shelf_life_cycle", linkedHashMap, null, 4));
    }

    @Override // androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        FragmentManager supportFragmentManager;
        super.onCreate(bundle);
        HostServiceUtilsKt.LIZ.clear();
        this.z = SystemClock.elapsedRealtime();
        LiveLocalLifeViewModel liveLocalLifeViewModelLIZ = C1511300pK1.LIZ(this.c);
        if (liveLocalLifeViewModelLIZ != null) {
            Number key = C1GT9.LIZ(this.x);
            LiveGoodsShelvesViewModel viewModel = this.d;
            Intrinsics.checkNotNullParameter(key, "key");
            Intrinsics.checkNotNullParameter(viewModel, "viewModel");
            liveLocalLifeViewModelLIZ.c.put(key, viewModel);
        }
        if (C5825028u.LIZ()) {
            this.d.V.observe(this, new AObserverS277S0100000_51(this, 13));
            FragmentActivity fragmentActivityLIZIZ = C2339871Gbm.LIZIZ();
            if (fragmentActivityLIZIZ != null && (supportFragmentManager = fragmentActivityLIZIZ.getSupportFragmentManager()) != null) {
                supportFragmentManager.registerFragmentLifecycleCallbacks(this.A, false);
            }
        }
        Bundle arguments = getArguments();
        if (arguments != null) {
            this.e = arguments.getString("anchorId");
        }
        C207611165u.LIZIZ(this);
        HostServiceUtilsKt.LJIJI().LIZIZ(this.B);
        wV(this, 0, 0, null, null, 30);
    }

    @Subscribe
    public final void onGoodsDialogShowCloseEvent(C1905980zab event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (!event.LIZIZ) {
            Boolean bool = Boolean.FALSE;
            this.h = bool;
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            LiveGoodsShelvesViewModel liveGoodsShelvesViewModel = this.d;
            this.j = jElapsedRealtime - liveGoodsShelvesViewModel.s;
            liveGoodsShelvesViewModel.r = System.currentTimeMillis();
            this.d.j.setValue(bool);
            LynxTopBarCreator lynxTopBarCreator = zV().LIZ;
            lynxTopBarCreator.getClass();
            C2321541FnJ c2321541FnJ = (C2321541FnJ) lynxTopBarCreator.LIZ;
            if (c2321541FnJ != null) {
                c2321541FnJ.onEvent("shelfTopbarResume", null);
            }
            if (getParentFragment() instanceof GoodsShelvesDialogFragment) {
                Fragment parentFragment = getParentFragment();
                Intrinsics.checkNotNull(parentFragment, "null cannot be cast to non-null type com.bytedance.locallife.live.goodsshelves.ui.GoodsShelvesDialogFragment");
                C2321541FnJ c2321541FnJ2 = ((GoodsShelvesDialogFragment) parentFragment).getTopBrandLynxViewManager().LJI;
                if (c2321541FnJ2 != null) {
                    c2321541FnJ2.onEvent("shelfTopbarResume", null);
                    return;
                }
                return;
            }
            return;
        }
        this.h = Boolean.TRUE;
    }

    public final void onJsBroadCastEvent(JSONObject jSONObject) {
        Set<C2321541FnJ> set;
        Object linkedHashMap;
        LiveLocalLifeViewModel liveLocalLifeViewModelLIZ = C1511300pK1.LIZ(this.c);
        if (liveLocalLifeViewModelLIZ != null && (set = (Set) liveLocalLifeViewModelLIZ.x.getValue()) != null) {
            for (C2321541FnJ c2321541FnJ : set) {
                try {
                    Object objFromJson = LiveLifeSaaSUtil.LIZJ().fromJson(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject), new TypeToken<Map<String, Object>>() { // from class: X.01lx
                    }.getType());
                    Intrinsics.checkNotNullExpressionValue(objFromJson, "{\n                LiveLi… typeToken)\n            }");
                    linkedHashMap = (Map) objFromJson;
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.lo.l.goo1.ui.goo39", "ojsbrocase", "java/lang/Exception", ProfileManager.VERSION);
                    linkedHashMap = new LinkedHashMap();
                }
                c2321541FnJ.onEvent("receiveNotificationInfo", CollectionsKt__CollectionsJVMKt.listOf(linkedHashMap));
            }
        }
    }

    @Subscribe
    public final void onReceiveWidgetRemoveEvent(C2340981GdZ event) {
        String str;
        String str2;
        String idStr;
        Intrinsics.checkNotNullParameter(event, "event");
        if (!Intrinsics.areEqual(event.LIZ, this.c)) {
            return;
        }
        Room roomLIZJ = C2340481Gcl.LIZJ(this.c);
        LiveLocalLifeMessage liveLocalLifeMessage = new LiveLocalLifeMessage();
        liveLocalLifeMessage.type = -1;
        C2341851Gey c2341851Gey = new C2341851Gey(event.LIZIZ, -1L, null, null, null, null, null, null, null, false);
        int i = event.LIZIZ;
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    str = "other";
                } else {
                    str = "shelf_change";
                }
            } else {
                str = "cancel";
            }
        } else {
            str = "explain";
        }
        c2341851Gey.LJIIJ = str;
        liveLocalLifeMessage.messageBody = c2341851Gey;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (this.k <= 0) {
            linkedHashMap.put("message_interval", "0");
            linkedHashMap.put("same_type_message_interval", "0");
        } else {
            String strValueOf = String.valueOf(SystemClock.elapsedRealtime() - this.k);
            linkedHashMap.put("message_interval", strValueOf);
            linkedHashMap.put("same_type_message_interval", strValueOf);
        }
        C2341851Gey c2341851Gey2 = liveLocalLifeMessage.messageBody;
        String str3 = "";
        if (c2341851Gey2 == null || (str2 = c2341851Gey2.LJIIJ) == null) {
            str2 = "";
        }
        linkedHashMap.put("refresh_reason", str2);
        this.k = SystemClock.elapsedRealtime();
        if (roomLIZJ != null && (idStr = roomLIZJ.getIdStr()) != null) {
            str3 = idStr;
        }
        C2340811GdI.LJFF(str3, liveLocalLifeMessage, linkedHashMap);
        wV(this, 1, 0, null, liveLocalLifeMessage, 14);
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0089  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0097  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00a5  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00b3  */
    /* JADX WARN: Type inference failed for: r0v35, types: [T extends android.view.View, android.view.View] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void uV(com.bytedance.locallife.live.goodsshelves.bean.LiveGoodsShelvesResponse r12) {
        /*
            Method dump skipped, instructions count: 240
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.locallife.live.goodsshelves.ui.GoodsShelvesContentFragment.uV(com.bytedance.locallife.live.goodsshelves.bean.LiveGoodsShelvesResponse):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:120:0x02da  */
    /* JADX WARN: Removed duplicated region for block: B:157:0x03cb  */
    @Override // androidx.fragment.app.Fragment
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onActivityCreated(android.os.Bundle r31) {
        /*
            Method dump skipped, instructions count: 984
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.locallife.live.goodsshelves.ui.GoodsShelvesContentFragment.onActivityCreated(android.os.Bundle):void");
    }

    @Override // androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        Window window;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        if (getParentFragment() instanceof DialogFragment) {
            Fragment parentFragment = getParentFragment();
            Intrinsics.checkNotNull(parentFragment, "null cannot be cast to non-null type androidx.fragment.app.DialogFragment");
            Dialog dialog = ((DialogFragment) parentFragment).getDialog();
            if (dialog != null && (window = dialog.getWindow()) != null && getView() != null) {
                C1917330zsu.LIZ(this, window, "live_shelf");
            }
        }
    }

    /* JADX WARN: Type inference failed for: r0v13, types: [com.bytedance.locallife.live.goodsshelves.ui.GoodsShelvesContentFragment$fragmentLifecycleListener$1] */
    /* JADX WARN: Type inference failed for: r0v14, types: [X.165T] */
    public GoodsShelvesContentFragment(String uniqueKey, LiveGoodsShelvesViewModel goodsShelvesViewModel) {
        AbstractC2342361Gfn goodsShelvesListFragment;
        Intrinsics.checkNotNullParameter(uniqueKey, "uniqueKey");
        Intrinsics.checkNotNullParameter(goodsShelvesViewModel, "goodsShelvesViewModel");
        this.c = uniqueKey;
        this.d = goodsShelvesViewModel;
        this.f = LazyKt__LazyJVMKt.lazy(new ALambdaS868S0100000_37(this, 194));
        this.j = -1L;
        this.k = -1L;
        this.p = LazyKt__LazyJVMKt.lazy(new ALambdaS882S0100000_51(this, 197));
        this.f8005t = LazyKt__LazyJVMKt.lazy(new ALambdaS882S0100000_51(this, 196));
        if (C5828028x.LIZ()) {
            goodsShelvesListFragment = new GoodsShelvesPagingFragment(uniqueKey);
        } else {
            goodsShelvesListFragment = new GoodsShelvesListFragment(uniqueKey);
        }
        this.u = goodsShelvesListFragment;
        this.w = new C2341901Gf3();
        this.A = new FragmentManager.FragmentLifecycleCallbacks() { // from class: com.bytedance.locallife.live.goodsshelves.ui.GoodsShelvesContentFragment$fragmentLifecycleListener$1
            @Override // androidx.fragment.app.FragmentManager.FragmentLifecycleCallbacks
            public final void onFragmentPaused(FragmentManager fm, Fragment f) {
                Intrinsics.checkNotNullParameter(fm, "fm");
                Intrinsics.checkNotNullParameter(f, "f");
                super.onFragmentPaused(fm, f);
                if (f instanceof GoodsShelvesDialogFragment) {
                    this.a.d.R = true;
                }
            }

            @Override // androidx.fragment.app.FragmentManager.FragmentLifecycleCallbacks
            public final void onFragmentDestroyed(FragmentManager fm, Fragment f) {
                boolean z;
                Intrinsics.checkNotNullParameter(fm, "fm");
                Intrinsics.checkNotNullParameter(f, "f");
                super.onFragmentDestroyed(fm, f);
                if (!(f instanceof GoodsShelvesDialogFragment)) {
                    List<Fragment> listXV = this.a.xV(fm);
                    if (listXV != null) {
                        ArrayList arrayList = new ArrayList();
                        for (Object obj : listXV) {
                            if ((obj instanceof AbsPopupFragment) || (obj instanceof AnnieXLiteFragment) || (obj instanceof LiveLocalLifeFullScreenLynxDialog)) {
                                arrayList.add(obj);
                            }
                        }
                        if (!arrayList.isEmpty()) {
                            return;
                        }
                    }
                    LiveGoodsShelvesViewModel liveGoodsShelvesViewModel = this.a.d;
                    if (liveGoodsShelvesViewModel.S > 0) {
                        return;
                    }
                    if (liveGoodsShelvesViewModel.T) {
                        liveGoodsShelvesViewModel.T = false;
                        z = true;
                    } else {
                        z = false;
                    }
                    if (liveGoodsShelvesViewModel.Q) {
                        liveGoodsShelvesViewModel.Q = false;
                    } else if (!z) {
                        return;
                    }
                    if (!liveGoodsShelvesViewModel.R && liveGoodsShelvesViewModel.U) {
                        liveGoodsShelvesViewModel.U = false;
                        liveGoodsShelvesViewModel.V.setValue(Boolean.TRUE);
                    }
                }
            }

            /* JADX WARN: Removed duplicated region for block: B:58:0x00f1  */
            /* JADX WARN: Removed duplicated region for block: B:65:0x0103  */
            @Override // androidx.fragment.app.FragmentManager.FragmentLifecycleCallbacks
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void onFragmentResumed(androidx.fragment.app.FragmentManager r13, androidx.fragment.app.Fragment r14) {
                /*
                    Method dump skipped, instructions count: 324
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: com.bytedance.locallife.live.goodsshelves.ui.GoodsShelvesContentFragment$fragmentLifecycleListener$1.onFragmentResumed(androidx.fragment.app.FragmentManager, androidx.fragment.app.Fragment):void");
            }
        };
        this.B = new InterfaceC20787516Fy() { // from class: X.165T
            @Override // X.InterfaceC20787516Fy
            public final void L8() {
            }

            @Override // X.InterfaceC20787516Fy
            public final void kd() {
            }

            @Override // X.InterfaceC20787516Fy
            public final void BJ() {
                this.a.onJoinMemberStatusChangeEvent();
            }

            @Override // X.InterfaceC20787516Fy
            public void onImShareDialogEvent(boolean z) {
                C096R.onImShareDialogEvent(this, z);
            }

            @Override // X.InterfaceC20787516Fy
            public final void bK(String url) {
                Intrinsics.checkNotNullParameter(url, "url");
            }

            @Override // X.InterfaceC20787516Fy
            public final void wn(C1001440c3f event) {
                Intrinsics.checkNotNullParameter(event, "event");
            }

            @Override // X.InterfaceC20787516Fy
            public void onPoiComboCollectEvent(String str, String str2) {
                C096R.onPoiComboCollectEvent(this, str, str2);
            }

            @Override // X.InterfaceC20787516Fy
            public void onJsEvent(String eventName, JSONObject params) {
                Intrinsics.checkNotNullParameter(eventName, "eventName");
                Intrinsics.checkNotNullParameter(params, "params");
                C096R.onJsEvent(this, eventName, params);
                this.a.onJsBroadCastEvent(params);
            }

            @Override // X.InterfaceC20787516Fy
            public void onAwemeVideoEvent(int i, String str, Object obj) {
                C096R.onAwemeVideoEvent(this, i, str, obj);
            }

            @Override // X.InterfaceC20787516Fy
            public void onCollectEvent(String str, int i, boolean z, boolean z2, String str2, int i2) {
                C096R.onCollectEvent(this, str, i, z, z2, str2, i2);
            }
        };
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v21, types: [X.1Gg5] */
    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) throws Throwable {
        ViewGroup viewGroup2;
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        View view = this.v;
        if (view == null) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d2d20, viewGroup, false);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflater.inflate(R.layou…s_list, container, false)");
            this.v = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
            if ((viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate instanceof FrameLayout) && (viewGroup2 = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate) != null) {
                View loadingView = getLoadingView();
                FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
                layoutParams.gravity = 17;
                viewGroup2.addView(loadingView, layoutParams);
            }
            this.n = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.pi6);
            this.o = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.fw6);
            this.r = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.lwo);
            this.q = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id._0wd_res_0x7f0aaefd);
            this.s = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.b44);
            this.u.BV(new InterfaceC2342691GgK() { // from class: X.1Gg5
                @Override // X.InterfaceC2342691GgK
                public final void onScrollStateChanged(int i) {
                    C2342321Gfj c2342321Gfj;
                    ViewGroup viewGroup3;
                    if (i == 0 && (viewGroup3 = (c2342321Gfj = (C2342321Gfj) this.LIZ.f8005t.getValue()).LJ) != null && ViewExtensionsKt.isVisibile(viewGroup3) && c2342321Gfj.LJI != 1) {
                        c2342321Gfj.LJI = 1;
                        Animation animation = c2342321Gfj.LJII;
                        if (animation != null) {
                            viewGroup3.startAnimation(animation);
                        }
                    }
                }

                @Override // X.InterfaceC2342691GgK
                public final void onScrolled(int i) {
                    C2342321Gfj c2342321Gfj;
                    ViewGroup viewGroup3;
                    if (i != 0 && (viewGroup3 = (c2342321Gfj = (C2342321Gfj) this.LIZ.f8005t.getValue()).LJ) != null && ViewExtensionsKt.isVisibile(viewGroup3) && c2342321Gfj.LJI != 2) {
                        c2342321Gfj.LJI = 2;
                        Animation animation = c2342321Gfj.LJIIIIZZ;
                        if (animation != null) {
                            viewGroup3.startAnimation(animation);
                        }
                    }
                }
            });
            this.d.p.setValue(new WeakReference<>(this.q));
        } else {
            C2321321Fmx.LIZ(view);
        }
        View view2 = this.v;
        Intrinsics.checkNotNull(view2);
        return view2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:124:0x01fe  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x024d  */
    /* JADX WARN: Removed duplicated region for block: B:160:0x0295  */
    /* JADX WARN: Removed duplicated region for block: B:164:0x029e  */
    /* JADX WARN: Removed duplicated region for block: B:167:0x02af  */
    /* JADX WARN: Removed duplicated region for block: B:170:0x02dc  */
    /* JADX WARN: Removed duplicated region for block: B:173:0x02e6  */
    /* JADX WARN: Removed duplicated region for block: B:184:0x0305  */
    /* JADX WARN: Removed duplicated region for block: B:196:0x0323  */
    /* JADX WARN: Removed duplicated region for block: B:200:0x039e  */
    /* JADX WARN: Removed duplicated region for block: B:201:0x03a1  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x016f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void wV(com.bytedance.locallife.live.goodsshelves.ui.GoodsShelvesContentFragment r25, final int r26, int r27, java.util.Map r28, com.bytedance.locallife.live.message.LiveLocalLifeMessage r29, int r30) {
        /*
            Method dump skipped, instructions count: 933
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.locallife.live.goodsshelves.ui.GoodsShelvesContentFragment.wV(com.bytedance.locallife.live.goodsshelves.ui.GoodsShelvesContentFragment, int, int, java.util.Map, com.bytedance.locallife.live.message.LiveLocalLifeMessage, int):void");
    }
}
