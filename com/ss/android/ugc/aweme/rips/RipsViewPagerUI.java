package com.ss.android.ugc.aweme.rips;

import X.C2269061Dkr;
import X.C2276491Dwq;
import X.C2276781DxJ;
import X.C2276801DxL;
import X.C2276811DxM;
import X.InterfaceC1728110uxi;
import X.InterfaceC2277001Dxf;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleEventObserver;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager2.widget.ViewPager2;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.rips.IllegalPageInfoException;
import com.ss.android.ugc.aweme.rips.IllegalPageInfoStateException;
import com.ss.android.ugc.aweme.rips.RipsUI;
import com.ss.android.ugc.aweme.rips.RipsViewPagerLogic;
import com.ss.android.ugc.aweme.rips.State;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes46.dex */
public abstract class RipsViewPagerUI<logic extends RipsViewPagerLogic<state>, state extends State> extends NestedRipsUI<logic, state> implements RipsViewPagerApi {
    public final RipsViewPagerUI<logic, state>.a mixPageListenerHelper;
    public final Map<RipsUI<?, ?>, C2276801DxL> pageInfoMap;
    public final List<RipsUI<?, ?>> pageList;
    public final MutableLiveData<Object> pageUpdateLiveData;
    public ViewPager2 viewPager;

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public final int layoutResource() {
        return -1;
    }

