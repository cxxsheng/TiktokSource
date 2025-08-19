package com.bytedance.iac.iacGen.impl;

import X.C19K8;
import X.C19K9;
import com.bytedance.iac.iacGen.api.CreativeToolsApi;

/* loaded from: classes40.dex */
public final class CreativeToolsImpl implements CreativeToolsApi {
    public static volatile CreativeToolsImpl LIZJ;
    public final C19K9 LIZ = new CreativeToolsApi.effect_platformApi() { // from class: X.19K9
        @Override // com.bytedance.iac.iacGen.api.CreativeToolsApi.effect_platformApi
        public final String getApp_id() {
            return "1128";
        }
    };
    public final C19K8 LIZIZ = new CreativeToolsApi.integration_controlApi() { // from class: X.19K8
        public final C19KA LIZ = new CreativeToolsApi.integration_controlApi.tools_pluginApi() { // from class: X.19KA
            @Override // com.bytedance.iac.iacGen.api.CreativeToolsApi.integration_controlApi.tools_pluginApi
            public final boolean getInternal() {
                return true;
            }

            @Override // com.bytedance.iac.iacGen.api.CreativeToolsApi.integration_controlApi.tools_pluginApi
            public final void getVisible() {
            }
        };
        public final C19K7 LIZIZ = new Object() { // from class: X.19K7
        };

        @Override // com.bytedance.iac.iacGen.api.CreativeToolsApi.integration_controlApi
        public final C19K7 LIZ() {
            return this.LIZIZ;
        }

        @Override // com.bytedance.iac.iacGen.api.CreativeToolsApi.integration_controlApi
        public final CreativeToolsApi.integration_controlApi.tools_pluginApi getTools_plugin() {
            return this.LIZ;
        }
    };

    public static CreativeToolsImpl LIZ() {
        if (LIZJ == null) {
            synchronized (CreativeToolsImpl.class) {
                if (LIZJ == null) {
                    LIZJ = new CreativeToolsImpl();
                }
            }
        }
        return LIZJ;
    }

    @Override // com.bytedance.iac.iacGen.api.CreativeToolsApi
    public final CreativeToolsApi.effect_platformApi getEffect_platform() {
        return this.LIZ;
    }

    @Override // com.bytedance.iac.iacGen.api.CreativeToolsApi
    public final CreativeToolsApi.integration_controlApi getIntegration_control() {
        return this.LIZIZ;
    }
}
