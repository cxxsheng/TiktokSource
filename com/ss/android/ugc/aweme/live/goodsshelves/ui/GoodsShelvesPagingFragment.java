package com.ss.android.ugc.aweme.live.goodsshelves.ui;

import X.AbstractC2342511Gg2;
import X.C0JYB;
import X.C1FZO;
import X.C1GAC;
import X.C1GS9;
import X.C2243901ClN;
import X.C2273091DrM;
import X.C2341741Gen;
import X.C2342481Gfz;
import X.C2342551Gg6;
import X.C3289019g;
import X.C857530Xdk;
import X.InterfaceC2273111DrO;
import X.InterfaceC2342701GgL;
import X.RunnableC2342611GgC;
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
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.live.goodsshelves.adapter.LiveLocalLifePagedGoodsAdapter;
import com.ss.android.ugc.aweme.live.goodsshelves.bean.CardTabInfo;
import com.ss.android.ugc.aweme.live.goodsshelves.bean.LiveGoodsShelvesResponse;
import com.ss.android.ugc.aweme.live.goodsshelves.bean.LynxTopbarData;
import com.ss.android.ugc.aweme.live.goodsshelves.manager.GoodsShelfCardPreloadManager;
import com.ss.android.ugc.aweme.live.goodsshelves.manager.ShelfDefaultTabManager;
import com.ss.android.ugc.aweme.live.goodsshelves.repository.GoodsShelvesRepository;
import com.ss.android.ugc.aweme.live.goodsshelves.service.CardShowManager;
import com.ss.android.ugc.aweme.live.goodsshelves.service.LiveLocalLifeGoodsDisplayService;
import com.ss.android.ugc.aweme.live.goodsshelves.viewmodel.LiveGoodsShelvesViewModel;
import com.ss.android.ugc.aweme.live.msgcenter.MsgCenter;
import com.ss.android.ugc.aweme.live.viewmodel.LiveLocalLifeViewModel;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.lang.ref.WeakReference;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.AFLambdaS297S0000000_1;
import kotlin.jvm.internal.ALambdaS575S0200000_50;
import kotlin.jvm.internal.ALambdaS882S0100000_51;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes48.dex */
public final class GoodsShelvesPagingFragment extends AbstractC2342511Gg2 {

    /* renamed from: t, reason: collision with root package name */
    public static final /* synthetic */ int f11043t = 0;
    public final String d;
    public int e;
    public String f;
    public InterfaceC2342701GgL g;
    public int h;
    public int j;
    public C2341741Gen k;
    public CardShowManager l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f11044m;
    public C1GS9 n;
    public RecyclerView o;
    public final Lazy p;
    public final Lazy q;
    public final C2243901ClN r;
    public final C2243901ClN s;

