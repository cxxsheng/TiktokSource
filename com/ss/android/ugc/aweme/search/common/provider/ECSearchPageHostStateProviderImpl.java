package com.ss.android.ugc.aweme.search.common.provider;

import X.C0YJD;
import X.C1174780gZF;
import X.C1175040gZf;
import X.C2038607rx;
import X.C859903Hm;
import X.InterfaceC1174320gYV;
import X.InterfaceC1174790gZG;
import X.InterfaceC1174800gZH;
import X.InterfaceC1175240gZz;
import X.InterfaceC1178390gf4;
import X.InterfaceC1181750gkU;
import X.InterfaceC1181790gkY;
import X.InterfaceC1181990gks;
import X.InterfaceC1182210glE;
import android.view.View;
import android.widget.FrameLayout;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.ViewModelProviders;
import com.bytedance.ies.sdk.widgets.NextLiveData;
import com.google.android.material.appbar.AppBarLayout;
import com.ss.android.ugc.aweme.discover.commodity.api.AddressComponent;
import com.ss.android.ugc.aweme.discover.commodity.util.ICommodityTabScrollListener;
import com.ss.android.ugc.aweme.discover.model.globaldoodle.SearchBackgroundConfig;
import com.ss.android.ugc.aweme.discover.model.globaldoodle.SearchHeaderBackgroundConfig;
import com.ss.android.ugc.aweme.discover.model.globaldoodle.SearchResultBackgroundConfig;
import com.ss.android.ugc.aweme.discover.tab.SearchCommodityTabList;
import com.ss.android.ugc.aweme.discover.tab.SearchCommodityTabResponse;
import com.ss.android.ugc.aweme.feed.model.LogPbBean;
import com.ss.android.ugc.aweme.framework.tab.TabFeedModel;
import com.ss.android.ugc.aweme.search.common.ECSearchFragment;
import com.ss.android.ugc.aweme.search.common.ECSearchViewModel;
import com.ss.android.ugc.aweme.search.common.ambient.helper.ECBgScrollHelper;
import com.ss.android.ugc.aweme.search.common.bean.ECSearchParam;
import com.ss.android.ugc.aweme.search.common.result.recycler.ECScrollViewController;
import com.ss.android.ugc.aweme.search.common.tab.ECSearchTabViewModel;
import com.ss.android.ugc.aweme.search.common.tab.ECTabFeedManager;
import com.ss.android.ugc.aweme.search.common.utils.ECSearchContentType;
import com.ss.android.ugc.aweme.search.ecommerce.api.srp.ECSearchBizScene;
import com.ss.android.ugc.aweme.search.model.SearchResultParam;
import com.ss.android.ugc.aweme.search.tabguide.model.GuideIconInfo;
import com.ss.android.ugc.aweme.views.DoubleBallSwipeRefreshLayout;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS910S0100000_26;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes20.dex */
public final class ECSearchPageHostStateProviderImpl implements InterfaceC1181990gks {
    public final ECSearchFragment LIZ;

    @Override // X.InterfaceC1181990gks
    public final void LIZIZ(Function2 syncFun) {
        Intrinsics.checkNotNullParameter(syncFun, "syncFun");
    }

    @Override // X.InterfaceC1181990gks
    public final String LJI() {
        return "light";
    }