    @Override // com.ss.android.ugc.aweme.rips.NestedRipsUI, com.ss.android.ugc.aweme.rips.RipsUI, androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsViewPagerApi
    public List<RipsUI<?, ?>> getPageList() {
        return this.pageList;
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsViewPagerApi
    public final MutableLiveData<Object> getPageUpdateLiveData() {
        return this.pageUpdateLiveData;
    }

    public final ViewPager2 getViewPager() {
        ViewPager2 viewPager2 = this.viewPager;
        if (viewPager2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewPager");
        }
        return viewPager2;
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public void onPause() {
        super.onPause();
        moveToState(findPrimaryUI(), Lifecycle.State.STARTED);
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public void onResume() {
        super.onResume();
        moveToState(findPrimaryUI(), Lifecycle.State.RESUMED);
    }

    public final C2276801DxL findPrimaryUI() {
        Object next;
        Iterator<T> it = this.pageInfoMap.values().iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                if (((C2276801DxL) next).LIZLLL) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        return (C2276801DxL) next;
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public void onStop() {
        super.onStop();
        Iterator<T> it = this.pageInfoMap.values().iterator();
        while (it.hasNext()) {
            moveToState((C2276801DxL) it.next(), Lifecycle.State.CREATED);
        }
    }

    private final void setupViewPager() {
        View myView = getMyView();
        if (myView != null) {
            this.viewPager = (ViewPager2) myView;
            C2276811DxM c2276811DxM = new C2276811DxM(this);
            c2276811DxM.registerAdapterDataObserver(new RecyclerView.AdapterDataObserver() { // from class: X.1DxP
                @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
                public final void onChanged() {
                    this.LIZ.getPageUpdateLiveData().setValue(new Object());
                }

                @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
                public final void onItemRangeChanged(int i, int i2) {
                    this.LIZ.getPageUpdateLiveData().setValue(new Object());
                }

                @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
                public final void onItemRangeInserted(int i, int i2) {
                    this.LIZ.getPageUpdateLiveData().setValue(new Object());
                }

                @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
                public final void onItemRangeRemoved(int i, int i2) {
                    this.LIZ.getPageUpdateLiveData().setValue(new Object());
                }

                @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
                public final void onItemRangeMoved(int i, int i2, int i3) {
                    this.LIZ.getPageUpdateLiveData().setValue(new Object());
                }

                @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
                public final void onItemRangeChanged(int i, int i2, Object obj) {
                    this.LIZ.getPageUpdateLiveData().setValue(new Object());
                }
            });
            ViewPager2 viewPager2 = this.viewPager;
            if (viewPager2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewPager");
            }
            viewPager2.setAdapter(c2276811DxM);
            RipsViewPagerUI<logic, state>.a aVar = this.mixPageListenerHelper;
            RipsViewPagerUI.this.getViewPager().registerOnPageChangeCallback(aVar.LIZIZ);
            RipsViewPagerUI.this.getLifecycleOwner().getLifecycle().addObserver(aVar.LIZJ);
            return;
        }
        throw new NullPointerException("null cannot be cast to non-null type androidx.viewpager2.widget.ViewPager2");
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public void onDestroy() {
        super.onDestroy();
        Iterator<T> it = this.pageInfoMap.values().iterator();
        while (it.hasNext()) {
            moveToState((C2276801DxL) it.next(), Lifecycle.State.DESTROYED);
        }
        RipsViewPagerUI<logic, state>.a aVar = this.mixPageListenerHelper;
        RipsViewPagerUI.this.getViewPager().unregisterOnPageChangeCallback(aVar.LIZIZ);
        RipsViewPagerUI.this.getLifecycleOwner().getLifecycle().removeObserver(aVar.LIZJ);
        ((ArrayList) aVar.LIZ).clear();
    }

    public final class a {
        public final List<ViewPager2.OnPageChangeCallback> LIZ = new ArrayList();
        public final C2269061Dkr LIZIZ = new ViewPager2.OnPageChangeCallback() { // from class: X.1Dkr
            @Override // androidx.viewpager2.widget.ViewPager2.OnPageChangeCallback
            public final void onPageScrollStateChanged(int i) {
                this.a.LIZ();
                Iterator<ViewPager2.OnPageChangeCallback> it = this.a.LIZ.iterator();
                while (it.hasNext()) {
                    it.next().onPageScrollStateChanged(i);
                }
            }

            @Override // androidx.viewpager2.widget.ViewPager2.OnPageChangeCallback
            public final void onPageSelected(int i) {
                this.a.LIZ();
                Iterator<ViewPager2.OnPageChangeCallback> it = this.a.LIZ.iterator();
                while (it.hasNext()) {
                    it.next().onPageSelected(i);
                }
            }
        };
        public final C2276491Dwq LIZJ = new LifecycleEventObserver() { // from class: X.1Dwq
            @Override // androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                Intrinsics.checkNotNullParameter(lifecycleOwner, "<anonymous parameter 0>");
                Intrinsics.checkNotNullParameter(event, "<anonymous parameter 1>");
                this.a.LIZ();
            }
        };

        public final void LIZ() {
            RecyclerView.Adapter adapter;
            int currentItem;
            if (RipsViewPagerUI.this.getViewPager().getScrollState() != 0 || (adapter = RipsViewPagerUI.this.getViewPager().getAdapter()) == null || RipsViewPagerUI.this.pageInfoMap.isEmpty() || adapter.getItemCount() == 0 || (currentItem = RipsViewPagerUI.this.getViewPager().getCurrentItem()) >= adapter.getItemCount()) {
                return;
            }
            RipsViewPagerUI ripsViewPagerUI = RipsViewPagerUI.this;
            C2276801DxL c2276801DxL = ripsViewPagerUI.pageInfoMap.get(ripsViewPagerUI.getChildren().get(currentItem));
            if (c2276801DxL != null) {
                if (c2276801DxL.LIZLLL) {
                    return;
                }
                C2276801DxL c2276801DxLFindPrimaryUI = RipsViewPagerUI.this.findPrimaryUI();
                if (c2276801DxLFindPrimaryUI != null) {
                    c2276801DxLFindPrimaryUI.LIZLLL = false;
                    RipsViewPagerUI.this.moveToState(c2276801DxLFindPrimaryUI, Lifecycle.State.CREATED);
                }
                c2276801DxL.LIZLLL = true;
                RipsViewPagerUI.this.moveToState(c2276801DxL, Lifecycle.State.RESUMED);
                return;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("check primary 异常，没有找到");
            sb.append(currentItem);
            throw new IllegalPageInfoException(StringBuilderCache.release(sb));
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [X.1Dkr] */
        /* JADX WARN: Type inference failed for: r0v2, types: [X.1Dwq] */
        public a() {
        }
    }

    public final void setViewPager(ViewPager2 viewPager2) {
        Intrinsics.checkNotNullParameter(viewPager2, "<set-?>");
        this.viewPager = viewPager2;
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public final View onCreateView(ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        return new ViewPager2(parent.getContext());
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public void onViewCreated(View myView) {
        Intrinsics.checkNotNullParameter(myView, "myView");
        super.onViewCreated(myView);
        setupViewPager();
    }

    @Override // com.ss.android.ugc.aweme.rips.NestedRipsUI
    public final LifecycleOwner provideLifeCycleOwner$rips_release(RipsUI<?, ?> ui) {
        C2276781DxJ c2276781DxJ;
        Intrinsics.checkNotNullParameter(ui, "ui");
        C2276801DxL c2276801DxL = this.pageInfoMap.get(ui);
        if (c2276801DxL != null && (c2276781DxJ = c2276801DxL.LJFF) != null) {
            return c2276781DxJ;
        }
        throw new IllegalPageInfoException(ui.getClass());
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsViewPagerApi
    public void registerOnPageChangeCallback(ViewPager2.OnPageChangeCallback callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        RipsViewPagerUI<logic, state>.a aVar = this.mixPageListenerHelper;
        aVar.getClass();
        if (!((ArrayList) aVar.LIZ).contains(callback)) {
            ((ArrayList) aVar.LIZ).add(callback);
        }
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsViewPagerApi
    public void unregisterOnPageChangeCallback(ViewPager2.OnPageChangeCallback callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        RipsViewPagerUI<logic, state>.a aVar = this.mixPageListenerHelper;
        aVar.getClass();
        ((ArrayList) aVar.LIZ).remove(callback);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void ensurePageInflate(C2276801DxL c2276801DxL) {
        RipsUI<?, ?> ripsUI = c2276801DxL.LJ;
        if (c2276801DxL.LIZ) {
            return;
        }
        if (ripsUI.getDisplayTiming() == DisplayTiming.Lazy) {
            getRipsContext().LIZLLL(c2276801DxL.LJ.getClass());
        }
        if (c2276801DxL.LIZ) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(ripsUI.getClass());
        sb.append(" not ready delay check it");
        String strRelease = StringBuilderCache.release(sb);
        strRelease.toString();
        throw new IllegalStateException(strRelease);
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsViewPagerApi
    public void updatePageList(List<? extends RipsUI<?, ?>> list) {
        Intrinsics.checkNotNullParameter(list, "list");
        for (Object obj : list) {
            if (this.pageInfoMap.get(obj) == null) {
                throw new RipsPageUnBindException(obj);
            }
        }
        this.pageList.clear();
        this.pageList.addAll(list);
        ViewPager2 viewPager2 = this.viewPager;
        if (viewPager2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewPager");
        }
        RecyclerView.Adapter adapter = viewPager2.getAdapter();
        if (adapter != null) {
            adapter.notifyDataSetChanged();
        }
    }

    public final void moveToState(C2276801DxL c2276801DxL, Lifecycle.State state) {
        if (c2276801DxL != null) {
            c2276801DxL.LJFF.a.setCurrentState(state);
        }
    }

    private final void linkToParent(RipsUI<?, ?> ripsUI, boolean z) {
        super.linkToParent(ripsUI);
        if (z) {
            this.pageList.add(ripsUI);
        }
        this.pageInfoMap.put(ripsUI, new C2276801DxL(ripsUI, new C2276781DxJ()));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RipsViewPagerUI(InterfaceC1728110uxi ripsContext, DisplayTiming displayTiming) {
        super(ripsContext, false, false, TaskPriority.Low, TaskPriority.Low, displayTiming);
        Intrinsics.checkNotNullParameter(ripsContext, "ripsContext");
        Intrinsics.checkNotNullParameter(displayTiming, "displayTiming");
        this.pageList = new ArrayList();
        this.pageInfoMap = new LinkedHashMap();
        this.mixPageListenerHelper = new a();
        this.pageUpdateLiveData = new MutableLiveData<>();
    }

    public final /* synthetic */ <S extends State, L extends BasicRipsLogic<S>, T extends RipsUI<L, S>> void bind(T ui, boolean z) {
        Intrinsics.checkNotNullParameter(ui, "ui");
        Intrinsics.reifiedOperationMarker(4, "T");
        Intrinsics.reifiedOperationMarker(4, "L");
        Intrinsics.reifiedOperationMarker(4, "S");
        bindInternal(ui, RipsUI.class, BasicRipsLogic.class, State.class, z);
    }

    public final <S extends State, L extends BasicRipsLogic<S>, T extends RipsUI<L, S>> void bindInternal(T ui, Class<T> uiClazz, Class<L> logicClazz, Class<S> stateClazz, boolean z) {
        Intrinsics.checkNotNullParameter(ui, "ui");
        Intrinsics.checkNotNullParameter(uiClazz, "uiClazz");
        Intrinsics.checkNotNullParameter(logicClazz, "logicClazz");
        Intrinsics.checkNotNullParameter(stateClazz, "stateClazz");
        linkToParent(ui, z);
        getRipsContext().LJFF(new InterfaceC2277001Dxf() { // from class: X.1DxK
            @Override // X.InterfaceC2277001Dxf
            public final void LIZIZ(RipsUI<?, ?> ripsUI) {
                Intrinsics.checkNotNullParameter(ripsUI, "ripsUI");
            }

            @Override // X.InterfaceC2277001Dxf
            public final void LIZ(View target, RipsUI<?, ?> ripsUI) {
                Intrinsics.checkNotNullParameter(target, "target");
                Intrinsics.checkNotNullParameter(ripsUI, "ripsUI");
                C2276801DxL c2276801DxL = this.LIZ.pageInfoMap.get(ripsUI);
                RipsUI<?, ?> ripsUI2 = null;
                if (c2276801DxL != null) {
                    ripsUI2 = c2276801DxL.LJ;
                }
                if (!(!Intrinsics.areEqual(ripsUI2, ripsUI))) {
                    if (!c2276801DxL.LIZIZ && c2276801DxL.LIZJ == null) {
                        c2276801DxL.LIZ = true;
                        ripsUI.setMyView(target);
                        ripsUI.setRootView(this.LIZ.getRootView());
                        return;
                    }
                    throw new IllegalPageInfoStateException(ripsUI.getClass(), "");
                }
                throw new IllegalPageInfoException(ripsUI.getClass());
            }
        }, ui, uiClazz, logicClazz, stateClazz);
    }
}
