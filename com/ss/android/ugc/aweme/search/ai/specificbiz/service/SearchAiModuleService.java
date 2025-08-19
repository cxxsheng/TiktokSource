package com.ss.android.ugc.aweme.search.ai.specificbiz.service;

import X.C1206370hOC;
import X.C901150ZGs;
import com.ss.android.ugc.aweme.search.ai.api.ISearchAiModuleService;
import com.ss.android.ugc.aweme.search.ai.specificbiz.abtest.SearchAiOptimizeModuleExperiment;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes15.dex */
public final class SearchAiModuleService implements ISearchAiModuleService {
    public static volatile SearchAiModuleService LIZ;

    public static SearchAiModuleService LIZIZ() {
        if (LIZ == null) {
            synchronized (SearchAiModuleService.class) {
                if (LIZ == null) {
                    LIZ = new SearchAiModuleService();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.search.ai.api.ISearchAiModuleService
    public final boolean LIZ(String identifier) {
        Intrinsics.checkNotNullParameter(identifier, "identifier");
        if (Intrinsics.areEqual("SearchAiOptimizeModule", "SearchAiOptimizeModule")) {
            return ((List) SearchAiOptimizeModuleExperiment.LIZIZ.getValue()).contains(C901150ZGs.LIZ(C1206370hOC.LIZIZ(identifier)));
        }
        return false;
    }
}
