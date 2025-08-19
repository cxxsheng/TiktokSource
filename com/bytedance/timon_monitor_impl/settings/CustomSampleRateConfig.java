package com.bytedance.timon_monitor_impl.settings;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public class CustomSampleRateConfig implements Serializable {

    @SerializedName("intercept_error")
    public final JsonObject interceptError;

    @Expose(deserialize = false, serialize = false)
    public HashMap<String, double[]> linesFormat;

    @SerializedName("monitor_error")
    public final JsonObject monitorError;

    @SerializedName("monitor_normal")
    public final JsonObject monitorNormal;

    @SerializedName("normal_rate")
    public final JsonObject normalRate;

    public final JsonObject getInterceptError() {
        return this.interceptError;
    }

    public final JsonObject getMonitorError() {
        return this.monitorError;
    }

    public final JsonObject getMonitorNormal() {
        return this.monitorNormal;
    }

    public final JsonObject getNormalRate() {
        return this.normalRate;
    }

    public CustomSampleRateConfig() {
        this(new JsonObject(), new JsonObject(), new JsonObject(), new JsonObject());
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CustomSampleRateConfig(monitorError='");
        sb.append(this.monitorError);
        sb.append("',interceptError='");
        sb.append(this.interceptError);
        sb.append("',normalRate='");
        sb.append(this.normalRate);
        sb.append("')");
        return StringBuilderCache.release(sb);
    }

    public final HashMap<String, double[]> toLineFormat() {
        HashMap<String, double[]> map = this.linesFormat;
        if (map != null) {
            return map;
        }
        this.linesFormat = new HashMap<>();
        Set<Map.Entry<String, JsonElement>> setEntrySet = this.monitorNormal.entrySet();
        Intrinsics.checkExpressionValueIsNotNull(setEntrySet, "monitorNormal.entrySet()");
        for (Map.Entry<String, JsonElement> it : setEntrySet) {
            HashMap<String, double[]> map2 = this.linesFormat;
            if (map2 == null) {
                Intrinsics.throwNpe();
            }
            Intrinsics.checkExpressionValueIsNotNull(it, "it");
            parseLineFormat(0, map2, it);
        }
        Set<Map.Entry<String, JsonElement>> setEntrySet2 = this.monitorError.entrySet();
        Intrinsics.checkExpressionValueIsNotNull(setEntrySet2, "monitorError.entrySet()");
        for (Map.Entry<String, JsonElement> it2 : setEntrySet2) {
            HashMap<String, double[]> map3 = this.linesFormat;
            if (map3 == null) {
                Intrinsics.throwNpe();
            }
            Intrinsics.checkExpressionValueIsNotNull(it2, "it");
            parseLineFormat(1, map3, it2);
        }
        Set<Map.Entry<String, JsonElement>> setEntrySet3 = this.interceptError.entrySet();
        Intrinsics.checkExpressionValueIsNotNull(setEntrySet3, "interceptError.entrySet()");
        for (Map.Entry<String, JsonElement> it3 : setEntrySet3) {
            HashMap<String, double[]> map4 = this.linesFormat;
            if (map4 == null) {
                Intrinsics.throwNpe();
            }
            Intrinsics.checkExpressionValueIsNotNull(it3, "it");
            parseLineFormat(2, map4, it3);
        }
        Set<Map.Entry<String, JsonElement>> setEntrySet4 = this.normalRate.entrySet();
        Intrinsics.checkExpressionValueIsNotNull(setEntrySet4, "normalRate.entrySet()");
        for (Map.Entry<String, JsonElement> it4 : setEntrySet4) {
            HashMap<String, double[]> map5 = this.linesFormat;
            if (map5 == null) {
                Intrinsics.throwNpe();
            }
            Intrinsics.checkExpressionValueIsNotNull(it4, "it");
            parseLineFormat(3, map5, it4);
        }
        HashMap<String, double[]> map6 = this.linesFormat;
        if (map6 == null) {
            Intrinsics.throwNpe();
        }
        return map6;
    }

    private final void parseLineFormat(int i, HashMap<String, double[]> map, Map.Entry<String, JsonElement> entry) {
        try {
            double[] dArr = map.get(entry.getKey());
            if (dArr == null) {
                dArr = new double[10];
            }
            dArr[i] = entry.getValue().getAsDouble();
            map.put(entry.getKey(), dArr);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.timon_monitor_impl.set1.CustomSampleRateConfig", "parseLineFormat", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public CustomSampleRateConfig(JsonObject jsonObject, JsonObject jsonObject2, JsonObject jsonObject3, JsonObject jsonObject4) {
        this.monitorNormal = jsonObject;
        this.monitorError = jsonObject2;
        this.interceptError = jsonObject3;
        this.normalRate = jsonObject4;
    }
}
