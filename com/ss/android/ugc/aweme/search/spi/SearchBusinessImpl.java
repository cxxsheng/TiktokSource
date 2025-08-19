package com.ss.android.ugc.aweme.search.spi;

import X.C018K;
import X.C0Y9S;
import X.C0YBH;
import X.C0YJ5;
import X.C0YJ7;
import X.C0YJ8;
import X.C0YWO;
import X.C0Z5S;
import X.C0ZDO;
import X.C0ZDV;
import X.C0ZIJ;
import X.C0ZIQ;
import X.C0ZJ4;
import X.C0ZJA;
import X.C1163990gHq;
import X.C1164630gIs;
import X.C1165780gKj;
import X.C1166270gLW;
import X.C1168060gOP;
import X.C1168140gOX;
import X.C1170490gSK;
import X.C1170870gSw;
import X.C1174960gZX;
import X.C1175710gak;
import X.C1175870gb0;
import X.C1177550gdi;
import X.C1178580gfN;
import X.C1182980gmT;
import X.C1183110gmg;
import X.C1186290gro;
import X.C1190960gzL;
import X.C1196550h8M;
import X.C1211500hWT;
import X.C1661240tDr;
import X.C1B0H;
import X.C219200mB;
import X.C861320Xjr;
import X.C875860YHl;
import X.C878160YQh;
import X.C886210Yiu;
import X.C889210Ynk;
import X.C898520Z6p;
import X.C899030Z8o;
import X.C900120ZCt;
import X.InterfaceC1017790cU2;
import X.InterfaceC1168100gOT;
import X.InterfaceC901590ZIk;
import android.app.Activity;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProviders;
import bolts.Task;
import com.bytedance.ies.ugc.aweme.network.IRetrofit;
import com.bytedance.keva.Keva;
import com.bytedance.retrofit2.intercept.Interceptor;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.mp4parser.iso14496.part15.SyncSampleEntry;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import com.ss.android.ugc.aweme.base.utils.ViewUtils;
import com.ss.android.ugc.aweme.commercialize.utils.SearchAdDataUtils;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.android.ugc.aweme.discover.absettings.SearchAmbientRefactorAB;
import com.ss.android.ugc.aweme.discover.absettings.SearchScreenshotBubbleMobSettings;
import com.ss.android.ugc.aweme.discover.api.SearchApi;
import com.ss.android.ugc.aweme.discover.mixfeed.DynamicPatch;
import com.ss.android.ugc.aweme.discover.mixfeed.ui.photosview.ui.SlidesPhotosView;
import com.ss.android.ugc.aweme.discover.model.globaldoodle.SearchBackgroundConfig;
import com.ss.android.ugc.aweme.discover.model.suggest.SuggestViewModel;
import com.ss.android.ugc.aweme.discover.model.tab.SearchTabJumpCenter;
import com.ss.android.ugc.aweme.discover.model.tab.SearchTabViewModel;
import com.ss.android.ugc.aweme.discover.tabguide.TabGuideHelper;
import com.ss.android.ugc.aweme.discover.ui.MultiColumnViewModel;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.framework.tab.TabFeedModel;
import com.ss.android.ugc.aweme.framework.tabfeed.TabFeedManager;
import com.ss.android.ugc.aweme.helper.AmbientBackgroundHelper;
import com.ss.android.ugc.aweme.helper.SearchApiParamsReportHelper;
import com.ss.android.ugc.aweme.helper.ambient.ResourceHolder;
import com.ss.android.ugc.aweme.helper.ambient.ScrollBackgroundManager;
import com.ss.android.ugc.aweme.helper.ambient.ScrollHeadBgHelper;
import com.ss.android.ugc.aweme.helper.ambient.TabInfo;
import com.ss.android.ugc.aweme.helper.ambient.appbar.GuideSearchAmbientHelper;
import com.ss.android.ugc.aweme.helper.ambient.appbar.IGuideSearchAmbientHelper;
import com.ss.android.ugc.aweme.search.api.business.ISearchBusinessService;
import com.ss.android.ugc.aweme.search.api.spv.model.SlidesPhotosConfig;
import com.ss.android.ugc.aweme.search.mob.ISearchCommonMobParamProvider;
import com.ss.android.ugc.aweme.search.mob.SearchResultSessionFinishMobEvent;
import com.ss.android.ugc.aweme.search.model.SearchEnterParam;
import com.ss.android.ugc.aweme.search.model.SearchResultParam;
import com.ss.android.ugc.aweme.search.op.standard.AbstractSearchRequest;
import com.ss.android.ugc.aweme.search.op.standard.SearchNiceRequestTools;
import com.ss.android.ugc.aweme.search.op.standard.SearchToken;
import com.ss.android.ugc.aweme.search.performance.SearchAsyncInflater;
import com.ss.android.ugc.aweme.search.performance.SearchPerformanceHelper;
import com.ss.android.ugc.aweme.search.tabguide.model.GuideIconInfo;
import com.ss.android.ugc.aweme.search.utils.SearchDynamicTools;
import com.ss.android.ugc.aweme.search.vm.SearchUpdateDynamicTabViewModel;
import com.ss.android.ugc.aweme.settings.SearchCustomCrashInfoSettings;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.utils.SearchResultActivityStack;
import java.util.List;
import kotlin.Lazy;
import kotlin.jvm.internal.AFLambdaS379S0000000_21;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes20.dex */
public final class SearchBusinessImpl implements ISearchBusinessService {
    public static volatile SearchBusinessImpl LIZIZ;

