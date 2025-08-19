package com.bytedance.android.window.shop.home.tab.presenter;

import X.AbstractC606240NjP;
import X.AbstractC606330NjY;
import X.AbstractC606460Njl;
import X.C046I;
import X.C0NKM;
import X.C0NPE;
import X.C1G3B;
import X.C597620NPh;
import X.C606180NjJ;
import X.C606210NjM;
import X.C606220NjN;
import X.C606320NjX;
import X.C606390Nje;
import X.C606540Njt;
import X.C606550Nju;
import X.C606560Njv;
import X.C606580Njx;
import X.C606590Njy;
import X.C606750NkE;
import X.C606820NkL;
import X.C606840NkN;
import X.C606970Nka;
import X.C607070Nkk;
import X.C607960NmB;
import X.C609560Nol;
import X.C609960NpP;
import X.C612650Ntk;
import X.InterfaceC607050Nki;
import X.InterfaceC607170Nku;
import X.InterfaceC607640Nlf;
import X.InterfaceC607970NmC;
import X.InterfaceC612520NtX;
import Y.AObjectS123S0300000_14;
import Y.AObjectS152S0100000_14;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleEventObserver;
import androidx.lifecycle.LifecycleOwner;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.utils.EventBusWrapper;
import com.bytedance.android.ec.hybrid.list.entity.ECHybridListVO;
import com.bytedance.android.ec.hybrid.list.util.ECDensityUtil;
import com.bytedance.android.ec.window.base.repository.vo.WindowV2ProductItemVO;
import com.bytedance.android.ec.window.base.status.WindowLazyStatusView;
import com.bytedance.android.ui.base.widget.tablayout.ECTabLayout;
import com.bytedance.android.window.shop.WindowLaunchTask;
import com.bytedance.android.window.shop.holder.footer.FooterStatus;
import com.bytedance.android.window.shop.home.WindowTabExtViewModel;
import com.bytedance.android.window.shop.home.presenter.plugin.ECWindowSoundChangedNotifierPlugin;
import com.bytedance.android.window.shop.home.tab.WindowTabViewModel;
import com.bytedance.android.window.shop.home.tab.common.CategoryRequestParamKey;
import com.bytedance.android.window.shop.home.tab.presenter.ECWindowTabPresenter;
import com.bytedance.android.window.shop.home.tab.tabplugin.ECCategoryCheckPopupPlugin;
import com.bytedance.android.window.shop.home.tab.tabplugin.ECWindowTabCardListOperationPlugin;
import com.bytedance.android.window.shop.home.tab.tabplugin.ECWindowTabNewProductPlugin;
import com.bytedance.android.window.shop.home.tab.tabplugin.TabNavigationParams;
import com.bytedance.android.window.shop.home.tab.tabplugin.WindowNavigationParam;
import com.bytedance.android.window.shop.home.viewmodel.ECWindowViewModel;
import com.bytedance.android.window.shop.lifecycle.WindowBusinessMonitor;
import com.bytedance.android.window.shop.product.pinrecyclerview.ECRecyclerViewPinnableLayout;
import com.bytedance.android.window.shop.repository.compat.WindowTabInfoProvider;
import com.bytedance.android.window.shop.repository.dto.WindowTabDataListResponseDTODeprecated;
import com.bytedance.android.window.shop.repository.tab.datasource.ShopWindowDataSourceConfig;
import com.bytedance.android.window.shop.repository.tab.datasource.ShopWindowVODataType;
import com.bytedance.android.window.shop.repository.tab.datasource.impl.BaseShopWindowDataSource;
import com.bytedance.android.window.shop.repository.tab.entity.CardPosition;
import com.bytedance.android.window.shop.repository.tab.entity.WindowLayoutType;
import com.bytedance.android.window.shop.widget.ECShopRecyclerView;
import com.bytedance.android.window.shop.widget.ECWindowTabLayout;
import com.bytedance.android.window.shop.widget.SortBarView;
import com.bytedance.android.window.shop.widget.SubCategoryView;
import com.bytedance.android.window.shop.widget.ToolBarView;
import com.bytedance.android.window.shop.widget.WindowTypeSeparatedAdapter;
import com.bytedance.commerce.base.rxjava.scheduler.SchedulerUtilKt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QFragmentPresenter;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.Observable;
import io.reactivex.ObservableSource;
import io.reactivex.Observer;
import io.reactivex.subjects.ReplaySubject;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS311S0000000_14;
import kotlin.jvm.internal.AFLambdaS365S0000000_12;
import kotlin.jvm.internal.ALambdaS1001S0100000_14;
import kotlin.jvm.internal.ALambdaS487S0200000_14;
import kotlin.jvm.internal.ALambdaS845S0100000_14;
import kotlin.jvm.internal.ALambdaS898S0100000_14;
import kotlin.jvm.internal.ALambdaS951S0100000_14;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes7.dex */
public final class ECWindowTabPresenter extends QFragmentPresenter implements InterfaceC607170Nku, LifecycleEventObserver, InterfaceC612520NtX {
    public final View a;
    public final Fragment b;
    public final QLiveData<InterfaceC607640Nlf> c;
    public boolean d;
    public final Lazy e;
    public final Lazy f;
    public final Lazy g;
    public final Lazy h;
    public final Lazy i;
    public WindowLazyStatusView j;
    public ECShopRecyclerView k;
    public ECRecyclerViewPinnableLayout l;

