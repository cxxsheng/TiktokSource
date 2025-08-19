package com.bytedance.android.window.shop.home.tab.presenter;

import X.AbstractC606240NjP;
import X.AbstractC606330NjY;
import X.C046I;
import X.C0DU9;
import X.C0NPE;
import X.C337620D5h;
import X.C357840Dtj;
import X.C597620NPh;
import X.C606180NjJ;
import X.C606340NjZ;
import X.C606370Njc;
import X.C606390Nje;
import X.C606440Njj;
import X.C606550Nju;
import X.C606560Njv;
import X.C606760NkF;
import X.C606820NkL;
import X.C606840NkN;
import X.C607960NmB;
import X.C611000Nr5;
import X.InterfaceC607050Nki;
import X.InterfaceC607170Nku;
import X.InterfaceC612520NtX;
import Y.AObjectS152S0100000_14;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleEventObserver;
import androidx.lifecycle.LifecycleOwner;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import com.bytedance.android.btm.api.model.PageFinder;
import com.bytedance.android.ec.sdk.log.ECLogService;
import com.bytedance.android.ec.window.base.status.WindowLazyStatusView;
import com.bytedance.android.window.shop.holder.footer.FooterStatus;
import com.bytedance.android.window.shop.home.ECWindowParam;
import com.bytedance.android.window.shop.home.tab.WindowTabEventReporter;
import com.bytedance.android.window.shop.home.tab.WindowTabViewModelDeprecated;
import com.bytedance.android.window.shop.home.tab.presenter.ECWindowTabPresenterDeprecated;
import com.bytedance.android.window.shop.home.tab.tabplugin.ECWindowTabNewProductPlugin;
import com.bytedance.android.window.shop.home.viewmodel.ECWindowViewModel;
import com.bytedance.android.window.shop.product.pinrecyclerview.ECRecyclerViewPinnableLayout;
import com.bytedance.android.window.shop.repository.compat.WindowTabInfoProvider;
import com.bytedance.android.window.shop.repository.dto.WindowTabDataListResponseDTODeprecated;
import com.bytedance.android.window.shop.repository.tab.datasource.ShopWindowVODataType;
import com.bytedance.android.window.shop.repository.tab.datasource.impl.BaseShopWindowDataSource;
import com.bytedance.android.window.shop.repository.tab.entity.WindowLayoutType;
import com.bytedance.android.window.shop.repository.tab.entity.WindowProductCategoryVODeprecated;
import com.bytedance.android.window.shop.widget.ECShopRecyclerView;
import com.bytedance.android.window.shop.widget.SortBarView;
import com.bytedance.android.window.shop.widget.ToolBarView;
import com.bytedance.android.window.shop.widget.WindowTypeSeparatedAdapter;
import com.bytedance.android.window.shop.widget.category.CategoryBarView;
import com.bytedance.android.window.shop.widget.category.CategoryScrollView;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QFragmentPresenter;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.AFLambdaS311S0000000_14;
import kotlin.jvm.internal.AFLambdaS365S0000000_12;
import kotlin.jvm.internal.ALambdaS1001S0100000_14;
import kotlin.jvm.internal.ALambdaS845S0100000_14;
import kotlin.jvm.internal.ALambdaS898S0100000_14;
import kotlin.jvm.internal.ALambdaS951S0100000_14;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes7.dex */
public final class ECWindowTabPresenterDeprecated extends QFragmentPresenter implements InterfaceC607170Nku, LifecycleEventObserver, InterfaceC612520NtX {
    public final View a;
    public final Fragment b;
    public boolean c;
    public final Lazy d;
    public final Lazy e;
    public final Lazy f;
    public WindowLazyStatusView g;
    public ECShopRecyclerView h;
    public ECRecyclerViewPinnableLayout i;
    public final List<Runnable> j;
    public final Lazy k;
    public final Lazy l;

    /* renamed from: m, reason: collision with root package name */
    public final Lazy f7342m;
    public final C607960NmB n;
    public final WindowTypeSeparatedAdapter o;
    public RecyclerView.ItemAnimator p;
    public final C606340NjZ q;
    public final C606440Njj r;