    @Override // X.InterfaceC1181990gks
    public final InterfaceC1175240gZz LJII() {
        final ECSearchFragment eCSearchFragment = this.LIZ;
        return new InterfaceC1175240gZz(eCSearchFragment) { // from class: X.0gZd
            public final ECSearchFragment LIZ;

            public final C1175100gZl LIZIZ() {
                return C1174990gZa.LIZ(this.LIZ);
            }

            @Override // X.InterfaceC1175240gZz
            public final C0ZJ9 Tc() {
                return C0YNH.LIZ(this.LIZ);
            }

            @Override // X.InterfaceC1175240gZz
            public final LiveData<Boolean> LIZ() {
                C1175100gZl c1175100gZlLIZIZ = LIZIZ();
                if (c1175100gZlLIZIZ != null) {
                    return c1175100gZlLIZIZ.g;
                }
                return null;
            }

            @Override // X.InterfaceC1175240gZz
            public final String Lc() {
                ECSearchTabViewModel eCSearchTabViewModelLIZ = C2038507rw.LIZ(this.LIZ);
                if (eCSearchTabViewModelLIZ != null) {
                    return eCSearchTabViewModelLIZ.a;
                }
                return null;
            }

            @Override // X.InterfaceC1175240gZz
            public final String D9() {
                NextLiveData<String> nextLiveData;
                C1175100gZl c1175100gZlLIZIZ = LIZIZ();
                if (c1175100gZlLIZIZ != null && (nextLiveData = c1175100gZlLIZIZ.d) != null) {
                    return nextLiveData.getValue();
                }
                return null;
            }

            @Override // X.InterfaceC1175240gZz
            public final String Kc() {
                NextLiveData<String> nextLiveData;
                C1175100gZl c1175100gZlLIZIZ = LIZIZ();
                if (c1175100gZlLIZIZ != null && (nextLiveData = c1175100gZlLIZIZ.c) != null) {
                    return nextLiveData.getValue();
                }
                return null;
            }

            public final C268760AYl LIZJ() {
                ECSearchFragment eCSearchFragment2 = this.LIZ;
                if (eCSearchFragment2 != null && !eCSearchFragment2.isDetached() && eCSearchFragment2.getActivity() != null) {
                    return (C268760AYl) ViewModelProviders.of(eCSearchFragment2).get(C268760AYl.class);
                }
                return null;
            }

            @Override // X.InterfaceC1175240gZz
            public final Integer LJJIJIIJIL() {
                com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData<Integer> nextLiveDataYk1;
                ECSearchTabViewModel eCSearchTabViewModelLIZ = C2038507rw.LIZ(this.LIZ);
                if (eCSearchTabViewModelLIZ != null && (nextLiveDataYk1 = eCSearchTabViewModelLIZ.Yk1()) != null) {
                    return nextLiveDataYk1.getValue();
                }
                return null;
            }

            @Override // X.InterfaceC1175240gZz
            public final void Oc() {
                C1175100gZl c1175100gZlLIZIZ = LIZIZ();
                if (c1175100gZlLIZIZ != null) {
                    c1175100gZlLIZIZ.c.setValue(null);
                }
                C1175100gZl c1175100gZlLIZIZ2 = LIZIZ();
                if (c1175100gZlLIZIZ2 != null) {
                    c1175100gZlLIZIZ2.d.setValue(null);
                }
            }

            @Override // X.InterfaceC1175240gZz
            public final List<TabFeedModel> Rc() {
                NextLiveData<List<TabFeedModel>> nextLiveData;
                C1175100gZl c1175100gZlLIZIZ = LIZIZ();
                if (c1175100gZlLIZIZ != null && (nextLiveData = c1175100gZlLIZIZ.a) != null) {
                    return nextLiveData.getValue();
                }
                return null;
            }

            {
                Intrinsics.checkNotNullParameter(eCSearchFragment, "searchFragment");
                this.LIZ = eCSearchFragment;
            }

            @Override // X.InterfaceC1175240gZz
            public final TabFeedModel Nc(int i) {
                ECTabFeedManager eCTabFeedManagerLIZ = C0YNH.LIZ(this.LIZ);
                if (eCTabFeedManagerLIZ != null) {
                    return eCTabFeedManagerLIZ.Zk1(i);
                }
                return null;
            }

            @Override // X.InterfaceC1175240gZz
            public final void Te(int i) {
                C1175100gZl c1175100gZlLIZIZ = LIZIZ();
                if (c1175100gZlLIZIZ != null) {
                    c1175100gZlLIZIZ.f.postValue(Integer.valueOf(i));
                }
            }

            @Override // X.InterfaceC1175240gZz
            public final void Uc(boolean z) {
                C1175100gZl c1175100gZlLIZIZ = LIZIZ();
                if (c1175100gZlLIZIZ != null) {
                    c1175100gZlLIZIZ.g.setValue(Boolean.valueOf(z));
                }
            }

            @Override // X.InterfaceC1175240gZz
            public final void Qc(boolean z) {
                C1175100gZl c1175100gZlLIZIZ = LIZIZ();
                if (c1175100gZlLIZIZ != null) {
                    if (C0IQ4.LIZ()) {
                        c1175100gZlLIZIZ.e.setValue(Boolean.valueOf(z));
                    } else {
                        c1175100gZlLIZIZ.e.postValue(Boolean.valueOf(z));
                    }
                }
            }

            @Override // X.InterfaceC1175240gZz
            public final Boolean Mc(String tabType) {
                Map<String, Boolean> value;
                Boolean bool;
                Intrinsics.checkNotNullParameter(tabType, "tabType");
                C268760AYl c268760AYlLIZJ = LIZJ();
                boolean z = false;
                if (c268760AYlLIZJ != null && (value = c268760AYlLIZJ.a.getValue()) != null && (bool = value.get(tabType)) != null && bool.booleanValue()) {
                    z = true;
                }
                return Boolean.valueOf(z);
            }

            @Override // X.InterfaceC1175240gZz
            public final void Sc(String str, boolean z) {
                Map<String, Boolean> value;
                C268760AYl c268760AYlLIZJ = LIZJ();
                if (c268760AYlLIZJ != null && str != null) {
                    Map<String, Boolean> value2 = c268760AYlLIZJ.a.getValue();
                    if ((value2 != null && Intrinsics.areEqual(value2.get(str), Boolean.valueOf(z))) || (value = c268760AYlLIZJ.a.getValue()) == null) {
                        return;
                    }
                    value.put(str, Boolean.valueOf(z));
                }
            }

            @Override // X.InterfaceC1175240gZz
            public final void Pc(List<? extends TabFeedModel> tabFromServer, SearchCommodityTabResponse searchCommodityTabResponse) {
                SearchCommodityTabList searchCommodityTabListLJJLJLI;
                ECSearchParam mSearchParam;
                boolean zBooleanValue;
                Boolean boolLJ;
                boolean zBooleanValue2;
                Boolean boolLJ2;
                String imprId;
                GuideIconInfo guideIconInfo;
                Intrinsics.checkNotNullParameter(tabFromServer, "tabFromServer");
                Intrinsics.checkNotNullParameter(searchCommodityTabResponse, "searchCommodityTabResponse");
                C1175100gZl c1175100gZlLIZIZ = LIZIZ();
                String strLIZIZ = null;
                if (c1175100gZlLIZIZ != null) {
                    SearchCommodityTabList searchCommodityTabListLJJLJLI2 = searchCommodityTabResponse.LJJLJLI();
                    if (searchCommodityTabListLJJLJLI2 != null) {
                        guideIconInfo = searchCommodityTabListLJJLJLI2.getGuideIconInfo();
                    } else {
                        guideIconInfo = null;
                    }
                    c1175100gZlLIZIZ.a.setValue(tabFromServer);
                    c1175100gZlLIZIZ.b.setValue(guideIconInfo);
                }
                C1175100gZl c1175100gZlLIZIZ2 = LIZIZ();
                if (c1175100gZlLIZIZ2 != null) {
                    LogPbBean logPb = searchCommodityTabResponse.getLogPb();
                    if (logPb != null) {
                        imprId = logPb.getImprId();
                    } else {
                        imprId = null;
                    }
                    c1175100gZlLIZIZ2.c.setValue(imprId);
                }
                C1175100gZl c1175100gZlLIZIZ3 = LIZIZ();
                if (c1175100gZlLIZIZ3 != null) {
                    SearchCommodityTabList searchCommodityTabListLJJLJLI3 = searchCommodityTabResponse.LJJLJLI();
                    if (searchCommodityTabListLJJLJLI3 != null) {
                        strLIZIZ = searchCommodityTabListLJJLJLI3.LIZIZ();
                    }
                    c1175100gZlLIZIZ3.d.setValue(strLIZIZ);
                }
                C1175100gZl c1175100gZlLIZIZ4 = LIZIZ();
                boolean z = false;
                if (c1175100gZlLIZIZ4 != null) {
                    SearchCommodityTabList searchCommodityTabListLJJLJLI4 = searchCommodityTabResponse.LJJLJLI();
                    if (searchCommodityTabListLJJLJLI4 != null && (boolLJ2 = searchCommodityTabListLJJLJLI4.LJ()) != null) {
                        zBooleanValue2 = boolLJ2.booleanValue();
                    } else {
                        zBooleanValue2 = false;
                    }
                    c1175100gZlLIZIZ4.g.setValue(Boolean.valueOf(zBooleanValue2));
                }
                ECSearchFragment eCSearchFragment2 = this.LIZ;
                if (eCSearchFragment2 != null && (mSearchParam = eCSearchFragment2.getMSearchParam()) != null) {
                    SearchCommodityTabList searchCommodityTabListLJJLJLI5 = searchCommodityTabResponse.LJJLJLI();
                    if (searchCommodityTabListLJJLJLI5 != null && (boolLJ = searchCommodityTabListLJJLJLI5.LJ()) != null) {
                        zBooleanValue = boolLJ.booleanValue();
                    } else {
                        zBooleanValue = false;
                    }
                    mSearchParam.setFilterNeedHideTab(zBooleanValue);
                }
                SearchCommodityTabList searchCommodityTabListLJJLJLI6 = searchCommodityTabResponse.LJJLJLI();
                if ((searchCommodityTabListLJJLJLI6 != null && Intrinsics.areEqual(searchCommodityTabListLJJLJLI6.LJ(), Boolean.TRUE)) || ((searchCommodityTabListLJJLJLI = searchCommodityTabResponse.LJJLJLI()) != null && Intrinsics.areEqual(searchCommodityTabListLJJLJLI.LIZJ(), Boolean.TRUE))) {
                    z = true;
                }
                C1175100gZl c1175100gZlLIZIZ5 = LIZIZ();
                if (c1175100gZlLIZIZ5 != null) {
                    if (C0IQ4.LIZ()) {
                        c1175100gZlLIZIZ5.e.setValue(Boolean.valueOf(z));
                    } else {
                        c1175100gZlLIZIZ5.e.postValue(Boolean.valueOf(z));
                    }
                }
            }
        };
    }

