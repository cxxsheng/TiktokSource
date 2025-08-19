package com.bytedance.android.window.shop.home.tab.presenter;

import X.AbstractC292290BQy;
import X.C0NJI;
import X.C0NPE;
import X.C0NWJ;
import X.C1G3B;
import X.C2276808pH;
import X.C23639097y;
import X.C595960NIx;
import X.C597690NPo;
import X.C597710NPq;
import X.C597760NPv;
import X.C597800NPz;
import X.C600270NZm;
import X.C605410Ni4;
import X.C606080Nj9;
import X.C606180NjJ;
import X.C606260NjR;
import X.C606500Njp;
import X.C606530Njs;
import X.C606550Nju;
import X.C606560Njv;
import X.C606570Njw;
import X.C606720NkB;
import X.C606810NkK;
import X.C606820NkL;
import X.C607960NmB;
import X.C609560Nol;
import X.C609960NpP;
import X.C612650Ntk;
import X.InterfaceC606680Nk7;
import X.InterfaceC607050Nki;
import X.InterfaceC607170Nku;
import Y.AObjectS123S0300000_14;
import Y.AObjectS152S0100000_14;
import android.content.Context;
import android.graphics.Canvas;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewOutlineProvider;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleEventObserver;
import androidx.lifecycle.LifecycleOwner;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.model.PageFinder;
import com.bytedance.android.ec.core.monitor.MonitorSceneWrapper;
import com.bytedance.android.ec.core.monitor.MonitorScenes;
import com.bytedance.android.ec.core.monitor.RecyclerViewPerformanceMonitor;
import com.bytedance.android.ec.hybrid.list.ECHybridListEngine;
import com.bytedance.android.ec.hybrid.list.ability.BindViewHolderListener;
import com.bytedance.android.ec.hybrid.list.ability.HolderBindProcessorManager;
import com.bytedance.android.ec.hybrid.list.ability.ItemTypeMappingAbility;
import com.bytedance.android.ec.hybrid.list.ability.LoadMoreAbility;
import com.bytedance.android.ec.hybrid.list.ability.LoadMoreHolderCreator;
import com.bytedance.android.ec.hybrid.list.ability.LynxHolderCreator;
import com.bytedance.android.ec.hybrid.list.entity.ECHybridListItemVO;
import com.bytedance.android.ec.hybrid.list.entity.ECHybridListSectionVO;
import com.bytedance.android.ec.hybrid.list.entity.ECHybridListVO;
import com.bytedance.android.ec.hybrid.list.entity.ECItemOperationType;
import com.bytedance.android.ec.hybrid.list.holder.ECLoadMoreViewHolder;
import com.bytedance.android.ec.hybrid.list.holder.ECLynxCardHolder;
import com.bytedance.android.ec.hybrid.list.view.ECHybridRecyclerView;
import com.bytedance.android.ec.hybrid.list.view.ECPredictHeightLayout;
import com.bytedance.android.ec.vlayout.VirtualLayoutManager;
import com.bytedance.android.ec.window.base.status.WindowLazyStatusView;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.android.window.shop.WindowLaunchTask;
import com.bytedance.android.window.shop.holder.footer.FooterStatus;
import com.bytedance.android.window.shop.holder.footer.WindowHybridFooterHolder;
import com.bytedance.android.window.shop.home.WindowTabExtViewModel;
import com.bytedance.android.window.shop.home.presenter.plugin.ECWindowSoundChangedNotifierPlugin;
import com.bytedance.android.window.shop.home.tab.WindowHybridTabViewModel;
import com.bytedance.android.window.shop.home.tab.common.WindowConstDef;
import com.bytedance.android.window.shop.home.tab.presenter.ECWindowHybridTabPresenter;
import com.bytedance.android.window.shop.home.tab.tabplugin.ECCategoryCheckPopupPlugin;
import com.bytedance.android.window.shop.home.tab.tabplugin.ECWindowTabNewProductPlugin;
import com.bytedance.android.window.shop.home.viewmodel.ECWindowViewModel;
import com.bytedance.android.window.shop.lifecycle.WindowBusinessMonitor;
import com.bytedance.android.window.shop.repository.compat.WindowTabInfoProvider;
import com.bytedance.android.window.shop.repository.dto.WindowHybridTabDataListResponseDTO;
import com.bytedance.android.window.shop.repository.tab.datasource.impl.BaseShopWindowDataSource;
import com.bytedance.android.window.shop.repository.tab.entity.WindowLayoutType;
import com.bytedance.android.window.shop.widget.ToolBarView;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QFragmentPresenter;
import com.ss.android.ugc.aweme.setting.OpenOptimizeTakePhotoMaxW;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import defpackage.v2;
import io.reactivex.ObservableSource;
import io.reactivex.Observer;
import io.reactivex.subjects.ReplaySubject;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS365S0000000_12;
import kotlin.jvm.internal.ALambdaS835S0100000_4;
import kotlin.jvm.internal.ALambdaS845S0100000_14;
import kotlin.jvm.internal.ALambdaS898S0100000_14;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;
import org.json.JSONException;
import org.json.JSONObject;
import t.TimonTransmit;

/* loaded from: classes7.dex */
public final class ECWindowHybridTabPresenter extends QFragmentPresenter implements InterfaceC607170Nku, LifecycleEventObserver {
    public final Fragment a;
    public final C606080Nj9 b;
    public C606810NkK c;
    public C597800NPz d;
    public final Lazy e;
    public final Lazy f;
    public final Lazy g;
    public final Lazy h;
    public final Lazy i;
    public final Lazy j;
    public final Lazy k;
    public ToolBarView l;

    /* renamed from: m, reason: collision with root package name */
    public final List<Runnable> f7338m;
    public final Lazy n;
    public final C607960NmB o;
    public final ReplaySubject<ToolBarView> p;
    public boolean q;
    public final C0NWJ r;
    public boolean s;

