package com.bytedance.android.shopping.store.aggregate.presenter;

import X.C0DU9;
import X.C0NOY;
import X.C357840Dtj;
import X.C597300NOb;
import android.content.Context;
import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.android.btm.api.model.BtmItemBuilder;
import com.bytedance.android.btm.api.model.PageFinder;
import com.bytedance.android.ec.core.arch.viewmodel.BaseViewModel;
import com.bytedance.android.ec.core.opt.asyncInflate.ShoppingAsyncInflater;
import com.bytedance.android.ec.opt.asyncInflate.IAsyncInflater;
import com.bytedance.android.ec.store.sortbar.HorizonFilterItemPresenter;
import com.bytedance.android.shopping.store.aggregate.ShopAggregateParam;
import com.bytedance.android.shopping.store.aggregate.viewmodel.ShopAggregatePageProductViewModel;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QFragmentPresenter;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS237S0300000_14;
import kotlin.jvm.internal.ALambdaS845S0100000_14;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class ShopAggregateFilterBarPresenter extends QFragmentPresenter {
    public final Lazy a;
    public final Lazy b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ShopAggregateFilterBarPresenter(Fragment fragment) {
        super(fragment);
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.a = LazyKt__LazyJVMKt.lazy(new ALambdaS845S0100000_14(this, 353));
        this.b = LazyKt__LazyJVMKt.lazy(new ALambdaS845S0100000_14(this, 354));
    }

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QFragmentPresenter
    public final void onBind(QModel qModel) {
        ShopAggregateParam shopAggregateParamZk1;
        String tagData;
        ShopAggregatePageProductViewModel shopAggregatePageProductViewModel = (ShopAggregatePageProductViewModel) this.b.getValue();
        if (shopAggregatePageProductViewModel != null && (shopAggregateParamZk1 = shopAggregatePageProductViewModel.Zk1()) != null && (tagData = shopAggregateParamZk1.getTagData()) != null) {
            try {
                Object objFromJson = new Gson().fromJson(tagData, new TypeToken<List<? extends C597300NOb>>() { // from class: X.0NOc
                }.getType());
                List list = (List) objFromJson;
                Intrinsics.checkNotNull(list);
                C597300NOb c597300NOb = (C597300NOb) CollectionsKt___CollectionsKt.getOrNull(list, ((ShopAggregatePageProductViewModel) this.b.getValue()).Zk1().getSelectIndex());
                if (c597300NOb != null) {
                    c597300NOb.c = true;
                    LLJJL(c597300NOb, "default");
                }
                final List list2 = (List) objFromJson;
                if (list2 != null && !list2.isEmpty() && list2.size() > 1) {
                    getView().setPadding(C357840Dtj.LIZIZ(12), 0, C357840Dtj.LIZIZ(12), C357840Dtj.LIZIZ(0));
                    C0DU9.LIZLLL((View) this.a.getValue(), C357840Dtj.LIZIZ(42));
                    RecyclerView recyclerView = (RecyclerView) this.a.getValue();
                    recyclerView.setVisibility(0);
                    final Context context = getQContext().context();
                    LinearLayoutManager linearLayoutManager = new LinearLayoutManager(context) { // from class: com.bytedance.android.shopping.store.aggregate.presenter.ShopAggregateFilterBarPresenter$initFilter$1$1
                    };
                    linearLayoutManager.setOrientation(0);
                    recyclerView.setLayoutManager(linearLayoutManager);
                    recyclerView.setHorizontalFadingEdgeEnabled(true);
                    recyclerView.setFadingEdgeLength(C357840Dtj.LIZIZ(20));
                    final Fragment fragment = getFragment();
                    final ALambdaS237S0300000_14 aLambdaS237S0300000_14 = new ALambdaS237S0300000_14(list2, (List<C597300NOb>) this, (ShopAggregateFilterBarPresenter) recyclerView, (RecyclerView) 38);
                    recyclerView.setAdapter(new RecyclerView.Adapter<C0NOY<? extends QModel>>(fragment, list2, aLambdaS237S0300000_14) { // from class: X.0NOZ
                        public final Fragment a;
                        public final List<QModel> b;
                        public final Function1<QModel, Unit> c;

                        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
                        public final int getItemCount() {
                            return this.b.size();
                        }

                        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
                        public final int getItemViewType(int i) {
                            return this.b.get(i).modelType();
                        }

                        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
                        public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
                            C0NOY holder = (C0NOY) viewHolder;
                            Intrinsics.checkNotNullParameter(holder, "holder");
                            QModel vo = this.b.get(i);
                            holder.getClass();
                            Intrinsics.checkNotNullParameter(vo, "vo");
                            holder.h2(vo);
                        }

                        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
                        public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) {
                            Intrinsics.checkNotNullParameter(parent, "parent");
                            if (i == 101) {
                                return new C0NOW<C597300NOb>(this.a, this.c) { // from class: X.0NOX
                                    public final Function1<QModel, Unit> d;

                                    @Override // X.C0NOW
                                    public final QIPresenter j2(Fragment fragment2) {
                                        Intrinsics.checkNotNullParameter(fragment2, "fragment");
                                        return new HorizonFilterItemPresenter(fragment2, this.d);
                                    }

                                    @Override // X.C0NOY
                                    public final Rect i2(int i2) {
                                        return new Rect(C357840Dtj.LIZIZ(4), C357840Dtj.LIZIZ(8), C357840Dtj.LIZIZ(4), C357840Dtj.LIZIZ(8));
                                    }

                                    /* JADX WARN: Illegal instructions before constructor call */
                                    /* JADX WARN: Multi-variable type inference failed */
                                    {
                                        Intrinsics.checkNotNullParameter(fragment, "fragment");
                                        ShoppingAsyncInflater.Companion companion = ShoppingAsyncInflater.Companion;
                                        Context contextRequireContext = fragment.requireContext();
                                        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
                                        super(fragment, IAsyncInflater.DefaultImpls.getView$default(companion.get(contextRequireContext), R.layout.__res_0x7f0d0e4a, null, false, 4, null));
                                        this.d = function1;
                                    }
                                };
                            }
                            final View view = new View(this.a.requireContext());
                            return new C0NOY<QModel>(view) { // from class: X.0NOa
                                @Override // X.C0NOY
                                public final void h2(QModel vo) {
                                    Intrinsics.checkNotNullParameter(vo, "vo");
                                }

                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(view);
                                    Intrinsics.checkNotNullParameter(view, "view");
                                }
                            };
                        }

                        /* JADX WARN: Multi-variable type inference failed */
                        {
                            Intrinsics.checkNotNullParameter(fragment, "fragment");
                            Intrinsics.checkNotNullParameter(list2, "dataList");
                            this.a = fragment;
                            this.b = list2;
                            this.c = aLambdaS237S0300000_14;
                        }
                    });
                    recyclerView.addItemDecoration(new RecyclerView.ItemDecoration() { // from class: X.0BRg
                        @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
                        public final void getItemOffsets(Rect outRect, View view, RecyclerView parent, RecyclerView.State state) {
                            C0NOY c0noy;
                            Intrinsics.checkNotNullParameter(outRect, "outRect");
                            Intrinsics.checkNotNullParameter(view, "view");
                            Intrinsics.checkNotNullParameter(parent, "parent");
                            Intrinsics.checkNotNullParameter(state, "state");
                            int childAdapterPosition = parent.getChildAdapterPosition(view);
                            RecyclerView.ViewHolder viewHolderFindContainingViewHolder = parent.findContainingViewHolder(view);
                            if ((viewHolderFindContainingViewHolder instanceof C0NOY) && (c0noy = (C0NOY) viewHolderFindContainingViewHolder) != null) {
                                Rect rectI2 = c0noy.i2(childAdapterPosition);
                                outRect.top = rectI2.top;
                                outRect.left = rectI2.left;
                                outRect.right = rectI2.right;
                                outRect.bottom = rectI2.bottom;
                                return;
                            }
                            super.getItemOffsets(outRect, view, parent, state);
                        }
                    });
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.sh.sto.agg.pre.sho66", "gtagdli", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
    }

    public final void LLJJL(C597300NOb c597300NOb, String str) {
        BtmItemBuilder btmItemBuilder = new BtmItemBuilder("a1.b741019.c902181", null);
        btmItemBuilder.withPageFinder(PageFinder.via(getView()));
        ((BaseViewModel) this.b.getValue()).doEventAction("store_discount_filter_button_click", TuplesKt.to("activity_id", c597300NOb.LIZ()), TuplesKt.to("name", c597300NOb.LIZIZ()), TuplesKt.to("btm_id", btmItemBuilder.obtainEventBtmParams()), TuplesKt.to("click_type", str));
    }
}
