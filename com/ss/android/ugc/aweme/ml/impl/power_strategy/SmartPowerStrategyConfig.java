package com.ss.android.ugc.aweme.ml.impl.power_strategy;

import X.C199858131p;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonPrimitive;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.ml.infra.DegradeConfig;
import com.ss.android.ugc.aweme.ml.infra.SmartSceneConfig;
import com.ss.android.ugc.aweme.utils.ConcurrentHashSet;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;

/* loaded from: classes36.dex */
public final class SmartPowerStrategyConfig extends SmartSceneConfig {
    public final ConcurrentHashMap<String, C199858131p> coldStartSceneConfig;

    @SerializedName("cold_start_timeout_threshold")
    public long coldStartTimeOutThreshold;
    public final ConcurrentHashSet<String> configScene;

    @SerializedName("power_downgrade_scene_list")
    public JsonObject powerDownGradeSceneList;

    @SerializedName("skip_n")
    public int skipN;
    public final ConcurrentHashMap<String, C199858131p> specialSceneConfig;

    @SerializedName("trigger_tab")
    public List<String> triggerTab;

    public final ConcurrentHashMap<String, C199858131p> getColdStartSceneConfig() {
        return this.coldStartSceneConfig;
    }

    public final long getColdStartTimeOutThreshold() {
        return this.coldStartTimeOutThreshold;
    }

    public final ConcurrentHashSet<String> getConfigScene() {
        return this.configScene;
    }

    public final JsonObject getPowerDownGradeSceneList() {
        return this.powerDownGradeSceneList;
    }

    public final int getSkipN() {
        return this.skipN;
    }

    public final ConcurrentHashMap<String, C199858131p> getSpecialSceneConfig() {
        return this.specialSceneConfig;
    }

    public final List<String> getTriggerTab() {
        return this.triggerTab;
    }

    public SmartPowerStrategyConfig() {
        setScene("smart_power_strategy_service");
        this.runTimeGap = 5000L;
        DegradeConfig degradeConfig = new DegradeConfig();
        degradeConfig.setDisable(true);
        setDegrade(degradeConfig);
        this.skipN = 3;
        this.triggerTab = CollectionsKt__CollectionsJVMKt.listOf("homepage_hot");
        this.coldStartTimeOutThreshold = 120000L;
        this.coldStartSceneConfig = new ConcurrentHashMap<>();
        this.specialSceneConfig = new ConcurrentHashMap<>();
        this.configScene = new ConcurrentHashSet<>();
    }

    public final void buildTotalFeatureList$client_ai_impl_release() {
        JsonObject jsonObject;
        int asInt;
        boolean asBoolean;
        int asInt2;
        float asFloat;
        JsonObject jsonObject2 = this.powerDownGradeSceneList;
        if (jsonObject2 != null) {
            for (Map.Entry<String, JsonElement> entry : jsonObject2.entrySet()) {
                JsonElement value = entry.getValue();
                if ((value instanceof JsonObject) && (jsonObject = (JsonObject) value) != null) {
                    String key = entry.getKey();
                    key.toString();
                    JsonElement jsonElement = jsonObject.get("mode");
                    if (!(jsonElement instanceof JsonPrimitive)) {
                        jsonElement = null;
                    }
                    if (jsonElement != null) {
                        asInt = jsonElement.getAsInt();
                    } else {
                        asInt = 0;
                    }
                    JsonElement jsonElement2 = jsonObject.get("cold_start_mode");
                    if ((jsonElement2 instanceof JsonPrimitive) && jsonElement2 != null) {
                        asBoolean = jsonElement2.getAsBoolean();
                    } else {
                        asBoolean = false;
                    }
                    float asFloat2 = 0.5f;
                    if (asInt != 0) {
                        C199858131p c199858131p = new C199858131p();
                        c199858131p.LJFF(asInt);
                        JsonElement jsonElement3 = jsonObject.get("threshold");
                        if ((jsonElement3 instanceof JsonPrimitive) && jsonElement3 != null) {
                            asInt2 = jsonElement3.getAsInt();
                        } else {
                            asInt2 = 0;
                        }
                        c199858131p.LJII(asInt2);
                        JsonElement jsonElement4 = jsonObject.get("score_threshold");
                        if ((jsonElement4 instanceof JsonPrimitive) && jsonElement4 != null) {
                            asFloat = jsonElement4.getAsFloat();
                        } else {
                            asFloat = 0.5f;
                        }
                        c199858131p.LJI(asFloat);
                        c199858131p.LJFF = 0;
                        c199858131p.LJI = false;
                        this.specialSceneConfig.put(key, c199858131p);
                    }
                    if (asBoolean) {
                        C199858131p c199858131p2 = new C199858131p();
                        c199858131p2.LIZLLL(asBoolean);
                        JsonElement jsonElement5 = jsonObject.get("cold_start_score_threshold");
                        if ((jsonElement5 instanceof JsonPrimitive) && jsonElement5 != null) {
                            asFloat2 = jsonElement5.getAsFloat();
                        }
                        c199858131p2.LJ(asFloat2);
                        this.coldStartSceneConfig.put(key, c199858131p2);
                    }
                    this.configScene.add(key);
                }
            }
        }
    }

    public final void setColdStartTimeOutThreshold(long j) {
        this.coldStartTimeOutThreshold = j;
    }

    public final void setPowerDownGradeSceneList(JsonObject jsonObject) {
        this.powerDownGradeSceneList = jsonObject;
    }

    public final void setSkipN(int i) {
        this.skipN = i;
    }

    public final void setTriggerTab(List<String> list) {
        this.triggerTab = list;
    }
}
