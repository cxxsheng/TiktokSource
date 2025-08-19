package com.bytedance.locallife.live.goodsshelves.ui;

import X.AbstractC2342361Gfn;
import X.C0JY8;
import X.C1511300pK1;
import X.C1GSS;
import X.C1GT9;
import X.C2243891ClM;
import X.C2273051DrI;
import X.C2320821Fm9;
import X.C2321321Fmx;
import X.C2341761Gep;
import X.C2342471Gfy;
import X.C2342541Gg5;
import X.C2342681GgJ;
import X.C2342851Gga;
import X.C5829028y;
import X.C952350amU;
import X.InterfaceC2273071DrK;
import X.InterfaceC2342691GgK;
import X.RunnableC2340131GcC;
import Y.AObserverS277S0100000_51;
import Y.ASListenerS37S0100000_51;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.MutableLiveData;
import androidx.paging.PagedList;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.locallife.live.dsl.GXFastPreviewSource;
import com.bytedance.locallife.live.goodsshelves.adapter.LiveLocalLifePagedGoodsAdapter;
import com.bytedance.locallife.live.goodsshelves.bean.CardTabInfo;
import com.bytedance.locallife.live.goodsshelves.bean.LiveGoodsShelvesResponse;
import com.bytedance.locallife.live.goodsshelves.bean.LynxTopbarData;
import com.bytedance.locallife.live.goodsshelves.manager.GoodsShelfCardPreloadManager;
import com.bytedance.locallife.live.goodsshelves.manager.ShelfDefaultTabManager;
import com.bytedance.locallife.live.goodsshelves.repository.GoodsShelvesRepository;
import com.bytedance.locallife.live.goodsshelves.service.CardShowManager;
import com.bytedance.locallife.live.goodsshelves.service.LiveLocalLifeGoodsDisplayService;
import com.bytedance.locallife.live.goodsshelves.viewmodel.LiveGoodsShelvesViewModel;
import com.bytedance.locallife.live.msgcenter.MsgCenter;
import com.bytedance.locallife.live.util.LiveLifeSaaSUtil;
import com.bytedance.locallife.live.viewmodel.LiveLocalLifeViewModel;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.AFLambdaS297S0000000_1;
import kotlin.jvm.internal.ALambdaS576S0200000_51;
import kotlin.jvm.internal.ALambdaS882S0100000_51;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes48.dex */
public final class GoodsShelvesPagingFragment extends AbstractC2342361Gfn {
    public static final /* synthetic */ int u = 0;
    public final String d;
    public int e;
    public String f;
    public InterfaceC2342691GgK g;
    public int h;
    public int j;
    public C2341761Gep k;
    public CardShowManager l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f8008m;
    public C1GSS n;
    public RecyclerView o;
    public final Lazy p;
    public C2342681GgJ q;
    public final Lazy r;
    public final C2243891ClM s;

    /* renamed from: t, reason: collision with root package name */
    public final C2243891ClM f8009t;

