package com.ss.android.ugc.aweme.im.sdk.abtest;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public final class OutShareBehaviorInfo implements Serializable {

    @SerializedName("page_info")
    public final BackFlowPageInfo backFlowInfo;

    @SerializedName("behavior_info")
    public final BehaviorInfo behaviorInfo;

    @SerializedName("dialog_event")
    public final String dialogEvent;

    @SerializedName("dialog_event_params")
    public final Map<String, String> dialogEventParams;

    @SerializedName("track_ext")
    public Map<String, String> trackExt;

    public final OutShareBehaviorInfo copy(BehaviorInfo behaviorInfo, BackFlowPageInfo backFlowPageInfo, Map<String, String> map, String str, Map<String, String> map2) {
        return new OutShareBehaviorInfo(behaviorInfo, backFlowPageInfo, map, str, map2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof OutShareBehaviorInfo)) {
            return false;
        }
        OutShareBehaviorInfo outShareBehaviorInfo = (OutShareBehaviorInfo) obj;
        return Intrinsics.areEqual(this.behaviorInfo, outShareBehaviorInfo.behaviorInfo) && Intrinsics.areEqual(this.backFlowInfo, outShareBehaviorInfo.backFlowInfo) && Intrinsics.areEqual(this.trackExt, outShareBehaviorInfo.trackExt) && Intrinsics.areEqual(this.dialogEvent, outShareBehaviorInfo.dialogEvent) && Intrinsics.areEqual(this.dialogEventParams, outShareBehaviorInfo.dialogEventParams);
    }

    public int hashCode() {
        BehaviorInfo behaviorInfo = this.behaviorInfo;
        int iHashCode = (behaviorInfo == null ? 0 : behaviorInfo.hashCode()) * 31;
        BackFlowPageInfo backFlowPageInfo = this.backFlowInfo;
        int iHashCode2 = (iHashCode + (backFlowPageInfo == null ? 0 : backFlowPageInfo.hashCode())) * 31;
        Map<String, String> map = this.trackExt;
        int iHashCode3 = (iHashCode2 + (map == null ? 0 : map.hashCode())) * 31;
        String str = this.dialogEvent;
        int iHashCode4 = (iHashCode3 + (str == null ? 0 : str.hashCode())) * 31;
        Map<String, String> map2 = this.dialogEventParams;
        return iHashCode4 + (map2 != null ? map2.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("OutShareBehaviorInfo(behaviorInfo=");
        sb.append(this.behaviorInfo);
        sb.append(", backFlowInfo=");
        sb.append(this.backFlowInfo);
        sb.append(", trackExt=");
        sb.append(this.trackExt);
        sb.append(", dialogEvent=");
        sb.append(this.dialogEvent);
        sb.append(", dialogEventParams=");
        sb.append(this.dialogEventParams);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final BackFlowPageInfo getBackFlowInfo() {
        return this.backFlowInfo;
    }

    public final BehaviorInfo getBehaviorInfo() {
        return this.behaviorInfo;
    }

    public final String getDialogEvent() {
        return this.dialogEvent;
    }

    public final Map<String, String> getDialogEventParams() {
        return this.dialogEventParams;
    }

    public final Map<String, String> getTrackExt() {
        return this.trackExt;
    }

    public OutShareBehaviorInfo() {
        this(null, null, null, null, null);
    }

    public final void setTrackExt(Map<String, String> map) {
        this.trackExt = map;
    }

    public OutShareBehaviorInfo(BehaviorInfo behaviorInfo, BackFlowPageInfo backFlowPageInfo, Map<String, String> map, String str, Map<String, String> map2) {
        this.behaviorInfo = behaviorInfo;
        this.backFlowInfo = backFlowPageInfo;
        this.trackExt = map;
        this.dialogEvent = str;
        this.dialogEventParams = map2;
    }
}