    /* renamed from: m, reason: collision with root package name */
    public ToolBarView f7340m;
    public SubCategoryView n;
    public final List<Runnable> o;
    public final ReplaySubject<ToolBarView> p;
    public final Lazy q;
    public final Lazy r;
    public final Lazy s;

    /* renamed from: t, reason: collision with root package name */
    public final C607960NmB f7341t;
    public final WindowTypeSeparatedAdapter u;
    public final C606220NjN v;
    public final C606320NjX w;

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

    @Override // X.InterfaceC612520NtX
    public final void LLJILJILJ(C046I recyclerView, int i) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
    }

    public final WindowTypeSeparatedAdapter LLJL() {
        return (WindowTypeSeparatedAdapter) this.s.getValue();
    }

    public final ECWindowViewModel LLJLIL() {
        return (ECWindowViewModel) this.e.getValue();
    }

    public final WindowTabViewModel LLJLILLLLZIIL() {
        return (WindowTabViewModel) this.f.getValue();
    }

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QFragmentPresenter
    public final void onUnBind() {
        super.onUnBind();
        this.f7341t.LIZIZ();
    }

    public final synchronized void LLJLLL() {
        while (!this.o.isEmpty()) {
            ((Runnable) ((ArrayList) this.o).remove(0)).run();
        }
    }

    public final void LLJJL() {
        LLJL().LLLLL();
        WindowLazyStatusView windowLazyStatusView = null;
        if (LLJL().getBasicItemCount() == 0) {
            WindowLazyStatusView windowLazyStatusView2 = this.j;
            if (windowLazyStatusView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("statusView");
            } else {
                windowLazyStatusView = windowLazyStatusView2;
            }
            windowLazyStatusView.LIZIZ(C606550Nju.LIZ);
        } else {
            WindowLazyStatusView windowLazyStatusView3 = this.j;
            if (windowLazyStatusView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("statusView");
            } else {
                windowLazyStatusView = windowLazyStatusView3;
            }
            windowLazyStatusView.LIZ();
        }
        LLJL().LLLLLJLJLL(FooterStatus.NO_MORE);
        C606220NjN c606220NjN = this.v;
        c606220NjN.b = false;
        c606220NjN.c = true;
    }

    @Override // X.InterfaceC607170Nku
    public final void LJJIIZ(BaseShopWindowDataSource<?, ?> baseShopWindowDataSource) {
        if (((ArrayList) this.o).isEmpty()) {
            LLJJL();
            return;
        }
        ((ArrayList) this.o).add(new Runnable() { // from class: X.0NjW
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.LLJJL();
            }
        });
    }

    public final void LLL(WindowLayoutType windowLayoutType) {
        AbstractC606460Njl abstractC606460Njl;
        WindowLazyStatusView windowLazyStatusView = this.j;
        if (windowLazyStatusView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("statusView");
            windowLazyStatusView = null;
        }
        int i = C606210NjM.LIZ[windowLayoutType.ordinal()];
        if (i != 1) {
            if (i == 2) {
                abstractC606460Njl = C606540Njt.LIZ;
            } else {
                throw new NoWhenBranchMatchedException();
            }
        } else {
            abstractC606460Njl = C606580Njx.LIZ;
        }
        windowLazyStatusView.LIZIZ(abstractC606460Njl);
        LLLFF(LLJL().l);
        LLJL().notifyDataSetChanged();
    }

    public final void LLJZIJLIL(FooterStatus footerStatus) {
        C606220NjN c606220NjN = this.v;
        c606220NjN.c = false;
        c606220NjN.b = false;
        LLJL().LLLLLJLJLL(footerStatus);
        LLJL().LLLLLLL();
        LLJL().LLLLLL(new C597620NPh(LLJL().k, LLJLILLLLZIIL().h));
        ECRecyclerViewPinnableLayout eCRecyclerViewPinnableLayout = this.l;
        ECShopRecyclerView eCShopRecyclerView = null;
        if (eCRecyclerViewPinnableLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("recyclerViewPinLayout");
            eCRecyclerViewPinnableLayout = null;
        }
        int iLIZJ = eCRecyclerViewPinnableLayout.LIZJ();
        if (-1 != iLIZJ) {
            ECShopRecyclerView eCShopRecyclerView2 = this.k;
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
        WindowLayoutType windowLayoutType;
        C606840NkN c606840NkN;
        C606820NkL c606820NkL = LLJLILLLLZIIL().h;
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
        while (true) {
            if (it.hasNext()) {
                if (it.next() instanceof C606840NkN) {
                    break;
                } else {
                    i2++;
                }
            } else {
                i2 = -1;
                break;
            }
        }
        for (Object obj : list) {
            int i3 = i + 1;
            if (i < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            C0NPE c0npe = (C0NPE) obj;
            if (i == i2 && (windowLayoutType = LLJLIL().g.LIZIZ) != null && (c0npe instanceof C606840NkN) && (c606840NkN = (C606840NkN) c0npe) != null) {
                c606840NkN.k = windowLayoutType;
            }
            i = i3;
        }
    }

    @Override // X.InterfaceC607170Nku
    public final void onError(String str) {
        LLJL().LLLLL();
        WindowLazyStatusView windowLazyStatusView = null;
        if (LLJL().getBasicItemCount() == 0) {
            ECShopRecyclerView eCShopRecyclerView = this.k;
            if (eCShopRecyclerView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("recyclerView");
                eCShopRecyclerView = null;
            }
            eCShopRecyclerView.setVisibility(8);
            WindowLazyStatusView windowLazyStatusView2 = this.j;
            if (windowLazyStatusView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("statusView");
            } else {
                windowLazyStatusView = windowLazyStatusView2;
            }
            windowLazyStatusView.LIZIZ(C606560Njv.LIZ);
        } else {
            WindowLazyStatusView windowLazyStatusView3 = this.j;
            if (windowLazyStatusView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("statusView");
            } else {
                windowLazyStatusView = windowLazyStatusView3;
            }
            windowLazyStatusView.LIZ();
        }
        this.v.b = false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QFragmentPresenter
    public final void onBind(QModel qModel) {
        QLiveData<InterfaceC607640Nlf> qLiveData = this.c;
        if (qLiveData != null) {
            qLiveData.setValue(new InterfaceC607640Nlf() { // from class: X.0NjL
                @Override // X.InterfaceC607640Nlf
                public final void LIZ(String categoryId, String categoryName) {
                    Intrinsics.checkNotNullParameter(categoryId, "categoryId");
                    Intrinsics.checkNotNullParameter(categoryName, "categoryName");
                    this.LIZ.LLJLILLLLZIIL().e = categoryName;
                    this.LIZ.LLJLILLLLZIIL().el1(this.LIZ.LLJLIL().i.getTargetTabType(), categoryId);
                    WindowTabViewModel windowTabViewModelLLJLILLLLZIIL = this.LIZ.LLJLILLLLZIIL();
                    String secAuthorId = this.LIZ.LLJLIL().i.getSecAuthorId();
                    String str = (String) this.LIZ.LLJLIL().i.getPassThroughParam("pass_through_api");
                    WindowTabDataListResponseDTODeprecated value = this.LIZ.LLJLIL().g.LIZJ.getValue();
                    windowTabViewModelLLJLILLLLZIIL.getClass();
                    Intrinsics.checkNotNullParameter(secAuthorId, "secAuthorId");
                    String str2 = null;
                    windowTabViewModelLLJLILLLLZIIL.s.LJFF(value, null, secAuthorId, str);
                    WindowTabViewModel windowTabViewModelLLJLILLLLZIIL2 = this.LIZ.LLJLILLLLZIIL();
                    TabNavigationParams tabNavigationParamsRemoveAnchorParam = this.LIZ.LLJLIL().i.removeAnchorParam(new CategoryRequestParamKey(this.LIZ.LLJLILLLLZIIL().f, this.LIZ.LLJLIL().i.getTargetTabType()));
                    C606750NkE c606750NkE = windowTabViewModelLLJLILLLLZIIL2.s;
                    if (tabNavigationParamsRemoveAnchorParam == null) {
                        c606750NkE.getClass();
                    } else {
                        BaseShopWindowDataSource<? extends InterfaceC607050Nki, ? extends ShopWindowDataSourceConfig<? extends InterfaceC607050Nki>> baseShopWindowDataSource = c606750NkE.d;
                        if (baseShopWindowDataSource != null) {
                            ((InterfaceC607050Nki) baseShopWindowDataSource.LIZIZ.LIZIZ()).fillWithNaviParams(tabNavigationParamsRemoveAnchorParam);
                        }
                        WindowNavigationParam<String> forceInsertInfo = tabNavigationParamsRemoveAnchorParam.getForceInsertInfo();
                        if (forceInsertInfo != null) {
                            C607310Nl8 c607310Nl8 = WindowNavigationParam.Companion;
                            String str3 = windowTabViewModelLLJLILLLLZIIL2.p;
                            c607310Nl8.getClass();
                            str2 = (String) C607310Nl8.LIZ(forceInsertInfo, str3);
                        }
                    }
                    windowTabViewModelLLJLILLLLZIIL2.p = str2;
                    this.LIZ.LLJLILLLLZIIL().al1();
                }
            });
        }
        WindowTabViewModel windowTabViewModelLLJLILLLLZIIL = LLJLILLLLZIIL();
        String secAuthorId = LLJLIL().i.getSecAuthorId();
        String str = (String) LLJLIL().i.getPassThroughParam("pass_through_api");
        WindowTabDataListResponseDTODeprecated value = LLJLIL().g.LIZJ.getValue();
        windowTabViewModelLLJLILLLLZIIL.getClass();
        Intrinsics.checkNotNullParameter(secAuthorId, "secAuthorId");
        windowTabViewModelLLJLILLLLZIIL.s.LJFF(value, null, secAuthorId, str);
        this.i.getValue();
        this.b.getLifecycle().removeObserver(this);
        this.b.getLifecycle().addObserver(this);
        LLJLIL().G.observe(this.b, new AObjectS152S0100000_14(this, 336));
        C606820NkL c606820NkL = LLJLILLLLZIIL().h;
        C606820NkL c606820NkL2 = C606820NkL.LIZJ;
        if (Intrinsics.areEqual(c606820NkL, c606820NkL2)) {
            C607960NmB c607960NmB = this.f7341t;
            InterfaceC607970NmC[] interfaceC607970NmCArr = new InterfaceC607970NmC[5];
            interfaceC607970NmCArr[0] = this.q.getValue();
            ECWindowViewModel eCWindowViewModelLLJLIL = LLJLIL();
            ECShopRecyclerView eCShopRecyclerView = this.k;
            if (eCShopRecyclerView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("recyclerView");
                eCShopRecyclerView = null;
            }
            interfaceC607970NmCArr[1] = new ECWindowSoundChangedNotifierPlugin(eCWindowViewModelLLJLIL, null, eCShopRecyclerView);
            ReplaySubject<ToolBarView> replaySubject = this.p;
            final C612650Ntk<Boolean> source = LLJLIL().c;
            final AFLambdaS365S0000000_12 transformer = AFLambdaS365S0000000_12.get$arr$(72);
            Intrinsics.checkNotNullParameter(source, "source");
            Intrinsics.checkNotNullParameter(transformer, "transformer");
            interfaceC607970NmCArr[2] = new ECCategoryCheckPopupPlugin(replaySubject, new ObservableSource() { // from class: X.0Nts
                @Override // io.reactivex.ObservableSource
                public final void subscribe(final Observer<? super T> observer) {
                    Intrinsics.checkNotNullParameter(observer, "observer");
                    Object value2 = source.getValue();
                    if (value2 != null) {
                        T tInvoke = transformer.invoke(value2);
                        Intrinsics.checkNotNull(tInvoke);
                        observer.onNext(tInvoke);
                        observer.onComplete();
                        return;
                    }
                    View view = this.getView();
                    final C612650Ntk<Object> c612650Ntk = source;
                    final ECWindowTabPresenter eCWindowTabPresenter = this;
                    final Function1<Object, T> function1 = transformer;
                    TimonTransmit.android_view_View_post(view, new Runnable() { // from class: X.0Ntv
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            c612650Ntk.LIZIZ(eCWindowTabPresenter.getFragment(), new AObjectS123S0300000_14(observer, function1, c612650Ntk, 3), true);
                        }
                    });
                }
            });
            interfaceC607970NmCArr[3] = new ECWindowTabCardListOperationPlugin(LLJLIL(), LLJLILLLLZIIL().f, new ALambdaS898S0100000_14(this, 455), new ALambdaS898S0100000_14(this, 456));
            interfaceC607970NmCArr[4] = new ECWindowTabNewProductPlugin(LLJLIL(), c606820NkL2, new ALambdaS898S0100000_14(this, 457));
            c607960NmB.LIZ(interfaceC607970NmCArr);
        }
    }

    @Override // X.InterfaceC607300Nl7
    public final void LLJILLL(WindowTabInfoProvider dto, InterfaceC607050Nki reqParam) {
        Intrinsics.checkNotNullParameter(dto, "dto");
        Intrinsics.checkNotNullParameter(reqParam, "reqParam");
        WindowBusinessMonitor.LIZIZ(LLJLIL(), dto, reqParam);
    }

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner source, Lifecycle.Event event) {
        ToolBarView toolBarView;
        WindowLayoutType currentLayoutType;
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(event, "event");
        int i = C606210NjM.LIZIZ[event.ordinal()];
        ECShopRecyclerView eCShopRecyclerView = null;
        if (i != 1) {
            if (i != 2) {
                if (i == 3 && (toolBarView = this.f7340m) != null && (currentLayoutType = toolBarView.getCurrentLayoutType()) != null) {
                    LLJLIL().g.LIZIZ = currentLayoutType;
                    return;
                }
                return;
            }
            LLJLLL();
            WindowLayoutType currentLayoutType2 = LLJLIL().g.LIZIZ;
            if (currentLayoutType2 == null) {
                ToolBarView toolBarView2 = this.f7340m;
                if (toolBarView2 != null) {
                    currentLayoutType2 = toolBarView2.getCurrentLayoutType();
                } else {
                    currentLayoutType2 = null;
                }
            }
            if (currentLayoutType2 != null && currentLayoutType2 != LLJL().k) {
                ECShopRecyclerView eCShopRecyclerView2 = this.k;
                if (eCShopRecyclerView2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("recyclerView");
                    eCShopRecyclerView2 = null;
                }
                int iLJIJJLI = eCShopRecyclerView2.LJIJJLI();
                ToolBarView toolBarView3 = this.f7340m;
                if (toolBarView3 != null) {
                    toolBarView3.I1(currentLayoutType2);
                }
                LLJL().LLLLLLJ(currentLayoutType2);
                LLL(currentLayoutType2);
                ECShopRecyclerView eCShopRecyclerView3 = this.k;
                if (eCShopRecyclerView3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("recyclerView");
                    eCShopRecyclerView3 = null;
                }
                eCShopRecyclerView3.scrollToPosition(iLJIJJLI);
            }
            C606320NjX c606320NjX = this.w;
            ECShopRecyclerView eCShopRecyclerView4 = this.k;
            if (eCShopRecyclerView4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("recyclerView");
            } else {
                eCShopRecyclerView = eCShopRecyclerView4;
            }
            c606320NjX.LLJJIJIL(eCShopRecyclerView.LJIJJLI());
            return;
        }
        C606750NkE c606750NkE = LLJLILLLLZIIL().s;
        c606750NkE.c = null;
        c606750NkE.LIZIZ();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v2, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r2v3, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r2v6, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r6v1, types: [com.bytedance.android.window.shop.home.WindowTabExtViewModel] */
    @Override // X.InterfaceC607170Nku
    public final void LLIILZL(C606180NjJ data, final ShopWindowVODataType dataType) {
        ECHybridListVO eCHybridListVO;
        Object next;
        ?? EmptyList;
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(dataType, "dataType");
        Iterator it = data.LIZ.iterator();
        while (true) {
            eCHybridListVO = null;
            if (it.hasNext()) {
                next = it.next();
                if (((C0NPE) next).a == 102) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        if ((next instanceof C607070Nkk) && next != null) {
            LLJLIL().f7343J.LIZIZ(C607070Nkk.k, next);
            EventBusWrapper.post(new C606590Njy(LLJLIL().i.getSecAuthorId()));
        }
        List<C0NPE> list = data.LIZ;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (((C0NPE) obj).f == CardPosition.GLOBAL) {
                arrayList.add(obj);
            }
        }
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            C0NPE vo = (C0NPE) it2.next();
            C0NKM c0nkm = (C0NKM) this.h.getValue();
            c0nkm.getClass();
            Intrinsics.checkNotNullParameter(vo, "vo");
            C0NPE c0npe = c0nkm.a.get(Integer.valueOf(vo.a));
            if (c0npe == null || !Intrinsics.areEqual(c0npe, vo)) {
                c0nkm.a.put(Integer.valueOf(vo.a), vo);
                c0nkm.Yk1();
            }
        }
        ?? r6 = (WindowTabExtViewModel) this.g.getValue();
        String secAuthorId = LLJLIL().i.getSecAuthorId();
        String str = (String) LLJLIL().i.getPassThroughParam("pass_through_api");
        if (str == null) {
            str = "";
        }
        List<C0NPE> list2 = data.LIZ;
        if (list2 != null) {
            EmptyList = new ArrayList();
            Iterator it3 = list2.iterator();
            while (it3.hasNext()) {
                WindowV2ProductItemVO windowV2ProductItemVOLIZIZ = ((C0NPE) it3.next()).LIZIZ();
                if (windowV2ProductItemVOLIZIZ != null) {
                    EmptyList.add(windowV2ProductItemVOLIZIZ);
                }
            }
        } else {
            EmptyList = CollectionsKt__CollectionsKt.emptyList();
        }
        r6.Yk1(secAuthorId, str, EmptyList);
        List<C0NPE> list3 = data.LIZ;
        ArrayList arrayList2 = new ArrayList();
        for (Object obj2 : list3) {
            if (((C0NPE) obj2).f == CardPosition.NORMAL) {
                arrayList2.add(obj2);
            }
        }
        final C606180NjJ c606180NjJ = new C606180NjJ(arrayList2, data.LIZIZ, eCHybridListVO, 12);
        if (this.b.getLifecycle().getCurrentState() == Lifecycle.State.RESUMED) {
            LLJLLL();
            LLJZ(c606180NjJ, dataType);
        } else {
            ((ArrayList) this.o).add(new Runnable() { // from class: X.0NjT
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.a.LLJZ(c606180NjJ, dataType);
                }
            });
        }
    }

    public final void LLJZ(C606180NjJ c606180NjJ, ShopWindowVODataType shopWindowVODataType) {
        C606970Nka c606970Nka;
        C606840NkN c606840NkN;
        ToolBarView toolBarView;
        C609560Nol c609560NolLIZ = C609960NpP.LIZ(LLJLILLLLZIIL().f7337t);
        if (c609560NolLIZ != null) {
            c609560NolLIZ.LIZLLL();
        }
        Object objFirstOrNull = CollectionsKt___CollectionsKt.firstOrNull((List<? extends Object>) c606180NjJ.LIZ);
        WindowLazyStatusView windowLazyStatusView = null;
        ECWindowTabLayout eCWindowTabLayout = null;
        if (objFirstOrNull instanceof C606970Nka) {
            c606970Nka = (C606970Nka) objFirstOrNull;
        } else {
            c606970Nka = null;
        }
        if (c606970Nka != null) {
            LLJLILLLLZIIL().g = c606970Nka.k;
            SubCategoryView subCategoryView = (SubCategoryView) getQuery().find(R.id.g_0_res_0x7f0a3319).view();
            subCategoryView.LIZ(c606970Nka);
            ECTabLayout.OnTabSelectedListener onTabSelectedListener = new ECTabLayout.OnTabSelectedListener() { // from class: X.0NjK
                @Override // com.bytedance.android.ui.base.widget.tablayout.ECTabLayout.BaseOnTabSelectedListener
                public final void onTabReselected(ECTabLayout.Tab tab) {
                }

                @Override // com.bytedance.android.ui.base.widget.tablayout.ECTabLayout.BaseOnTabSelectedListener
                public final /* synthetic */ void onTabSelected(ECTabLayout.Tab tab, boolean z) {
                    ECTabLayout.BaseOnTabSelectedListener.CC.$default$onTabSelected(this, tab, z);
                }

                @Override // com.bytedance.android.ui.base.widget.tablayout.ECTabLayout.BaseOnTabSelectedListener
                public final void onTabUnselected(ECTabLayout.Tab tab) {
                }

                @Override // com.bytedance.android.ui.base.widget.tablayout.ECTabLayout.BaseOnTabSelectedListener
                public final void onTabSelected(ECTabLayout.Tab tab) {
                    String string;
                    Object tag;
                    ECWindowTabPresenter eCWindowTabPresenter = this.a;
                    eCWindowTabPresenter.getClass();
                    ECShopRecyclerView eCShopRecyclerView = null;
                    if (tab != null && (tag = tab.getTag()) != null) {
                        string = tag.toString();
                    } else {
                        string = null;
                    }
                    ECShopRecyclerView eCShopRecyclerView2 = eCWindowTabPresenter.k;
                    if (eCShopRecyclerView2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("recyclerView");
                    } else {
                        eCShopRecyclerView = eCShopRecyclerView2;
                    }
                    eCShopRecyclerView.scrollToPosition(0);
                    if (string != null) {
                        eCWindowTabPresenter.LLJZIJLIL(FooterStatus.NOTHING);
                        WindowTabViewModel windowTabViewModelLLJLILLLLZIIL = eCWindowTabPresenter.LLJLILLLLZIIL();
                        WindowLayoutType layoutType = eCWindowTabPresenter.LLJL().k;
                        windowTabViewModelLLJLILLLLZIIL.getClass();
                        Intrinsics.checkNotNullParameter(layoutType, "layoutType");
                        windowTabViewModelLLJLILLLLZIIL.fl1(windowTabViewModelLLJLILLLLZIIL.n, windowTabViewModelLLJLILLLLZIIL.o, string, layoutType, null);
                    }
                }
            };
            ECWindowTabLayout eCWindowTabLayout2 = subCategoryView.a;
            if (eCWindowTabLayout2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("subCategoryTab");
            } else {
                eCWindowTabLayout = eCWindowTabLayout2;
            }
            eCWindowTabLayout.addOnTabSelectedListener(onTabSelectedListener);
            subCategoryView.LIZIZ(LLJLILLLLZIIL().g);
            subCategoryView.setVisibility(0);
            this.n = subCategoryView;
            return;
        }
        LLJL().LLLLL();
        if (shopWindowVODataType == ShopWindowVODataType.PIN) {
            Iterator<T> it = c606180NjJ.LIZ.iterator();
            int i = 0;
            while (it.hasNext()) {
                it.next();
                int i2 = i + 1;
                if (i < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                ECRecyclerViewPinnableLayout eCRecyclerViewPinnableLayout = this.l;
                if (eCRecyclerViewPinnableLayout == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("recyclerViewPinLayout");
                    eCRecyclerViewPinnableLayout = null;
                }
                eCRecyclerViewPinnableLayout.LIZ(((ArrayList) LLJL().l).size() + i);
                i = i2;
            }
        }
        ECShopRecyclerView eCShopRecyclerView = this.k;
        if (eCShopRecyclerView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("recyclerView");
            eCShopRecyclerView = null;
        }
        eCShopRecyclerView.setVisibility(0);
        LLLFF(c606180NjJ.LIZ);
        C1G3B<?> c1g3bFl1 = LLJLIL().fl1();
        if (c1g3bFl1 != null) {
            c1g3bFl1.LIZJ(WindowLaunchTask.LJI);
        }
        WindowTypeSeparatedAdapter windowTypeSeparatedAdapterLLJL = LLJL();
        synchronized (windowTypeSeparatedAdapterLLJL) {
            windowTypeSeparatedAdapterLLJL.LLLLLJIL(c606180NjJ.LIZ);
        }
        Object objFirstOrNull2 = CollectionsKt___CollectionsKt.firstOrNull((List<? extends Object>) c606180NjJ.LIZ);
        if ((objFirstOrNull2 instanceof C606840NkN) && (c606840NkN = (C606840NkN) objFirstOrNull2) != null) {
            ViewGroup viewGroup = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.g_w_res_0x7f0a333d);
            View viewInflate = LayoutInflater.from(getView().getContext()).inflate(R.layout.__res_0x7f0d0f21, (ViewGroup) null);
            if ((viewInflate instanceof ToolBarView) && (toolBarView = (ToolBarView) viewInflate) != null) {
                Observable observableJust = Observable.just(toolBarView);
                Intrinsics.checkNotNullExpressionValue(observableJust, "just(...)");
                SchedulerUtilKt.io2main(observableJust).subscribe(this.p);
                this.f7340m = toolBarView;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(viewGroup);
                viewGroup.addView(toolBarView, -1, ECDensityUtil.INSTANCE.getDp(36));
                toolBarView.setLifecycleOwner(getFragment());
                toolBarView.setDoEventAction(new ALambdaS951S0100000_14(this, 51));
                toolBarView.D1(c606840NkN);
                SortBarView sortBarView = toolBarView.getSortBarView();
                if (sortBarView != null) {
                    sortBarView.LIZ("resort", new ALambdaS1001S0100000_14(this, 20));
                }
                WindowLayoutType currentLayoutType = LLJLIL().g.LIZIZ;
                if (currentLayoutType == null) {
                    currentLayoutType = toolBarView.getCurrentLayoutType();
                }
                toolBarView.I1(currentLayoutType);
                toolBarView.setLayoutChangeCallback(new ALambdaS487S0200000_14(this, toolBarView, 83));
                toolBarView.setFilterTypeChangeCB(new ALambdaS898S0100000_14(this, 458));
            }
        }
        WindowLazyStatusView windowLazyStatusView2 = this.j;
        if (windowLazyStatusView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("statusView");
        } else {
            windowLazyStatusView = windowLazyStatusView2;
        }
        windowLazyStatusView.LIZ();
        this.v.b = false;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v26, types: [X.0NjN] */
    /* JADX WARN: Type inference failed for: r0v29, types: [X.0NjX] */
    public ECWindowTabPresenter(View rootView, Fragment tabFragment, QLiveData<InterfaceC607640Nlf> qLiveData) {
        super(tabFragment);
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        Intrinsics.checkNotNullParameter(tabFragment, "tabFragment");
        this.a = rootView;
        this.b = tabFragment;
        this.c = qLiveData;
        this.d = true;
        this.e = LazyKt__LazyJVMKt.lazy(new ALambdaS845S0100000_14(this, 733));
        this.f = LazyKt__LazyJVMKt.lazy(new ALambdaS845S0100000_14(this, 736));
        this.g = LazyKt__LazyJVMKt.lazy(new ALambdaS845S0100000_14(this, 735));
        this.h = LazyKt__LazyJVMKt.lazy(new ALambdaS845S0100000_14(this, 734));
        this.i = LazyKt__LazyJVMKt.lazy(new ALambdaS845S0100000_14(this, 728));
        this.o = new ArrayList();
        ReplaySubject<ToolBarView> replaySubjectCreate = ReplaySubject.create();
        Intrinsics.checkNotNullExpressionValue(replaySubjectCreate, "create(...)");
        this.p = replaySubjectCreate;
        this.q = LazyKt__LazyJVMKt.lazy(new ALambdaS845S0100000_14(this, 732));
        this.r = LazyKt__LazyJVMKt.lazy(new ALambdaS845S0100000_14(this, 727));
        this.s = LazyKt__LazyJVMKt.lazy(new ALambdaS845S0100000_14(this, 726));
        this.f7341t = new C607960NmB();
        this.u = new WindowTypeSeparatedAdapter(getFragment(), CollectionsKt__CollectionsKt.emptyList(), AFLambdaS365S0000000_12.get$arr$(73), AFLambdaS311S0000000_14.get$arr$(479));
        this.v = new AbstractC606240NjP<ECShopRecyclerView>() { // from class: X.0NjN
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
        this.w = new AbstractC606330NjY<ECShopRecyclerView>(new ALambdaS898S0100000_14(this, 459), new ALambdaS898S0100000_14(this, 460)) { // from class: X.0NjX
        };
    }
}
