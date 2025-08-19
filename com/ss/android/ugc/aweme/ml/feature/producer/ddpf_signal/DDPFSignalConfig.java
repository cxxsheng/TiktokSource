package com.ss.android.ugc.aweme.ml.feature.producer.ddpf_signal;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.annotations.SerializedName;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* loaded from: classes36.dex */
public final class DDPFSignalConfig {

    @SerializedName("config_map")
    public JsonObject configMap;

    @SerializedName("enable")
    public boolean enable;
    public final HashMap<String, SignalConfigData> totalSignalConfigMap = new HashMap<>();

    public final JsonObject getConfigMap() {
        return this.configMap;
    }

    public final boolean getEnable() {
        return this.enable;
    }

    public final HashMap<String, SignalConfigData> getTotalSignalConfigMap() {
        return this.totalSignalConfigMap;
    }

    public final void buildConfigMap$client_ai_impl_release() {
        JsonObject jsonObject;
        JsonObject jsonObject2;
        boolean asBoolean;
        boolean asBoolean2;
        boolean asBoolean3;
        boolean z;
        boolean z2;
        JsonObject jsonObject3 = this.configMap;
        if (jsonObject3 != null) {
            Iterator<Map.Entry<String, JsonElement>> it = jsonObject3.entrySet().iterator();
            while (it.hasNext()) {
                JsonElement value = it.next().getValue();
                if ((value instanceof JsonObject) && (jsonObject = (JsonObject) value) != null) {
                    for (Map.Entry<String, JsonElement> entry : jsonObject.entrySet()) {
                        String key = entry.getKey();
                        key.toString();
                        JsonElement value2 = entry.getValue();
                        if ((value2 instanceof JsonObject) && (jsonObject2 = (JsonObject) value2) != null) {
                            JsonElement jsonElement = jsonObject2.get("need_signal");
                            boolean z3 = false;
                            if (jsonElement != null) {
                                asBoolean = jsonElement.getAsBoolean();
                            } else {
                                asBoolean = false;
                            }
                            JsonElement jsonElement2 = jsonObject2.get("need_feature");
                            if (jsonElement2 != null) {
                                asBoolean2 = jsonElement2.getAsBoolean();
                            } else {
                                asBoolean2 = false;
                            }
                            JsonElement jsonElement3 = jsonObject2.get("need_notify");
                            if (jsonElement3 != null) {
                                asBoolean3 = jsonElement3.getAsBoolean();
                            } else {
                                asBoolean3 = false;
                            }
                            if (this.totalSignalConfigMap.containsKey(key)) {
                                SignalConfigData signalConfigData = this.totalSignalConfigMap.get(key);
                                if (signalConfigData == null) {
                                    return;
                                }
                                if (!signalConfigData.getNeedSignal() && !asBoolean) {
                                    z = false;
                                } else {
                                    z = true;
                                }
                                signalConfigData.setNeedSignal(z);
                                if (!signalConfigData.getNeedFeature() && !asBoolean2) {
                                    z2 = false;
                                } else {
                                    z2 = true;
                                }
                                signalConfigData.setNeedFeature(z2);
                                if (signalConfigData.getNeedNotify() || asBoolean3) {
                                    z3 = true;
                                }
                                signalConfigData.setNeedNotify(z3);
                                this.totalSignalConfigMap.put(key, signalConfigData);
                            } else {
                                this.totalSignalConfigMap.put(key, new SignalConfigData(asBoolean, asBoolean2, asBoolean3));
                            }
                        }
                    }
                }
            }
        }
    }

    public final void setConfigMap(JsonObject jsonObject) {
        this.configMap = jsonObject;
    }

    public final void setEnable(boolean z) {
        this.enable = z;
    }
}