    @Override // X.InterfaceC1181990gks
    public final InterfaceC1181750gkU LJIIIIZZ() {
        final ECSearchFragment eCSearchFragment = this.LIZ;
        return new InterfaceC1181750gkU(eCSearchFragment) { // from class: X.0gZD
            public final ECSearchFragment LIZ;

            @Override // X.InterfaceC1181750gkU
            public final void LIZIZ(String preSearchId) {
                Intrinsics.checkNotNullParameter(preSearchId, "preSearchId");
            }

            @Override // X.InterfaceC1181750gkU
            public final void LJI(String searchId) {
                Intrinsics.checkNotNullParameter(searchId, "searchId");
            }

            @Override // X.InterfaceC1181750gkU
            public final void LIZ() {
                C1174770gZE c1174770gZELIZ = C1174180gYH.LIZ(this.LIZ);
                if (c1174770gZELIZ != null) {
                    c1174770gZELIZ.LIZIZ = false;
                }
            }

            @Override // X.InterfaceC1181750gkU
            public final void LIZLLL() {
                C1174770gZE c1174770gZELIZ = C1174180gYH.LIZ(this.LIZ);
                if (c1174770gZELIZ != null) {
                    c1174770gZELIZ.LIZ = true;
                }
            }

            @Override // X.InterfaceC1181750gkU
            public final boolean LJ() {
                C1174770gZE c1174770gZELIZ = C1174180gYH.LIZ(this.LIZ);
                if (c1174770gZELIZ == null || !c1174770gZELIZ.LIZIZ) {
                    return false;
                }
                return true;
            }

            @Override // X.InterfaceC1181750gkU
            public final int LJII() {
                C1174770gZE c1174770gZELIZ = C1174180gYH.LIZ(this.LIZ);
                if (c1174770gZELIZ != null) {
                    return c1174770gZELIZ.LIZJ;
                }
                return 0;
            }

            {
                Intrinsics.checkNotNullParameter(eCSearchFragment, "searchFragment");
                this.LIZ = eCSearchFragment;
            }

            @Override // X.InterfaceC1181750gkU
            public final void LIZJ(int i) {
                C1174770gZE c1174770gZELIZ = C1174180gYH.LIZ(this.LIZ);
                if (c1174770gZELIZ != null) {
                    c1174770gZELIZ.LIZJ = i;
                }
            }

            @Override // X.InterfaceC1181750gkU
            public final void LJFF(int i) {
                C1174770gZE c1174770gZELIZ = C1174180gYH.LIZ(this.LIZ);
                if (c1174770gZELIZ != null) {
                    c1174770gZELIZ.LIZLLL = i;
                }
            }
        };
    }

