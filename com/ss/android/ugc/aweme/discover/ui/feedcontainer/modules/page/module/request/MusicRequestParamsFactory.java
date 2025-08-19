package com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.request;

import android.content.Context;
import androidx.lifecycle.ViewModelProviders;
import com.ss.android.ugc.aweme.discover.absettings.SearchMusicFormatLuna;
import com.ss.android.ugc.aweme.discover.model.QueryCorrectInfo;
import com.ss.android.ugc.aweme.discover.model.request.DefaultCachalotSearchRequest;
import com.ss.android.ugc.aweme.discover.model.request.SearchCachalotMusicListRequest;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.net.RequestType;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.request.CommonRequestParamsModule;
import com.ss.android.ugc.aweme.search.model.SearchResultParam;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public class MusicRequestParamsFactory implements IModule.IFactory {
    public static volatile MusicRequestParamsFactory LIZ;

    public static MusicRequestParamsFactory LIZ() {
        if (LIZ == null) {
            synchronized (MusicRequestParamsFactory.class) {
                if (LIZ == null) {
                    LIZ = new MusicRequestParamsFactory();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule.IFactory
    public final String getId() {
        return "music";
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule.IFactory
    public final String getType() {
        return "RequestParamsModule";
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule.IFactory
    public final IModule create(Object obj) {
        return new CommonRequestParamsModule() { // from class: X.0gnS
            public C1178160geh j;

            @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.request.CommonRequestParamsModule
            public final String O0() {
                return "music";
            }

            /* JADX WARN: Removed duplicated region for block: B:39:0x0075  */
            @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.request.CommonRequestParamsModule
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final java.lang.String N0() {
                /*
                    r6 = this;
                    java.lang.String r1 = r6.i
                    java.lang.String r0 = "tab_search"
                    boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
                    r5 = 0
                    if (r0 != 0) goto L20
                    java.lang.String r1 = r6.i
                    java.lang.String r0 = "click_more_general_list"
                    boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
                    if (r0 != 0) goto L20
                    java.lang.String r1 = r6.i
                    java.lang.String r0 = "correct_word"
                    boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
                    if (r0 != 0) goto L20
                    return r5
                L20:
                    X.0ZHL r0 = r6.B0()
                    if (r0 == 0) goto L79
                    com.ss.android.ugc.aweme.search.model.SearchResultParam r4 = X.C897930Z4i.LJIIIZ(r0)
                L2a:
                    X.0Ylb r0 = r6.L0()
                    if (r0 == 0) goto L77
                    X.0Z6o r3 = r0.h()
                L34:
                    java.lang.String r2 = "search_channel"
                    if (r4 == 0) goto L75
                    com.ss.android.ugc.aweme.search.filter.FilterOption r0 = r4.getFilterOption()
                    if (r0 == 0) goto L44
                    java.lang.String r1 = r0.getOption(r2)
                    if (r1 != 0) goto L74
                L44:
                    java.util.Map r0 = r4.getExtraInfo()
                    if (r0 == 0) goto L75
                    java.lang.Object r1 = r0.get(r2)
                L4e:
                    boolean r0 = r1 instanceof java.lang.String
                    if (r0 == 0) goto L56
                    java.lang.String r1 = (java.lang.String) r1
                    if (r1 != 0) goto L74
                L56:
                    if (r3 == 0) goto L72
                    com.google.gson.JsonObject r1 = r3.getBusinessConfigJson()
                    if (r1 == 0) goto L72
                    java.lang.String r0 = "extra"
                    com.google.gson.JsonObject r0 = r1.getAsJsonObject(r0)
                    if (r0 == 0) goto L72
                    com.google.gson.JsonElement r0 = r0.get(r2)
                    if (r0 == 0) goto L72
                    java.lang.String r1 = r0.getAsString()
                    if (r1 != 0) goto L74
                L72:
                    java.lang.String r1 = ""
                L74:
                    return r1
                L75:
                    r1 = r5
                    goto L4e
                L77:
                    r3 = r5
                    goto L34
                L79:
                    r4 = r5
                    goto L2a
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C1183590gnS.N0():java.lang.String");
            }

            @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.request.CommonRequestParamsModule, com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule, com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule
            public final void LLLLLLLZIL(C0ZHL moduleContext) {
                Intrinsics.checkNotNullParameter(moduleContext, "moduleContext");
                super.LLLLLLLZIL(moduleContext);
                this.j = (C1178160geh) ViewModelProviders.of(moduleContext.LIZJ).get(C1178160geh.class);
            }

            @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.request.CommonRequestParamsModule
            public final DefaultCachalotSearchRequest J0(String keyword) {
                Map<String, ? extends Object> map;
                SearchResultParam searchResultParamLJIIIZ;
                Intrinsics.checkNotNullParameter(keyword, "keyword");
                C1178160geh c1178160geh = this.j;
                if (c1178160geh != null && (map = c1178160geh.k) != null) {
                    C0ZHL c0zhlB0 = B0();
                    if (c0zhlB0 != null && (searchResultParamLJIIIZ = C897930Z4i.LJIIIZ(c0zhlB0)) != null) {
                        searchResultParamLJIIIZ.setExtraInfo(map);
                    }
                    C1178160geh c1178160geh2 = this.j;
                    if (c1178160geh2 != null) {
                        c1178160geh2.k = null;
                    }
                }
                return new SearchCachalotMusicListRequest(keyword);
            }

            @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.request.CommonRequestParamsModule
            public final DefaultCachalotSearchRequest I0(RequestType requestType, DefaultCachalotSearchRequest request) {
                SearchCachalotMusicListRequest searchCachalotMusicListRequest;
                SearchResultParam searchResultParamLJIIIZ;
                String searchFrom;
                int i;
                QueryCorrectInfo queryCorrectInfo;
                String str;
                C898510Z6o c898510Z6oH;
                Intrinsics.checkNotNullParameter(requestType, "requestType");
                Intrinsics.checkNotNullParameter(request, "request");
                Context context = null;
                if ((request instanceof SearchCachalotMusicListRequest) && (searchCachalotMusicListRequest = (SearchCachalotMusicListRequest) request) != null) {
                    C0ZHL c0zhlB0 = B0();
                    if (c0zhlB0 != null) {
                        searchResultParamLJIIIZ = C897930Z4i.LJIIIZ(c0zhlB0);
                    } else {
                        searchResultParamLJIIIZ = null;
                    }
                    int iLIZLLL = 0;
                    searchCachalotMusicListRequest.LJJJJIZL(0);
                    if (searchResultParamLJIIIZ != null) {
                        searchFrom = searchResultParamLJIIIZ.getSearchFrom();
                    } else {
                        searchFrom = null;
                    }
                    if (!Intrinsics.areEqual(searchFrom, "hot_search_section_search") && !Intrinsics.areEqual(searchFrom, "default_search_keyword")) {
                        i = 0;
                    } else {
                        i = 1;
                    }
                    searchCachalotMusicListRequest.LJJJIL(i);
                    searchCachalotMusicListRequest.LJJJI(CommonRequestParamsModule.K0(searchResultParamLJIIIZ));
                    if (searchResultParamLJIIIZ != null) {
                        queryCorrectInfo = searchResultParamLJIIIZ.queryCorrectInfo;
                    } else {
                        queryCorrectInfo = null;
                    }
                    searchCachalotMusicListRequest.LJJIIJZLJL(queryCorrectInfo);
                    C0ZHL c0zhlB02 = B0();
                    if (c0zhlB02 != null) {
                        context = c0zhlB02.LIZ;
                    }
                    if (C0Z8X.LIZ(context)) {
                        str = "dark";
                    } else {
                        str = "light";
                    }
                    searchCachalotMusicListRequest.LJJJJJ(str);
                    searchCachalotMusicListRequest.LJJJJI();
                    searchCachalotMusicListRequest.LJJJJ((String) SearchMusicFormatLuna.LIZ.getValue());
                    if (requestType == RequestType.REFRESH) {
                        searchCachalotMusicListRequest.LJIILL(20);
                        searchCachalotMusicListRequest.LJJIZ(0);
                    } else {
                        searchCachalotMusicListRequest.LJIILL(20);
                        InterfaceC887880Ylb<?, C898510Z6o> interfaceC887880YlbL0 = L0();
                        if (interfaceC887880YlbL0 != null && (c898510Z6oH = interfaceC887880YlbL0.h()) != null) {
                            iLIZLLL = C898070Z4w.LIZLLL(c898510Z6oH);
                        }
                        searchCachalotMusicListRequest.LJJIZ(iLIZLLL);
                    }
                    searchCachalotMusicListRequest.LJJII("music");
                    return searchCachalotMusicListRequest;
                }
                return request;
            }
        };
    }
}
