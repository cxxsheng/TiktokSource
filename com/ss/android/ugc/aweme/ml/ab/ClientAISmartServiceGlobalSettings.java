package com.ss.android.ugc.aweme.ml.ab;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import com.google.gson.JsonObject;
import com.google.gson.JsonPrimitive;
import kotlin.jvm.internal.Intrinsics;

@ABKey("client_ai_smart_service_global_setting")
/* loaded from: classes36.dex */
public final class ClientAISmartServiceGlobalSettings {

    @Group(isDefault = true, value = "端智能服务全局配置")
    public static final ClientAISmartServiceGlobalConfig DEFAULT;
    public static final ClientAISmartServiceGlobalSettings INSTANCE = new ClientAISmartServiceGlobalSettings();
    public static ClientAISmartServiceGlobalConfig settings;

    public final ClientAISmartServiceGlobalConfig getDEFAULT() {
        return DEFAULT;
    }

    public final ClientAISmartServiceGlobalConfig getSettings() {
        return settings;
    }

    static {
        ClientAISmartServiceGlobalConfig clientAISmartServiceGlobalConfig = new ClientAISmartServiceGlobalConfig();
        DEFAULT = clientAISmartServiceGlobalConfig;
        ClientAISmartServiceGlobalConfig clientAISmartServiceGlobalConfig2 = (ClientAISmartServiceGlobalConfig) ABManager.getInstance().getValueSafely(true, "client_ai_smart_service_global_setting", 31744, ClientAISmartServiceGlobalConfig.class, clientAISmartServiceGlobalConfig);
        if (clientAISmartServiceGlobalConfig2 != null) {
            clientAISmartServiceGlobalConfig = clientAISmartServiceGlobalConfig2;
        }
        settings = clientAISmartServiceGlobalConfig;
    }

    public final void setSettings(ClientAISmartServiceGlobalConfig clientAISmartServiceGlobalConfig) {
        Intrinsics.checkNotNullParameter(clientAISmartServiceGlobalConfig, "<set-?>");
        settings = clientAISmartServiceGlobalConfig;
    }

    public final boolean ignoreInit(String scene) {
        JsonPrimitive asJsonPrimitive;
        Intrinsics.checkNotNullParameter(scene, "scene");
        JsonObject disableAutoInitServices = settings.getDisableAutoInitServices();
        if (disableAutoInitServices == null || (asJsonPrimitive = disableAutoInitServices.getAsJsonPrimitive(scene)) == null || asJsonPrimitive.getAsInt() != 1) {
            return false;
        }
        return true;
    }
}