    @Override // X.InterfaceC1181990gks
    public final InterfaceC1178390gf4 LJIIIZ() {
        final ECSearchFragment eCSearchFragment = this.LIZ;
        return new InterfaceC1178390gf4(eCSearchFragment) { // from class: X.0gYo
            public final ECSearchFragment LIZ;

            @Override // X.InterfaceC1178390gf4
            public final void LIZ(boolean z, int i, SearchBackgroundConfig searchBackgroundConfig, FrameLayout frameLayout, FrameLayout frameLayout2, InterfaceC1174560gYt interfaceC1174560gYt) {
            }

            @Override // X.InterfaceC1178390gf4
            public final void LIZIZ() {
                SearchBackgroundConfig searchBackgroundConfig;
                SearchResultBackgroundConfig searchResultBackgroundConfig;
                ECBgScrollHelper eCBgScrollHelperLJI = LJI();
                if (eCBgScrollHelperLJI != null && (searchBackgroundConfig = eCBgScrollHelperLJI.f) != null && (searchResultBackgroundConfig = searchBackgroundConfig.getSearchResultBackgroundConfig()) != null) {
                    searchResultBackgroundConfig.setDisplayHeight(null);
                }
            }

            public final ECBgScrollHelper LJI() {
                SearchHeaderBackgroundConfig searchHeaderBackgroundConfig = C1174530gYq.e;
                this.LIZ.getActivity();
                C1174530gYq c1174530gYqLIZ = C1174220gYL.LIZ(this.LIZ);
                if (c1174530gYqLIZ != null) {
                    return c1174530gYqLIZ.b;
                }
                return null;
            }

            {
                Intrinsics.checkNotNullParameter(eCSearchFragment, "searchFragment");
                this.LIZ = eCSearchFragment;
            }

            @Override // X.InterfaceC1178390gf4
            public final void LIZJ(String tabType) {
                Intrinsics.checkNotNullParameter(tabType, "tabType");
                ECBgScrollHelper eCBgScrollHelperLJI = LJI();
                if (eCBgScrollHelperLJI != null) {
                    eCBgScrollHelperLJI.gl1(11, tabType);
                }
            }

            @Override // X.InterfaceC1178390gf4
            public final void LJ(int i) {
                C1174470gYk c1174470gYk;
                ECBgScrollHelper eCBgScrollHelperLJI = LJI();
                if (eCBgScrollHelperLJI != null && (c1174470gYk = eCBgScrollHelperLJI.y) != null) {
                    c1174470gYk.LIZ(5, Integer.valueOf(i));
                }
            }

            @Override // X.InterfaceC1178390gf4
            public final void LJFF(int i, TabFeedModel tabFeedModel, String tabType, SearchBackgroundConfig searchBackgroundConfig) {
                ECBgScrollHelper eCBgScrollHelper;
                C1174520gYp c1174520gYpCl1;
                C1174620gYz c1174620gYz;
                Intrinsics.checkNotNullParameter(tabType, "tabType");
                FragmentActivity activity = this.LIZ.getActivity();
                if (activity != null) {
                    SearchHeaderBackgroundConfig searchHeaderBackgroundConfig = C1174530gYq.e;
                    C1174530gYq c1174530gYqLIZ = C1174220gYL.LIZ(this.LIZ);
                    if (c1174530gYqLIZ != null) {
                        if (searchBackgroundConfig == null) {
                            searchBackgroundConfig = C1174530gYq.g;
                            ECBgScrollHelper eCBgScrollHelper2 = c1174530gYqLIZ.b;
                            if (eCBgScrollHelper2 == null || (c1174520gYpCl1 = eCBgScrollHelper2.cl1()) == null || (c1174620gYz = c1174520gYpCl1.LJII) == null || c1174620gYz.getVisibility() != 0) {
                                searchBackgroundConfig.setSearchHeaderBackgroundConfig(C1174530gYq.e);
                                searchBackgroundConfig.setSearchResultBackgroundConfig(C1174530gYq.f);
                            }
                        }
                        ECBgScrollHelper eCBgScrollHelper3 = c1174530gYqLIZ.b;
                        if (eCBgScrollHelper3 != null) {
                            if (eCBgScrollHelper3.g.containsKey(tabType)) {
                                if (((LinkedHashMap) eCBgScrollHelper3.g).get(tabType) == null && searchBackgroundConfig == null) {
                                    return;
                                } else {
                                    eCBgScrollHelper3.g.put(tabType, searchBackgroundConfig);
                                }
                            } else {
                                eCBgScrollHelper3.g.put(tabType, searchBackgroundConfig);
                                if (searchBackgroundConfig == null) {
                                    return;
                                }
                            }
                        }
                        c1174530gYqLIZ.Yk1(10, tabType);
                        if (searchBackgroundConfig == null || (eCBgScrollHelper = c1174530gYqLIZ.b) == null) {
                            return;
                        }
                        eCBgScrollHelper.f = searchBackgroundConfig;
                        eCBgScrollHelper.k = c1174530gYqLIZ.d;
                        eCBgScrollHelper.fl1(activity, tabType, 0);
                    }
                }
            }

            @Override // X.InterfaceC1178390gf4
            public final void LIZLLL(String str, FrameLayout frameLayout, AppBarLayout appBarLayout, DoubleBallSwipeRefreshLayout doubleBallSwipeRefreshLayout, ECScrollViewController eCScrollViewController, InterfaceC1181990gks interfaceC1181990gks) {
                SearchHeaderBackgroundConfig searchHeaderBackgroundConfig = C1174530gYq.e;
                this.LIZ.getActivity();
                C1174530gYq c1174530gYqLIZ = C1174220gYL.LIZ(this.LIZ);
                if (c1174530gYqLIZ == null) {
                    return;
                }
                c1174530gYqLIZ.c = eCScrollViewController;
                ECBgScrollHelper eCBgScrollHelper = c1174530gYqLIZ.b;
                if (eCBgScrollHelper != null) {
                    eCBgScrollHelper.f12042m = interfaceC1181990gks;
                    if (str != null) {
                        eCBgScrollHelper.d = eCScrollViewController;
                        eCBgScrollHelper.h.containsKey(str);
                        eCBgScrollHelper.h.put(str, eCScrollViewController);
                    }
                    C1174520gYp c1174520gYpCl1 = eCBgScrollHelper.cl1();
                    if (str == null) {
                        c1174520gYpCl1.getClass();
                    } else {
                        c1174520gYpCl1.LIZIZ = frameLayout;
                        c1174520gYpCl1.LIZJ.containsKey(str);
                        c1174520gYpCl1.LIZJ.put(str, frameLayout);
                    }
                    C1174520gYp c1174520gYpCl12 = eCBgScrollHelper.cl1();
                    if (str == null) {
                        c1174520gYpCl12.getClass();
                    } else {
                        c1174520gYpCl12.LJIIIZ = appBarLayout;
                        c1174520gYpCl12.LJIIJ.containsKey(str);
                        c1174520gYpCl12.LJIIJ.put(str, appBarLayout);
                    }
                    C1174520gYp c1174520gYpCl13 = eCBgScrollHelper.cl1();
                    c1174520gYpCl13.getClass();
                    if (Intrinsics.areEqual(str, "goods")) {
                        c1174520gYpCl13.LJIILLIIL = doubleBallSwipeRefreshLayout;
                    }
                }
            }
        };
    }

