package com.ss.android.ugc.aweme.live.goodsshelves.ui;

import X.AbstractC2342511Gg2;
import X.C0JYB;
import X.C1FZO;
import X.C1GAC;
import X.C1GS9;
import X.C2236861Ca1;
import X.C2243901ClN;
import X.C2273091DrM;
import X.C2342551Gg6;
import X.C3289019g;
import X.C857530Xdk;
import X.InterfaceC2273111DrO;
import X.InterfaceC2342701GgL;
import X.RunnableC2342601GgB;
import Y.AObjectS186S0100000_51;
import Y.ASListenerS37S0100000_51;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.MutableLiveData;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.live.goodsshelves.adapter.LiveLocalLifeGoodsAdapter;
import com.ss.android.ugc.aweme.live.goodsshelves.bean.CardTabInfo;
import com.ss.android.ugc.aweme.live.goodsshelves.bean.LiveGoodsShelvesCard;
import com.ss.android.ugc.aweme.live.goodsshelves.bean.LiveGoodsShelvesResponse;
import com.ss.android.ugc.aweme.live.goodsshelves.bean.LynxTopbarData;
import com.ss.android.ugc.aweme.live.goodsshelves.manager.GoodsShelfCardPreloadManager;
import com.ss.android.ugc.aweme.live.goodsshelves.service.CardShowManager;
import com.ss.android.ugc.aweme.live.goodsshelves.service.LiveLocalLifeGoodsDisplayService;
import com.ss.android.ugc.aweme.live.goodsshelves.viewmodel.LiveGoodsShelvesViewModel;
import com.ss.android.ugc.aweme.live.message.LiveLocalLifeMessage;
import com.ss.android.ugc.aweme.live.msgcenter.MsgCenter;
import com.ss.android.ugc.aweme.live.viewmodel.LiveLocalLifeViewModel;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS297S0000000_1;
import kotlin.jvm.internal.ALambdaS575S0200000_50;
import kotlin.jvm.internal.ALambdaS881S0100000_50;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes48.dex */
public final class GoodsShelvesListFragment extends AbstractC2342511Gg2 {
    public static final /* synthetic */ int v = 0;
    public final String d;
    public RecyclerView e;
    public int f;
    public int g;
    public int h;
    public LiveGoodsShelvesResponse j;
    public String k;
    public int l;

    /* renamed from: m, reason: collision with root package name */
    public final Lazy f11041m;
    public boolean n;
    public CardShowManager o;
    public final AObjectS186S0100000_51 p;
    public final Lazy q;
    public C1GS9 r;
    public InterfaceC2342701GgL s;

    /* renamed from: t, reason: collision with root package name */
    public final C2243901ClN f11042t;
    public final C2243901ClN u;

