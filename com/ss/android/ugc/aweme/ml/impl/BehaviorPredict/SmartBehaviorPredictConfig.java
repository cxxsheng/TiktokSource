package com.ss.android.ugc.aweme.ml.impl.BehaviorPredict;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.ml.infra.SmartSceneConfig;
import java.util.List;

/* loaded from: classes36.dex */
public final class SmartBehaviorPredictConfig extends SmartSceneConfig {

    @SerializedName("real_monitor_events")
    public List<String> realMonitorEvents;

    @SerializedName("trigger_by_default")
    public boolean triggerByDefault;

    @SerializedName("trigger_event_type")
    public List<String> triggerEventType;

    public final List<String> getRealMonitorEvents() {
        return this.realMonitorEvents;
    }

    public final boolean getTriggerByDefault() {
        return this.triggerByDefault;
    }

    public final List<String> getTriggerEventType() {
        return this.triggerEventType;
    }

    @Override // com.ss.android.ugc.aweme.ml.infra.SmartSceneConfig
    public String toString() {
        return super.toString();
    }

    public SmartBehaviorPredictConfig() {
        setScene("smart_behavior_predict_service");
        this.outType = "multi_task";
        this.nextRealCnt = 5;
        this.triggerByDefault = true;
    }

    public final void setRealMonitorEvents(List<String> list) {
        this.realMonitorEvents = list;
    }

    public final void setTriggerByDefault(boolean z) {
        this.triggerByDefault = z;
    }

    public final void setTriggerEventType(List<String> list) {
        this.triggerEventType = list;
    }
}
