package com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page;

import X.C0Z12;
import X.C0Z14;
import X.C0ZC8;
import X.C0ZHL;
import X.C1169800gRD;
import X.C1169910gRO;
import X.C1172020gUn;
import X.C1172030gUo;
import X.C1172670gVq;
import X.C1178400gf5;
import X.C1181130gjU;
import X.C1227850hwq;
import X.C1I11;
import X.C868310Xv8;
import X.C877210YMq;
import X.C885620Yhx;
import X.C893000Ytr;
import X.C893510Yug;
import X.C897930Z4i;
import X.C898510Z6o;
import X.C900210ZDc;
import X.C900220ZDd;
import X.C900280ZDj;
import X.C900290ZDk;
import X.InterfaceC1297170jke;
import X.InterfaceC887880Ylb;
import X.InterfaceC891850Ys0;
import X.InterfaceC897950Z4k;
import X.InterfaceC900260ZDh;
import X.InterfaceC900500ZEf;
import Y.AObjectS151S0100000_13;
import android.os.Build;
import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProviders;
import com.bytedance.android.btm.api.model.PageShowParams;
import com.bytedance.android.btm.api.viewpager.BtmViewPagerUtils;
import com.bytedance.dux.window.DuxWindowAdaptManager;
import com.bytedance.dux.window.bean.AvailableWindowSize;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.discover.absettings.SearchResultParamManagerExperiment;
import com.ss.android.ugc.aweme.discover.model.SearchIntermediateViewModel;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.pad.PagePadHelper;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.TabSearchModuleFeedFragment;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.net.SearchRequestTrigger;
import com.ss.android.ugc.aweme.framework.ITabFeed;
import com.ss.android.ugc.aweme.framework.tab.TabFeedModel;
import com.ss.android.ugc.aweme.lego.lazy.LazyFragmentPagerAdapter;
import com.ss.android.ugc.aweme.newhubble.model.SearchData;
import com.ss.android.ugc.aweme.search.abtest.experiment.SearchAutoMultiColumnExperiment;
import com.ss.android.ugc.aweme.search.api.business.ISearchBusinessService;
import com.ss.android.ugc.aweme.search.components.absettings.MonitorSearchAutoPlayEventExperiment;
import com.ss.android.ugc.aweme.search.components.media.mob.StartAutoPlayMonitorEvent;
import com.ss.android.ugc.aweme.search.filter.FilterOption;
import com.ss.android.ugc.aweme.search.mob.SearchResultSessionFinishMobEvent;
import com.ss.android.ugc.aweme.search.model.SearchResultParam;
import com.ss.android.ugc.aweme.search.smart.api.IFeatureCenter;
import com.ss.android.ugc.aweme.search.smart.api.ISearchFeatureCenterManager;
import com.ss.android.ugc.aweme.search.smart.common.SearchSmartServiceImpl;
import com.ss.android.ugc.aweme.search.tasks.When;
import com.ss.ugc.android.cachalot.core.util.CachalotALog;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS852S0100000_21;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes15.dex */
public class TabSearchModuleFeedFragment extends C900290ZDk implements ITabFeed, LazyFragmentPagerAdapter.Laziable, InterfaceC897950Z4k {
    public int A;
    public boolean B;
    public InterfaceC887880Ylb<?, C898510Z6o> h;
    public C0Z12 j;
    public InterfaceC891850Ys0<?> k;
    public InterfaceC900500ZEf l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f9513m;
    public boolean o;
    public C893510Yug p;
    public PagePadHelper s;

