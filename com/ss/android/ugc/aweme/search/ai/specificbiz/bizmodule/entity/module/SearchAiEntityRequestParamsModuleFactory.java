package com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.entity.module;

import X.C1183710gne;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProvider;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.net.RequestType;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.net.ResponseType;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.request.RequestParamsConfig;
import com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.entity.SearchAiEntityViewModel;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public class SearchAiEntityRequestParamsModuleFactory implements IModule.IFactory {
    public static volatile SearchAiEntityRequestParamsModuleFactory LIZ;

    public static SearchAiEntityRequestParamsModuleFactory LIZ() {
        if (LIZ == null) {
            synchronized (SearchAiEntityRequestParamsModuleFactory.class) {
                if (LIZ == null) {
                    LIZ = new SearchAiEntityRequestParamsModuleFactory();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule.IFactory
    public final String getId() {
        return "ai_entity";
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
        return new C1183710gne(requestParamsConfig) { // from class: X.0gy2
            public final SearchAiEntityViewModel K0() {
                FragmentActivity fragmentActivity;
                C0ZHL c0zhlB0 = B0();
                if (c0zhlB0 != null && (fragmentActivity = c0zhlB0.LIZJ) != null) {
                    return (SearchAiEntityViewModel) new ViewModelProvider(fragmentActivity).get(SearchAiEntityViewModel.class);
                }
                return null;
            }

            @Override // X.C1183710gne, com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.request.RequestParamsModule, X.C0Z4L
            public final void LLLLLZL(RequestType requestType, ResponseType responseType, Map<String, Object> params) {
                String str;
                String str2;
                String str3;
                String str4;
                String str5;
                C1207750hQQ c1207750hQQ;
                String str6;
                C1207750hQQ c1207750hQQ2;
                C1207750hQQ c1207750hQQ3;
                C1207750hQQ c1207750hQQ4;
                C1207750hQQ c1207750hQQ5;
                C1207750hQQ c1207750hQQ6;
                Intrinsics.checkNotNullParameter(requestType, "requestType");
                Intrinsics.checkNotNullParameter(responseType, "responseType");
                Intrinsics.checkNotNullParameter(params, "params");
                SearchAiEntityViewModel searchAiEntityViewModelK0 = K0();
                String str7 = "";
                if (searchAiEntityViewModelK0 == null || (c1207750hQQ6 = searchAiEntityViewModelK0.a) == null || (str = c1207750hQQ6.LIZ) == null) {
                    str = "";
                }
                params.put("ai_search_key_word", str);
                SearchAiEntityViewModel searchAiEntityViewModelK02 = K0();
                if (searchAiEntityViewModelK02 == null || (c1207750hQQ5 = searchAiEntityViewModelK02.a) == null || (str2 = c1207750hQQ5.LJI) == null) {
                    str2 = "";
                }
                params.put("keyword", str2);
                SearchAiEntityViewModel searchAiEntityViewModelK03 = K0();
                if (searchAiEntityViewModelK03 == null || (c1207750hQQ4 = searchAiEntityViewModelK03.a) == null || (str3 = c1207750hQQ4.LIZIZ) == null) {
                    str3 = "";
                }
                params.put("conversation_id", str3);
                SearchAiEntityViewModel searchAiEntityViewModelK04 = K0();
                if (searchAiEntityViewModelK04 == null || (c1207750hQQ3 = searchAiEntityViewModelK04.a) == null || (str4 = c1207750hQQ3.LIZJ) == null) {
                    str4 = "";
                }
                params.put("search_id", str4);
                SearchAiEntityViewModel searchAiEntityViewModelK05 = K0();
                if (searchAiEntityViewModelK05 == null || (c1207750hQQ2 = searchAiEntityViewModelK05.a) == null || (str5 = c1207750hQQ2.LJII) == null) {
                    str5 = "";
                }
                params.put("hit_scene", str5);
                params.put("is_seven_part_screen", 1);
                SearchAiEntityViewModel searchAiEntityViewModelK06 = K0();
                if (searchAiEntityViewModelK06 != null && (c1207750hQQ = searchAiEntityViewModelK06.a) != null && (str6 = c1207750hQQ.LJIIJ) != null) {
                    str7 = str6;
                }
                params.put("client_server_extra", str7);
                super.LLLLLZL(requestType, responseType, params);
            }
        };
    }
}
