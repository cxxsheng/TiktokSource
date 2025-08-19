package com.ss.android.ugc.aweme.live.goodsshelves.ui;

import X.AbstractC1510460pIf;
import X.AbstractC1510540pIn;
import X.AbstractC2342511Gg2;
import X.C010K;
import X.C01JR;
import X.C1002310c54;
import X.C1015870cQw;
import X.C1905980zab;
import X.C1907590zdC;
import X.C1FZO;
import X.C1GAC;
import X.C1GS9;
import X.C20224513y4;
import X.C20300514Oq;
import X.C21285618Bn;
import X.C2204708de;
import X.C2236861Ca1;
import X.C2238841CdD;
import X.C2279608pj;
import X.C2321471FnC;
import X.C2321491FnE;
import X.C2340441Gch;
import X.C2340821GdJ;
import X.C2340991Gda;
import X.C2341731Gem;
import X.C2341811Geu;
import X.C2341861Gez;
import X.C2341911Gf4;
import X.C2342051GfI;
import X.C2342271Gfe;
import X.C2342331Gfk;
import X.C2342481Gfz;
import X.C2343671Ghu;
import X.C3290019h;
import X.C779302uK;
import X.C800110VKc;
import X.C857530Xdk;
import X.C895903Vi;
import X.InterfaceC1511440pKF;
import X.InterfaceC2342701GgL;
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
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.paging.PagedList;
import com.GlobalProxyLancet;
import com.bytedance.android.anniex.lite.AnnieXLiteFragment;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.depend.model.live.RoomLifeGrouponInfo;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.bullet.service.popup.ui.AbsPopupFragment;
import com.bytedance.ies.ugc.aweme.fmp.core.FmpCallback;
import com.bytedance.ies.ugc.aweme.fmp.core.diff.DiffResult;
import com.bytedance.ies.ugc.aweme.poi.toolkit.fps.FpsKit;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scalpel.scenemanager.core.SceneInterface;
import com.coremedia.iso.boxes.UserBox;
import com.google.gson.reflect.TypeToken;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.live.dsl.shelf.LiveLocalLifeShelfDSLEngine;
import com.ss.android.ugc.aweme.live.goodsshelves.bean.ClassifyTabData;
import com.ss.android.ugc.aweme.live.goodsshelves.bean.LiveGoodsShelvesCard;
import com.ss.android.ugc.aweme.live.goodsshelves.bean.LiveGoodsShelvesResponse;
import com.ss.android.ugc.aweme.live.goodsshelves.bean.LynxTopbarData;
import com.ss.android.ugc.aweme.live.goodsshelves.bean.NewTopBarData;
import com.ss.android.ugc.aweme.live.goodsshelves.bean.Tab;
import com.ss.android.ugc.aweme.live.goodsshelves.repository.GoodsShelvesRepository;
import com.ss.android.ugc.aweme.live.goodsshelves.topbar.creator.LynxTopBarCreator;
import com.ss.android.ugc.aweme.live.goodsshelves.ui.GoodsShelvesContentFragment;
import com.ss.android.ugc.aweme.live.goodsshelves.ui.GoodsShelvesDialogFragment;
import com.ss.android.ugc.aweme.live.goodsshelves.viewmodel.LiveGoodsShelvesViewModel;
import com.ss.android.ugc.aweme.live.lynx.LiveLocalLifeFullScreenLynxDialog;
import com.ss.android.ugc.aweme.live.message.LiveLocalLifeMessage;
import com.ss.android.ugc.aweme.live.model.LiveLocalLifeRoomInfo;
import com.ss.android.ugc.aweme.live.msgcenter.MsgCenter;
import com.ss.android.ugc.aweme.live.util.LiveLocalLifeUtil;
import com.ss.android.ugc.aweme.live.viewmodel.LiveLocalLifeViewModel;
import com.ss.android.ugc.aweme.location.SimpleLocationHelper;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.utils.GsonProvider;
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
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.ReplaceWith;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.AFLambdaS300S0000000_4;
import kotlin.jvm.internal.ALambdaS882S0100000_51;
import kotlin.jvm.internal.ALambdaS888S0100000_4;
import kotlin.jvm.internal.ALambdaS915S0100000_31;
import kotlin.jvm.internal.ALambdaS935S0100000_51;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;

/* loaded from: classes48.dex */
public final class GoodsShelvesContentFragment extends Fragment implements SceneInterface {
    public static final /* synthetic */ int B = 0;
    public final GoodsShelvesContentFragment$fragmentLifecycleListener$1 A;
    public final String c;
    public final LiveGoodsShelvesViewModel d;
    public String e;
    public final Lazy f;
    public C1907590zdC g;
    public Boolean h;
    public long j;
    public long k;
    public boolean l;

    /* renamed from: m, reason: collision with root package name */
    public LiveGoodsShelvesResponse f11039m;
    public LinearLayout n;
    public TextView o;
    public final Lazy p;
    public LinearLayout q;
    public FrameLayout r;
    public FrameLayout s;

    /* renamed from: t, reason: collision with root package name */
    public final Lazy f11040t;
    public final AbstractC2342511Gg2 u;
    public View v;
    public final C2341911Gf4 w;
    public C1GS9 x;
    public int y;
    public long z;

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/live/goodsshelves/ui/GoodsShelvesContentFragment";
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

    public final C2204708de zV() {
        return (C2204708de) this.p.getValue();
    }

