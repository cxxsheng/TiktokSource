package com.bytedance.android.shopping.store.aggregate.presenter;

import X.C0NTV;
import X.C0NUU;
import X.C23516093f;
import X.C357840Dtj;
import Y.AObjectS152S0100000_14;
import Y.ASListenerS7S0100000_14;
import android.animation.Animator;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.LiveData;
import androidx.recyclerview.widget.DiffUtil;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.SimpleItemAnimator;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.monitor.MonitorScenes;
import com.bytedance.android.ec.core.monitor.RecyclerViewPerformanceMonitor;
import com.bytedance.android.ec.core.opt.asyncInflate.ShoppingAsyncInflater;
import com.bytedance.android.ec.core.utils.ECQuickUtilKt;
import com.bytedance.android.ec.core.widget.LoadMoreStatusView;
import com.bytedance.android.ec.core.widget.NoneSymmetryDecoration;
import com.bytedance.android.ec.opt.asyncInflate.IAsyncInflater;
import com.bytedance.android.ec.sdk.helper.ECAppInfoService;
import com.bytedance.android.ec.store.common.uiext.ExtensionsKt;
import com.bytedance.android.ec.store.product.holder.LayoutTypes;
import com.bytedance.android.ec.store.repository.vo.StoreV2ProductItemVO;
import com.bytedance.android.shopping.store.aggregate.AggregatePageTypes;
import com.bytedance.android.shopping.store.aggregate.adapter.WrapContentStaggeredGridLayoutManager;
import com.bytedance.android.shopping.store.aggregate.viewmodel.ShopAggregatePageProductViewModel;
import com.bytedance.android.shopping.store.home.module.ShopAggregatePageFooterItemModule;
import com.bytedance.android.shopping.store.product.module.ECShopAggregatePageProductCardModule;
import com.bytedance.android.shopping.store.recommend.module.ShopAggregateDividerModule;
import com.bytedance.android.shopping.store.status.ECShopEmptyPageType;
import com.bytedance.commerce.base.dimens.DimensUtilKt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QFragmentPresenter;
import com.ss.android.ugc.aweme.kiwi.ui.QUIManager;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.AFLambdaS356S0000000_4;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class ShopAggregatePageProductListPresenter extends QFragmentPresenter {
    public ShopAggregatePageProductViewModel a;
    public C0NTV b;
    public View c;
    public Animator d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ShopAggregatePageProductListPresenter(Fragment fragment) {
        super(fragment);
        Intrinsics.checkNotNullParameter(fragment, "fragment");
    }

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QFragmentPresenter
    public final void onBind(QModel qModel) {
        ShopAggregatePageProductViewModel shopAggregatePageProductViewModel = (ShopAggregatePageProductViewModel) getQContext().vmOfFragment(ShopAggregatePageProductViewModel.class);
        this.a = shopAggregatePageProductViewModel;
        ShopAggregatePageProductViewModel shopAggregatePageProductViewModel2 = null;
        if (shopAggregatePageProductViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            shopAggregatePageProductViewModel = null;
        }
        if (shopAggregatePageProductViewModel.Zk1().getShowAddCart()) {
            this.c = getQuery().find(R.id.g86).view();
            ShopAggregatePageProductViewModel shopAggregatePageProductViewModel3 = this.a;
            if (shopAggregatePageProductViewModel3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                shopAggregatePageProductViewModel3 = null;
            }
            shopAggregatePageProductViewModel3.f7218m = new WeakReference<>(this.c);
            ShopAggregatePageProductViewModel shopAggregatePageProductViewModel4 = this.a;
            if (shopAggregatePageProductViewModel4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                shopAggregatePageProductViewModel4 = null;
            }
            shopAggregatePageProductViewModel4.l.LIZIZ(ECQuickUtilKt.lifecycleOwnerSafe(getQContext()), new AObjectS152S0100000_14(this, 29), false);
        }
        LLJJL(0);
        ShopAggregatePageProductViewModel shopAggregatePageProductViewModel5 = this.a;
        if (shopAggregatePageProductViewModel5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
        } else {
            shopAggregatePageProductViewModel2 = shopAggregatePageProductViewModel5;
        }
        shopAggregatePageProductViewModel2.r.LIZIZ(ECQuickUtilKt.lifecycleOwnerSafe(getQContext()), new AObjectS152S0100000_14(this, 26), false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v5, types: [X.0NTV, X.0NUU, androidx.recyclerview.widget.RecyclerView$Adapter] */
    public final void LLJJL(int i) {
        SimpleItemAnimator simpleItemAnimator;
        final Fragment fragment = getQContext().getFragment();
        if (fragment != null) {
            final RecyclerView recyclerView = (RecyclerView) getQuery().find(R.id._3sd_res_0x7f0ac144).view();
            recyclerView.setHasFixedSize(true);
            recyclerView.setLayoutManager(new WrapContentStaggeredGridLayoutManager());
            RecyclerView.ItemAnimator itemAnimator = recyclerView.getItemAnimator();
            if (itemAnimator != null) {
                itemAnimator.setAddDuration(0L);
            }
            RecyclerView.ItemAnimator itemAnimator2 = recyclerView.getItemAnimator();
            if (itemAnimator2 != null) {
                itemAnimator2.setChangeDuration(0L);
            }
            RecyclerView.ItemAnimator itemAnimator3 = recyclerView.getItemAnimator();
            if (itemAnimator3 != null) {
                itemAnimator3.setMoveDuration(0L);
            }
            RecyclerView.ItemAnimator itemAnimator4 = recyclerView.getItemAnimator();
            if (itemAnimator4 != null) {
                itemAnimator4.setRemoveDuration(0L);
            }
            RecyclerView.ItemAnimator itemAnimator5 = recyclerView.getItemAnimator();
            ShopAggregatePageProductViewModel shopAggregatePageProductViewModel = null;
            if (itemAnimator5 instanceof SimpleItemAnimator) {
                simpleItemAnimator = (SimpleItemAnimator) itemAnimator5;
            } else {
                simpleItemAnimator = null;
            }
            if (simpleItemAnimator != null) {
                simpleItemAnimator.setSupportsChangeAnimations(false);
            }
            final ShopAggregatePageProductViewModel shopAggregatePageProductViewModel2 = this.a;
            if (shopAggregatePageProductViewModel2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                shopAggregatePageProductViewModel2 = null;
            }
            ?? r1 = new C0NUU<StoreV2ProductItemVO, RecyclerView.ViewHolder>(fragment, shopAggregatePageProductViewModel2, recyclerView) { // from class: X.0NTV
                public static final C0NTX g = new DiffUtil.ItemCallback<StoreV2ProductItemVO>() { // from class: X.0NTX
                    @Override // androidx.recyclerview.widget.DiffUtil.ItemCallback
                    public final boolean areItemsTheSame(StoreV2ProductItemVO oldItemV2, StoreV2ProductItemVO newItemV2) {
                        Intrinsics.checkNotNullParameter(oldItemV2, "oldItemV2");
                        Intrinsics.checkNotNullParameter(newItemV2, "newItemV2");
                        return Intrinsics.areEqual(oldItemV2, newItemV2);
                    }

                    @Override // androidx.recyclerview.widget.DiffUtil.ItemCallback
                    public final boolean areContentsTheSame(StoreV2ProductItemVO storeV2ProductItemVO, StoreV2ProductItemVO storeV2ProductItemVO2) {
                        StoreV2ProductItemVO oldItemV2 = storeV2ProductItemVO;
                        StoreV2ProductItemVO newItemV2 = storeV2ProductItemVO2;
                        Intrinsics.checkNotNullParameter(oldItemV2, "oldItemV2");
                        Intrinsics.checkNotNullParameter(newItemV2, "newItemV2");
                        return Intrinsics.areEqual(oldItemV2.a, newItemV2.a);
                    }
                };
                public final Fragment c;
                public final ShopAggregatePageProductViewModel d;
                public final RecyclerView e;
                public boolean f;

                @Override // androidx.recyclerview.widget.RecyclerView.Adapter
                public final long getItemId(int i2) {
                    return i2;
                }

                @Override // X.C0NUU
                public final int getBasicItemViewType(int i2) {
                    StoreV2ProductItemVO item = getItem(i2);
                    if (!(item instanceof C598310NRy) && !(item instanceof C598290NRw) && !(item instanceof C598500NSr)) {
                        return 0;
                    }
                    return item.modelType();
                }

                @Override // X.C0NUU
                public final void onBindFooterViewHolder(RecyclerView.ViewHolder holder) {
                    C0NTY c0nty;
                    Intrinsics.checkNotNullParameter(holder, "holder");
                    if ((holder instanceof C0NTY) && (c0nty = (C0NTY) holder) != null) {
                        c0nty.a.bind(ShopAggregatePageFooterItemModule.class, null);
                    }
                }

                @Override // X.C0NUU
                public final RecyclerView.ViewHolder onCreateFooterViewHolder(ViewGroup parent) {
                    Intrinsics.checkNotNullParameter(parent, "parent");
                    int i2 = C0NTY.b;
                    Fragment fragment2 = this.c;
                    RecyclerView recyclerView2 = this.e;
                    Intrinsics.checkNotNullParameter(fragment2, "fragment");
                    Intrinsics.checkNotNullParameter(recyclerView2, "recyclerView");
                    QUIManager qUIManager = new QUIManager();
                    ShoppingAsyncInflater.Companion companion = ShoppingAsyncInflater.Companion;
                    Context context = parent.getContext();
                    Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                    View view = companion.get(context).getView(R.layout.__res_0x7f0d34cb, parent, false);
                    LoadMoreStatusView loadMoreStatusView = (LoadMoreStatusView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.zk5);
                    loadMoreStatusView.setPadding(0, DimensUtilKt.getDp(12), 0, DimensUtilKt.getDp(12));
                    if (ECAppInfoService.INSTANCE.isSaas()) {
                        Context context2 = parent.getContext();
                        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                        loadMoreStatusView.setViews(IAsyncInflater.DefaultImpls.getView$default(companion.get(context2), R.layout.__res_0x7f0d34f0, null, false, 6, null), null, null);
                    }
                    ShopAggregatePageFooterItemModule shopAggregatePageFooterItemModule = new ShopAggregatePageFooterItemModule(view, recyclerView2);
                    Context context3 = parent.getContext();
                    Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
                    C0NO8.LIZ(qUIManager, shopAggregatePageFooterItemModule, context3, fragment2);
                    return new C0NTY(qUIManager.rootView(), qUIManager);
                }

                @Override // X.C0NUU, androidx.recyclerview.widget.RecyclerView.Adapter
                public final void onViewAttachedToWindow(RecyclerView.ViewHolder holder) {
                    StaggeredGridLayoutManager.LayoutParams layoutParams;
                    StaggeredGridLayoutManager.LayoutParams layoutParams2;
                    StaggeredGridLayoutManager.LayoutParams layoutParams3;
                    StaggeredGridLayoutManager.LayoutParams layoutParams4;
                    Intrinsics.checkNotNullParameter(holder, "holder");
                    super.onViewAttachedToWindow(holder);
                    ViewGroup.LayoutParams layoutParams5 = null;
                    if (holder instanceof C0NTY) {
                        View view = holder.itemView;
                        if (view != null) {
                            layoutParams5 = view.getLayoutParams();
                        }
                        if ((layoutParams5 instanceof StaggeredGridLayoutManager.LayoutParams) && (layoutParams4 = (StaggeredGridLayoutManager.LayoutParams) layoutParams5) != null) {
                            layoutParams4.setFullSpan(true);
                            return;
                        }
                        return;
                    }
                    if (holder instanceof C598590NTa) {
                        View view2 = holder.itemView;
                        if (view2 != null) {
                            layoutParams5 = view2.getLayoutParams();
                        }
                        if (!(layoutParams5 instanceof StaggeredGridLayoutManager.LayoutParams) || (layoutParams3 = (StaggeredGridLayoutManager.LayoutParams) layoutParams5) == null) {
                            return;
                        }
                        layoutParams3.setFullSpan(true);
                        return;
                    }
                    if (holder instanceof C598610NTc) {
                        View view3 = holder.itemView;
                        if (view3 != null) {
                            layoutParams5 = view3.getLayoutParams();
                        }
                        if (!(layoutParams5 instanceof StaggeredGridLayoutManager.LayoutParams) || (layoutParams2 = (StaggeredGridLayoutManager.LayoutParams) layoutParams5) == null) {
                            return;
                        }
                        layoutParams2.setFullSpan(true);
                        return;
                    }
                    if (!(holder instanceof C0NTZ) || this.d.r.getValue() != LayoutTypes.RECYCLER_VIEW_ITEM_SINGLE || !Intrinsics.areEqual(this.d.Zk1().getPageType(), AggregatePageTypes.CLASSIFICATION.getType())) {
                        return;
                    }
                    View view4 = holder.itemView;
                    if (view4 != null) {
                        layoutParams5 = view4.getLayoutParams();
                    }
                    if (!(layoutParams5 instanceof StaggeredGridLayoutManager.LayoutParams) || (layoutParams = (StaggeredGridLayoutManager.LayoutParams) layoutParams5) == null) {
                        return;
                    }
                    layoutParams.setFullSpan(true);
                }

                @Override // X.C0NUU
                public final void onBindBasicViewHolder(RecyclerView.ViewHolder holder, int i2) {
                    AbstractC598600NTb abstractC598600NTb;
                    C598610NTc c598610NTc;
                    C598500NSr c598500NSr;
                    Intrinsics.checkNotNullParameter(holder, "holder");
                    StoreV2ProductItemVO item = getItem(i2);
                    if (item instanceof C598290NRw) {
                        C598590NTa c598590NTa = (C598590NTa) holder;
                        if (item == null) {
                            c598590NTa.getClass();
                        } else {
                            c598590NTa.a.bind(ShopAggregateDividerModule.class, item);
                        }
                    } else if (item instanceof C598500NSr) {
                        if ((holder instanceof C598610NTc) && (c598610NTc = (C598610NTc) holder) != null && (c598500NSr = (C598500NSr) item) != null) {
                            C097G c097g = c598610NTc.a;
                            c097g.b = c598500NSr.S;
                            c097g.LIZ();
                            if (!c598500NSr.S) {
                                c598610NTc.a.setPadding(0, ExtensionsKt.LIZ(40), 0, ExtensionsKt.LIZ(24));
                            }
                        }
                    } else {
                        if (item != null) {
                            item.w = i2 + 1;
                        }
                        if ((holder instanceof C0NTZ) && (abstractC598600NTb = (AbstractC598600NTb) holder) != null && item != null) {
                            abstractC598600NTb.a.bind(ECShopAggregatePageProductCardModule.class, item);
                        }
                    }
                    if (this.f) {
                        this.f = false;
                        if (Intrinsics.areEqual(this.d.Zk1().getPageType(), AggregatePageTypes.CLASSIFICATION.getType())) {
                            C0E4T.LIZ(System.currentTimeMillis(), "ec_perf_duration_shop_classification", "render_end");
                            C0E4T.LIZJ("ec_perf_duration_shop_classification");
                        } else {
                            if (!Intrinsics.areEqual(this.d.Zk1().getPageType(), AggregatePageTypes.LIVE_STORE.getType())) {
                                return;
                            }
                            C0E4T.LIZ(System.currentTimeMillis(), "ec_perf_duration_live_store", "render_end");
                            C0E4T.LIZJ("ec_perf_duration_live_store");
                        }
                    }
                }

                @Override // X.C0NUU
                public final RecyclerView.ViewHolder onCreateBasicViewHolder(ViewGroup parent, int i2) {
                    View view;
                    Intrinsics.checkNotNullParameter(parent, "parent");
                    if (i2 != 2) {
                        if (i2 != 3) {
                            int i3 = C0NTZ.b;
                            Fragment fragment2 = this.c;
                            String pageType = this.d.Zk1().getPageType();
                            LayoutTypes value = this.d.r.getValue();
                            Intrinsics.checkNotNull(value);
                            LayoutTypes layoutType = value;
                            Intrinsics.checkNotNullParameter(fragment2, "fragment");
                            Intrinsics.checkNotNullParameter(layoutType, "layoutType");
                            QUIManager qUIManager = new QUIManager();
                            if (Intrinsics.areEqual(pageType, AggregatePageTypes.CLASSIFICATION.getType())) {
                                if (C0NTW.LIZ[layoutType.ordinal()] == 1) {
                                    ShoppingAsyncInflater.Companion companion = ShoppingAsyncInflater.Companion;
                                    Context context = parent.getContext();
                                    Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                                    view = IAsyncInflater.DefaultImpls.getView$default(companion.get(context), R.layout.__res_0x7f0d34c5, parent, false, 4, null);
                                } else {
                                    ShoppingAsyncInflater.Companion companion2 = ShoppingAsyncInflater.Companion;
                                    Context context2 = parent.getContext();
                                    Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                                    view = IAsyncInflater.DefaultImpls.getView$default(companion2.get(context2), R.layout.__res_0x7f0d34c2, parent, false, 4, null);
                                }
                            } else {
                                ShoppingAsyncInflater.Companion companion3 = ShoppingAsyncInflater.Companion;
                                Context context3 = parent.getContext();
                                Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
                                view = companion3.get(context3).getView(R.layout.__res_0x7f0d345b, parent, false);
                            }
                            ECShopAggregatePageProductCardModule eCShopAggregatePageProductCardModule = new ECShopAggregatePageProductCardModule(view, pageType, layoutType, i2);
                            Context context4 = parent.getContext();
                            Intrinsics.checkNotNullExpressionValue(context4, "getContext(...)");
                            C0NO8.LIZ(qUIManager, eCShopAggregatePageProductCardModule, context4, fragment2);
                            return new C0NTZ(qUIManager.rootView(), qUIManager);
                        }
                        int i4 = C598610NTc.b;
                        Context context5 = parent.getContext();
                        Intrinsics.checkNotNullExpressionValue(context5, "getContext(...)");
                        return new C598610NTc(new C097G(context5, ECShopEmptyPageType.CLASSIFICATION, false));
                    }
                    int i5 = C598590NTa.b;
                    QUIManager qUIManager2 = new QUIManager();
                    Context context6 = parent.getContext();
                    Intrinsics.checkNotNullExpressionValue(context6, "getContext(...)");
                    ShopAggregateDividerModule shopAggregateDividerModule = new ShopAggregateDividerModule(new C040C(context6));
                    Context context7 = parent.getContext();
                    Intrinsics.checkNotNullExpressionValue(context7, "getContext(...)");
                    qUIManager2.init(shopAggregateDividerModule, context7);
                    View viewRootView = qUIManager2.rootView();
                    Intrinsics.checkNotNull(viewRootView, "null cannot be cast to non-null type com.bytedance.android.shopping.store.recommend.widget.ShopAggregateDividerView");
                    return new C598590NTa(qUIManager2, (C040C) viewRootView);
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(g);
                    Intrinsics.checkNotNullParameter(fragment, "fragment");
                    Intrinsics.checkNotNullParameter(shopAggregatePageProductViewModel2, "viewModel");
                    Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
                    this.c = fragment;
                    this.d = shopAggregatePageProductViewModel2;
                    this.e = recyclerView;
                    setHasStableIds(true);
                    this.f = true;
                }
            };
            if (true != r1.b) {
                r1.b = true;
            }
            r1.registerAdapterDataObserver(new RecyclerView.AdapterDataObserver() { // from class: X.0NRQ
                @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
                public final void onItemRangeInserted(int i2, int i3) {
                    ShopAggregatePageProductViewModel shopAggregatePageProductViewModel3 = null;
                    if (i2 == 0) {
                        ShopAggregatePageProductViewModel shopAggregatePageProductViewModel4 = this.LIZ.a;
                        if (shopAggregatePageProductViewModel4 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                            shopAggregatePageProductViewModel4 = null;
                        }
                        if (!shopAggregatePageProductViewModel4.f7219t) {
                            recyclerView.scrollToPosition(0);
                        }
                    }
                    ShopAggregatePageProductViewModel shopAggregatePageProductViewModel5 = this.LIZ.a;
                    if (shopAggregatePageProductViewModel5 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                    } else {
                        shopAggregatePageProductViewModel3 = shopAggregatePageProductViewModel5;
                    }
                    shopAggregatePageProductViewModel3.f7219t = false;
                }
            });
            this.b = r1;
            recyclerView.setAdapter(r1);
            ShopAggregatePageProductViewModel shopAggregatePageProductViewModel3 = this.a;
            if (shopAggregatePageProductViewModel3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                shopAggregatePageProductViewModel3 = null;
            }
            if (Intrinsics.areEqual(shopAggregatePageProductViewModel3.Zk1().getPageType(), AggregatePageTypes.CLASSIFICATION.getType())) {
                ShopAggregatePageProductViewModel shopAggregatePageProductViewModel4 = this.a;
                if (shopAggregatePageProductViewModel4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                    shopAggregatePageProductViewModel4 = null;
                }
                C23516093f.LIZIZ(recyclerView, i, shopAggregatePageProductViewModel4.r.getValue());
            } else {
                C23516093f.LIZ(recyclerView);
                recyclerView.addItemDecoration(new NoneSymmetryDecoration(recyclerView.getContext(), 4.5f, 4.5f, 0.0f, 9.0f, AFLambdaS356S0000000_4.get$arr$(120)));
                recyclerView.setPadding(C357840Dtj.LIZIZ(Double.valueOf(7.5d)), 0, C357840Dtj.LIZIZ(Double.valueOf(7.5d)), 0);
            }
            recyclerView.addOnScrollListener(new RecyclerViewPerformanceMonitor(MonitorScenes.EC_AGGREGATE_PRODUCTS_FPS));
            recyclerView.addOnScrollListener(new ASListenerS7S0100000_14(this, 7));
            ShopAggregatePageProductViewModel shopAggregatePageProductViewModel5 = this.a;
            if (shopAggregatePageProductViewModel5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                shopAggregatePageProductViewModel5 = null;
            }
            shopAggregatePageProductViewModel5.w.LIZIZ(ECQuickUtilKt.lifecycleOwnerSafe(getQContext()), new AObjectS152S0100000_14(this, 24), false);
            ShopAggregatePageProductViewModel shopAggregatePageProductViewModel6 = this.a;
            if (shopAggregatePageProductViewModel6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            } else {
                shopAggregatePageProductViewModel = shopAggregatePageProductViewModel6;
            }
            ((LiveData) shopAggregatePageProductViewModel.v.getValue()).observe(ECQuickUtilKt.lifecycleOwnerSafe(getQContext()), new AObjectS152S0100000_14(this, 25));
        }
    }
}
