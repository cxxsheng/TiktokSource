package com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.request;

import com.ss.android.ugc.aweme.discover.model.request.BuildCachalotSearchRequest;
import com.ss.android.ugc.aweme.discover.model.request.DefaultCachalotSearchRequest;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.experiment.SearchLiveVerticalStyleOpt;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.experiment.SearchLiveVerticalUIOpt;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.net.RequestType;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.net.ResponseType;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.request.CommonRequestParamsModule;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.request.RequestParamsConfig;
import com.ss.android.ugc.aweme.search.ISearchService;
import com.ss.android.ugc.aweme.search.model.SearchResultParam;
import com.ss.android.ugc.aweme.settings.SearchBcmChainSettings;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public class BuildRequestParamsFactory implements IModule.IFactory {
    public static volatile BuildRequestParamsFactory LIZ;

    public static BuildRequestParamsFactory LIZ() {
        if (LIZ == null) {
            synchronized (BuildRequestParamsFactory.class) {
                if (LIZ == null) {
                    LIZ = new BuildRequestParamsFactory();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule.IFactory
    public final String getId() {
        return "build";
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule.IFactory
    public final String getType() {
        return "RequestParamsModule";
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule.IFactory
    public final IModule create(Object obj) {
        final RequestParamsConfig requestParamsConfig;
        if (obj instanceof RequestParamsConfig) {
            requestParamsConfig = (RequestParamsConfig) obj;
        } else {
            requestParamsConfig = null;
        }
        return new CommonRequestParamsModule(requestParamsConfig) { // from class: X.0gnf
            public final RequestParamsConfig j;

            @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.request.CommonRequestParamsModule
            public final String N0() {
                return "";
            }

            @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.request.CommonRequestParamsModule
            public final String O0() {
                String strLJFF;
                C0ZHL c0zhlB0 = B0();
                if (c0zhlB0 == null || (strLJFF = C897930Z4i.LJFF(c0zhlB0)) == null) {
                    return "";
                }
                return strLJFF;
            }

            {
                this.j = requestParamsConfig;
            }

            @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.request.CommonRequestParamsModule
            public final DefaultCachalotSearchRequest J0(String keyword) {
                Intrinsics.checkNotNullParameter(keyword, "keyword");
                return new BuildCachalotSearchRequest(keyword);
            }

            @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.request.CommonRequestParamsModule
            public final DefaultCachalotSearchRequest I0(RequestType requestType, DefaultCachalotSearchRequest request) {
                BuildCachalotSearchRequest buildCachalotSearchRequest;
                String strLIZIZ;
                String strLJIIIIZZ;
                Intrinsics.checkNotNullParameter(requestType, "requestType");
                Intrinsics.checkNotNullParameter(request, "request");
                SearchResultParam searchResultParamLJIIIZ = null;
                if ((request instanceof BuildCachalotSearchRequest) && (buildCachalotSearchRequest = (BuildCachalotSearchRequest) request) != null) {
                    if (SearchBcmChainSettings.LIZ()) {
                        strLIZIZ = C1211500hWT.LIZIZ();
                    } else {
                        strLIZIZ = null;
                    }
                    C0ZHL c0zhlB0 = B0();
                    if (c0zhlB0 != null && (strLJIIIIZZ = C897930Z4i.LJIIIIZZ(c0zhlB0)) != null) {
                        buildCachalotSearchRequest.LJJIIZI(strLJIIIIZZ);
                    }
                    C0ZHL c0zhlB02 = B0();
                    if (c0zhlB02 != null) {
                        searchResultParamLJIIIZ = C897930Z4i.LJIIIZ(c0zhlB02);
                    }
                    buildCachalotSearchRequest.LJJJJIZL(Integer.valueOf(CommonRequestParamsModule.K0(searchResultParamLJIIIZ)));
                    buildCachalotSearchRequest.LJJJIL("");
                    if (SearchBcmChainSettings.LIZ()) {
                        buildCachalotSearchRequest.LJJJI(strLIZIZ);
                    }
                    buildCachalotSearchRequest.LJJJJJ(ISearchService.Companion.LIZ(ISearchService.LIZ).getSearchSessionId());
                    if (SearchLiveVerticalStyleOpt.LIZ()) {
                        buildCachalotSearchRequest.LJJJJ();
                    }
                    if (SearchLiveVerticalUIOpt.LIZ()) {
                        buildCachalotSearchRequest.LJJJJI();
                    }
                    return buildCachalotSearchRequest;
                }
                return request;
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.request.CommonRequestParamsModule, X.C0Z4L
            public final void LLLLLZL(RequestType requestType, ResponseType responseType, Map<String, Object> params) {
                Map<String, String> replaceMap;
                Set<Map.Entry<String, String>> setEntrySet;
                List<String> blockList;
                Intrinsics.checkNotNullParameter(requestType, "requestType");
                Intrinsics.checkNotNullParameter(responseType, "responseType");
                Intrinsics.checkNotNullParameter(params, "params");
                super.LLLLLZL(requestType, responseType, params);
                RequestParamsConfig requestParamsConfig2 = this.j;
                if (requestParamsConfig2 != null && (blockList = requestParamsConfig2.getBlockList()) != null) {
                    for (Object obj2 : blockList) {
                        if (params.containsKey(obj2)) {
                            params.remove(obj2);
                        }
                    }
                }
                RequestParamsConfig requestParamsConfig3 = this.j;
                if (requestParamsConfig3 != null && (replaceMap = requestParamsConfig3.getReplaceMap()) != null && (setEntrySet = replaceMap.entrySet()) != null) {
                    Iterator<T> it = setEntrySet.iterator();
                    while (it.hasNext()) {
                        Map.Entry entry = (Map.Entry) it.next();
                        if (params.containsKey(entry.getKey())) {
                            params.put(entry.getKey(), entry.getValue());
                        }
                    }
                }
            }
        };
    }
}
