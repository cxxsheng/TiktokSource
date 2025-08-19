package com.tt.miniapp.monitor.thread;

import java.util.ArrayList;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes48.dex */
public final class MonitorSettingModel {
    public static final Companion Companion = new Companion();
    public final String apiDispatchType;
    public final ArrayList<String> collectAppWhiteList;
    public final ArrayList<String> collectChannelWhiteList;
    public final ArrayList<String> collectDidWhiteList;
    public final long collectIntervalMs;
    public final ArrayList<Long> collectStartUpIntervalMs;
    public final ArrayList<ExecuteWarnConfig> executeWarnConfig;
    public final boolean monitorEnable;
    public final ArrayList<ScheduleWarnConfig> scheduleWarnConfig;
    public int startUpIntervalListIndex;
    public long startUpTotalInterval;
    public final int version;

    @JvmStatic
    public static final MonitorSettingModel create(JSONObject jSONObject) {
        return Companion.create(jSONObject);
    }

    public final int getStartUpIntervalListIndex() {
        return this.startUpIntervalListIndex;
    }

    public final long getStartUpTotalInterval() {
        return this.startUpTotalInterval;
    }

    public final void setStartUpIntervalListIndex(int i) {
        this.startUpIntervalListIndex = i;
    }

    public final void setStartUpTotalInterval(long j) {
        this.startUpTotalInterval = j;
    }

    public static final class Companion {
        @JvmStatic
        public final MonitorSettingModel create(JSONObject json) {
            Intrinsics.checkNotNullParameter(json, "json");
            long jOptLong = json.optLong("collect_interval_ms");
            String apiDispatchType = json.optString("api_dispatch_thread_type", "API");
            boolean zOptBoolean = json.optBoolean("monitor_enable", false);
            int iOptInt = json.optInt("version", -1);
            Intrinsics.checkNotNullExpressionValue(apiDispatchType, "apiDispatchType");
            MonitorSettingModel monitorSettingModel = new MonitorSettingModel(zOptBoolean, apiDispatchType, iOptInt, jOptLong);
            JSONArray jSONArrayOptJSONArray = json.optJSONArray("collect_startup_interval_ms");
            if (jSONArrayOptJSONArray != null) {
                int length = jSONArrayOptJSONArray.length();
                for (int i = 0; i < length; i++) {
                    monitorSettingModel.collectStartUpIntervalMs.add(Long.valueOf(jSONArrayOptJSONArray.optLong(i)));
                }
            }
            JSONArray jSONArrayOptJSONArray2 = json.optJSONArray("collect_white_list");
            if (jSONArrayOptJSONArray2 != null) {
                int length2 = jSONArrayOptJSONArray2.length();
                for (int i2 = 0; i2 < length2; i2++) {
                    monitorSettingModel.collectAppWhiteList.add(jSONArrayOptJSONArray2.optString(i2));
                }
            }
            JSONArray jSONArrayOptJSONArray3 = json.optJSONArray("collect_did_white_list");
            if (jSONArrayOptJSONArray3 != null) {
                int length3 = jSONArrayOptJSONArray3.length();
                for (int i3 = 0; i3 < length3; i3++) {
                    monitorSettingModel.collectDidWhiteList.add(jSONArrayOptJSONArray3.optString(i3));
                }
            }
            JSONArray jSONArrayOptJSONArray4 = json.optJSONArray("collect_channel_white_list");
            if (jSONArrayOptJSONArray4 != null) {
                int length4 = jSONArrayOptJSONArray4.length();
                for (int i4 = 0; i4 < length4; i4++) {
                    monitorSettingModel.collectChannelWhiteList.add(jSONArrayOptJSONArray4.optString(i4));
                }
            }
            JSONArray jSONArrayOptJSONArray5 = json.optJSONArray("execute_warn_config");
            if (jSONArrayOptJSONArray5 != null) {
                int length5 = jSONArrayOptJSONArray5.length();
                for (int i5 = 0; i5 < length5; i5++) {
                    JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray5.optJSONObject(i5);
                    if (jSONObjectOptJSONObject != null) {
                        monitorSettingModel.executeWarnConfig.add(ExecuteWarnConfig.Companion.create(jSONObjectOptJSONObject));
                    }
                }
            }
            JSONArray jSONArrayOptJSONArray6 = json.optJSONArray("schedule_warn_config");
            if (jSONArrayOptJSONArray6 != null) {
                int length6 = jSONArrayOptJSONArray6.length();
                for (int i6 = 0; i6 < length6; i6++) {
                    JSONObject jSONObjectOptJSONObject2 = jSONArrayOptJSONArray6.optJSONObject(i6);
                    if (jSONObjectOptJSONObject2 != null) {
                        monitorSettingModel.scheduleWarnConfig.add(ScheduleWarnConfig.Companion.create(jSONObjectOptJSONObject2));
                    }
                }
            }
            return monitorSettingModel;
        }
    }

    public MonitorSettingModel(boolean z, String apiDispatchType, int i, long j) {
        Intrinsics.checkNotNullParameter(apiDispatchType, "apiDispatchType");
        this.monitorEnable = z;
        this.apiDispatchType = apiDispatchType;
        this.version = i;
        this.collectIntervalMs = j;
        this.collectStartUpIntervalMs = new ArrayList<>();
        this.collectAppWhiteList = new ArrayList<>();
        this.collectDidWhiteList = new ArrayList<>();
        this.collectChannelWhiteList = new ArrayList<>();
        this.executeWarnConfig = new ArrayList<>();
        this.scheduleWarnConfig = new ArrayList<>();
    }
}
