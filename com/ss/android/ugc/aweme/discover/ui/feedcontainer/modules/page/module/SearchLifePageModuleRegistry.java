package com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module;

import X.C900840ZFn;
import X.InterfaceC1170300gS1;
import androidx.fragment.app.FragmentActivity;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.assembly.config.CardConfig;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.PageConfig;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.TabSearchModuleFeedFragment;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.net.NetworkConfig;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.net.ResponseType;
import com.ss.android.ugc.aweme.framework.ITabFeed;
import com.ss.android.ugc.aweme.framework.tab.TabFeedModel;
import com.ss.android.ugc.aweme.search.IPageModuleRegistry;
import com.ss.android.ugc.aweme.search.abtest.experiment.LifeChannelGoldTaskExp;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes15.dex */
public final class SearchLifePageModuleRegistry implements IPageModuleRegistry {
    public static volatile SearchLifePageModuleRegistry LIZ;

    public static SearchLifePageModuleRegistry LIZIZ() {
        if (LIZ == null) {
            synchronized (SearchLifePageModuleRegistry.class) {
                if (LIZ == null) {
                    LIZ = new SearchLifePageModuleRegistry();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.search.IPageModuleRegistry
    public final void LIZ() {
        C900840ZFn tabFeedProviderRegister = C900840ZFn.LIZ;
        Intrinsics.checkNotNullParameter(tabFeedProviderRegister, "tabFeedProviderRegister");
        tabFeedProviderRegister.LIZIZ(new InterfaceC1170300gS1() { // from class: X.0ZGl
            @Override // X.InterfaceC1170300gS1
            public final int getFeedType() {
                return 16;
            }

            @Override // X.InterfaceC1170300gS1
            public final ITabFeed LIZ(TabFeedModel tabFeedModel, FragmentActivity fragmentActivity) {
                Intrinsics.checkNotNullParameter(tabFeedModel, "tabFeedModel");
                TabSearchModuleFeedFragment tabSearchModuleFeedFragment = new TabSearchModuleFeedFragment();
                C0Z2H c0z2h = new C0Z2H("life_service_live");
                c0z2h.LIZJ = "aweme_lifeservice_live";
                c0z2h.LIZLLL = "life_service_live";
                c0z2h.LJ = tabFeedModel;
                CardConfig cardConfig = new CardConfig();
                cardConfig.setEnablePopularCard(false);
                cardConfig.setEnableBottomDivider(false);
                cardConfig.setEnableTopDivider(false);
                cardConfig.setEnableAmbient(false);
                cardConfig.setUiQualityUpgrade(false);
                cardConfig.setUpdateCardPadding(false);
                cardConfig.setShowSchemaToast(false);
                cardConfig.setReportSearchCardHeight(false);
                cardConfig.setEnableImagePreload(true);
                c0z2h.LJIIIIZZ = cardConfig;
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
                Map<String, Object> map3 = C894520YwJ.LIZ;
                if (C894520YwJ.LJ(c0z2h.LIZJ)) {
                    c0z2h.LIZ("DynamicDocumentConfig", "");
                }
                c0z2h.LIZ("ViewLayoutModule", "");
                c0z2h.LIZ("feed_view", "live");
                c0z2h.LIZ("status_view", "poi");
                NetworkConfig networkConfig = new NetworkConfig("/aweme/v2/search/live/", null, Boolean.FALSE, null);
                networkConfig.setResponseType(ResponseType.COMMON);
                ((ArrayList) c0z2h.LIZIZ).add(new PageConfig.RegisterModuleConfig("network", "refactor", null));
                String str2 = c0z2h.LIZ;
                C0ZHG c0zhg2 = (C0ZHG) linkedHashMap.get(str2);
                if (c0zhg2 == null) {
                    c0zhg2 = new C0ZHG();
                    map2.put(str2, c0zhg2);
                }
                c0zhg2.LIZ("network", networkConfig);
                c0z2h.LIZ("auto_play", "live");
                c0z2h.LIZ("dataRepo", "");
                c0z2h.LIZ("dataFetchModule", "");
                c0z2h.LIZ("jumpDetail", "live");
                c0z2h.LIZ("dataHandleModule", "poi");
                c0z2h.LIZ("AppbarLayoutModule", "");
                c0z2h.LIZ("TopBarLayoutModule", "");
                c0z2h.LIZ("CorrectViewModule", "");
                c0z2h.LIZ("SearchFeelGood", "");
                c0z2h.LIZ("SearchMobEvent", "");
                c0z2h.LIZ("LynxEnvModule", "");
                c0z2h.LIZ("SearchPitayaFeatureModule", "");
                c0z2h.LIZ("SearchLoginViewModule", "");
                if (LifeChannelGoldTaskExp.enable()) {
                    c0z2h.LIZ("gold_task", "");
                }
                c0z2h.LIZ("passThroughParamsModule", "");
                c0z2h.LIZ("searchResultParamModule", "");
                c0z2h.LIZ("preload_resource", "");
                tabSearchModuleFeedFragment.uV(c0z2h);
                return tabSearchModuleFeedFragment;
            }
        });
    }
}
