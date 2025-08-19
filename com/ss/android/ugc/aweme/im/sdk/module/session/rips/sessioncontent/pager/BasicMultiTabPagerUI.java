package com.ss.android.ugc.aweme.im.sdk.module.session.rips.sessioncontent.pager;

import X.C1708080uRP;
import X.C1862450ySO;
import X.C1863970yUq;
import X.C776380UQv;
import X.InterfaceC1728110uxi;
import X.InterfaceC1864000yUt;
import android.view.View;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager2.widget.ViewPager2;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.sdk.module.session.event.SessionPageEventUtils;
import com.ss.android.ugc.aweme.im.sdk.module.session.rips.sessioncontent.pager.BasicMultiTabPagerUI;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.rips.DisplayTiming;
import com.ss.android.ugc.aweme.rips.RipsUI;
import com.ss.android.ugc.aweme.rips.RipsViewPagerUI;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallResult;
import com.ss.aweme.paas.CallScope;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public abstract class BasicMultiTabPagerUI extends RipsViewPagerUI<MultiTabPagerLogic, C1708080uRP> implements MultiTabPagerApi {
    public boolean manualDraggingViewPager;
    public List<C1863970yUq> pages;
    public Set<InterfaceC1864000yUt> tabChangeObserverSet;
    public final Map<RipsUI<?, ?>, C776380UQv> tabTagInfo;

    public abstract List<C1863970yUq> attachTabPages();

    @Override // com.ss.android.ugc.aweme.rips.RipsViewPagerUI, com.ss.android.ugc.aweme.rips.NestedRipsUI, com.ss.android.ugc.aweme.rips.RipsUI, androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    public final List<C1863970yUq> getPages() {
        return this.pages;
    }

    public final Set<InterfaceC1864000yUt> getTabChangeObserverSet() {
        return this.tabChangeObserverSet;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.module.session.rips.sessioncontent.pager.MultiTabPagerApi
    public int getCurrentTag() {
        return getCurrentPageSource().LIZ;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.module.session.rips.sessioncontent.pager.MultiTabPagerApi
    public C776380UQv getCurrentPageSource() {
        C776380UQv c776380UQv = this.tabTagInfo.get(getCurrentUI());
        Intrinsics.checkNotNull(c776380UQv);
        return c776380UQv;
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public C1708080uRP initialState() {
        return new C1708080uRP();
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public void onCreate() {
        super.onCreate();
        setPages(attachTabPages());
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.module.session.rips.sessioncontent.pager.MultiTabPagerApi
    public ViewPager2 optViewPager() {
        if (getViewInstalled()) {
            return getViewPager();
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.module.session.rips.sessioncontent.pager.MultiTabPagerApi
    public void changeViewPagerToChatPage() {
        RecyclerView.Adapter adapter = getViewPager().getAdapter();
        if (adapter != null && adapter.getItemCount() > 1) {
            getViewPager().setCurrentItem(1);
        }
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.module.session.rips.sessioncontent.pager.MultiTabPagerApi
    public RipsUI<?, ?> getCurrentUI() {
        return getPageList().get(getViewPager().getCurrentItem());
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.module.session.rips.sessioncontent.pager.MultiTabPagerApi, X.InterfaceC778660UZp
    public List<C776380UQv> getAllPagesSource() {
        List<RipsUI<?, ?>> pageList = getPageList();
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = pageList.iterator();
        while (it.hasNext()) {
            C776380UQv c776380UQv = this.tabTagInfo.get(it.next());
            if (c776380UQv != null) {
                arrayList.add(c776380UQv);
            }
        }
        return arrayList;
    }

    public final void setTabChangeObserverSet(Set<InterfaceC1864000yUt> set) {
        Intrinsics.checkNotNullParameter(set, "<set-?>");
        this.tabChangeObserverSet = set;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.module.session.rips.sessioncontent.pager.MultiTabPagerApi
    public void setUserInputEnabled(boolean z) {
        getViewPager().setUserInputEnabled(z);
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.module.session.rips.sessioncontent.pager.MultiTabPagerApi
    public boolean hasTag(int i) {
        if (getFragmentPosByTag(i) >= 0) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.module.session.rips.sessioncontent.pager.MultiTabPagerApi
    public void removeTabChangedObserver(InterfaceC1864000yUt observer) {
        Intrinsics.checkNotNullParameter(observer, "observer");
        this.tabChangeObserverSet.remove(observer);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BasicMultiTabPagerUI(InterfaceC1728110uxi ripsContext) {
        super(ripsContext, DisplayTiming.WithFirstFrame);
        Intrinsics.checkNotNullParameter(ripsContext, "ripsContext");
        this.tabTagInfo = new LinkedHashMap();
        this.tabChangeObserverSet = new LinkedHashSet();
    }

    private final void applyStickyNotify(InterfaceC1864000yUt interfaceC1864000yUt) {
        getPageList().indexOf(getCurrentUI());
        interfaceC1864000yUt.LIZIZ(getCurrentTag());
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.module.session.rips.sessioncontent.pager.MultiTabPagerApi
    public void addTabChangedObserver(InterfaceC1864000yUt observer) {
        Intrinsics.checkNotNullParameter(observer, "observer");
        this.tabChangeObserverSet.add(observer);
        if (getViewInstalled()) {
            applyStickyNotify(observer);
        }
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.module.session.rips.sessioncontent.pager.MultiTabPagerApi
    public int getFragmentPosByTag(int i) {
        Iterator<C776380UQv> it = getAllPagesSource().iterator();
        int i2 = 0;
        while (it.hasNext()) {
            if (it.next().LIZ != i) {
                i2++;
            } else {
                return i2;
            }
        }
        return -1;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.module.session.rips.sessioncontent.pager.MultiTabPagerApi, X.InterfaceC778660UZp
    public int getTag(int i) {
        C776380UQv c776380UQv = (C776380UQv) CollectionsKt___CollectionsKt.getOrNull(getAllPagesSource(), i);
        if (c776380UQv != null) {
            return c776380UQv.LIZ;
        }
        return -1;
    }

    /* JADX WARN: Type inference failed for: r0v5, types: [T, kotlin.Unit] */
    @Override // com.ss.android.ugc.aweme.rips.RipsViewPagerUI, com.ss.android.ugc.aweme.rips.RipsUI
    public void onViewCreated(View myView) {
        Intrinsics.checkNotNullParameter(myView, "myView");
        super.onViewCreated(myView);
        getViewPager().setOffscreenPageLimit(1);
        registerOnPageChangeCallback(new ViewPager2.OnPageChangeCallback() { // from class: X.0yUr
            @Override // androidx.viewpager2.widget.ViewPager2.OnPageChangeCallback
            public final void onPageScrollStateChanged(int i) {
                if (i != 0) {
                    if (i == 1) {
                        this.a.manualDraggingViewPager = true;
                        return;
                    }
                    return;
                }
                this.a.manualDraggingViewPager = false;
            }

            @Override // androidx.viewpager2.widget.ViewPager2.OnPageChangeCallback
            public final void onPageSelected(int i) {
                if (this.a.manualDraggingViewPager) {
                    C1862450ySO.LIZIZ(i, "tab_change", "slide");
                }
                Set<InterfaceC1864000yUt> tabChangeObserverSet = this.a.getTabChangeObserverSet();
                BasicMultiTabPagerUI basicMultiTabPagerUI = this.a;
                Iterator<T> it = tabChangeObserverSet.iterator();
                while (it.hasNext()) {
                    ((InterfaceC1864000yUt) it.next()).LIZIZ(basicMultiTabPagerUI.getTag(i));
                }
                SessionPageEventUtils.LIZ.clear();
                C1844970y0C.n.clear();
            }
        });
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            CallResult callResult = callScope.getCallResult();
            C1862450ySO.LIZIZ(0, "default_landing", "");
            callResult.value = Unit.INSTANCE;
        }
        callScope.getCallResult();
    }

    public final void setPages(List<C1863970yUq> list) {
        this.pages = list;
        if (list != null) {
            for (C1863970yUq c1863970yUq : list) {
                this.tabTagInfo.put(c1863970yUq.LIZ, new C776380UQv(c1863970yUq.LIZIZ));
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.module.session.rips.sessioncontent.pager.MultiTabPagerApi
    public void setCurrentUI(RipsUI<?, ?> ripsUI, boolean z) {
        Intrinsics.checkNotNullParameter(ripsUI, "ripsUI");
        List<RipsUI<?, ?>> pageList = getPageList();
        int iIndexOf = pageList.indexOf(ripsUI);
        if (iIndexOf >= 0 && iIndexOf < pageList.size()) {
            getViewPager().setCurrentItem(iIndexOf, z);
        }
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.module.session.rips.sessioncontent.pager.MultiTabPagerApi
    public void activePage(RipsUI<?, ?> ripsUI, int i) {
        Intrinsics.checkNotNullParameter(ripsUI, "ripsUI");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("active page ");
        sb.append(ripsUI);
        sb.append(" tag: ");
        sb.append(i);
        IMLog.LJII(StringBuilderCache.release(sb));
        List<RipsUI<?, ?>> pageList = getPageList();
        if (pageList.contains(ripsUI)) {
            return;
        }
        List<RipsUI<?, ?>> children = getChildren();
        ArrayList arrayList = new ArrayList();
        for (Object obj : children) {
            if (pageList.contains(obj) || Intrinsics.areEqual(obj, ripsUI)) {
                arrayList.add(obj);
            }
        }
        updatePageList(arrayList);
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.module.session.rips.sessioncontent.pager.MultiTabPagerApi
    public void inactivePage(RipsUI<?, ?> ripsUI, int i) {
        Intrinsics.checkNotNullParameter(ripsUI, "ripsUI");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("inactive page ");
        sb.append(ripsUI);
        sb.append(" tag: ");
        sb.append(i);
        IMLog.LJII(StringBuilderCache.release(sb));
        List<RipsUI<?, ?>> pageList = getPageList();
        if (!pageList.contains(ripsUI)) {
            return;
        }
        List<RipsUI<?, ?>> children = getChildren();
        ArrayList arrayList = new ArrayList();
        for (Object obj : children) {
            if (pageList.contains(obj) && !Intrinsics.areEqual(obj, ripsUI)) {
                arrayList.add(obj);
            }
        }
        updatePageList(arrayList);
    }
}