    /* renamed from: t, reason: collision with root package name */
    public final Lazy f7339t;
    public final C606260NjR u;
    public final ECWindowHybridTabPresenter$holderBindProcessorManager$1 v;
    public int w;
    public final C606530Njs x;

    @Override // X.InterfaceC607170Nku
    public final void LLFII() {
    }

    public final ECHybridListEngine LLJL() {
        return (ECHybridListEngine) this.f7339t.getValue();
    }

    public final ECHybridRecyclerView LLJLILLLLZIIL() {
        return (ECHybridRecyclerView) this.k.getValue();
    }

    public final ECWindowViewModel LLJLLL() {
        return (ECWindowViewModel) this.e.getValue();
    }

    public final WindowLazyStatusView LLJZ() {
        Object value = this.i.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (WindowLazyStatusView) value;
    }

    public final WindowHybridTabViewModel LLJZIJLIL() {
        return (WindowHybridTabViewModel) this.f.getValue();
    }

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QFragmentPresenter
    public final void onUnBind() {
        super.onUnBind();
        this.o.LIZIZ();
    }

    public final WindowLayoutType LLJLIL() {
        WindowLayoutType windowLayoutType = LLJLLL().g.LIZIZ;
        if (windowLayoutType == null) {
            C606080Nj9 c606080Nj9 = this.b;
            C605410Ni4<WindowLayoutType> c605410Ni4 = WindowConstDef.LIZ;
            WindowLayoutType windowLayoutType2 = (WindowLayoutType) c606080Nj9.LIZ(WindowConstDef.LIZ);
            if (windowLayoutType2 == null) {
                return WindowLayoutType.SINGLECOLUMN;
            }
            return windowLayoutType2;
        }
        return windowLayoutType;
    }

    public final synchronized void LLLFF() {
        while (!this.f7338m.isEmpty()) {
            ((Runnable) ((ArrayList) this.f7338m).remove(0)).run();
        }
    }