    @Override // androidx.fragment.app.Fragment
    public final void onPause() throws NoSuchMethodException, SecurityException {
        long j;
        LiveGoodsShelvesViewModel liveGoodsShelvesViewModelDl1;
        super.onPause();
        if (Intrinsics.areEqual(this.d.j.getValue(), Boolean.FALSE)) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            LiveLocalLifeViewModel liveLocalLifeViewModelLIZ = C857530Xdk.LIZ(this.c);
            if (liveLocalLifeViewModelLIZ != null && (liveGoodsShelvesViewModelDl1 = liveLocalLifeViewModelLIZ.dl1(C1GAC.LIZ(this.x))) != null) {
                j = liveGoodsShelvesViewModelDl1.r;
            } else {
                j = 0;
            }
            C2342271Gfe.LJ(jCurrentTimeMillis - j, "others", this.d.B);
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
        if (C3290019h.LIZ()) {
            LiveGoodsShelvesResponse liveGoodsShelvesResponse = this.f11039m;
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
            LiveGoodsShelvesResponse liveGoodsShelvesResponse2 = this.f11039m;
            if (liveGoodsShelvesResponse2 == null) {
                return 0;
            }
            return liveGoodsShelvesResponse2.getTotal();
        }
        LiveGoodsShelvesResponse liveGoodsShelvesResponse3 = this.f11039m;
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
            LiveGoodsShelvesResponse liveGoodsShelvesResponse = this.f11039m;
            if (liveGoodsShelvesResponse != null && liveGoodsShelvesResponse.getLive_room_type() == 0) {
                return;
            }
            if (!C010K.LIZ()) {
                C2204708de c2204708deZV = zV();
                c2204708deZV.getClass();
                if ((SimpleLocationHelper.Companion.isLocationEnabled() && !c2204708deZV.LJ) || ((liveLocalLifeViewModelLIZ = C857530Xdk.LIZ(this.c)) != null && liveLocalLifeViewModelLIZ.C)) {
                    LiveLocalLifeViewModel liveLocalLifeViewModelLIZ2 = C857530Xdk.LIZ(this.c);
                    if (liveLocalLifeViewModelLIZ2 != null) {
                        liveLocalLifeViewModelLIZ2.C = false;
                    }
                    wV(this, 1, 0, null, null, 30);
                }
            }
            C2204708de c2204708deZV2 = zV();
            boolean z = c2204708deZV2.LJ;
            SimpleLocationHelper.Companion companion = SimpleLocationHelper.Companion;
            if (z != companion.isLocationEnabled()) {
                c2204708deZV2.LJ = companion.isLocationEnabled();
                MsgCenter msgCenter = MsgCenter.a;
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                linkedHashMap.put("has_permission", Boolean.valueOf(c2204708deZV2.LJ));
                msgCenter.LJFF(new C2236861Ca1("event_lls_live_location_permission_change", linkedHashMap, null, 4));
            }
            LynxTopBarCreator lynxTopBarCreator = zV().LIZ;
            lynxTopBarCreator.getClass();
            C2321491FnE c2321491FnE = (C2321491FnE) lynxTopBarCreator.LIZ;
            if (c2321491FnE != null) {
                c2321491FnE.onEvent("shelfTopbarResume", null);
            }
            if (getParentFragment() instanceof GoodsShelvesDialogFragment) {
                Fragment parentFragment = getParentFragment();
                Intrinsics.checkNotNull(parentFragment, "null cannot be cast to non-null type com.ss.android.ugc.aweme.live.goodsshelves.ui.GoodsShelvesDialogFragment");
                C2321491FnE c2321491FnE2 = ((GoodsShelvesDialogFragment) parentFragment).getTopBrandLynxViewManager().LJI;
                if (c2321491FnE2 != null) {
                    c2321491FnE2.onEvent("shelfTopbarResume", null);
                }
            }
        }
        this.d.z = C1015870cQw.LJFF(this);
        LiveGoodsShelvesViewModel liveGoodsShelvesViewModel = this.d;
        C1GS9 c1gs9 = this.x;
        if (c1gs9 == null) {
            c1gs9 = new C1GS9();
        }
        liveGoodsShelvesViewModel.Zk1(c1gs9);
    }

    @Override // androidx.fragment.app.Fragment
    public final void onDestroy() {
        C2321471FnC c2321471FnCHl1;
        C2321471FnC c2321471FnCHl12;
        FragmentActivity fragmentActivityLIZIZ;
        FragmentManager supportFragmentManager;
        super.onDestroy();
        LiveLocalLifeViewModel liveLocalLifeViewModelLIZ = C857530Xdk.LIZ(this.c);
        if (liveLocalLifeViewModelLIZ == null || !liveLocalLifeViewModelLIZ.il1().isAlwaysPinV2()) {
            AV("livehead_info_json");
            AV("pin_cards");
        }
        LiveLocalLifeViewModel liveLocalLifeViewModelLIZ2 = C857530Xdk.LIZ(this.c);
        if (liveLocalLifeViewModelLIZ2 != null) {
            Number key = C1GAC.LIZ(this.x);
            Intrinsics.checkNotNullParameter(key, "key");
            liveLocalLifeViewModelLIZ2.c.remove(key);
        }
        C1907590zdC c1907590zdC = this.g;
        if (c1907590zdC != null) {
            c1907590zdC.LIZJ();
        }
        EventBusWrapper.unregister(this);
        C2341911Gf4 c2341911Gf4 = this.w;
        c2341911Gf4.LIZ = null;
        c2341911Gf4.LIZIZ = null;
        MsgCenter msgCenter = MsgCenter.a;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("live_life_shelf_data_source_");
        sb.append(C1GAC.LIZ(this.x));
        String dataSourceName = StringBuilderCache.release(sb);
        Intrinsics.checkNotNullParameter(dataSourceName, "dataSourceName");
        if (!Intrinsics.areEqual(dataSourceName, "common_data_source")) {
            MsgCenter.c.a.remove(dataSourceName);
        }
        ((C2342331Gfk) this.f11040t.getValue()).LIZ();
        LiveLocalLifeViewModel liveLocalLifeViewModelLIZ3 = C857530Xdk.LIZ(this.c);
        if (liveLocalLifeViewModelLIZ3 != null) {
            liveLocalLifeViewModelLIZ3.Zk1();
        }
        LiveLocalLifeViewModel liveLocalLifeViewModelLIZ4 = C857530Xdk.LIZ(this.c);
        if (liveLocalLifeViewModelLIZ4 != null) {
            liveLocalLifeViewModelLIZ4.L = null;
        }
        T t2 = zV().LIZ.LIZ;
        if (t2 != 0) {
            C1FZO.LIZ(t2);
        }
        FragmentTransaction fragmentTransactionBeginTransaction = getChildFragmentManager().beginTransaction();
        fragmentTransactionBeginTransaction.remove(this.u);
        fragmentTransactionBeginTransaction.commitAllowingStateLoss();
        if (C010K.LIZ() && (fragmentActivityLIZIZ = C21285618Bn.LIZIZ()) != null && (supportFragmentManager = fragmentActivityLIZIZ.getSupportFragmentManager()) != null) {
            supportFragmentManager.unregisterFragmentLifecycleCallbacks(this.A);
        }
        this.h = null;
        this.j = -1L;
        this.l = false;
        this.y = 0;
        this.e = null;
        this.g = null;
        this.f11039m = null;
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
        Iterator<T> it2 = liveGoodsShelvesViewModel.fl1().iterator();
        while (it2.hasNext()) {
            C2340441Gch.LIZLLL((String) it2.next());
        }
        liveGoodsShelvesViewModel.fl1().clear();
        LiveLocalLifeShelfDSLEngine liveLocalLifeShelfDSLEngine = liveGoodsShelvesViewModel.F;
        liveLocalLifeShelfDSLEngine.getClass();
        if (C01JR.LIZ()) {
            C2321491FnE c2321491FnE = liveLocalLifeShelfDSLEngine.LIZIZ;
            if (c2321491FnE != null) {
                List<AbstractC1510460pIf> list = c2321491FnE.l;
                if (list != null) {
                    list.clear();
                }
                List<AbstractC1510540pIn> list2 = c2321491FnE.k;
                if (list2 != null) {
                    list2.clear();
                }
                Iterator<InterfaceC1511440pKF> it3 = liveLocalLifeShelfDSLEngine.LJIIL.iterator();
                boolean z = true;
                while (it3.hasNext()) {
                    if (it3.next().LIZIZ()) {
                        z = false;
                    }
                }
                if (z) {
                    LiveLocalLifeViewModel liveLocalLifeViewModelLIZ5 = C857530Xdk.LIZ(liveLocalLifeShelfDSLEngine.LIZ.a);
                    if (liveLocalLifeViewModelLIZ5 != null && (c2321471FnCHl12 = liveLocalLifeViewModelLIZ5.hl1()) != null) {
                        if (C3290019h.LIZ()) {
                            C20224513y4.LIZ(c2321491FnE, c2321471FnCHl12.LJFF);
                        } else {
                            c2321471FnCHl12.LIZJ.add(c2321491FnE);
                        }
                    }
                } else {
                    LiveLocalLifeViewModel liveLocalLifeViewModelLIZ6 = C857530Xdk.LIZ(liveLocalLifeShelfDSLEngine.LIZ.a);
                    if (liveLocalLifeViewModelLIZ6 != null && (c2321471FnCHl1 = liveLocalLifeViewModelLIZ6.hl1()) != null) {
                        Context context = c2321491FnE.getContext();
                        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                        c2321471FnCHl1.LJFF(context);
                    }
                    c2321491FnE.LIZLLL();
                }
            }
            liveLocalLifeShelfDSLEngine.LIZLLL = false;
            ((LinkedHashMap) liveLocalLifeShelfDSLEngine.LJIILIIL).clear();
            liveLocalLifeShelfDSLEngine.LJIIL.clear();
        }
        liveGoodsShelvesViewModel.bl1().clear();
        ((ArrayList) liveGoodsShelvesViewModel.v).clear();
        liveGoodsShelvesViewModel.r = 0L;
        liveGoodsShelvesViewModel.ml1(0L);
        liveGoodsShelvesViewModel.f11052t = 0L;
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
        liveGoodsShelvesViewModel.f11051m = new MutableLiveData<>();
        liveGoodsShelvesViewModel.n = new MutableLiveData<>();
        liveGoodsShelvesViewModel.o = new MutableLiveData<>();
        liveGoodsShelvesViewModel.p = new MutableLiveData<>();
        liveGoodsShelvesViewModel.q = new MutableLiveData<>(new LinkedHashSet());
        liveGoodsShelvesViewModel.Q = false;
        liveGoodsShelvesViewModel.R = false;
        liveGoodsShelvesViewModel.U = false;
        liveGoodsShelvesViewModel.V.setValue(bool);
        if (C3290019h.LIZ()) {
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
            C2341731Gem dataReceiver = goodsShelvesRepository.LJIIJJI;
            liveLocalLifeShelfDSLEngine2.getClass();
            Intrinsics.checkNotNullParameter(dataReceiver, "dataReceiver");
            if (C01JR.LIZ()) {
                liveLocalLifeShelfDSLEngine2.LJIIL.remove(dataReceiver);
            }
            ((LinkedHashMap) goodsShelvesRepository.LJFF).clear();
        }
    }

    public final void AV(String str) {
        MsgCenter.a.LJFF(new C2236861Ca1("live_life_set_data", MapsKt__MapsKt.mutableMapOf(TuplesKt.to("data", ""), TuplesKt.to("data_name", str), TuplesKt.to("data_source_name", "locallife_live_env_params_data_source")), null, 4));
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

    public final void setCouponMigrationInfo(C1GS9 c1gs9) {
        this.x = c1gs9;
        this.u.setCouponMigrationInfo(c1gs9);
        MsgCenter msgCenter = MsgCenter.a;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("live_life_shelf_data_source_");
        sb.append(C1GAC.LIZ(c1gs9));
        String dataSourceName = StringBuilderCache.release(sb);
        C2341911Gf4 dataSource = this.w;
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
        String str2 = C2342051GfI.LIZ;
        if (!z && (str2 == null || str2.length() == 0)) {
            return;
        }
        if (z) {
            string = UUID.randomUUID().toString();
            str2 = string;
        } else {
            string = null;
        }
        C2342051GfI.LIZ = string;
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
        C1GS9 c1gs9 = this.x;
        if (c1gs9 == null || (obj = c1gs9.LIZIZ) == null) {
            obj = 1;
        }
        linkedHashMap.put("page_type", obj);
        MsgCenter.a.LJFF(new C2236861Ca1("live_life_shelf_life_cycle", linkedHashMap, null, 4));
    }

    @Override // androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        FragmentManager supportFragmentManager;
        super.onCreate(bundle);
        this.z = SystemClock.elapsedRealtime();
        LiveLocalLifeViewModel liveLocalLifeViewModelLIZ = C857530Xdk.LIZ(this.c);
        if (liveLocalLifeViewModelLIZ != null) {
            Number key = C1GAC.LIZ(this.x);
            LiveGoodsShelvesViewModel viewModel = this.d;
            Intrinsics.checkNotNullParameter(key, "key");
            Intrinsics.checkNotNullParameter(viewModel, "viewModel");
            liveLocalLifeViewModelLIZ.c.put(key, viewModel);
        }
        if (C010K.LIZ()) {
            this.d.V.observe(this, new C2279608pj(new ALambdaS935S0100000_51(this, 224)));
            FragmentActivity fragmentActivityLIZIZ = C21285618Bn.LIZIZ();
            if (fragmentActivityLIZIZ != null && (supportFragmentManager = fragmentActivityLIZIZ.getSupportFragmentManager()) != null) {
                supportFragmentManager.registerFragmentLifecycleCallbacks(this.A, false);
            }
        }
        Bundle arguments = getArguments();
        if (arguments != null) {
            this.e = arguments.getString("anchorId");
        }
        EventBusWrapper.register(this);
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
            C2321491FnE c2321491FnE = (C2321491FnE) lynxTopBarCreator.LIZ;
            if (c2321491FnE != null) {
                c2321491FnE.onEvent("shelfTopbarResume", null);
            }
            if (getParentFragment() instanceof GoodsShelvesDialogFragment) {
                Fragment parentFragment = getParentFragment();
                Intrinsics.checkNotNull(parentFragment, "null cannot be cast to non-null type com.ss.android.ugc.aweme.live.goodsshelves.ui.GoodsShelvesDialogFragment");
                C2321491FnE c2321491FnE2 = ((GoodsShelvesDialogFragment) parentFragment).getTopBrandLynxViewManager().LJI;
                if (c2321491FnE2 != null) {
                    c2321491FnE2.onEvent("shelfTopbarResume", null);
                    return;
                }
                return;
            }
            return;
        }
        this.h = Boolean.TRUE;
    }

    @Subscribe
    public final void onJoinMemberStatusChangeEvent(C779302uK event) {
        Intrinsics.checkNotNullParameter(event, "event");
        LiveLocalLifeViewModel liveLocalLifeViewModelLIZ = C857530Xdk.LIZ(this.c);
        if (liveLocalLifeViewModelLIZ != null && liveLocalLifeViewModelLIZ.l) {
            return;
        }
        LiveLocalLifeMessage liveLocalLifeMessage = new LiveLocalLifeMessage();
        liveLocalLifeMessage.type = -1;
        C2341861Gez c2341861Gez = new C2341861Gez(-1, -1L, null, null, null, null, null, null, null, false);
        c2341861Gez.LJIIJ = "member_status_changed";
        liveLocalLifeMessage.messageBody = c2341861Gez;
        wV(this, 1, 0, null, liveLocalLifeMessage, 14);
    }

    @Subscribe
    public final void onJsBroadCastEvent(C895903Vi event) {
        Set<C2321491FnE> set;
        Object linkedHashMap;
        Intrinsics.checkNotNullParameter(event, "event");
        LiveLocalLifeViewModel liveLocalLifeViewModelLIZ = C857530Xdk.LIZ(this.c);
        if (liveLocalLifeViewModelLIZ != null && (set = (Set) liveLocalLifeViewModelLIZ.x.getValue()) != null) {
            for (C2321491FnE c2321491FnE : set) {
                try {
                    Object objFromJson = GsonProvider.CC.get().getGson().fromJson(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(event.LIZIZ), new TypeToken<Map<String, Object>>() { // from class: X.01o2
                    }.getType());
                    Intrinsics.checkNotNull(objFromJson);
                    linkedHashMap = (Map) objFromJson;
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.l.goo1.ui.goo39", "ojsbrocase", "java/lang/Exception", ProfileManager.VERSION);
                    linkedHashMap = new LinkedHashMap();
                }
                c2321491FnE.onEvent("receiveNotificationInfo", CollectionsKt__CollectionsJVMKt.listOf(linkedHashMap));
            }
        }
    }

    @Subscribe
    public final void onReceiveWidgetRemoveEvent(C2340991Gda event) {
        String str;
        String str2;
        String idStr;
        Intrinsics.checkNotNullParameter(event, "event");
        if (!Intrinsics.areEqual(event.LIZ, this.c)) {
            return;
        }
        Room roomLIZLLL = LiveLocalLifeUtil.LIZLLL(this.c);
        LiveLocalLifeMessage liveLocalLifeMessage = new LiveLocalLifeMessage();
        liveLocalLifeMessage.type = -1;
        C2341861Gez c2341861Gez = new C2341861Gez(event.LIZIZ, -1L, null, null, null, null, null, null, null, false);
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
        c2341861Gez.LJIIJ = str;
        liveLocalLifeMessage.messageBody = c2341861Gez;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (this.k <= 0) {
            linkedHashMap.put("message_interval", "0");
            linkedHashMap.put("same_type_message_interval", "0");
        } else {
            String strValueOf = String.valueOf(SystemClock.elapsedRealtime() - this.k);
            linkedHashMap.put("message_interval", strValueOf);
            linkedHashMap.put("same_type_message_interval", strValueOf);
        }
        C2341861Gez c2341861Gez2 = liveLocalLifeMessage.messageBody;
        String str3 = "";
        if (c2341861Gez2 == null || (str2 = c2341861Gez2.LJIIJ) == null) {
            str2 = "";
        }
        linkedHashMap.put("refresh_reason", str2);
        this.k = SystemClock.elapsedRealtime();
        if (roomLIZLLL != null && (idStr = roomLIZLLL.getIdStr()) != null) {
            str3 = idStr;
        }
        C2340821GdJ.LJFF(str3, liveLocalLifeMessage, linkedHashMap);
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
    public final void uV(com.ss.android.ugc.aweme.live.goodsshelves.bean.LiveGoodsShelvesResponse r12) {
        /*
            Method dump skipped, instructions count: 238
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.live.goodsshelves.ui.GoodsShelvesContentFragment.uV(com.ss.android.ugc.aweme.live.goodsshelves.bean.LiveGoodsShelvesResponse):void");
    }

    @Override // androidx.fragment.app.Fragment
    public final void onActivityCreated(Bundle bundle) {
        boolean z;
        String str;
        Window window;
        super.onActivityCreated(bundle);
        if (isAdded()) {
            FragmentTransaction fragmentTransactionBeginTransaction = getChildFragmentManager().beginTransaction();
            fragmentTransactionBeginTransaction.add(R.id.lwo, this.u, "live_goods_shelves_list_fragment");
            fragmentTransactionBeginTransaction.commitAllowingStateLoss();
        }
        this.d.d.observe(this, new C2279608pj(new ALambdaS888S0100000_4(this, 310)));
        Bundle arguments = getArguments();
        final boolean z2 = false;
        if (arguments != null) {
            z = arguments.getBoolean("auto_open_shelf", false);
        } else {
            z = false;
        }
        C1GS9 c1gs9 = this.x;
        if (c1gs9 != null) {
            str = c1gs9.LIZ;
        } else {
            str = null;
        }
        if (Intrinsics.areEqual(str, "icon") && !z) {
            this.d.cl1();
        }
        LiveData<PagedList<C2342481Gfz>> liveData = this.d.H;
        if (liveData != null) {
            liveData.observe(this, new C2279608pj(new ALambdaS935S0100000_51(this, 216)));
        }
        this.d.I.observe(this, new C2279608pj(new ALambdaS935S0100000_51(this, 217)));
        this.d.b.observe(this, new C2279608pj(new ALambdaS935S0100000_51(this, 218)));
        this.d.e.observe(this, new C2279608pj(new ALambdaS935S0100000_51(this, 219)));
        this.d.f.observe(this, new C2279608pj(new ALambdaS935S0100000_51(this, 220)));
        this.d.g.observe(this, new C2279608pj(new ALambdaS935S0100000_51(this, 221)));
        this.d.i.observe(this, new C2279608pj(new ALambdaS935S0100000_51(this, 222)));
        this.d.f11051m.observe(this, new C2279608pj(new ALambdaS935S0100000_51(this, 223)));
        this.d.n.observe(this, new C2279608pj(new ALambdaS935S0100000_51(this, 215)));
        this.d.k.observe(this, new C2279608pj(new ALambdaS915S0100000_31(this, 180)));
        C2238841CdD.LIZ(new C20300514Oq("live_life_shelf_show"));
        BV(true);
        if (getParentFragment() instanceof DialogFragment) {
            Fragment parentFragment = getParentFragment();
            Intrinsics.checkNotNull(parentFragment, "null cannot be cast to non-null type androidx.fragment.app.DialogFragment");
            Dialog dialog = ((DialogFragment) parentFragment).getDialog();
            if (dialog != null && (window = dialog.getWindow()) != null && getView() != null) {
                View viewRequireView = requireView();
                Intrinsics.checkNotNullExpressionValue(viewRequireView, "requireView(...)");
                this.g = new C1907590zdC("live_shelf", viewRequireView, window, this.z, 0, 0.0f, false, null, false, 2032);
                C2343671Ghu c2343671Ghu = (C2343671Ghu) SettingsManager.getInstance().getValueSafely("live_local_life_settings", C2343671Ghu.class, null);
                if (c2343671Ghu == null || c2343671Ghu.LJJIJ() == 1) {
                    z2 = true;
                }
                C1907590zdC c1907590zdC = this.g;
                if (c1907590zdC != null) {
                    c1907590zdC.LIZ(new FmpCallback() { // from class: X.1GfK
                        @Override // com.bytedance.ies.ugc.aweme.fmp.core.FmpCallback
                        public final boolean canStartCalculate() {
                            LiveGoodsShelvesResponse liveGoodsShelvesResponse = this.LIZ.f11039m;
                            if (liveGoodsShelvesResponse != null) {
                                Intrinsics.checkNotNull(liveGoodsShelvesResponse);
                                if (liveGoodsShelvesResponse.getStatus_code() == 0) {
                                    return true;
                                }
                                return false;
                            }
                            return false;
                        }

                        @Override // com.bytedance.ies.ugc.aweme.fmp.core.FmpCallback
                        public final String getViewGroupName(View view) {
                            return FmpCallback.DefaultImpls.getViewGroupName(this, view);
                        }

                        @Override // com.bytedance.ies.ugc.aweme.fmp.core.FmpCallback
                        @Deprecated(level = DeprecationLevel.WARNING, message = "not recommend", replaceWith = @ReplaceWith(expression = "View#setTag(R.id.poi_dynamic_fmp_invalid_view_mark,true)", imports = {}))
                        public final boolean isViewValid(View view) {
                            return FmpCallback.DefaultImpls.isViewValid(this, view);
                        }

                        @Override // com.bytedance.ies.ugc.aweme.fmp.core.FmpCallback
                        public final boolean needCalculateCardFmp(View targetCard) {
                            Intrinsics.checkNotNullParameter(targetCard, "targetCard");
                            if (z2 && Intrinsics.areEqual(targetCard.getTag(), "view_type_lynx_topbar")) {
                                return true;
                            }
                            return false;
                        }

                        @Override // com.bytedance.ies.ugc.aweme.fmp.core.FmpCallback
                        public final void onFmpResult(FmpCallback.Type type, long j, long j2, FmpCallback.Metrics metrics) {
                            long j3;
                            Object obj;
                            String str2;
                            String str3;
                            Object obj2;
                            Object obj3;
                            Object obj4;
                            C2321491FnE c2321491FnE;
                            InterfaceC2341271Ge2 interfaceC2341271Ge2;
                            GoodsShelvesDialogFragment goodsShelvesDialogFragment;
                            Intrinsics.checkNotNullParameter(type, "type");
                            Intrinsics.checkNotNullParameter(metrics, "metrics");
                            if (this.LIZ.getParentFragment() instanceof GoodsShelvesDialogFragment) {
                                Fragment parentFragment2 = this.LIZ.getParentFragment();
                                if ((parentFragment2 instanceof GoodsShelvesDialogFragment) && (goodsShelvesDialogFragment = (GoodsShelvesDialogFragment) parentFragment2) != null) {
                                    goodsShelvesDialogFragment.setHasRendered(true);
                                }
                            }
                            GoodsShelvesContentFragment goodsShelvesContentFragment = this.LIZ;
                            if (goodsShelvesContentFragment.y == 0) {
                                long j4 = j2 - goodsShelvesContentFragment.d.s;
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append(" fmp ");
                                sb.append(j);
                                sb.append(" render ");
                                sb.append(j4);
                                ALog.i("GoodsShelvesContentFragment", StringBuilderCache.release(sb));
                                Boolean bool = this.LIZ.h;
                                Boolean bool2 = Boolean.TRUE;
                                if (Intrinsics.areEqual(bool, bool2)) {
                                    j3 = j;
                                } else {
                                    j3 = this.LIZ.j;
                                }
                                long j5 = metrics.LIZIZ;
                                GoodsShelvesContentFragment goodsShelvesContentFragment2 = this.LIZ;
                                Boolean bool3 = goodsShelvesContentFragment2.h;
                                String str4 = ProfileManager.VERSION;
                                if (bool3 == null) {
                                    obj = "0";
                                } else {
                                    obj = ProfileManager.VERSION;
                                }
                                C1GS9 c1gs92 = goodsShelvesContentFragment2.x;
                                if (c1gs92 != null) {
                                    str2 = c1gs92.LIZ;
                                } else {
                                    str2 = null;
                                }
                                Boolean boolValueOf = Boolean.valueOf(goodsShelvesContentFragment2.d.y);
                                GoodsShelvesContentFragment goodsShelvesContentFragment3 = this.LIZ;
                                LiveGoodsShelvesViewModel liveGoodsShelvesViewModel = goodsShelvesContentFragment3.d;
                                String dataCacheType = liveGoodsShelvesViewModel.E;
                                C2342251Gfc c2342251Gfc = liveGoodsShelvesViewModel.B;
                                C1GS9 c1gs93 = goodsShelvesContentFragment3.x;
                                if (c1gs93 != null) {
                                    str3 = c1gs93.LIZLLL;
                                } else {
                                    str3 = null;
                                }
                                String fmpResult = String.valueOf(type.ordinal());
                                Pair[] pairArr = new Pair[5];
                                pairArr[0] = TuplesKt.to("is_open_goods_detail", obj);
                                pairArr[1] = TuplesKt.to("shelf_cover_duration", String.valueOf(j3));
                                pairArr[2] = TuplesKt.to("fmp_calculate_count", String.valueOf(j5));
                                pairArr[3] = TuplesKt.to("goods_num", String.valueOf(this.LIZ.vV()));
                                LiveLocalLifeViewModel liveLocalLifeViewModelLIZ = C857530Xdk.LIZ(this.LIZ.c);
                                if (liveLocalLifeViewModelLIZ == null || (interfaceC2341271Ge2 = liveLocalLifeViewModelLIZ.s) == null || !interfaceC2341271Ge2.LIZIZ()) {
                                    obj2 = "0";
                                } else {
                                    obj2 = ProfileManager.VERSION;
                                }
                                pairArr[4] = TuplesKt.to("pre_process", obj2);
                                Map extraMap = MapsKt__MapsKt.mutableMapOf(pairArr);
                                GoodsShelvesContentFragment goodsShelvesContentFragment4 = this.LIZ;
                                Bundle arguments2 = goodsShelvesContentFragment4.getArguments();
                                if (arguments2 != null) {
                                    long j6 = arguments2.getLong("icon_click_time");
                                    if (j6 > 0) {
                                        extraMap.put("click_to_request_duration", String.valueOf(goodsShelvesContentFragment4.d.f11052t - j6));
                                    }
                                }
                                Intrinsics.checkNotNullParameter(dataCacheType, "dataCacheType");
                                Intrinsics.checkNotNullParameter(fmpResult, "fmpResult");
                                Intrinsics.checkNotNullParameter(extraMap, "extraMap");
                                Pair[] pairArr2 = new Pair[10];
                                pairArr2[0] = TuplesKt.to("duration", String.valueOf(j));
                                pairArr2[1] = TuplesKt.to("render_duration", String.valueOf(j4));
                                pairArr2[2] = TuplesKt.to("location", "live_shelf");
                                pairArr2[3] = TuplesKt.to("time", "0");
                                pairArr2[4] = TuplesKt.to("page_source", str2);
                                pairArr2[5] = TuplesKt.to("data_cache_type", dataCacheType);
                                if (!C2321061FmX.LIZLLL) {
                                    obj3 = "0";
                                } else {
                                    obj3 = ProfileManager.VERSION;
                                }
                                pairArr2[6] = TuplesKt.to("is_reuse", obj3);
                                if (!Intrinsics.areEqual(boolValueOf, bool2)) {
                                    obj4 = "0";
                                } else {
                                    obj4 = ProfileManager.VERSION;
                                }
                                pairArr2[7] = TuplesKt.to("use_cache", obj4);
                                pairArr2[8] = TuplesKt.to("shelf_from_position", str3);
                                pairArr2[9] = TuplesKt.to("fmp_result", fmpResult);
                                Map mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(pairArr2);
                                mapMutableMapOf.put("live_life_use_lynx_track", ProfileManager.VERSION);
                                if (c2342251Gfc == null || (c2321491FnE = c2342251Gfc.LIZ) == null || c2321491FnE.getLoadStatus() != 2) {
                                    str4 = "0";
                                }
                                mapMutableMapOf.put("shelf_lynx_module_is_ready", str4);
                                mapMutableMapOf.putAll(extraMap);
                                C2340401Gcd.LIZIZ("live_life_performance_first_frame", mapMutableMapOf, true);
                                this.LIZ.d.kl1();
                                this.LIZ.getClass();
                                String str5 = C2342051GfI.LIZ;
                                LinkedHashMap linkedHashMap = new LinkedHashMap();
                                linkedHashMap.put("status", 1);
                                if (str5 == null) {
                                    str5 = "";
                                }
                                linkedHashMap.put(UserBox.TYPE, str5);
                                MsgCenter.a.LJFF(new C2236861Ca1("live_life_shelf_fmp_status", linkedHashMap, null, 4));
                                this.LIZ.d.ll1();
                            }
                            C1907590zdC c1907590zdC2 = this.LIZ.g;
                            if (c1907590zdC2 != null) {
                                c1907590zdC2.LIZJ();
                            }
                        }

                        @Override // com.bytedance.ies.ugc.aweme.fmp.core.FmpCallback
                        public final void onCardStateChange(View view, boolean z3, boolean z4, long j, long j2) {
                            Intrinsics.checkNotNullParameter(view, "view");
                            FmpCallback.DefaultImpls.onCardStateChange(this, view, z3, z4, j, j2);
                            boolean zAreEqual = Intrinsics.areEqual(view.getTag(), "view_type_lynx_topbar");
                            if (z2 && zAreEqual && z3 && z4) {
                                long j3 = j2 - this.LIZ.d.s;
                                LinkedHashMap linkedHashMap = new LinkedHashMap();
                                linkedHashMap.put("duration", String.valueOf(j));
                                linkedHashMap.put("render_duration", String.valueOf(j3));
                                linkedHashMap.put("location", "topbar");
                                C2340401Gcd.LIZ("live_life_performance_first_frame", linkedHashMap, false);
                            }
                        }

                        @Override // com.bytedance.ies.ugc.aweme.fmp.core.FmpCallback
                        public final void onCalculateLayoutChange(long j, long j2, int i, int i2, int i3, int i4, float f, float f2, boolean z3) {
                            FmpCallback.DefaultImpls.onCalculateLayoutChange(this, j, j2, i, i2, i3, i4, f, f2, z3);
                        }

                        @Override // com.bytedance.ies.ugc.aweme.fmp.core.FmpCallback
                        public final void onCalculateLayoutChange(long j, long j2, byte[] bArr, byte[] bArr2, int i, int i2, int i3, int i4, float f, float f2, boolean z3, DiffResult diffResult) {
                            FmpCallback.DefaultImpls.onCalculateLayoutChange(this, j, j2, bArr, bArr2, i, i2, i3, i4, f, f2, z3, diffResult);
                        }
                    });
                }
                C1907590zdC c1907590zdC2 = this.g;
                if (c1907590zdC2 != null) {
                    c1907590zdC2.LIZIZ();
                }
            }
        }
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
                FpsKit.INSTANCE.getClass();
                FpsKit.LIZ(this, window, "live_shelf");
            }
        }
    }

    /* JADX WARN: Type inference failed for: r0v15, types: [com.ss.android.ugc.aweme.live.goodsshelves.ui.GoodsShelvesContentFragment$fragmentLifecycleListener$1] */
    public GoodsShelvesContentFragment(String uniqueKey, LiveGoodsShelvesViewModel goodsShelvesViewModel) {
        AbstractC2342511Gg2 goodsShelvesListFragment;
        Intrinsics.checkNotNullParameter(uniqueKey, "uniqueKey");
        Intrinsics.checkNotNullParameter(goodsShelvesViewModel, "goodsShelvesViewModel");
        this.c = uniqueKey;
        this.d = goodsShelvesViewModel;
        this.f = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(651));
        this.j = -1L;
        this.k = -1L;
        this.p = LazyKt__LazyJVMKt.lazy(new ALambdaS882S0100000_51(this, 285));
        this.f11040t = LazyKt__LazyJVMKt.lazy(new ALambdaS882S0100000_51(this, 284));
        if (C3290019h.LIZ()) {
            goodsShelvesListFragment = new GoodsShelvesPagingFragment(uniqueKey);
        } else {
            goodsShelvesListFragment = new GoodsShelvesListFragment(uniqueKey);
        }
        this.u = goodsShelvesListFragment;
        this.w = new C2341911Gf4();
        this.A = new FragmentManager.FragmentLifecycleCallbacks() { // from class: com.ss.android.ugc.aweme.live.goodsshelves.ui.GoodsShelvesContentFragment$fragmentLifecycleListener$1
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

            /* JADX WARN: Removed duplicated region for block: B:58:0x00ef  */
            /* JADX WARN: Removed duplicated region for block: B:65:0x0101  */
            @Override // androidx.fragment.app.FragmentManager.FragmentLifecycleCallbacks
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void onFragmentResumed(androidx.fragment.app.FragmentManager r13, androidx.fragment.app.Fragment r14) {
                /*
                    Method dump skipped, instructions count: 322
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.live.goodsshelves.ui.GoodsShelvesContentFragment$fragmentLifecycleListener$1.onFragmentResumed(androidx.fragment.app.FragmentManager, androidx.fragment.app.Fragment):void");
            }
        };
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v21, types: [X.1Gg6] */
    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) throws Throwable {
        ViewGroup viewGroup2;
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        View view = this.v;
        if (view == null) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d28f7, viewGroup, false);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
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
            this.u.AV(new InterfaceC2342701GgL() { // from class: X.1Gg6
                @Override // X.InterfaceC2342701GgL
                public final void onScrollStateChanged(int i) {
                    C2342331Gfk c2342331Gfk;
                    ViewGroup viewGroup3;
                    if (i == 0 && (viewGroup3 = (c2342331Gfk = (C2342331Gfk) this.LIZ.f11040t.getValue()).LJ) != null && ViewExtensionsKt.isVisibile(viewGroup3) && c2342331Gfk.LJI != 1) {
                        c2342331Gfk.LJI = 1;
                        Animation animation = c2342331Gfk.LJII;
                        if (animation != null) {
                            viewGroup3.startAnimation(animation);
                        }
                    }
                }

                @Override // X.InterfaceC2342701GgL
                public final void onScrolled(int i) {
                    C2342331Gfk c2342331Gfk;
                    ViewGroup viewGroup3;
                    if (i != 0 && (viewGroup3 = (c2342331Gfk = (C2342331Gfk) this.LIZ.f11040t.getValue()).LJ) != null && ViewExtensionsKt.isVisibile(viewGroup3) && c2342331Gfk.LJI != 2) {
                        c2342331Gfk.LJI = 2;
                        Animation animation = c2342331Gfk.LJIIIIZZ;
                        if (animation != null) {
                            viewGroup3.startAnimation(animation);
                        }
                    }
                }
            });
            this.d.p.setValue(new WeakReference<>(this.q));
        } else {
            C1FZO.LIZ(view);
        }
        View view2 = this.v;
        Intrinsics.checkNotNull(view2);
        return view2;
    }

    public static void wV(GoodsShelvesContentFragment goodsShelvesContentFragment, int i, int i2, Map map, LiveLocalLifeMessage liveLocalLifeMessage, int i3) {
        String ownerUserIdString;
        int i4;
        String str;
        Long aggCardId;
        String idStr;
        RoomLifeGrouponInfo roomLifeGrouponInfo;
        LiveLocalLifeRoomInfo liveLocalLifeRoomInfoIl1;
        String roomId;
        String anchorId;
        String enterMethod;
        String enterFromMerge;
        String actionType;
        LiveLocalLifeMessage liveLocalLifeMessage2 = liveLocalLifeMessage;
        Map map2 = map;
        int i5 = i2;
        if ((i3 & 2) != 0) {
            i5 = 1;
        }
        String ownerUserIdString2 = null;
        if ((i3 & 4) != 0) {
            map2 = null;
        }
        if ((i3 & 16) != 0) {
            liveLocalLifeMessage2 = null;
        }
        goodsShelvesContentFragment.getClass();
        boolean z = false;
        String str2 = "";
        if (C010K.LIZ()) {
            String uniqueKey = goodsShelvesContentFragment.c;
            Map reasonMap = MapsKt__MapsKt.mapOf(TuplesKt.to("blocking_request_on_new_activity", C800110VKc.LIZIZ(goodsShelvesContentFragment.d.R)), TuplesKt.to("blocking_request_on_new_fragment", C800110VKc.LIZIZ(goodsShelvesContentFragment.d.Q)), TuplesKt.to("blocking_request_on_goods_detail", String.valueOf(goodsShelvesContentFragment.d.S)));
            Intrinsics.checkNotNullParameter(uniqueKey, "uniqueKey");
            Intrinsics.checkNotNullParameter(reasonMap, "reasonMap");
            LiveLocalLifeViewModel liveLocalLifeViewModelLIZ = C857530Xdk.LIZ(uniqueKey);
            if (liveLocalLifeViewModelLIZ != null) {
                liveLocalLifeRoomInfoIl1 = liveLocalLifeViewModelLIZ.il1();
            } else {
                liveLocalLifeRoomInfoIl1 = null;
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            if (liveLocalLifeRoomInfoIl1 == null || (roomId = liveLocalLifeRoomInfoIl1.getRoomId()) == null) {
                roomId = "";
            }
            linkedHashMap.put("room_id", roomId);
            if (liveLocalLifeRoomInfoIl1 == null || (anchorId = liveLocalLifeRoomInfoIl1.getAnchorId()) == null) {
                anchorId = "";
            }
            linkedHashMap.put("anchor_id", anchorId);
            if (liveLocalLifeRoomInfoIl1 == null || (enterMethod = liveLocalLifeRoomInfoIl1.getEnterMethod()) == null) {
                enterMethod = "";
            }
            linkedHashMap.put("enter_method", enterMethod);
            if (liveLocalLifeRoomInfoIl1 == null || (enterFromMerge = liveLocalLifeRoomInfoIl1.getEnterFromMerge()) == null) {
                enterFromMerge = "";
            }
            linkedHashMap.put("enter_from_merge", enterFromMerge);
            if (liveLocalLifeRoomInfoIl1 == null || (actionType = liveLocalLifeRoomInfoIl1.getActionType()) == null) {
                actionType = "";
            }
            linkedHashMap.put("action_type", actionType);
            linkedHashMap.putAll(reasonMap);
            C1002310c54.LIZJ("live_life_shelf_blocking_request_info", linkedHashMap);
            LiveGoodsShelvesViewModel liveGoodsShelvesViewModel = goodsShelvesContentFragment.d;
            if (liveGoodsShelvesViewModel.R || liveGoodsShelvesViewModel.Q || liveGoodsShelvesViewModel.S > 0) {
                liveGoodsShelvesViewModel.U = true;
                return;
            }
        }
        goodsShelvesContentFragment.y = i;
        Room roomLIZLLL = LiveLocalLifeUtil.LIZLLL(goodsShelvesContentFragment.c);
        if (roomLIZLLL != null) {
            ownerUserIdString = roomLIZLLL.getOwnerUserIdString();
        } else {
            ownerUserIdString = null;
        }
        goodsShelvesContentFragment.e = ownerUserIdString;
        SimpleLocationHelper.Companion companion = SimpleLocationHelper.Companion;
        boolean zIsLocationEnabled = companion.isLocationEnabled();
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        if (map2 != null) {
            linkedHashMap2.putAll(map2);
        }
        LiveGoodsShelvesResponse liveGoodsShelvesResponse = goodsShelvesContentFragment.f11039m;
        if (liveGoodsShelvesResponse != null) {
            String serverExtraInfo = liveGoodsShelvesResponse.getServerExtraInfo();
            if (serverExtraInfo != null) {
                str2 = serverExtraInfo;
            }
            linkedHashMap2.put("server_extra_info", str2);
        }
        if (goodsShelvesContentFragment.d.C) {
            i4 = 5;
        } else {
            i4 = i5;
        }
        if (!C3290019h.LIZ()) {
            LiveGoodsShelvesViewModel liveGoodsShelvesViewModel2 = goodsShelvesContentFragment.d;
            if (roomLIZLLL != null && (roomLifeGrouponInfo = roomLIZLLL.lifeGrouponInfo) != null) {
                aggCardId = roomLifeGrouponInfo.getAggCardId();
            } else {
                aggCardId = null;
            }
            String strValueOf = String.valueOf(aggCardId);
            String strValueOf2 = String.valueOf(zIsLocationEnabled ? 1 : 0);
            if (roomLIZLLL != null) {
                idStr = roomLIZLLL.getIdStr();
                ownerUserIdString2 = roomLIZLLL.getOwnerUserIdString();
            } else {
                idStr = null;
            }
            if (i == 0) {
                z = true;
            }
            C1GS9 c1gs9 = goodsShelvesContentFragment.x;
            if (c1gs9 == null) {
                c1gs9 = new C1GS9();
            }
            liveGoodsShelvesViewModel2.el1(strValueOf, strValueOf2, idStr, ownerUserIdString2, z, i4, c1gs9, i, linkedHashMap2, false);
            return;
        }
        C2341811Geu c2341811Geu = goodsShelvesContentFragment.d.f11049J;
        if (c2341811Geu != null) {
            Map<String, String> map3 = c2341811Geu.LJIIJJI;
            if (map3 != null) {
                map3.clear();
            }
            Map<String, String> map4 = c2341811Geu.LJIIJJI;
            if (map4 != null) {
                map4.putAll(linkedHashMap2);
            }
            if (companion.isLocationEnabled()) {
                str = ProfileManager.VERSION;
            } else {
                str = "0";
            }
            c2341811Geu.LIZIZ = str;
            c2341811Geu.LJ = i5;
        }
        if (i != 1) {
            return;
        }
        goodsShelvesContentFragment.d.G.LJFF(i, liveLocalLifeMessage2);
    }
}
