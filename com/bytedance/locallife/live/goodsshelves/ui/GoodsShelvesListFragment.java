package com.bytedance.locallife.live.goodsshelves.ui;

import X.AbstractC2342361Gfn;
import X.C0JY8;
import X.C1511300pK1;
import X.C1GSS;
import X.C1GT9;
import X.C2236851Ca0;
import X.C2243891ClM;
import X.C2273051DrI;
import X.C2320821Fm9;
import X.C2321321Fmx;
import X.C2342541Gg5;
import X.C2342681GgJ;
import X.C2342851Gga;
import X.C5829028y;
import X.C952350amU;
import X.InterfaceC2273071DrK;
import X.InterfaceC2342691GgK;
import X.RunnableC2340121GcB;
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
import com.bytedance.locallife.live.dsl.GXFastPreviewSource;
import com.bytedance.locallife.live.goodsshelves.adapter.LiveLocalLifeGoodsAdapter;
import com.bytedance.locallife.live.goodsshelves.bean.CardTabInfo;
import com.bytedance.locallife.live.goodsshelves.bean.LiveGoodsShelvesCard;
import com.bytedance.locallife.live.goodsshelves.bean.LiveGoodsShelvesResponse;
import com.bytedance.locallife.live.goodsshelves.bean.LynxTopbarData;
import com.bytedance.locallife.live.goodsshelves.manager.GoodsShelfCardPreloadManager;
import com.bytedance.locallife.live.goodsshelves.service.CardShowManager;
import com.bytedance.locallife.live.goodsshelves.service.LiveLocalLifeGoodsDisplayService;
import com.bytedance.locallife.live.goodsshelves.viewmodel.LiveGoodsShelvesViewModel;
import com.bytedance.locallife.live.message.LiveLocalLifeMessage;
import com.bytedance.locallife.live.msgcenter.MsgCenter;
import com.bytedance.locallife.live.util.LiveLifeSaaSUtil;
import com.bytedance.locallife.live.viewmodel.LiveLocalLifeViewModel;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS297S0000000_1;
import kotlin.jvm.internal.ALambdaS576S0200000_51;
import kotlin.jvm.internal.ALambdaS882S0100000_51;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes48.dex */
public final class GoodsShelvesListFragment extends AbstractC2342361Gfn {
    public static final /* synthetic */ int w = 0;
    public final String d;
    public RecyclerView e;
    public int f;
    public int g;
    public int h;
    public LiveGoodsShelvesResponse j;
    public String k;
    public int l;

    /* renamed from: m, reason: collision with root package name */
    public final Lazy f8006m;
    public boolean n;
    public CardShowManager o;
    public final AObjectS186S0100000_51 p;
    public final Lazy q;
    public C1GSS r;
    public InterfaceC2342691GgK s;

    /* renamed from: t, reason: collision with root package name */
    public final C2243891ClM f8007t;
    public final C2243891ClM u;
    public C2342681GgJ v;