    public static SearchBusinessImpl LJJL() {
        if (LIZIZ == null) {
            synchronized (SearchBusinessImpl.class) {
                if (LIZIZ == null) {
                    LIZIZ = new SearchBusinessImpl();
                }
            }
        }
        return LIZIZ;
    }

    @Override // com.ss.android.ugc.aweme.search.api.business.ISearchBusinessService
    public final C878160YQh LIZ() {
        return C878160YQh.LIZ;
    }

    @Override // com.ss.android.ugc.aweme.search.api.business.ISearchBusinessService
    public final void LJII() {
        C875860YHl c875860YHl = C875860YHl.LIZ;
    }

    @Override // com.ss.android.ugc.aweme.search.api.business.ISearchBusinessService
    public final void LJIIIZ() {
    }

    @Override // com.ss.android.ugc.aweme.search.api.business.ISearchBusinessService
    public final C1196550h8M LJIJJ() {
        return C1196550h8M.a;
    }

    @Override // com.ss.android.ugc.aweme.search.api.business.ISearchBusinessService
    public final void LJJI() {
        C1178580gfN c1178580gfN = C1178580gfN.LIZ;
    }

    @Override // com.ss.android.ugc.aweme.search.api.business.ISearchBusinessService
    public final SearchResultSessionFinishMobEvent LJJIII() {
        return SearchResultSessionFinishMobEvent.LJJIFFI;
    }

    @Override // com.ss.android.ugc.aweme.search.api.business.ISearchBusinessService
    public final void LJJJJL() {
    }

    @Override // com.ss.android.ugc.aweme.search.api.business.ISearchBusinessService
    public final void LJJJLZIJ() {
        C1183110gmg c1183110gmg = C1183110gmg.LIZ;
    }

    @Override // com.ss.android.ugc.aweme.search.api.business.ISearchBusinessService
    public final C0YBH LIZJ() {
        return new C0YBH();
    }

    @Override // com.ss.android.ugc.aweme.search.api.business.ISearchBusinessService
    public final String LJIIJJI() {
        return C1166270gLW.LIZ();
    }

    @Override // com.ss.android.ugc.aweme.search.api.business.ISearchBusinessService
    public final C0Z5S LJJ() {
        return new C0Z5S();
    }

    @Override // com.ss.android.ugc.aweme.search.api.business.ISearchBusinessService
    public final boolean LJJIIZ() {
        boolean z = C219200mB.LIZ;
        return C219200mB.LIZ;
    }

    @Override // com.ss.android.ugc.aweme.search.api.business.ISearchBusinessService
    public final void LJJIL() {
        C900120ZCt.LIZ.getClass();
    }

    @Override // com.ss.android.ugc.aweme.search.api.business.ISearchBusinessService
    public final int LJJJIL() {
        int i = C018K.LIZ;
        return C018K.LIZ;
    }