    @Override // X.InterfaceC1181990gks
    public final int LJIIJ() {
        return this.LIZ.hashCode();
    }

    @Override // X.InterfaceC1181990gks
    public final View LJIIL() {
        return this.LIZ.getView();
    }

    @Override // X.InterfaceC1181990gks
    public final int[] LJIILLIIL() {
        return this.LIZ.getExtraLocation();
    }

    public final ECSearchViewModel LJJI() {
        return C0YJD.LIZ(this.LIZ);
    }

    @Override // X.InterfaceC1181990gks
    public final void LIZ() {
        InterfaceC1182210glE interfaceC1182210glE;
        C1174780gZF c1174780gZFLIZ = C2038607rx.LIZ(this.LIZ);
        if (c1174780gZFLIZ != null && (interfaceC1182210glE = c1174780gZFLIZ.c) != null) {
            interfaceC1182210glE.LIZ();
        }
    }

    @Override // X.InterfaceC1181990gks
    public final void LJ() {
        ECSearchViewModel eCSearchViewModelLJJI = LJJI();
        if (eCSearchViewModelLJJI != null) {
            eCSearchViewModelLJJI.f12040m = false;
        }
    }

    @Override // X.InterfaceC1181990gks
    public final boolean LJIILIIL() {
        ECSearchViewModel eCSearchViewModelLJJI = LJJI();
        if (eCSearchViewModelLJJI == null || !eCSearchViewModelLJJI.f12040m) {
            return false;
        }
        return true;
    }