    @Override // X.InterfaceC612520NtX
    public final void LJJJJI(C046I recyclerView) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
    }

    @Override // X.InterfaceC607300Nl7
    public final void LJLZ(int i, long j, Long l, String str) {
    }

    @Override // X.InterfaceC607170Nku
    public final void LLFII() {
    }

    @Override // X.InterfaceC607300Nl7
    public final void LLIL(int i, long j, Long l) {
    }

    public final WindowTypeSeparatedAdapter LLJL() {
        return (WindowTypeSeparatedAdapter) this.f7342m.getValue();
    }

    public final ECWindowViewModel LLJLIL() {
        return (ECWindowViewModel) this.d.getValue();
    }

    public final WindowTabViewModelDeprecated LLJLILLLLZIIL() {
        return (WindowTabViewModelDeprecated) this.e.getValue();
    }

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QFragmentPresenter
    public final void onUnBind() {
        super.onUnBind();
        this.n.LIZIZ();
    }

    public final synchronized void LLJLLL() {
        while (!this.j.isEmpty()) {
            ((Runnable) ((ArrayList) this.j).remove(0)).run();
        }
    }

    public final void LLJJL() {
        LLJL().LLLLL();
        WindowLazyStatusView windowLazyStatusView = null;
        if (LLJL().getBasicItemCount() == 0) {
            WindowLazyStatusView windowLazyStatusView2 = this.g;
            if (windowLazyStatusView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("statusView");
            } else {
                windowLazyStatusView = windowLazyStatusView2;
            }
            windowLazyStatusView.LIZIZ(C606550Nju.LIZ);
        } else {
            WindowLazyStatusView windowLazyStatusView3 = this.g;
            if (windowLazyStatusView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("statusView");
            } else {
                windowLazyStatusView = windowLazyStatusView3;
            }
            windowLazyStatusView.LIZ();
        }
        LLJL().LLLLLJLJLL(FooterStatus.NO_MORE);
        C606340NjZ c606340NjZ = this.q;
        c606340NjZ.b = false;
        c606340NjZ.c = true;
    }

    @Override // X.InterfaceC607170Nku
    public final void LJJIIZ(BaseShopWindowDataSource<?, ?> baseShopWindowDataSource) {
        if (((ArrayList) this.j).isEmpty()) {
            LLJJL();
            return;
        }
        ((ArrayList) this.j).add(new Runnable() { // from class: X.0Njr
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.LLJJL();
            }
        });
    }

    public final void LLJZ(CategoryScrollView categoryScrollView) {
        List<Object> tabs;
        WindowTabDataListResponseDTODeprecated value = LLJLIL().g.LIZJ.getValue();
        if (value == null || (tabs = value.getTabs()) == null || tabs.size() <= 1) {
            C0DU9.LIZLLL(categoryScrollView, C357840Dtj.LIZIZ(42));
        }
        final CategoryBarView categoryBarView = categoryScrollView.getCategoryBarView();
        if (categoryBarView == null) {
            return;
        }
        ((ArrayList) categoryBarView.a).add(new Function4<C611000Nr5, Integer, Integer, Integer, Unit>() { // from class: com.bytedance.android.window.shop.home.tab.presenter.ECWindowTabPresenterDeprecated$onCategoryInitialized$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(4);
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // kotlin.jvm.functions.Function4
            public /* bridge */ /* synthetic */ Unit invoke(C611000Nr5 c611000Nr5, Integer num, Integer num2, Integer num3) {
                String str;
                C611000Nr5 category = c611000Nr5;
                num.intValue();
                num2.intValue();
                num3.intValue();
                Intrinsics.checkNotNullParameter(category, "category");
                ECLogService eCLogService = ECLogService.INSTANCE;
                ECLogService.ECLogger eCLoggerTag = eCLogService.tag("WINDOW");
                StringBuilder sb = StringBuilderCache.get();
                sb.append("[categoryClickCallback]categoryName:");
                sb.append(category.LIZIZ);
                eCLoggerTag.i(StringBuilderCache.release(sb));
                ECLogService.ECLogger eCLoggerTag2 = eCLogService.tag("WINDOW");
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("[categoryClickCallback]secAuthorId:");
                sb2.append(this.this$0.LLJLIL().i.getSecAuthorId());
                eCLoggerTag2.i(StringBuilderCache.release(sb2));
                ECWindowTabPresenterDeprecated eCWindowTabPresenterDeprecated = this.this$0;
                String categoryId = category.LIZ;
                eCWindowTabPresenterDeprecated.getClass();
                eCWindowTabPresenterDeprecated.LLL(FooterStatus.NOTHING);
                WindowTabViewModelDeprecated windowTabViewModelDeprecatedLLJLILLLLZIIL = eCWindowTabPresenterDeprecated.LLJLILLLLZIIL();
                WindowLayoutType layoutType = eCWindowTabPresenterDeprecated.LLJL().k;
                windowTabViewModelDeprecatedLLJLILLLLZIIL.getClass();
                Intrinsics.checkNotNullParameter(categoryId, "categoryId");
                Intrinsics.checkNotNullParameter(layoutType, "layoutType");
                windowTabViewModelDeprecatedLLJLILLLLZIIL.dl1(windowTabViewModelDeprecatedLLJLILLLLZIIL.e, windowTabViewModelDeprecatedLLJLILLLLZIIL.f, categoryId, layoutType, null);
                this.this$0.LLJLILLLLZIIL().i = category;
                ECWindowViewModel reporter = this.this$0.LLJLIL();
                ECWindowParam shopParam = this.this$0.LLJLIL().i;
                CategoryBarView view = categoryBarView;
                String str2 = category.LIZIZ;
                String str3 = category.LIZ;
                Intrinsics.checkNotNullParameter(reporter, "reporter");
                Intrinsics.checkNotNullParameter(shopParam, "shopParam");
                Intrinsics.checkNotNullParameter(view, "view");
                Map mapLIZIZ = WindowTabEventReporter.LIZIZ(shopParam);
                Pair pair = TuplesKt.to("tab_name", C337620D5h.LJIIIZ(str2));
                mapLIZIZ.put(pair.getFirst(), pair.getSecond());
                Pair pair2 = TuplesKt.to("classification_tab_id", C337620D5h.LJIIIZ(str3));
                mapLIZIZ.put(pair2.getFirst(), pair2.getSecond());
                Pair pair3 = TuplesKt.to("tab_type", "category_level");
                mapLIZIZ.put(pair3.getFirst(), pair3.getSecond());
                Integer followStatus = shopParam.getFollowStatus();
                if (followStatus != null && followStatus.intValue() == 0) {
                    str = "0";
                } else {
                    str = ProfileManager.VERSION;
                }
                Pair pair4 = TuplesKt.to("follow_status", str);
                mapLIZIZ.put(pair4.getFirst(), pair4.getSecond());
                Pair pair5 = TuplesKt.to("click_type", "category_click");
                mapLIZIZ.put(pair5.getFirst(), pair5.getSecond());
                PageFinder pageFinderVia = PageFinder.via((View) view);
                Intrinsics.checkNotNullExpressionValue(pageFinderVia, "via(...)");
                reporter.doAnyEventActionWithBtm("a1.b7635.c68164.d458099", pageFinderVia, "classification_tab_click", mapLIZIZ, new Pair[0]);
                return Unit.INSTANCE;
            }
        });
    }

    public final void LLL(FooterStatus footerStatus) {
        C606340NjZ c606340NjZ = this.q;
        c606340NjZ.c = false;
        c606340NjZ.b = false;
        LLJL().LLLLLJLJLL(footerStatus);
        LLJL().LLLLLLL();
        LLJL().LLLLLL(new C597620NPh(LLJL().k, LLJLILLLLZIIL().k));
        ECRecyclerViewPinnableLayout eCRecyclerViewPinnableLayout = this.i;
        ECShopRecyclerView eCShopRecyclerView = null;
        if (eCRecyclerViewPinnableLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("recyclerViewPinLayout");
            eCRecyclerViewPinnableLayout = null;
        }
        int iLIZJ = eCRecyclerViewPinnableLayout.LIZJ();
        if (-1 != iLIZJ) {
            ECShopRecyclerView eCShopRecyclerView2 = this.h;
            if (eCShopRecyclerView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("recyclerView");
            } else {
                eCShopRecyclerView = eCShopRecyclerView2;
            }
            StaggeredGridLayoutManager layoutManager = eCShopRecyclerView.getLayoutManager();
            if (layoutManager != null) {
                layoutManager.scrollToPositionWithOffset(iLIZJ, 0);
            }
        }
    }

    public final void LLLFF(List<? extends C0NPE> list) {
        C606820NkL c606820NkL = LLJLILLLLZIIL().k;
        ConcurrentHashMap<Integer, C606820NkL> concurrentHashMap = C606820NkL.LIZIZ;
        if (!Intrinsics.areEqual(c606820NkL, C606820NkL.LIZJ)) {
            return;
        }
        int i = 0;
        if (list.size() == 1 && Intrinsics.areEqual(list.get(0).getClass(), C606390Nje.class)) {
            return;
        }
        Iterator<? extends C0NPE> it = list.iterator();
        int i2 = 0;
        while (it.hasNext() && !(it.next() instanceof C606840NkN)) {
            i2++;
        }
        for (Object obj : list) {
            int i3 = i + 1;
            if (i < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            i = i3;
        }
    }

    @Override // X.InterfaceC607170Nku
    public final void onError(String str) {
        LLJL().LLLLL();
        WindowLazyStatusView windowLazyStatusView = null;
        if (LLJL().getBasicItemCount() == 0) {
            ECShopRecyclerView eCShopRecyclerView = this.h;
            if (eCShopRecyclerView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("recyclerView");
                eCShopRecyclerView = null;
            }
            eCShopRecyclerView.setVisibility(8);
            WindowLazyStatusView windowLazyStatusView2 = this.g;
            if (windowLazyStatusView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("statusView");
            } else {
                windowLazyStatusView = windowLazyStatusView2;
            }
            windowLazyStatusView.LIZIZ(C606560Njv.LIZ);
        } else {
            WindowLazyStatusView windowLazyStatusView3 = this.g;
            if (windowLazyStatusView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("statusView");
            } else {
                windowLazyStatusView = windowLazyStatusView3;
            }
            windowLazyStatusView.LIZ();
        }
        this.q.b = false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QFragmentPresenter
    public final void onBind(QModel qModel) {
        WindowTabViewModelDeprecated windowTabViewModelDeprecatedLLJLILLLLZIIL = LLJLILLLLZIIL();
        String secAuthorId = LLJLIL().i.getSecAuthorId();
        String str = (String) LLJLIL().i.getPassThroughParam("pass_through_api");
        WindowLayoutType windowLayoutType = LLJLIL().g.LIZIZ;
        WindowTabDataListResponseDTODeprecated value = LLJLIL().g.LIZJ.getValue();
        windowTabViewModelDeprecatedLLJLILLLLZIIL.getClass();
        Intrinsics.checkNotNullParameter(secAuthorId, "secAuthorId");
        windowTabViewModelDeprecatedLLJLILLLLZIIL.l.LJFF(value, windowLayoutType, secAuthorId, str);
        this.f.getValue();
        ECShopRecyclerView eCShopRecyclerView = this.h;
        if (eCShopRecyclerView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("recyclerView");
            eCShopRecyclerView = null;
        }
        eCShopRecyclerView.setBackgroundResource(R.color.__res_0x7f0607c7);
        this.b.getLifecycle().removeObserver(this);
        this.b.getLifecycle().addObserver(this);
        LLJLIL().G.observe(this.b, new AObjectS152S0100000_14(this, 337));
        this.n.LIZ(this.k.getValue(), new ECWindowTabNewProductPlugin(LLJLIL(), LLJLILLLLZIIL().k, new ALambdaS898S0100000_14(this, 462)));
    }

    @Override // X.InterfaceC607300Nl7
    public final void LLJILLL(WindowTabInfoProvider dto, InterfaceC607050Nki reqParam) {
        Intrinsics.checkNotNullParameter(dto, "dto");
        Intrinsics.checkNotNullParameter(reqParam, "reqParam");
    }

    @Override // X.InterfaceC607170Nku
    public final void LLIILZL(final C606180NjJ data, final ShopWindowVODataType dataType) {
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(dataType, "dataType");
        if (this.b.getLifecycle().getCurrentState() == Lifecycle.State.RESUMED) {
            LLJLLL();
            LLJZIJLIL(data, dataType);
        } else {
            ((ArrayList) this.j).add(new Runnable() { // from class: X.0Nji
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.a.LLJZIJLIL(data, dataType);
                }
            });
        }
    }

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner source, Lifecycle.Event event) {
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(event, "event");
        int i = C606370Njc.LIZIZ[event.ordinal()];
        ECShopRecyclerView eCShopRecyclerView = null;
        if (i != 1) {
            if (i == 2) {
                LLJLLL();
                C606440Njj c606440Njj = this.r;
                ECShopRecyclerView eCShopRecyclerView2 = this.h;
                if (eCShopRecyclerView2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("recyclerView");
                } else {
                    eCShopRecyclerView = eCShopRecyclerView2;
                }
                c606440Njj.LLJJIJIL(eCShopRecyclerView.LJIJJLI());
                return;
            }
            return;
        }
        C606760NkF c606760NkF = LLJLILLLLZIIL().l;
        c606760NkF.c = null;
        c606760NkF.LIZIZ();
    }

    @Override // X.InterfaceC612520NtX
    public final void LLJILJILJ(final C046I recyclerView, int i) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        if (Intrinsics.areEqual(((ArrayList) LLJL().l).get(i).getClass(), C606840NkN.class)) {
            TimonTransmit.android_view_View_post(recyclerView, new Runnable() { // from class: X.0Njd
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    ToolBarView toolBarView;
                    View viewLIZ = C0BAS.LIZ(recyclerView, ToolBarView.class);
                    if ((viewLIZ instanceof ToolBarView) && (toolBarView = (ToolBarView) viewLIZ) != null) {
                        ECWindowTabPresenterDeprecated eCWindowTabPresenterDeprecated = this;
                        eCWindowTabPresenterDeprecated.getClass();
                        SortBarView sortBarView = toolBarView.getSortBarView();
                        if (sortBarView != null) {
                            sortBarView.LIZ("resort", new ALambdaS1001S0100000_14(eCWindowTabPresenterDeprecated, 21));
                        }
                        toolBarView.setDoEventAction(new ALambdaS951S0100000_14(eCWindowTabPresenterDeprecated, 52));
                        toolBarView.setLayoutChangeCallback(new ALambdaS898S0100000_14(eCWindowTabPresenterDeprecated, 463));
                    }
                }
            });
        } else {
            if (!Intrinsics.areEqual(((ArrayList) LLJL().l).get(i).getClass(), C606390Nje.class)) {
                return;
            }
            TimonTransmit.android_view_View_post(recyclerView, new Runnable() { // from class: X.0Njh
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    CategoryScrollView categoryScrollView;
                    View viewLIZ = C0BAS.LIZ(recyclerView, CategoryScrollView.class);
                    if ((viewLIZ instanceof CategoryScrollView) && (categoryScrollView = (CategoryScrollView) viewLIZ) != null) {
                        this.LLJZ(categoryScrollView);
                    }
                }
            });
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v21, types: [X.0NjZ] */
    /* JADX WARN: Type inference failed for: r0v24, types: [X.0Njj] */
    public ECWindowTabPresenterDeprecated(Fragment tabFragment, View rootView) {
        super(tabFragment);
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        Intrinsics.checkNotNullParameter(tabFragment, "tabFragment");
        this.a = rootView;
        this.b = tabFragment;
        this.c = true;
        this.d = LazyKt__LazyJVMKt.lazy(new ALambdaS845S0100000_14(this, 745));
        this.e = LazyKt__LazyJVMKt.lazy(new ALambdaS845S0100000_14(this, 746));
        this.f = LazyKt__LazyJVMKt.lazy(new ALambdaS845S0100000_14(this, 740));
        this.j = new ArrayList();
        this.k = LazyKt__LazyJVMKt.lazy(new ALambdaS845S0100000_14(this, 744));
        this.l = LazyKt__LazyJVMKt.lazy(new ALambdaS845S0100000_14(this, 739));
        this.f7342m = LazyKt__LazyJVMKt.lazy(new ALambdaS845S0100000_14(this, 738));
        this.n = new C607960NmB();
        this.o = new WindowTypeSeparatedAdapter(getFragment(), CollectionsKt__CollectionsKt.emptyList(), AFLambdaS365S0000000_12.get$arr$(74), AFLambdaS311S0000000_14.get$arr$(480));
        this.q = new AbstractC606240NjP<ECShopRecyclerView>() { // from class: X.0NjZ
            @Override // X.AbstractC606240NjP
            public final void LLJJJIL() {
                this.d.LLJLILLLLZIIL().al1();
            }

            @Override // X.AbstractC606240NjP
            public final void LLJJJJ() {
                this.d.LLJL().LLLLLJLJLL(FooterStatus.LOADING);
            }

            @Override // X.AbstractC606240NjP
            public final int LLJJIJIL(RecyclerView recyclerView) {
                ECShopRecyclerView recyclerView2 = (ECShopRecyclerView) recyclerView;
                Intrinsics.checkNotNullParameter(recyclerView2, "recyclerView");
                return recyclerView2.LJJ();
            }
        };
        this.r = new AbstractC606330NjY<ECShopRecyclerView>(new ALambdaS898S0100000_14(this, 464), new ALambdaS898S0100000_14(this, 465)) { // from class: X.0Njj
        };
    }

    public final void LLJZIJLIL(C606180NjJ c606180NjJ, ShopWindowVODataType shopWindowVODataType) {
        C611000Nr5 c611000Nr5;
        C606390Nje c606390Nje;
        WindowProductCategoryVODeprecated windowProductCategoryVODeprecated;
        List<C611000Nr5> list;
        LLJL().LLLLL();
        WindowLazyStatusView windowLazyStatusView = null;
        if (shopWindowVODataType == ShopWindowVODataType.PIN) {
            Iterator<T> it = c606180NjJ.LIZ.iterator();
            int i = 0;
            while (it.hasNext()) {
                it.next();
                int i2 = i + 1;
                if (i < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                ECRecyclerViewPinnableLayout eCRecyclerViewPinnableLayout = this.i;
                if (eCRecyclerViewPinnableLayout == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("recyclerViewPinLayout");
                    eCRecyclerViewPinnableLayout = null;
                }
                eCRecyclerViewPinnableLayout.LIZ(((ArrayList) LLJL().l).size() + i);
                i = i2;
            }
        }
        ECShopRecyclerView eCShopRecyclerView = this.h;
        if (eCShopRecyclerView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("recyclerView");
            eCShopRecyclerView = null;
        }
        eCShopRecyclerView.setVisibility(0);
        if (LLJL().getBasicItemCount() < 10) {
            ECShopRecyclerView eCShopRecyclerView2 = this.h;
            if (eCShopRecyclerView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("recyclerView");
                eCShopRecyclerView2 = null;
            }
            RecyclerView.ItemAnimator itemAnimator = eCShopRecyclerView2.getItemAnimator();
            if (itemAnimator != null) {
                this.p = itemAnimator;
                ECShopRecyclerView eCShopRecyclerView3 = this.h;
                if (eCShopRecyclerView3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("recyclerView");
                    eCShopRecyclerView3 = null;
                }
                eCShopRecyclerView3.setItemAnimator(null);
            }
        }
        ECShopRecyclerView eCShopRecyclerView4 = this.h;
        if (eCShopRecyclerView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("recyclerView");
            eCShopRecyclerView4 = null;
        }
        TimonTransmit.android_view_View_postDelayed(eCShopRecyclerView4, new Runnable() { // from class: X.0Njg
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                ECShopRecyclerView eCShopRecyclerView5 = this.a.h;
                ECShopRecyclerView eCShopRecyclerView6 = null;
                if (eCShopRecyclerView5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("recyclerView");
                    eCShopRecyclerView5 = null;
                }
                if (eCShopRecyclerView5.getItemAnimator() == null) {
                    ECShopRecyclerView eCShopRecyclerView7 = this.a.h;
                    if (eCShopRecyclerView7 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("recyclerView");
                    } else {
                        eCShopRecyclerView6 = eCShopRecyclerView7;
                    }
                    eCShopRecyclerView6.setItemAnimator(this.a.p);
                }
            }
        }, 100L);
        LLLFF(c606180NjJ.LIZ);
        WindowTypeSeparatedAdapter windowTypeSeparatedAdapterLLJL = LLJL();
        synchronized (windowTypeSeparatedAdapterLLJL) {
            windowTypeSeparatedAdapterLLJL.LLLLLJIL(c606180NjJ.LIZ);
        }
        if (Intrinsics.areEqual(c606180NjJ.LIZ.get(0).getClass(), C606390Nje.class)) {
            if (LLJLILLLLZIIL().i == null) {
                C0NPE c0npe = c606180NjJ.LIZ.get(0);
                if ((c0npe instanceof C606390Nje) && (c606390Nje = (C606390Nje) c0npe) != null && (windowProductCategoryVODeprecated = c606390Nje.j) != null && (list = windowProductCategoryVODeprecated.j) != null) {
                    c611000Nr5 = (C611000Nr5) CollectionsKt___CollectionsKt.getOrNull(list, 0);
                } else {
                    c611000Nr5 = null;
                }
                LLJLILLLLZIIL().i = c611000Nr5;
            }
            ECShopRecyclerView eCShopRecyclerView5 = this.h;
            if (eCShopRecyclerView5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("recyclerView");
                eCShopRecyclerView5 = null;
            }
            TimonTransmit.android_view_View_post(eCShopRecyclerView5, new Runnable() { // from class: X.0Njf
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    CategoryScrollView categoryScrollView;
                    ECShopRecyclerView eCShopRecyclerView6 = this.a.h;
                    if (eCShopRecyclerView6 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("recyclerView");
                        eCShopRecyclerView6 = null;
                    }
                    View viewLIZ = C0BAS.LIZ(eCShopRecyclerView6, CategoryScrollView.class);
                    if ((viewLIZ instanceof CategoryScrollView) && (categoryScrollView = (CategoryScrollView) viewLIZ) != null) {
                        this.a.LLJZ(categoryScrollView);
                    }
                }
            });
        }
        C0NPE c0npe2 = (C0NPE) CollectionsKt___CollectionsKt.firstOrNull((List) c606180NjJ.LIZ);
        if (c0npe2 != null && (c0npe2 instanceof C606840NkN)) {
            LLJLIL().g.LIZIZ = ((C606840NkN) c0npe2).k;
            ECShopRecyclerView eCShopRecyclerView6 = this.h;
            if (eCShopRecyclerView6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("recyclerView");
                eCShopRecyclerView6 = null;
            }
            TimonTransmit.android_view_View_post(eCShopRecyclerView6, new Runnable() { // from class: X.0Njb
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    ToolBarView toolBarView;
                    ECShopRecyclerView eCShopRecyclerView7 = this.a.h;
                    WindowLazyStatusView windowLazyStatusView2 = null;
                    if (eCShopRecyclerView7 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("recyclerView");
                        eCShopRecyclerView7 = null;
                    }
                    View viewLIZ = C0BAS.LIZ(eCShopRecyclerView7, ToolBarView.class);
                    if ((viewLIZ instanceof ToolBarView) && (toolBarView = (ToolBarView) viewLIZ) != null) {
                        ECWindowTabPresenterDeprecated eCWindowTabPresenterDeprecated = this.a;
                        eCWindowTabPresenterDeprecated.getClass();
                        SortBarView sortBarView = toolBarView.getSortBarView();
                        if (sortBarView != null) {
                            sortBarView.LIZ("resort", new ALambdaS1001S0100000_14(eCWindowTabPresenterDeprecated, 21));
                        }
                        toolBarView.setDoEventAction(new ALambdaS951S0100000_14(eCWindowTabPresenterDeprecated, 52));
                        toolBarView.setLayoutChangeCallback(new ALambdaS898S0100000_14(eCWindowTabPresenterDeprecated, 463));
                        WindowLazyStatusView windowLazyStatusView3 = eCWindowTabPresenterDeprecated.g;
                        if (windowLazyStatusView3 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("statusView");
                            windowLazyStatusView3 = null;
                        }
                        WindowLazyStatusView windowLazyStatusView4 = eCWindowTabPresenterDeprecated.g;
                        if (windowLazyStatusView4 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("statusView");
                            windowLazyStatusView4 = null;
                        }
                        int paddingLeft = windowLazyStatusView4.getPaddingLeft();
                        int bottom = toolBarView.getBottom();
                        WindowLazyStatusView windowLazyStatusView5 = eCWindowTabPresenterDeprecated.g;
                        if (windowLazyStatusView5 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("statusView");
                            windowLazyStatusView5 = null;
                        }
                        int paddingRight = windowLazyStatusView5.getPaddingRight();
                        WindowLazyStatusView windowLazyStatusView6 = eCWindowTabPresenterDeprecated.g;
                        if (windowLazyStatusView6 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("statusView");
                        } else {
                            windowLazyStatusView2 = windowLazyStatusView6;
                        }
                        windowLazyStatusView3.setPadding(paddingLeft, bottom, paddingRight, windowLazyStatusView2.getPaddingBottom());
                    }
                }
            });
        }
        WindowLazyStatusView windowLazyStatusView2 = this.g;
        if (windowLazyStatusView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("statusView");
        } else {
            windowLazyStatusView = windowLazyStatusView2;
        }
        windowLazyStatusView.LIZ();
        this.q.b = false;
    }
}
