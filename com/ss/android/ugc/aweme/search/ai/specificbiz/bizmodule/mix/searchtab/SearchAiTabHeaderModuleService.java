package com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.mix.searchtab;

import X.AbstractC1175840gax;
import X.C1186120grX;
import com.ss.android.ugc.aweme.discover.ui.tab.header.SearchTabHeaderService;

/* loaded from: classes12.dex */
public final class SearchAiTabHeaderModuleService implements SearchTabHeaderService {
    public static volatile SearchAiTabHeaderModuleService LIZ;

    public static SearchAiTabHeaderModuleService LIZJ() {
        if (LIZ == null) {
            synchronized (SearchAiTabHeaderModuleService.class) {
                if (LIZ == null) {
                    LIZ = new SearchAiTabHeaderModuleService();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.tab.header.SearchTabHeaderService
    public final Class<? extends AbstractC1175840gax> LIZ() {
        return C1186120grX.class;
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.tab.header.SearchTabHeaderService
    public final String[] LIZIZ() {
        return new String[]{"search_ai"};
    }
}
