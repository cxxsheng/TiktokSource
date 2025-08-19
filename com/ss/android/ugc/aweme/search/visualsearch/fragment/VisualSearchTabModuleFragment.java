package com.ss.android.ugc.aweme.search.visualsearch.fragment;

import X.C0Z2H;
import X.C0ZH3;
import X.C0ZHB;
import X.C0ZHC;
import X.C0ZHD;
import X.C0ZHG;
import X.C0ZHH;
import X.C1172020gUn;
import X.C1172030gUo;
import X.C1183200gmp;
import X.C1193120h2p;
import X.C1200490hEi;
import X.C1204000hKN;
import X.C1207920hQh;
import X.C511000JuB;
import X.C837900WnB;
import X.C891230Yr0;
import X.C894520YwJ;
import X.C896120Yyt;
import X.C896130Yyu;
import X.C896150Yyw;
import X.C897600Z3b;
import X.C901120ZGp;
import android.os.Bundle;
import android.view.View;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import com.ss.android.ugc.aweme.discover.preload.PreloadDynamicComponentAB;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.assembly.config.CardConfig;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.PageConfig;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.data.MixDataHandleModuleConfig;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.impl.StatusViewConfig;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.net.SearchRequestTrigger;
import com.ss.android.ugc.aweme.hubble.api.ab.FlatListHelperUserTransactionV2;
import com.ss.android.ugc.aweme.newhubble.ability.AbilityId;
import com.ss.android.ugc.aweme.newhubble.model.SearchData;
import com.ss.android.ugc.aweme.search.model.SearchResultParam;
import com.ss.android.ugc.aweme.search.module.OperationType;
import com.ss.android.ugc.aweme.search.visualsearch.vm.VisualSearchResultViewModel;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.ALambdaS494S0200000_21;
import kotlin.jvm.internal.ALambdaS852S0100000_21;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes15.dex */
public final class VisualSearchTabModuleFragment extends C901120ZGp {
    public static final /* synthetic */ int I = 0;
    public C896120Yyt E;
    public VisualSearchResultViewModel F;
    public final Lazy G;
    public SearchData H;

