package com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.ui;

import X.AnonymousClass0338;
import X.C0NID;
import X.C0Z2H;
import X.C0ZGD;
import X.C0ZHG;
import X.C0ZHH;
import X.C1200530hEm;
import X.C1201570hGS;
import X.C1202560hI3;
import X.C1202610hI8;
import X.C1203550hJe;
import X.C178000fX;
import X.C896720Yzr;
import X.C896980Z0r;
import X.C901220ZGz;
import X.InterfaceC1202680hIF;
import X.InterfaceC1204520hLD;
import X.InterfaceC1206260hO1;
import X.InterfaceC1207070hPK;
import android.os.Bundle;
import com.ss.android.ugc.aweme.discover.absettings.SearchMixAutoPlayMobFixExperiment;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.assembly.config.CardConfig;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.FeedViewConfig;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.PageConfig;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.TabSearchModuleFeedFragment;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.lynx.DynamicDocumentModuleConfig;
import com.ss.android.ugc.aweme.search.ai.EnterMobParams;
import com.ss.android.ugc.aweme.search.ai.specificbiz.abtest.SearchAiRequestLocationExp;
import com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.input.SearchAIInputEditBar;
import com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.viewmodel.AiTTSViewModel;
import com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.viewmodel.SearchAiViewModel;
import com.ss.android.ugc.aweme.search.ai.specificbiz.container.module.state.core.StateType;
import com.ss.android.ugc.aweme.search.ai.specificbiz.container.module.state.idea.AiIdeaPanelStateValue;
import com.ss.android.ugc.aweme.search.model.SearchResultParam;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.internal.AFLambdaS379S0000000_21;
import kotlin.jvm.internal.ALambdaS852S0100000_21;
import kotlin.jvm.internal.ALambdaS857S0100000_26;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes15.dex */
public final class SearchAiChatFragment extends TabSearchModuleFeedFragment {
    public SearchAiViewModel C;
    public C1201570hGS D;
    public final Lazy E = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(this, 822));
    public final Lazy F = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(this, 542));

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.TabSearchModuleFeedFragment, X.C900290ZDk, com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.ModuleFeedFragment, X.C0ZHI, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/search/ai/specificbiz/bizmodule/chat/ui/SearchAiChatFragment";
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.TabSearchModuleFeedFragment, X.C900290ZDk, com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.ModuleFeedFragment, X.C0ZHI, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "SearchAiChatFragment";
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.TabSearchModuleFeedFragment, X.C900290ZDk, X.C0ZHI, androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        String enterFrom;
        SearchAIInputEditBar searchAIInputEditBar;
        final C1203550hJe c1203550hJe;
        SearchAiViewModel searchAiViewModelLIZIZ;
        InterfaceC1202680hIF interfaceC1202680hIFYk1;
        InterfaceC1206260hO1 interfaceC1206260hO1LJI;
        InterfaceC1204520hLD interfaceC1204520hLD;
        C1202560hI3 c1202560hI3Yk1;
        SearchAiViewModel searchAiViewModel;
        boolean z;
        C1202560hI3 c1202560hI3Yk12;
        EnterMobParams enterMobParams;
        C1202560hI3 c1202560hI3Yk13;
        C1202610hI8 c1202610hI8;
        C0Z2H c0z2h = new C0Z2H("ai_chat");
        c0z2h.LIZJ = "ai_chat";
        c0z2h.LIZLLL = "ai_chat";
        c0z2h.LJFF = "search_result";
        CardConfig cardConfig = new CardConfig();
        cardConfig.setEnableFeedback(false);
        cardConfig.setEnablePopularCard(true);
        cardConfig.setEnableBottomDivider(false);
        cardConfig.setEnableTopDivider(false);
        cardConfig.setEnableAmbient(true);
        cardConfig.setUiQualityUpgrade(true);
        cardConfig.setUpdateCardPadding(true);
        cardConfig.setShowSchemaToast(true);
        cardConfig.setReportSearchCardHeight(true);
        cardConfig.setEnableImagePreload(true);
        cardConfig.setEnableShareMaskContainer(true);
        c0z2h.LJIIIIZZ = cardConfig;
        c0z2h.LIZ("ViewLayoutModule", "");
        c0z2h.LIZ("SearchAiLegacyFeedViewModule", "");
        FeedViewConfig feedViewConfig = new FeedViewConfig();
        Boolean bool = Boolean.TRUE;
        feedViewConfig.setDisableFooter(bool);
        feedViewConfig.setUseExternalNetwork(bool);
        feedViewConfig.setUpdatePaddingWhenLayoutInfoEmpty(true);
        ((ArrayList) c0z2h.LIZIZ).add(new PageConfig.RegisterModuleConfig("feed_view", "ai_chat", null));
        Map<String, Map<String, IModule.IFactory>> map = C0ZHH.LIZ;
        String str = c0z2h.LIZ;
        Map<String, C0ZHG> map2 = C0ZHH.LIZJ;
        LinkedHashMap linkedHashMap = (LinkedHashMap) map2;
        C0ZHG c0zhg = (C0ZHG) linkedHashMap.get(str);
        if (c0zhg == null) {
            c0zhg = new C0ZHG();
            map2.put(str, c0zhg);
        }
        c0zhg.LIZ("feed_view", feedViewConfig);
        c0z2h.LIZ("SearchAiSseNetwork", "");
        c0z2h.LIZ("SearchAiNetRequestModule", "ai_chat");
        c0z2h.LIZ("SearchAiLoadHistoryModule", "");
        c0z2h.LIZ("AiKeepLiveModule", "");
        c0z2h.LIZ("AiContextModule", "");
        AnonymousClass0338 anonymousClass0338 = new AnonymousClass0338(true, 1);
        ((ArrayList) c0z2h.LIZIZ).add(new PageConfig.RegisterModuleConfig("auto_play", "ai_chat", null));
        String str2 = c0z2h.LIZ;
        C0ZHG c0zhg2 = (C0ZHG) linkedHashMap.get(str2);
        if (c0zhg2 == null) {
            c0zhg2 = new C0ZHG();
            map2.put(str2, c0zhg2);
        }
        c0zhg2.LIZ("auto_play", anonymousClass0338);
        c0z2h.LIZ("SearchOptimizeModule", "");
        if (C178000fX.LIZ) {
            c0z2h.LIZ("SearchAiByteSyncCommandModule", "ai_chat");
        }
        c0z2h.LIZ("dataRepo", "");
        c0z2h.LIZ("dataFetchModule", "");
        c0z2h.LIZ("jumpDetail", "");
        c0z2h.LIZ("CardInteract", "");
        C896720Yzr c896720Yzr = new C896720Yzr(true);
        ((ArrayList) c0z2h.LIZIZ).add(new PageConfig.RegisterModuleConfig("SearchAiSseDataHandleModule", "", null));
        String str3 = c0z2h.LIZ;
        C0ZHG c0zhg3 = (C0ZHG) linkedHashMap.get(str3);
        if (c0zhg3 == null) {
            c0zhg3 = new C0ZHG();
            map2.put(str3, c0zhg3);
        }
        c0zhg3.LIZ("SearchAiSseDataHandleModule", c896720Yzr);
        c0z2h.LIZ("RequestParamsModule", "ai_chat");
        c0z2h.LIZ("HandleGlobalDoodle", "deconstruct");
        c0z2h.LIZ("SearchAiMobEventModule", "ai_chat");
        C0ZGD c0zgd = new C0ZGD(true);
        ((ArrayList) c0z2h.LIZIZ).add(new PageConfig.RegisterModuleConfig("LynxEnvModule", "", null));
        String str4 = c0z2h.LIZ;
        C0ZHG c0zhg4 = (C0ZHG) linkedHashMap.get(str4);
        if (c0zhg4 == null) {
            c0zhg4 = new C0ZHG();
            map2.put(str4, c0zhg4);
        }
        c0zhg4.LIZ("LynxEnvModule", c0zgd);
        c0z2h.LIZ("MultiColumnModule", "");
        if (SearchMixAutoPlayMobFixExperiment.LIZ()) {
            c0z2h.LIZ("exit_detail", "");
        }
        DynamicDocumentModuleConfig dynamicDocumentModuleConfig = new DynamicDocumentModuleConfig(true, true, AFLambdaS379S0000000_21.get$arr$(55), null, null, false, true);
        ((ArrayList) c0z2h.LIZIZ).add(new PageConfig.RegisterModuleConfig("DynamicDocumentConfig", "", null));
        String str5 = c0z2h.LIZ;
        C0ZHG c0zhg5 = (C0ZHG) linkedHashMap.get(str5);
        if (c0zhg5 == null) {
            c0zhg5 = new C0ZHG();
            map2.put(str5, c0zhg5);
        }
        c0zhg5.LIZ("DynamicDocumentConfig", dynamicDocumentModuleConfig);
        c0z2h.LIZ("back_search_session_mob_module", "");
        c0z2h.LIZ("search_session_finish_mob_module", "");
        c0z2h.LIZ("card_fold", "");
        c0z2h.LIZ("SearchAiDynamicModule", "ai_chat");
        C1200530hEm c1200530hEm = (C1200530hEm) this.E.getValue();
        if (c1200530hEm != null && (c1202560hI3Yk13 = c1200530hEm.Yk1()) != null && (c1202610hI8 = c1202560hI3Yk13.LIZJ) != null && c1202610hI8.LIZJ == 1) {
            c0z2h.LIZ("SearchAiLuckModule", "ai_chat");
        }
        c0z2h.LIZ("SearchAiPageMobModule", "ai_chat");
        if (1 != C0NID.LIZ || C896980Z0r.LIZ) {
            c0z2h.LIZ("WebViewPrerenderModule", "ai_chat");
        }
        c0z2h.LIZ("card_copy", "ai_chat");
        c0z2h.LIZ("SearchAiContainerContextModule", "ai_chat");
        c0z2h.LIZ("SearchAiStateModule", "ai_chat");
        c0z2h.LIZ("AiChatCardCommunicationModule", "ai_chat");
        c0z2h.LIZ("AiChatOperationModule", "ai_chat");
        if (C901220ZGz.LIZ || C896980Z0r.LIZ) {
            c0z2h.LIZ("SearchAiShareModule", "ai_chat");
        }
        c0z2h.LIZ("sub_stream", "ai_chat");
        c0z2h.LIZ("AiChatConversationModule", "ai_chat");
        c0z2h.LIZ("AiChatStreamStateModule", "ai_chat");
        c0z2h.LIZ("IAiChatPerformanceModule", "ai_chat");
        c0z2h.LIZ("SearchAiDataHolderModule", "");
        c0z2h.LIZ("SearchAiCommandHandleViewModule", "");
        c0z2h.LIZ("SearchAiCopilotStateModule", "");
        c0z2h.LIZ("SearchAiStatusViewModule", "");
        c0z2h.LIZ("SearchAiSendQueryModule", "");
        c0z2h.LIZ("AiCommonAbilityModule", "");
        c0z2h.LIZ("WebViewModule", "ai_chat");
        if (SearchAiRequestLocationExp.LIZIZ) {
            c0z2h.LIZ("PoiLocationModule", "ai_chat");
        }
        c0z2h.LIZ("SearchAiEntityModule", "ai_chat");
        c0z2h.LIZ("SearchAiGaokaoTipsModule", "ai_chat");
        c0z2h.LIZ("AiGaokaoObserveModule", "ai_chat");
        c0z2h.LIZ("AiPartShowStateModule", "ai_chat");
        Bundle bundle2 = new Bundle();
        SearchResultParam searchResultParam = new SearchResultParam();
        C1200530hEm c1200530hEm2 = (C1200530hEm) this.E.getValue();
        if (c1200530hEm2 == null || (c1202560hI3Yk12 = c1200530hEm2.Yk1()) == null || (enterMobParams = c1202560hI3Yk12.LIZ) == null || (enterFrom = enterMobParams.getEnterFrom()) == null) {
            enterFrom = "middle_page_ai_icon";
        }
        searchResultParam.setSearchFrom(enterFrom);
        bundle2.putSerializable("search_key", searchResultParam);
        setArguments(bundle2);
        this.y = 0;
        this.r = false;
        uV(c0z2h);
        super.onCreate(bundle);
        C1200530hEm c1200530hEm3 = (C1200530hEm) this.E.getValue();
        if (c1200530hEm3 != null && (c1202560hI3Yk1 = c1200530hEm3.Yk1()) != null && (searchAiViewModel = this.C) != null) {
            C1200530hEm c1200530hEm4 = (C1200530hEm) this.E.getValue();
            if (c1200530hEm4 != null) {
                z = c1200530hEm4.c;
            } else {
                z = false;
            }
            searchAiViewModel.cl1(c1202560hI3Yk1, z, this.D);
        }
        AiTTSViewModel aiTTSViewModel = (AiTTSViewModel) this.F.getValue();
        if (aiTTSViewModel != null && (interfaceC1204520hLD = aiTTSViewModel.a) != null) {
            interfaceC1204520hLD.LIZJ();
        }
        SearchAiViewModel searchAiViewModel2 = this.C;
        if (searchAiViewModel2 != null && (searchAIInputEditBar = searchAiViewModel2.E) != null && (c1203550hJe = searchAIInputEditBar.LJJIII) != null && (searchAiViewModelLIZIZ = c1203550hJe.LIZIZ()) != null && (interfaceC1202680hIFYk1 = searchAiViewModelLIZIZ.Yk1()) != null && (interfaceC1206260hO1LJI = interfaceC1202680hIFYk1.LJI()) != null) {
            interfaceC1206260hO1LJI.LJIJJLI(CollectionsKt__CollectionsJVMKt.listOf(StateType.IDEA_PANEL), new InterfaceC1207070hPK() { // from class: X.0hJn
                @Override // X.InterfaceC1207070hPK
                public final void LJLIIIL(StateType stateType, Object obj) {
                    C775600UNv c775600UNv;
                    Intrinsics.checkNotNullParameter(stateType, "stateType");
                    if (stateType == StateType.IDEA_PANEL) {
                        AiIdeaPanelStateValue aiIdeaPanelStateValue = null;
                        if ((obj instanceof C775600UNv) && (c775600UNv = (C775600UNv) obj) != null) {
                            aiIdeaPanelStateValue = c775600UNv.LIZ;
                        }
                        if (aiIdeaPanelStateValue == AiIdeaPanelStateValue.EXPAND) {
                            c1203550hJe.LIZ();
                            c1203550hJe.LIZ.LJ(-1, "rest_to_non", false);
                        }
                    }
                }
            });
        }
    }
}
