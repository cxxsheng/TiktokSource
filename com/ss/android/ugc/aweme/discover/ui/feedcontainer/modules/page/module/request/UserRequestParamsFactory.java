package com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.request;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.discover.model.request.DefaultCachalotSearchRequest;
import com.ss.android.ugc.aweme.discover.model.request.SearchCachalotUserListRequest;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.net.RequestType;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.request.CommonRequestParamsModule;
import com.ss.android.ugc.aweme.search.filter.FilterOption;
import com.ss.android.ugc.aweme.search.model.SearchResultParam;
import com.ss.android.ugc.aweme.settings.SearchBcmChainSettings;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes12.dex */
public class UserRequestParamsFactory implements IModule.IFactory {
    public static volatile UserRequestParamsFactory LIZ;

    public static UserRequestParamsFactory LIZ() {
        if (LIZ == null) {
            synchronized (UserRequestParamsFactory.class) {
                if (LIZ == null) {
                    LIZ = new UserRequestParamsFactory();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule.IFactory
    public final String getId() {
        return "user";
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule.IFactory
    public final String getType() {
        return "RequestParamsModule";
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule.IFactory
    public final IModule create(Object obj) {
        return new CommonRequestParamsModule() { // from class: X.0gnW
            @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.request.CommonRequestParamsModule
            public final String N0() {
                return "";
            }

            @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.request.CommonRequestParamsModule
            public final String O0() {
                return "user_search";
            }

            @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.request.CommonRequestParamsModule
            public final DefaultCachalotSearchRequest J0(String keyword) {
                Intrinsics.checkNotNullParameter(keyword, "keyword");
                return new SearchCachalotUserListRequest(keyword);
            }

            @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.request.CommonRequestParamsModule
            public final DefaultCachalotSearchRequest I0(RequestType requestType, DefaultCachalotSearchRequest request) throws JSONException {
                SearchCachalotUserListRequest searchCachalotUserListRequest;
                SearchResultParam searchResultParamLJIIIZ;
                int i;
                String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
                C898510Z6o c898510Z6oH;
                FilterOption filterOption;
                FilterOption filterOption2;
                Intrinsics.checkNotNullParameter(requestType, "requestType");
                Intrinsics.checkNotNullParameter(request, "request");
                String searchFrom = null;
                if ((request instanceof SearchCachalotUserListRequest) && (searchCachalotUserListRequest = (SearchCachalotUserListRequest) request) != null) {
                    C0ZHL c0zhlB0 = B0();
                    if (c0zhlB0 != null) {
                        searchResultParamLJIIIZ = C897930Z4i.LJIIIZ(c0zhlB0);
                        if (searchResultParamLJIIIZ != null) {
                            searchFrom = searchResultParamLJIIIZ.getSearchFrom();
                        }
                    } else {
                        searchResultParamLJIIIZ = null;
                    }
                    int i2 = 1;
                    int iLIZLLL = 0;
                    if (!Intrinsics.areEqual(searchFrom, "hot_search_section_search") && !Intrinsics.areEqual(searchFrom, "default_search_keyword")) {
                        i = 0;
                    } else {
                        i = 1;
                    }
                    searchCachalotUserListRequest.LJJJJ(i);
                    searchCachalotUserListRequest.LJJJJI(CommonRequestParamsModule.K0(searchResultParamLJIIIZ));
                    if (searchResultParamLJIIIZ == null || (filterOption2 = searchResultParamLJIIIZ.getFilterOption()) == null || !filterOption2.isFilterSearch()) {
                        i2 = 0;
                    }
                    searchCachalotUserListRequest.LJJJIL(i2);
                    if (searchResultParamLJIIIZ != null && (filterOption = searchResultParamLJIIIZ.getFilterOption()) != null) {
                        JSONObject jSONObject = new JSONObject();
                        try {
                            for (Map.Entry<String, String> entry : filterOption.getAllSettings().entrySet()) {
                                String key = entry.getKey();
                                String value = entry.getValue();
                                JSONArray jSONArray = new JSONArray();
                                jSONArray.put(value);
                                jSONObject.put(key, jSONArray);
                            }
                        } catch (JSONException e) {
                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.ui.fee1.mod1.pag.mod.req1.use101", "gfilva", "org/json/JSONException", ProfileManager.VERSION);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                        }
                        strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
                        Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
                    } else {
                        strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = "";
                    }
                    searchCachalotUserListRequest.LJJJJIZL(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
                    if (requestType == RequestType.REFRESH) {
                        if (SearchBcmChainSettings.LIZ()) {
                            searchCachalotUserListRequest.LJJJI(C1211500hWT.LIZIZ());
                        }
                        searchCachalotUserListRequest.LJIILL(10);
                        searchCachalotUserListRequest.LJJIZ(0);
                    } else {
                        searchCachalotUserListRequest.LJIILL(10);
                        InterfaceC887880Ylb<?, C898510Z6o> interfaceC887880YlbL0 = L0();
                        if (interfaceC887880YlbL0 != null && (c898510Z6oH = interfaceC887880YlbL0.h()) != null) {
                            iLIZLLL = C898070Z4w.LIZLLL(c898510Z6oH);
                        }
                        searchCachalotUserListRequest.LJJIZ(iLIZLLL);
                    }
                    searchCachalotUserListRequest.LJJII("user");
                    return searchCachalotUserListRequest;
                }
                return request;
            }
        };
    }
}
