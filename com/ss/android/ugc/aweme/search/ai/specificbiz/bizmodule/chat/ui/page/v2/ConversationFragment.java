package com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.ui.page.v2;

import X.C0NID;
import X.C0Z2H;
import X.C0ZGD;
import X.C0ZHG;
import X.C0ZHH;
import X.C1200490hEi;
import X.C1200530hEm;
import X.C1202560hI3;
import X.C1202610hI8;
import X.C2022007pH;
import X.C228900nk;
import X.C896720Yzr;
import X.C896980Z0r;
import X.C897600Z3b;
import X.C901160ZGt;
import X.C901220ZGz;
import android.content.Context;
import android.os.Bundle;
import android.util.TypedValue;
import androidx.activity.result.ActivityResultCaller;
import androidx.core.view.KeyEventDispatcher;
import com.GlobalProxyLancet;
import com.bytedance.ies.qcomponent.lifecycle.ChainLifecycleOwner;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.discover.absettings.SearchMixAutoPlayMobFixExperiment;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.assembly.config.CardConfig;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.FeedViewConfig;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.PageConfig;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.TabSearchModuleFeedFragment;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.impl.StatusViewConfig;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.lynx.DynamicDocumentModuleConfig;
import com.ss.android.ugc.aweme.search.ai.EnterMobParams;
import com.ss.android.ugc.aweme.search.ai.specificbiz.abtest.SearchAiRequestLocationExp;
import com.ss.android.ugc.aweme.search.model.SearchResultParam;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS379S0000000_21;
import kotlin.jvm.internal.ALambdaS852S0100000_21;
import kotlin.jvm.internal.ALambdaS857S0100000_26;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes15.dex */
public final class ConversationFragment extends TabSearchModuleFeedFragment implements ChainLifecycleOwner {
    public final Lazy C = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(this, 823));
    public final Lazy D = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(this, 550));

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.TabSearchModuleFeedFragment, X.C900290ZDk, com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.ModuleFeedFragment, X.C0ZHI, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/search/ai/specificbiz/bizmodule/chat/ui/page/v2/ConversationFragment";
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.TabSearchModuleFeedFragment, X.C900290ZDk, com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.ModuleFeedFragment, X.C0ZHI, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "ConversationFragment";
    }

    @Override // com.bytedance.ies.qcomponent.lifecycle.ChainLifecycleOwner
    public final ChainLifecycleOwner.Scope kL() {
        return ChainLifecycleOwner.Scope.FRAGMENT;
    }

    @Override // com.bytedance.ies.qcomponent.lifecycle.ChainLifecycleOwner
    public final ChainLifecycleOwner SR() {
        ChainLifecycleOwner chainLifecycleOwner;
        ActivityResultCaller parentFragment = getParentFragment();
        if ((parentFragment instanceof ChainLifecycleOwner) && (chainLifecycleOwner = (ChainLifecycleOwner) parentFragment) != null) {
            return chainLifecycleOwner;
        }
        KeyEventDispatcher.Component activity = getActivity();
        if (!(activity instanceof ChainLifecycleOwner)) {
            return null;
        }
        return (ChainLifecycleOwner) activity;
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.TabSearchModuleFeedFragment, X.C900290ZDk, X.C0ZHI, androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        String string;
        String enterFrom;
        C1202560hI3 c1202560hI3Yk1;
        EnterMobParams enterMobParams;
        C1202560hI3 c1202560hI3Yk12;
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
        c0z2h.LIZ("SearchAiMobEventModule", "ai_chat");
        c0z2h.LIZ("AiPartShowStateModule", "ai_chat");
        if (C901220ZGz.LIZ || C896980Z0r.LIZ) {
            C2022007pH c2022007pH = new C2022007pH(Integer.valueOf(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 4, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))));
            ((ArrayList) c0z2h.LIZIZ).add(new PageConfig.RegisterModuleConfig("SearchAiShareModule", "ai_chat", null));
            Map<String, Map<String, IModule.IFactory>> map = C0ZHH.LIZ;
            String str = c0z2h.LIZ;
            Map<String, C0ZHG> map2 = C0ZHH.LIZJ;
            C0ZHG c0zhg = (C0ZHG) ((LinkedHashMap) map2).get(str);
            if (c0zhg == null) {
                c0zhg = new C0ZHG();
                map2.put(str, c0zhg);
            }
            c0zhg.LIZ("SearchAiShareModule", c2022007pH);
            c0z2h.LIZ("SearchAiScreenShotModule", "ai_chat");
        }
        FeedViewConfig feedViewConfig = new FeedViewConfig();
        Boolean bool = Boolean.TRUE;
        feedViewConfig.setDisableFooter(bool);
        feedViewConfig.setUseExternalNetwork(bool);
        feedViewConfig.setUpdatePaddingWhenLayoutInfoEmpty(true);
        ((ArrayList) c0z2h.LIZIZ).add(new PageConfig.RegisterModuleConfig("feed_view", "ai_chat", null));
        Map<String, Map<String, IModule.IFactory>> map3 = C0ZHH.LIZ;
        String str2 = c0z2h.LIZ;
        Map<String, C0ZHG> map4 = C0ZHH.LIZJ;
        LinkedHashMap linkedHashMap = (LinkedHashMap) map4;
        C0ZHG c0zhg2 = (C0ZHG) linkedHashMap.get(str2);
        if (c0zhg2 == null) {
            c0zhg2 = new C0ZHG();
            map4.put(str2, c0zhg2);
        }
        c0zhg2.LIZ("feed_view", feedViewConfig);
        c0z2h.LIZ("ConversationLoadHistoryModule", "");
        c0z2h.LIZ("AiConversationHistoryViewModule", "");
        StatusViewConfig statusViewConfig = new StatusViewConfig();
        Context context = getContext();
        String string2 = null;
        if (context != null) {
            string = context.getString(R.string.__res_0x7f11781e);
        } else {
            string = null;
        }
        statusViewConfig.setEmptyTitle(string);
        Context context2 = getContext();
        if (context2 != null) {
            string2 = context2.getString(R.string.__res_0x7f11781d);
        }
        statusViewConfig.setEmptyDesc(string2);
        ((ArrayList) c0z2h.LIZIZ).add(new PageConfig.RegisterModuleConfig("status_view", "ai_chat", null));
        String str3 = c0z2h.LIZ;
        C0ZHG c0zhg3 = (C0ZHG) linkedHashMap.get(str3);
        if (c0zhg3 == null) {
            c0zhg3 = new C0ZHG();
            map4.put(str3, c0zhg3);
        }
        c0zhg3.LIZ("status_view", statusViewConfig);
        c0z2h.LIZ("AiKeepLiveModule", "");
        c0z2h.LIZ("AiConversationDefaultViewModule", "");
        c0z2h.LIZ("AiContextModule", "");
        c0z2h.LIZ("SearchAiSseNetwork", "");
        c0z2h.LIZ("SearchAiNetRequestModule", "ai_chat");
        c0z2h.LIZ("auto_play", "ai_chat");
        c0z2h.LIZ("SearchOptimizeModule", "");
        c0z2h.LIZ("dataRepo", "");
        c0z2h.LIZ("dataFetchModule", "");
        c0z2h.LIZ("jumpDetail", "");
        c0z2h.LIZ("CardInteract", "");
        C896720Yzr c896720Yzr = new C896720Yzr(true);
        ((ArrayList) c0z2h.LIZIZ).add(new PageConfig.RegisterModuleConfig("SearchAiSseDataHandleModule", "", null));
        String str4 = c0z2h.LIZ;
        C0ZHG c0zhg4 = (C0ZHG) linkedHashMap.get(str4);
        if (c0zhg4 == null) {
            c0zhg4 = new C0ZHG();
            map4.put(str4, c0zhg4);
        }
        c0zhg4.LIZ("SearchAiSseDataHandleModule", c896720Yzr);
        c0z2h.LIZ("RequestParamsModule", "ai_chat");
        c0z2h.LIZ("HandleGlobalDoodle", "deconstruct");
        C0ZGD c0zgd = new C0ZGD(true);
        ((ArrayList) c0z2h.LIZIZ).add(new PageConfig.RegisterModuleConfig("LynxEnvModule", "", null));
        String str5 = c0z2h.LIZ;
        C0ZHG c0zhg5 = (C0ZHG) linkedHashMap.get(str5);
        if (c0zhg5 == null) {
            c0zhg5 = new C0ZHG();
            map4.put(str5, c0zhg5);
        }
        c0zhg5.LIZ("LynxEnvModule", c0zgd);
        if (SearchMixAutoPlayMobFixExperiment.LIZ()) {
            c0z2h.LIZ("exit_detail", "");
        }
        DynamicDocumentModuleConfig dynamicDocumentModuleConfig = new DynamicDocumentModuleConfig(true, true, AFLambdaS379S0000000_21.get$arr$(56), null, null, false, true);
        ((ArrayList) c0z2h.LIZIZ).add(new PageConfig.RegisterModuleConfig("DynamicDocumentConfig", "", null));
        String str6 = c0z2h.LIZ;
        C0ZHG c0zhg6 = (C0ZHG) linkedHashMap.get(str6);
        if (c0zhg6 == null) {
            c0zhg6 = new C0ZHG();
            map4.put(str6, c0zhg6);
        }
        c0zhg6.LIZ("DynamicDocumentConfig", dynamicDocumentModuleConfig);
        c0z2h.LIZ("back_search_session_mob_module", "");
        c0z2h.LIZ("search_session_finish_mob_module", "");
        c0z2h.LIZ("card_fold", "");
        c0z2h.LIZ("SearchAiDynamicModule", "ai_chat");
        C1200530hEm c1200530hEm = (C1200530hEm) this.C.getValue();
        if (c1200530hEm != null && (c1202560hI3Yk12 = c1200530hEm.Yk1()) != null && (c1202610hI8 = c1202560hI3Yk12.LIZJ) != null && c1202610hI8.LIZJ == 1) {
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
        c0z2h.LIZ("AiGaokaoObserveModule", "ai_chat");
        if (C228900nk.LIZ) {
            c0z2h.LIZ("CopilotPanelObserveModule", "ai_chat");
        }
        c0z2h.LIZ("AiChatConversationModule", "ai_chat");
        c0z2h.LIZ("AiChatStreamStateModule", "ai_chat");
        c0z2h.LIZ("IAiChatPerformanceModule", "ai_chat");
        c0z2h.LIZ("SearchAiDataHolderModule", "");
        C897600Z3b c897600Z3b = new C897600Z3b(0, false, false, R.color.Transparent, null, 4, 4, null, null, 0, null, true, true, 10134);
        ((ArrayList) c0z2h.LIZIZ).add(new PageConfig.RegisterModuleConfig("SearchAiCommandHandleViewModule", "", null));
        String str7 = c0z2h.LIZ;
        C0ZHG c0zhg7 = (C0ZHG) linkedHashMap.get(str7);
        if (c0zhg7 == null) {
            c0zhg7 = new C0ZHG();
            map4.put(str7, c0zhg7);
        }
        c0zhg7.LIZ("SearchAiCommandHandleViewModule", c897600Z3b);
        c0z2h.LIZ("SearchAiCopilotStateModule", "");
        c0z2h.LIZ("SearchAiStatusViewModule", "");
        C901160ZGt c901160ZGt = new C901160ZGt(true);
        ((ArrayList) c0z2h.LIZIZ).add(new PageConfig.RegisterModuleConfig("SearchAiSendQueryModule", "", null));
        String str8 = c0z2h.LIZ;
        C0ZHG c0zhg8 = (C0ZHG) linkedHashMap.get(str8);
        if (c0zhg8 == null) {
            c0zhg8 = new C0ZHG();
            map4.put(str8, c0zhg8);
        }
        c0zhg8.LIZ("SearchAiSendQueryModule", c901160ZGt);
        c0z2h.LIZ("AiCommonAbilityModule", "");
        c0z2h.LIZ("WebViewModule", "ai_chat");
        if (SearchAiRequestLocationExp.LIZIZ) {
            c0z2h.LIZ("PoiLocationModule", "ai_chat");
        }
        c0z2h.LIZ("SearchAiEntityModule", "ai_chat");
        C1200490hEi c1200490hEi = new C1200490hEi(true, false, false, false, 120);
        ((ArrayList) c0z2h.LIZIZ).add(new PageConfig.RegisterModuleConfig("SearchAiTTSModule", "", null));
        String str9 = c0z2h.LIZ;
        C0ZHG c0zhg9 = (C0ZHG) linkedHashMap.get(str9);
        if (c0zhg9 == null) {
            c0zhg9 = new C0ZHG();
            map4.put(str9, c0zhg9);
        }
        c0zhg9.LIZ("SearchAiTTSModule", c1200490hEi);
        c0z2h.LIZ("AiV2InnerModule", "");
        c0z2h.LIZ("AiDrawerHistoryModule", "");
        c0z2h.LIZ("AiConversationAttachBottomViewModule", "");
        c0z2h.LIZ("sub_stream", "ai_chat");
        c0z2h.LIZ("PullRefreshModule", "ai_chat");
        Bundle bundle2 = new Bundle();
        SearchResultParam searchResultParam = new SearchResultParam();
        C1200530hEm c1200530hEm2 = (C1200530hEm) this.C.getValue();
        if (c1200530hEm2 == null || (c1202560hI3Yk1 = c1200530hEm2.Yk1()) == null || (enterMobParams = c1202560hI3Yk1.LIZ) == null || (enterFrom = enterMobParams.getEnterFrom()) == null) {
            enterFrom = "middle_page_ai_icon";
        }
        searchResultParam.setSearchFrom(enterFrom);
        bundle2.putSerializable("search_key", searchResultParam);
        setArguments(bundle2);
        this.y = 0;
        this.r = false;
        uV(c0z2h);
        super.onCreate(bundle);
    }
}
