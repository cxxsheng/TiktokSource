package com.ss.android.ugc.aweme.ml.feature.producer.time_window;

import com.bytedance.ies.im.core.exp.ImSdkSlowDbOpCostLimitSettings;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonPrimitive;
import com.google.gson.annotations.SerializedName;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes.dex */
public final class TimeWindowFeatureTrackerConfig {

    @SerializedName("feature_list")
    public JsonObject featureList;

    @SerializedName("window_enable")
    public final boolean windowEnable;
    public int windowLength;

    @SerializedName("skip_time")
    public long skipTime = ImSdkSlowDbOpCostLimitSettings.DEFAULT;

    @SerializedName("static_sample")
    public Boolean staticSample = Boolean.FALSE;
    public int windowMinGap = 16;
    public int sampleInterval = 1;
    public final HashMap<Integer, HashMap<String, HashSet<String>>> totalFeatureOrderMap = new HashMap<>();
    public final HashMap<String, HashSet<String>> totalFeatureSetExt = new HashMap<>();
    public final HashMap<String, HashSet<String>> notWindowFeatureSet = new HashMap<>();

    public final JsonObject getFeatureList() {
        return this.featureList;
    }

    public final HashMap<String, HashSet<String>> getNotWindowFeatureSet() {
        return this.notWindowFeatureSet;
    }

    public final int getSampleInterval() {
        return this.sampleInterval;
    }

    public final long getSkipTime() {
        return this.skipTime;
    }

    public final Boolean getStaticSample() {
        return this.staticSample;
    }

    public final HashMap<Integer, HashMap<String, HashSet<String>>> getTotalFeatureOrderMap() {
        return this.totalFeatureOrderMap;
    }

    public final HashMap<String, HashSet<String>> getTotalFeatureSetExt() {
        return this.totalFeatureSetExt;
    }

    public final boolean getWindowEnable() {
        return this.windowEnable;
    }

    public final int getWindowLength() {
        return this.windowLength;
    }

    public final int getWindowMinGap() {
        return this.windowMinGap;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void buildTotalFeatureList$client_ai_impl_release() throws NumberFormatException {
        int i;
        JsonObject jsonObject;
        JsonObject jsonObject2;
        JsonObject jsonObject3;
        JsonElement jsonElement;
        String asString;
        JsonObject jsonObject4 = this.featureList;
        if (jsonObject4 != null) {
            Iterator<Map.Entry<String, JsonElement>> it = jsonObject4.entrySet().iterator();
            while (it.hasNext()) {
                JsonElement value = it.next().getValue();
                if ((value instanceof JsonObject) && (jsonObject = (JsonObject) value) != null) {
                    for (Map.Entry<String, JsonElement> entry : jsonObject.entrySet()) {
                        JsonElement value2 = entry.getValue();
                        if ((value2 instanceof JsonObject) && (jsonObject2 = (JsonObject) value2) != null) {
                            String key = entry.getKey();
                            Intrinsics.checkNotNullExpressionValue(key, "<get-key>(...)");
                            int i2 = Integer.parseInt(key);
                            HashMap map = this.totalFeatureOrderMap.get(Integer.valueOf(i2));
                            if (map == null) {
                                map = new HashMap();
                            }
                            for (Map.Entry<String, JsonElement> entry2 : jsonObject2.entrySet()) {
                                JsonElement value3 = entry2.getValue();
                                if ((value3 instanceof JsonObject) && (jsonObject3 = (JsonObject) value3) != null) {
                                    String key2 = entry2.getKey();
                                    HashSet<String> hashSet = this.totalFeatureSetExt.get(key2);
                                    if (hashSet == null) {
                                        hashSet = new HashSet<>();
                                    }
                                    HashSet<String> hashSet2 = this.notWindowFeatureSet.get(key2);
                                    if (hashSet2 == null) {
                                        hashSet2 = new HashSet<>();
                                    }
                                    for (Map.Entry<String, JsonElement> entry3 : jsonObject3.entrySet()) {
                                        String key3 = entry3.getKey();
                                        HashSet hashSet3 = (HashSet) map.get(key3);
                                        if (hashSet3 == null) {
                                            hashSet3 = new HashSet();
                                        }
                                        JsonElement value4 = entry3.getValue();
                                        if ((value4 instanceof JsonPrimitive) && (jsonElement = value4) != null && (asString = jsonElement.getAsString()) != null) {
                                            Iterator it2 = StringsKt__StringsKt.split$default((CharSequence) asString, new String[]{"|"}, false, 0, 6, (Object) null).iterator();
                                            while (it2.hasNext()) {
                                                hashSet3.add(it2.next());
                                            }
                                            map.put(key3, hashSet3);
                                            if (i2 != 0) {
                                                hashSet.add(key3);
                                            } else {
                                                hashSet2.add(key3);
                                            }
                                        }
                                    }
                                    if (i2 != 0) {
                                        this.totalFeatureSetExt.put(key2, hashSet);
                                    } else {
                                        this.notWindowFeatureSet.put(key2, hashSet2);
                                    }
                                }
                            }
                            this.totalFeatureOrderMap.put(Integer.valueOf(i2), map);
                            if (i2 != 0) {
                                this.windowLength = Math.max(this.windowLength, i2);
                                this.windowMinGap = Math.min(this.windowMinGap, i2);
                            }
                        }
                    }
                }
            }
        }
        if (Intrinsics.areEqual(this.staticSample, Boolean.TRUE) && (i = this.windowMinGap) != 1) {
            this.sampleInterval = i;
        }
        if (this.windowMinGap == 16) {
            this.windowMinGap = 1;
        }
    }

    public final void setFeatureList(JsonObject jsonObject) {
        this.featureList = jsonObject;
    }

    public final void setSampleInterval(int i) {
        this.sampleInterval = i;
    }

    public final void setSkipTime(long j) {
        this.skipTime = j;
    }

    public final void setStaticSample(Boolean bool) {
        this.staticSample = bool;
    }

    public final void setWindowLength(int i) {
        this.windowLength = i;
    }

    public final void setWindowMinGap(int i) {
        this.windowMinGap = i;
    }
}