    @Override // X.InterfaceC1181990gks
    public final InterfaceC1181790gkY LJIJJLI() {
        InterfaceC1174320gYV interfaceC1174320gYV = this.LIZ;
        if (interfaceC1174320gYV instanceof InterfaceC1181790gkY) {
            return (InterfaceC1181790gkY) interfaceC1174320gYV;
        }
        return null;
    }

    @Override // X.InterfaceC1181990gks
    public final InterfaceC1174800gZH LIZLLL() {
        this.LIZ.getActivity();
        C1174780gZF c1174780gZFLIZ = C2038607rx.LIZ(this.LIZ);
        if (c1174780gZFLIZ != null) {
            return c1174780gZFLIZ.b;
        }
        return null;
    }

    @Override // X.InterfaceC1181990gks
    public final void LJIIJJI() {
        ICommodityTabScrollListener iCommodityTabScrollListener;
        C1174780gZF c1174780gZFLIZ = C2038607rx.LIZ(this.LIZ);
        if (c1174780gZFLIZ != null && (iCommodityTabScrollListener = c1174780gZFLIZ.a) != null) {
            ICommodityTabScrollListener.DefaultImpls.resetTabLayout$default(iCommodityTabScrollListener, null, 1, null);
        }
    }

    @Override // X.InterfaceC1181990gks
    public final ICommodityTabScrollListener LJIILJJIL() {
        this.LIZ.getActivity();
        C1174780gZF c1174780gZFLIZ = C2038607rx.LIZ(this.LIZ);
        if (c1174780gZFLIZ != null) {
            return c1174780gZFLIZ.a;
        }
        return null;
    }

