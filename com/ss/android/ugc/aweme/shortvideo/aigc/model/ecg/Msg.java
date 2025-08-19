package com.ss.android.ugc.aweme.shortvideo.aigc.model.ecg;

import X.C0RLC;
import com.google.gson.JsonObject;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes9.dex */
public final class Msg {
    public static final C0RLC Companion = new Object() { // from class: X.0RLC
    };
    public String actionName;
    public String actionType;
    public final Map<String, Object> extraMsg;
    public long jvmTimeStamp;
    public String threadName;
    public long timeCost;
    public final String traceId;

    public final Msg copy(String actionName, String actionType, String threadName, long j, long j2, Map<String, Object> extraMsg, String traceId) {
        Intrinsics.checkNotNullParameter(actionName, "actionName");
        Intrinsics.checkNotNullParameter(actionType, "actionType");
        Intrinsics.checkNotNullParameter(threadName, "threadName");
        Intrinsics.checkNotNullParameter(extraMsg, "extraMsg");
        Intrinsics.checkNotNullParameter(traceId, "traceId");
        return new Msg(actionName, actionType, threadName, j, j2, extraMsg, traceId);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Msg)) {
            return false;
        }
        Msg msg = (Msg) obj;
        return Intrinsics.areEqual(this.actionName, msg.actionName) && Intrinsics.areEqual(this.actionType, msg.actionType) && Intrinsics.areEqual(this.threadName, msg.threadName) && this.jvmTimeStamp == msg.jvmTimeStamp && this.timeCost == msg.timeCost && Intrinsics.areEqual(this.extraMsg, msg.extraMsg) && Intrinsics.areEqual(this.traceId, msg.traceId);
    }

    public int hashCode() {
        int iHashCode = ((((this.actionName.hashCode() * 31) + this.actionType.hashCode()) * 31) + this.threadName.hashCode()) * 31;
        long j = this.jvmTimeStamp;
        int i = (iHashCode + ((int) (j ^ (j >>> 32)))) * 31;
        long j2 = this.timeCost;
        return ((((i + ((int) (j2 ^ (j2 >>> 32)))) * 31) + this.extraMsg.hashCode()) * 31) + this.traceId.hashCode();
    }

    public final String getActionName() {
        return this.actionName;
    }

    public final String getActionType() {
        return this.actionType;
    }

    public final Map<String, Object> getExtraMsg() {
        return this.extraMsg;
    }

    public final long getJvmTimeStamp() {
        return this.jvmTimeStamp;
    }

    public final String getThreadName() {
        return this.threadName;
    }

    public final long getTimeCost() {
        return this.timeCost;
    }

    public final String getTraceId() {
        return this.traceId;
    }

    public String toString() {
        String string = getMsgJson().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    public final HashMap<String, Object> getMsgMap() {
        HashMap<String, Object> map = new HashMap<>();
        map.put("action_name", this.actionName);
        map.put("action_type", this.actionType);
        map.put("time_cost", Long.valueOf(this.timeCost));
        map.put("thread_name", this.threadName);
        map.put("jvm_time_stamp", Long.valueOf(this.jvmTimeStamp));
        map.put("trace_id", this.traceId);
        map.putAll(this.extraMsg);
        return map;
    }

    public final JsonObject getMsgJson() {
        JsonObject jsonObject = new JsonObject();
        jsonObject.addProperty("action_name", this.actionName);
        jsonObject.addProperty("action_type", this.actionType);
        jsonObject.addProperty("time_cost", Long.valueOf(this.timeCost));
        jsonObject.addProperty("thread_name", this.threadName);
        jsonObject.addProperty("jvm_time_stamp", Long.valueOf(this.jvmTimeStamp));
        jsonObject.addProperty("trace_id", this.traceId);
        for (Map.Entry<String, Object> entry : this.extraMsg.entrySet()) {
            if (entry.getValue() instanceof Boolean) {
                String key = entry.getKey();
                Object value = entry.getValue();
                Intrinsics.checkNotNull(value, "null cannot be cast to non-null type kotlin.Boolean");
                jsonObject.addProperty(key, (Boolean) value);
            } else {
                jsonObject.addProperty(entry.getKey(), entry.getValue().toString());
            }
        }
        return jsonObject;
    }

    public final void setJvmTimeStamp(long j) {
        this.jvmTimeStamp = j;
    }

    public final void setTimeCost(long j) {
        this.timeCost = j;
    }

    public final void setActionName(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.actionName = str;
    }

    public final void setActionType(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.actionType = str;
    }

    public final void setThreadName(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.threadName = str;
    }

    public Msg(String actionName, String actionType, String threadName, long j, long j2, Map<String, Object> extraMsg, String traceId) {
        Intrinsics.checkNotNullParameter(actionName, "actionName");
        Intrinsics.checkNotNullParameter(actionType, "actionType");
        Intrinsics.checkNotNullParameter(threadName, "threadName");
        Intrinsics.checkNotNullParameter(extraMsg, "extraMsg");
        Intrinsics.checkNotNullParameter(traceId, "traceId");
        this.actionName = actionName;
        this.actionType = actionType;
        this.threadName = threadName;
        this.jvmTimeStamp = j;
        this.timeCost = j2;
        this.extraMsg = extraMsg;
        this.traceId = traceId;
        if (traceId.length() > 0) {
            extraMsg.put("trace_id", traceId);
        }
    }
}