    @Override // X.AbstractC2342361Gfn, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/bytedance/locallife/live/goodsshelves/ui/GoodsShelvesListFragment";
    }

    @Override // X.AbstractC2342361Gfn, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "GoodsShelvesListFragment";
    }

    @Override // X.AbstractC2342361Gfn
    public final int getListTab() {
        return this.h;
    }

    public GoodsShelvesListFragment() {
        this("");
    }

    @Override // X.AbstractC2342361Gfn
    public final void wV() {
        FV().LLLLIL();
    }

    public final void EV() {
        C952350amU.LIZJ(new Runnable() { // from class: X.1Gfs
            public CallbackRunnable _d_p;

            /* JADX WARN: Removed duplicated region for block: B:51:0x00e9 A[ORIG_RETURN, RETURN] */
            /* JADX WARN: Removed duplicated region for block: B:53:0x00ec  */
            /* JADX WARN: Removed duplicated region for block: B:69:0x012f  */
            @Override // java.lang.Runnable
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void run() {
                /*
                    Method dump skipped, instructions count: 357
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.RunnableC2342411Gfs.run():void");
            }
        }, 200L);
    }

    public final LiveLocalLifeGoodsAdapter FV() {
        return (LiveLocalLifeGoodsAdapter) this.f8006m.getValue();
    }

    public final Map<String, Integer> HV() {
        return (Map) this.q.getValue();
    }

    public final LiveGoodsShelvesViewModel GV() {
        LiveLocalLifeViewModel liveLocalLifeViewModelLIZ = C1511300pK1.LIZ(this.d);
        if (liveLocalLifeViewModelLIZ != null) {
            return liveLocalLifeViewModelLIZ.dl1(C1GT9.LIZ(this.r));
        }
        return null;
    }

    @Override // X.AbstractC2342361Gfn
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

    @Override // X.AbstractC2342361Gfn
    public final int xV() {
        int i;
        int i2 = this.f;
        int i3 = 0;
        if (i2 != -1 && i2 >= 0) {
            int i4 = 0;
            i3 = 0;
            while (true) {
                LiveLocalLifeGoodsAdapter liveLocalLifeGoodsAdapterFV = FV();
                if (liveLocalLifeGoodsAdapterFV.getItemViewType(i4) == 0 || (liveLocalLifeGoodsAdapterFV.getItemViewType(i4) != 6 && (liveLocalLifeGoodsAdapterFV.getItemViewType(i4) == 7 || liveLocalLifeGoodsAdapterFV.getItemViewType(i4) == 8))) {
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
        LiveGoodsShelvesViewModel liveGoodsShelvesViewModelGV = GV();
        if (liveGoodsShelvesViewModelGV != null && (mutableLiveData = liveGoodsShelvesViewModelGV.h) != null) {
            mutableLiveData.removeObserver(this.p);
        }
        LiveLocalLifeGoodsAdapter liveLocalLifeGoodsAdapterFV = FV();
        liveLocalLifeGoodsAdapterFV.getClass();
        MsgCenter msgCenter = MsgCenter.a;
        MsgCenter.LJII(liveLocalLifeGoodsAdapterFV.p);
        if (C5829028y.LIZ() == 1 && (recyclerView = this.e) != null && (recycledViewPool = recyclerView.getRecycledViewPool()) != null) {
            recycledViewPool.clear();
        }
        C2342681GgJ c2342681GgJ = this.v;
        if (c2342681GgJ != null && LiveLifeSaaSUtil.LJIIIIZZ()) {
            Lazy<GXFastPreviewSource> lazy = GXFastPreviewSource.LJ;
            GXFastPreviewSource gXFastPreviewSourceLIZ = C2320821Fm9.LIZ();
            C2342851Gga listener = c2342681GgJ.LIZ;
            gXFastPreviewSourceLIZ.getClass();
            Intrinsics.checkNotNullParameter(listener, "listener");
            ((ArrayList) gXFastPreviewSourceLIZ.LIZJ).remove(listener);
        }
        MsgCenter.LJII(this.f8007t);
        MsgCenter.LJII(this.u);
        this.f = -1;
        this.g = -1;
        HV().clear();
        this.j = null;
        this.k = null;
        this.l = 0;
        this.n = false;
        this.o = null;
        setCouponMigrationInfo(null);
        this.v = null;
    }

    @Override // X.AbstractC2342361Gfn
    public final void BV(C2342541Gg5 c2342541Gg5) {
        this.s = c2342541Gg5;
    }

    @Override // X.AbstractC2342361Gfn
    public final void zV(String str) {
        this.k = str;
    }

    @Override // X.AbstractC2342361Gfn
    public final void setCouponMigrationInfo(C1GSS c1gss) {
        this.r = c1gss;
        FV().f8003m = c1gss;
    }

    @Override // androidx.fragment.app.Fragment
    public final void onActivityCreated(Bundle bundle) {
        super.onActivityCreated(bundle);
        LiveLocalLifeGoodsAdapter liveLocalLifeGoodsAdapterFV = FV();
        liveLocalLifeGoodsAdapterFV.getClass();
        MsgCenter msgCenter = MsgCenter.a;
        MsgCenter.LJI(liveLocalLifeGoodsAdapterFV.p);
        FV().k = GV();
        MsgCenter.LJI(this.f8007t);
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
        this.f8006m = LazyKt__LazyJVMKt.lazy(new ALambdaS882S0100000_51(this, CameraPositionSearchWaitTime.DEFAULT));
        this.p = new AObjectS186S0100000_51(this, 6);
        this.q = LazyKt__LazyJVMKt.lazy(AFLambdaS297S0000000_1.get$arr$(99));
        this.f8007t = new C2243891ClM("event_live_shelf_anchor_product", null, new C0JY8() { // from class: com.bytedance.locallife.live.goodsshelves.ui.GoodsShelvesListFragment$anchorItemListener$1
            @Override // X.C0JY8
            public final void LIZ(String eventName, Map<String, ? extends Object> map, Map<String, ? extends Object> map2) {
                Intrinsics.checkNotNullParameter(eventName, "eventName");
                C2321321Fmx.LJII(new ALambdaS576S0200000_51((Map) map, (Map<String, ? extends Object>) this.LIZ, (GoodsShelvesListFragment) 47));
            }
        });
        this.u = new C2243891ClM("event_lls_live_refresh_shelf", null, new C0JY8() { // from class: X.1GTB
            @Override // X.C0JY8
            public final void LIZ(String eventName, Map<String, ? extends Object> map, Map<String, ? extends Object> map2) {
                Intrinsics.checkNotNullParameter(eventName, "eventName");
                if (map != null && Intrinsics.areEqual(map.get("shelf_id"), C1GT9.LIZ(this.LIZ.r).toString())) {
                    C1511210pJs.LIZ(this.LIZ.d, map);
                }
            }
        });
    }

    public final void CV(String str) {
        LiveGoodsShelvesResponse liveGoodsShelvesResponse;
        List<LiveGoodsShelvesCard> card_list;
        LinearLayoutManager linearLayoutManager;
        Iterator<LiveGoodsShelvesCard> it = FV().c.iterator();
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
            FV().LLLLJI("enter and anchor to item");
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
                        AV(1, false);
                        MsgCenter msgCenter = MsgCenter.a;
                        LinkedHashMap linkedHashMap = new LinkedHashMap();
                        linkedHashMap.put("tab_id", 1);
                        linkedHashMap.put("shelf_id", C1GT9.LIZ(this.r).toString());
                        msgCenter.LJFF(new C2236851Ca0("live_life_shelf_select_tab", linkedHashMap, null, 4));
                        CV(str);
                        return;
                    }
                    return;
                }
                i2++;
            }
        }
    }

    @Override // X.AbstractC2342361Gfn
    public final void AV(int i, boolean z) {
        MutableLiveData<LiveGoodsShelvesResponse> mutableLiveData;
        LiveGoodsShelvesResponse value;
        LynxTopbarData lynxTopbarData;
        List<CardTabInfo> cardTabInfos;
        CardShowManager cardShowManager;
        if (this.h != i && (cardShowManager = this.o) != null) {
            cardShowManager.clear();
        }
        LiveLocalLifeGoodsAdapter liveLocalLifeGoodsAdapterFV = FV();
        if (i == 1) {
            LiveGoodsShelvesResponse liveGoodsShelvesResponse = liveLocalLifeGoodsAdapterFV.e;
            if (liveGoodsShelvesResponse != null) {
                liveLocalLifeGoodsAdapterFV.LLLLLIL(liveGoodsShelvesResponse, liveLocalLifeGoodsAdapterFV.f, i);
            }
        } else {
            liveLocalLifeGoodsAdapterFV.LLLLLILLIL(liveLocalLifeGoodsAdapterFV.e, liveLocalLifeGoodsAdapterFV.f, i);
        }
        LiveGoodsShelvesViewModel liveGoodsShelvesViewModelGV = GV();
        if (liveGoodsShelvesViewModelGV != null && (mutableLiveData = liveGoodsShelvesViewModelGV.b) != null && (value = mutableLiveData.getValue()) != null && (lynxTopbarData = value.getLynxTopbarData()) != null && (cardTabInfos = lynxTopbarData.getCardTabInfos()) != null) {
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
            LinearLayoutManager linearLayoutManager = new LinearLayoutManager(context) { // from class: com.bytedance.locallife.live.goodsshelves.ui.GoodsShelvesListFragment$onCreateView$1$1
                @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
                public final void onLayoutCompleted(RecyclerView.State state) {
                    super.onLayoutCompleted(state);
                    GoodsShelvesListFragment goodsShelvesListFragment = this;
                    goodsShelvesListFragment.getClass();
                    C952350amU.LIZJ(new RunnableC2340121GcB(true, goodsShelvesListFragment), 300L);
                    if (this.f == -1 && C5829028y.LIZ() != 1) {
                        this.EV();
                    }
                }
            };
            linearLayoutManager.setRecycleChildrenOnDetach(true);
            FV().l = linearLayoutManager;
            recyclerView3.setLayoutManager(linearLayoutManager);
            recyclerView3.setAdapter(FV());
            if (LiveLifeSaaSUtil.LJIIIIZZ()) {
                FV();
                this.v = new C2342681GgJ(recyclerView3);
            }
            this.e = recyclerView3;
        } else {
            C2321321Fmx.LIZ(recyclerView2);
        }
        C2342681GgJ c2342681GgJ = this.v;
        if (c2342681GgJ != null && LiveLifeSaaSUtil.LJIIIIZZ()) {
            Lazy<GXFastPreviewSource> lazy = GXFastPreviewSource.LJ;
            GXFastPreviewSource gXFastPreviewSourceLIZ = C2320821Fm9.LIZ();
            C2342851Gga listener = c2342681GgJ.LIZ;
            gXFastPreviewSourceLIZ.getClass();
            Intrinsics.checkNotNullParameter(listener, "listener");
            ((ArrayList) gXFastPreviewSourceLIZ.LIZJ).add(listener);
        }
        LiveGoodsShelvesViewModel liveGoodsShelvesViewModelGV = GV();
        if (liveGoodsShelvesViewModelGV != null && (mutableLiveData2 = liveGoodsShelvesViewModelGV.o) != null) {
            mutableLiveData2.setValue(new WeakReference<>(this.e));
        }
        LiveGoodsShelvesViewModel liveGoodsShelvesViewModelGV2 = GV();
        if (liveGoodsShelvesViewModelGV2 != null && (mutableLiveData = liveGoodsShelvesViewModelGV2.h) != null) {
            mutableLiveData.observe(this, this.p);
        }
        if (C5829028y.LIZ() == 1 && (recyclerView = this.e) != null) {
            C2273051DrI c2273051DrI = new C2273051DrI();
            c2273051DrI.LIZIZ = new InterfaceC2273071DrK() { // from class: X.1Gg3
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
        RecyclerView recyclerView4 = this.e;
        if (recyclerView4 != null) {
            recyclerView4.setItemAnimator(null);
        }
        RecyclerView recyclerView5 = this.e;
        if (recyclerView5 != null) {
            recyclerView5.addOnScrollListener(new ASListenerS37S0100000_51(this, 2));
        }
        return this.e;
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0044  */
    @Override // X.AbstractC2342361Gfn
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void vV(com.bytedance.locallife.live.goodsshelves.bean.LiveGoodsShelvesResponse r7, X.C2342231Gfa r8, androidx.fragment.app.FragmentActivity r9) {
        /*
            r6 = this;
            java.lang.String r0 = "liveGoodsShelvesResponse"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            int r0 = r7.getLive_room_type()
            r6.l = r0
            r6.j = r7
            com.bytedance.locallife.live.goodsshelves.service.CardShowManager r2 = r6.o
            if (r2 == 0) goto L18
            long r0 = r7.getServer_time()
            r2.setServerTime(r0)
        L18:
            com.bytedance.locallife.live.goodsshelves.bean.LynxTopbarData r0 = r7.getLynxTopbarData()
            r5 = 1
            if (r0 == 0) goto L40
            java.util.List r0 = r0.getCardTabInfos()
            if (r0 == 0) goto L40
            java.util.Iterator r3 = r0.iterator()
        L29:
            boolean r0 = r3.hasNext()
            if (r0 == 0) goto L40
            java.lang.Object r2 = r3.next()
            r0 = r2
            com.bytedance.locallife.live.goodsshelves.bean.CardTabInfo r0 = (com.bytedance.locallife.live.goodsshelves.bean.CardTabInfo) r0
            int r1 = r0.getTabId()
            int r0 = r6.h
            if (r1 != r0) goto L29
            if (r2 != 0) goto L54
        L40:
            int r0 = r6.h
            if (r0 == r5) goto L54
            r6.h = r5
            com.bytedance.locallife.live.goodsshelves.service.CardShowManager r0 = r6.o
            if (r0 == 0) goto L4d
            r0.clear()
        L4d:
            com.bytedance.locallife.live.goodsshelves.service.LiveLocalLifeGoodsDisplayService r1 = com.bytedance.locallife.live.goodsshelves.service.LiveLocalLifeGoodsDisplayService.LIZ
            java.lang.String r0 = "all"
            r1.setCurrentListTabName(r0)
        L54:
            java.lang.String r0 = r6.k
            if (r0 == 0) goto L83
            r4 = 2147483647(0x7fffffff, float:NaN)
        L5b:
            com.bytedance.locallife.live.goodsshelves.adapter.LiveLocalLifeGoodsAdapter r3 = r6.FV()
            int r2 = r6.h
            r3.getClass()
            r3.h = r9
            com.bytedance.locallife.live.goodsshelves.bean.ClientStyleConfig r1 = r7.getClientStyleConfig()
            r0 = 4
            if (r1 == 0) goto L81
            int r1 = r1.getFirstScreenCardNum()
        L71:
            int r0 = java.lang.Math.max(r0, r4)
            int r0 = java.lang.Math.max(r1, r0)
            r3.g = r0
            if (r2 != r5) goto L85
            r3.LLLLLIL(r7, r8, r2)
            return
        L81:
            r1 = 4
            goto L71
        L83:
            r4 = -1
            goto L5b
        L85:
            r3.LLLLLILLIL(r7, r8, r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.locallife.live.goodsshelves.ui.GoodsShelvesListFragment.vV(com.bytedance.locallife.live.goodsshelves.bean.LiveGoodsShelvesResponse, X.1Gfa, androidx.fragment.app.FragmentActivity):void");
    }
}
