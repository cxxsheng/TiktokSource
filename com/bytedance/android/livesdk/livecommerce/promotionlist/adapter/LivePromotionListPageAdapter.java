package com.bytedance.android.livesdk.livecommerce.promotionlist.adapter;

import X.AbstractC2342651GgG;
import X.C0OIF;
import X.C0OIJ;
import X.C0OKN;
import X.C0OP6;
import X.C0OQ2;
import X.C0OSL;
import X.C0OV6;
import X.C0OWC;
import X.C1078380e3l;
import X.C1358710lLu;
import X.C2308241FGp;
import X.C2330211G3c;
import X.C2344151Gig;
import X.C2344541GjJ;
import X.C2344551GjK;
import X.C2344601GjP;
import X.C2344611GjQ;
import X.C2344661GjV;
import X.C2344691GjY;
import X.C2344711Gja;
import X.C2344761Gjf;
import X.C2344781Gjh;
import X.C2345151GkI;
import X.C2345361Gkd;
import X.C2345571Gky;
import X.C621300OIj;
import X.C622710ONu;
import X.C624190OTm;
import X.InterfaceC2344581GjN;
import X.InterfaceC2344591GjO;
import X.InterfaceC2345951Gla;
import X.InterfaceC624200OTn;
import X.InterfaceC624230OTq;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.LifecycleOwner;
import androidx.recyclerview.widget.DiffUtil;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.android.bst.api.BstSDK;
import com.bytedance.android.btm.api.model.BtmModel;
import com.bytedance.android.ec.base.log.ECBaseExceptionMonitor;
import com.bytedance.android.ec.common.api.IItemListHandler;
import com.bytedance.android.ec.common.api.ILiveCommerceService;
import com.bytedance.android.ec.common.api.IPromotionListEventAction;
import com.bytedance.android.ec.common.api.IPromotionListItemBtmHandler;
import com.bytedance.android.ec.common.api.jump.model.LiveRoomParams;
import com.bytedance.android.ec.common.api.jump.model.PromotionParams;
import com.bytedance.android.ec.model.event.history.ECEventHistoryMap;
import com.bytedance.android.ec.model.promotion.ECUIPromotion;
import com.bytedance.android.ec.model.promotion.ECUIPromotionClientData;
import com.bytedance.android.ec.sdk.ECSdk;
import com.bytedance.android.livesdk.livecommerce.ab.ECLiveABUtils;
import com.bytedance.android.livesdk.livecommerce.base.paging.PageListLoadStatus;
import com.bytedance.android.livesdk.livecommerce.iron.widgets.PromotionLinearLayoutManager;
import com.bytedance.android.livesdk.livecommerce.iron.widgets.PromotionRecyclerView;
import com.bytedance.android.livesdk.livecommerce.network.response.PromotionCategory;
import com.bytedance.android.livesdk.livecommerce.promotion.card.ILivePromotionCard;
import com.bytedance.android.livesdk.livecommerce.promotion.card.ILivePromotionCardContainerHandler;
import com.bytedance.android.livesdk.livecommerce.promotion.card.IPromotionCardTickManager;
import com.bytedance.android.livesdk.livecommerce.promotion.card.IPromotionSimpleSku;
import com.bytedance.android.livesdk.livecommerce.promotion.card.IReportEventIntercept;
import com.bytedance.android.livesdk.livecommerce.promotion.card.LivePromotionCardArgument;
import com.bytedance.android.livesdk.livecommerce.promotion.card.LivePromotionCardArgumentKt;
import com.bytedance.android.livesdk.livecommerce.promotionlist.LivePromotionListParams;
import com.bytedance.android.livesdk.livecommerce.promotionlist.model.LivePromotionPageRoomInfo;
import com.bytedance.android.livesdk.livecommerce.promotionlist.viewmodel.LivePromotionListViewModel;
import com.bytedance.android.livesdk.livecommerce.room.controller.ControllerCenter;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.ALambdaS175S1200000_51;
import kotlin.jvm.internal.ALambdaS879S0100000_48;
import kotlin.jvm.internal.ALambdaS882S0100000_51;
import kotlin.jvm.internal.ALambdaS935S0100000_51;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.text.StringsKt__StringsJVMKt;
import org.json.JSONObject;
import t.TimonTransmit;

/* loaded from: classes48.dex */
public final class LivePromotionListPageAdapter extends AbstractC2342651GgG<C2344691GjY, RecyclerView.ViewHolder> {
    public final LifecycleOwner e;
    public final LivePromotionListViewModel f;
    public final C0OKN g;
    public final RecyclerView h;
    public final PromotionLinearLayoutManager i;
    public final IPromotionListEventAction j;
    public final ECEventHistoryMap k;
    public final IPromotionListItemBtmHandler l;

    /* renamed from: m, reason: collision with root package name */
    public final IItemListHandler f6840m;
    public final InterfaceC2344591GjO n;
    public final Set<String> o;
    public final Set<String> p;
    public final Set<String> q;
    public C1078380e3l r;
    public PageListLoadStatus s;

    /* renamed from: t, reason: collision with root package name */
    public PageListLoadStatus f6841t;
    public boolean u;
    public boolean v;
    public boolean w;
    public boolean x;
    public boolean y;
    public boolean z;