    @Override // X.C901120ZGp, com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.TabSearchModuleFeedFragment, X.C900290ZDk, com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.ModuleFeedFragment, X.C0ZHI, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/search/visualsearch/fragment/VisualSearchTabModuleFragment";
    }

    @Override // X.C901120ZGp, com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.TabSearchModuleFeedFragment, X.C900290ZDk, com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.ModuleFeedFragment, X.C0ZHI, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "VisualSearchTabModuleFragment";
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.TabSearchModuleFeedFragment, X.InterfaceC897950Z4k
    public final SearchData Ud() {
        return this.H;
    }

    @Override // X.C0ZHI, androidx.fragment.app.Fragment
    public final void onPause() throws NoSuchMethodException, SecurityException {
        super.onPause();
        C896120Yyt c896120Yyt = this.E;
        if (c896120Yyt != null) {
            c896120Yyt.Zk1(getActivity(), this, false);
        }
    }

    @Override // X.C0ZHI, androidx.fragment.app.Fragment
    public final void onResume() throws NoSuchMethodException, SecurityException {
        super.onResume();
        C896120Yyt c896120Yyt = this.E;
        if (c896120Yyt != null) {
            c896120Yyt.Zk1(getActivity(), this, true);
        }
        C896130Yyu c896130YyuLIZ = C896150Yyw.LIZ(getActivity());
        if (c896130YyuLIZ != null) {
            c896130YyuLIZ.Yk1(getActivity(), this);
        }
    }

    public VisualSearchTabModuleFragment() {
        C0Z2H c0z2h = new C0Z2H("general_vision_ai");
        c0z2h.LIZJ = "vision_general";
        c0z2h.LJFF = "vision_general";
        c0z2h.LIZLLL = "vision_general";
        C0ZH3 c0zh3 = new C0ZH3(C1183200gmp.LIZ);
        ((ArrayList) c0z2h.LIZIZ).add(new PageConfig.RegisterModuleConfig("PerformanceEvent", "", null));
        Map<String, Map<String, IModule.IFactory>> map = C0ZHH.LIZ;
        String str = c0z2h.LIZ;
        Map<String, C0ZHG> map2 = C0ZHH.LIZJ;
        LinkedHashMap linkedHashMap = (LinkedHashMap) map2;
        C0ZHG c0zhg = (C0ZHG) linkedHashMap.get(str);
        if (c0zhg == null) {
            c0zhg = new C0ZHG();
            map2.put(str, c0zhg);
        }
        c0zhg.LIZ("PerformanceEvent", c0zh3);
        CardConfig cardConfig = new CardConfig();
        cardConfig.setEnableBottomDivider(false);
        cardConfig.setEnableAmbient(false);
        c0z2h.LJIIIIZZ = cardConfig;
        c0z2h.LIZ("ViewLayoutModule", "");
        c0z2h.LIZ("feed_view", "deconstruct");
        StatusViewConfig statusViewConfig = new StatusViewConfig();
        statusViewConfig.setShouldClearData(true);
        ((ArrayList) c0z2h.LIZIZ).add(new PageConfig.RegisterModuleConfig("status_view", "general_vision_ai", null));
        String str2 = c0z2h.LIZ;
        C0ZHG c0zhg2 = (C0ZHG) linkedHashMap.get(str2);
        if (c0zhg2 == null) {
            c0zhg2 = new C0ZHG();
            map2.put(str2, c0zhg2);
        }
        c0zhg2.LIZ("status_view", statusViewConfig);
        c0z2h.LIZ("network", "general_vision_ai");
        c0z2h.LIZ("auto_play", "deconstruct");
        c0z2h.LIZ("dataRepo", "");
        c0z2h.LIZ("dataFetchModule", "");
        c0z2h.LIZ("jumpDetail", "");
        c0z2h.LIZ("CardInteract", "");
        MixDataHandleModuleConfig mixDataHandleModuleConfig = new MixDataHandleModuleConfig(Boolean.valueOf(FlatListHelperUserTransactionV2.LIZ()));
        ((ArrayList) c0z2h.LIZIZ).add(new PageConfig.RegisterModuleConfig("dataHandleModule", "general", null));
        String str3 = c0z2h.LIZ;
        C0ZHG c0zhg3 = (C0ZHG) linkedHashMap.get(str3);
        if (c0zhg3 == null) {
            c0zhg3 = new C0ZHG();
            map2.put(str3, c0zhg3);
        }
        c0zhg3.LIZ("dataHandleModule", mixDataHandleModuleConfig);
        c0z2h.LIZ("update_like", "");
        c0z2h.LIZ("VisualSearchFeelGoodV2", "");
        c0z2h.LIZ("LynxEnvModule", "");
        Map<String, Object> map3 = C894520YwJ.LIZ;
        if (C894520YwJ.LJ(c0z2h.LIZJ)) {
            c0z2h.LIZ("DynamicDocumentConfig", "");
        }
        if (PreloadDynamicComponentAB.LIZ("general") != null) {
            c0z2h.LIZ("preload_dynamic_component", "");
        }
        c0z2h.LIZ("DiscussPanel", "general");
        c0z2h.LIZ("DeleteItemModule", "");
        c0z2h.LIZ("delete_ecom_load_more", "");
        C1193120h2p c1193120h2p = new C1193120h2p(CollectionsKt__CollectionsJVMKt.listOf("/aweme/v1/search/general/vision/"), false, false, false, false, null, false, 16382);
        ((ArrayList) c0z2h.LIZIZ).add(new PageConfig.RegisterModuleConfig("SearchAiStreamRequestTrigger", "", null));
        String str4 = c0z2h.LIZ;
        C0ZHG c0zhg4 = (C0ZHG) linkedHashMap.get(str4);
        if (c0zhg4 == null) {
            c0zhg4 = new C0ZHG();
            map2.put(str4, c0zhg4);
        }
        c0zhg4.LIZ("SearchAiStreamRequestTrigger", c1193120h2p);
        c0z2h.LIZ("SearchAiSseNetwork", "");
        c0z2h.LIZ("SearchAiNetRequestModule", "");
        C0ZHB c0zhb = new C0ZHB(true);
        ((ArrayList) c0z2h.LIZIZ).add(new PageConfig.RegisterModuleConfig("SearchAiDataHolderModule", "", null));
        String str5 = c0z2h.LIZ;
        C0ZHG c0zhg5 = (C0ZHG) linkedHashMap.get(str5);
        if (c0zhg5 == null) {
            c0zhg5 = new C0ZHG();
            map2.put(str5, c0zhg5);
        }
        c0zhg5.LIZ("SearchAiDataHolderModule", c0zhb);
        c0z2h.LIZ("SearchAiSseDataHandleModule", "");
        C897600Z3b c897600Z3b = new C897600Z3b(0, false, false, 0, Integer.valueOf(R.color.__res_0x7f060114), 0, 0, 4, 4, 12, 16, true, false, 12302);
        ((ArrayList) c0z2h.LIZIZ).add(new PageConfig.RegisterModuleConfig("SearchAiCommandHandleViewModule", "", null));
        String str6 = c0z2h.LIZ;
        C0ZHG c0zhg6 = (C0ZHG) linkedHashMap.get(str6);
        if (c0zhg6 == null) {
            c0zhg6 = new C0ZHG();
            map2.put(str6, c0zhg6);
        }
        c0zhg6.LIZ("SearchAiCommandHandleViewModule", c897600Z3b);
        c0z2h.LIZ("card_fold", "");
        c0z2h.LIZ("SearchAiContainerContextModule", "");
        c0z2h.LIZ("SearchAiStateModule", "");
        c0z2h.LIZ("AiChatCardCommunicationModule", "");
        c0z2h.LIZ("card_copy", "");
        c0z2h.LIZ("SearchAiDynamicModule", "");
        OperationType operationType = OperationType.PUBLISH;
        C1207920hQh c1207920hQh = new C1207920hQh(CollectionsKt__CollectionsKt.mutableListOf(operationType, OperationType.MODIFY), CollectionsKt__CollectionsKt.mutableListOf(operationType, OperationType.DEEP_RE_ANSWER), 4);
        ((ArrayList) c0z2h.LIZIZ).add(new PageConfig.RegisterModuleConfig("AiChatOperationModule", "", null));
        String str7 = c0z2h.LIZ;
        C0ZHG c0zhg7 = (C0ZHG) linkedHashMap.get(str7);
        if (c0zhg7 == null) {
            c0zhg7 = new C0ZHG();
            map2.put(str7, c0zhg7);
        }
        c0zhg7.LIZ("AiChatOperationModule", c1207920hQh);
        c0z2h.LIZ("AiChatStreamStateModule", "");
        c0z2h.LIZ("SearchAiEntityModule", "");
        c0z2h.LIZ("AiChatConversationModule", "");
        c0z2h.LIZ("IAiChatPerformanceModule", "");
        C0ZHD c0zhd = new C0ZHD(true, 7);
        ((ArrayList) c0z2h.LIZIZ).add(new PageConfig.RegisterModuleConfig("SearchAiCopilotStateModule", "", null));
        String str8 = c0z2h.LIZ;
        C0ZHG c0zhg8 = (C0ZHG) linkedHashMap.get(str8);
        if (c0zhg8 == null) {
            c0zhg8 = new C0ZHG();
            map2.put(str8, c0zhg8);
        }
        c0zhg8.LIZ("SearchAiCopilotStateModule", c0zhd);
        C1204000hKN c1204000hKN = new C1204000hKN(true, true, true, true, true, false, false, null, "ai_query_card", null, null, null, 3808);
        ((ArrayList) c0z2h.LIZIZ).add(new PageConfig.RegisterModuleConfig("SearchAiStatusViewModule", "", null));
        String str9 = c0z2h.LIZ;
        C0ZHG c0zhg9 = (C0ZHG) linkedHashMap.get(str9);
        if (c0zhg9 == null) {
            c0zhg9 = new C0ZHG();
            map2.put(str9, c0zhg9);
        }
        c0zhg9.LIZ("SearchAiStatusViewModule", c1204000hKN);
        c0z2h.LIZ("AiCommonAbilityModule", "");
        C1200490hEi c1200490hEi = new C1200490hEi(false, true, true, true, 3);
        ((ArrayList) c0z2h.LIZIZ).add(new PageConfig.RegisterModuleConfig("SearchAiTTSModule", "", null));
        String str10 = c0z2h.LIZ;
        C0ZHG c0zhg10 = (C0ZHG) linkedHashMap.get(str10);
        if (c0zhg10 == null) {
            c0zhg10 = new C0ZHG();
            map2.put(str10, c0zhg10);
        }
        c0zhg10.LIZ("SearchAiTTSModule", c1200490hEi);
        c0z2h.LIZ("SearchAiIntegrationMobEventModule", "");
        c0z2h.LIZ("SearchAiScreenShotModule", "");
        C0ZHC c0zhc = new C0ZHC(AbilityId.VISUAL_SEARCH_ABILITY.getId());
        ((ArrayList) c0z2h.LIZIZ).add(new PageConfig.RegisterModuleConfig("SearchAiOperationConfigModule", "", null));
        String str11 = c0z2h.LIZ;
        C0ZHG c0zhg11 = (C0ZHG) linkedHashMap.get(str11);
        if (c0zhg11 == null) {
            c0zhg11 = new C0ZHG();
            map2.put(str11, c0zhg11);
        }
        c0zhg11.LIZ("SearchAiOperationConfigModule", c0zhc);
        c0z2h.LIZ("VisualSearchAudioInputAssistV2", "");
        c0z2h.LIZ("scroll_page_module", "visual_search");
        c0z2h.LIZ("hubble_load_more", "general_vision_ai");
        uV(c0z2h);
        this.G = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(this, 1029));
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.TabSearchModuleFeedFragment
    public final void AV(SearchResultParam param) {
        String str;
        Intrinsics.checkNotNullParameter(param, "param");
        super.AV(param);
        SearchResultParam searchResultParam = this.z;
        if (searchResultParam != null) {
            VisualSearchResultViewModel visualSearchResultViewModel = this.F;
            if (visualSearchResultViewModel != null) {
                str = visualSearchResultViewModel.j;
            } else {
                str = null;
            }
            searchResultParam.setSearchFrom(str);
        }
    }

    @Override // X.C901120ZGp, com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.TabSearchModuleFeedFragment, X.C900290ZDk, X.C0ZHI, androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        this.F = C837900WnB.LIZ(getActivity());
        super.onCreate(bundle);
        this.E = C891230Yr0.LIZ(this);
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.TabSearchModuleFeedFragment
    public final C1172020gUn xV(SearchRequestTrigger trigger) {
        long jCurrentTimeMillis;
        Intrinsics.checkNotNullParameter(trigger, "trigger");
        C1172030gUo c1172030gUo = new C1172030gUo(trigger);
        SearchData searchData = this.H;
        if (searchData != null) {
            jCurrentTimeMillis = searchData.getSearchSendTime();
        } else {
            jCurrentTimeMillis = System.currentTimeMillis();
        }
        c1172030gUo.LJJIJIIJIL = Long.valueOf(jCurrentTimeMillis);
        return c1172030gUo.LIZIZ();
    }

    @Override // X.C901120ZGp, com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.TabSearchModuleFeedFragment, X.C900290ZDk, X.C0ZHI, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        NextLiveData<Boolean> nextLiveDataIsSelected;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        SearchData searchData = this.H;
        if (searchData != null && (nextLiveDataIsSelected = searchData.isSelected()) != null) {
            nextLiveDataIsSelected.observe(getViewLifecycleOwner(), new C511000JuB(new ALambdaS494S0200000_21(view, this, 65)));
        }
    }
}
