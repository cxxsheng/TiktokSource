package com.ss.android.ugc.aweme.discover.ui.intermediate;

import X.C0Z1B;
import X.C0Z7H;
import X.C0ZDI;
import X.C0ZF3;
import X.C1162890gG4;
import X.C1163810gHY;
import X.C1163990gHq;
import X.C1167380gNJ;
import X.C1167880gO7;
import X.C1168140gOX;
import X.C1168240gOh;
import X.C1168260gOj;
import X.C1168270gOk;
import X.C1168290gOm;
import X.C1168360gOt;
import X.C1168440gP1;
import X.C1168460gP3;
import X.C1168500gP7;
import X.C1171130gTM;
import X.C1181120gjT;
import X.C1182980gmT;
import X.C1186340grt;
import X.C623902Os;
import X.C894550YwM;
import X.InterfaceC1162530gFU;
import android.content.Context;
import android.content.res.AssetManager;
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
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.core.kit.bridge.IEvent;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment;
import com.ss.android.ugc.aweme.discover.model.ICrossDeviceSearchHistoryManager;
import com.ss.android.ugc.aweme.discover.model.ISearchHistoryManager;
import com.ss.android.ugc.aweme.discover.model.SearchHistoryManager;
import com.ss.android.ugc.aweme.discover.model.SearchIntermediateViewModel;
import com.ss.android.ugc.aweme.discover.presenter.SearchAdvanceNetRequestPresenter;
import com.ss.android.ugc.aweme.discover.settings.IntermediateSettingsHistory;
import com.ss.android.ugc.aweme.discover.settings.SearchIntermediateContainerSettingsHistory;
import com.ss.android.ugc.aweme.discover.settings.SearchIntermediateContainerSettingsMain;
import com.ss.android.ugc.aweme.experiment.LiveAudienceAvatarConfig;
import com.ss.android.ugc.aweme.framework.tab.TabFeedModel;
import com.ss.android.ugc.aweme.framework.tabfeed.TabFeedManager;
import com.ss.android.ugc.aweme.search.common.SearchEventParamsExtra;
import com.ss.android.ugc.aweme.search.mob.ISearchCommonMobParamProvider;
import com.ss.android.ugc.aweme.search.mob.SearchCommonMobParam;
import com.ss.android.ugc.aweme.search.model.PassThroughParamsHolder;
import com.ss.android.ugc.aweme.search.model.SearchEnterParam;
import com.ss.android.ugc.aweme.search.model.SearchResultParam;
import com.ss.android.ugc.aweme.search.performance.SearchPerformanceHelper;
import com.ss.android.ugc.aweme.search.utils.SearchTool;
import com.ss.android.ugc.aweme.setting.ResetAppThemeSetting;
import com.ss.android.ugc.aweme.settings.SearchLifeHistorySettings;
import com.ss.android.ugc.aweme.utils.FormatExtensionKtKt;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.ss.ugc.android.cachalot.core.CachalotContext;
import com.ss.ugc.android.cachalot.core.model.FeedModel;
import com.ss.ugc.android.cachalot.core.util.CachalotALog;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.io.TextStreamsKt;
import kotlin.jvm.internal.ALambdaS857S0100000_26;
import kotlin.jvm.internal.ALambdaS910S0100000_26;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes20.dex */
public class ContainerIntermediateFragment extends AmeBaseFragment implements InterfaceC1162530gFU, C0Z7H, ByteXGenericLifecycleObserver {
    public SearchIntermediateViewModel d;
    public ViewGroup g;
    public C0ZF3 h;
    public CachalotContext j;
    public Map<Integer, View> c = new LinkedHashMap();
    public final Lazy e = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(this, 194));
    public final Lazy f = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(this, 196));

    public String CV() {
        return LiveAudienceAvatarConfig.DEFAULT;
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/ss/android/ugc/aweme/discover/ui/intermediate/ContainerIntermediateFragment";
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "ContainerIntermediateFragment";
    }

    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
    }

    public IntermediateSettingsHistory zV() {
        return SearchIntermediateContainerSettingsHistory.LIZJ;
    }

    public Integer AV() {
        IntermediateSettingsHistory intermediateSettingsHistory = SearchIntermediateContainerSettingsHistory.LIZJ;
        if (intermediateSettingsHistory != null) {
            return intermediateSettingsHistory.LIZIZ();
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onDestroyView() {
        super.onDestroyView();
        this.c.clear();
    }

    public final SearchEnterParam xV() {
        return (SearchEnterParam) this.e.getValue();
    }

    public void EV() {
        Map<String, C0ZDI> map = C1163810gHY.LIZ;
        if (!C1162890gG4.LIZJ(getContext())) {
            BtmSDK.INSTANCE.registerBtmPageOnCreate(this, "a1128.b6573", (String) null);
        }
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onDestroy() {
        super.onDestroy();
        C0ZF3 c0zf3 = this.h;
        if (c0zf3 != null) {
            c0zf3.detach();
        }
        C1168290gOm.LIZ = null;
        EventBus.getDefault().unregister(this);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.InterfaceC1162530gFU
    public final void DB() {
        int iIntValue;
        NextLiveData<Integer> nextLiveDataTl1;
        Integer value;
        if (isViewValid()) {
            final Ref.ObjectRef objectRef = new Ref.ObjectRef();
            String str = "";
            objectRef.element = "";
            FragmentActivity activity = getActivity();
            if ((activity instanceof FragmentActivity) && activity != null) {
                TabFeedManager tabFeedManagerLIZ = C1163990gHq.LIZ(activity);
                SearchIntermediateViewModel searchIntermediateViewModel = this.d;
                if (searchIntermediateViewModel != null && (nextLiveDataTl1 = searchIntermediateViewModel.tl1()) != null && (value = nextLiveDataTl1.getValue()) != null) {
                    iIntValue = value.intValue();
                } else {
                    iIntValue = 0;
                }
                TabFeedModel tabFeedModelAl1 = tabFeedManagerLIZ.al1(iIntValue);
                T t2 = str;
                if (tabFeedModelAl1 != null) {
                    String str2 = tabFeedModelAl1.tabType;
                    t2 = str;
                    if (str2 != null) {
                        t2 = str2;
                    }
                }
                objectRef.element = t2;
            }
            CachalotContext cachalotContext = this.j;
            if (cachalotContext != null) {
                cachalotContext.LJI(new C894550YwM(new IEvent(objectRef) { // from class: X.0YzE
                    public final JSONObject LIZ;

                    @Override // com.bytedance.ies.bullet.core.kit.bridge.IEvent
                    public final String getName() {
                        return "searchTransferRefresh";
                    }

                    @Override // com.bytedance.ies.bullet.core.kit.bridge.IEvent
                    public final Object getParams() {
                        return this.LIZ;
                    }

                    {
                        String str3;
                        SearchCommonMobParam searchCommonMobParamLIZ;
                        JSONObject jSONObject = new JSONObject();
                        ISearchCommonMobParamProvider iSearchCommonMobParamProviderLIZ = C1178580gfN.LIZ.LIZ();
                        if (iSearchCommonMobParamProviderLIZ != null && (searchCommonMobParamLIZ = iSearchCommonMobParamProviderLIZ.LIZ()) != null) {
                            str3 = searchCommonMobParamLIZ.LIZIZ;
                        } else {
                            str3 = null;
                        }
                        jSONObject.put("fromTab", objectRef.element);
                        if (C1104540ejx.LIZ()) {
                            jSONObject.put("search_query", str3);
                        }
                        this.LIZ = jSONObject;
                    }
                }));
            }
        }
    }

    public FeedModel BV(SearchEnterParam searchEnterParam) {
        FeedModel feedModelLIZ = SearchIntermediateContainerSettingsMain.LIZ();
        if (feedModelLIZ == null) {
            return wV(getContext(), "intermediate/search_main_v2.json");
        }
        return feedModelLIZ;
    }

    @Override // androidx.fragment.app.Fragment
    public final void onHiddenChanged(boolean z) {
        super.onHiddenChanged(z);
        if (!z && isAdded()) {
            BtmSDK.INSTANCE.onPageShow((Fragment) this, (Boolean) null);
        }
    }

    public static boolean uV(SearchEnterParam searchEnterParam) {
        if ((searchEnterParam != null && searchEnterParam.isEntity() == 1) || C1168140gOX.LIZIZ(searchEnterParam)) {
            return true;
        }
        if (searchEnterParam != null && searchEnterParam.isChallengeHashtag() && !C1168140gOX.LIZLLL(searchEnterParam)) {
            return true;
        }
        return false;
    }

    public JSONObject vV(FeedModel feedModel) throws JSONException {
        JSONObject jSONObjectLIZ = C1168500gP7.LIZ(getActivity(), new C1168360gOt(feedModel, xV(), zV(), AV()));
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ContainerIntermediateFragment: GlobalProps = ");
        sb.append(jSONObjectLIZ);
        CachalotALog.LJ("IntermediateFragment", StringBuilderCache.release(sb));
        return jSONObjectLIZ;
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onSearchFromOOthersHomePage(C1168270gOk event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (Intrinsics.areEqual(event.LIZIZ, "history")) {
            SearchResultParam searchResultParam = new SearchResultParam();
            searchResultParam.setKeyword(event.LIZ.getWord());
            searchResultParam.setSearchFrom("search_history");
            searchResultParam.setOpenNewSearchContainer(false);
            C1182980gmT.LIZ.getClass();
            C1182980gmT.LJIIJJI(4, null, null, 0L);
            SearchIntermediateViewModel searchIntermediateViewModel = this.d;
            if (searchIntermediateViewModel != null) {
                Intrinsics.checkNotNull(searchResultParam);
                searchIntermediateViewModel.Hl1(searchResultParam);
                return;
            }
            return;
        }
        SearchIntermediateViewModel searchIntermediateViewModel2 = this.d;
        if (searchIntermediateViewModel2 != null) {
            searchIntermediateViewModel2.Ua0(event.LIZ, 0, null, null, "", null);
        }
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        FragmentActivity activity = getActivity();
        if (activity != null) {
            SearchIntermediateViewModel.Companion.getClass();
            this.d = SearchIntermediateViewModel.Companion.LIZIZ(activity);
        }
        EventBus.getDefault().register(this);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ContainerIntermediateFragment onCreate, print EnterParam: ");
        sb.append(xV());
        CachalotALog.LJ("IntermediateFragment", StringBuilderCache.release(sb));
        NextLiveData<C1167880gO7> nextLiveData = SearchAdvanceNetRequestPresenter.LIZ;
        SearchAdvanceNetRequestPresenter.LJI = System.currentTimeMillis();
        C1186340grt.LIZIZ("qqq#onCreateContainerIntermediateFragment");
        SearchEnterParam searchEnterParamXV = xV();
        if (searchEnterParamXV != null && searchEnterParamXV.isPassiveSearch()) {
            C1168460gP3 c1168460gP3 = C1168440gP1.LIZ;
            C1167380gNJ c1167380gNJ = new C1167380gNJ();
            c1167380gNJ.LIZ = 1;
            c1167380gNJ.LIZIZ = System.currentTimeMillis();
            C1168440gP1.LIZJ = c1167380gNJ;
        }
        SearchEnterParam searchEnterParamXV2 = xV();
        if (searchEnterParamXV2 != null) {
            ISearchHistoryManager iSearchHistoryManagerLJ = SearchHistoryManager.LJ(searchEnterParamXV2);
            if (iSearchHistoryManagerLJ instanceof ICrossDeviceSearchHistoryManager) {
                ((ICrossDeviceSearchHistoryManager) iSearchHistoryManagerLJ).LJIIJ();
            }
        }
        if (uV(xV())) {
            Map<String, C0ZDI> map = C1163810gHY.LIZ;
            if (!C1162890gG4.LIZJ(getContext())) {
                BtmSDK.INSTANCE.registerBtmPageOnCreate(this, "a1128.b6573", (String) null);
                return;
            }
            return;
        }
        EV();
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public void onMessageEvent(C1168240gOh event) throws JSONException {
        String str;
        int i;
        SearchEnterParam searchEnterParam;
        String extra;
        JSONObject jSONObject;
        String extra2;
        Intrinsics.checkNotNullParameter(event, "event");
        FragmentActivity activity = getActivity();
        if (activity != null && event.LJ == activity.hashCode()) {
            JSONObject jSONObject2 = event.LJFF;
            String str2 = event.LJI;
            String str3 = event.LJIILLIIL;
            if (str3 != null) {
                Lazy<PassThroughParamsHolder> lazy = PassThroughParamsHolder.LJII;
                C1168260gOj.LIZ().LIZIZ(str3);
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("[updateKeyword] params: ");
            sb.append(event.LJIILLIIL);
            C1181120gjT.LIZ("PassThrough", StringBuilderCache.release(sb));
            String str4 = event.LJIIZILJ;
            SearchEnterParam searchEnterParamXV = xV();
            if (searchEnterParamXV != null && str4 != null && str4.length() != 0) {
                try {
                    SearchEventParamsExtra searchEventParamsExtra = (SearchEventParamsExtra) GsonUtil.fromJson(str4, SearchEventParamsExtra.class);
                    C1171130gTM c1171130gTM = SearchEventParamsExtra.Companion;
                    SearchEventParamsExtra searchEventParamsExtra2 = searchEnterParamXV.getSearchEventParamsExtra();
                    c1171130gTM.getClass();
                    searchEnterParamXV.setSearchEventParamsExtra(C1171130gTM.LIZ(searchEventParamsExtra2, searchEventParamsExtra));
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.ui.int7.con34", "mergeSearchEventParamsExtra", "java/lang/Exception", ProfileManager.VERSION);
                    EnsureManager.ensureNotReachHere(e);
                }
            }
            if (Intrinsics.areEqual(event.LIZIZ, "suggest")) {
                SearchIntermediateViewModel searchIntermediateViewModel = this.d;
                if (searchIntermediateViewModel != null) {
                    searchIntermediateViewModel.Ua0(event.LIZ, 0, event.LIZLLL, jSONObject2, str2, event);
                    return;
                }
                return;
            }
            if (Intrinsics.areEqual(event.LIZIZ, "history")) {
                str = "search_history";
            } else {
                str = event.LIZJ;
            }
            if (Intrinsics.areEqual(event.LIZIZ, "history")) {
                i = 4;
            } else {
                i = 7;
            }
            SearchResultParam searchResultParam = new SearchResultParam();
            searchResultParam.setKeyword(event.LIZ.getWord());
            searchResultParam.setSearchFrom(str);
            searchResultParam.setOpenNewSearchContainer(false);
            if (jSONObject2 != null) {
                JSONObject jSONObject3 = new JSONObject();
                SearchEnterParam searchEnterParam2 = searchResultParam.getSearchEnterParam();
                if (searchEnterParam2 != null) {
                    extra2 = searchEnterParam2.getExtra();
                } else {
                    extra2 = null;
                }
                C0Z1B.LIZLLL(extra2, jSONObject3);
                C0Z1B.LJ(jSONObject3, jSONObject2, true);
                String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject3);
                Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
                SearchEnterParam searchEnterParam3 = searchResultParam.getSearchEnterParam();
                if (searchEnterParam3 != null) {
                    searchEnterParam3.setExtra(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
                }
                JSONObject jSONObject4 = new JSONObject();
                jSONObject4.put("enter_from_second", jSONObject2.optString("enter_from_second", ""));
                searchResultParam.setLynxExtra(jSONObject4);
            }
            if (Intrinsics.areEqual("ecom_search_middle_newer_area", event.LIZIZ) || Intrinsics.areEqual("guide", event.LIZIZ)) {
                searchResultParam.setClientEngineExtra(str2);
            }
            searchResultParam.targetTab = event.LIZLLL;
            searchResultParam.setSearchFrom(event.LJIIIIZZ);
            searchResultParam.setWordReason(event.LJIIIZ);
            searchResultParam.setTransEventExtra(event.LJIIJ);
            searchResultParam.setClientServerExtra(event.LJII);
            C1182980gmT.LIZ.getClass();
            C1182980gmT.LJIIJJI(i, null, null, 0L);
            try {
                if (SearchLifeHistorySettings.LIZ() && (searchEnterParam = searchResultParam.getSearchEnterParam()) != null && (extra = searchEnterParam.getExtra()) != null && (jSONObject = FormatExtensionKtKt.toJSONObject(extra)) != null) {
                    jSONObject.put("search_log_extra", event.LJIILL);
                }
                Result.m1866constructorimpl(Unit.INSTANCE);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.d.ui.int7.con34", "omee", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th));
            }
            int i2 = event.LJIJ;
            if (i2 != -1) {
                searchResultParam.setDeepThinkPre(i2);
            }
            SearchIntermediateViewModel searchIntermediateViewModel2 = this.d;
            if (searchIntermediateViewModel2 == null) {
                return;
            }
            Intrinsics.checkNotNull(searchResultParam);
            searchIntermediateViewModel2.Hl1(searchResultParam);
        }
    }

    public final FeedModel wV(Context context, String fileName) {
        Intrinsics.checkNotNullParameter(fileName, "fileName");
        if (context == null) {
            return null;
        }
        try {
            StringBuilder sb = new StringBuilder();
            AssetManager assets = context.getAssets();
            Intrinsics.checkNotNullExpressionValue(assets, "getAssets(...)");
            TextStreamsKt.forEachLine(new BufferedReader(new InputStreamReader(assets.open(fileName))), new ALambdaS910S0100000_26(sb, 95));
            return (FeedModel) GsonProtectorUtils.fromJson(GsonUtil.getGson(), sb.toString(), FeedModel.class);
        } catch (IOException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.ui.int7.con34", "gdefcon", "java/io/IOException", ProfileManager.VERSION);
            CachalotALog.LIZJ("IntermediateFragment", "read intermediate page config failed.", e);
            return null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:115:0x0266  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x0270  */
    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void onViewCreated(android.view.View r18, android.os.Bundle r19) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 630
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.discover.ui.intermediate.ContainerIntermediateFragment.onViewCreated(android.view.View, android.os.Bundle):void");
    }

    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        try {
            FragmentActivity activity = getActivity();
            Intrinsics.checkNotNull(activity);
            Object objLIZIZ = C623902Os.LIZIZ(activity.getBaseContext(), "mThemeResource");
            Intrinsics.checkNotNull(objLIZIZ, "null cannot be cast to non-null type kotlin.Int");
            int iIntValue = ((Integer) objLIZIZ).intValue();
            Object objLIZIZ2 = C623902Os.LIZIZ(getActivity(), "mThemeId");
            StringBuilder sb = StringBuilderCache.get();
            sb.append("originThemeResId= ");
            sb.append(iIntValue);
            sb.append(" , themeResIdObj= ");
            sb.append(objLIZIZ2);
            sb.append(" , context= ");
            sb.append(getContext());
            CachalotALog.LJ("IntermediateFragment", StringBuilderCache.release(sb));
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.d.ui.int7.con34", "ocv", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
        }
        try {
            CachalotALog.LJ("IntermediateFragment", "use origin inflater");
            if (viewGroup != null) {
                return SearchPerformanceHelper.LIZJ(R.layout.__res_0x7f0d2ff3, viewGroup);
            }
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d2ff3, viewGroup, false);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.ui.int7.con34", "ocv", "java/lang/Exception", ProfileManager.VERSION);
            if (SearchTool.LJIIIZ()) {
                if (ResetAppThemeSetting.INSTANCE.isEnable()) {
                    CachalotALog.LJ("IntermediateFragment", "use fixed inflater");
                    Context context = getContext();
                    if (context != null) {
                        context.setTheme(R.style.__res_0x7f1201f5);
                    }
                    return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater.cloneInContext(getContext()), R.layout.__res_0x7f0d2ff3, viewGroup, false);
                }
                return null;
            }
            CachalotALog.LJ("IntermediateFragment", "use origin inflater in cache");
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d2ff3, viewGroup, false);
        }
    }
}
