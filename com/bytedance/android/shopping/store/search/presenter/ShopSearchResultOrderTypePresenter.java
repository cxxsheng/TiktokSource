package com.bytedance.android.shopping.store.search.presenter;

import X.C0NRR;
import X.C0NRS;
import X.C598330NSa;
import X.C598380NSf;
import X.InterfaceC598170NRk;
import X.InterfaceC598180NRl;
import X.InterfaceC598190NRm;
import Y.AObjectS152S0100000_14;
import androidx.fragment.app.Fragment;
import com.bytedance.android.btm.api.model.PageFinder;
import com.bytedance.android.ec.store.product.holder.LayoutTypes;
import com.bytedance.android.ec.store.sortbar.ECStoreSortBarBasePresenter;
import com.bytedance.android.shopping.store.search.presenter.ShopSearchResultOrderTypePresenter;
import com.bytedance.android.shopping.store.search.router.ECShopSearchParam;
import com.ss.ttm.player.MediaPlayer;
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
public final class ShopSearchResultOrderTypePresenter extends ECStoreSortBarBasePresenter {
    public final Lazy d;
    public boolean e;
    public final C0NRR f;
    public final C598330NSa g;
    public final C0NRS h;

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

    public final C598380NSf LLJLLL() {
        return (C598380NSf) this.d.getValue();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v3, types: [X.0NRR] */
    /* JADX WARN: Type inference failed for: r0v4, types: [X.0NSa] */
    /* JADX WARN: Type inference failed for: r0v5, types: [X.0NRS] */
    public ShopSearchResultOrderTypePresenter(Fragment fragment) {
        super(fragment);
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.d = LazyKt__LazyJVMKt.lazy(new ALambdaS845S0100000_14(this, MediaPlayer.MEDIA_PLAYER_OPTION_LICENSE_FILENAME));
        this.f = new InterfaceC598170NRk() { // from class: X.0NRR
            @Override // X.InterfaceC598170NRk
            public final void LIZIZ(LayoutTypes layoutType) {
                Intrinsics.checkNotNullParameter(layoutType, "layoutType");
            }

            @Override // X.InterfaceC598170NRk
            public final boolean LIZJ() {
                return true;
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
                this.LIZ.LLJLLL().u = true;
            }

            @Override // X.InterfaceC598170NRk
            public final C602430NdG<List<C0NR5>> LIZLLL() {
                return this.LIZ.LLJLLL().e;
            }

            @Override // X.InterfaceC598170NRk
            public final String LJIIIIZZ() {
                return this.LIZ.LLJLLL().Zk1().getSecShopId();
            }

            @Override // X.InterfaceC598170NRk
            public final C602430NdG<LayoutTypes> getLayoutType() {
                return this.LIZ.LLJLLL().s;
            }

            @Override // X.InterfaceC598170NRk
            public final void LJFF(LayoutTypes layoutType) {
                Intrinsics.checkNotNullParameter(layoutType, "layoutType");
                C602430NdG<LayoutTypes> c602430NdG = this.LIZ.LLJLLL().s;
                if (c602430NdG.getValue() != layoutType) {
                    c602430NdG.setValue(layoutType);
                }
            }

            @Override // X.InterfaceC598170NRk
            public final void LJII(List<C0NR5> sortTypes) {
                String str;
                Intrinsics.checkNotNullParameter(sortTypes, "sortTypes");
                Iterator<T> it = sortTypes.iterator();
                while (true) {
                    int i = 0;
                    if (!it.hasNext()) {
                        break;
                    }
                    C0NR5 c0nr5 = (C0NR5) it.next();
                    c0nr5.c = false;
                    if (c0nr5.a == Long.parseLong("3")) {
                        i = 1;
                    }
                    c0nr5.e = i;
                }
                ((C0NR5) CollectionsKt___CollectionsKt.first((List) sortTypes)).c = true;
                ECShopSearchParam eCShopSearchParamZk1 = this.LIZ.LLJLLL().Zk1();
                C0NR5 c0nr52 = (C0NR5) CollectionsKt___CollectionsKt.firstOrNull((List) sortTypes);
                C598380NSf c598380NSfLLJLLL = this.LIZ.LLJLLL();
                PageFinder pageFinderVia = PageFinder.via(this.LIZ.getView());
                Intrinsics.checkNotNullExpressionValue(pageFinderVia, "via(...)");
                Pair[] pairArr = new Pair[9];
                pairArr[0] = TuplesKt.to("store_type", "shop");
                pairArr[1] = TuplesKt.to("author_id", eCShopSearchParamZk1.getAuthorId());
                pairArr[2] = TuplesKt.to("shop_id", eCShopSearchParamZk1.getShopId());
                pairArr[3] = TuplesKt.to("follow_status", String.valueOf(eCShopSearchParamZk1.getFollowStatus()));
                pairArr[4] = TuplesKt.to("entrance_info", eCShopSearchParamZk1.getEntranceInfo());
                pairArr[5] = TuplesKt.to("page_name", "store_search_result");
                Integer numValueOf = null;
                if (c0nr52 != null) {
                    str = c0nr52.b;
                } else {
                    str = null;
                }
                pairArr[6] = TuplesKt.to("order_type", str);
                pairArr[7] = TuplesKt.to("click_type", "default");
                if (c0nr52 != null) {
                    numValueOf = Integer.valueOf(c0nr52.e);
                }
                pairArr[8] = TuplesKt.to("order_ascending", String.valueOf(numValueOf));
                c598380NSfLLJLLL.doAnyEventActionWithBtm("a1.b7881.c9580.d67356", pageFinderVia, "click_ecommerce_store_sort", MapsKt__MapsKt.mapOf(pairArr), new Pair[0]);
                ShopSearchResultOrderTypePresenter shopSearchResultOrderTypePresenter = this.LIZ;
                if (!shopSearchResultOrderTypePresenter.e) {
                    shopSearchResultOrderTypePresenter.e = true;
                    shopSearchResultOrderTypePresenter.LLJLLL().e.LIZIZ(shopSearchResultOrderTypePresenter.getFragment(), new AObjectS152S0100000_14(shopSearchResultOrderTypePresenter, 257), false);
                }
            }

            @Override // X.InterfaceC598170NRk
            public final void LJI(Integer num, Long l) {
                C598380NSf c598380NSfLLJLLL = this.LIZ.LLJLLL();
                c598380NSfLLJLLL.b.setSort(num);
                c598380NSfLLJLLL.b.setSortType(l);
                c598380NSfLLJLLL.refresh();
            }
        };
        this.g = new InterfaceC598180NRl() { // from class: X.0NSa
            /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
            /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
            /* JADX WARN: Removed duplicated region for block: B:21:0x0143  */
            /* JADX WARN: Removed duplicated region for block: B:4:0x0061  */
            @Override // X.InterfaceC598180NRl
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void LIZ(X.C0NR5 r21) {
                /*
                    Method dump skipped, instructions count: 370
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C598330NSa.LIZ(X.0NR5):void");
            }
        };
        this.h = new InterfaceC598190NRm() { // from class: X.0NRS
            /* JADX WARN: Removed duplicated region for block: B:11:0x00fb  */
            @Override // X.InterfaceC598190NRm
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void LIZ() {
                /*
                    r6 = this;
                    com.bytedance.android.shopping.store.search.presenter.ShopSearchResultOrderTypePresenter r0 = r6.LIZ
                    X.0NSf r3 = r0.LLJLLL()
                    r0 = 10
                    kotlin.Pair[] r2 = new kotlin.Pair[r0]
                    java.lang.String r1 = "store_type"
                    java.lang.String r0 = "shop"
                    kotlin.Pair r1 = kotlin.TuplesKt.to(r1, r0)
                    r0 = 0
                    r2[r0] = r1
                    com.bytedance.android.shopping.store.search.presenter.ShopSearchResultOrderTypePresenter r0 = r6.LIZ
                    X.0NSf r0 = r0.LLJLLL()
                    com.bytedance.android.shopping.store.search.router.ECShopSearchParam r0 = r0.Zk1()
                    com.bytedance.android.ec.store.common.param.StoreAccountParam r0 = r0.getStoreAccountParam()
                    java.lang.String r1 = r0.getUserId()
                    java.lang.String r0 = "author_id"
                    kotlin.Pair r0 = kotlin.TuplesKt.to(r0, r1)
                    r5 = 1
                    r2[r5] = r0
                    com.bytedance.android.shopping.store.search.presenter.ShopSearchResultOrderTypePresenter r0 = r6.LIZ
                    X.0NSf r0 = r0.LLJLLL()
                    com.bytedance.android.shopping.store.search.router.ECShopSearchParam r0 = r0.Zk1()
                    java.lang.String r1 = r0.getShopId()
                    java.lang.String r0 = "shop_id"
                    kotlin.Pair r0 = kotlin.TuplesKt.to(r0, r1)
                    r4 = 2
                    r2[r4] = r0
                    com.bytedance.android.shopping.store.search.presenter.ShopSearchResultOrderTypePresenter r0 = r6.LIZ
                    X.0NSf r0 = r0.LLJLLL()
                    com.bytedance.android.shopping.store.search.router.ECShopSearchParam r0 = r0.Zk1()
                    java.lang.Integer r0 = r0.getFollowStatus()
                    java.lang.String r1 = java.lang.String.valueOf(r0)
                    java.lang.String r0 = "follow_status"
                    kotlin.Pair r1 = kotlin.TuplesKt.to(r0, r1)
                    r0 = 3
                    r2[r0] = r1
                    com.bytedance.android.shopping.store.search.presenter.ShopSearchResultOrderTypePresenter r0 = r6.LIZ
                    X.0NSf r0 = r0.LLJLLL()
                    com.bytedance.android.shopping.store.search.router.ECShopSearchParam r0 = r0.Zk1()
                    java.lang.String r1 = r0.getEntranceLocation()
                    java.lang.String r0 = "entrance_location"
                    kotlin.Pair r1 = kotlin.TuplesKt.to(r0, r1)
                    r0 = 4
                    r2[r0] = r1
                    com.bytedance.android.shopping.store.search.presenter.ShopSearchResultOrderTypePresenter r0 = r6.LIZ
                    X.0NSf r0 = r0.LLJLLL()
                    com.bytedance.android.shopping.store.search.router.ECShopSearchParam r0 = r0.Zk1()
                    java.lang.String r1 = r0.getStoreSourcePage()
                    java.lang.String r0 = "store_source_page"
                    kotlin.Pair r1 = kotlin.TuplesKt.to(r0, r1)
                    r0 = 5
                    r2[r0] = r1
                    com.bytedance.android.shopping.store.search.presenter.ShopSearchResultOrderTypePresenter r0 = r6.LIZ
                    X.0NSf r0 = r0.LLJLLL()
                    com.bytedance.android.shopping.store.search.router.ECShopSearchParam r0 = r0.Zk1()
                    java.lang.String r1 = r0.getStoreSourceMethod()
                    java.lang.String r0 = "store_source_method"
                    kotlin.Pair r1 = kotlin.TuplesKt.to(r0, r1)
                    r0 = 6
                    r2[r0] = r1
                    com.bytedance.android.shopping.store.search.presenter.ShopSearchResultOrderTypePresenter r0 = r6.LIZ
                    X.0NSf r0 = r0.LLJLLL()
                    com.bytedance.android.shopping.store.search.router.ECShopSearchParam r0 = r0.Zk1()
                    java.lang.String r1 = r0.getStoreGroupType()
                    java.lang.String r0 = "store_group_type"
                    kotlin.Pair r1 = kotlin.TuplesKt.to(r0, r1)
                    r0 = 7
                    r2[r0] = r1
                    com.bytedance.android.shopping.store.search.presenter.ShopSearchResultOrderTypePresenter r0 = r6.LIZ
                    X.0NSf r0 = r0.LLJLLL()
                    X.0NdG<com.bytedance.android.ec.store.product.holder.LayoutTypes> r0 = r0.s
                    java.lang.Object r0 = r0.getValue()
                    com.bytedance.android.ec.store.product.holder.LayoutTypes r0 = (com.bytedance.android.ec.store.product.holder.LayoutTypes) r0
                    if (r0 == 0) goto Lfb
                    int[] r1 = X.C0NOR.LIZ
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
                    java.lang.String r0 = "search_result"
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
                throw new UnsupportedOperationException("Method not decompiled: X.C0NRS.LIZ():void");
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
                    com.bytedance.android.shopping.store.search.presenter.ShopSearchResultOrderTypePresenter r0 = r6.LIZ
                    X.0NSf r3 = r0.LLJLLL()
                    r0 = 10
                    kotlin.Pair[] r2 = new kotlin.Pair[r0]
                    com.bytedance.android.shopping.store.search.presenter.ShopSearchResultOrderTypePresenter r0 = r6.LIZ
                    X.0NSf r0 = r0.LLJLLL()
                    com.bytedance.android.shopping.store.search.router.ECShopSearchParam r0 = r0.Zk1()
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
                    com.bytedance.android.shopping.store.search.presenter.ShopSearchResultOrderTypePresenter r0 = r6.LIZ
                    X.0NSf r0 = r0.LLJLLL()
                    com.bytedance.android.shopping.store.search.router.ECShopSearchParam r0 = r0.Zk1()
                    java.lang.String r1 = r0.getShopId()
                    java.lang.String r0 = "shop_id"
                    kotlin.Pair r0 = kotlin.TuplesKt.to(r0, r1)
                    r4 = 2
                    r2[r4] = r0
                    com.bytedance.android.shopping.store.search.presenter.ShopSearchResultOrderTypePresenter r0 = r6.LIZ
                    X.0NSf r0 = r0.LLJLLL()
                    com.bytedance.android.shopping.store.search.router.ECShopSearchParam r0 = r0.Zk1()
                    java.lang.Integer r0 = r0.getFollowStatus()
                    java.lang.String r1 = java.lang.String.valueOf(r0)
                    java.lang.String r0 = "follow_status"
                    kotlin.Pair r1 = kotlin.TuplesKt.to(r0, r1)
                    r0 = 3
                    r2[r0] = r1
                    com.bytedance.android.shopping.store.search.presenter.ShopSearchResultOrderTypePresenter r0 = r6.LIZ
                    X.0NSf r0 = r0.LLJLLL()
                    com.bytedance.android.shopping.store.search.router.ECShopSearchParam r0 = r0.Zk1()
                    java.lang.String r1 = r0.getEntranceLocation()
                    java.lang.String r0 = "entrance_location"
                    kotlin.Pair r1 = kotlin.TuplesKt.to(r0, r1)
                    r0 = 4
                    r2[r0] = r1
                    com.bytedance.android.shopping.store.search.presenter.ShopSearchResultOrderTypePresenter r0 = r6.LIZ
                    X.0NSf r0 = r0.LLJLLL()
                    com.bytedance.android.shopping.store.search.router.ECShopSearchParam r0 = r0.Zk1()
                    java.lang.String r1 = r0.getStoreSourcePage()
                    java.lang.String r0 = "store_source_page"
                    kotlin.Pair r1 = kotlin.TuplesKt.to(r0, r1)
                    r0 = 5
                    r2[r0] = r1
                    com.bytedance.android.shopping.store.search.presenter.ShopSearchResultOrderTypePresenter r0 = r6.LIZ
                    X.0NSf r0 = r0.LLJLLL()
                    com.bytedance.android.shopping.store.search.router.ECShopSearchParam r0 = r0.Zk1()
                    java.lang.String r1 = r0.getStoreSourceMethod()
                    java.lang.String r0 = "store_source_method"
                    kotlin.Pair r1 = kotlin.TuplesKt.to(r0, r1)
                    r0 = 6
                    r2[r0] = r1
                    com.bytedance.android.shopping.store.search.presenter.ShopSearchResultOrderTypePresenter r0 = r6.LIZ
                    X.0NSf r0 = r0.LLJLLL()
                    com.bytedance.android.shopping.store.search.router.ECShopSearchParam r0 = r0.Zk1()
                    java.lang.String r1 = r0.getStoreGroupType()
                    java.lang.String r0 = "store_group_type"
                    kotlin.Pair r1 = kotlin.TuplesKt.to(r0, r1)
                    r0 = 7
                    r2[r0] = r1
                    com.bytedance.android.shopping.store.search.presenter.ShopSearchResultOrderTypePresenter r0 = r6.LIZ
                    X.0NSf r0 = r0.LLJLLL()
                    X.0NdG<com.bytedance.android.ec.store.product.holder.LayoutTypes> r0 = r0.s
                    java.lang.Object r0 = r0.getValue()
                    com.bytedance.android.ec.store.product.holder.LayoutTypes r0 = (com.bytedance.android.ec.store.product.holder.LayoutTypes) r0
                    if (r0 == 0) goto Lfb
                    int[] r1 = X.C0NOR.LIZ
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
                    java.lang.String r0 = "search_result"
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
                throw new UnsupportedOperationException("Method not decompiled: X.C0NRS.onClick():void");
            }
        };
    }
}