    @Override // X.AbstractC2342361Gfn, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/bytedance/locallife/live/goodsshelves/ui/GoodsShelvesPagingFragment";
    }

    @Override // X.AbstractC2342361Gfn, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "GoodsShelvesPagingFragment";
    }

    @Override // X.AbstractC2342361Gfn
    public final int getListTab() {
        return this.e;
    }

    public GoodsShelvesPagingFragment() {
        this("");
    }

    public final void EV() {
        C952350amU.LIZJ(new Runnable() { // from class: X.1Gfq
            public CallbackRunnable _d_p;

            /* JADX WARN: Removed duplicated region for block: B:69:0x0120  */
            @Override // java.lang.Runnable
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void run() {
                /*
                    Method dump skipped, instructions count: 377
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.RunnableC2342391Gfq.run():void");
            }
        }, 200L);
    }

    public final Map<String, Integer> GV() {
        return (Map) this.r.getValue();
    }

    public final LiveLocalLifePagedGoodsAdapter HV() {
        return (LiveLocalLifePagedGoodsAdapter) this.p.getValue();
    }

    public final LiveGoodsShelvesViewModel FV() {
        LiveLocalLifeViewModel liveLocalLifeViewModelLIZ = C1511300pK1.LIZ(this.d);
        if (liveLocalLifeViewModelLIZ != null) {
            return liveLocalLifeViewModelLIZ.dl1(C1GT9.LIZ(this.n));
        }
        return null;
    }

    @Override // X.AbstractC2342361Gfn
    public final void wV() {
        GoodsShelvesRepository goodsShelvesRepository;
        LiveGoodsShelvesViewModel liveGoodsShelvesViewModelFV = FV();
        if (liveGoodsShelvesViewModelFV != null && (goodsShelvesRepository = liveGoodsShelvesViewModelFV.G) != null) {
            GoodsShelvesRepository.Companion companion = GoodsShelvesRepository.LJIIL;
            goodsShelvesRepository.LJ(1, null);
        }
    }

    @Override // X.AbstractC2342361Gfn
    public final int xV() {
        int i = this.h;
        int i2 = 0;
        if (i != -1 && i >= 0) {
            int i3 = 0;
            while (true) {
                HV().getClass();
                i2++;
                if (i3 == i) {
                    break;
                }
                i3++;
            }
        }
        return i2;
    }

    @Override // X.AbstractC2342361Gfn
    public final void uV() {
        C2342471Gfy c2342471Gfy;
        GoodsShelvesRepository goodsShelvesRepository;
        PagedList<C2342471Gfy> pagedListLLLLIL = HV().LLLLIL();
        if (pagedListLLLLIL != null) {
            c2342471Gfy = (C2342471Gfy) CollectionsKt___CollectionsKt.firstOrNull((List) pagedListLLLLIL.LJIJI());
        } else {
            c2342471Gfy = null;
        }
        if (c2342471Gfy != null && c2342471Gfy.LIZ.getLocalOrder() == 1) {
            HV().LLLLLL().scrollToPositionWithOffset(0, 0);
            return;
        }
        LiveGoodsShelvesViewModel liveGoodsShelvesViewModelFV = FV();
        if (liveGoodsShelvesViewModelFV == null || (goodsShelvesRepository = liveGoodsShelvesViewModelFV.G) == null) {
            return;
        }
        goodsShelvesRepository.LJFF(this.e, null, false);
    }

    @Override // androidx.fragment.app.Fragment
    public final void onDestroy() {
        RecyclerView recyclerView;
        RecyclerView.RecycledViewPool recycledViewPool;
        super.onDestroy();
        HV().getClass();
        if (C5829028y.LIZ() == 1 && (recyclerView = this.o) != null && (recycledViewPool = recyclerView.getRecycledViewPool()) != null) {
            recycledViewPool.clear();
        }
        C2342681GgJ c2342681GgJ = this.q;
        if (c2342681GgJ != null && LiveLifeSaaSUtil.LJIIIIZZ()) {
            Lazy<GXFastPreviewSource> lazy = GXFastPreviewSource.LJ;
            GXFastPreviewSource gXFastPreviewSourceLIZ = C2320821Fm9.LIZ();
            C2342851Gga listener = c2342681GgJ.LIZ;
            gXFastPreviewSourceLIZ.getClass();
            Intrinsics.checkNotNullParameter(listener, "listener");
            ((ArrayList) gXFastPreviewSourceLIZ.LIZJ).remove(listener);
        }
        MsgCenter msgCenter = MsgCenter.a;
        MsgCenter.LJII(this.s);
        MsgCenter.LJII(this.f8009t);
        this.h = -1;
        GV().clear();
        this.f = null;
        this.j = 0;
        this.f8008m = false;
        this.l = null;
        setCouponMigrationInfo(null);
        this.q = null;
    }

    @Override // X.AbstractC2342361Gfn
    public final void BV(C2342541Gg5 c2342541Gg5) {
        this.g = c2342541Gg5;
    }

    @Override // X.AbstractC2342361Gfn
    public final void zV(String str) {
        this.f = str;
    }

    @Override // X.AbstractC2342361Gfn
    public final void setCouponMigrationInfo(C1GSS c1gss) {
        this.n = c1gss;
        HV().f = c1gss;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GoodsShelvesPagingFragment(String uniqueKey) {
        super(0);
        Intrinsics.checkNotNullParameter(uniqueKey, "uniqueKey");
        this.d = uniqueKey;
        this.e = ShelfDefaultTabManager.LIZIZ();
        this.h = -1;
        this.p = LazyKt__LazyJVMKt.lazy(new ALambdaS882S0100000_51(this, 203));
        this.r = LazyKt__LazyJVMKt.lazy(AFLambdaS297S0000000_1.get$arr$(100));
        this.s = new C2243891ClM("event_live_shelf_anchor_product", null, new C0JY8() { // from class: com.bytedance.locallife.live.goodsshelves.ui.GoodsShelvesPagingFragment$anchorItemListener$1
            @Override // X.C0JY8
            public final void LIZ(String eventName, Map<String, ? extends Object> map, Map<String, ? extends Object> map2) {
                Intrinsics.checkNotNullParameter(eventName, "eventName");
                C2321321Fmx.LJII(new ALambdaS576S0200000_51((Map) map, (Map<String, ? extends Object>) this.LIZ, (GoodsShelvesPagingFragment) 48));
            }
        });
        this.f8009t = new C2243891ClM("event_lls_live_refresh_shelf", null, new C0JY8() { // from class: X.1GTC
            @Override // X.C0JY8
            public final void LIZ(String eventName, Map<String, ? extends Object> map, Map<String, ? extends Object> map2) {
                Intrinsics.checkNotNullParameter(eventName, "eventName");
                if (map != null && Intrinsics.areEqual(map.get("shelf_id"), C1GT9.LIZ(this.LIZ.n).toString())) {
                    C1511210pJs.LIZ(this.LIZ.d, map);
                }
            }
        });
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x015a  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0154  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void CV(java.lang.String r10) {
        /*
            Method dump skipped, instructions count: 428
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.locallife.live.goodsshelves.ui.GoodsShelvesPagingFragment.CV(java.lang.String):void");
    }

    @Override // X.AbstractC2342361Gfn
    public final void AV(int i, boolean z) {
        IV(this, i, 0, z, 2);
    }

    @Override // androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        MsgCenter msgCenter = MsgCenter.a;
        MsgCenter.LJI(this.s);
        MsgCenter.LJI(this.f8009t);
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        final Context context;
        RecyclerView recyclerView;
        MutableLiveData<WeakReference<RecyclerView>> mutableLiveData;
        MutableLiveData<Integer> mutableLiveData2;
        MutableLiveData<Boolean> mutableLiveData3;
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        if (viewGroup == null || (context = viewGroup.getContext()) == null) {
            return null;
        }
        this.l = new CardShowManager(context, this.d);
        LiveLocalLifePagedGoodsAdapter liveLocalLifePagedGoodsAdapterHV = HV();
        LiveGoodsShelvesViewModel liveGoodsShelvesViewModelFV = FV();
        liveLocalLifePagedGoodsAdapterHV.getClass();
        liveLocalLifePagedGoodsAdapterHV.g = liveGoodsShelvesViewModelFV;
        if (liveGoodsShelvesViewModelFV != null && (mutableLiveData3 = liveGoodsShelvesViewModelFV.N) != null) {
            mutableLiveData3.observe(this, new AObserverS277S0100000_51(liveLocalLifePagedGoodsAdapterHV, 4));
        }
        LiveGoodsShelvesViewModel liveGoodsShelvesViewModel = liveLocalLifePagedGoodsAdapterHV.g;
        if (liveGoodsShelvesViewModel != null && (mutableLiveData2 = liveGoodsShelvesViewModel.f8011O) != null) {
            mutableLiveData2.observe(this, new AObserverS277S0100000_51(liveLocalLifePagedGoodsAdapterHV, 5));
        }
        RecyclerView recyclerView2 = this.o;
        if (recyclerView2 == null) {
            RecyclerView recyclerView3 = new RecyclerView(context);
            LinearLayoutManager linearLayoutManager = new LinearLayoutManager(context) { // from class: com.bytedance.locallife.live.goodsshelves.ui.GoodsShelvesPagingFragment$onCreateView$1$1
                @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
                public final void onLayoutCompleted(RecyclerView.State state) {
                    super.onLayoutCompleted(state);
                    GoodsShelvesPagingFragment goodsShelvesPagingFragment = this;
                    goodsShelvesPagingFragment.getClass();
                    C952350amU.LIZJ(new RunnableC2340131GcC(true, goodsShelvesPagingFragment), 300L);
                    if (this.h == -1 && C5829028y.LIZ() != 1) {
                        this.EV();
                    }
                }
            };
            linearLayoutManager.setRecycleChildrenOnDetach(true);
            LiveLocalLifePagedGoodsAdapter liveLocalLifePagedGoodsAdapterHV2 = HV();
            liveLocalLifePagedGoodsAdapterHV2.getClass();
            liveLocalLifePagedGoodsAdapterHV2.e = linearLayoutManager;
            recyclerView3.setLayoutManager(linearLayoutManager);
            recyclerView3.setAdapter(HV());
            if (LiveLifeSaaSUtil.LJIIIIZZ()) {
                HV();
                this.q = new C2342681GgJ(recyclerView3);
            }
            this.o = recyclerView3;
        } else {
            C2321321Fmx.LIZ(recyclerView2);
        }
        C2342681GgJ c2342681GgJ = this.q;
        if (c2342681GgJ != null && LiveLifeSaaSUtil.LJIIIIZZ()) {
            Lazy<GXFastPreviewSource> lazy = GXFastPreviewSource.LJ;
            GXFastPreviewSource gXFastPreviewSourceLIZ = C2320821Fm9.LIZ();
            C2342851Gga listener = c2342681GgJ.LIZ;
            gXFastPreviewSourceLIZ.getClass();
            Intrinsics.checkNotNullParameter(listener, "listener");
            ((ArrayList) gXFastPreviewSourceLIZ.LIZJ).add(listener);
        }
        LiveGoodsShelvesViewModel liveGoodsShelvesViewModelFV2 = FV();
        if (liveGoodsShelvesViewModelFV2 != null && (mutableLiveData = liveGoodsShelvesViewModelFV2.o) != null) {
            mutableLiveData.setValue(new WeakReference<>(this.o));
        }
        if (C5829028y.LIZ() == 1 && (recyclerView = this.o) != null) {
            C2273051DrI c2273051DrI = new C2273051DrI();
            c2273051DrI.LIZIZ = new InterfaceC2273071DrK() { // from class: X.1Gg4
                @Override // X.InterfaceC2273071DrK
                public final void LIZ(int i, RecyclerView.ViewHolder holder) {
                    GoodsShelfCardPreloadManager goodsShelfCardPreloadManagerJl1;
                    ViewOnAttachStateChangeListenerC2343011Ggq viewOnAttachStateChangeListenerC2343011Ggq;
                    GoodsShelfCardPreloadManager goodsShelfCardPreloadManagerJl12;
                    Intrinsics.checkNotNullParameter(holder, "holder");
                    if (i != 7) {
                        if (i == 8) {
                            LiveLocalLifeViewModel liveLocalLifeViewModelLIZ = C1511300pK1.LIZ(this.LIZ.d);
                            if (liveLocalLifeViewModelLIZ != null && (goodsShelfCardPreloadManagerJl12 = liveLocalLifeViewModelLIZ.jl1()) != null) {
                                View view = holder.itemView;
                                Intrinsics.checkNotNullExpressionValue(view, "holder.itemView");
                                goodsShelfCardPreloadManagerJl12.LJ(view);
                            }
                            View view2 = holder.itemView;
                            if (holder instanceof ViewOnAttachStateChangeListenerC2343011Ggq) {
                                viewOnAttachStateChangeListenerC2343011Ggq = (ViewOnAttachStateChangeListenerC2343011Ggq) holder;
                            } else {
                                viewOnAttachStateChangeListenerC2343011Ggq = null;
                            }
                            view2.removeOnAttachStateChangeListener(viewOnAttachStateChangeListenerC2343011Ggq);
                            return;
                        }
                        return;
                    }
                    LiveLocalLifeViewModel liveLocalLifeViewModelLIZ2 = C1511300pK1.LIZ(this.LIZ.d);
                    if (liveLocalLifeViewModelLIZ2 == null || (goodsShelfCardPreloadManagerJl1 = liveLocalLifeViewModelLIZ2.jl1()) == null) {
                        return;
                    }
                    goodsShelfCardPreloadManagerJl1.LJFF(holder.itemView);
                }
            };
            recyclerView.setRecycledViewPool(c2273051DrI);
        }
        RecyclerView recyclerView4 = this.o;
        if (recyclerView4 != null) {
            recyclerView4.setItemAnimator(null);
        }
        RecyclerView recyclerView5 = this.o;
        if (recyclerView5 != null) {
            recyclerView5.addOnScrollListener(new ASListenerS37S0100000_51(this, 3));
        }
        return this.o;
    }

    public static void IV(GoodsShelvesPagingFragment goodsShelvesPagingFragment, int i, int i2, boolean z, int i3) {
        GoodsShelvesRepository goodsShelvesRepository;
        MutableLiveData<LiveGoodsShelvesResponse> mutableLiveData;
        LiveGoodsShelvesResponse value;
        LynxTopbarData lynxTopbarData;
        List<CardTabInfo> cardTabInfos;
        CardShowManager cardShowManager;
        if ((i3 & 2) != 0) {
            i2 = 2;
        }
        if ((i3 & 4) != 0) {
            z = false;
        }
        if (goodsShelvesPagingFragment.e != i && (cardShowManager = goodsShelvesPagingFragment.l) != null) {
            cardShowManager.clear();
        }
        LiveGoodsShelvesViewModel liveGoodsShelvesViewModelFV = goodsShelvesPagingFragment.FV();
        if (liveGoodsShelvesViewModelFV != null && (mutableLiveData = liveGoodsShelvesViewModelFV.b) != null && (value = mutableLiveData.getValue()) != null && (lynxTopbarData = value.getLynxTopbarData()) != null && (cardTabInfos = lynxTopbarData.getCardTabInfos()) != null) {
            for (CardTabInfo cardTabInfo : cardTabInfos) {
                if (cardTabInfo.getTabId() == i) {
                    LiveLocalLifeGoodsDisplayService.LIZ.setCurrentListTabName(String.valueOf(cardTabInfo.getTabNameEn()));
                }
            }
        }
        goodsShelvesPagingFragment.e = i;
        LiveGoodsShelvesViewModel liveGoodsShelvesViewModelFV2 = goodsShelvesPagingFragment.FV();
        if (liveGoodsShelvesViewModelFV2 != null && (goodsShelvesRepository = liveGoodsShelvesViewModelFV2.G) != null) {
            GoodsShelvesRepository.Companion companion = GoodsShelvesRepository.LJIIL;
            goodsShelvesRepository.LJII(i, i2, z, false);
        }
    }
}