    public final void LLJJL() {
        C597800NPz c597800NPz = this.d;
        if (c597800NPz != null) {
            c597800NPz.l2(FooterStatus.NO_MORE);
        }
        if (C0NJI.LJFF(LLJL().getData())) {
            LLJZ().LIZIZ(C606550Nju.LIZ);
        } else {
            LLJZ().LIZ();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0087  */
    /* JADX WARN: Removed duplicated region for block: B:21:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LLLFFI() {
        /*
            r8 = this;
            com.bytedance.android.window.shop.home.tab.WindowHybridTabViewModel r2 = r8.LLJZIJLIL()
            com.bytedance.android.window.shop.home.viewmodel.ECWindowViewModel r0 = r8.LLJLLL()
            com.bytedance.android.window.shop.home.ECWindowParam r0 = r0.i
            java.lang.String r3 = r0.getSecAuthorId()
            com.bytedance.android.window.shop.home.viewmodel.ECWindowViewModel r0 = r8.LLJLLL()
            com.bytedance.android.window.shop.home.ECWindowParam r1 = r0.i
            java.lang.String r0 = "pass_through_api"
            java.lang.Object r4 = r1.getPassThroughParam(r0)
            java.lang.String r4 = (java.lang.String) r4
            com.bytedance.android.window.shop.home.viewmodel.ECWindowViewModel r0 = r8.LLJLLL()
            X.0Nor r0 = r0.g
            X.0Ntj<com.bytedance.android.window.shop.repository.dto.WindowHybridTabDataListResponseDTO> r0 = r0.LIZLLL
            java.lang.Object r5 = r0.getValue()
            com.bytedance.android.window.shop.repository.dto.WindowHybridTabDataListResponseDTO r5 = (com.bytedance.android.window.shop.repository.dto.WindowHybridTabDataListResponseDTO) r5
            com.bytedance.android.window.shop.home.viewmodel.ECWindowViewModel r0 = r8.LLJLLL()
            com.bytedance.android.window.shop.home.ECWindowParam r6 = r0.i
            com.bytedance.android.window.shop.home.viewmodel.ECWindowViewModel r0 = r8.LLJLLL()
            org.json.JSONObject r7 = r0.L
            r2.fl1(r3, r4, r5, r6, r7)
            com.bytedance.android.window.shop.home.tab.WindowHybridTabViewModel r5 = r8.LLJZIJLIL()
            com.bytedance.android.window.shop.home.viewmodel.ECWindowViewModel r0 = r8.LLJLLL()
            com.bytedance.android.window.shop.home.ECWindowParam r2 = r0.i
            com.bytedance.android.window.shop.home.tab.common.CategoryRequestParamKey r1 = new com.bytedance.android.window.shop.home.tab.common.CategoryRequestParamKey
            com.bytedance.android.window.shop.home.tab.WindowHybridTabViewModel r0 = r8.LLJZIJLIL()
            java.lang.String r0 = r0.f
            r3 = 0
            r1.<init>(r0, r3)
            com.bytedance.android.window.shop.home.tab.tabplugin.TabNavigationParams r4 = r2.removeAnchorParam(r1)
            X.0NkB r0 = r5.y
            if (r4 != 0) goto L8b
            r0.getClass()
        L5a:
            r0 = r3
        L5b:
            r5.f7336t = r0
            if (r4 == 0) goto L72
            com.bytedance.android.window.shop.home.tab.tabplugin.WindowNavigationParam r2 = r4.getChildCategoryVO()
            if (r2 == 0) goto L72
            X.0Nl8 r1 = com.bytedance.android.window.shop.home.tab.tabplugin.WindowNavigationParam.Companion
            java.lang.String r0 = r5.u
            r1.getClass()
            java.io.Serializable r3 = X.C607310Nl8.LIZ(r2, r0)
            java.lang.String r3 = (java.lang.String) r3
        L72:
            r5.u = r3
            com.bytedance.android.window.shop.home.tab.WindowHybridTabViewModel r0 = r8.LLJZIJLIL()
            r0.al1()
            com.bytedance.android.window.shop.home.tab.WindowHybridTabViewModel r0 = r8.LLJZIJLIL()
            long r0 = r0.x
            X.0Nol r0 = X.C609960NpP.LIZ(r0)
            if (r0 == 0) goto L8a
            r0.LIZJ()
        L8a:
            return
        L8b:
            com.bytedance.android.window.shop.repository.tab.datasource.impl.WindowTabHybridDataSource r0 = r0.e
            if (r0 == 0) goto L9a
            X.0Nky r0 = r0.LIZIZ
            X.0Nlh r0 = r0.LIZIZ()
            com.bytedance.android.window.shop.repository.api.WindowTabRequestParam r0 = (com.bytedance.android.window.shop.repository.api.WindowTabRequestParam) r0
            r0.fillWithNaviParams(r4)
        L9a:
            com.bytedance.android.window.shop.home.tab.tabplugin.WindowNavigationParam r2 = r4.getForceInsertInfo()
            if (r2 == 0) goto L5a
            X.0Nl8 r1 = com.bytedance.android.window.shop.home.tab.tabplugin.WindowNavigationParam.Companion
            java.lang.String r0 = r5.f7336t
            r1.getClass()
            java.io.Serializable r0 = X.C607310Nl8.LIZ(r2, r0)
            java.lang.String r0 = (java.lang.String) r0
            goto L5b
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.window.shop.home.tab.presenter.ECWindowHybridTabPresenter.LLLFFI():void");
    }

    @Override // X.InterfaceC607170Nku
    public final void LJJIIZ(BaseShopWindowDataSource<?, ?> baseShopWindowDataSource) {
        if (((ArrayList) this.f7338m).isEmpty()) {
            LLJJL();
            return;
        }
        ((ArrayList) this.f7338m).add(new Runnable() { // from class: X.0NjV
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.LLJJL();
            }
        });
    }

    public final void LLLII(WindowLayoutType windowLayoutType) {
        ToolBarView toolBarView = this.l;
        if (toolBarView != null) {
            toolBarView.setCurrentLayoutType(windowLayoutType);
        }
        LLJLLL().g.LIZIZ = windowLayoutType;
        C606080Nj9 c606080Nj9 = this.b;
        C605410Ni4<WindowLayoutType> c605410Ni4 = WindowConstDef.LIZ;
        c606080Nj9.LIZLLL(WindowConstDef.LIZ, windowLayoutType);
    }

    public final void LLLI(FooterStatus newStatus) {
        C597800NPz c597800NPz = this.d;
        if (c597800NPz != null) {
            Intrinsics.checkNotNullParameter(newStatus, "newStatus");
            c597800NPz.m2(newStatus);
        }
        LLJLILLLLZIIL().stopScroll();
        VirtualLayoutManager layoutManager = LLJLILLLLZIIL().getLayoutManager();
        if ((layoutManager instanceof LinearLayoutManager) && layoutManager != null) {
            layoutManager.scrollToPosition(0);
        }
    }

    @Override // X.InterfaceC607170Nku
    public final void onError(String str) {
        if (C0NJI.LJFF(LLJL().getData())) {
            LLJLILLLLZIIL().setVisibility(8);
            LLJZ().LIZIZ(C606560Njv.LIZ);
        } else {
            LLJZ().LIZ();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v21, types: [X.0NWJ] */
    /* JADX WARN: Type inference failed for: r0v24, types: [X.0NjR] */
    /* JADX WARN: Type inference failed for: r0v28, types: [X.0Njs] */
    public ECWindowHybridTabPresenter(Fragment tabFragment) {
        super(tabFragment);
        Intrinsics.checkNotNullParameter(tabFragment, "tabFragment");
        this.a = tabFragment;
        this.b = new C606080Nj9();
        this.e = LazyKt__LazyJVMKt.lazy(new ALambdaS845S0100000_14(this, 719));
        this.f = LazyKt__LazyJVMKt.lazy(new ALambdaS845S0100000_14(this, 723));
        this.g = LazyKt__LazyJVMKt.lazy(new ALambdaS845S0100000_14(this, 722));
        this.h = LazyKt__LazyJVMKt.lazy(new ALambdaS845S0100000_14(this, 721));
        this.i = LazyKt__LazyJVMKt.lazy(new ALambdaS845S0100000_14(this, OpenOptimizeTakePhotoMaxW.OPTION_W));
        this.j = LazyKt__LazyJVMKt.lazy(new ALambdaS845S0100000_14(this, 718));
        this.k = LazyKt__LazyJVMKt.lazy(new ALambdaS845S0100000_14(this, 717));
        this.f7338m = new ArrayList();
        this.n = LazyKt__LazyJVMKt.lazy(new ALambdaS845S0100000_14(this, 716));
        this.o = new C607960NmB();
        ReplaySubject<ToolBarView> replaySubjectCreate = ReplaySubject.create();
        Intrinsics.checkNotNullExpressionValue(replaySubjectCreate, "create(...)");
        this.p = replaySubjectCreate;
        this.r = new Runnable() { // from class: X.0NWJ
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                Pair<String, WindowLayoutType> value;
                C605410Ni4<WindowLayoutType> c605410Ni4 = WindowConstDef.LIZ;
                if (!((Boolean) WindowConstDef.LJJ.getValue()).booleanValue() || (value = this.a.LLJLLL().q.getValue()) == null || Intrinsics.areEqual(this.a.LLJZIJLIL().f, value.getFirst())) {
                    return;
                }
                this.a.LLLIIII(value.getSecond());
            }
        };
        this.f7339t = LazyKt__LazyJVMKt.lazy(new ALambdaS845S0100000_14(this, 713));
        this.u = new BindViewHolderListener() { // from class: X.0NjR
            @Override // com.bytedance.android.ec.hybrid.list.ability.BindViewHolderListener
            public final void onBind(int i) {
                this.LIZ.LLJZIJLIL().o = RangesKt___RangesKt.coerceAtLeast(this.LIZ.LLJZIJLIL().o, i);
            }
        };
        this.v = new ECWindowHybridTabPresenter$holderBindProcessorManager$1(this);
        final ALambdaS898S0100000_14 aLambdaS898S0100000_14 = new ALambdaS898S0100000_14(this, 451);
        final ALambdaS898S0100000_14 aLambdaS898S0100000_142 = new ALambdaS898S0100000_14(this, 452);
        this.x = new AbstractC292290BQy(aLambdaS898S0100000_14, aLambdaS898S0100000_142) { // from class: X.0Njs
        };
    }

    public final void LLLIIII(WindowLayoutType windowLayoutType) {
        int iFindFirstCompletelyVisibleItemPosition;
        boolean z;
        ArrayList<ECHybridListSectionVO> sections;
        LinearLayoutManager linearLayoutManager;
        ECHybridListVO data = LLJL().getData();
        LLLII(windowLayoutType);
        ECHybridRecyclerView eCHybridRecyclerViewLLJLILLLLZIIL = LLJLILLLLZIIL();
        Intrinsics.checkNotNullParameter(eCHybridRecyclerViewLLJLILLLLZIIL, "<this>");
        RecyclerView.LayoutManager layoutManager = eCHybridRecyclerViewLLJLILLLLZIIL.getLayoutManager();
        ArrayList arrayList = null;
        if ((layoutManager instanceof LinearLayoutManager) && (linearLayoutManager = (LinearLayoutManager) layoutManager) != null) {
            iFindFirstCompletelyVisibleItemPosition = linearLayoutManager.findFirstCompletelyVisibleItemPosition();
        } else {
            iFindFirstCompletelyVisibleItemPosition = -1;
        }
        if (data != null) {
            C0NJI.LJIIJ(data, windowLayoutType, this.c);
            if (windowLayoutType == WindowLayoutType.SINGLECOLUMN) {
                z = true;
            } else {
                z = false;
            }
            C0NJI.LIZ(data, z);
            ECHybridListEngine eCHybridListEngineLLJL = LLJL();
            ECHybridListVO data2 = LLJL().getData();
            if (data2 != null && (sections = data2.getSections()) != null) {
                arrayList = new ArrayList();
                Iterator<ECHybridListSectionVO> it = sections.iterator();
                while (it.hasNext()) {
                    ECHybridListSectionVO next = it.next();
                    if (Intrinsics.areEqual(next.getSectionId(), "tool_bar")) {
                        arrayList.add(next);
                    }
                }
            }
            eCHybridListEngineLLJL.setData(C0NJI.LJI(data, arrayList), false, "default");
            LLJL().setData(data, true, "default");
            if (iFindFirstCompletelyVisibleItemPosition >= 0) {
                LLJLILLLLZIIL().scrollToPosition(iFindFirstCompletelyVisibleItemPosition);
            }
        }
    }

    public final void LLL(boolean z) {
        LLJLLL().g.LIZLLL.LIZIZ(getQContext().lifecycleOwner(), new AObjectS152S0100000_14(this, 339), true);
        WindowLazyStatusView windowLazyStatusViewLLJZ = LLJZ();
        C606570Njw c606570Njw = C606570Njw.LIZ;
        windowLazyStatusViewLLJZ.setCreators(MapsKt__MapsKt.mapOf(TuplesKt.to(C606560Njv.LIZ, new C606500Njp(new ALambdaS845S0100000_14(this, 714), null, null)), TuplesKt.to(C606550Nju.LIZ, new C606500Njp(new ALambdaS845S0100000_14(this, 715), null, null)), TuplesKt.to(c606570Njw, new C606500Njp(new ALambdaS835S0100000_4(this, 66), null, null))));
        if (z) {
            windowLazyStatusViewLLJZ.LIZIZ(c606570Njw);
        }
        Set<Integer> set = C595960NIx.LIZ;
        C595960NIx.LIZ(getFragment(), this.b, (String) LLJZIJLIL().w.getValue());
        for (Map.Entry entry : MapsKt__MapsKt.mapOf(TuplesKt.to(LoadMoreAbility.class, new LoadMoreAbility() { // from class: X.0NQ1
            @Override // com.bytedance.android.ec.hybrid.list.ability.LoadMoreAbility
            public final void loadMore() {
                this.a.LLJZIJLIL().al1();
            }
        }), TuplesKt.to(LoadMoreHolderCreator.class, new LoadMoreHolderCreator() { // from class: X.0NQ0
            /* JADX WARN: Type inference failed for: r1v0, types: [X.0NPz, com.bytedance.android.ec.hybrid.list.holder.ECLoadMoreViewHolder] */
            @Override // com.bytedance.android.ec.hybrid.list.ability.LoadMoreHolderCreator
            public final ECLoadMoreViewHolder createLoadMoreHolder(ViewGroup parent) {
                Intrinsics.checkNotNullParameter(parent, "parent");
                ?? r1 = new WindowHybridFooterHolder(parent.getContext()) { // from class: X.0NPz
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(context);
                        Intrinsics.checkNotNull(context);
                    }

                    @Override // com.bytedance.android.window.shop.holder.footer.WindowHybridFooterHolder, com.bytedance.android.ec.hybrid.list.holder.BaseViewHolder, com.bytedance.android.ec.hybrid.list.holder.IHybridListViewHolder
                    public final void onBind(Object obj, String itemId, ECHybridListVO.ECHybridListItemConfig eCHybridListItemConfig) {
                        Intrinsics.checkNotNullParameter(itemId, "itemId");
                        super.onBind(obj, itemId, eCHybridListItemConfig);
                        this.s.LLJZIJLIL().el1().onNewEvent(new AbstractC597700NPp() { // from class: X.0NPw
                        });
                    }
                };
                this.a.d = r1;
                return r1;
            }
        }), TuplesKt.to(LynxHolderCreator.class, new LynxHolderCreator() { // from class: X.0NIB
            /* JADX WARN: Type inference failed for: r4v0, types: [X.0Db9, android.view.View, android.widget.LinearLayout] */
            @Override // com.bytedance.android.ec.hybrid.list.ability.LynxHolderCreator
            public final ECLynxCardHolder createLynxHolder(Context context) {
                Intrinsics.checkNotNullParameter(context, "context");
                ?? r4 = new ECPredictHeightLayout(context) { // from class: X.0Db9
                    public float b;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(context, null, 0);
                        Intrinsics.checkNotNullParameter(context, "context");
                    }

                    @Override // android.view.ViewGroup, android.view.View
                    public final void dispatchDraw(Canvas canvas) {
                        Intrinsics.checkNotNullParameter(canvas, "canvas");
                        int i = (this.b > 0.0f ? 1 : (this.b == 0.0f ? 0 : -1));
                        super.dispatchDraw(canvas);
                    }

                    public final void setRadius(float f) {
                        C346310Db8 c346310Db8;
                        this.b = f;
                        if (f > 0.0f) {
                            ViewOutlineProvider outlineProvider = getOutlineProvider();
                            if ((outlineProvider instanceof C346310Db8) && (c346310Db8 = (C346310Db8) outlineProvider) != null) {
                                c346310Db8.LIZ = f;
                            }
                        }
                    }

                    @Override // com.bytedance.android.ec.hybrid.list.view.ECPredictHeightLayout, android.view.View
                    public final boolean onTouchEvent(MotionEvent motionEvent) {
                        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
                        if (boolValueOf != null) {
                            boolean zBooleanValue = boolValueOf.booleanValue();
                            try {
                                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                                    v2.LIZJ(zBooleanValue, motionEvent, this);
                                    return zBooleanValue;
                                }
                            } catch (Exception e) {
                                CatcherTrace.reportThrowable(e, "c.b.a.e.wi.sho1.w.ECWindowHybridRoundedLinearLayout", "com_bytedance_android_ec_window_shop_widget_ECWindowHybridRoundedLinearLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
                            }
                            return zBooleanValue;
                        }
                        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
                    }

                    @Override // android.view.View
                    public final void onSizeChanged(int i, int i2, int i3, int i4) {
                        super.onSizeChanged(i, i2, i3, i4);
                        float f = this.b;
                        int i5 = (f > 0.0f ? 1 : (f == 0.0f ? 0 : -1));
                        if (f > 0.0f) {
                            setClipToOutline(true);
                            setOutlineProvider(new C346310Db8(this.b, i, i2));
                        }
                    }
                };
                r4.setOrientation(1);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(r4, new RecyclerView.LayoutParams(-1, -2));
                C0NBV c0nbv = new C0NBV(this.a.LLJLLL(), r4, (String) this.a.LLJZIJLIL().w.getValue(), this.a.getFragment().getLifecycle());
                c0nbv.setGlobalProps(C606130NjE.LIZIZ(this.a.LLJLLL(), null, null));
                return c0nbv;
            }
        }), TuplesKt.to(ItemTypeMappingAbility.class, new ItemTypeMappingAbility() { // from class: X.0NIn
            @Override // com.bytedance.android.ec.hybrid.list.ability.IAbility
            public final void release() {
            }

            @Override // com.bytedance.android.ec.hybrid.list.ability.ItemTypeMappingAbility
            public final int getHybridOriginVoType(int i) {
                return C0NJ1.LIZIZ(i);
            }

            @Override // com.bytedance.android.ec.hybrid.list.ability.ItemTypeMappingAbility
            public final int getHybridRecyclerViewItemType(ECHybridListItemVO vo) {
                Intrinsics.checkNotNullParameter(vo, "vo");
                return C0NJ1.LIZJ(vo);
            }
        }), TuplesKt.to(HolderBindProcessorManager.class, this.v)).entrySet()) {
            Class cls = (Class) entry.getKey();
            Object value = entry.getValue();
            ECHybridListEngine eCHybridListEngineLLJL = LLJL();
            Intrinsics.checkNotNull(cls, "null cannot be cast to non-null type java.lang.Class<com.bytedance.android.ec.hybrid.list.ability.IAbility>");
            eCHybridListEngineLLJL.register(cls, value);
        }
        LLJL().getRecyclerView().addOnScrollListener(this.x);
        WindowHybridTabViewModel windowHybridTabViewModelLLJZIJLIL = LLJZIJLIL();
        C605410Ni4<Function2<C0NPE, Integer, Boolean>> dataKey = WindowHybridTabViewModel.z;
        ECWindowHybridTabPresenter$initHybridContainer$1 eCWindowHybridTabPresenter$initHybridContainer$1 = new ECWindowHybridTabPresenter$initHybridContainer$1(this);
        windowHybridTabViewModelLLJZIJLIL.getClass();
        Intrinsics.checkNotNullParameter(dataKey, "dataKey");
        windowHybridTabViewModelLLJZIJLIL.l.LIZIZ(dataKey, eCWindowHybridTabPresenter$initHybridContainer$1);
        LLJLILLLLZIIL().getAdapter().addBindListener(this.u);
        this.a.getLifecycle().addObserver(this);
        WindowHybridTabViewModel windowHybridTabViewModelLLJZIJLIL2 = LLJZIJLIL();
        windowHybridTabViewModelLLJZIJLIL2.getClass();
        windowHybridTabViewModelLLJZIJLIL2.y.d = this;
        if (z) {
            LLLFFI();
        }
        LLJZIJLIL().f7325m.a.add(new InterfaceC606680Nk7() { // from class: X.0NjO
            @Override // X.InterfaceC606680Nk7
            public final void onRefresh() {
                WindowTabExtViewModel windowTabExtViewModel = (WindowTabExtViewModel) this.LIZ.g.getValue();
                windowTabExtViewModel.a.clear();
                windowTabExtViewModel.b.clear();
                WindowHybridTabViewModel windowHybridTabViewModelLLJZIJLIL3 = this.LIZ.LLJZIJLIL();
                C605410Ni4[] c605410Ni4Arr = {C608240Nmd.LJIIL};
                windowHybridTabViewModelLLJZIJLIL3.getClass();
                windowHybridTabViewModelLLJZIJLIL3.b.LIZJ(c605410Ni4Arr[0]);
            }
        });
        LLJLLL().q.observe(getFragment(), new C2276808pH(new ALambdaS898S0100000_14(this, 447)));
    }

    public final void LLLFZ(C606180NjJ c606180NjJ) {
        boolean z;
        boolean z2;
        boolean z3;
        ArrayList<ECHybridListSectionVO> sections;
        C606810NkK c606810NkK;
        ECHybridListSectionVO next;
        ArrayList<ECHybridListItemVO> items;
        ECHybridListItemVO next2;
        ECHybridListVO eCHybridListVO = c606180NjJ.LIZJ;
        if (eCHybridListVO == null) {
            return;
        }
        C609560Nol c609560NolLIZ = C609960NpP.LIZ(LLJZIJLIL().x);
        if (c609560NolLIZ != null) {
            c609560NolLIZ.LIZLLL();
        }
        WindowLayoutType windowLayoutTypeLLJLIL = LLJLIL();
        ArrayList<ECHybridListSectionVO> sections2 = eCHybridListVO.getSections();
        Object itemData = null;
        if (sections2 != null) {
            Iterator<ECHybridListSectionVO> it = sections2.iterator();
            while (true) {
                if (it.hasNext()) {
                    next = it.next();
                    if (Intrinsics.areEqual(next.getSectionId(), "tool_bar")) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            ECHybridListSectionVO eCHybridListSectionVO = next;
            if (eCHybridListSectionVO != null && (items = eCHybridListSectionVO.getItems()) != null) {
                Iterator<ECHybridListItemVO> it2 = items.iterator();
                while (true) {
                    if (it2.hasNext()) {
                        next2 = it2.next();
                        if (Intrinsics.areEqual(next2.getItemId(), "3002")) {
                            break;
                        }
                    } else {
                        next2 = null;
                        break;
                    }
                }
                ECHybridListItemVO eCHybridListItemVO = next2;
                if (eCHybridListItemVO != null) {
                    itemData = eCHybridListItemVO.getItemData();
                }
            }
        }
        if ((itemData instanceof C606810NkK) && (c606810NkK = (C606810NkK) itemData) != null) {
            this.c = c606810NkK;
        }
        C0NJI.LJIIJ(eCHybridListVO, windowLayoutTypeLLJLIL, this.c);
        if (windowLayoutTypeLLJLIL == WindowLayoutType.SINGLECOLUMN) {
            z = true;
        } else {
            z = false;
        }
        C0NJI.LIZ(eCHybridListVO, z);
        C0NJI.LIZIZ(eCHybridListVO, windowLayoutTypeLLJLIL);
        ECHybridListVO data = LLJL().getData();
        if (data != null && C0NJI.LJFF(data)) {
            z2 = true;
        } else {
            z2 = false;
        }
        ECHybridListVO data2 = LLJL().getData();
        if (data2 != null && (sections = data2.getSections()) != null) {
            if (!sections.isEmpty()) {
                Iterator<ECHybridListSectionVO> it3 = sections.iterator();
                while (it3.hasNext()) {
                    if (!Intrinsics.areEqual(it3.next().getSectionId(), "tool_bar")) {
                        z3 = false;
                        break;
                    }
                }
            }
            z3 = true;
        } else {
            z3 = false;
            break;
        }
        ArrayList<ECHybridListSectionVO> sections3 = eCHybridListVO.getSections();
        if (sections3 != null) {
            if (!sections3.isEmpty()) {
                Iterator<ECHybridListSectionVO> it4 = sections3.iterator();
                while (it4.hasNext()) {
                    ArrayList<ECHybridListItemVO> items2 = it4.next().getItems();
                    if (items2 != null) {
                        if (!items2.isEmpty()) {
                            Iterator<ECHybridListItemVO> it5 = items2.iterator();
                            while (it5.hasNext()) {
                                if (it5.next().getOperationType() == ECItemOperationType.PATH_UPDATE) {
                                }
                            }
                        }
                    }
                }
            }
            ArrayList<ECHybridListSectionVO> sections4 = eCHybridListVO.getSections();
            if (sections4 != null) {
                Iterator<ECHybridListSectionVO> it6 = sections4.iterator();
                while (it6.hasNext()) {
                    ECHybridListEngine.updateSection$default(LLJL(), it6.next(), Boolean.FALSE, null, 4, null);
                }
                return;
            }
            return;
        }
        if (!z2 && !z3) {
            LLJL().appendData(eCHybridListVO);
        } else {
            LLJL().setData(eCHybridListVO, true, "default");
        }
        TimonTransmit.android_view_View_post(LLJL().getRecyclerView(), new Runnable() { // from class: X.0NjH
            public CallbackRunnable _d_p;

            /* JADX WARN: Removed duplicated region for block: B:49:0x015a  */
            @Override // java.lang.Runnable
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void run() {
                /*
                    Method dump skipped, instructions count: 405
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.RunnableC606160NjH.run():void");
            }
        });
        LLJLILLLLZIIL().setVisibility(0);
        C1G3B<?> c1g3bFl1 = LLJLLL().fl1();
        if (c1g3bFl1 != null) {
            c1g3bFl1.LIZJ(WindowLaunchTask.LJI);
        }
        LLJZ().LIZ();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QFragmentPresenter
    public final void onBind(QModel qModel) throws JSONException {
        if (this.q) {
            LLLFFI();
            return;
        }
        this.q = true;
        LLJZIJLIL().initEventContext(LLJLLL().getBaseParams());
        LLJZIJLIL().fl1(LLJLLL().i.getSecAuthorId(), (String) LLJLLL().i.getPassThroughParam("pass_through_api"), LLJLLL().g.LIZLLL.getValue(), LLJLLL().i, LLJLLL().L);
        LLJZIJLIL().appendEventParams(MapsKt__MapsKt.mapOf(TuplesKt.to("tab_id", LLJZIJLIL().f), TuplesKt.to("classification_tab", LLJZIJLIL().e), TuplesKt.to("classification_tab_id", LLJZIJLIL().f), TuplesKt.to("classification_sub_tab_id", LLJZIJLIL().g)));
        C597690NPo c597690NPoEl1 = LLJZIJLIL().el1();
        ECWindowViewModel windowViewModel = LLJLLL();
        c597690NPoEl1.getClass();
        Intrinsics.checkNotNullParameter(windowViewModel, "windowViewModel");
        c597690NPoEl1.LIZJ = MapsKt__MapsKt.plus(windowViewModel.gl1(100), MapsKt__MapsKt.mapOf(TuplesKt.to("current_category_id", c597690NPoEl1.LIZ.f), TuplesKt.to("current_category_name", c597690NPoEl1.LIZ.e), TuplesKt.to("request_size", 20), TuplesKt.to("request_start_items", Integer.valueOf(WindowConstDef.LJJI))));
        if (qModel == null) {
            LLL(true);
        } else {
            LLL(false);
        }
        LLJLLL().G.observe(this.a, new AObjectS152S0100000_14(this, 335));
        ECHybridRecyclerView eCHybridRecyclerViewLLJLILLLLZIIL = LLJLILLLLZIIL();
        MonitorScenes monitorScenes = MonitorScenes.EC_HYBRID_WINDOW_FPS;
        JSONObject jSONObject = new JSONObject();
        if (LLJLLL().i.getUseLynxCard()) {
            jSONObject.put("flag_use_lynx_card", ProfileManager.VERSION);
        } else {
            jSONObject.put("flag_use_lynx_card", "0");
        }
        eCHybridRecyclerViewLLJLILLLLZIIL.addOnScrollListener(new RecyclerViewPerformanceMonitor(new MonitorSceneWrapper(monitorScenes, null, jSONObject)));
        C607960NmB c607960NmB = this.o;
        ReplaySubject<ToolBarView> replaySubject = this.p;
        final C612650Ntk<Boolean> source = LLJLLL().c;
        final AFLambdaS365S0000000_12 transformer = AFLambdaS365S0000000_12.get$arr$(71);
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(transformer, "transformer");
        c607960NmB.LIZ(this.n.getValue(), new C600270NZm(LLJLILLLLZIIL(), LLJLLL().i.getSecAuthorId(), LLJZIJLIL()), new ECWindowSoundChangedNotifierPlugin(LLJLLL(), LLJL(), null), new ECCategoryCheckPopupPlugin(replaySubject, new ObservableSource() { // from class: X.0Ntr
            @Override // io.reactivex.ObservableSource
            public final void subscribe(final Observer<? super T> observer) {
                Intrinsics.checkNotNullParameter(observer, "observer");
                Object value = source.getValue();
                if (value != null) {
                    T tInvoke = transformer.invoke(value);
                    Intrinsics.checkNotNull(tInvoke);
                    observer.onNext(tInvoke);
                    observer.onComplete();
                    return;
                }
                View view = this.getView();
                final C612650Ntk<Object> c612650Ntk = source;
                final ECWindowHybridTabPresenter eCWindowHybridTabPresenter = this;
                final Function1<Object, T> function1 = transformer;
                TimonTransmit.android_view_View_post(view, new Runnable() { // from class: X.0Ntu
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        c612650Ntk.LIZIZ(eCWindowHybridTabPresenter.getFragment(), new AObjectS123S0300000_14(observer, function1, c612650Ntk, 2), true);
                    }
                });
            }
        }), new ECWindowTabNewProductPlugin(LLJLLL(), C606820NkL.LIZJ, new ALambdaS898S0100000_14(this, 448)));
    }

    @Override // X.InterfaceC607300Nl7
    public final void LLJILLL(WindowTabInfoProvider dto, InterfaceC607050Nki reqParam) {
        C609560Nol c609560NolLIZ;
        Intrinsics.checkNotNullParameter(dto, "dto");
        Intrinsics.checkNotNullParameter(reqParam, "reqParam");
        if ((dto instanceof WindowHybridTabDataListResponseDTO) && (c609560NolLIZ = C609960NpP.LIZ(LLJZIJLIL().x)) != null) {
            c609560NolLIZ.LJI(dto);
        }
        LLJZIJLIL().g = dto.getTargetSelectSubCategoryId();
        WindowLayoutType windowLayoutType = LLJLLL().g.LIZIZ;
        if (windowLayoutType == null) {
            windowLayoutType = dto.getWindowLayoutType();
        }
        LLLII(windowLayoutType);
        WindowBusinessMonitor.LIZIZ(LLJLLL(), dto, reqParam);
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x00d0  */
    @Override // X.InterfaceC607170Nku
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LLIILZL(X.C606180NjJ r10, com.bytedance.android.window.shop.repository.tab.datasource.ShopWindowVODataType r11) {
        /*
            Method dump skipped, instructions count: 269
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.window.shop.home.tab.presenter.ECWindowHybridTabPresenter.LLIILZL(X.0NjJ, com.bytedance.android.window.shop.repository.tab.datasource.ShopWindowVODataType):void");
    }

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner source, Lifecycle.Event event) {
        ToolBarView toolBarView;
        WindowLayoutType currentLayoutType;
        int iFindFirstCompletelyVisibleItemPosition;
        LinearLayoutManager linearLayoutManager;
        ToolBarView toolBarView2;
        WindowLayoutType currentLayoutType2;
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(event, "event");
        int i = C23639097y.LIZ[event.ordinal()];
        boolean z = true;
        if (i != 1) {
            if (i != 2) {
                if (i == 3) {
                    WindowHybridTabViewModel windowHybridTabViewModelLLJZIJLIL = LLJZIJLIL();
                    PageFinder pageFinderVia = PageFinder.via(getView());
                    Intrinsics.checkNotNullExpressionValue(pageFinderVia, "via(...)");
                    windowHybridTabViewModelLLJZIJLIL.doAnyEventActionWithBtm("a1.b7635.c68164.d0", pageFinderVia, "stay_store_page_tab", MapsKt__MapsKt.mapOf(TuplesKt.to("duration", String.valueOf(System.currentTimeMillis() - LLJZIJLIL().p)), TuplesKt.to("store_source_page", LLJLLL().i.getStoreSourcePage()), TuplesKt.to("store_source_method", LLJLLL().i.getStoreSourceMethod()), TuplesKt.to("store_group_type", LLJLLL().i.getStoreGroupType()), TuplesKt.to("scroll_offset", Integer.valueOf(this.w)), TuplesKt.to("window_bhv_session_id", LLJLLL().i.getWindowSessionId()), TuplesKt.to("category_id", LLJZIJLIL().f), TuplesKt.to("category_name", LLJZIJLIL().e), TuplesKt.to("item_count", Integer.valueOf(LLJZIJLIL().o))), new Pair[0]);
                    ToolBarView toolBarView3 = this.l;
                    if (toolBarView3 != null && (currentLayoutType2 = toolBarView3.getCurrentLayoutType()) != null) {
                        LLLII(currentLayoutType2);
                        return;
                    }
                    return;
                }
                return;
            }
            LLJZIJLIL().p = System.currentTimeMillis();
            WindowLayoutType currentLayoutType3 = LLJLLL().g.LIZIZ;
            if ((currentLayoutType3 != null || ((toolBarView2 = this.l) != null && (currentLayoutType3 = toolBarView2.getCurrentLayoutType()) != null)) && (toolBarView = this.l) != null && (currentLayoutType = toolBarView.getCurrentLayoutType()) != null) {
                LLLII(currentLayoutType3);
                if (currentLayoutType != currentLayoutType3) {
                    LLLIIII(currentLayoutType3);
                }
                ToolBarView toolBarView4 = this.l;
                if (toolBarView4 != null) {
                    toolBarView4.I1(currentLayoutType3);
                }
                ECHybridListVO data = LLJL().getData();
                if (data != null) {
                    C0NJI.LIZIZ(data, currentLayoutType3);
                }
            }
            LLLFF();
            C606530Njs c606530Njs = this.x;
            ECHybridRecyclerView eCHybridRecyclerViewLLJLILLLLZIIL = LLJLILLLLZIIL();
            Intrinsics.checkNotNullParameter(eCHybridRecyclerViewLLJLILLLLZIIL, "<this>");
            RecyclerView.LayoutManager layoutManager = eCHybridRecyclerViewLLJLILLLLZIIL.getLayoutManager();
            if ((layoutManager instanceof LinearLayoutManager) && (linearLayoutManager = (LinearLayoutManager) layoutManager) != null) {
                iFindFirstCompletelyVisibleItemPosition = linearLayoutManager.findFirstCompletelyVisibleItemPosition();
            } else {
                iFindFirstCompletelyVisibleItemPosition = -1;
            }
            int i2 = c606530Njs.c;
            if (i2 <= 0) {
                return;
            }
            if (iFindFirstCompletelyVisibleItemPosition < i2) {
                z = false;
            }
            c606530Njs.b.invoke(Boolean.valueOf(z));
            return;
        }
        ECWindowHybridTabPresenter$holderBindProcessorManager$1 eCWindowHybridTabPresenter$holderBindProcessorManager$1 = this.v;
        eCWindowHybridTabPresenter$holderBindProcessorManager$1.b.removeProcessor(eCWindowHybridTabPresenter$holderBindProcessorManager$1.a.LJFF);
        eCWindowHybridTabPresenter$holderBindProcessorManager$1.c.removeProcessor(eCWindowHybridTabPresenter$holderBindProcessorManager$1.a.LJ);
        C606720NkB c606720NkB = LLJZIJLIL().y;
        c606720NkB.d = null;
        c606720NkB.LIZ();
    }

    @Override // X.InterfaceC607300Nl7
    public final void LLIL(int i, long j, Long l) {
        LLJZIJLIL().el1().onNewEvent(new C597760NPv(i, j));
    }

    @Override // X.InterfaceC607300Nl7
    public final void LJLZ(int i, long j, Long l, String str) {
        if (str == null) {
            return;
        }
        LLJZIJLIL().el1().onNewEvent(new C597710NPq(i, j, l, str));
    }
}
