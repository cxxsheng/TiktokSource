package com.ss.android.ugc.aweme.search.common;

import X.C0K2B;
import X.C0YJD;
import X.C0Z1B;
import X.C0Z7H;
import X.C0ZF3;
import X.C1166120gLH;
import X.C1166130gLI;
import X.C1166140gLJ;
import X.C1167970gOG;
import X.C1168240gOh;
import X.C1168290gOm;
import X.C1168310gOo;
import X.C1168330gOq;
import X.C1168340gOr;
import X.C1168430gP0;
import X.C1168450gP2;
import X.C1181120gjT;
import X.C1182480glf;
import X.C895310Yxa;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.btm.api.model.PageFinder;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.search.common.bean.ECSearchParam;
import com.ss.android.ugc.aweme.search.common.utils.ECSearchContentType;
import com.ss.android.ugc.aweme.search.ecommerce.api.EcommerceService;
import com.ss.android.ugc.aweme.search.ecommerce.api.middlepage.IEcMiddlePageBffCenter;
import com.ss.android.ugc.aweme.search.ecommerce.api.middlepage.IEcMiddlePageBffManager;
import com.ss.android.ugc.aweme.search.model.SearchEnterParam;
import com.ss.android.ugc.aweme.search.model.SearchResultParam;
import com.ss.android.ugc.aweme.settings.ECSearchPredictAB;
import com.ss.android.ugc.aweme.settings.ECSearchPredictEntranceAB;
import com.ss.android.ugc.aweme.settings.SearchTabIndexRollbackSwitchSettings;
import com.ss.ugc.android.cachalot.core.CachalotContext;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.ALambdaS910S0100000_26;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes20.dex */
public final class ECSearchMiddleFragmentV2 extends AmeBaseFragment implements C0Z7H, ByteXGenericLifecycleObserver {
    public static final /* synthetic */ int k = 0;
    public Map<Integer, View> c = new LinkedHashMap();
    public ECSearchViewModel d;
    public ECSearchParam e;
    public ViewGroup f;
    public C0ZF3 g;
    public CachalotContext h;
    public IEcMiddlePageBffManager j;

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/search/common/ECSearchMiddleFragmentV2";
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "ECSearchMiddleFragmentV2";
    }

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onDestroyView() {
        super.onDestroyView();
        this.c.clear();
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onDestroy() {
        super.onDestroy();
        LinkedList<Integer> linkedList = C1168340gOr.LIZ;
        Integer numPeekLast = linkedList.peekLast();
        int iHashCode = hashCode();
        if (numPeekLast != null && numPeekLast.intValue() == iHashCode) {
            linkedList.pollLast();
        } else if (linkedList.contains(Integer.valueOf(hashCode()))) {
            linkedList.remove(Integer.valueOf(hashCode()));
        }
        C0ZF3 c0zf3 = this.g;
        if (c0zf3 != null) {
            c0zf3.detach();
        }
        C1168290gOm.LIZ = null;
        EventBus.getDefault().unregister(this);
    }

    @Override // androidx.fragment.app.Fragment
    public final void onHiddenChanged(boolean z) {
        super.onHiddenChanged(z);
        if (!z && isAdded()) {
            BtmSDK.INSTANCE.onPageShow((Fragment) this, (Boolean) null);
        }
    }

    public static C1168240gOh uV(C1167970gOG c1167970gOG) {
        return new C1168240gOh(c1167970gOG.LIZ, c1167970gOG.LIZIZ, c1167970gOG.LIZJ, c1167970gOG.LIZLLL, c1167970gOG.LJ, c1167970gOG.LJFF, c1167970gOG.LJI, c1167970gOG.LJII, c1167970gOG.LJIIIIZZ, c1167970gOG.LJIIIZ, c1167970gOG.LJIIJ, c1167970gOG.LJIIJJI, c1167970gOG.LJIIL, c1167970gOG.LJIILIIL, c1167970gOG.LJIILJJIL, c1167970gOG.LJIILL, null, null, 0, 458752);
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onMessageEvent(C1168240gOh event) throws JSONException {
        int i;
        Intrinsics.checkNotNullParameter(event, "event");
        FragmentActivity activity = getActivity();
        if (activity != null && event.LJ == activity.hashCode()) {
            if (SearchTabIndexRollbackSwitchSettings.isEcSearchHistoricalWordOneClick() && event.LJIILJJIL != hashCode()) {
                return;
            }
            if (Intrinsics.areEqual(event.LIZIZ, "suggest")) {
                SearchResultParam searchResultParamVV = vV(event);
                C1182480glf.LJI(C1182480glf.LIZ, 5, null, null, 6);
                ECSearchViewModel eCSearchViewModel = this.d;
                if (eCSearchViewModel != null) {
                    eCSearchViewModel.al1(searchResultParamVV);
                    return;
                }
                return;
            }
            SearchResultParam searchResultParamWV = wV(event);
            if (Intrinsics.areEqual(event.LIZIZ, "history")) {
                i = 4;
            } else {
                i = 7;
            }
            C1182480glf.LJI(C1182480glf.LIZ, i, null, null, 6);
            ECSearchViewModel eCSearchViewModel2 = this.d;
            if (eCSearchViewModel2 == null) {
                return;
            }
            eCSearchViewModel2.al1(searchResultParamWV);
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onPredictECSearch(C1167970gOG event) throws JSONException {
        FragmentActivity activity;
        String str;
        Intrinsics.checkNotNullParameter(event, "event");
        if (ECSearchPredictAB.isOpen() && (activity = getActivity()) != null && event.LJ == activity.hashCode()) {
            if (SearchTabIndexRollbackSwitchSettings.isEcSearchHistoricalWordOneClick() && event.LJIILJJIL != hashCode()) {
                return;
            }
            if (Intrinsics.areEqual(event.LIZIZ, "suggest")) {
                str = "recom_search";
            } else if (Intrinsics.areEqual(event.LIZIZ, "history")) {
                str = "search_history";
            } else {
                return;
            }
            if (!ECSearchPredictEntranceAB.isEntranceEnable(str)) {
                return;
            }
            if (Intrinsics.areEqual(event.LIZIZ, "suggest")) {
                SearchResultParam searchResultParamVV = vV(uV(event));
                ECSearchViewModel eCSearchViewModel = this.d;
                if (eCSearchViewModel != null) {
                    eCSearchViewModel.bl1(searchResultParamVV);
                    return;
                }
                return;
            }
            SearchResultParam searchResultParamWV = wV(uV(event));
            ECSearchViewModel eCSearchViewModel2 = this.d;
            if (eCSearchViewModel2 == null) {
                return;
            }
            eCSearchViewModel2.bl1(searchResultParamWV);
        }
    }

    public final SearchResultParam vV(C1168240gOh c1168240gOh) {
        SearchResultParam searchResultParam = new SearchResultParam();
        searchResultParam.setKeyword(c1168240gOh.LIZ.getWord());
        searchResultParam.setSearchFrom("recom_search");
        searchResultParam.setClientEngineExtra(c1168240gOh.LJI);
        Intrinsics.checkNotNull(searchResultParam);
        xV(searchResultParam, c1168240gOh.LJFF);
        searchResultParam.setSearchFrom(c1168240gOh.LJIIIIZZ);
        searchResultParam.targetTab = c1168240gOh.LIZLLL;
        String str = c1168240gOh.LJIIJJI;
        String str2 = "";
        if (str == null) {
            str = "";
        }
        searchResultParam.setSaleType(str);
        String str3 = c1168240gOh.LJIIL;
        if (str3 == null) {
            str3 = "";
        }
        searchResultParam.setSaleStyle(str3);
        String str4 = c1168240gOh.LJIILIIL;
        if (str4 == null) {
            str4 = "";
        }
        searchResultParam.setSaleTextContent(str4);
        String str5 = c1168240gOh.LJIIJ;
        if (str5 != null) {
            str2 = str5;
        }
        searchResultParam.setTransEventExtra(str2);
        return searchResultParam;
    }

    public final SearchResultParam wV(C1168240gOh c1168240gOh) throws JSONException {
        String str;
        if (Intrinsics.areEqual(c1168240gOh.LIZIZ, "history")) {
            str = "search_history";
        } else {
            str = c1168240gOh.LIZJ;
        }
        SearchResultParam searchResultParam = new SearchResultParam();
        searchResultParam.setKeyword(c1168240gOh.LIZ.getWord());
        searchResultParam.setSearchFrom(str);
        Intrinsics.checkNotNull(searchResultParam);
        xV(searchResultParam, c1168240gOh.LJFF);
        JSONObject jSONObject = c1168240gOh.LJFF;
        if (jSONObject != null) {
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("enter_from_second", jSONObject.optString("enter_from_second", ""));
            searchResultParam.setLynxExtra(jSONObject2);
        }
        if (Intrinsics.areEqual("ecom_search_middle_newer_area", c1168240gOh.LIZIZ)) {
            searchResultParam.setClientEngineExtra(c1168240gOh.LJI);
        }
        searchResultParam.targetTab = c1168240gOh.LIZLLL;
        searchResultParam.setSearchFrom(c1168240gOh.LJIIIIZZ);
        searchResultParam.setWordReason(c1168240gOh.LJIIIZ);
        searchResultParam.setTransEventExtra(c1168240gOh.LJIIJ);
        return searchResultParam;
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        String sourceBtmToken;
        IEcMiddlePageBffCenter middlePageBffCenter;
        String strLIZ;
        String sourceBtmToken2;
        NextLiveData<ECSearchContentType> nextLiveDataZk1;
        C1168430gP0 c1168430gP0 = C1168450gP2.LIZIZ;
        if (c1168430gP0 != null) {
            c1168430gP0.LJIJ = System.currentTimeMillis();
        }
        super.onCreate(bundle);
        C1168310gOo.LIZ = System.currentTimeMillis();
        C1168340gOr.LIZ.addLast(Integer.valueOf(hashCode()));
        EventBus.getDefault().register(this);
        Bundle arguments = getArguments();
        if (arguments != null && !arguments.containsKey("middle_param")) {
            return;
        }
        Object obj = requireArguments().get("middle_param");
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.ss.android.ugc.aweme.search.common.bean.ECSearchParam");
        this.e = (ECSearchParam) obj;
        C1168330gOq c1168330gOq = new C1168330gOq();
        ECSearchParam eCSearchParam = this.e;
        if (eCSearchParam == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mSearchParam");
            eCSearchParam = null;
        }
        c1168330gOq.LIZJ("author_id", eCSearchParam.getAuthorId());
        ECSearchParam eCSearchParam2 = this.e;
        if (eCSearchParam2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mSearchParam");
            eCSearchParam2 = null;
        }
        c1168330gOq.LIZJ("enter_from", eCSearchParam2.getEnterFrom());
        ECSearchParam eCSearchParam3 = this.e;
        if (eCSearchParam3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mSearchParam");
            eCSearchParam3 = null;
        }
        c1168330gOq.LIZJ("enter_from_method", eCSearchParam3.getEnterFromMethod());
        ECSearchParam eCSearchParam4 = this.e;
        if (eCSearchParam4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mSearchParam");
            eCSearchParam4 = null;
        }
        c1168330gOq.LIZJ("enter_from_second", eCSearchParam4.getEnterFromSecond());
        ECSearchParam eCSearchParam5 = this.e;
        if (eCSearchParam5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mSearchParam");
            eCSearchParam5 = null;
        }
        c1168330gOq.LIZJ("room_id", eCSearchParam5.getRoomId());
        ECSearchParam eCSearchParam6 = this.e;
        if (eCSearchParam6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mSearchParam");
            eCSearchParam6 = null;
        }
        c1168330gOq.LIZJ("group_id", eCSearchParam6.getGroupId());
        ECSearchParam eCSearchParam7 = this.e;
        if (eCSearchParam7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mSearchParam");
            eCSearchParam7 = null;
        }
        String enterGroupId = eCSearchParam7.getEnterGroupId();
        if (enterGroupId != null) {
            c1168330gOq.LIZJ("enter_group_id", enterGroupId);
        }
        ECSearchParam eCSearchParam8 = this.e;
        if (eCSearchParam8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mSearchParam");
            eCSearchParam8 = null;
        }
        c1168330gOq.LIZ(eCSearchParam8.getMobParamsExtra());
        if (getActivity() != null) {
            ECSearchViewModel eCSearchViewModelLIZ = C0YJD.LIZ(getParentFragment());
            this.d = eCSearchViewModelLIZ;
            if (eCSearchViewModelLIZ != null && (nextLiveDataZk1 = eCSearchViewModelLIZ.Zk1()) != null) {
                nextLiveDataZk1.observe(this, new C0K2B(new ALambdaS910S0100000_26(this, 394)));
            }
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ECSearchMiddleFragmentV2 onCreate, print EnterParam: ");
        ECSearchParam eCSearchParam9 = this.e;
        if (eCSearchParam9 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mSearchParam");
            eCSearchParam9 = null;
        }
        sb.append(eCSearchParam9);
        C1181120gjT.LIZLLL("SearchLog", StringBuilderCache.release(sb));
        ECSearchParam eCSearchParam10 = this.e;
        if (eCSearchParam10 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mSearchParam");
            eCSearchParam10 = null;
        }
        String enterFrom = eCSearchParam10.getEnterFrom();
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        C1166120gLH[] c1166120gLHArrLIZIZ = C1166130gLI.LIZIZ();
        int length = c1166120gLHArrLIZIZ.length;
        int i = 0;
        while (true) {
            if (i >= length) {
                break;
            }
            C1166120gLH c1166120gLH = c1166120gLHArrLIZIZ[i];
            List<String> listLIZ = c1166120gLH.LIZ();
            if (listLIZ != null && listLIZ.contains(enterFrom)) {
                C1166140gLJ c1166140gLJLIZIZ = c1166120gLH.LIZIZ();
                if (c1166140gLJLIZIZ == null || (strLIZ = c1166140gLJLIZIZ.LIZ()) == null || strLIZ.length() == 0) {
                    break;
                }
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("setBtm middle is ");
                sb2.append(strLIZ);
                CrashlyticsWrapper.log("IntermediateFragment", StringBuilderCache.release(sb2));
                BtmSDK btmSDK = BtmSDK.INSTANCE;
                ECSearchParam eCSearchParam11 = this.e;
                if (eCSearchParam11 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mSearchParam");
                    eCSearchParam11 = null;
                }
                SearchEnterParam searchEnterParam = eCSearchParam11.getSearchEnterParam();
                if (searchEnterParam != null) {
                    sourceBtmToken2 = searchEnterParam.getSourceBtmToken();
                } else {
                    sourceBtmToken2 = null;
                }
                btmSDK.registerBtmPageOnCreate(this, strLIZ, sourceBtmToken2);
            } else {
                i++;
            }
        }
        BtmSDK btmSDK2 = BtmSDK.INSTANCE;
        ECSearchParam eCSearchParam12 = this.e;
        if (eCSearchParam12 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mSearchParam");
            eCSearchParam12 = null;
        }
        SearchEnterParam searchEnterParam2 = eCSearchParam12.getSearchEnterParam();
        if (searchEnterParam2 != null) {
            sourceBtmToken = searchEnterParam2.getSourceBtmToken();
        } else {
            sourceBtmToken = null;
        }
        btmSDK2.registerBtmPageOnCreate(this, "a1128.b1925", sourceBtmToken);
        EcommerceService.LIZ.getClass();
        EcommerceService ecommerceServiceLIZIZ = C895310Yxa.LIZIZ();
        if (ecommerceServiceLIZIZ != null && (middlePageBffCenter = ecommerceServiceLIZIZ.getMiddlePageBffCenter()) != null && middlePageBffCenter.isMiddlePageBffEnable()) {
            IEcMiddlePageBffManager manager = middlePageBffCenter.get();
            if (manager == null) {
                manager = middlePageBffCenter.create();
                ECSearchParam searchParam = this.e;
                if (searchParam == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mSearchParam");
                    searchParam = null;
                }
                Intrinsics.checkNotNullParameter(searchParam, "searchParam");
                Intrinsics.checkNotNullParameter(manager, "manager");
                manager.prefetchMiddlePageBff(C1168310gOo.LIZ(null, searchParam, null));
            }
            this.j = manager;
        }
        BtmSDK btmSDK3 = BtmSDK.INSTANCE;
        PageFinder pageFinderVia = PageFinder.via((Fragment) this);
        Intrinsics.checkNotNullExpressionValue(pageFinderVia, "via(...)");
        for (Map.Entry<String, Object> entry : btmSDK3.createReportParams("a1128.b1925.c0.d0", pageFinderVia).entrySet()) {
            c1168330gOq.LIZJ(entry.getKey(), String.valueOf(entry.getValue()));
        }
        c1168330gOq.LIZLLL();
    }

    public final void xV(SearchResultParam searchResultParam, JSONObject jSONObject) {
        String extra;
        if (jSONObject != null) {
            JSONObject jSONObject2 = new JSONObject();
            ECSearchParam eCSearchParam = this.e;
            ECSearchParam eCSearchParam2 = null;
            if (eCSearchParam == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mSearchParam");
                eCSearchParam = null;
            }
            C0Z1B.LIZLLL(eCSearchParam.getExtra(), jSONObject2);
            SearchEnterParam searchEnterParam = searchResultParam.getSearchEnterParam();
            if (searchEnterParam != null) {
                extra = searchEnterParam.getExtra();
            } else {
                extra = null;
            }
            C0Z1B.LIZLLL(extra, jSONObject2);
            C0Z1B.LJ(jSONObject2, jSONObject, true);
            String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject2);
            Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
            SearchEnterParam searchEnterParam2 = searchResultParam.getSearchEnterParam();
            if (searchEnterParam2 != null) {
                searchEnterParam2.setExtra(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
            }
            ECSearchParam eCSearchParam3 = this.e;
            if (eCSearchParam3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mSearchParam");
            } else {
                eCSearchParam2 = eCSearchParam3;
            }
            eCSearchParam2.setExtra(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00e3  */
    /* JADX WARN: Type inference failed for: r10v2, types: [org.json.JSONObject] */
    /* JADX WARN: Type inference failed for: r1v95, types: [com.ss.android.ugc.aweme.search.api.business.commodity.ICommodityBusinessService] */
    /* JADX WARN: Type inference failed for: r1v97, types: [com.ss.android.ugc.aweme.search.api.business.commodity.ICommodityBusinessService] */
    /* JADX WARN: Type inference failed for: r2v42 */
    /* JADX WARN: Type inference failed for: r2v43, types: [int] */
    /* JADX WARN: Type inference failed for: r2v74 */
    /* JADX WARN: Type inference failed for: r3v17, types: [java.lang.Object, org.json.JSONObject] */
    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onViewCreated(android.view.View r16, android.os.Bundle r17) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 1230
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.search.common.ECSearchMiddleFragmentV2.onViewCreated(android.view.View, android.os.Bundle):void");
    }

    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        C1181120gjT.LIZLLL("search_plugin_res_trace", "use origin inflater");
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d2fc7, viewGroup, false);
    }
}