    @Override // X.InterfaceC1181990gks
    public final boolean LJIILL() {
        ECSearchContentType value;
        com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData<ECSearchContentType> nextLiveDataZk1;
        ECSearchViewModel eCSearchViewModelLJJI = LJJI();
        if (eCSearchViewModelLJJI != null && (nextLiveDataZk1 = eCSearchViewModelLJJI.Zk1()) != null) {
            value = nextLiveDataZk1.getValue();
        } else {
            value = null;
        }
        if (value == ECSearchContentType.RESULT) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC1181990gks
    public final void LJIIZILJ() {
        InterfaceC1174800gZH interfaceC1174800gZH;
        C1174780gZF c1174780gZFLIZ = C2038607rx.LIZ(this.LIZ);
        if (c1174780gZFLIZ != null && (interfaceC1174800gZH = c1174780gZFLIZ.b) != null) {
            ((C1175040gZf) interfaceC1174800gZH).LIZLLL();
        }
    }

    @Override // X.InterfaceC1181990gks
    public final InterfaceC1182210glE LJIJ() {
        this.LIZ.getActivity();
        C1174780gZF c1174780gZFLIZ = C2038607rx.LIZ(this.LIZ);
        if (c1174780gZFLIZ != null) {
            return c1174780gZFLIZ.c;
        }
        return null;
    }

    @Override // X.InterfaceC1181990gks
    public final LiveData<String> LJIJI() {
        ECSearchViewModel eCSearchViewModelLJJI = LJJI();
        if (eCSearchViewModelLJJI != null) {
            return (LiveData) eCSearchViewModelLJJI.f.getValue();
        }
        return null;
    }

    @Override // X.InterfaceC1181990gks
    public final void LJIJJ(JSONObject jSONObject) throws JSONException {
        this.LIZ.updateSearchParams(jSONObject);
    }

    public ECSearchPageHostStateProviderImpl(ECSearchFragment searchFragment) {
        Intrinsics.checkNotNullParameter(searchFragment, "searchFragment");
        this.LIZ = searchFragment;
        ECSearchBizScene eCSearchBizScene = ECSearchBizScene.HYBRID_SEARCH;
    }

    @Override // X.InterfaceC1181990gks
    public final void LJFF(SearchResultParam param) {
        Intrinsics.checkNotNullParameter(param, "param");
        ECSearchViewModel eCSearchViewModelLJJI = LJJI();
        if (eCSearchViewModelLJJI != null) {
            eCSearchViewModelLJJI.al1(param);
        }
    }

    @Override // X.InterfaceC1181990gks
    public final void LJJ(boolean z) {
        ECSearchViewModel eCSearchViewModelLJJI = LJJI();
        if (eCSearchViewModelLJJI != null) {
            eCSearchViewModelLJJI.n = z;
        }
    }

    @Override // X.InterfaceC1181990gks
    public final void LJIL(AddressComponent addressComponent) {
        LiveData liveData;
        ECSearchViewModel eCSearchViewModelLJJI = LJJI();
        if (eCSearchViewModelLJJI != null && (liveData = (LiveData) eCSearchViewModelLJJI.g.getValue()) != null) {
            liveData.setValue(addressComponent);
        }
    }

    @Override // X.InterfaceC1181990gks
    public final void LIZJ(LifecycleOwner lifecycleOwner, InterfaceC1174790gZG listener) {
        com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData<ECSearchContentType> nextLiveDataZk1;
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(listener, "listener");
        ECSearchViewModel eCSearchViewModelLJJI = LJJI();
        if (eCSearchViewModelLJJI != null && (nextLiveDataZk1 = eCSearchViewModelLJJI.Zk1()) != null) {
            nextLiveDataZk1.observe(lifecycleOwner, new C859903Hm(new ALambdaS910S0100000_26(listener, 408)));
        }
    }
}