    /* renamed from: com.bytedance.android.livesdk.livecommerce.promotionlist.adapter.LivePromotionListPageAdapter$registerAdapterDataObserver$1, reason: invalid class name */
    /* loaded from: classes46.dex */
    public /* synthetic */ class AnonymousClass1 extends FunctionReferenceImpl implements Function0<Integer> {
        public AnonymousClass1(Object obj) {
            super(0, obj, LivePromotionListPageAdapter.class, "getHeaderCount", "getHeaderCount()I", 0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        public final Integer invoke() {
            return Integer.valueOf(((AbstractC2342651GgG) this.receiver).d ? 1 : 0);
        }
    }

    public final void LLLLLL() {
        BstSDK.clearViewStatusCache(this.h, R.id.grq);
        BstSDK.clearViewStatusCache(this.h, R.id.grr);
        this.o.clear();
        this.p.clear();
        this.q.clear();
        this.k.clearKey(CollectionsKt__CollectionsJVMKt.listOf("livesdk_show_product"));
    }

    public final InterfaceC624230OTq LLLLLLL() {
        String roomId;
        LivePromotionListViewModel livePromotionListViewModel = this.f;
        C0OV6 c0ov6 = livePromotionListViewModel.o;
        LivePromotionListParams livePromotionListParamsFl1 = livePromotionListViewModel.fl1();
        if (livePromotionListParamsFl1 != null) {
            roomId = livePromotionListParamsFl1.getRoomId();
        } else {
            roomId = null;
        }
        return C2344151Gig.LIZJ(c0ov6, roomId).LJJIIJ().LJJIIJZLJL().LJJLIIIJ();
    }

    public final InterfaceC624200OTn LLLLLLLLL() {
        String roomId;
        LivePromotionListViewModel livePromotionListViewModel = this.f;
        C0OV6 c0ov6 = livePromotionListViewModel.o;
        LivePromotionListParams livePromotionListParamsFl1 = livePromotionListViewModel.fl1();
        if (livePromotionListParamsFl1 != null) {
            roomId = livePromotionListParamsFl1.getRoomId();
        } else {
            roomId = null;
        }
        C0OQ2 c0oq2LJJLIIIJJI = C2344151Gig.LIZJ(c0ov6, roomId).LJJIIJ().LJJIJL().LJJLIIIJJI();
        if (c0oq2LJJLIIIJJI == null) {
            return null;
        }
        return c0oq2LJJLIIIJJI.LIZ();
    }

    public final C0OIJ LLLLLLLLLL() {
        String roomId;
        LivePromotionListViewModel livePromotionListViewModel = this.f;
        C0OV6 c0ov6 = livePromotionListViewModel.o;
        LivePromotionListParams livePromotionListParamsFl1 = livePromotionListViewModel.fl1();
        if (livePromotionListParamsFl1 != null) {
            roomId = livePromotionListParamsFl1.getRoomId();
        } else {
            roomId = null;
        }
        InterfaceC2345951Gla interfaceC2345951GlaLJJLIIIJLLLLLLLZ = C2344151Gig.LIZJ(c0ov6, roomId).LJJIIJ().LJJIJL().LJJLIIIJLLLLLLLZ();
        if (interfaceC2345951GlaLJJLIIIJLLLLLLLZ == null) {
            return null;
        }
        return interfaceC2345951GlaLJJLIIIJLLLLLLLZ.LJ();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void unregisterAdapterDataObserver(RecyclerView.AdapterDataObserver observer) {
        Intrinsics.checkNotNullParameter(observer, "observer");
        C1078380e3l c1078380e3l = this.r;
        if (c1078380e3l != null) {
            super.unregisterAdapterDataObserver(c1078380e3l);
        }
    }

    public final void LLLLLLJ(final Function0<Unit> function0) {
        if (this.h.isComputingLayout()) {
            TimonTransmit.android_view_View_post(this.h, new Runnable() { // from class: X.0JZo
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    function0.invoke();
                }
            });
        } else {
            function0.invoke();
        }
    }

    public final void LLLLLLZ(boolean z) {
        if (z) {
            LLLLLLJ(new ALambdaS882S0100000_51(this, 84));
        } else {
            LLLLLLJ(new ALambdaS882S0100000_51(this, 85));
        }
    }

    public final void onShowFooterChanged(boolean z) {
        if (z) {
            LLLLLLJ(new ALambdaS879S0100000_48(this, 6));
        } else {
            LLLLLLJ(new ALambdaS879S0100000_48(this, 7));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0, types: [X.0e3l, androidx.recyclerview.widget.RecyclerView$AdapterDataObserver] */
    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void registerAdapterDataObserver(final RecyclerView.AdapterDataObserver observer) {
        Intrinsics.checkNotNullParameter(observer, "observer");
        final AnonymousClass1 anonymousClass1 = new AnonymousClass1(this);
        final AnonymousClass2 anonymousClass2 = new AnonymousClass2(this);
        ?? r2 = new RecyclerView.AdapterDataObserver(observer, anonymousClass1, anonymousClass2) { // from class: X.0e3l
            public final RecyclerView.AdapterDataObserver LIZ;
            public final Function0<Integer> LIZIZ;
            public final Function2<Integer, Integer, Unit> LIZJ;

            @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
            public final void onChanged() {
                this.LIZ.onChanged();
            }

            @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
            public final void onItemRangeChanged(int i, int i2) {
                this.LIZ.onItemRangeChanged(i + this.LIZIZ.invoke().intValue(), i2);
            }

            @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
            public final void onItemRangeRemoved(int i, int i2) {
                this.LIZ.onItemRangeRemoved(i + this.LIZIZ.invoke().intValue(), i2);
            }

            @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
            public final void onItemRangeInserted(int i, int i2) {
                this.LIZ.onItemRangeInserted(this.LIZIZ.invoke().intValue() + i, i2);
                this.LIZJ.invoke(Integer.valueOf(i + this.LIZIZ.invoke().intValue()), Integer.valueOf(i2));
            }

            /* JADX WARN: Multi-variable type inference failed */
            {
                Intrinsics.checkNotNullParameter(observer, "adapterDataObserver");
                Intrinsics.checkNotNullParameter(anonymousClass1, "getHeaderCount");
                Intrinsics.checkNotNullParameter(anonymousClass2, "onItemRangeInsertedCallback");
                this.LIZ = observer;
                this.LIZIZ = anonymousClass1;
                this.LIZJ = anonymousClass2;
            }

            @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
            public final void onItemRangeMoved(int i, int i2, int i3) {
                super.onItemRangeMoved(i + this.LIZIZ.invoke().intValue(), i2 + this.LIZIZ.invoke().intValue(), i3);
            }

            @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
            public final void onItemRangeChanged(int i, int i2, Object obj) {
                this.LIZ.onItemRangeChanged(i + this.LIZIZ.invoke().intValue(), i2, obj);
            }
        };
        super.registerAdapterDataObserver(r2);
        this.r = r2;
    }

    @Override // X.AbstractC2342651GgG
    public final void LLLLLJLJLL(RecyclerView.ViewHolder holder) {
        String uniqueIndex;
        Intrinsics.checkNotNullParameter(holder, "holder");
        C2344601GjP c2344601GjP = (C2344601GjP) holder;
        boolean z = this.x;
        C2345571Gky c2345571Gky = PromotionCategory.Companion;
        PromotionCategory promotionCategoryCl1 = this.f.cl1();
        if (promotionCategoryCl1 != null) {
            uniqueIndex = promotionCategoryCl1.getUniqueIndex();
        } else {
            uniqueIndex = null;
        }
        c2345571Gky.getClass();
        c2344601GjP.h2(z, LLLLLLLZIL(C2345571Gky.LIZIZ(uniqueIndex)), this.e, this.s, this.f);
    }

    public final boolean LLLLLLLZIL(boolean z) {
        C1358710lLu ecom_live_promotion_list_hint_har_opt_config = ECLiveABUtils.INSTANCE.getECOM_LIVE_PROMOTION_LIST_HINT_HAR_OPT_CONFIG();
        if (this.v && !this.w && ecom_live_promotion_list_hint_har_opt_config.LIZIZ()) {
            if (ecom_live_promotion_list_hint_har_opt_config.LIZ() != 0) {
                if (z && ecom_live_promotion_list_hint_har_opt_config.LIZ() == 2) {
                    return true;
                }
                return false;
            }
            return true;
        }
        return false;
    }

    public final void LLLLLLZZ(boolean z) {
        String uniqueIndex;
        if (!this.i.a) {
            if (z) {
                if (true != this.d) {
                    this.d = true;
                    LLLLLLZ(true);
                    return;
                }
                return;
            }
            if (this.x) {
                return;
            }
            C2345571Gky c2345571Gky = PromotionCategory.Companion;
            PromotionCategory promotionCategoryCl1 = this.f.cl1();
            if (promotionCategoryCl1 != null) {
                uniqueIndex = promotionCategoryCl1.getUniqueIndex();
            } else {
                uniqueIndex = null;
            }
            c2345571Gky.getClass();
            if (LLLLLLLZIL(C2345571Gky.LIZIZ(uniqueIndex)) || !this.d) {
                return;
            }
            this.d = false;
            LLLLLLZ(false);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onViewRecycled(RecyclerView.ViewHolder holder) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        super.onViewRecycled(holder);
        if (holder instanceof C0OIF) {
            ((C0OIF) holder).release();
        } else {
            if (!(holder instanceof C621300OIj)) {
                if (!(holder instanceof InterfaceC2344581GjN)) {
                    return;
                }
                ((InterfaceC2344581GjN) holder).LJLLILLLL();
                return;
            }
            holder.getClass();
            throw null;
        }
    }

    @Override // X.AbstractC2342651GgG, androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onViewAttachedToWindow(RecyclerView.ViewHolder holder) {
        C0OIF c0oif;
        PromotionParams promotion;
        C0OP6 c0op6;
        Intrinsics.checkNotNullParameter(holder, "holder");
        super.onViewAttachedToWindow(holder);
        this.h.getRecycledViewPool().setMaxRecycledViews(holder.getItemViewType(), 10);
        if ((holder instanceof C0OIF) && (c0oif = (C0OIF) holder) != null && (promotion = c0oif.getPromotion()) != null && (c0op6 = promotion.a) != null && c0op6.isOnTopExplaining()) {
            this.k.doActionIfNotContains("livesdk_show_product_explaining", c0op6.getPromotionId(), new ALambdaS175S1200000_51("livesdk_show_product_explaining", this, c0op6, 0));
        }
    }

    /* renamed from: com.bytedance.android.livesdk.livecommerce.promotionlist.adapter.LivePromotionListPageAdapter$registerAdapterDataObserver$2, reason: invalid class name */
    public /* synthetic */ class AnonymousClass2 extends FunctionReferenceImpl implements Function2<Integer, Integer, Unit> {
        public AnonymousClass2(Object obj) {
            super(2, obj, LivePromotionListPageAdapter.class, "onItemRangeInserted", "onItemRangeInserted(II)V", 0);
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Integer num, Integer num2) {
            invoke(num.intValue(), num2.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(int i, int i2) {
            LivePromotionListPageAdapter livePromotionListPageAdapter = (LivePromotionListPageAdapter) this.receiver;
            if (i == 1 && livePromotionListPageAdapter.u) {
                livePromotionListPageAdapter.u = false;
                livePromotionListPageAdapter.LLLLLLZZ(false);
            }
            if (i == livePromotionListPageAdapter.d && livePromotionListPageAdapter.getItemCount() == (livePromotionListPageAdapter.d ? 1 : 0) + i2 && livePromotionListPageAdapter.z) {
                if (ECLiveABUtils.INSTANCE.getENABLE_FIX_LIST_SCROLL_BOTTOM() && i2 == 0) {
                    return;
                }
                livePromotionListPageAdapter.z = false;
                if (true == livePromotionListPageAdapter.c) {
                    return;
                }
                livePromotionListPageAdapter.c = true;
                livePromotionListPageAdapter.onShowFooterChanged(true);
                return;
            }
            if (i != (livePromotionListPageAdapter.getItemCount() - 1) - i2 || !livePromotionListPageAdapter.y) {
                return;
            }
            livePromotionListPageAdapter.y = false;
            if (!livePromotionListPageAdapter.c) {
                return;
            }
            livePromotionListPageAdapter.c = false;
            livePromotionListPageAdapter.onShowFooterChanged(false);
        }
    }

    @Override // X.AbstractC2342651GgG
    public final RecyclerView.ViewHolder onCreateBasicViewHolder(ViewGroup parent, int i) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        C0OWC c0owc = C0OWC.LIZLLL;
        final LivePromotionListViewModel livePromotionListViewModel = this.f;
        IPromotionListItemBtmHandler btmHandler = this.l;
        final IItemListHandler itemListHandler = this.f6840m;
        livePromotionListViewModel.getClass();
        Intrinsics.checkNotNullParameter(btmHandler, "btmHandler");
        Intrinsics.checkNotNullParameter(itemListHandler, "itemListHandler");
        ILivePromotionCard iLivePromotionCardCreatePromotionCard = c0owc.createPromotionCard(parent, new LivePromotionCardArgument(LivePromotionCardArgumentKt.toBtmInfo(btmHandler, true), new ILivePromotionCardContainerHandler(livePromotionListViewModel, itemListHandler) { // from class: X.0OP8
            public final IItemListHandler LIZ;
            public final ILiveCommerceService LIZIZ;
            public final /* synthetic */ LivePromotionListViewModel LIZJ;

            @Override // com.bytedance.android.livesdk.livecommerce.promotion.card.ILivePromotionCardContainerHandler
            public final Pair<Integer, Integer> LIZLLL() {
                return null;
            }

            @Override // com.bytedance.android.livesdk.livecommerce.promotion.card.ILivePromotionCardContainerHandler
            public final void promotionCardCloseClick() {
                ILivePromotionCardContainerHandler.DefaultImpls.promotionCardCloseClick(this);
            }

            @Override // com.bytedance.android.livesdk.livecommerce.promotion.card.ILivePromotionCardContainerHandler
            public final Object LIZJ() {
                return this.LIZJ.f6849Y;
            }

            @Override // com.bytedance.android.livesdk.livecommerce.promotion.card.ILivePromotionCardContainerHandler
            public final IPromotionCardTickManager tickManager() {
                return ILivePromotionCardContainerHandler.DefaultImpls.tickManager(this);
            }

            @Override // com.bytedance.android.livesdk.livecommerce.promotion.card.ILivePromotionCardContainerHandler
            public final Map<String, String> LJIIJ() {
                C0OJ7 c0oj7LJ = this.LIZJ.v.LJ();
                if (c0oj7LJ != null) {
                    return c0oj7LJ.LJI;
                }
                return null;
            }

            @Override // com.bytedance.android.livesdk.livecommerce.promotion.card.ILivePromotionCardContainerHandler
            public final IPromotionSimpleSku simpleSkuAbility() {
                return (C0OSM) this.LIZJ.f6846J.getValue();
            }

            @Override // com.bytedance.android.livesdk.livecommerce.promotion.card.ILivePromotionCardContainerHandler
            public final Object LJFF() {
                if (ECLiveABUtils.INSTANCE.getEC_LIVE_OPT_EC_TAG_PERF()) {
                    return this.LIZJ.o.LJJIIJ().LJJIIJZLJL().LJJJJZ();
                }
                return this.LIZJ.Z;
            }

            @Override // com.bytedance.android.livesdk.livecommerce.promotion.card.ILivePromotionCardContainerHandler
            public final InterfaceC624230OTq LJIIIIZZ() {
                return this.LIZJ.o.LJJIIJ().LJJIIJZLJL().LJJLIIIJ();
            }

            @Override // com.bytedance.android.livesdk.livecommerce.promotion.card.ILivePromotionCardContainerHandler
            public final void LIZIZ(C0OP6 promotion) {
                Intrinsics.checkNotNullParameter(promotion, "promotion");
                this.LIZ.LLLZIIL(promotion);
            }

            @Override // com.bytedance.android.livesdk.livecommerce.promotion.card.ILivePromotionCardContainerHandler
            public final void LJII(ECUIPromotion promotion) {
                Intrinsics.checkNotNullParameter(promotion, "promotion");
                this.LIZ.refreshItem(promotion.getPromotionId());
            }

            @Override // com.bytedance.android.livesdk.livecommerce.promotion.card.ILivePromotionCardContainerHandler
            public final InterfaceC623520OQx LJ(BtmModel btmModel) {
                return this.LIZJ.o.LJJIIJ().LJJIIJZLJL().LJJJJ().LIZ("livesdk_live_room", btmModel);
            }

            @Override // com.bytedance.android.livesdk.livecommerce.promotion.card.ILivePromotionCardContainerHandler
            public final void LIZ(String productId) {
                Intrinsics.checkNotNullParameter(productId, "productId");
                C623310OQc c623310OQc = this.LIZJ.M;
                c623310OQc.getClass();
                if (c623310OQc.LIZ.get(productId) == null) {
                    c623310OQc.LIZ.put(productId, new LinkedHashMap());
                }
                Map<String, Long> map = c623310OQc.LIZ.get(productId);
                if (map != null) {
                    map.put("operation_start_time", Long.valueOf(System.currentTimeMillis()));
                }
            }

            @Override // com.bytedance.android.livesdk.livecommerce.promotion.card.ILivePromotionCardContainerHandler
            public final Map<String, Object> LJI(ILivePromotionCardContainerHandler.ContainerPriority key) {
                Map<String, Object> mapGeneraInitialData;
                Map mutableMap;
                Intrinsics.checkNotNullParameter(key, "key");
                int i2 = C0ONT.LIZIZ[key.ordinal()];
                LinkedHashMap linkedHashMap = null;
                if (i2 != 1) {
                    if (i2 == 2) {
                        LivePromotionListViewModel livePromotionListViewModel2 = this.LIZJ;
                        if (livePromotionListViewModel2.j != null) {
                            linkedHashMap = new LinkedHashMap();
                            LivePromotionPageRoomInfo livePromotionPageRoomInfoInvoke = livePromotionListViewModel2.hl1().d.invoke();
                            if (livePromotionPageRoomInfoInvoke != null) {
                                String receiveAddressId = livePromotionPageRoomInfoInvoke.getReceiveAddressId();
                                if (receiveAddressId != null) {
                                    linkedHashMap.put("receive_address_id", receiveAddressId);
                                }
                                String addressType = livePromotionPageRoomInfoInvoke.getAddressType();
                                if (addressType != null) {
                                    linkedHashMap.put("address_type", addressType);
                                }
                                String addressStrategy = livePromotionPageRoomInfoInvoke.getAddressStrategy();
                                if (addressStrategy != null) {
                                    linkedHashMap.put("address_strategy_type", addressStrategy);
                                }
                            }
                        }
                    }
                    return linkedHashMap;
                }
                LivePromotionListViewModel livePromotionListViewModel3 = this.LIZJ;
                livePromotionListViewModel3.getClass();
                LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                if (livePromotionListViewModel3.j != null) {
                    LiveRoomParams liveRoomParams = (LiveRoomParams) livePromotionListViewModel3.hl1().getParamsModel(Reflection.getOrCreateKotlinClass(LiveRoomParams.class));
                    if (liveRoomParams != null && (mapGeneraInitialData = liveRoomParams.generaInitialData()) != null && (mutableMap = MapsKt__MapsKt.toMutableMap(mapGeneraInitialData)) != null) {
                        try {
                            LinkedHashMap linkedHashMap3 = new LinkedHashMap();
                            JSONObject jSONObjectAddToCartEntranceInfo = liveRoomParams.addToCartEntranceInfo();
                            Iterator<String> itKeys = jSONObjectAddToCartEntranceInfo.keys();
                            Intrinsics.checkNotNullExpressionValue(itKeys, "keys(...)");
                            while (itKeys.hasNext()) {
                                String next = itKeys.next();
                                if (!mutableMap.containsKey(next)) {
                                    linkedHashMap3.put(next, jSONObjectAddToCartEntranceInfo.opt(next));
                                }
                            }
                            mutableMap.put("cart_track_params", linkedHashMap3);
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.b.a.li.liv.pro23.vie1.LivePromotionListViewModel", "glig1ini1d", "java/lang/Exception", ProfileManager.VERSION);
                            ECBaseExceptionMonitor.INSTANCE.ensureNotReachHere(e);
                        }
                        linkedHashMap2.putAll(mutableMap);
                    }
                    linkedHashMap2.put("ecom_scene_id", ControllerCenter.LIZIZ(null).LIZ());
                    String liveListChannel = livePromotionListViewModel3.gl1().getLiveListChannel();
                    if (liveListChannel != null) {
                        linkedHashMap2.put("live_list_channel", liveListChannel);
                    }
                }
                return linkedHashMap2;
            }

            /* JADX WARN: Removed duplicated region for block: B:30:0x0084 A[ORIG_RETURN, RETURN] */
            @Override // com.bytedance.android.livesdk.livecommerce.promotion.card.ILivePromotionCardContainerHandler
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final boolean getDecision(com.bytedance.android.livesdk.livecommerce.promotion.card.Decision r5) {
                /*
                    r4 = this;
                    java.lang.String r0 = "key"
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
                    int[] r1 = X.C0ONT.LIZ
                    int r0 = r5.ordinal()
                    r0 = r1[r0]
                    r3 = 0
                    r2 = 1
                    switch(r0) {
                        case 1: goto L6e;
                        case 2: goto L4d;
                        case 3: goto L37;
                        case 4: goto L85;
                        case 5: goto L28;
                        case 6: goto L1f;
                        case 7: goto L18;
                        default: goto L12;
                    }
                L12:
                    kotlin.NoWhenBranchMatchedException r0 = new kotlin.NoWhenBranchMatchedException
                    r0.<init>()
                    throw r0
                L18:
                    com.bytedance.android.livesdk.livecommerce.promotionlist.viewmodel.LivePromotionListViewModel r0 = r4.LIZJ
                    int r0 = r0.L
                    if (r0 != r2) goto L85
                    goto L84
                L1f:
                    com.bytedance.android.livesdk.livecommerce.promotionlist.viewmodel.LivePromotionListViewModel r0 = r4.LIZJ
                    com.bytedance.android.livesdk.livecommerce.promotionlist.base.LivePromotionListScene r1 = r0.K
                    com.bytedance.android.livesdk.livecommerce.promotionlist.base.LivePromotionListScene r0 = com.bytedance.android.livesdk.livecommerce.promotionlist.base.LivePromotionListScene.INSTANT_RETAIL_FUSION
                    if (r1 != r0) goto L85
                    goto L84
                L28:
                    com.bytedance.android.livesdk.livecommerce.promotionlist.viewmodel.LivePromotionListViewModel r0 = r4.LIZJ
                    com.bytedance.android.livesdk.livecommerce.promotionlist.base.LivePromotionListScene r1 = r0.K
                    com.bytedance.android.livesdk.livecommerce.promotionlist.base.LivePromotionListScene r0 = com.bytedance.android.livesdk.livecommerce.promotionlist.base.LivePromotionListScene.INSTANT_RETAIL_FUSION
                    if (r1 == r0) goto L85
                    int r0 = com.bytedance.android.livesdk.livecommerce.utils.EComABUtils.getLiveListCardTitleStyle()
                    if (r0 != r2) goto L85
                    goto L84
                L37:
                    com.bytedance.android.livesdk.livecommerce.utils.ECLiveDegradeHelper r0 = com.bytedance.android.livesdk.livecommerce.utils.ECLiveDegradeHelper.LIZ
                    r0.getClass()
                    com.bytedance.android.livesdk.livecommerce.utils.ECLiveDegradeConfig r0 = com.bytedance.android.livesdk.livecommerce.utils.ECLiveDegradeHelper.LIZIZ()
                    java.lang.Integer r1 = r0.getEnablePromotionListCardSalePointDegrade()
                    java.lang.String r0 = "promotion_list_card_sale_point_degrade"
                    int r0 = com.bytedance.android.livesdk.livecommerce.utils.ECLiveDegradeHelper.LIZ(r1, r0)
                    if (r0 != r2) goto L85
                    goto L84
                L4d:
                    com.bytedance.android.ec.common.api.ILiveCommerceService r0 = r4.LIZIZ
                    if (r0 == 0) goto L58
                    boolean r0 = r0.hideListExplainingAnimForLowDevice()
                    if (r0 != r2) goto L58
                    goto L84
                L58:
                    com.bytedance.android.livesdk.livecommerce.utils.ECLiveDegradeHelper r0 = com.bytedance.android.livesdk.livecommerce.utils.ECLiveDegradeHelper.LIZ
                    r0.getClass()
                    com.bytedance.android.livesdk.livecommerce.utils.ECLiveDegradeConfig r0 = com.bytedance.android.livesdk.livecommerce.utils.ECLiveDegradeHelper.LIZIZ()
                    java.lang.Integer r1 = r0.getEnablePromotionListCardExplainingAnimDegrade()
                    java.lang.String r0 = "promotion_list_card_explaining_anim_degrade"
                    int r0 = com.bytedance.android.livesdk.livecommerce.utils.ECLiveDegradeHelper.LIZ(r1, r0)
                    if (r0 != r2) goto L85
                    goto L84
                L6e:
                    com.bytedance.android.livesdk.livecommerce.utils.ECLiveDegradeHelper r0 = com.bytedance.android.livesdk.livecommerce.utils.ECLiveDegradeHelper.LIZ
                    r0.getClass()
                    com.bytedance.android.livesdk.livecommerce.utils.ECLiveDegradeConfig r0 = com.bytedance.android.livesdk.livecommerce.utils.ECLiveDegradeHelper.LIZIZ()
                    java.lang.Integer r1 = r0.getEnableHotAtmosphereDegrade()
                    java.lang.String r0 = "hot_atmosphere_degrade"
                    int r1 = com.bytedance.android.livesdk.livecommerce.utils.ECLiveDegradeHelper.LIZ(r1, r0)
                    r0 = 2
                    if (r1 < r0) goto L85
                L84:
                    r3 = 1
                L85:
                    return r3
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C0OP8.getDecision(com.bytedance.android.livesdk.livecommerce.promotion.card.Decision):boolean");
            }

            {
                Intrinsics.checkNotNullParameter(itemListHandler, "itemListHandler");
                this.LIZ = itemListHandler;
                this.LIZIZ = (ILiveCommerceService) ECSdk.INSTANCE.getService(ILiveCommerceService.class);
            }

            @Override // com.bytedance.android.livesdk.livecommerce.promotion.card.ILivePromotionCardContainerHandler
            public final boolean LJIIIZ(View cartView, C0OP6 promotion) {
                Intrinsics.checkNotNullParameter(cartView, "cartView");
                Intrinsics.checkNotNullParameter(promotion, "promotion");
                return this.LIZJ.al1(cartView, promotion, null);
            }

            @Override // com.bytedance.android.livesdk.livecommerce.promotion.card.ILivePromotionCardContainerHandler
            public final void getPromotionById(String promotionId, int i2, boolean z) {
                Intrinsics.checkNotNullParameter(promotionId, "promotionId");
                this.LIZ.getPromotionById(promotionId, i2, z);
            }

            /* JADX WARN: Removed duplicated region for block: B:132:0x019b A[PHI: r0
              0x019b: PHI (r0v89 T) = 
              (r0v23 T)
              (r0v27 T)
              (r0v31 T)
              (r0v35 T)
              (r0v39 T)
              (r0v44 T)
              (r0v48 T)
              (r0v52 T)
              (r0v56 T)
              (r0v60 T)
              (r0v64 T)
              (r0v68 T)
              (r0v72 T)
              (r0v76 T)
              (r0v80 T)
              (r0v84 T)
              (r0v88 T)
              (r0v96 T)
             binds: [B:130:0x0198, B:123:0x0183, B:116:0x016e, B:109:0x0159, B:102:0x0144, B:95:0x012f, B:86:0x0112, B:79:0x00fd, B:72:0x00e8, B:65:0x00d3, B:58:0x00be, B:51:0x00a9, B:44:0x0094, B:37:0x007e, B:30:0x0068, B:23:0x0053, B:16:0x003e, B:9:0x0029] A[DONT_GENERATE, DONT_INLINE], RETURN] */
            @Override // com.bytedance.android.livesdk.livecommerce.promotion.card.ILivePromotionCardContainerHandler
            @kotlin.Deprecated(message = "临时兼容，二期改为动态可配")
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final <T> T getSceneStyle(com.bytedance.android.livesdk.livecommerce.promotion.card.ILivePromotionCardContainerHandler.Scene r5, kotlin.reflect.KClass<T> r6, android.content.Context r7) {
                /*
                    Method dump skipped, instructions count: 417
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C0OP8.getSceneStyle(com.bytedance.android.livesdk.livecommerce.promotion.card.ILivePromotionCardContainerHandler$Scene, kotlin.reflect.KClass, android.content.Context):java.lang.Object");
            }
        }, new C0OSL(livePromotionListViewModel), new IReportEventIntercept() { // from class: X.0OMi
            public final Set<String> LIZ = SetsKt__SetsKt.setOf((Object[]) new String[]{"livesdk_explain_replay_entrance_show", "livesdk_explain_apply_entrance_show", "livesdk_show_add_to_cart", "livesdk_unrec_show_product", "livesdk_sku_button_show", "livesdk_show_store_entrance", "livesdk_show_store_info", "livesdk_show_have_seen_label", "livesdk_show_hot_sale", "livesdk_show_invalid_product", "livesdk_product_apply_explain_show"});

            @Override // com.bytedance.android.livesdk.livecommerce.promotion.card.IReportEventIntercept
            public final boolean LIZ(final String eventName, final Map<String, String> eventParams, final String str, C0OP6 c0op6, final Function3<? super String, ? super Map<String, String>, ? super String, Unit> save) {
                ECUIPromotionClientData clientData;
                Intrinsics.checkNotNullParameter(eventName, "eventName");
                Intrinsics.checkNotNullParameter(eventParams, "eventParams");
                Intrinsics.checkNotNullParameter(save, "save");
                if (!this.LIZ.contains(eventName) && !StringsKt__StringsJVMKt.endsWith$default(eventName, "_show", false, 2, null)) {
                    if (Intrinsics.areEqual(eventName, "livesdk_show_product") && c0op6 != null && (clientData = c0op6.getClientData()) != null && !clientData.LIZIZ) {
                        return true;
                    }
                    return false;
                }
                final LivePromotionListViewModel livePromotionListViewModel2 = livePromotionListViewModel;
                C0OP7.LJIILJJIL(new Runnable() { // from class: X.0OMk
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        LivePromotionListViewModel livePromotionListViewModel3 = livePromotionListViewModel2;
                        final Function3<String, Map<String, String>, String, Unit> function3 = save;
                        final String str2 = eventName;
                        final Map<String, String> map = eventParams;
                        final String str3 = str;
                        livePromotionListViewModel3.ia(new Runnable() { // from class: X.01u3
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                function3.invoke(str2, map, str3);
                            }
                        });
                    }
                });
                return true;
            }
        }, livePromotionListViewModel.g), ECLiveABUtils.INSTANCE.getEC_LIVE_LIST_USE_PROMOTION_V2());
        LivePromotionListViewModel livePromotionListViewModel2 = this.f;
        C624190OTm.LIZ(iLivePromotionCardCreatePromotionCard, livePromotionListViewModel2.K, livePromotionListViewModel2.L, LLLLLLLLLL(), LLLLLLLLL(), new ALambdaS935S0100000_51(this, 66));
        return new C0OIF(iLivePromotionCardCreatePromotionCard);
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x005c  */
    @Override // X.AbstractC2342651GgG
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LLLLLJIL(androidx.recyclerview.widget.RecyclerView.ViewHolder r10, int r11, java.util.List<java.lang.Object> r12) {
        /*
            r9 = this;
            java.lang.String r0 = "holder"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r10, r0)
            java.lang.Object r5 = r9.getItem(r11)
            X.1GjY r5 = (X.C2344691GjY) r5
            r3 = 0
            if (r5 == 0) goto L5c
            com.bytedance.android.livesdk.livecommerce.promotionlist.viewmodel.LivePromotionListViewModel r1 = r9.f
            X.0OLk r0 = r1.j
            if (r0 == 0) goto L5c
            X.0OLk r4 = r1.hl1()
            if (r4 == 0) goto L5c
            java.lang.Class<com.bytedance.android.ec.common.api.jump.model.PromotionParams> r0 = com.bytedance.android.ec.common.api.jump.model.PromotionParams.class
            kotlin.reflect.KClass r2 = kotlin.jvm.internal.Reflection.getOrCreateKotlinClass(r0)
            com.bytedance.android.ec.common.api.jump.model.PromotionParams$Factory r1 = new com.bytedance.android.ec.common.api.jump.model.PromotionParams$Factory
            X.0OP6 r0 = r5.LIZ
            r1.<init>(r0)
            com.bytedance.android.ec.common.api.jump.model.AbsBaseParams r4 = r4.buildParams(r2, r1)
            com.bytedance.android.ec.common.api.jump.model.PromotionParams r4 = (com.bytedance.android.ec.common.api.jump.model.PromotionParams) r4
        L2d:
            boolean r0 = r10 instanceof X.C0OIF
            if (r0 == 0) goto Lca
            if (r12 == 0) goto L37
            java.lang.Object r3 = kotlin.collections.CollectionsKt.firstOrNull(r12)
        L37:
            boolean r0 = r3 instanceof com.bytedance.android.ec.common.api.UpdateLocalViewType
            if (r0 == 0) goto L3f
            com.bytedance.android.ec.common.api.UpdateLocalViewType r3 = (com.bytedance.android.ec.common.api.UpdateLocalViewType) r3
            if (r3 != 0) goto L41
        L3f:
            com.bytedance.android.ec.common.api.UpdateLocalViewType r3 = com.bytedance.android.ec.common.api.UpdateLocalViewType.UPDATE_ALL
        L41:
            if (r4 == 0) goto L6f
            r2 = r10
            X.0OIF r2 = (X.C0OIF) r2
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r0)
            int[] r1 = X.C0OTB.LIZ
            int r0 = r3.ordinal()
            r0 = r1[r0]
            switch(r0) {
                case 1: goto L5e;
                case 2: goto L5e;
                case 3: goto L61;
                case 4: goto L64;
                case 5: goto L67;
                case 6: goto L6a;
                default: goto L56;
            }
        L56:
            kotlin.NoWhenBranchMatchedException r0 = new kotlin.NoWhenBranchMatchedException
            r0.<init>()
            throw r0
        L5c:
            r4 = r3
            goto L2d
        L5e:
            com.bytedance.android.livesdk.livecommerce.promotion.card.UpdateType r0 = com.bytedance.android.livesdk.livecommerce.promotion.card.UpdateType.UPDATE_ALL
            goto L6c
        L61:
            com.bytedance.android.livesdk.livecommerce.promotion.card.UpdateType r0 = com.bytedance.android.livesdk.livecommerce.promotion.card.UpdateType.VIEW_RECYCLED
            goto L6c
        L64:
            com.bytedance.android.livesdk.livecommerce.promotion.card.UpdateType r0 = com.bytedance.android.livesdk.livecommerce.promotion.card.UpdateType.HOT_ATMOSPHERE
            goto L6c
        L67:
            com.bytedance.android.livesdk.livecommerce.promotion.card.UpdateType r0 = com.bytedance.android.livesdk.livecommerce.promotion.card.UpdateType.UPDATE_EXPOSE
            goto L6c
        L6a:
            com.bytedance.android.livesdk.livecommerce.promotion.card.UpdateType r0 = com.bytedance.android.livesdk.livecommerce.promotion.card.UpdateType.UPDATE_BUTTON_INFO
        L6c:
            r2.LLLIL(r4, r0)
        L6f:
            com.bytedance.android.livesdk.livecommerce.promotionlist.viewmodel.LivePromotionListViewModel r0 = r9.f
            com.bytedance.android.livesdk.livecommerce.promotionlist.model.LivePromotionPageRoomInfo r0 = r0.I
            r2 = 2
            if (r0 == 0) goto Lc3
            int r0 = r0.getRoomType()
            if (r0 != r2) goto Lc3
            r0 = r10
            X.0OIF r0 = (X.C0OIF) r0
            com.bytedance.android.livesdk.livecommerce.promotion.card.ILivePromotionCard r3 = r0.a
            com.bytedance.android.livesdk.livecommerce.promotionlist.viewmodel.LivePromotionListViewModel r0 = r9.f
            com.bytedance.android.livesdk.livecommerce.promotionlist.base.LivePromotionListScene r4 = r0.K
            int r5 = r0.L
            X.0OIJ r6 = r9.LLLLLLLLLL()
            X.0OTn r7 = r9.LLLLLLLLL()
            kotlin.jvm.internal.ALambdaS935S0100000_51 r8 = new kotlin.jvm.internal.ALambdaS935S0100000_51
            r0 = 65
            r8.<init>(r9, r0)
            X.C624190OTm.LIZ(r3, r4, r5, r6, r7, r8)
            com.bytedance.android.livesdk.livecommerce.promotionlist.viewmodel.LivePromotionListViewModel r0 = r9.f
            com.bytedance.android.livesdk.livecommerce.promotionlist.base.LivePromotionListScene r1 = r0.K
            com.bytedance.android.livesdk.livecommerce.promotionlist.base.LivePromotionListScene r0 = com.bytedance.android.livesdk.livecommerce.promotionlist.base.LivePromotionListScene.INSTANT_RETAIL_FUSION
            if (r1 != r0) goto Lc3
            android.view.View r4 = r10.itemView
            java.lang.String r0 = "itemView"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r4, r0)
            java.lang.Integer r0 = java.lang.Integer.valueOf(r2)
            int r3 = com.bytedance.android.livesdk.livecommerce.utils.UtilityKotlinExtentionsKt.LIZJ(r0)
            java.lang.Integer r0 = java.lang.Integer.valueOf(r2)
            int r2 = com.bytedance.android.livesdk.livecommerce.utils.UtilityKotlinExtentionsKt.LIZJ(r0)
            int r1 = r4.getPaddingLeft()
            int r0 = r4.getPaddingRight()
            r4.setPadding(r1, r3, r0, r2)
        Lc3:
            X.1GjO r0 = r9.n
            if (r0 == 0) goto Lca
            r0.LIZ()
        Lca:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.livecommerce.promotionlist.adapter.LivePromotionListPageAdapter.LLLLLJIL(androidx.recyclerview.widget.RecyclerView$ViewHolder, int, java.util.List):void");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v8, types: [X.1ALy] */
    public LivePromotionListPageAdapter(LifecycleOwner lifecycleOwner, LivePromotionListViewModel vm, C2345361Gkd footerViewModel, PromotionRecyclerView recyclerView, PromotionLinearLayoutManager layoutManager, C2344781Gjh c2344781Gjh, ECEventHistoryMap eventMap, C622710ONu promotionListItemBtmHandler, C2344661GjV itemRefreshHandler, C2344711Gja c2344711Gja) {
        String uniqueIndex;
        super(new DiffUtil.ItemCallback<C2344691GjY>() { // from class: X.1ALy
            @Override // androidx.recyclerview.widget.DiffUtil.ItemCallback
            public final boolean areContentsTheSame(C2344691GjY p0, C2344691GjY p1) {
                Intrinsics.checkNotNullParameter(p0, "p0");
                Intrinsics.checkNotNullParameter(p1, "p1");
                return false;
            }

            @Override // androidx.recyclerview.widget.DiffUtil.ItemCallback
            public final boolean areItemsTheSame(C2344691GjY p0, C2344691GjY p1) {
                Intrinsics.checkNotNullParameter(p0, "p0");
                Intrinsics.checkNotNullParameter(p1, "p1");
                return false;
            }
        });
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(vm, "vm");
        Intrinsics.checkNotNullParameter(footerViewModel, "footerViewModel");
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        Intrinsics.checkNotNullParameter(layoutManager, "layoutManager");
        Intrinsics.checkNotNullParameter(eventMap, "eventMap");
        Intrinsics.checkNotNullParameter(promotionListItemBtmHandler, "promotionListItemBtmHandler");
        Intrinsics.checkNotNullParameter(itemRefreshHandler, "itemRefreshHandler");
        this.e = lifecycleOwner;
        this.f = vm;
        this.g = footerViewModel;
        this.h = recyclerView;
        this.i = layoutManager;
        this.j = c2344781Gjh;
        this.k = eventMap;
        this.l = promotionListItemBtmHandler;
        this.f6840m = itemRefreshHandler;
        this.n = c2344711Gja;
        this.o = new LinkedHashSet();
        this.p = new LinkedHashSet();
        this.q = new LinkedHashSet();
        C2345571Gky c2345571Gky = PromotionCategory.Companion;
        PromotionCategory promotionCategoryCl1 = vm.cl1();
        if (promotionCategoryCl1 != null) {
            uniqueIndex = promotionCategoryCl1.getUniqueIndex();
        } else {
            uniqueIndex = null;
        }
        c2345571Gky.getClass();
        if (LLLLLLLZIL(C2345571Gky.LIZIZ(uniqueIndex))) {
            if (true != this.d) {
                this.d = true;
                LLLLLLZ(true);
            }
        } else if (this.d) {
            this.d = false;
            LLLLLLZ(false);
        }
        C2330211G3c.LIZJ(vm, lifecycleOwner, Reflection.getOrCreateKotlinClass(C2344611GjQ.class), new ALambdaS935S0100000_51(this, 60));
        C2330211G3c.LIZJ(vm, lifecycleOwner, Reflection.getOrCreateKotlinClass(C2344551GjK.class), new ALambdaS935S0100000_51(this, 61));
        if (ECLiveABUtils.INSTANCE.getECOM_LIVE_PROMOTION_LIST_HINT_HAR_OPT_CONFIG().LIZIZ()) {
            C2308241FGp.LIZ(vm, lifecycleOwner, new PropertyReference1Impl() { // from class: com.bytedance.android.livesdk.livecommerce.promotionlist.adapter.LivePromotionListPageAdapter.3
                @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
                public Object get(Object obj) {
                    return ((C2345151GkI) obj).LJFF;
                }
            }, new ALambdaS935S0100000_51(this, 62));
            C2330211G3c.LIZJ(vm, lifecycleOwner, Reflection.getOrCreateKotlinClass(C2344761Gjf.class), new ALambdaS935S0100000_51(this, 63));
            C2330211G3c.LIZJ(vm, lifecycleOwner, Reflection.getOrCreateKotlinClass(C2344541GjJ.class), new ALambdaS935S0100000_51(this, 64));
        }
    }
}