    @Override // X.AbstractC2342511Gg2, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/live/goodsshelves/ui/GoodsShelvesListFragment";
    }

    @Override // X.AbstractC2342511Gg2, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "GoodsShelvesListFragment";
    }

    @Override // X.AbstractC2342511Gg2
    public final int getListTab() {
        return this.h;
    }

    public GoodsShelvesListFragment() {
        this("");
    }

    @Override // X.AbstractC2342511Gg2
    public final void vV() {
        EV().LLLLIL();
    }

    public final void CV() {
        ThreadUtils.LIZJ(200L, new Runnable() { // from class: X.1Gft
            public CallbackRunnable _d_p;

            /* JADX WARN: Removed duplicated region for block: B:49:0x00e3 A[ORIG_RETURN, RETURN] */
            /* JADX WARN: Removed duplicated region for block: B:51:0x00e6  */
            /* JADX WARN: Removed duplicated region for block: B:67:0x0129  */
            @Override // java.lang.Runnable
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void run() throws org.json.JSONException {
                /*
                    Method dump skipped, instructions count: 351
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.RunnableC2342421Gft.run():void");
            }
        });
    }

    public final LiveLocalLifeGoodsAdapter EV() {
        return (LiveLocalLifeGoodsAdapter) this.f11041m.getValue();
    }

    public final Map<String, Integer> GV() {
        return (Map) this.q.getValue();
    }

    public final LiveGoodsShelvesViewModel FV() {
        LiveLocalLifeViewModel liveLocalLifeViewModelLIZ = C857530Xdk.LIZ(this.d);
        if (liveLocalLifeViewModelLIZ != null) {
            return liveLocalLifeViewModelLIZ.dl1(C1GAC.LIZ(this.r));
        }
        return null;
    }

    @Override // X.AbstractC2342511Gg2
    public final void uV() {
        LinearLayoutManager linearLayoutManager;
        RecyclerView recyclerView = this.e;
        RecyclerView.LayoutManager layoutManager = null;
        if (recyclerView != null) {
            layoutManager = recyclerView.getLayoutManager();
        }
        if ((layoutManager instanceof LinearLayoutManager) && (linearLayoutManager = (LinearLayoutManager) layoutManager) != null) {
            linearLayoutManager.scrollToPositionWithOffset(0, 0);
        }
    }

    @Override // X.AbstractC2342511Gg2
    public final int wV() {
        int i;
        int i2 = this.f;
        int i3 = 0;
        if (i2 != -1 && i2 >= 0) {
            int i4 = 0;
            i3 = 0;
            while (true) {
                LiveLocalLifeGoodsAdapter liveLocalLifeGoodsAdapterEV = EV();
                if (liveLocalLifeGoodsAdapterEV.getItemViewType(i4) == 0 || (liveLocalLifeGoodsAdapterEV.getItemViewType(i4) != 6 && (liveLocalLifeGoodsAdapterEV.getItemViewType(i4) == 7 || liveLocalLifeGoodsAdapterEV.getItemViewType(i4) == 8))) {
                    i = 1;
                } else {
                    i = 0;
                }
                i3 += i;
                if (i4 == i2) {
                    break;
                }
                i4++;
            }
        }
        return i3;
    }

    @Override // androidx.fragment.app.Fragment
    public final void onDestroy() {
        RecyclerView recyclerView;
        RecyclerView.RecycledViewPool recycledViewPool;
        MutableLiveData<LiveLocalLifeMessage> mutableLiveData;
        super.onDestroy();
        LiveGoodsShelvesViewModel liveGoodsShelvesViewModelFV = FV();
        if (liveGoodsShelvesViewModelFV != null && (mutableLiveData = liveGoodsShelvesViewModelFV.h) != null) {
            mutableLiveData.removeObserver(this.p);
        }
        LiveLocalLifeGoodsAdapter liveLocalLifeGoodsAdapterEV = EV();
        liveLocalLifeGoodsAdapterEV.getClass();
        MsgCenter msgCenter = MsgCenter.a;
        MsgCenter.LJII(liveLocalLifeGoodsAdapterEV.p);
        if (C3289019g.LIZ() == 1 && (recyclerView = this.e) != null && (recycledViewPool = recyclerView.getRecycledViewPool()) != null) {
            recycledViewPool.clear();
        }
        MsgCenter.LJII(this.f11042t);
        MsgCenter.LJII(this.u);
        this.f = -1;
        this.g = -1;
        GV().clear();
        this.j = null;
        this.k = null;
        this.l = 0;
        this.n = false;
        this.o = null;
        setCouponMigrationInfo(null);
    }

    @Override // X.AbstractC2342511Gg2
    public final void AV(C2342551Gg6 c2342551Gg6) {
        this.s = c2342551Gg6;
    }

    @Override // X.AbstractC2342511Gg2
    public final void xV(String str) {
        this.k = str;
    }

    @Override // X.AbstractC2342511Gg2
    public final void setCouponMigrationInfo(C1GS9 c1gs9) {
        this.r = c1gs9;
        EV().f11038m = c1gs9;
    }

    @Override // androidx.fragment.app.Fragment
    public final void onActivityCreated(Bundle bundle) {
        super.onActivityCreated(bundle);
        LiveLocalLifeGoodsAdapter liveLocalLifeGoodsAdapterEV = EV();
        liveLocalLifeGoodsAdapterEV.getClass();
        MsgCenter msgCenter = MsgCenter.a;
        MsgCenter.LJI(liveLocalLifeGoodsAdapterEV.p);
        EV().k = FV();
        MsgCenter.LJI(this.f11042t);
        MsgCenter.LJI(this.u);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GoodsShelvesListFragment(String uniqueKey) {
        super(0);
        Intrinsics.checkNotNullParameter(uniqueKey, "uniqueKey");
        this.d = uniqueKey;
        this.f = -1;
        this.g = -1;
        this.h = 1;
        this.f11041m = LazyKt__LazyJVMKt.lazy(new ALambdaS881S0100000_50(this, 225));
        this.p = new AObjectS186S0100000_51(this, 17);
        this.q = LazyKt__LazyJVMKt.lazy(AFLambdaS297S0000000_1.get$arr$(645));
        this.f11042t = new C2243901ClN("event_live_shelf_anchor_product", null, new C0JYB() { // from class: com.ss.android.ugc.aweme.live.goodsshelves.ui.GoodsShelvesListFragment$anchorItemListener$1
            @Override // X.C0JYB
            public final void LIZ(String eventName, Map<String, ? extends Object> map, Map<String, ? extends Object> map2) {
                Intrinsics.checkNotNullParameter(eventName, "eventName");
                C1FZO.LJII(new ALambdaS575S0200000_50((Map) map, (Map<String, ? extends Object>) this.LIZ, (GoodsShelvesListFragment) 41));
            }
        });
        this.u = new C2243901ClN("event_lls_live_refresh_shelf", null, new C0JYB() { // from class: X.1GAB
            @Override // X.C0JYB
            public final void LIZ(String eventName, Map<String, ? extends Object> map, Map<String, ? extends Object> map2) {
                Intrinsics.checkNotNullParameter(eventName, "eventName");
                if (map != null && Intrinsics.areEqual(map.get("shelf_id"), C1GAC.LIZ(this.LIZ.r).toString())) {
                    C1511220pJt.LIZ(this.LIZ.d, map);
                }
            }
        });
    }

    public final void BV(String str) {
        LiveGoodsShelvesResponse liveGoodsShelvesResponse;
        List<LiveGoodsShelvesCard> card_list;
        LinearLayoutManager linearLayoutManager;
        Iterator<LiveGoodsShelvesCard> it = EV().c.iterator();
        int i = 0;
        while (true) {
            if (it.hasNext()) {
                if (Intrinsics.areEqual(it.next().getComponent_id(), str)) {
                    break;
                } else {
                    i++;
                }
            } else {
                i = -1;
                break;
            }
        }
        RecyclerView.LayoutManager layoutManager = null;
        if (i >= 0) {
            EV().LLLLJI("enter and anchor to item");
            RecyclerView recyclerView = this.e;
            if (recyclerView != null) {
                layoutManager = recyclerView.getLayoutManager();
            }
            if ((layoutManager instanceof LinearLayoutManager) && (linearLayoutManager = (LinearLayoutManager) layoutManager) != null) {
                linearLayoutManager.scrollToPositionWithOffset(i, 0);
                return;
            }
            return;
        }
        if (this.h != 1 && (liveGoodsShelvesResponse = this.j) != null && (card_list = liveGoodsShelvesResponse.getCard_list()) != null) {
            Iterator<LiveGoodsShelvesCard> it2 = card_list.iterator();
            int i2 = 0;
            while (it2.hasNext()) {
                if (Intrinsics.areEqual(it2.next().getComponent_id(), str)) {
                    if (i2 > 0) {
                        zV(1, false);
                        MsgCenter msgCenter = MsgCenter.a;
                        LinkedHashMap linkedHashMap = new LinkedHashMap();
                        linkedHashMap.put("tab_id", 1);
                        linkedHashMap.put("shelf_id", C1GAC.LIZ(this.r).toString());
                        msgCenter.LJFF(new C2236861Ca1("live_life_shelf_select_tab", linkedHashMap, null, 4));
                        BV(str);
                        return;
                    }
                    return;
                }
                i2++;
            }
        }
    }

    @Override // X.AbstractC2342511Gg2
    public final void zV(int i, boolean z) {
        MutableLiveData<LiveGoodsShelvesResponse> mutableLiveData;
        LiveGoodsShelvesResponse value;
        LynxTopbarData lynxTopbarData;
        List<CardTabInfo> cardTabInfos;
        CardShowManager cardShowManager;
        if (this.h != i && (cardShowManager = this.o) != null) {
            cardShowManager.clear();
        }
        LiveLocalLifeGoodsAdapter liveLocalLifeGoodsAdapterEV = EV();
        if (i == 1) {
            LiveGoodsShelvesResponse liveGoodsShelvesResponse = liveLocalLifeGoodsAdapterEV.e;
            if (liveGoodsShelvesResponse != null) {
                liveLocalLifeGoodsAdapterEV.LLLLLIL(liveGoodsShelvesResponse, liveLocalLifeGoodsAdapterEV.f, i);
            }
        } else {
            liveLocalLifeGoodsAdapterEV.LLLLLILLIL(liveLocalLifeGoodsAdapterEV.e, liveLocalLifeGoodsAdapterEV.f, i);
        }
        LiveGoodsShelvesViewModel liveGoodsShelvesViewModelFV = FV();
        if (liveGoodsShelvesViewModelFV != null && (mutableLiveData = liveGoodsShelvesViewModelFV.b) != null && (value = mutableLiveData.getValue()) != null && (lynxTopbarData = value.getLynxTopbarData()) != null && (cardTabInfos = lynxTopbarData.getCardTabInfos()) != null) {
            for (CardTabInfo cardTabInfo : cardTabInfos) {
                if (cardTabInfo.getTabId() == i) {
                    LiveLocalLifeGoodsDisplayService.LIZ.setCurrentListTabName(String.valueOf(cardTabInfo.getTabNameEn()));
                }
            }
        }
        this.h = i;
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        final Context context;
        RecyclerView recyclerView;
        MutableLiveData<LiveLocalLifeMessage> mutableLiveData;
        MutableLiveData<WeakReference<RecyclerView>> mutableLiveData2;
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        if (viewGroup == null || (context = viewGroup.getContext()) == null) {
            return null;
        }
        this.o = new CardShowManager(context, this.d);
        RecyclerView recyclerView2 = this.e;
        if (recyclerView2 == null) {
            RecyclerView recyclerView3 = new RecyclerView(context);
            LinearLayoutManager linearLayoutManager = new LinearLayoutManager(context) { // from class: com.ss.android.ugc.aweme.live.goodsshelves.ui.GoodsShelvesListFragment$onCreateView$1$1
                @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
                public final void onLayoutCompleted(RecyclerView.State state) {
                    super.onLayoutCompleted(state);
                    GoodsShelvesListFragment goodsShelvesListFragment = this;
                    goodsShelvesListFragment.getClass();
                    ThreadUtils.LIZJ(300L, new RunnableC2342601GgB(true, goodsShelvesListFragment));
                    if (this.f == -1 && C3289019g.LIZ() != 1) {
                        this.CV();
                    }
                }
            };
            linearLayoutManager.setRecycleChildrenOnDetach(true);
            EV().l = linearLayoutManager;
            recyclerView3.setLayoutManager(linearLayoutManager);
            recyclerView3.setAdapter(EV());
            this.e = recyclerView3;
        } else {
            C1FZO.LIZ(recyclerView2);
        }
        LiveGoodsShelvesViewModel liveGoodsShelvesViewModelFV = FV();
        if (liveGoodsShelvesViewModelFV != null && (mutableLiveData2 = liveGoodsShelvesViewModelFV.o) != null) {
            mutableLiveData2.setValue(new WeakReference<>(this.e));
        }
        LiveGoodsShelvesViewModel liveGoodsShelvesViewModelFV2 = FV();
        if (liveGoodsShelvesViewModelFV2 != null && (mutableLiveData = liveGoodsShelvesViewModelFV2.h) != null) {
            mutableLiveData.observe(this, this.p);
        }
        if (C3289019g.LIZ() == 1 && (recyclerView = this.e) != null) {
            C2273091DrM c2273091DrM = new C2273091DrM();
            c2273091DrM.LIZIZ = new InterfaceC2273111DrO() { // from class: X.1GA9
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
        RecyclerView recyclerView4 = this.e;
        if (recyclerView4 != null) {
            recyclerView4.setItemAnimator(null);
        }
        RecyclerView recyclerView5 = this.e;
        if (recyclerView5 != null) {
            recyclerView5.addOnScrollListener(new ASListenerS37S0100000_51(this, 6));
        }
        return this.e;
    }
}
