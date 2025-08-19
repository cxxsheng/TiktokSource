package com.ss.android.ugc.aweme.search.common.result.request;

import X.AnonymousClass0120;
import X.C014H;
import X.C0Z9Y;
import X.C1171180gTR;
import X.C1171190gTS;
import X.C1174960gZX;
import X.C1175250ga0;
import X.C1175500gaP;
import X.C1180540giX;
import X.C1181130gjU;
import X.C1181630gkI;
import X.C1183440gnD;
import X.C537801wT;
import X.C555301zI;
import X.C898510Z6o;
import X.C898610Z6y;
import X.InterfaceC1174880gZP;
import X.InterfaceC1175240gZz;
import X.InterfaceC1181730gkS;
import X.InterfaceC1181750gkU;
import X.InterfaceC1181760gkV;
import X.InterfaceC1181790gkY;
import X.InterfaceC1181840gkd;
import X.InterfaceC1181990gks;
import Y.AConsumerS113S0100000_26;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import bolts.Task;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.Logger;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.ugc.aweme.network.ext.RxExtKt;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.mp4parser.iso14496.part15.SyncSampleEntry;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import com.ss.android.ugc.aweme.discover.commodity.absettings.ECSearchTabFilterExperimrnt;
import com.ss.android.ugc.aweme.discover.commodity.api.SearchCommodityAggregateResponse;
import com.ss.android.ugc.aweme.discover.commodity.api.v3.ECSearchCommodityResponse;
import com.ss.android.ugc.aweme.discover.commodity.helper.CommodityHasMoreTabHelper;
import com.ss.android.ugc.aweme.discover.commodity.helper.SearchDataDiffViewModel;
import com.ss.android.ugc.aweme.discover.model.QueryCorrectInfo;
import com.ss.android.ugc.aweme.discover.model.SearchAggregateCommodity;
import com.ss.android.ugc.aweme.discover.model.globaldoodle.GlobalDoodleConfig;
import com.ss.android.ugc.aweme.discover.tab.SearchCommodityTabList;
import com.ss.android.ugc.aweme.discover.tab.SearchCommodityTabResponse;
import com.ss.android.ugc.aweme.feed.model.LogPbBean;
import com.ss.android.ugc.aweme.framework.tab.TabFeedModel;
import com.ss.android.ugc.aweme.search.common.ECSearchHelper;
import com.ss.android.ugc.aweme.search.common.ECSearchResultFragment;
import com.ss.android.ugc.aweme.search.common.bean.ECSearchParam;
import com.ss.android.ugc.aweme.search.common.repo.ECSearchRequestParam;
import com.ss.android.ugc.aweme.search.common.repo.IMallSearchAPi;
import com.ss.android.ugc.aweme.search.common.repo.ISearchAPi;
import com.ss.android.ugc.aweme.search.common.repo.SearchRepo;
import com.ss.android.ugc.aweme.search.common.result.recreate.RecreateDataCache;
import com.ss.android.ugc.aweme.search.common.result.recreate.RecreateParam;
import com.ss.android.ugc.aweme.search.common.tab.guide.ECTabGuideHelper;
import com.ss.android.ugc.aweme.search.ecommerce.api.ECSearchAddressService;
import com.ss.android.ugc.aweme.search.ecommerce.api.IECSearchAddressService;
import com.ss.android.ugc.aweme.search.mob.EComSearchTabShowEvent;
import com.ss.android.ugc.aweme.search.model.SearchEnterParam;
import com.ss.android.ugc.aweme.search.model.SearchResultParam;
import com.ss.android.ugc.aweme.search.tabguide.TabGuideMobHelper;
import com.ss.android.ugc.aweme.search.tabguide.model.ExitInfo;
import com.ss.android.ugc.aweme.search.tabguide.model.GuideIconInfo;
import com.ss.android.ugc.aweme.search.tabguide.model.IconInfo;
import com.ss.android.ugc.aweme.settings.SearchCommodityTabRequestRollBackSettings;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.xiaomi.mipush.sdk.MiPushMessage;
import io.reactivex.Observable;
import io.reactivex.ObservableEmitter;
import io.reactivex.ObservableOnSubscribe;
import io.reactivex.Single;
import io.reactivex.SingleObserver;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Lazy;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.ALambdaS910S0100000_26;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes20.dex */
public final class ECSearchRequestViewModel extends C1183440gnD implements ByteXGenericLifecycleObserver {
    public static final /* synthetic */ int n = 0;
    public boolean b;
    public ECSearchRequestParam c;
    public ECSearchParam d;
    public ECSearchResultFragment e;
    public final AtomicBoolean f;
    public Disposable g;
    public final AtomicBoolean h;
    public Disposable i;
    public InterfaceC1181730gkS j;
    public InterfaceC1181840gkd k;
    public InterfaceC1181760gkV l;

    /* renamed from: m, reason: collision with root package name */
    public C1175250ga0 f12062m;

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        if (event == Lifecycle.Event.ON_DESTROY) {
            onFragmentDestroy();
        }
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    public final void onFragmentDestroy() {
        onCleared();
    }

