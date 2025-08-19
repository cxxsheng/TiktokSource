package com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.request;

import com.bytedance.ies.abmock.ABManager;
import com.ss.android.ugc.aweme.discover.model.globaldoodle.PoiClassFilterOptionStruct;
import com.ss.android.ugc.aweme.discover.model.request.DefaultCachalotSearchRequest;
import com.ss.android.ugc.aweme.discover.model.request.SearchCachalotExperienceListRequest;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.experience.ExperienceUpgradeToImage;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.net.RequestType;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.net.ResponseType;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.request.CommonRequestParamsModule;
import com.ss.android.ugc.aweme.search.filter.FilterOption;
import com.ss.android.ugc.aweme.search.model.SearchResultParam;
import com.ss.android.ugc.aweme.settings.SearchBcmChainSettings;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes12.dex */
public class ExpRequestParamsFactory implements IModule.IFactory {
    public static volatile ExpRequestParamsFactory LIZ;

    public static ExpRequestParamsFactory LIZ() {
        if (LIZ == null) {
            synchronized (ExpRequestParamsFactory.class) {
                if (LIZ == null) {
                    LIZ = new ExpRequestParamsFactory();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule.IFactory
    public final String getId() {
        return "experience";
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule.IFactory
    public final String getType() {
        return "RequestParamsModule";
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule.IFactory
    public final IModule create(Object obj) {
        return new CommonRequestParamsModule() { // from class: X.0gnU
            @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.request.CommonRequestParamsModule
            public final String O0() {
                return "experience_search";
            }

            @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.request.CommonRequestParamsModule
            public final String N0() {
                Lazy lazy = ExperienceUpgradeToImage.LIZ;
                if (((Number) lazy.getValue()).intValue() != 1 && ((Number) lazy.getValue()).intValue() != 2) {
                    return "aweme_experience";
                }
                return "aweme_image_double_column";
            }

            public final FilterOption P0() {
                C1178160geh c1178160geh;
                Map<String, Object> value;
                C1178160geh c1178160geh2;
                SearchResultParam searchResultParamLJIIIZ;
                C0ZHL c0zhlB0 = B0();
                FilterOption filterOption = null;
                if (c0zhlB0 != null && (searchResultParamLJIIIZ = C897930Z4i.LJIIIZ(c0zhlB0)) != null) {
                    filterOption = searchResultParamLJIIIZ.getFilterOption();
                }
                C900150ZCw c900150ZCw = this.g;
                if (c900150ZCw != null && (c1178160geh = c900150ZCw.h) != null && c1178160geh.n && (value = c1178160geh.f2989m.getValue()) != null && !value.isEmpty()) {
                    Map<String, PoiClassFilterOptionStruct> map = C1183620gnV.LIZ;
                    C1183620gnV.LIZIZ.clear();
                    Iterator<T> it = value.entrySet().iterator();
                    while (it.hasNext()) {
                        Map.Entry entry = (Map.Entry) it.next();
                        Map<String, PoiClassFilterOptionStruct> map2 = C1183620gnV.LIZ;
                        FilterOption filterOption2 = C1183620gnV.LIZIZ;
                        String str = (String) entry.getKey();
                        if (str == null) {
                            str = "";
                        }
                        filterOption2.putOption(str, entry.getValue().toString());
                        filterOption2.setFilterSearch(true);
                    }
                    Map<String, PoiClassFilterOptionStruct> map3 = C1183620gnV.LIZ;
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    linkedHashMap.putAll(value);
                    C1183620gnV.LJ = linkedHashMap;
                    C900150ZCw c900150ZCw2 = this.g;
                    if (c900150ZCw2 != null && (c1178160geh2 = c900150ZCw2.h) != null) {
                        c1178160geh2.n = false;
                    }
                    return C1183620gnV.LIZIZ;
                }
                return filterOption;
            }

            @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.request.CommonRequestParamsModule
            public final DefaultCachalotSearchRequest J0(String keyword) {
                Intrinsics.checkNotNullParameter(keyword, "keyword");
                return new SearchCachalotExperienceListRequest(keyword);
            }

            @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.request.CommonRequestParamsModule, com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule, com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule
            public final void LLLLLLLZIL(C0ZHL moduleContext) {
                Object next;
                Intrinsics.checkNotNullParameter(moduleContext, "moduleContext");
                super.LLLLLLLZIL(moduleContext);
                Iterator<T> it = moduleContext.LIZLLL.LIZIZ().iterator();
                do {
                    next = null;
                    if (!it.hasNext() || (next = it.next()) == null) {
                        break;
                    }
                } while (!(next instanceof C0ZA6));
                boolean z = next instanceof C0ZA6;
            }

            @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.request.CommonRequestParamsModule
            public final DefaultCachalotSearchRequest I0(RequestType requestType, DefaultCachalotSearchRequest req) {
                SearchResultParam searchResultParamLJIIIZ;
                int i;
                int i2;
                JSONObject filterSelected;
                int i3;
                Intrinsics.checkNotNullParameter(requestType, "requestType");
                Intrinsics.checkNotNullParameter(req, "req");
                Map<String, PoiClassFilterOptionStruct> map = C1183620gnV.LIZ;
                RequestType requestType2 = RequestType.REFRESH;
                SearchCachalotExperienceListRequest searchCachalotExperienceListRequest = (SearchCachalotExperienceListRequest) req;
                C0ZHL c0zhlB0 = B0();
                if (c0zhlB0 != null) {
                    searchResultParamLJIIIZ = C897930Z4i.LJIIIZ(c0zhlB0);
                } else {
                    searchResultParamLJIIIZ = null;
                }
                searchCachalotExperienceListRequest.LJJJJJ(Integer.valueOf(CommonRequestParamsModule.K0(searchResultParamLJIIIZ)));
                if (ABManager.getInstance().getIntValue(true, "enable_experience_search_native", 31744, 1) == 1) {
                    i = 1;
                } else {
                    i = 0;
                }
                searchCachalotExperienceListRequest.LJJJJI(i);
                if (C1175930gb6.LIZ) {
                    FilterOption filterOption = C1183620gnV.LIZIZ;
                    if (filterOption.isFilterSearch()) {
                        i3 = 1;
                    } else {
                        i3 = 0;
                    }
                    searchCachalotExperienceListRequest.LJJJIL(i3);
                    searchCachalotExperienceListRequest.LJJJJ(filterOption.getFilterSelected());
                } else {
                    FilterOption filterOptionP0 = P0();
                    if (filterOptionP0 != null && filterOptionP0.isFilterSearch()) {
                        i2 = 1;
                    } else {
                        i2 = 0;
                    }
                    searchCachalotExperienceListRequest.LJJJIL(i2);
                    FilterOption filterOptionP02 = P0();
                    if (filterOptionP02 != null) {
                        filterSelected = filterOptionP02.getFilterSelected();
                    } else {
                        filterSelected = null;
                    }
                    searchCachalotExperienceListRequest.LJJJJ(filterSelected);
                }
                if (requestType == requestType2) {
                    if (((Boolean) ExperienceUpgradeToImage.LIZIZ.getValue()).booleanValue()) {
                        searchCachalotExperienceListRequest.LJJJJIZL(0);
                    } else {
                        searchCachalotExperienceListRequest.LJJJJIZL(1);
                    }
                    if (SearchBcmChainSettings.LIZ()) {
                        searchCachalotExperienceListRequest.LJJJI(C1211500hWT.LIZIZ());
                    }
                } else {
                    searchCachalotExperienceListRequest.LJJJJIZL(0);
                    if (SearchBcmChainSettings.LIZ()) {
                        searchCachalotExperienceListRequest.LJJJI(null);
                    }
                }
                searchCachalotExperienceListRequest.LJIILL(12);
                return searchCachalotExperienceListRequest;
            }

            @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.request.CommonRequestParamsModule, X.C0Z4L
            public final void LLLLLZL(RequestType requestType, ResponseType responseType, Map<String, Object> params) {
                Intrinsics.checkNotNullParameter(requestType, "requestType");
                Intrinsics.checkNotNullParameter(responseType, "responseType");
                Intrinsics.checkNotNullParameter(params, "params");
                super.LLLLLZL(requestType, responseType, params);
                params.put("double_column_experience_optimize", 1);
            }
        };
    }
}