    @Override // com.ss.android.ugc.aweme.search.api.business.ISearchBusinessService
    public final C0ZJ4 LJJJJJL() {
        return new C0ZJ4();
    }

    @Override // com.ss.android.ugc.aweme.search.api.business.ISearchBusinessService
    public final int LJJJJZ() {
        return C1165780gKj.LIZIZ("goods");
    }

    @Override // com.ss.android.ugc.aweme.search.api.business.ISearchBusinessService
    public final Interceptor createSearchVideoAbInterceptor() {
        return SearchApiParamsReportHelper.LIZ();
    }

    @Override // com.ss.android.ugc.aweme.search.api.business.ISearchBusinessService
    public final String getCurrentBcmChain() {
        return C1211500hWT.LIZIZ();
    }

    @Override // com.ss.android.ugc.aweme.search.api.business.ISearchBusinessService
    public final boolean isCustomCrashInfoOpen() {
        return SearchCustomCrashInfoSettings.LIZ();
    }

    @Override // com.ss.android.ugc.aweme.search.api.business.ISearchBusinessService
    public final FragmentActivity LJJIJLIJ() {
        Object objLIZ = SearchResultActivityStack.LIZ();
        if (objLIZ instanceof FragmentActivity) {
            return (FragmentActivity) objLIZ;
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.search.api.business.ISearchBusinessService
    public final IRetrofit LJJJ() {
        String str = SearchApi.LIZ;
        return (IRetrofit) SearchApi.LJFF.getValue();
    }

    @Override // com.ss.android.ugc.aweme.search.api.business.ISearchBusinessService
    public final String getTabName() {
        int iLJJIJIIJIL;
        ISearchCommonMobParamProvider iSearchCommonMobParamProviderLIZ = C1178580gfN.LIZ.LIZ();
        if (iSearchCommonMobParamProviderLIZ != null) {
            iLJJIJIIJIL = iSearchCommonMobParamProviderLIZ.LJJIJIIJIL();
        } else {
            iLJJIJIIJIL = 0;
        }
        String strLJ = C1165780gKj.LJ(iLJJIJIIJIL);
        Intrinsics.checkNotNullExpressionValue(strLJ, "getTabName(...)");
        return strLJ;
    }

    @Override // com.ss.android.ugc.aweme.search.api.business.ISearchBusinessService
    public final boolean isSearchScreenshotBubbleMobOpen() {
        if (SearchScreenshotBubbleMobSettings.INSTANCE.getEnable() && ComplianceServiceProvider.businessService().isPersonalRecommendOn()) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.search.api.business.ISearchBusinessService
    public final C889210Ynk LJIIL(Context context) {
        return new C889210Ynk(context);
    }

    @Override // com.ss.android.ugc.aweme.search.api.business.ISearchBusinessService
    public final InterfaceC1168100gOT LJIJI(Context context) {
        return C1168060gOP.LIZ(context);
    }

    @Override // com.ss.android.ugc.aweme.search.api.business.ISearchBusinessService
    public final void LJJIIJ(Uri uri) {
        SearchDynamicTools searchDynamicTools = SearchDynamicTools.LIZ;
        SearchDynamicTools.LJIIZILJ(uri);
    }

    @Override // com.ss.android.ugc.aweme.search.api.business.ISearchBusinessService
    public final boolean LJJIJIL(Context context) {
        return C0ZDO.LIZ(context);
    }

    @Override // com.ss.android.ugc.aweme.search.api.business.ISearchBusinessService
    public final C1164630gIs LJJJJZI(FragmentActivity fragmentActivity) {
        return C1168140gOX.LJIJI(fragmentActivity);
    }

    @Override // com.ss.android.ugc.aweme.search.api.business.ISearchBusinessService
    public final void clearSearchResultActivityInfo(int i) {
        C1190960gzL c1190960gzL = C1190960gzL.LIZ;
        C1190960gzL.LIZ(i);
    }

    @Override // com.ss.android.ugc.aweme.search.api.business.ISearchBusinessService
    public final JSONArray getTabGuideExitGuideIdList(boolean z) {
        return TabGuideHelper.LIZIZ(z);
    }

    @Override // com.ss.android.ugc.aweme.search.api.business.ISearchBusinessService
    public final String LIZIZ(SearchEnterParam searchEnterParam) {
        return C1168060gOP.LIZIZ(searchEnterParam).LJI();
    }

    @Override // com.ss.android.ugc.aweme.search.api.business.ISearchBusinessService
    public final <T> T LJIIZILJ(Class<T> cls) {
        return (T) SearchApi.LJ().create(cls);
    }

    @Override // com.ss.android.ugc.aweme.search.api.business.ISearchBusinessService
    public final boolean LJIJ(SearchEnterParam searchEnterParam) {
        return C1168060gOP.LIZIZ(searchEnterParam).LJIIL();
    }

    @Override // com.ss.android.ugc.aweme.search.api.business.ISearchBusinessService
    public final ScrollBackgroundManager LJJII(FragmentActivity fragmentActivity) {
        Intrinsics.checkNotNullParameter(fragmentActivity, "fragmentActivity");
        return C0ZIJ.LIZIZ(fragmentActivity);
    }

    @Override // com.ss.android.ugc.aweme.search.api.business.ISearchBusinessService
    public final MultiColumnViewModel LJJIJL(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        Lazy<Keva> lazy = MultiColumnViewModel.f9482m;
        return C886210Yiu.LIZIZ(context);
    }

    @Override // com.ss.android.ugc.aweme.search.api.business.ISearchBusinessService
    public final TabFeedManager LJJJI(FragmentActivity fragmentActivity) {
        Intrinsics.checkNotNullParameter(fragmentActivity, "fragmentActivity");
        return C1163990gHq.LIZ(fragmentActivity);
    }

    @Override // com.ss.android.ugc.aweme.search.api.business.ISearchBusinessService
    public final String LJJJJI(int i) {
        String strLJ = C1165780gKj.LJ(i);
        Intrinsics.checkNotNullExpressionValue(strLJ, "getTabName(...)");
        return strLJ;
    }

    @Override // com.ss.android.ugc.aweme.search.api.business.ISearchBusinessService
    public final NextLiveData<Integer> LJJJJIZL(FragmentActivity fragmentActivity) {
        Lazy<Keva> lazy = MultiColumnViewModel.f9482m;
        MultiColumnViewModel multiColumnViewModelLIZIZ = C886210Yiu.LIZIZ(fragmentActivity);
        if (multiColumnViewModelLIZIZ != null) {
            return multiColumnViewModelLIZIZ.c;
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.search.api.business.ISearchBusinessService
    public final InterfaceC1017790cU2 getAsyncInflater(Context context) {
        if (context != null && (context instanceof Activity)) {
            return new SearchAsyncInflater((Activity) context);
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.search.api.business.ISearchBusinessService
    public final void onTabGuideRequestStart(FragmentActivity fragmentActivity) {
        if (fragmentActivity == null) {
            return;
        }
        TabGuideHelper.LJI(C1174960gZX.LIZ(fragmentActivity));
    }

    @Override // com.ss.android.ugc.aweme.search.api.business.ISearchBusinessService
    public final void LJ(SearchResultParam searchParam) {
        Intrinsics.checkNotNullParameter(searchParam, "searchParam");
        C1182980gmT.LIZ.getClass();
        C1182980gmT.LJIIJJI(5, null, null, 0L);
    }

    @Override // com.ss.android.ugc.aweme.search.api.business.ISearchBusinessService
    public final C0ZJA LJFF(FragmentActivity fragmentActivity) {
        Intrinsics.checkNotNullParameter(fragmentActivity, "fragmentActivity");
        return (C0ZJA) ViewModelProviders.of(fragmentActivity).get(SearchUpdateDynamicTabViewModel.class);
    }

    @Override // com.ss.android.ugc.aweme.search.api.business.ISearchBusinessService
    public final void LJIILLIIL(C1175870gb0 tabInfo) {
        com.bytedance.ies.sdk.widgets.NextLiveData<C1175870gb0> nextLiveDataYk1;
        Intrinsics.checkNotNullParameter(tabInfo, "tabInfo");
        SearchTabJumpCenter.INSTANCE.getClass();
        SearchTabViewModel searchTabViewModelLIZ = SearchTabJumpCenter.LIZ();
        if (searchTabViewModelLIZ != null && (nextLiveDataYk1 = searchTabViewModelLIZ.Yk1()) != null) {
            nextLiveDataYk1.setValue(tabInfo);
        }
    }

    @Override // com.ss.android.ugc.aweme.search.api.business.ISearchBusinessService
    public final void LJIJJLI(FragmentActivity fragmentActivity) {
        if (fragmentActivity != null) {
            C1168140gOX.LJIJI(fragmentActivity);
            C1164630gIs.f.remove(Integer.valueOf(fragmentActivity.hashCode()));
        }
    }

    @Override // com.ss.android.ugc.aweme.search.api.business.ISearchBusinessService
    public final SearchResultParam LJIL(Context context) {
        Activity activity = ViewUtils.getActivity(context);
        Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
        return ((C0YWO) ViewModelProviders.of((FragmentActivity) activity).get(C0YWO.class)).a;
    }

    @Override // com.ss.android.ugc.aweme.search.api.business.ISearchBusinessService
    public final void LJJJJLI(FragmentActivity fragmentActivity) {
        Intrinsics.checkNotNullParameter(fragmentActivity, "fragmentActivity");
        ((SuggestViewModel) ViewModelProviders.of(fragmentActivity).get(SuggestViewModel.class)).Zk1();
    }

    @Override // com.ss.android.ugc.aweme.search.api.business.ISearchBusinessService
    public final SearchEnterParam LJJJZ(Context context) {
        FragmentActivity fragmentActivity;
        if (!(context instanceof FragmentActivity) || (fragmentActivity = (FragmentActivity) context) == null) {
            return null;
        }
        return ((C1164630gIs) ViewModelProviders.of(fragmentActivity).get(C1164630gIs.class)).a;
    }

    @Override // com.ss.android.ugc.aweme.search.api.business.ISearchBusinessService
    public final SearchBackgroundConfig LIZLLL(Context context) {
        FragmentActivity fragmentActivity;
        TabFeedModel tabFeedModel;
        String str = null;
        if (!(context instanceof FragmentActivity) || (fragmentActivity = (FragmentActivity) context) == null) {
            return null;
        }
        ScrollBackgroundManager scrollBackgroundManagerLIZIZ = C0ZIJ.LIZIZ(fragmentActivity);
        scrollBackgroundManagerLIZIZ.getClass();
        if (C899030Z8o.LIZ()) {
            if (SearchAmbientRefactorAB.LIZ()) {
                AmbientBackgroundHelper ambientBackgroundHelper = scrollBackgroundManagerLIZIZ.f;
                if (ambientBackgroundHelper == null) {
                    return null;
                }
                return ambientBackgroundHelper.j;
            }
            ScrollHeadBgHelper scrollHeadBgHelper = scrollBackgroundManagerLIZIZ.e;
            if (scrollHeadBgHelper == null) {
                return null;
            }
            return scrollHeadBgHelper.j;
        }
        C1177550gdi c1177550gdi = scrollBackgroundManagerLIZIZ.i;
        SearchBackgroundConfig searchBackgroundConfig = c1177550gdi.LIZJ;
        if (searchBackgroundConfig == null) {
            TabInfo tabInfo = c1177550gdi.LIZLLL;
            if (tabInfo != null && (tabFeedModel = tabInfo.LJ) != null) {
                str = tabFeedModel.tabType;
            }
            return scrollBackgroundManagerLIZIZ.Yk1(str);
        }
        return searchBackgroundConfig;
    }

    @Override // com.ss.android.ugc.aweme.search.api.business.ISearchBusinessService
    public final String LJJIIZI(int i) {
        if (i == C1165780gKj.LIZIZ) {
            return "general_search";
        }
        if (i == C1165780gKj.LIZJ) {
            return UGCMonitor.TYPE_VIDEO;
        }
        if (i == C1165780gKj.LIZLLL) {
            return "user";
        }
        if (i == C1165780gKj.LJI) {
            return "tag";
        }
        if (i == C1165780gKj.LJFF) {
            return "music";
        }
        if (i == C1165780gKj.LJ) {
            return "poi";
        }
        if (i == C1165780gKj.LJII) {
            return "ecommerce";
        }
        if (i == C1165780gKj.LJIIIIZZ) {
            return "live";
        }
        return "";
    }

    @Override // com.ss.android.ugc.aweme.search.api.business.ISearchBusinessService
    public final JSONObject LJIIJ(DynamicPatch dynamicPatch, FragmentActivity fragmentActivity) {
        SearchDynamicTools searchDynamicTools = SearchDynamicTools.LIZ;
        return SearchDynamicTools.LJ(dynamicPatch, fragmentActivity);
    }

    @Override // com.ss.android.ugc.aweme.search.api.business.ISearchBusinessService
    public final void LJIILL(int i, SearchEnterParam searchEnterParam) {
        C1190960gzL c1190960gzL = C1190960gzL.LIZ;
        C1190960gzL.LIZJ(i, searchEnterParam);
    }

    @Override // com.ss.android.ugc.aweme.search.api.business.ISearchBusinessService
    public final void LJJIIJZLJL(FragmentActivity fragmentActivity, SearchEnterParam searchEnterParam) {
        C1168140gOX.LJIJI(fragmentActivity).cl1(fragmentActivity, searchEnterParam);
    }

    @Override // com.ss.android.ugc.aweme.search.api.business.ISearchBusinessService
    public final void LJJJJLL(String str, String str2) {
        C1190960gzL c1190960gzL = C1190960gzL.LIZ;
        C1190960gzL.LIZLLL(str, str2);
    }

    @Override // com.ss.android.ugc.aweme.search.api.business.ISearchBusinessService
    public final Integer getOppositeColor(Context context, int i) {
        return C1170870gSw.LIZJ(context, i);
    }

    @Override // com.ss.android.ugc.aweme.search.api.business.ISearchBusinessService
    public final Drawable getOppositeDrawable(Context context, int i) {
        return C1170870gSw.LIZLLL(context, i);
    }

    @Override // com.ss.android.ugc.aweme.search.api.business.ISearchBusinessService
    public final Uri LJIIIIZZ(Uri uri, String str) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        SearchDynamicTools searchDynamicTools = SearchDynamicTools.LIZ;
        return SearchDynamicTools.LJIILIIL(uri, str);
    }

    @Override // com.ss.android.ugc.aweme.search.api.business.ISearchBusinessService
    public final void LJJIJIIJIL(C1B0H params, Aweme aweme) {
        Intrinsics.checkNotNullParameter(params, "params");
        SearchAdDataUtils.addLiveAdCommodityParams(params, aweme);
    }

    @Override // com.ss.android.ugc.aweme.search.api.business.ISearchBusinessService
    public final View LJJJJJ(int i, ViewGroup container) {
        Intrinsics.checkNotNullParameter(container, "container");
        return SearchPerformanceHelper.LIZJ(i, container);
    }

    @Override // com.ss.android.ugc.aweme.search.api.business.ISearchBusinessService
    public final InterfaceC901590ZIk LJJJLIIL(FragmentActivity fragmentActivity, String tabType) {
        Intrinsics.checkNotNullParameter(fragmentActivity, "fragmentActivity");
        Intrinsics.checkNotNullParameter(tabType, "tabType");
        return C0ZIQ.LIZ(fragmentActivity, tabType);
    }

    @Override // com.ss.android.ugc.aweme.search.api.business.ISearchBusinessService
    public final Task LJIILIIL(SearchToken token, AbstractSearchRequest request) {
        Intrinsics.checkNotNullParameter(token, "token");
        Intrinsics.checkNotNullParameter(request, "request");
        return SearchNiceRequestTools.LJ(token, request, null, AFLambdaS379S0000000_21.get$arr$(106));
    }

    @Override // com.ss.android.ugc.aweme.search.api.business.ISearchBusinessService
    public final void LJJIZ(FragmentActivity fragmentActivity, Object obj) {
        Intrinsics.checkNotNullParameter(fragmentActivity, "fragmentActivity");
        ((SuggestViewModel) ViewModelProviders.of(fragmentActivity).get(SuggestViewModel.class)).gl1((C0ZDV) obj);
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x003f  */
    @Override // com.ss.android.ugc.aweme.search.api.business.ISearchBusinessService
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final bolts.Task LJJJLL(com.ss.android.ugc.aweme.search.op.standard.SearchToken r8, com.ss.android.ugc.aweme.discover.model.request.BaseSearchCommodityListRequest r9) throws java.lang.IllegalArgumentException {
        /*
            r7 = this;
            java.lang.String r0 = "token"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
            java.lang.String r0 = "request"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r0)
            r5 = 0
            java.util.Map r4 = com.ss.android.ugc.aweme.search.op.standard.SearchNiceRequestTools.LIZIZ(r8, r9, r5)
            long r1 = java.lang.System.currentTimeMillis()
            boolean r0 = r9 instanceof com.ss.android.ugc.aweme.discover.model.request.ISearchCommodityListRequest
            if (r0 != 0) goto L67
            boolean r0 = r9 instanceof com.ss.android.ugc.aweme.discover.model.request.ISearchLiveCommodityRequest
            if (r0 != 0) goto L67
            boolean r0 = r9 instanceof com.ss.android.ugc.aweme.discover.model.request.ISearchCommodityChunkListRequest
            if (r0 == 0) goto L4e
            X.0Yxa r0 = com.ss.android.ugc.aweme.search.ecommerce.api.EcommerceService.LIZ
            r0.getClass()
            com.ss.android.ugc.aweme.search.ecommerce.api.EcommerceService r0 = X.C895310Yxa.LIZIZ()
            if (r0 == 0) goto L8b
            r0.LJJIIJ()
            X.0gkn r3 = X.C1181940gkn.LIZ
            java.lang.String r0 = r9.LJIIJ()
            boolean r0 = X.AnonymousClass0121.LIZ(r0)
            if (r0 == 0) goto L49
            bolts.Task r6 = r3.LIZIZ(r4)
        L3d:
            if (r6 == 0) goto L8b
            Y.AContinuationS13S0100100_12 r3 = new Y.AContinuationS13S0100100_12
            r0 = 1
            r3.<init>(r1, r4, r0)
            r6.continueWith(r3)
            return r6
        L49:
            bolts.Task r6 = r3.LIZ(r4)
            goto L3d
        L4e:
            boolean r0 = r9 instanceof com.ss.android.ugc.aweme.discover.model.request.ISearchCommodityRealTimePushRequest
            if (r0 == 0) goto L8b
            X.0Yxa r0 = com.ss.android.ugc.aweme.search.ecommerce.api.EcommerceService.LIZ
            r0.getClass()
            com.ss.android.ugc.aweme.search.ecommerce.api.EcommerceService r0 = X.C895310Yxa.LIZIZ()
            if (r0 == 0) goto L8b
            r0.LJJIIJ()
            X.0gkn r0 = X.C1181940gkn.LIZ
            bolts.Task r6 = r0.LJ(r4)
            goto L3d
        L67:
            X.0Yxa r0 = com.ss.android.ugc.aweme.search.ecommerce.api.EcommerceService.LIZ
            r0.getClass()
            com.ss.android.ugc.aweme.search.ecommerce.api.EcommerceService r0 = X.C895310Yxa.LIZIZ()
            if (r0 == 0) goto L8b
            r0.LJJIIJ()
            X.0gkn r3 = X.C1181940gkn.LIZ
            java.lang.String r0 = r9.LJIIJ()
            boolean r0 = X.AnonymousClass0121.LIZ(r0)
            if (r0 == 0) goto L86
            bolts.Task r6 = r3.LIZLLL(r4)
            goto L3d
        L86:
            bolts.Task r6 = r3.LIZJ(r4)
            goto L3d
        L8b:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.search.spi.SearchBusinessImpl.LJJJLL(com.ss.android.ugc.aweme.search.op.standard.SearchToken, com.ss.android.ugc.aweme.discover.model.request.BaseSearchCommodityListRequest):bolts.Task");
    }

    @Override // com.ss.android.ugc.aweme.search.api.business.ISearchBusinessService
    public final Integer getResourceWithTheme(Context context, int i, int i2) {
        return C1170870gSw.LJI(context, i, i2);
    }

    @Override // com.ss.android.ugc.aweme.search.api.business.ISearchBusinessService
    public final C1186290gro LJI(int i, Context context, boolean z) {
        Intrinsics.checkNotNullParameter(context, "context");
        return new C1186290gro(context, i, z);
    }

    @Override // com.ss.android.ugc.aweme.search.api.business.ISearchBusinessService
    public final Integer LJIILJJIL(int i, int i2, Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return C1170870gSw.LIZ(i, i2, context);
    }

    @Override // com.ss.android.ugc.aweme.search.api.business.ISearchBusinessService
    public final SlidesPhotosView LJJIJ(ViewGroup container, Fragment fragment, SlidesPhotosConfig config) {
        Intrinsics.checkNotNullParameter(container, "container");
        Intrinsics.checkNotNullParameter(config, "config");
        C1661240tDr c1661240tDr = new C1661240tDr();
        c1661240tDr.LIZIZ = fragment;
        c1661240tDr.LIZJ = config;
        return new SlidesPhotosView(container, c1661240tDr);
    }

    @Override // com.ss.android.ugc.aweme.search.api.business.ISearchBusinessService
    public final void LJJIFFI(FragmentActivity activity, List<Aweme> naPatchAwemeList, List<Aweme> lynxPatchAwemeList) {
        C0YJ5 c0yj5;
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(naPatchAwemeList, "naPatchAwemeList");
        Intrinsics.checkNotNullParameter(lynxPatchAwemeList, "lynxPatchAwemeList");
        C0Y9S c0y9s = ((C861320Xjr) ViewModelProviders.of(activity).get(C861320Xjr.class)).a;
        C898520Z6p c898520Z6p = new C898520Z6p();
        c898520Z6p.LIZ = lynxPatchAwemeList;
        c0y9s.LIZLLL(c898520Z6p);
        C0YJ8 c0yj8LIZ = C0YJ7.LIZ(activity);
        if (c0yj8LIZ != null && (c0yj5 = c0yj8LIZ.a) != null) {
            C898520Z6p c898520Z6p2 = new C898520Z6p();
            c898520Z6p2.LIZ = naPatchAwemeList;
            c0yj5.LIZ(c898520Z6p2);
        }
    }

    @Override // com.ss.android.ugc.aweme.search.api.business.ISearchBusinessService
    public final void LJJJJ(Fragment fragment, String str, String str2, String str3) {
        if (str != null && str.length() != 0) {
            EventBusWrapper.post(new C1175710gak(fragment, str, "click_commodity_tab_filter", str2, str3));
        }
    }

    @Override // com.ss.android.ugc.aweme.search.api.business.ISearchBusinessService
    public final void onTabGuideRequestSuccess(FragmentActivity fragmentActivity, GuideIconInfo guideIconInfo, String str, String returnType) {
        Intrinsics.checkNotNullParameter(returnType, "returnType");
        if (fragmentActivity == null) {
            return;
        }
        TabGuideHelper.LJII(guideIconInfo, str, C1174960gZX.LIZ(fragmentActivity), SyncSampleEntry.TYPE);
    }

    @Override // com.ss.android.ugc.aweme.search.api.business.ISearchBusinessService
    public final void LJJIJIIJI(Context context, SearchResultParam searchResultParam, SearchEnterParam searchEnterParam, Bundle bundle, Uri uri) throws JSONException {
        Intrinsics.checkNotNullParameter(searchResultParam, "searchResultParam");
        Intrinsics.checkNotNullParameter(searchEnterParam, "searchEnterParam");
        C1170490gSK.LIZLLL(context, searchResultParam, searchEnterParam, bundle, uri, 0L, 32);
    }

    @Override // com.ss.android.ugc.aweme.search.api.business.ISearchBusinessService
    public final IGuideSearchAmbientHelper createGuideSearchAmbientHelper(TextView textView, int i, int i2, int i3, int i4, ResourceHolder resourceHolder) {
        Intrinsics.checkNotNullParameter(textView, "textView");
        return new GuideSearchAmbientHelper(textView, i, i2, i3, i4, resourceHolder);
    }
}
