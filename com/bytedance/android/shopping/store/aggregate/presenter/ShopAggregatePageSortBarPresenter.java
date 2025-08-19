package com.bytedance.android.shopping.store.aggregate.presenter;

import X.C0NRN;
import X.C0NRO;
import X.C0NRP;
import X.InterfaceC598170NRk;
import X.InterfaceC598180NRl;
import X.InterfaceC598190NRm;
import Y.AObjectS152S0100000_14;
import androidx.fragment.app.Fragment;
import com.bytedance.android.btm.api.model.PageFinder;
import com.bytedance.android.ec.store.product.holder.LayoutTypes;
import com.bytedance.android.ec.store.sortbar.ECStoreSortBarBasePresenter;
import com.bytedance.android.shopping.store.aggregate.AggregatePageTypes;
import com.bytedance.android.shopping.store.aggregate.presenter.ShopAggregatePageSortBarPresenter;
import com.bytedance.android.shopping.store.aggregate.viewmodel.ShopAggregatePageProductViewModel;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.ALambdaS845S0100000_14;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class ShopAggregatePageSortBarPresenter extends ECStoreSortBarBasePresenter {
    public final Lazy d;
    public boolean e;
    public final C0NRO f;
    public final C0NRP g;
    public final C0NRN h;

    @Override // com.bytedance.android.ec.store.sortbar.ECStoreSortBarBasePresenter
    public final InterfaceC598180NRl LLJL() {
        return this.g;
    }

    @Override // com.bytedance.android.ec.store.sortbar.ECStoreSortBarBasePresenter
    public final InterfaceC598190NRm LLJLIL() {
        return this.h;
    }

    @Override // com.bytedance.android.ec.store.sortbar.ECStoreSortBarBasePresenter
    public final InterfaceC598170NRk LLJLILLLLZIIL() {
        return this.f;
    }

    public final ShopAggregatePageProductViewModel LLJLLL() {
        return (ShopAggregatePageProductViewModel) this.d.getValue();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v3, types: [X.0NRO] */
    /* JADX WARN: Type inference failed for: r0v4, types: [X.0NRP] */
    /* JADX WARN: Type inference failed for: r0v5, types: [X.0NRN] */
    public ShopAggregatePageSortBarPresenter(Fragment fragment) {
        super(fragment);
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.d = LazyKt__LazyJVMKt.lazy(new ALambdaS845S0100000_14(this, 355));
        this.f = new InterfaceC598170NRk() { // from class: X.0NRO
            @Override // X.InterfaceC598170NRk
            public final void LIZIZ(LayoutTypes layoutType) {
                Intrinsics.checkNotNullParameter(layoutType, "layoutType");
            }

            @Override // X.InterfaceC598170NRk
            public final void LJ() {
            }

            @Override // X.InterfaceC598170NRk
            public final void isInShop() {
            }

            @Override // X.InterfaceC598170NRk
            public final Boolean LJIIIZ() {
                return Boolean.FALSE;
            }

            @Override // X.InterfaceC598170NRk
            public final void LIZ() {
                this.LIZ.LLJLLL().f7219t = true;
            }

            @Override // X.InterfaceC598170NRk
            public final C602430NdG<List<C0NR5>> LIZLLL() {
                return this.LIZ.LLJLLL().g;
            }

            @Override // X.InterfaceC598170NRk
            public final String LJIIIIZZ() {
                return this.LIZ.LLJLLL().Zk1().getSecShopId();
            }

            @Override // X.InterfaceC598170NRk
            public final C602430NdG<LayoutTypes> getLayoutType() {
                return this.LIZ.LLJLLL().r;
            }

            @Override // X.InterfaceC598170NRk
            public final boolean LIZJ() {
                return Intrinsics.areEqual(this.LIZ.LLJLLL().Zk1().getPageType(), AggregatePageTypes.CLASSIFICATION.getType());
            }

            @Override // X.InterfaceC598170NRk
            public final void LJFF(LayoutTypes layoutType) {
                Intrinsics.checkNotNullParameter(layoutType, "layoutType");
                C602430NdG<LayoutTypes> c602430NdG = this.LIZ.LLJLLL().r;
                if (c602430NdG.getValue() != layoutType) {
                    c602430NdG.setValue(layoutType);
                }
            }

            @Override // X.InterfaceC598170NRk
            public final void LJII(List<C0NR5> sortTypes) {
                Object next;
                C0NR5 c0nr5;
                Intrinsics.checkNotNullParameter(sortTypes, "sortTypes");
                Iterator<T> it = sortTypes.iterator();
                while (true) {
                    if (it.hasNext()) {
                        next = it.next();
                        if (((C0NR5) next).c) {
                            break;
                        }
                    } else {
                        next = null;
                        break;
                    }
                }
                if (next == null && (c0nr5 = (C0NR5) CollectionsKt___CollectionsKt.firstOrNull((List) sortTypes)) != null) {
                    c0nr5.c = true;
                }
                ShopAggregatePageSortBarPresenter shopAggregatePageSortBarPresenter = this.LIZ;
                if (!shopAggregatePageSortBarPresenter.e) {
                    shopAggregatePageSortBarPresenter.e = true;
                    shopAggregatePageSortBarPresenter.LLJLLL().g.LIZIZ(shopAggregatePageSortBarPresenter.getFragment(), new AObjectS152S0100000_14(shopAggregatePageSortBarPresenter, 30), false);
                }
            }

            @Override // X.InterfaceC598170NRk
            public final void LJI(Integer num, Long l) {
                this.LIZ.LLJLLL().u.setValue(0);
                ShopAggregatePageProductViewModel shopAggregatePageProductViewModelLLJLLL = this.LIZ.LLJLLL();
                shopAggregatePageProductViewModelLLJLLL.c.setSort(num);
                shopAggregatePageProductViewModelLLJLLL.c.setSortType(l);
                shopAggregatePageProductViewModelLLJLLL.refresh();
            }
        };
        this.g = new InterfaceC598180NRl() { // from class: X.0NRP
            @Override // X.InterfaceC598180NRl
            public final void LIZ(C0NR5 sortType) {
                Intrinsics.checkNotNullParameter(sortType, "sortType");
                if (Intrinsics.areEqual(this.LIZ.LLJLLL().Zk1().getPageType(), AggregatePageTypes.LIVE_STORE.getType())) {
                    this.LIZ.LLJLLL().clearEventParams();
                    this.LIZ.LLJLLL().doEventAction("livesdk_click_ecommerce_store_sort", TuplesKt.to("EVENT_ORIGIN_FEATURE", "TEMAI"), TuplesKt.to("author_id", this.LIZ.LLJLLL().Zk1().getStoreAccountParam().getUserId()), TuplesKt.to("entrance_location", "livestore"), TuplesKt.to("order_type", sortType.b), TuplesKt.to("store_type", "shop"));
                } else {
                    ShopAggregatePageProductViewModel shopAggregatePageProductViewModelLLJLLL = this.LIZ.LLJLLL();
                    PageFinder pageFinderVia = PageFinder.via(this.LIZ.getView());
                    Intrinsics.checkNotNullExpressionValue(pageFinderVia, "via(...)");
                    shopAggregatePageProductViewModelLLJLLL.doAnyEventActionWithBtm("a1.b56317.c2429.d57203", pageFinderVia, "click_ecommerce_store_sort", MapsKt__MapsKt.mapOf(TuplesKt.to("order_type", sortType.b), TuplesKt.to("order_ascending", String.valueOf(sortType.e))), new Pair[0]);
                }
            }
        };
        this.h = new InterfaceC598190NRm() { // from class: X.0NRN
            /* JADX WARN: Removed duplicated region for block: B:11:0x00fb  */
            @Override // X.InterfaceC598190NRm
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void LIZ() {
                /*
                    r6 = this;
                    com.bytedance.android.shopping.store.aggregate.presenter.ShopAggregatePageSortBarPresenter r0 = r6.LIZ
                    com.bytedance.android.shopping.store.aggregate.viewmodel.ShopAggregatePageProductViewModel r3 = r0.LLJLLL()
                    r0 = 10
                    kotlin.Pair[] r2 = new kotlin.Pair[r0]
                    java.lang.String r1 = "store_type"
                    java.lang.String r0 = "shop"
                    kotlin.Pair r1 = kotlin.TuplesKt.to(r1, r0)
                    r0 = 0
                    r2[r0] = r1
                    com.bytedance.android.shopping.store.aggregate.presenter.ShopAggregatePageSortBarPresenter r0 = r6.LIZ
                    com.bytedance.android.shopping.store.aggregate.viewmodel.ShopAggregatePageProductViewModel r0 = r0.LLJLLL()
                    com.bytedance.android.shopping.store.aggregate.ShopAggregateParam r0 = r0.Zk1()
                    com.bytedance.android.ec.store.common.param.StoreAccountParam r0 = r0.getStoreAccountParam()
                    java.lang.String r1 = r0.getUserId()
                    java.lang.String r0 = "author_id"
                    kotlin.Pair r0 = kotlin.TuplesKt.to(r0, r1)
                    r5 = 1
                    r2[r5] = r0
                    com.bytedance.android.shopping.store.aggregate.presenter.ShopAggregatePageSortBarPresenter r0 = r6.LIZ
                    com.bytedance.android.shopping.store.aggregate.viewmodel.ShopAggregatePageProductViewModel r0 = r0.LLJLLL()
                    com.bytedance.android.shopping.store.aggregate.ShopAggregateParam r0 = r0.Zk1()
                    java.lang.String r1 = r0.getShopId()
                    java.lang.String r0 = "shop_id"
                    kotlin.Pair r0 = kotlin.TuplesKt.to(r0, r1)
                    r4 = 2
                    r2[r4] = r0
                    com.bytedance.android.shopping.store.aggregate.presenter.ShopAggregatePageSortBarPresenter r0 = r6.LIZ
                    com.bytedance.android.shopping.store.aggregate.viewmodel.ShopAggregatePageProductViewModel r0 = r0.LLJLLL()
                    com.bytedance.android.shopping.store.aggregate.ShopAggregateParam r0 = r0.Zk1()
                    java.lang.Integer r0 = r0.getFollowStatus()
                    java.lang.String r1 = java.lang.String.valueOf(r0)
                    java.lang.String r0 = "follow_status"
                    kotlin.Pair r1 = kotlin.TuplesKt.to(r0, r1)
                    r0 = 3
                    r2[r0] = r1
                    com.bytedance.android.shopping.store.aggregate.presenter.ShopAggregatePageSortBarPresenter r0 = r6.LIZ
                    com.bytedance.android.shopping.store.aggregate.viewmodel.ShopAggregatePageProductViewModel r0 = r0.LLJLLL()
                    com.bytedance.android.shopping.store.aggregate.ShopAggregateParam r0 = r0.Zk1()
                    java.lang.String r1 = r0.getEntranceLocation()
                    java.lang.String r0 = "entrance_location"
                    kotlin.Pair r1 = kotlin.TuplesKt.to(r0, r1)
                    r0 = 4
                    r2[r0] = r1
                    com.bytedance.android.shopping.store.aggregate.presenter.ShopAggregatePageSortBarPresenter r0 = r6.LIZ
                    com.bytedance.android.shopping.store.aggregate.viewmodel.ShopAggregatePageProductViewModel r0 = r0.LLJLLL()
                    com.bytedance.android.shopping.store.aggregate.ShopAggregateParam r0 = r0.Zk1()
                    java.lang.String r1 = r0.getStoreSourcePage()
                    java.lang.String r0 = "store_source_page"
                    kotlin.Pair r1 = kotlin.TuplesKt.to(r0, r1)
                    r0 = 5
                    r2[r0] = r1
                    com.bytedance.android.shopping.store.aggregate.presenter.ShopAggregatePageSortBarPresenter r0 = r6.LIZ
                    com.bytedance.android.shopping.store.aggregate.viewmodel.ShopAggregatePageProductViewModel r0 = r0.LLJLLL()
                    com.bytedance.android.shopping.store.aggregate.ShopAggregateParam r0 = r0.Zk1()
                    java.lang.String r1 = r0.getStoreSourceMethod()
                    java.lang.String r0 = "store_source_method"
                    kotlin.Pair r1 = kotlin.TuplesKt.to(r0, r1)
                    r0 = 6
                    r2[r0] = r1
                    com.bytedance.android.shopping.store.aggregate.presenter.ShopAggregatePageSortBarPresenter r0 = r6.LIZ
                    com.bytedance.android.shopping.store.aggregate.viewmodel.ShopAggregatePageProductViewModel r0 = r0.LLJLLL()
                    com.bytedance.android.shopping.store.aggregate.ShopAggregateParam r0 = r0.Zk1()
                    java.lang.String r1 = r0.getStoreGroupType()
                    java.lang.String r0 = "store_group_type"
                    kotlin.Pair r1 = kotlin.TuplesKt.to(r0, r1)
                    r0 = 7
                    r2[r0] = r1
                    com.bytedance.android.shopping.store.aggregate.presenter.ShopAggregatePageSortBarPresenter r0 = r6.LIZ
                    com.bytedance.android.shopping.store.aggregate.viewmodel.ShopAggregatePageProductViewModel r0 = r0.LLJLLL()
                    X.0NdG<com.bytedance.android.ec.store.product.holder.LayoutTypes> r0 = r0.r
                    java.lang.Object r0 = r0.getValue()
                    com.bytedance.android.ec.store.product.holder.LayoutTypes r0 = (com.bytedance.android.ec.store.product.holder.LayoutTypes) r0
                    if (r0 == 0) goto Lfb
                    int[] r1 = X.C0NOQ.LIZ
                    int r0 = r0.ordinal()
                    r0 = r1[r0]
                    if (r0 == r5) goto Lf8
                    if (r0 != r4) goto Lfb
                    java.lang.String r1 = "double_product"
                Ldc:
                    java.lang.String r0 = "switch_type"
                    kotlin.Pair r1 = kotlin.TuplesKt.to(r0, r1)
                    r0 = 8
                    r2[r0] = r1
                    java.lang.String r1 = "tab_name"
                    java.lang.String r0 = "classification"
                    kotlin.Pair r1 = kotlin.TuplesKt.to(r1, r0)
                    r0 = 9
                    r2[r0] = r1
                    java.lang.String r0 = "store_product_form_switch_show"
                    r3.doEventAction(r0, r2)
                    return
                Lf8:
                    java.lang.String r1 = "single_product"
                    goto Ldc
                Lfb:
                    r1 = 0
                    goto Ldc
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C0NRN.LIZ():void");
            }

            /* JADX WARN: Removed duplicated region for block: B:11:0x00fb  */
            @Override // X.InterfaceC598190NRm
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void onClick() {
                /*
                    r6 = this;
                    com.bytedance.android.shopping.store.aggregate.presenter.ShopAggregatePageSortBarPresenter r0 = r6.LIZ
                    com.bytedance.android.shopping.store.aggregate.viewmodel.ShopAggregatePageProductViewModel r3 = r0.LLJLLL()
                    r0 = 10
                    kotlin.Pair[] r2 = new kotlin.Pair[r0]
                    com.bytedance.android.shopping.store.aggregate.presenter.ShopAggregatePageSortBarPresenter r0 = r6.LIZ
                    com.bytedance.android.shopping.store.aggregate.viewmodel.ShopAggregatePageProductViewModel r0 = r0.LLJLLL()
                    com.bytedance.android.shopping.store.aggregate.ShopAggregateParam r0 = r0.Zk1()
                    com.bytedance.android.ec.store.common.param.StoreAccountParam r0 = r0.getStoreAccountParam()
                    java.lang.String r1 = r0.getUserId()
                    java.lang.String r0 = "author_id"
                    kotlin.Pair r1 = kotlin.TuplesKt.to(r0, r1)
                    r0 = 0
                    r2[r0] = r1
                    java.lang.String r1 = "store_type"
                    java.lang.String r0 = "shop"
                    kotlin.Pair r0 = kotlin.TuplesKt.to(r1, r0)
                    r5 = 1
                    r2[r5] = r0
                    com.bytedance.android.shopping.store.aggregate.presenter.ShopAggregatePageSortBarPresenter r0 = r6.LIZ
                    com.bytedance.android.shopping.store.aggregate.viewmodel.ShopAggregatePageProductViewModel r0 = r0.LLJLLL()
                    com.bytedance.android.shopping.store.aggregate.ShopAggregateParam r0 = r0.Zk1()
                    java.lang.String r1 = r0.getShopId()
                    java.lang.String r0 = "shop_id"
                    kotlin.Pair r0 = kotlin.TuplesKt.to(r0, r1)
                    r4 = 2
                    r2[r4] = r0
                    com.bytedance.android.shopping.store.aggregate.presenter.ShopAggregatePageSortBarPresenter r0 = r6.LIZ
                    com.bytedance.android.shopping.store.aggregate.viewmodel.ShopAggregatePageProductViewModel r0 = r0.LLJLLL()
                    com.bytedance.android.shopping.store.aggregate.ShopAggregateParam r0 = r0.Zk1()
                    java.lang.Integer r0 = r0.getFollowStatus()
                    java.lang.String r1 = java.lang.String.valueOf(r0)
                    java.lang.String r0 = "follow_status"
                    kotlin.Pair r1 = kotlin.TuplesKt.to(r0, r1)
                    r0 = 3
                    r2[r0] = r1
                    com.bytedance.android.shopping.store.aggregate.presenter.ShopAggregatePageSortBarPresenter r0 = r6.LIZ
                    com.bytedance.android.shopping.store.aggregate.viewmodel.ShopAggregatePageProductViewModel r0 = r0.LLJLLL()
                    com.bytedance.android.shopping.store.aggregate.ShopAggregateParam r0 = r0.Zk1()
                    java.lang.String r1 = r0.getEntranceLocation()
                    java.lang.String r0 = "entrance_location"
                    kotlin.Pair r1 = kotlin.TuplesKt.to(r0, r1)
                    r0 = 4
                    r2[r0] = r1
                    com.bytedance.android.shopping.store.aggregate.presenter.ShopAggregatePageSortBarPresenter r0 = r6.LIZ
                    com.bytedance.android.shopping.store.aggregate.viewmodel.ShopAggregatePageProductViewModel r0 = r0.LLJLLL()
                    com.bytedance.android.shopping.store.aggregate.ShopAggregateParam r0 = r0.Zk1()
                    java.lang.String r1 = r0.getStoreSourcePage()
                    java.lang.String r0 = "store_source_page"
                    kotlin.Pair r1 = kotlin.TuplesKt.to(r0, r1)
                    r0 = 5
                    r2[r0] = r1
                    com.bytedance.android.shopping.store.aggregate.presenter.ShopAggregatePageSortBarPresenter r0 = r6.LIZ
                    com.bytedance.android.shopping.store.aggregate.viewmodel.ShopAggregatePageProductViewModel r0 = r0.LLJLLL()
                    com.bytedance.android.shopping.store.aggregate.ShopAggregateParam r0 = r0.Zk1()
                    java.lang.String r1 = r0.getStoreSourceMethod()
                    java.lang.String r0 = "store_source_method"
                    kotlin.Pair r1 = kotlin.TuplesKt.to(r0, r1)
                    r0 = 6
                    r2[r0] = r1
                    com.bytedance.android.shopping.store.aggregate.presenter.ShopAggregatePageSortBarPresenter r0 = r6.LIZ
                    com.bytedance.android.shopping.store.aggregate.viewmodel.ShopAggregatePageProductViewModel r0 = r0.LLJLLL()
                    com.bytedance.android.shopping.store.aggregate.ShopAggregateParam r0 = r0.Zk1()
                    java.lang.String r1 = r0.getStoreGroupType()
                    java.lang.String r0 = "store_group_type"
                    kotlin.Pair r1 = kotlin.TuplesKt.to(r0, r1)
                    r0 = 7
                    r2[r0] = r1
                    com.bytedance.android.shopping.store.aggregate.presenter.ShopAggregatePageSortBarPresenter r0 = r6.LIZ
                    com.bytedance.android.shopping.store.aggregate.viewmodel.ShopAggregatePageProductViewModel r0 = r0.LLJLLL()
                    X.0NdG<com.bytedance.android.ec.store.product.holder.LayoutTypes> r0 = r0.r
                    java.lang.Object r0 = r0.getValue()
                    com.bytedance.android.ec.store.product.holder.LayoutTypes r0 = (com.bytedance.android.ec.store.product.holder.LayoutTypes) r0
                    if (r0 == 0) goto Lfb
                    int[] r1 = X.C0NOQ.LIZ
                    int r0 = r0.ordinal()
                    r0 = r1[r0]
                    if (r0 == r5) goto Lf8
                    if (r0 != r4) goto Lfb
                    java.lang.String r1 = "double_product"
                Ldc:
                    java.lang.String r0 = "switch_type"
                    kotlin.Pair r1 = kotlin.TuplesKt.to(r0, r1)
                    r0 = 8
                    r2[r0] = r1
                    java.lang.String r1 = "tab_name"
                    java.lang.String r0 = "classification"
                    kotlin.Pair r1 = kotlin.TuplesKt.to(r1, r0)
                    r0 = 9
                    r2[r0] = r1
                    java.lang.String r0 = "store_product_form_switch_click"
                    r3.doEventAction(r0, r2)
                    return
                Lf8:
                    java.lang.String r1 = "single_product"
                    goto Ldc
                Lfb:
                    r1 = 0
                    goto Ldc
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C0NRN.onClick():void");
            }
        };
    }
}
