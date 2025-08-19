package com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.entity;

import X.C0Z2H;
import X.C0Z4H;
import X.C0ZGD;
import X.C0ZHG;
import X.C0ZHH;
import X.C1172030gUo;
import X.C1207750hQQ;
import Y.AObjectS159S0100000_21;
import android.os.Bundle;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProvider;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.assembly.config.CardConfig;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.PageConfig;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.TabSearchModuleFeedFragment;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.impl.StatusViewConfig;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.lynx.DynamicDocumentModuleConfig;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.net.NetworkConfig;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.net.SearchRequestTrigger;
import com.ss.android.ugc.aweme.search.model.SearchResultParam;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS379S0000000_21;
import kotlin.jvm.internal.ALambdaS852S0100000_21;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes15.dex */
public final class SearchAiEntityModuleFragment extends TabSearchModuleFeedFragment {
    public static final /* synthetic */ int H = 0;
    public SearchAiEntityViewModel D;
    public boolean E;
    public int C = -1;
    public final Lazy F = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(this, 835));
    public final Lazy G = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(this, 834));

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.TabSearchModuleFeedFragment, X.C900290ZDk, com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.ModuleFeedFragment, X.C0ZHI, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/search/ai/specificbiz/bizmodule/entity/SearchAiEntityModuleFragment";
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.TabSearchModuleFeedFragment, X.C900290ZDk, com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.ModuleFeedFragment, X.C0ZHI, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "SearchAiEntityModuleFragment";
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.TabSearchModuleFeedFragment, X.C900290ZDk, X.C0ZHI, androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        String str;
        FragmentActivity fragmentActivityRequireActivity = requireActivity();
        Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
        this.D = (SearchAiEntityViewModel) new ViewModelProvider(fragmentActivityRequireActivity).get(SearchAiEntityViewModel.class);
        C0Z2H c0z2h = new C0Z2H("ai_entity");
        c0z2h.LIZJ = "ai_entity";
        c0z2h.LIZLLL = "ai_entity";
        c0z2h.LJIIIZ = true;
        CardConfig cardConfig = new CardConfig();
        cardConfig.setEnablePopularCard(true);
        cardConfig.setEnableBottomDivider(false);
        cardConfig.setEnableTopDivider(false);
        cardConfig.setEnableAmbient(false);
        cardConfig.setUiQualityUpgrade(true);
        cardConfig.setUpdateCardPadding(true);
        cardConfig.setShowSchemaToast(true);
        cardConfig.setReportSearchCardHeight(true);
        cardConfig.setEnableImagePreload(true);
        cardConfig.setEnableShareMaskContainer(true);
        c0z2h.LJIIIIZZ = cardConfig;
        c0z2h.LIZ("feed_view", "ai_entity");
        StatusViewConfig statusViewConfig = new StatusViewConfig();
        statusViewConfig.setShouldClearData(true);
        String str2 = null;
        ((ArrayList) c0z2h.LIZIZ).add(new PageConfig.RegisterModuleConfig("status_view", "general", null));
        Map<String, Map<String, IModule.IFactory>> map = C0ZHH.LIZ;
        String str3 = c0z2h.LIZ;
        Map<String, C0ZHG> map2 = C0ZHH.LIZJ;
        LinkedHashMap linkedHashMap = (LinkedHashMap) map2;
        C0ZHG c0zhg = (C0ZHG) linkedHashMap.get(str3);
        if (c0zhg == null) {
            c0zhg = new C0ZHG();
            map2.put(str3, c0zhg);
        }
        c0zhg.LIZ("status_view", statusViewConfig);
        NetworkConfig networkConfig = new NetworkConfig("/aweme/v1/search/gpt/aisearch/get_seven_part_screen_data/", null, Boolean.FALSE, null);
        ((ArrayList) c0z2h.LIZIZ).add(new PageConfig.RegisterModuleConfig("network", "", null));
        String str4 = c0z2h.LIZ;
        C0ZHG c0zhg2 = (C0ZHG) linkedHashMap.get(str4);
        if (c0zhg2 == null) {
            c0zhg2 = new C0ZHG();
            map2.put(str4, c0zhg2);
        }
        c0zhg2.LIZ("network", networkConfig);
        c0z2h.LIZ("auto_play", "ai_entity");
        c0z2h.LIZ("dataRepo", "");
        c0z2h.LIZ("dataFetchModule", "deconstruct");
        c0z2h.LIZ("SearchMobEvent", "ai_entity");
        c0z2h.LIZ("CardInteract", "");
        c0z2h.LIZ("RequestParamsModule", "ai_entity");
        C0ZGD c0zgd = new C0ZGD(true);
        ((ArrayList) c0z2h.LIZIZ).add(new PageConfig.RegisterModuleConfig("LynxEnvModule", "", null));
        String str5 = c0z2h.LIZ;
        C0ZHG c0zhg3 = (C0ZHG) linkedHashMap.get(str5);
        if (c0zhg3 == null) {
            c0zhg3 = new C0ZHG();
            map2.put(str5, c0zhg3);
        }
        c0zhg3.LIZ("LynxEnvModule", c0zgd);
        AFLambdaS379S0000000_21 aFLambdaS379S0000000_21 = AFLambdaS379S0000000_21.get$arr$(62);
        SearchAiEntityViewModel searchAiEntityViewModel = this.D;
        if (searchAiEntityViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            searchAiEntityViewModel = null;
        }
        C1207750hQQ c1207750hQQ = searchAiEntityViewModel.a;
        if (c1207750hQQ != null) {
            str = c1207750hQQ.LJIIJJI;
        } else {
            str = null;
        }
        DynamicDocumentModuleConfig dynamicDocumentModuleConfig = new DynamicDocumentModuleConfig(true, true, aFLambdaS379S0000000_21, str, null, false, true);
        ((ArrayList) c0z2h.LIZIZ).add(new PageConfig.RegisterModuleConfig("DynamicDocumentConfig", "", null));
        String str6 = c0z2h.LIZ;
        C0ZHG c0zhg4 = (C0ZHG) linkedHashMap.get(str6);
        if (c0zhg4 == null) {
            c0zhg4 = new C0ZHG();
            map2.put(str6, c0zhg4);
        }
        c0zhg4.LIZ("DynamicDocumentConfig", dynamicDocumentModuleConfig);
        c0z2h.LIZ("jumpDetail", "");
        c0z2h.LIZ("update_like", "");
        c0z2h.LIZ("SearchAiEntityDataHandlerModule", "ai_entity");
        Bundle bundle2 = new Bundle();
        SearchResultParam searchResultParam = new SearchResultParam();
        SearchAiEntityViewModel searchAiEntityViewModel2 = this.D;
        if (searchAiEntityViewModel2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            searchAiEntityViewModel2 = null;
        }
        C1207750hQQ c1207750hQQ2 = searchAiEntityViewModel2.a;
        if (c1207750hQQ2 != null) {
            str2 = c1207750hQQ2.LJFF;
        }
        searchResultParam.setSearchFrom(str2);
        bundle2.putSerializable("search_key", searchResultParam);
        setArguments(bundle2);
        this.y = 0;
        this.r = false;
        uV(c0z2h);
        super.onCreate(bundle);
        C0Z4H c0z4h = (C0Z4H) this.F.getValue();
        if (c0z4h != null) {
            c0z4h.LJJJJJ(this, new AObjectS159S0100000_21(this, 327));
        }
        C0Z4H c0z4h2 = (C0Z4H) this.F.getValue();
        if (c0z4h2 != null) {
            c0z4h2.LJJLIIIJL(new C1172030gUo(SearchRequestTrigger.AI_ENTITY).LIZIZ(), new HashMap());
        }
    }
}
