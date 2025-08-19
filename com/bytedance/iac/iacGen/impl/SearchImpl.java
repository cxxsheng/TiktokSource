package com.bytedance.iac.iacGen.impl;

import X.C1121050fAa;
import com.bytedance.iac.iacGen.api.SearchApi;

/* loaded from: classes19.dex */
public final class SearchImpl implements SearchApi {
    public static volatile SearchImpl LIZJ;
    public final C1121050fAa LIZ = new SearchApi.integration_controlApi() { // from class: X.0fAa
        public final C1121060fAb LIZ = new SearchApi.integration_controlApi.search_lite_pluginApi() { // from class: X.0fAb
            @Override // com.bytedance.iac.iacGen.api.SearchApi.integration_controlApi.search_lite_pluginApi
            public final boolean getInternal() {
                return true;
            }
        };

        @Override // com.bytedance.iac.iacGen.api.SearchApi.integration_controlApi
        public final SearchApi.integration_controlApi.search_lite_pluginApi getSearch_lite_plugin() {
            return this.LIZ;
        }
    };
    public final String LIZIZ = "snssdk1128";

    public static SearchImpl LIZIZ() {
        if (LIZJ == null) {
            synchronized (SearchImpl.class) {
                if (LIZJ == null) {
                    LIZJ = new SearchImpl();
                }
            }
        }
        return LIZJ;
    }

    @Override // com.bytedance.iac.iacGen.api.SearchApi
    public final String LIZ() {
        return this.LIZIZ;
    }

    @Override // com.bytedance.iac.iacGen.api.SearchApi
    public final SearchApi.integration_controlApi getIntegration_control() {
        return this.LIZ;
    }
}