    /* renamed from: t, reason: collision with root package name */
    public Integer f9514t;
    public C1172670gVq u;
    public C0Z14 w;
    public TabFeedModel x;
    public int y;
    public SearchResultParam z;
    public boolean n = true;
    public final Lazy q = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(this, 627));
    public boolean r = true;
    public final C900210ZDc v = new InterfaceC900260ZDh() { // from class: X.0ZDc
        @Override // X.InterfaceC900260ZDh
        public final void LIZ(SearchResultParam searchResultParam) {
            Intrinsics.checkNotNullParameter(searchResultParam, "searchResultParam");
            this.LIZ.AV(searchResultParam);
            TabSearchModuleFeedFragment tabSearchModuleFeedFragment = this.LIZ;
            tabSearchModuleFeedFragment.B = true;
            if (tabSearchModuleFeedFragment.f9513m) {
                tabSearchModuleFeedFragment.BV(tabSearchModuleFeedFragment.f, SearchRequestTrigger.SET_SEARCH_KEYWORD);
            }
        }
    };

    @Override // X.InterfaceC897950Z4k
    public final void FM(String str) {
    }

    @Override // X.InterfaceC897950Z4k
    public final void LLLLLL() {
    }

    @Override // X.InterfaceC897950Z4k
    public SearchData Ud() {
        return null;
    }

    @Override // X.InterfaceC897950Z4k
    public final void aS(String str) {
    }

    @Override // X.C900290ZDk, com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.ModuleFeedFragment, X.C0ZHI, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/ss/android/ugc/aweme/discover/ui/feedcontainer/modules/page/TabSearchModuleFeedFragment";
    }

    @Override // X.C900290ZDk, com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.ModuleFeedFragment, X.C0ZHI, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "TabSearchModuleFeedFragment";
    }

    @Override // X.InterfaceC897950Z4k
    public final String getSearchKeyword() {
        return null;
    }

    @Override // X.InterfaceC897950Z4k
    public String getSearchScene() {
        return null;
    }

    @Override // X.InterfaceC897950Z4k
    public final void ik() {
    }

    @Override // com.ss.android.ugc.aweme.framework.ITabFeed
    public final void n() {
    }

    @Override // com.ss.android.ugc.aweme.framework.ITabFeed
    public final TabFeedModel Ig() {
        return this.x;
    }

    @Override // X.InterfaceC897950Z4k
    public final Integer LJIJJLI() {
        return this.f9514t;
    }

    @Override // X.InterfaceC897950Z4k, X.C0Z56
    public final SearchResultParam LJJ() {
        return this.z;
    }

    @Override // X.InterfaceC897950Z4k
    public final SearchResultParam UT() {
        return this.z;
    }

    @Override // X.InterfaceC897950Z4k
    public final int getPageIndex() {
        return this.y;
    }

    @Override // X.C0ZHI, androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
    }

    @Override // com.ss.android.ugc.aweme.framework.ITabFeed
    public final boolean mD() {
        if (this.l != null) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC897950Z4k
    public final void d3() {
        String str;
        this.B = true;
        C1172670gVq c1172670gVqZV = zV();
        if (c1172670gVqZV != null) {
            TabFeedModel tabFeedModel = this.x;
            if (tabFeedModel == null || (str = tabFeedModel.tabType) == null) {
                str = "";
            }
            SearchResultParam searchResultParamAl1 = c1172670gVqZV.al1(str);
            if (searchResultParamAl1 != null) {
                vQ(searchResultParamAl1);
            }
        }
    }

    @Override // X.C0ZHI, androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        PagePadHelper pagePadHelper = this.s;
        if (pagePadHelper != null) {
            DuxWindowAdaptManager duxWindowAdaptManager = DuxWindowAdaptManager.INSTANCE;
            Observer<C1I11> observer = pagePadHelper.LJFF;
            duxWindowAdaptManager.getClass();
            DuxWindowAdaptManager.LJIJJ(observer);
        }
    }

    public final C1172670gVq zV() {
        FragmentActivity activity;
        if (this.u == null && SearchResultParamManagerExperiment.LIZ() && (activity = getActivity()) != null) {
            this.u = C1178400gf5.LIZIZ(activity);
        }
        return this.u;
    }

    @Override // X.InterfaceC897950Z4k
    public final void sJ(int i) {
        this.A = i;
    }

    @Override // X.InterfaceC897950Z4k
    public final void setPageIndex(int i) {
        this.y = i;
    }

    @Override // com.ss.android.ugc.aweme.framework.ITabFeed
    public final void z5(TabFeedModel tabFeedModel) {
        Intrinsics.checkNotNullParameter(tabFeedModel, "tabFeedModel");
        this.x = tabFeedModel;
    }

    public C1172020gUn xV(SearchRequestTrigger trigger) {
        Intrinsics.checkNotNullParameter(trigger, "trigger");
        return new C1172030gUo(trigger).LIZIZ();
    }

    @Override // com.ss.android.ugc.aweme.framework.ITabFeed, com.ss.android.ugc.aweme.search.smart.api.ITabFeatureCenterProvider
    public final IFeatureCenter getTabFeatureCenter(String tabType) {
        Intrinsics.checkNotNullParameter(tabType, "tabType");
        FragmentActivity activity = getActivity();
        if (activity != null) {
            ISearchFeatureCenterManager searchFeatureCenterManager = SearchSmartServiceImpl.LIZ().getSearchFeatureCenterManager(activity);
            if (searchFeatureCenterManager != null) {
                return searchFeatureCenterManager.getFeatureCenter(tabType);
            }
            return null;
        }
        return ITabFeed.DefaultImpls.getTabFeatureCenter(this, tabType);
    }

    @Override // androidx.fragment.app.Fragment
    public void onSaveInstanceState(Bundle outState) {
        String searchFrom;
        String keyword;
        Intrinsics.checkNotNullParameter(outState, "outState");
        super.onSaveInstanceState(outState);
        SearchResultParam searchResultParam = this.z;
        String str = null;
        if (searchResultParam != null) {
            searchFrom = searchResultParam.getSearchFrom();
        } else {
            searchFrom = null;
        }
        outState.putString("previousSearchFrom", searchFrom);
        SearchResultParam searchResultParam2 = this.z;
        if (searchResultParam2 != null) {
            keyword = searchResultParam2.getKeyword();
        } else {
            keyword = null;
        }
        outState.putString("previousKeyword", keyword);
        TabFeedModel tabFeedModel = this.x;
        if (tabFeedModel != null) {
            str = tabFeedModel.tabType;
        }
        outState.putString("tabType", str);
    }

    public void AV(SearchResultParam param) {
        int iHashCode;
        Intrinsics.checkNotNullParameter(param, "param");
        vQ(param.copy());
        SearchResultParam searchResultParam = this.z;
        if (searchResultParam != null) {
            searchResultParam.setIndex(this.y);
        }
        SearchResultParam searchResultParam2 = this.z;
        if (searchResultParam2 != null) {
            searchResultParam2.tabName = o2();
        }
        SearchResultParam searchResultParam3 = this.z;
        if (searchResultParam3 != null) {
            FragmentActivity activity = getActivity();
            if (activity != null) {
                iHashCode = activity.hashCode();
            } else {
                iHashCode = 0;
            }
            searchResultParam3.activityCode = iHashCode;
        }
        SearchResultParam searchResultParam4 = this.z;
        if (searchResultParam4 != null) {
            searchResultParam4.fragmentCode = hashCode();
        }
        C0Z14 c0z14 = this.w;
        if (c0z14 != null) {
            c0z14.a = this.z;
        }
        param.getNeedCorrect();
        C0Z14 c0z142 = this.w;
        if (c0z142 != null) {
            c0z142.c = this.A;
            c0z142.b = this.y;
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void onViewStateRestored(Bundle bundle) {
        String searchFrom;
        super.onViewStateRestored(bundle);
        if (bundle != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("TabSearchModuleFeedFragment_");
            sb.append(bundle.getString("tabType"));
            String strRelease = StringBuilderCache.release(sb);
            String string = bundle.getString("previousSearchFrom");
            String string2 = bundle.getString("previousKeyword");
            SearchResultParam searchResultParam = this.z;
            String keyword = null;
            if (searchResultParam != null) {
                searchFrom = searchResultParam.getSearchFrom();
            } else {
                searchFrom = null;
            }
            SearchResultParam searchResultParam2 = this.z;
            if (searchResultParam2 != null) {
                keyword = searchResultParam2.getKeyword();
            }
            new C900280ZDj(strRelease, string, string2, searchFrom, keyword).LIZ();
        }
    }

    @Override // X.InterfaceC897950Z4k
    public final void vQ(SearchResultParam searchResultParam) {
        C1172670gVq c1172670gVqZV;
        String str;
        this.z = searchResultParam;
        if (searchResultParam == null) {
            CachalotALog.LIZJ("TabSearchModuleFeedFragment", "set mSearchParam value==null", new Throwable());
        } else {
            String keyword = searchResultParam.getKeyword();
            if (keyword == null || keyword.length() == 0) {
                CachalotALog.LIZJ("TabSearchModuleFeedFragment", "set mSearchParam keyword==null", new Throwable());
            }
        }
        C0Z14 c0z14 = this.w;
        if (c0z14 != null) {
            c0z14.a = searchResultParam;
        }
        if (searchResultParam != null && (c1172670gVqZV = zV()) != null) {
            TabFeedModel tabFeedModel = this.x;
            if (tabFeedModel == null || (str = tabFeedModel.tabType) == null) {
                str = "";
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("[保存垂搜页面参数] tab: ");
            sb.append(str);
            sb.append(" param: ");
            sb.append(searchResultParam);
            C1181130gjU.LIZ("SearchResultParamManager", StringBuilderCache.release(sb));
            c1172670gVqZV.c.put(str, searchResultParam);
        }
    }

    @Override // X.C900290ZDk, X.C0ZHI, androidx.fragment.app.Fragment, X.InterfaceC275220Ajl
    public void setUserVisibleHint(boolean z) {
        String str;
        C893510Yug c893510Yug;
        SearchResultSessionFinishMobEvent searchResultSessionFinishMobEventLJJIII;
        String str2;
        FragmentActivity fragmentActivity;
        StartAutoPlayMonitorEvent startAutoPlayMonitorEvent;
        String strLJIIIIZZ;
        super.setUserVisibleHint(z);
        if (isAdded()) {
            String tag = o2();
            FragmentActivity fragmentActivityRequireActivity = requireActivity();
            Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
            Intrinsics.checkNotNullParameter(tag, "tag");
            ((C900220ZDd) ViewModelProviders.of(fragmentActivityRequireActivity).get(tag, C900220ZDd.class)).a.setValue(Boolean.valueOf(z));
        }
        String str3 = "";
        if (z) {
            C1169800gRD c1169800gRDLIZ = C1169910gRO.LIZ(getActivity());
            When when = When.SEARCH_RESULT_PAGE_SHOW;
            TabFeedModel tabFeedModel = this.x;
            if (tabFeedModel == null || (str2 = tabFeedModel.tabType) == null) {
                str2 = "";
            }
            c1169800gRDLIZ.LIZJ(when, new C0ZC8(str2));
            if (MonitorSearchAutoPlayEventExperiment.LIZIZ) {
                C0ZHL c0zhl = this.e;
                if (c0zhl != null) {
                    fragmentActivity = c0zhl.LIZJ;
                } else {
                    fragmentActivity = null;
                }
                C868310Xv8 c868310Xv8LIZIZ = C885620Yhx.LIZIZ(fragmentActivity);
                if (c868310Xv8LIZIZ != null && (startAutoPlayMonitorEvent = c868310Xv8LIZIZ.a) != null) {
                    C0ZHL c0zhl2 = this.e;
                    if (c0zhl2 != null && (strLJIIIIZZ = C897930Z4i.LJIIIIZZ(c0zhl2)) != null) {
                        str3 = strLJIIIIZZ;
                    }
                    startAutoPlayMonitorEvent.LJJJJL(str3);
                }
            }
        } else {
            C1169800gRD c1169800gRDLIZ2 = C1169910gRO.LIZ(getActivity());
            When when2 = When.SEARCH_RESULT_PAGE_HIDE;
            TabFeedModel tabFeedModel2 = this.x;
            if (tabFeedModel2 != null && (str = tabFeedModel2.tabType) != null) {
                str3 = str;
            }
            c1169800gRDLIZ2.LIZJ(when2, new C0ZC8(str3));
        }
        BV(z, SearchRequestTrigger.SET_USER_VISIBLE_HINT);
        if (z) {
            ISearchBusinessService.LIZ.getClass();
            ISearchBusinessService iSearchBusinessServiceLIZIZ = C877210YMq.LIZIZ();
            if (iSearchBusinessServiceLIZIZ != null && iSearchBusinessServiceLIZIZ.LJJIII() != null) {
                SearchResultSessionFinishMobEvent.LJJII = System.currentTimeMillis();
            }
        }
        if (this.o && !z) {
            ISearchBusinessService.LIZ.getClass();
            ISearchBusinessService iSearchBusinessServiceLIZIZ2 = C877210YMq.LIZIZ();
            if (iSearchBusinessServiceLIZIZ2 != null && (searchResultSessionFinishMobEventLJJIII = iSearchBusinessServiceLIZIZ2.LJJIII()) != null) {
                searchResultSessionFinishMobEventLJJIII.logSearchSessionFinish(this.z, null, this);
            }
        }
        if (this.o != z && (c893510Yug = this.p) != null) {
            c893510Yug.bl1(new C893000Ytr(o2(), z), "search_fragment_status");
        }
        this.o = z;
        BtmViewPagerUtils btmViewPagerUtils = BtmViewPagerUtils.INSTANCE;
        PageShowParams pageShowParams = new PageShowParams();
        pageShowParams.setReuse(true);
        btmViewPagerUtils.setUserVisibleHint(this, z, pageShowParams);
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x0078  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x009b A[PHI: r1
      0x009b: PHI (r1v47 com.ss.android.ugc.aweme.search.model.SearchResultParam) = 
      (r1v43 com.ss.android.ugc.aweme.search.model.SearchResultParam)
      (r1v48 com.ss.android.ugc.aweme.search.model.SearchResultParam)
     binds: [B:41:0x0099, B:33:0x0076] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00af  */
    @Override // X.C900290ZDk, X.C0ZHI, androidx.fragment.app.Fragment
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void onCreate(android.os.Bundle r9) {
        /*
            Method dump skipped, instructions count: 602
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.TabSearchModuleFeedFragment.onCreate(android.os.Bundle):void");
    }

    @Override // com.ss.android.ugc.aweme.framework.ITabFeed, com.ss.android.ugc.aweme.search.smart.api.ITabFeatureCenterProvider
    public final void createTabFeatureCenter(String tabType, FragmentActivity fragmentActivity) {
        ISearchFeatureCenterManager searchFeatureCenterManager;
        Intrinsics.checkNotNullParameter(tabType, "tabType");
        if (fragmentActivity != null && (searchFeatureCenterManager = SearchSmartServiceImpl.LIZ().getSearchFeatureCenterManager(fragmentActivity)) != null) {
            searchFeatureCenterManager.addFeatureCenter(tabType);
        }
    }

    @Override // X.C900290ZDk, X.InterfaceC1163690gHM
    public final void uu(SearchResultParam searchResultParam, FilterOption filterOption) {
        Intrinsics.checkNotNullParameter(searchResultParam, "searchResultParam");
        AV(searchResultParam);
        this.B = true;
        if (this.f9513m) {
            BV(this.f, SearchRequestTrigger.SET_SEARCH_KEYWORD);
        }
    }

    @Override // X.C900290ZDk, X.C0ZHI, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        int iIntValue;
        NextLiveData<Integer> nextLiveDataLJJJJIZL;
        Integer value;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        FragmentActivity activity = getActivity();
        if (activity != null) {
            SearchIntermediateViewModel.Companion.getClass();
            SearchIntermediateViewModel.Companion.LIZIZ(activity).yl1().observe(activity, new AObjectS151S0100000_13(this, 35));
        }
        final PagePadHelper pagePadHelper = this.s;
        if (pagePadHelper != null && ((Boolean) pagePadHelper.LJII.getValue()).booleanValue()) {
            InterfaceC1297170jke interfaceC1297170jke = new InterfaceC1297170jke() { // from class: X.0ZDb
                @Override // X.InterfaceC1297170jke
                public final void onChange(C1I11 windowSizeUpdate) {
                    boolean z;
                    boolean z2;
                    Intrinsics.checkNotNullParameter(windowSizeUpdate, "windowSizeUpdate");
                    PagePadHelper pagePadHelper2 = pagePadHelper;
                    int i = windowSizeUpdate.LIZ;
                    int width = (int) windowSizeUpdate.LIZIZ.getWidth();
                    Integer numValueOf = Integer.valueOf(windowSizeUpdate.LIZIZ.LIZJ);
                    pagePadHelper2.getClass();
                    boolean z3 = true;
                    if ((i & 1) == 1) {
                        pagePadHelper2.LIZ(width, pagePadHelper2.LIZIZ.LIZIZ.getView(), numValueOf);
                        z = true;
                    } else {
                        z = false;
                    }
                    if (Build.VERSION.SDK_INT >= 24 && pagePadHelper2.LIZIZ.LIZJ.isInMultiWindowMode()) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    if (z2 == pagePadHelper2.LJI) {
                        z3 = false;
                    }
                    pagePadHelper2.LJI = z2;
                    if (C860160Xhz.LIZ && !z) {
                        if (z3 || C1211300hW9.LIZIZ()) {
                            pagePadHelper2.LIZ(width, pagePadHelper2.LIZIZ.LIZIZ.getView(), numValueOf);
                        }
                    }
                }
            };
            DuxWindowAdaptManager duxWindowAdaptManager = DuxWindowAdaptManager.INSTANCE;
            C1227850hwq c1227850hwq = new C1227850hwq(pagePadHelper.LIZIZ.LIZIZ);
            duxWindowAdaptManager.getClass();
            pagePadHelper.LJFF = DuxWindowAdaptManager.LJ(c1227850hwq, true, interfaceC1297170jke);
            if (SearchAutoMultiColumnExperiment.LIZ()) {
                ISearchBusinessService.LIZ.getClass();
                ISearchBusinessService iSearchBusinessServiceLIZIZ = C877210YMq.LIZIZ();
                if (iSearchBusinessServiceLIZIZ != null && (nextLiveDataLJJJJIZL = iSearchBusinessServiceLIZIZ.LJJJJIZL(pagePadHelper.LIZIZ.LIZJ)) != null && (value = nextLiveDataLJJJJIZL.getValue()) != null) {
                    iIntValue = value.intValue();
                } else {
                    iIntValue = 2;
                }
                pagePadHelper.LIZIZ(iIntValue);
                return;
            }
            AvailableWindowSize availableWindowSizeLJII = DuxWindowAdaptManager.LJII(pagePadHelper.LIZIZ.LIZJ);
            pagePadHelper.LIZ((int) availableWindowSizeLJII.getWidth(), pagePadHelper.LIZIZ.LIZIZ.getView(), Integer.valueOf(availableWindowSizeLJII.LIZJ));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x002d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void BV(boolean r10, com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.net.SearchRequestTrigger r11) {
        /*
            Method dump skipped, instructions count: 269
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.TabSearchModuleFeedFragment.BV(boolean, com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.net.SearchRequestTrigger):void");
    }
}
