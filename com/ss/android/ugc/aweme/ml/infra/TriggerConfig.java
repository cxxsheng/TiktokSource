package com.ss.android.ugc.aweme.ml.infra;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.annotations.SerializedName;
import com.mp4parser.iso14496.part15.SyncSampleEntry;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes36.dex */
public final class TriggerConfig implements Parcelable {
    public static final Parcelable.Creator<TriggerConfig> CREATOR = new C445510HSg(TriggerConfig.class);

    @SerializedName("app_event")
    public JsonObject appEvent;
    public List<TriggerEvent> eventList;
    public long lastTriggerTime;

    @SerializedName("min_cold_launch_interval")
    public int minColdLaunchInterval;

    @SerializedName("min_interval")
    public int minInterval;

    @SerializedName("pitaya_msg")
    public JsonObject pitayaMsg;

    @SerializedName("run_after")
    public JsonObject runAfter;
    public TriggerEvent runAfterEvent;

    @SerializedName("service_name")
    public String serviceName;

    @SerializedName("skip_count")
    public int skipCount;
    public int skipTimes;

    @SerializedName("smart_event")
    public JsonObject smartEvent;

    @SerializedName("timer")
    public JsonObject timer;
    public int triggerTimes;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.minInterval);
        parcel.writeInt(this.minColdLaunchInterval);
        parcel.writeInt(this.skipCount);
        parcel.writeParcelable(this.appEvent, i);
        parcel.writeParcelable(this.smartEvent, i);
        parcel.writeParcelable(this.pitayaMsg, i);
        parcel.writeParcelable(this.timer, i);
        parcel.writeParcelable(this.runAfter, i);
        parcel.writeString(this.serviceName);
        parcel.writeInt(this.triggerTimes);
        parcel.writeInt(this.skipTimes);
        parcel.writeLong(this.lastTriggerTime);
        parcel.writeTypedList(this.eventList);
        parcel.writeParcelable(this.runAfterEvent, i);
    }

    public TriggerConfig() {
    }

    public final JsonObject getAppEvent() {
        return this.appEvent;
    }

    public final List<TriggerEvent> getEventList() {
        return this.eventList;
    }

    public final long getLastTriggerTime() {
        return this.lastTriggerTime;
    }

    public final int getMinColdLaunchInterval() {
        return this.minColdLaunchInterval;
    }

    public final int getMinInterval() {
        return this.minInterval;
    }

    public final JsonObject getPitayaMsg() {
        return this.pitayaMsg;
    }

    public final JsonObject getRunAfter() {
        return this.runAfter;
    }

    public final String getServiceName() {
        return this.serviceName;
    }

    public final int getSkipCount() {
        return this.skipCount;
    }

    public final int getSkipTimes() {
        return this.skipTimes;
    }

    public final JsonObject getSmartEvent() {
        return this.smartEvent;
    }

    public final JsonObject getTimer() {
        return this.timer;
    }

    public final int getTriggerTimes() {
        return this.triggerTimes;
    }

    public String toString() {
        return super.toString();
    }

    public final TriggerEvent getRunAfterEvent() {
        JsonObject jsonObject;
        if (this.runAfterEvent == null && (jsonObject = this.runAfter) != null) {
            this.runAfterEvent = triggerEventFromJson("trigger_by_run_delay", TriggerEventType.RUN_AFTER, jsonObject);
        }
        return this.runAfterEvent;
    }

    public final List<TriggerEvent> buildTriggerEvents() {
        List<TriggerEvent> list = this.eventList;
        if (list != null) {
            return list;
        }
        ArrayList<TriggerEvent> arrayList = new ArrayList<>();
        JsonObject jsonObject = this.appEvent;
        if (jsonObject != null) {
            buildTriggerEventsFromJson(jsonObject, TriggerEventType.APP_LOG_EVENT, arrayList);
        }
        JsonObject jsonObject2 = this.smartEvent;
        if (jsonObject2 != null) {
            buildTriggerEventsFromJson(jsonObject2, TriggerEventType.SMART_EVENT, arrayList);
        }
        JsonObject jsonObject3 = this.pitayaMsg;
        if (jsonObject3 != null) {
            buildTriggerEventsFromJson(jsonObject3, TriggerEventType.PITAYA_MSG, arrayList);
        }
        JsonObject jsonObject4 = this.timer;
        if (jsonObject4 != null) {
            buildTriggerEventsFromJson(jsonObject4, TriggerEventType.TIMER, arrayList);
        }
        this.eventList = arrayList;
        return arrayList;
    }

    public final void setAppEvent(JsonObject jsonObject) {
        this.appEvent = jsonObject;
    }

    public final void setEventList(List<TriggerEvent> list) {
        this.eventList = list;
    }

    public final void setLastTriggerTime(long j) {
        this.lastTriggerTime = j;
    }

    public final void setMinColdLaunchInterval(int i) {
        this.minColdLaunchInterval = i;
    }

    public final void setMinInterval(int i) {
        this.minInterval = i;
    }

    public final void setPitayaMsg(JsonObject jsonObject) {
        this.pitayaMsg = jsonObject;
    }

    public final void setRunAfter(JsonObject jsonObject) {
        this.runAfter = jsonObject;
    }

    public final void setServiceName(String str) {
        this.serviceName = str;
    }

    public final void setSkipCount(int i) {
        this.skipCount = i;
    }

    public final void setSkipTimes(int i) {
        this.skipTimes = i;
    }

    public final void setSmartEvent(JsonObject jsonObject) {
        this.smartEvent = jsonObject;
    }

    public final void setTimer(JsonObject jsonObject) {
        this.timer = jsonObject;
    }

    public final void setTriggerTimes(int i) {
        this.triggerTimes = i;
    }

    public TriggerConfig(Parcel parcel) {
        this.minInterval = parcel.readInt();
        this.minColdLaunchInterval = parcel.readInt();
        this.skipCount = parcel.readInt();
        this.appEvent = (JsonObject) parcel.readParcelable(JsonObject.class.getClassLoader());
        this.smartEvent = (JsonObject) parcel.readParcelable(JsonObject.class.getClassLoader());
        this.pitayaMsg = (JsonObject) parcel.readParcelable(JsonObject.class.getClassLoader());
        this.timer = (JsonObject) parcel.readParcelable(JsonObject.class.getClassLoader());
        this.runAfter = (JsonObject) parcel.readParcelable(JsonObject.class.getClassLoader());
        this.serviceName = parcel.readString();
        this.triggerTimes = parcel.readInt();
        this.skipTimes = parcel.readInt();
        this.lastTriggerTime = parcel.readLong();
        this.eventList = parcel.createTypedArrayList(TriggerEvent.CREATOR);
        this.runAfterEvent = (TriggerEvent) parcel.readParcelable(TriggerEvent.class.getClassLoader());
    }

    private final void buildTriggerEventsFromJson(JsonObject jsonObject, TriggerEventType triggerEventType, ArrayList<TriggerEvent> arrayList) {
        JsonObject jsonObject2;
        Set<Map.Entry<String, JsonElement>> setEntrySet = jsonObject.entrySet();
        Intrinsics.checkNotNullExpressionValue(setEntrySet, "entrySet(...)");
        Iterator<T> it = setEntrySet.iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            Object value = entry.getValue();
            if ((value instanceof JsonObject) && (jsonObject2 = (JsonObject) value) != null) {
                Object key = entry.getKey();
                Intrinsics.checkNotNullExpressionValue(key, "<get-key>(...)");
                arrayList.add(triggerEventFromJson((String) key, triggerEventType, jsonObject2));
            }
        }
    }

    private final TriggerEvent triggerEventFromJson(String str, TriggerEventType triggerEventType, JsonObject jsonObject) {
        JsonObject asJsonObject;
        String asString;
        String asString2;
        TriggerEvent triggerEvent = new TriggerEvent(str, triggerEventType);
        JsonElement jsonElement = jsonObject.get("filter");
        if (jsonElement != null && (asString2 = jsonElement.getAsString()) != null) {
            triggerEvent.setFilter(asString2);
        }
        JsonElement jsonElement2 = jsonObject.get("delay");
        if (jsonElement2 != null) {
            triggerEvent.setDelay(jsonElement2.getAsLong());
        }
        JsonElement jsonElement3 = jsonObject.get("repeat_cnt");
        if (jsonElement3 != null) {
            triggerEvent.setRepeatCnt(jsonElement3.getAsInt());
        }
        JsonElement jsonElement4 = jsonObject.get("gap_cnt");
        if (jsonElement4 != null) {
            triggerEvent.setGapCnt(jsonElement4.getAsInt());
        }
        JsonElement jsonElement5 = jsonObject.get(SyncSampleEntry.TYPE);
        if (jsonElement5 != null) {
            triggerEvent.setSync(jsonElement5.getAsBoolean());
        }
        JsonElement jsonElement6 = jsonObject.get("interval");
        if (jsonElement6 != null) {
            long asLong = jsonElement6.getAsLong();
            if (asLong >= 300) {
                triggerEvent.setInterval(asLong);
            }
        }
        JsonElement jsonElement7 = jsonObject.get("only_run_in_front");
        if (jsonElement7 != null) {
            triggerEvent.setOnlyRunInFront(jsonElement7.getAsBoolean());
        }
        JsonElement jsonElement8 = jsonObject.get("fields");
        if (jsonElement8 != null && (asString = jsonElement8.getAsString()) != null) {
            triggerEvent.setFields(asString);
        }
        JsonElement jsonElement9 = jsonObject.get("field_name_map");
        if (jsonElement9 != null && (asJsonObject = jsonElement9.getAsJsonObject()) != null) {
            triggerEvent.setFieldNameMap(asJsonObject);
        }
        JsonElement jsonElement10 = jsonObject.get("no_need_wait_next_real_cnt");
        if (jsonElement10 != null) {
            triggerEvent.setNoNeedWaitNextRealCnt(jsonElement10.getAsBoolean());
        }
        return triggerEvent;
    }
}