    public final InterfaceC1181790gkY bl1() {
        InterfaceC1181990gks interfaceC1181990gksIV;
        ECSearchResultFragment eCSearchResultFragment = this.e;
        if (eCSearchResultFragment == null || (interfaceC1181990gksIV = eCSearchResultFragment.IV()) == null) {
            return null;
        }
        return interfaceC1181990gksIV.LJIJJLI();
    }

    @Override // X.C1183440gnD, com.ss.android.ugc.aweme.kiwi.viewmodel.QViewModel, androidx.lifecycle.ViewModel
    public final void onCleared() {
        super.onCleared();
        al1(1);
        al1(2);
    }

    public ECSearchRequestViewModel() {
        super(0);
        this.b = true;
        this.f = new AtomicBoolean(false);
        this.h = new AtomicBoolean(false);
    }

    public final void gl1() throws Throwable {
        SearchEnterParam searchEnterParam;
        Integer numValueOf;
        Integer numValueOf2;
        int iLJII;
        String tabType;
        final FragmentActivity activity;
        JSONArray jSONArray;
        InterfaceC1175240gZz interfaceC1175240gZzZV;
        Disposable disposable;
        C1175500gaP c1175500gaPWV;
        ECSearchResultFragment eCSearchResultFragment = this.e;
        if (eCSearchResultFragment != null && (c1175500gaPWV = eCSearchResultFragment.wV()) != null && !c1175500gaPWV.LIZ) {
            return;
        }
        ECSearchParam eCSearchParam = this.d;
        Observable<SearchCommodityTabResponse> observableSearchCommodityTabListObservable = null;
        if (eCSearchParam != null) {
            searchEnterParam = eCSearchParam.getSearchEnterParam();
        } else {
            searchEnterParam = null;
        }
        if (!CommodityHasMoreTabHelper.saasHasMoreTabs(searchEnterParam)) {
            return;
        }
        ECSearchRequestParam eCSearchRequestParam = this.c;
        if (eCSearchRequestParam == null) {
            Intrinsics.throwUninitializedPropertyAccessException("requestParam");
            eCSearchRequestParam = null;
        }
        String str = eCSearchRequestParam.searchSource;
        if (!Intrinsics.areEqual(str, "by_sort") && !Intrinsics.areEqual(str, "tab_search") && !Intrinsics.areEqual(str, "coupon_banner_search")) {
            ECSearchRequestParam eCSearchRequestParam2 = this.c;
            if (eCSearchRequestParam2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("requestParam");
                eCSearchRequestParam2 = null;
            }
            if (SearchCommodityTabRequestRollBackSettings.INSTANCE.getSaasChangeConfig()) {
                if (Intrinsics.areEqual(eCSearchRequestParam2.searchSource, "ecommerce_subtab_switch") || Intrinsics.areEqual(eCSearchRequestParam2.searchSource, "switch_tab")) {
                    return;
                }
            } else {
                SearchDataDiffViewModel searchDataDiffViewModelLIZ = C1171190gTS.LIZ(this.e);
                if (searchDataDiffViewModelLIZ != null) {
                    InterfaceC1181750gkU interfaceC1181750gkU = searchDataDiffViewModelLIZ.a;
                    if (interfaceC1181750gkU != null) {
                        iLJII = interfaceC1181750gkU.LJII();
                    } else {
                        iLJII = 0;
                    }
                    numValueOf = Integer.valueOf(iLJII);
                } else {
                    numValueOf = null;
                }
                ECSearchResultFragment eCSearchResultFragment2 = this.e;
                if (eCSearchResultFragment2 != null) {
                    numValueOf2 = Integer.valueOf(eCSearchResultFragment2.getPageIndex());
                } else {
                    numValueOf2 = null;
                }
                if (!Intrinsics.areEqual(numValueOf, numValueOf2)) {
                    return;
                }
            }
            JSONObject jSONObject = new JSONObject();
            ECSearchRequestParam eCSearchRequestParam3 = this.c;
            if (eCSearchRequestParam3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("requestParam");
                eCSearchRequestParam3 = null;
            }
            String str2 = eCSearchRequestParam3.searchChannel;
            String str3 = "";
            if (str2 == null) {
                str2 = "";
            }
            jSONObject.put("search_channel", str2);
            ECSearchRequestParam eCSearchRequestParam4 = this.c;
            if (eCSearchRequestParam4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("requestParam");
                eCSearchRequestParam4 = null;
            }
            jSONObject.put("search_source", eCSearchRequestParam4.searchSource);
            ECSearchResultFragment eCSearchResultFragment3 = this.e;
            if (eCSearchResultFragment3 != null) {
                tabType = eCSearchResultFragment3.getTabType();
            } else {
                tabType = null;
            }
            jSONObject.put("tab_type", tabType);
            ECSearchRequestParam eCSearchRequestParam5 = this.c;
            if (eCSearchRequestParam5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("requestParam");
                eCSearchRequestParam5 = null;
            }
            jSONObject.put("keyword", eCSearchRequestParam5.keyword);
            ECSearchResultFragment eCSearchResultFragment4 = this.e;
            if (eCSearchResultFragment4 != null && (activity = eCSearchResultFragment4.getActivity()) != null) {
                C1175250ga0 c1175250ga0 = this.f12062m;
                if (c1175250ga0 != null && (disposable = c1175250ga0.LIZ) != null) {
                    disposable.dispose();
                    c1175250ga0.LIZ = null;
                }
                final C1175250ga0 c1175250ga02 = new C1175250ga0();
                this.f12062m = c1175250ga02;
                final ECSearchResultFragment eCSearchResultFragment5 = this.e;
                String string = JSONObjectProtectorUtils.getString(jSONObject, "search_channel");
                String string2 = JSONObjectProtectorUtils.getString(jSONObject, "search_source");
                final String string3 = JSONObjectProtectorUtils.getString(jSONObject, "tab_type");
                final String string4 = JSONObjectProtectorUtils.getString(jSONObject, "keyword");
                String address$default = IECSearchAddressService.DefaultImpls.getAddress$default(ECSearchAddressService.INSTANCE, null, "a1128.b97426.c0.d0", "xiaodian.supermarket_pop", 1, null);
                if (address$default != null) {
                    str3 = address$default;
                }
                int iLIZ = ECSearchTabFilterExperimrnt.LIZ();
                Set<Integer> set = ECTabGuideHelper.LIZ;
                C1180540giX c1180540giXLIZ = C1174960gZX.LIZ(activity);
                if (c1180540giXLIZ != null) {
                    Map<String, List<InterfaceC1174880gZP>> map = c1180540giXLIZ.g;
                    Intrinsics.checkNotNullExpressionValue(map, "<get-currentShowGuide>(...)");
                    if (true ^ map.isEmpty()) {
                        Map<String, List<InterfaceC1174880gZP>> map2 = c1180540giXLIZ.g;
                        Intrinsics.checkNotNullExpressionValue(map2, "<get-currentShowGuide>(...)");
                        Iterator<Map.Entry<String, List<InterfaceC1174880gZP>>> it = map2.entrySet().iterator();
                        while (it.hasNext()) {
                            List<InterfaceC1174880gZP> value = it.next().getValue();
                            Intrinsics.checkNotNull(value);
                            Iterator<T> it2 = value.iterator();
                            while (it2.hasNext()) {
                                ((InterfaceC1174880gZP) it2.next()).cf("research", null);
                            }
                        }
                        c1180540giXLIZ.g.clear();
                        TabGuideMobHelper.LIZ.getClass();
                        TabGuideMobHelper.LJII();
                    }
                }
                try {
                    ECTabGuideHelper.LIZ.clear();
                    Iterator it3 = ECTabGuideHelper.LIZIZ().iterator();
                    while (it3.hasNext()) {
                        ECTabGuideHelper.LIZ.add(Integer.valueOf((int) ((Number) it3.next()).doubleValue()));
                    }
                    jSONArray = new JSONArray((Collection) ECTabGuideHelper.LIZ);
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.com.tab.gu.ect7", "gexiidli", "java/lang/Exception", ProfileManager.VERSION);
                    jSONArray = new JSONArray();
                }
                Float fLIZ = C555301zI.LIZ();
                if (eCSearchResultFragment5 != null && (interfaceC1175240gZzZV = eCSearchResultFragment5.zV()) != null) {
                    interfaceC1175240gZzZV.Te(0);
                }
                IMallSearchAPi iMallSearchAPi = SearchRepo.LIZLLL;
                if (iMallSearchAPi != null) {
                    Intrinsics.checkNotNull(string);
                    Intrinsics.checkNotNull(string2);
                    Intrinsics.checkNotNull(string3);
                    Intrinsics.checkNotNull(string4);
                    observableSearchCommodityTabListObservable = iMallSearchAPi.searchCommodityTabListObservable(string, string2, string3, str3, string4, fLIZ, jSONArray, Integer.valueOf(iLIZ));
                }
                Single.fromObservable(observableSearchCommodityTabListObservable).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new SingleObserver<SearchCommodityTabResponse>() { // from class: X.0gZy
                    @Override // io.reactivex.SingleObserver
                    public final void onSubscribe(Disposable d) {
                        Intrinsics.checkNotNullParameter(d, "d");
                        c1175250ga02.LIZ = d;
                    }

                    @Override // io.reactivex.SingleObserver
                    public final void onError(Throwable e2) {
                        InterfaceC1175240gZz interfaceC1175240gZzZV2;
                        InterfaceC1175240gZz interfaceC1175240gZzZV3;
                        Intrinsics.checkNotNullParameter(e2, "e");
                        ECSearchResultFragment eCSearchResultFragment6 = eCSearchResultFragment5;
                        if (eCSearchResultFragment6 != null && (interfaceC1175240gZzZV3 = eCSearchResultFragment6.zV()) != null) {
                            interfaceC1175240gZzZV3.Te(2);
                        }
                        ECSearchResultFragment eCSearchResultFragment7 = eCSearchResultFragment5;
                        if (eCSearchResultFragment7 != null && (interfaceC1175240gZzZV2 = eCSearchResultFragment7.zV()) != null) {
                            interfaceC1175240gZzZV2.Oc();
                        }
                    }

                    @Override // io.reactivex.SingleObserver
                    public final void onSuccess(SearchCommodityTabResponse searchCommodityTabResponse) {
                        Integer numValueOf3;
                        GuideIconInfo guideIconInfo;
                        boolean zBooleanValue;
                        Boolean boolMc;
                        List<TabFeedModel> listEmptyList;
                        String strLIZIZ;
                        String imprId;
                        String string5;
                        InterfaceC1175240gZz interfaceC1175240gZzZV2;
                        InterfaceC1175240gZz interfaceC1175240gZzZV3;
                        Boolean boolLIZJ;
                        InterfaceC1175240gZz interfaceC1175240gZzZV4;
                        Boolean boolLIZ;
                        InterfaceC1175240gZz interfaceC1175240gZzZV5;
                        List<TabFeedModel> listLIZLLL;
                        SearchCommodityTabResponse searchCommodityTabResponse2 = searchCommodityTabResponse;
                        Intrinsics.checkNotNullParameter(searchCommodityTabResponse2, "searchCommodityTabResponse");
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("tab 请求成功 ");
                        SearchCommodityTabList searchCommodityTabListLJJLJLI = searchCommodityTabResponse2.LJJLJLI();
                        if (searchCommodityTabListLJJLJLI != null && (listLIZLLL = searchCommodityTabListLJJLJLI.LIZLLL()) != null) {
                            numValueOf3 = Integer.valueOf(listLIZLLL.size());
                        } else {
                            numValueOf3 = null;
                        }
                        sb.append(numValueOf3);
                        StringBuilderCache.release(sb);
                        ECSearchResultFragment eCSearchResultFragment6 = eCSearchResultFragment5;
                        if (eCSearchResultFragment6 != null && (interfaceC1175240gZzZV5 = eCSearchResultFragment6.zV()) != null) {
                            interfaceC1175240gZzZV5.Te(1);
                        }
                        Set<Integer> set2 = ECTabGuideHelper.LIZ;
                        SearchCommodityTabList searchCommodityTabListLJJLJLI2 = searchCommodityTabResponse2.LJJLJLI();
                        if (searchCommodityTabListLJJLJLI2 != null) {
                            guideIconInfo = searchCommodityTabListLJJLJLI2.getGuideIconInfo();
                        } else {
                            guideIconInfo = null;
                        }
                        String str4 = string4;
                        C1180540giX c1180540giXLIZ2 = C1174960gZX.LIZ(activity);
                        int i = 0;
                        zBooleanValue = false;
                        boolean zBooleanValue2 = false;
                        if (c1180540giXLIZ2 != null && guideIconInfo != null) {
                            ExitInfo globalExitInfo = guideIconInfo.getGlobalExitInfo();
                            if (globalExitInfo != null) {
                                globalExitInfo.setGlobal(true);
                                c1180540giXLIZ2.d = globalExitInfo;
                            } else {
                                c1180540giXLIZ2.d = null;
                            }
                            c1180540giXLIZ2.c = guideIconInfo.getBubbleStyleType();
                            c1180540giXLIZ2.b = System.currentTimeMillis();
                            c1180540giXLIZ2.a = 0;
                            TabGuideMobHelper tabGuideMobHelper = TabGuideMobHelper.LIZ;
                            List<IconInfo> iconList = guideIconInfo.getIconList();
                            tabGuideMobHelper.getClass();
                            TabGuideMobHelper.LJI(str4, SyncSampleEntry.TYPE, iconList);
                        }
                        SearchCommodityTabList searchCommodityTabListLJJLJLI3 = searchCommodityTabResponse2.LJJLJLI();
                        if (searchCommodityTabListLJJLJLI3 != null && (boolLIZ = searchCommodityTabListLJJLJLI3.LIZ()) != null) {
                            zBooleanValue = boolLIZ.booleanValue();
                        } else {
                            zBooleanValue = false;
                        }
                        ECSearchResultFragment eCSearchResultFragment7 = eCSearchResultFragment5;
                        if (eCSearchResultFragment7 != null && (interfaceC1175240gZzZV4 = eCSearchResultFragment7.zV()) != null) {
                            String str5 = string3;
                            Intrinsics.checkNotNull(str5);
                            boolMc = interfaceC1175240gZzZV4.Mc(str5);
                        } else {
                            boolMc = null;
                        }
                        if (Intrinsics.areEqual(boolMc, Boolean.FALSE) && !zBooleanValue) {
                            ECSearchResultFragment eCSearchResultFragment8 = eCSearchResultFragment5;
                            if (eCSearchResultFragment8 != null && (interfaceC1175240gZzZV3 = eCSearchResultFragment8.zV()) != null) {
                                SearchCommodityTabList searchCommodityTabListLJJLJLI4 = searchCommodityTabResponse2.LJJLJLI();
                                if (searchCommodityTabListLJJLJLI4 != null && (boolLIZJ = searchCommodityTabListLJJLJLI4.LIZJ()) != null) {
                                    zBooleanValue2 = boolLIZJ.booleanValue();
                                }
                                interfaceC1175240gZzZV3.Qc(zBooleanValue2);
                                return;
                            }
                            return;
                        }
                        SearchCommodityTabList searchCommodityTabListLJJLJLI5 = searchCommodityTabResponse2.LJJLJLI();
                        if (searchCommodityTabListLJJLJLI5 == null || (listEmptyList = searchCommodityTabListLJJLJLI5.LIZLLL()) == null) {
                            listEmptyList = CollectionsKt__CollectionsKt.emptyList();
                        }
                        ECSearchResultFragment eCSearchResultFragment9 = eCSearchResultFragment5;
                        if (eCSearchResultFragment9 != null && (interfaceC1175240gZzZV2 = eCSearchResultFragment9.zV()) != null) {
                            interfaceC1175240gZzZV2.Pc(listEmptyList, searchCommodityTabResponse2);
                        }
                        C1175250ga0 c1175250ga03 = c1175250ga02;
                        String str6 = string4;
                        Intrinsics.checkNotNull(str6);
                        SearchCommodityTabList searchCommodityTabListLJJLJLI6 = searchCommodityTabResponse2.LJJLJLI();
                        if (searchCommodityTabListLJJLJLI6 != null) {
                            strLIZIZ = searchCommodityTabListLJJLJLI6.LIZIZ();
                        } else {
                            strLIZIZ = null;
                        }
                        LogPbBean logPb = searchCommodityTabResponse2.getLogPb();
                        if (logPb != null) {
                            imprId = logPb.getImprId();
                        } else {
                            imprId = null;
                        }
                        c1175250ga03.getClass();
                        for (Object obj : listEmptyList) {
                            int i2 = i + 1;
                            if (i < 0) {
                                CollectionsKt__CollectionsKt.throwIndexOverflow();
                            }
                            TabFeedModel tabFeedModel = (TabFeedModel) obj;
                            EComSearchTabShowEvent eComSearchTabShowEvent = new EComSearchTabShowEvent();
                            eComSearchTabShowEvent.LJJI("tab_name", tabFeedModel.tabName);
                            eComSearchTabShowEvent.LJJI("tab_type", tabFeedModel.tabType);
                            eComSearchTabShowEvent.LJJI("tab_position", String.valueOf(i));
                            Map<String, String> map3 = tabFeedModel.extra;
                            if (map3 != null) {
                                string5 = map3.toString();
                            } else {
                                string5 = null;
                            }
                            eComSearchTabShowEvent.LJJI(MiPushMessage.KEY_EXTRA, string5);
                            eComSearchTabShowEvent.LJJI("origin_tab_list", strLIZIZ);
                            eComSearchTabShowEvent.LJJLIIIJ(imprId);
                            eComSearchTabShowEvent.LJJZ(str6);
                            eComSearchTabShowEvent.post();
                            i = i2;
                        }
                    }
                });
            }
        }
    }

    public final void al1(int i) {
        if (i != 1) {
            if (i == 2) {
                Disposable disposable = this.i;
                if (disposable != null && !disposable.isDisposed()) {
                    Disposable disposable2 = this.i;
                    if (disposable2 != null) {
                        disposable2.dispose();
                    }
                    this.i = null;
                }
                this.h.set(false);
                return;
            }
            return;
        }
        Disposable disposable3 = this.g;
        if (disposable3 != null && !disposable3.isDisposed()) {
            Disposable disposable4 = this.g;
            if (disposable4 != null) {
                disposable4.dispose();
            }
            this.g = null;
        }
        this.f.set(false);
    }

    public final void el1(RecreateParam recreateParam) {
        String tabType;
        String tabType2;
        final int pageHashCode;
        String tabType3;
        String tabType4;
        ECSearchResultFragment eCSearchResultFragment = this.e;
        if (eCSearchResultFragment != null) {
            tabType = eCSearchResultFragment.getTabType();
        } else {
            tabType = null;
        }
        if (recreateParam != null) {
            tabType2 = recreateParam.getTabType();
        } else {
            tabType2 = null;
        }
        if (!Intrinsics.areEqual(tabType, tabType2)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("recreate page failed, targetTab = ");
            if (recreateParam != null) {
                tabType3 = recreateParam.getTabType();
            } else {
                tabType3 = null;
            }
            sb.append(tabType3);
            sb.append(", currentTab = ");
            ECSearchResultFragment eCSearchResultFragment2 = this.e;
            if (eCSearchResultFragment2 != null) {
                tabType4 = eCSearchResultFragment2.getTabType();
            } else {
                tabType4 = null;
            }
            sb.append(tabType4);
            Logger.e("ECSearchRequest", StringBuilderCache.release(sb));
            fl1(1, null);
            return;
        }
        Lazy lazy = RecreateDataCache.LIZ;
        if (recreateParam != null) {
            pageHashCode = recreateParam.getPageHashCode();
        } else {
            pageHashCode = 0;
        }
        Observable observableCreate = Observable.create(new ObservableOnSubscribe() { // from class: X.0glP
            @Override // io.reactivex.ObservableOnSubscribe
            public final void subscribe(ObservableEmitter<SearchCommodityAggregateResponse> it) {
                Integer numValueOf;
                List<SearchAggregateCommodity> items;
                Intrinsics.checkNotNullParameter(it, "it");
                String string = RecreateDataCache.LIZ().getString(RecreateDataCache.LIZIZ(pageHashCode), "");
                if (pageHashCode != 0 && string != null && string.length() != 0) {
                    try {
                        SearchCommodityAggregateResponse searchCommodityAggregateResponse = (SearchCommodityAggregateResponse) GsonUtil.getGson().fromJson(string, SearchCommodityAggregateResponse.class);
                        StringBuilder sb2 = new StringBuilder("recreate response size = ");
                        if (searchCommodityAggregateResponse == null || (items = searchCommodityAggregateResponse.getItems()) == null) {
                            numValueOf = null;
                        } else {
                            numValueOf = Integer.valueOf(items.size());
                        }
                        sb2.append(numValueOf);
                        Logger.d("ECSearchRequest", sb2.toString());
                        if (searchCommodityAggregateResponse != null) {
                            it.onNext(searchCommodityAggregateResponse);
                        } else {
                            it.onError(new RuntimeException("json parse error"));
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.com.res.recreate.RecreateDataCache$getRecreateData$1", "sub1", "java/lang/Exception", ProfileManager.VERSION);
                        it.onError(e);
                    }
                } else {
                    it.onError(new RuntimeException("hashcode 0 or cache response json null"));
                }
                it.onComplete();
            }
        });
        Intrinsics.checkNotNullExpressionValue(observableCreate, "create(...)");
        RxExtKt.LIZ(observableCreate).subscribe(new AConsumerS113S0100000_26(new ALambdaS910S0100000_26(this, 410), 32), new AConsumerS113S0100000_26(new ALambdaS910S0100000_26(this, 411), 32));
    }

    /* JADX WARN: Removed duplicated region for block: B:108:0x016b  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x0171  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void Yk1(int r14) {
        /*
            Method dump skipped, instructions count: 371
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.search.common.result.request.ECSearchRequestViewModel.Yk1(int):void");
    }

    public final Map<String, Object> Zk1(int i, String str) {
        Yk1(i);
        float f = C1181630gkI.LIZ;
        ECSearchRequestParam eCSearchRequestParam = this.c;
        String tabType = null;
        if (eCSearchRequestParam == null) {
            Intrinsics.throwUninitializedPropertyAccessException("requestParam");
            eCSearchRequestParam = null;
        }
        ECSearchResultFragment eCSearchResultFragment = this.e;
        if (eCSearchResultFragment != null) {
            tabType = eCSearchResultFragment.getTabType();
        }
        ECSearchHelper eCSearchHelper = ECSearchHelper.LIZ;
        ECSearchParam eCSearchParam = this.d;
        eCSearchHelper.getClass();
        return C1181630gkI.LIZ(eCSearchRequestParam, i, str, tabType, ECSearchHelper.LJ(eCSearchParam), false, 32);
    }

    public final void cl1(final SearchCommodityAggregateResponse searchCommodityAggregateResponse, SearchResultParam searchResultParam) {
        String imprId;
        Integer numValueOf;
        String tabType;
        String imprId2;
        int iHashCode;
        ECSearchResultFragment eCSearchResultFragment;
        C1175500gaP c1175500gaPWV;
        final int iLJIIJ;
        final String tabType2;
        InterfaceC1181990gks interfaceC1181990gksIV;
        ECSearchHelper.LIZ.getClass();
        int i = 0;
        ECSearchRequestParam eCSearchRequestParam = null;
        if (!ECSearchHelper.LIZLLL(searchResultParam) && (eCSearchResultFragment = this.e) != null && (c1175500gaPWV = eCSearchResultFragment.wV()) != null && c1175500gaPWV.LIZJ) {
            Lazy lazy = RecreateDataCache.LIZ;
            ECSearchResultFragment eCSearchResultFragment2 = this.e;
            if (eCSearchResultFragment2 != null && (interfaceC1181990gksIV = eCSearchResultFragment2.IV()) != null) {
                iLJIIJ = interfaceC1181990gksIV.LJIIJ();
            } else {
                iLJIIJ = 0;
            }
            ECSearchResultFragment eCSearchResultFragment3 = this.e;
            if (eCSearchResultFragment3 != null) {
                tabType2 = eCSearchResultFragment3.getTabType();
            } else {
                tabType2 = null;
            }
            if (C014H.LIZIZ() && iLJIIJ != 0 && tabType2 != null && searchCommodityAggregateResponse != null) {
                Task.callInBackground(new Callable() { // from class: X.0gjD
                    @Override // java.util.concurrent.Callable
                    public final Object call() {
                        Object objCreateFailure;
                        Integer numValueOf2;
                        int i2 = iLJIIJ;
                        SearchCommodityAggregateResponse searchCommodityAggregateResponse2 = searchCommodityAggregateResponse;
                        String str = tabType2;
                        try {
                            StringBuilder sb = new StringBuilder("cache response item size= ");
                            List<SearchAggregateCommodity> items = searchCommodityAggregateResponse2.getItems();
                            if (items != null) {
                                numValueOf2 = Integer.valueOf(items.size());
                            } else {
                                numValueOf2 = null;
                            }
                            sb.append(numValueOf2);
                            Logger.d("ECSearchRequest", sb.toString());
                            searchCommodityAggregateResponse2.getRequestInfo().reqContext = null;
                            RecreateDataCache.LIZ().storeString(RecreateDataCache.LIZIZ(i2), GsonUtil.getGson().toJson(searchCommodityAggregateResponse2));
                            Keva kevaLIZ = RecreateDataCache.LIZ();
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append(i2);
                            sb2.append("_tab_type");
                            kevaLIZ.storeString(StringBuilderCache.release(sb2), str);
                            RecreateDataCache.LIZ().storeInt("response_count", RecreateDataCache.LIZ().getInt("response_count", 0) + 1);
                            objCreateFailure = Unit.INSTANCE;
                            Result.m1866constructorimpl(objCreateFailure);
                        } catch (Throwable th) {
                            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.sea.com.res.recreate.RecreateDataCache$savePageData$1", "call-xLWZpok", "java/lang/Throwable", ProfileManager.VERSION);
                            objCreateFailure = ResultKt.createFailure(th);
                            Result.m1866constructorimpl(objCreateFailure);
                        }
                        return Result.m1865boximpl(objCreateFailure);
                    }
                });
            }
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("refresh response returned, new cursor = ");
        sb.append(searchCommodityAggregateResponse.getCursor());
        sb.append(", hasMore = ");
        sb.append(searchCommodityAggregateResponse.getHasMore());
        sb.append(", new searchID = ");
        LogPbBean logPb = searchCommodityAggregateResponse.getLogPb();
        if (logPb != null) {
            imprId = logPb.getImprId();
        } else {
            imprId = null;
        }
        sb.append(imprId);
        sb.append(" shownCount = ");
        GlobalDoodleConfig globalDoodleConfig = searchCommodityAggregateResponse.getGlobalDoodleConfig();
        if (globalDoodleConfig != null) {
            numValueOf = Integer.valueOf(globalDoodleConfig.shownCount);
        } else {
            numValueOf = null;
        }
        sb.append(numValueOf);
        sb.append(" current thread = ");
        sb.append(ThreadMethodProxy.currentThread().getName());
        Logger.d("ECSearchRequest", StringBuilderCache.release(sb));
        LogPbBean logPb2 = searchCommodityAggregateResponse.getLogPb();
        if (logPb2 != null && (imprId2 = logPb2.getImprId()) != null) {
            if (C1171190gTS.LIZ(this.e) != null) {
                if (C537801wT.LIZ()) {
                    new NextLiveData().setValue(imprId2);
                } else {
                    new NextLiveData().postValue(imprId2);
                }
                String searchId = C1171180gTR.LJFF;
                Intrinsics.checkNotNullParameter(searchId, "searchId");
                if (C537801wT.LIZ()) {
                    new NextLiveData().setValue(searchId);
                } else {
                    new NextLiveData().postValue(searchId);
                }
            }
            ECSearchResultFragment eCSearchResultFragment4 = this.e;
            if (eCSearchResultFragment4 != null) {
                iHashCode = eCSearchResultFragment4.hashCode();
            } else {
                iHashCode = 0;
            }
            C1171180gTR.LIZJ(iHashCode, imprId2);
            QueryCorrectInfo queryCorrectInfo = searchCommodityAggregateResponse.getQueryCorrectInfo();
            if (queryCorrectInfo != null) {
                queryCorrectInfo.setRequestId(imprId2);
            }
            QueryCorrectInfo queryCorrectInfo2 = searchCommodityAggregateResponse.getQueryCorrectInfo();
            if (queryCorrectInfo2 != null) {
                queryCorrectInfo2.setSearchId(imprId2);
            }
        }
        ECSearchRequestParam eCSearchRequestParam2 = this.c;
        if (eCSearchRequestParam2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("requestParam");
            eCSearchRequestParam2 = null;
        }
        ECSearchResultFragment eCSearchResultFragment5 = this.e;
        if (eCSearchResultFragment5 != null) {
            tabType = eCSearchResultFragment5.getTabType();
        } else {
            tabType = null;
        }
        C0Z9Y.LIZ(eCSearchRequestParam2, tabType, searchCommodityAggregateResponse, this.e);
        ECSearchRequestParam eCSearchRequestParam3 = this.c;
        if (eCSearchRequestParam3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("requestParam");
            eCSearchRequestParam3 = null;
        }
        eCSearchRequestParam3.cursor = searchCommodityAggregateResponse.getCursor();
        ECSearchRequestParam eCSearchRequestParam4 = this.c;
        if (eCSearchRequestParam4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("requestParam");
            eCSearchRequestParam4 = null;
        }
        eCSearchRequestParam4.setHasMore(searchCommodityAggregateResponse.getHasMore());
        ECSearchRequestParam eCSearchRequestParam5 = this.c;
        if (eCSearchRequestParam5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("requestParam");
        } else {
            eCSearchRequestParam = eCSearchRequestParam5;
        }
        GlobalDoodleConfig globalDoodleConfig2 = searchCommodityAggregateResponse.getGlobalDoodleConfig();
        if (globalDoodleConfig2 != null) {
            i = globalDoodleConfig2.shownCount;
        }
        eCSearchRequestParam.shownCount = i;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:140:0x0247  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x0250  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x016e  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0179  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void fl1(int r10, java.lang.Integer r11) {
        /*
            Method dump skipped, instructions count: 661
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.search.common.result.request.ECSearchRequestViewModel.fl1(int, java.lang.Integer):void");
    }

    public final Observable dl1(int i, Integer num, String str) throws Throwable {
        Observable<SearchCommodityAggregateResponse> observableSearchObservable;
        Observable<ECSearchCommodityResponse> observableSearchObservableV3;
        String tabType;
        Observable<C898510Z6o> observableError;
        Observable<SearchCommodityAggregateResponse> observableSearchObservable2;
        ECSearchHelper eCSearchHelper = ECSearchHelper.LIZ;
        ECSearchParam eCSearchParam = this.d;
        eCSearchHelper.getClass();
        boolean zLIZ = true;
        if (ECSearchHelper.LJ(eCSearchParam)) {
            InterfaceC1181730gkS interfaceC1181730gkS = this.j;
            if (interfaceC1181730gkS != null) {
                interfaceC1181730gkS.LIZJ();
            }
            Map<String, Object> params = Zk1(i, str);
            Intrinsics.checkNotNullParameter(params, "params");
            if (C898610Z6y.LIZ() && C898610Z6y.LIZ) {
                String str2 = C898610Z6y.LIZJ;
                if (str2 != null) {
                    params.put("enter_from", str2);
                }
                String str3 = C898610Z6y.LIZIZ;
                String str4 = "";
                if (str3 == null) {
                    str3 = "";
                }
                params.put("search_channel", str3);
                String str5 = C898610Z6y.LIZLLL;
                if (str5 != null) {
                    str4 = str5;
                }
                params.put("search_id", str4);
                if (!C898610Z6y.LJFF) {
                    params.put("cursor", 0);
                    C898610Z6y.LJFF = true;
                }
            }
            InterfaceC1181730gkS interfaceC1181730gkS2 = this.j;
            if (interfaceC1181730gkS2 != null) {
                interfaceC1181730gkS2.LIZIZ();
            }
            ISearchAPi iSearchAPi = SearchRepo.LIZIZ;
            if (iSearchAPi == null || (observableSearchObservable2 = iSearchAPi.searchObservable(params, new LinkedHashMap())) == null) {
                Observable observableError2 = Observable.error(new Throwable("network error"));
                Intrinsics.checkNotNullExpressionValue(observableError2, "error(...)");
                return observableError2;
            }
            return observableSearchObservable2;
        }
        if (i == 0) {
            gl1();
        }
        InterfaceC1181730gkS interfaceC1181730gkS3 = this.j;
        if (interfaceC1181730gkS3 != null) {
            interfaceC1181730gkS3.LIZJ();
        }
        Map<String, Object> mapZk1 = Zk1(i, str);
        if (num != null) {
            mapZk1.put("count", Integer.valueOf(num.intValue()));
        }
        InterfaceC1181730gkS interfaceC1181730gkS4 = this.j;
        if (interfaceC1181730gkS4 != null) {
            interfaceC1181730gkS4.LIZIZ();
        }
        ECSearchResultFragment eCSearchResultFragment = this.e;
        if (eCSearchResultFragment != null && (tabType = eCSearchResultFragment.getTabType()) != null && tabType.equals("shop")) {
            IMallSearchAPi iMallSearchAPi = SearchRepo.LIZLLL;
            if (iMallSearchAPi == null || (observableError = iMallSearchAPi.searchShopObservable(mapZk1, new LinkedHashMap())) == null) {
                observableError = Observable.error(new Throwable("network error"));
                Intrinsics.checkNotNullExpressionValue(observableError, "error(...)");
            }
            return ECSearchHelper.LIZ(observableError);
        }
        String strValueOf = String.valueOf(mapZk1.get("search_channel"));
        String strValueOf2 = String.valueOf(mapZk1.get("enter_from"));
        if (i > 0) {
            if (!AnonymousClass0120.LIZ(strValueOf2, strValueOf) || ABManager.getInstance().getIntValue(true, "ec_search_load_more_v3", 31744, 1) != 1) {
                zLIZ = false;
            }
        } else {
            zLIZ = AnonymousClass0120.LIZ(strValueOf2, strValueOf);
        }
        if (zLIZ) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("cursor = ");
            sb.append(i);
            sb.append(", channel = ");
            sb.append(strValueOf);
            sb.append(" use searchObservableV3");
            C1181130gjU.LIZJ("ECSearchRequest", StringBuilderCache.release(sb));
            IMallSearchAPi iMallSearchAPi2 = SearchRepo.LIZLLL;
            if (iMallSearchAPi2 == null || (observableSearchObservableV3 = iMallSearchAPi2.searchObservableV3(mapZk1, new LinkedHashMap())) == null) {
                Observable observableError3 = Observable.error(new Throwable("network error"));
                Intrinsics.checkNotNullExpressionValue(observableError3, "error(...)");
                return observableError3;
            }
            return observableSearchObservableV3;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("cursor = ");
        sb2.append(i);
        sb2.append(", channel = ");
        sb2.append(strValueOf);
        sb2.append(" use searchObservable");
        C1181130gjU.LIZJ("ECSearchRequest", StringBuilderCache.release(sb2));
        IMallSearchAPi iMallSearchAPi3 = SearchRepo.LIZLLL;
        if (iMallSearchAPi3 != null && (observableSearchObservable = iMallSearchAPi3.searchObservable(mapZk1, new LinkedHashMap())) != null) {
            return observableSearchObservable;
        }
        Observable observableError4 = Observable.error(new Throwable("network error"));
        Intrinsics.checkNotNullExpressionValue(observableError4, "error(...)");
        return observableError4;
    }
}
