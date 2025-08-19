package com.bytedance.locallife.aweme.groupon.struct;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public final class HalfShowedAction {

    @SerializedName("live_screen")
    public final NearbyLiveWindowStruct liveWindowAction;

    @SerializedName("stay_feed_play")
    public final Integer stayFeedPlay;

    public final HalfShowedAction copy(NearbyLiveWindowStruct nearbyLiveWindowStruct, Integer num) {
        return new HalfShowedAction(nearbyLiveWindowStruct, num);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof HalfShowedAction)) {
            return false;
        }
        HalfShowedAction halfShowedAction = (HalfShowedAction) obj;
        return Intrinsics.areEqual(this.liveWindowAction, halfShowedAction.liveWindowAction) && Intrinsics.areEqual(this.stayFeedPlay, halfShowedAction.stayFeedPlay);
    }

    public int hashCode() {
        NearbyLiveWindowStruct nearbyLiveWindowStruct = this.liveWindowAction;
        int iHashCode = (nearbyLiveWindowStruct == null ? 0 : nearbyLiveWindowStruct.hashCode()) * 31;
        Integer num = this.stayFeedPlay;
        return iHashCode + (num != null ? num.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("HalfShowedAction(liveWindowAction=");
        sb.append(this.liveWindowAction);
        sb.append(", stayFeedPlay=");
        sb.append(this.stayFeedPlay);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final NearbyLiveWindowStruct getLiveWindowAction() {
        return this.liveWindowAction;
    }

    public final Integer getStayFeedPlay() {
        return this.stayFeedPlay;
    }

    public HalfShowedAction() {
        this(null, 0);
    }

    public HalfShowedAction(NearbyLiveWindowStruct nearbyLiveWindowStruct, Integer num) {
        this.liveWindowAction = nearbyLiveWindowStruct;
        this.stayFeedPlay = num;
    }
}