    @Override // X.AbstractC2342511Gg2, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/live/goodsshelves/ui/GoodsShelvesPagingFragment";
    }

    @Override // X.AbstractC2342511Gg2, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "GoodsShelvesPagingFragment";
    }

    @Override // X.AbstractC2342511Gg2
    public final int getListTab() {
        return this.e;
    }

    public GoodsShelvesPagingFragment() {
        this("");
    }

    public final void CV() {
        ThreadUtils.LIZJ(200L, new Runnable() { // from class: X.1Gfr
            public CallbackRunnable _d_p;

            /* JADX WARN: Removed duplicated region for block: B:67:0x0119  */
            @Override // java.lang.Runnable
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void run() throws org.json.JSONException {
                /*
                    Method dump skipped, instructions count: 371
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.RunnableC2342401Gfr.run():void");
            }
        });
    }

    public final Map<String, Integer> FV() {
        return (Map) this.q.getValue();
    }

    public final LiveLocalLifePagedGoodsAdapter GV() {
        return (LiveLocalLifePagedGoodsAdapter) this.p.getValue();
    }

    public final LiveGoodsShelvesViewModel EV() {
        LiveLocalLifeViewModel liveLocalLifeViewModelLIZ = C857530Xdk.LIZ(this.d);
        if (liveLocalLifeViewModelLIZ != null) {
            return liveLocalLifeViewModelLIZ.dl1(C1GAC.LIZ(this.n));
        }
        return null;
    }

    @Override // X.AbstractC2342511Gg2
    public final void vV() {
        GoodsShelvesRepository goodsShelvesRepository;
        LiveGoodsShelvesViewModel liveGoodsShelvesViewModelEV = EV();
        if (liveGoodsShelvesViewModelEV != null && (goodsShelvesRepository = liveGoodsShelvesViewModelEV.G) != null) {
            GoodsShelvesRepository.Companion companion = GoodsShelvesRepository.LJIIL;
            goodsShelvesRepository.LJFF(1, null);
        }
    }

    @Override // X.AbstractC2342511Gg2
    public final int wV() {
        int i = this.h;
        int i2 = 0;
        if (i != -1 && i >= 0) {
            int i3 = 0;
            while (true) {
                GV().getClass();
                i2++;
                if (i3 == i) {
                    break;
                }
                i3++;
            }
        }
        return i2;
    }

    @Override // X.AbstractC2342511Gg2
    public final void uV() {
        C2342481Gfz c2342481Gfz;
        GoodsShelvesRepository goodsShelvesRepository;
        PagedList<C2342481Gfz> pagedListLLLLIL = GV().LLLLIL();
        if (pagedListLLLLIL != null) {
            c2342481Gfz = (C2342481Gfz) CollectionsKt___CollectionsKt.firstOrNull((List) pagedListLLLLIL.LJIJI());
        } else {
            c2342481Gfz = null;
        }
        if (c2342481Gfz != null && c2342481Gfz.LIZ.getLocalOrder() == 1) {
            GV().LLLLLL().scrollToPositionWithOffset(0, 0);
            return;
        }
        LiveGoodsShelvesViewModel liveGoodsShelvesViewModelEV = EV();
        if (liveGoodsShelvesViewModelEV == null || (goodsShelvesRepository = liveGoodsShelvesViewModelEV.G) == null) {
            return;
        }
        goodsShelvesRepository.LJI(this.e, null, false);
    }

    @Override // androidx.fragment.app.Fragment
    public final void onDestroy() {
        RecyclerView recyclerView;
        RecyclerView.RecycledViewPool recycledViewPool;
        super.onDestroy();
        GV().getClass();
        if (C3289019g.LIZ() == 1 && (recyclerView = this.o) != null && (recycledViewPool = recyclerView.getRecycledViewPool()) != null) {
            recycledViewPool.clear();
        }
        MsgCenter msgCenter = MsgCenter.a;
        MsgCenter.LJII(this.r);
        MsgCenter.LJII(this.s);
        this.h = -1;
        FV().clear();
        this.f = null;
        this.j = 0;
        this.f11044m = false;
        this.l = null;
        setCouponMigrationInfo(null);
    }

    @Override // X.AbstractC2342511Gg2
    public final void AV(C2342551Gg6 c2342551Gg6) {
        this.g = c2342551Gg6;
    }

    @Override // X.AbstractC2342511Gg2
    public final void xV(String str) {
        this.f = str;
    }

    @Override // X.AbstractC2342511Gg2
    public final void setCouponMigrationInfo(C1GS9 c1gs9) {
        this.n = c1gs9;
        GV().f = c1gs9;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GoodsShelvesPagingFragment(String uniqueKey) {
        super(0);
        Intrinsics.checkNotNullParameter(uniqueKey, "uniqueKey");
        this.d = uniqueKey;
        this.e = ShelfDefaultTabManager.LIZIZ();
        this.h = -1;
        this.p = LazyKt__LazyJVMKt.lazy(new ALambdaS882S0100000_51(this, 289));
        this.q = LazyKt__LazyJVMKt.lazy(AFLambdaS297S0000000_1.get$arr$(646));
        this.r = new C2243901ClN("event_live_shelf_anchor_product", null, new C0JYB() { // from class: com.ss.android.ugc.aweme.live.goodsshelves.ui.GoodsShelvesPagingFragment$anchorItemListener$1
            @Override // X.C0JYB
            public final void LIZ(String eventName, Map<String, ? extends Object> map, Map<String, ? extends Object> map2) {
                Intrinsics.checkNotNullParameter(eventName, "eventName");
                C1FZO.LJII(new ALambdaS575S0200000_50((Map) map, (Map<String, ? extends Object>) this.LIZ, (GoodsShelvesPagingFragment) 42));
            }
        });
        this.s = new C2243901ClN("event_lls_live_refresh_shelf", null, new C0JYB() { // from class: X.1GAA
            @Override // X.C0JYB
            public final void LIZ(String eventName, Map<String, ? extends Object> map, Map<String, ? extends Object> map2) {
                Intrinsics.checkNotNullParameter(eventName, "eventName");
                if (map != null && Intrinsics.areEqual(map.get("shelf_id"), C1GAC.LIZ(this.LIZ.n).toString())) {
                    C1511220pJt.LIZ(this.LIZ.d, map);
                }
            }
        });
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x0160  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x015a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void BV(java.lang.String r10) {
        /*
            Method dump skipped, instructions count: 434
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.live.goodsshelves.ui.GoodsShelvesPagingFragment.BV(java.lang.String):void");
    }

    @Override // X.AbstractC2342511Gg2
    public final void zV(int i, boolean z) {
        HV(this, i, 0, z, 2);
    }

    @Override // androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        MsgCenter msgCenter = MsgCenter.a;
        MsgCenter.LJI(this.r);
        MsgCenter.LJI(this.s);
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        final Context context;
        RecyclerView recyclerView;
        MutableLiveData<WeakReference<RecyclerView>> mutableLiveData;
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        if (viewGroup == null || (context = viewGroup.getContext()) == null) {
            return null;
        }
        this.l = new CardShowManager(context, this.d);
        GV().LLLLLLJ(EV(), this);
        RecyclerView recyclerView2 = this.o;
        if (recyclerView2 == null) {
            RecyclerView recyclerView3 = new RecyclerView(context);
            LinearLayoutManager linearLayoutManager = new LinearLayoutManager(context) { // from class: com.ss.android.ugc.aweme.live.goodsshelves.ui.GoodsShelvesPagingFragment$onCreateView$1$1
                @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
                public final void onLayoutCompleted(RecyclerView.State state) {
                    super.onLayoutCompleted(state);
                    GoodsShelvesPagingFragment goodsShelvesPagingFragment = this;
                    goodsShelvesPagingFragment.getClass();
                    ThreadUtils.LIZJ(300L, new RunnableC2342611GgC(true, goodsShelvesPagingFragment));
                    if (this.h == -1 && C3289019g.LIZ() != 1) {
                        this.CV();
                    }
                }
            };
            linearLayoutManager.setRecycleChildrenOnDetach(true);
            LiveLocalLifePagedGoodsAdapter liveLocalLifePagedGoodsAdapterGV = GV();
            liveLocalLifePagedGoodsAdapterGV.getClass();
            liveLocalLifePagedGoodsAdapterGV.e = linearLayoutManager;
            recyclerView3.setLayoutManager(linearLayoutManager);
            recyclerView3.setAdapter(GV());
            this.o = recyclerView3;
        } else {
            C1FZO.LIZ(recyclerView2);
        }
        LiveGoodsShelvesViewModel liveGoodsShelvesViewModelEV = EV();
        if (liveGoodsShelvesViewModelEV != null && (mutableLiveData = liveGoodsShelvesViewModelEV.o) != null) {
            mutableLiveData.setValue(new WeakReference<>(this.o));
        }
        if (C3289019g.LIZ() == 1 && (recyclerView = this.o) != null) {
            C2273091DrM c2273091DrM = new C2273091DrM();
            c2273091DrM.LIZIZ = new InterfaceC2273111DrO() { // from class: X.1GA8
                @Override // X.InterfaceC2273111DrO
                public final void LIZ(int i, RecyclerView.ViewHolder holder) {
                    GoodsShelfCardPreloadManager goodsShelfCardPreloadManagerJl1;
                    ViewOnAttachStateChangeListenerC2343001Ggp viewOnAttachStateChangeListenerC2343001Ggp;
                    GoodsShelfCardPreloadManager goodsShelfCardPreloadManagerJl12;
                    Intrinsics.checkNotNullParameter(holder, "holder");
                    if (i != 7) {
                        if (i == 8) {
                            LiveLocalLifeViewModel liveLocalLifeViewModelLIZ = C857530Xdk.LIZ(this.LIZ.d);
                            if (liveLocalLifeViewModelLIZ != null && (goodsShelfCardPreloadManagerJl12 = liveLocalLifeViewModelLIZ.jl1()) != null) {
                                View itemView = holder.itemView;
                                Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
                                goodsShelfCardPreloadManagerJl12.LJ(itemView);
                            }
                            View view = holder.itemView;
                            if (holder instanceof ViewOnAttachStateChangeListenerC2343001Ggp) {
                                viewOnAttachStateChangeListenerC2343001Ggp = (ViewOnAttachStateChangeListenerC2343001Ggp) holder;
                            } else {
                                viewOnAttachStateChangeListenerC2343001Ggp = null;
                            }
                            view.removeOnAttachStateChangeListener(viewOnAttachStateChangeListenerC2343001Ggp);
                            return;
                        }
                        return;
                    }
                    LiveLocalLifeViewModel liveLocalLifeViewModelLIZ2 = C857530Xdk.LIZ(this.LIZ.d);
                    if (liveLocalLifeViewModelLIZ2 == null || (goodsShelfCardPreloadManagerJl1 = liveLocalLifeViewModelLIZ2.jl1()) == null) {
                        return;
                    }
                    goodsShelfCardPreloadManagerJl1.LJFF(holder.itemView);
                }
            };
            recyclerView.setRecycledViewPool(c2273091DrM);
        }
        RecyclerView recyclerView4 = this.o;
        if (recyclerView4 != null) {
            recyclerView4.setItemAnimator(null);
        }
        RecyclerView recyclerView5 = this.o;
        if (recyclerView5 != null) {
            recyclerView5.addOnScrollListener(new ASListenerS37S0100000_51(this, 7));
        }
        return this.o;
    }

    public static void HV(GoodsShelvesPagingFragment goodsShelvesPagingFragment, int i, int i2, boolean z, int i3) {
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
        LiveGoodsShelvesViewModel liveGoodsShelvesViewModelEV = goodsShelvesPagingFragment.EV();
        if (liveGoodsShelvesViewModelEV != null && (mutableLiveData = liveGoodsShelvesViewModelEV.b) != null && (value = mutableLiveData.getValue()) != null && (lynxTopbarData = value.getLynxTopbarData()) != null && (cardTabInfos = lynxTopbarData.getCardTabInfos()) != null) {
            for (CardTabInfo cardTabInfo : cardTabInfos) {
                if (cardTabInfo.getTabId() == i) {
                    LiveLocalLifeGoodsDisplayService.LIZ.setCurrentListTabName(String.valueOf(cardTabInfo.getTabNameEn()));
                }
            }
        }
        goodsShelvesPagingFragment.e = i;
        LiveGoodsShelvesViewModel liveGoodsShelvesViewModelEV2 = goodsShelvesPagingFragment.EV();
        if (liveGoodsShelvesViewModelEV2 != null && (goodsShelvesRepository = liveGoodsShelvesViewModelEV2.G) != null) {
            GoodsShelvesRepository.Companion companion = GoodsShelvesRepository.LJIIL;
            goodsShelvesRepository.LJIIIIZZ(i, i2, z, false);
        }
    }
}
