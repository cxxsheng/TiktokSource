package com.bytedance.pitaya.api.feature.store;

import com.GlobalProxyLancet;
import com.bytedance.pitaya.jniwrapper.ReflectionCall;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes36.dex */
public final class PTYModelInstance implements ReflectionCall {
    public JSONObject features;
    public final String instanceID;
    public final Map<String, Float> labels;
    public final Map<String, Float> predicts;

    public final JSONObject getFeatures() {
        return this.features;
    }

    public final String getInstanceID() {
        return this.instanceID;
    }

    private final String getFeatureStr() {
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(this.features);
        Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
        return strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
    }

    private final String getLabelsStr() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        for (Map.Entry<String, Float> entry : this.labels.entrySet()) {
            jSONObject.put(entry.getKey(), entry.getValue());
        }
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
        Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
        return strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
    }

    private final String getPredictsStr() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        for (Map.Entry<String, Float> entry : this.predicts.entrySet()) {
            jSONObject.put(entry.getKey(), entry.getValue());
        }
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
        Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
        return strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
    }

    public final void updateFeatures$pitayacore_release(JSONObject json) {
        Intrinsics.checkNotNullParameter(json, "json");
        this.features = json;
    }

    public final Object getFeature(String featureName) {
        Intrinsics.checkNotNullParameter(featureName, "featureName");
        return this.features.opt(featureName);
    }

    public final void addLabel(String name, float f) {
        Intrinsics.checkNotNullParameter(name, "name");
        this.labels.put(name, Float.valueOf(f));
    }

    public final void addPredict(String name, float f) {
        Intrinsics.checkNotNullParameter(name, "name");
        this.predicts.put(name, Float.valueOf(f));
    }

    public PTYModelInstance(String instanceID, String featureStr) {
        Intrinsics.checkNotNullParameter(instanceID, "instanceID");
        Intrinsics.checkNotNullParameter(featureStr, "featureStr");
        this.instanceID = instanceID;
        this.features = new JSONObject(featureStr);
        this.labels = new LinkedHashMap();
        this.predicts = new LinkedHashMap();
    }

    public final void upload(float f, String business, int i, String tag) {
        Intrinsics.checkNotNullParameter(business, "business");
        Intrinsics.checkNotNullParameter(tag, "tag");
        IFeatureStore featureStore = PTYFeatureStoreInstance.INSTANCE.getFeatureStore();
        if (featureStore != null) {
            featureStore.upload(this, f, business, i, tag);
        }
    }
}
