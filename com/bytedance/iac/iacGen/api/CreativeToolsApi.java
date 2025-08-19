package com.bytedance.iac.iacGen.api;

import X.C19K7;

/* loaded from: classes40.dex */
public interface CreativeToolsApi {

    public interface effect_platformApi {
        String getApp_id();
    }

    public interface integration_controlApi {

        /* loaded from: classes22.dex */
        public interface tools_pluginApi {
            boolean getInternal();

            void getVisible();
        }

        C19K7 LIZ();

        tools_pluginApi getTools_plugin();
    }

    effect_platformApi getEffect_platform();

    integration_controlApi getIntegration_control();
}
