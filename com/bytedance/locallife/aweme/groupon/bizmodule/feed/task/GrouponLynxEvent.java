package com.bytedance.locallife.aweme.groupon.bizmodule.feed.task;

import X.C985840beV;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public final class GrouponLynxEvent {
    public static final C985840beV Companion = new C985840beV();

    @SerializedName("event_info")
    public final LynxEventInfo eventInfo;

    @SerializedName("send_type")
    public final String sendType;

    @SerializedName("target_card")
    public final List<LynxCardInfo> targetCard;

    public final GrouponLynxEvent copy(List<LynxCardInfo> list, String str, LynxEventInfo lynxEventInfo) {
        return new GrouponLynxEvent(list, str, lynxEventInfo);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof GrouponLynxEvent)) {
            return false;
        }
        GrouponLynxEvent grouponLynxEvent = (GrouponLynxEvent) obj;
        return Intrinsics.areEqual(this.targetCard, grouponLynxEvent.targetCard) && Intrinsics.areEqual(this.sendType, grouponLynxEvent.sendType) && Intrinsics.areEqual(this.eventInfo, grouponLynxEvent.eventInfo);
    }

    public int hashCode() {
        List<LynxCardInfo> list = this.targetCard;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        String str = this.sendType;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        LynxEventInfo lynxEventInfo = this.eventInfo;
        return iHashCode2 + (lynxEventInfo != null ? lynxEventInfo.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("GrouponLynxEvent(targetCard=");
        sb.append(this.targetCard);
        sb.append(", sendType=");
        sb.append(this.sendType);
        sb.append(", eventInfo=");
        sb.append(this.eventInfo);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final LynxEventInfo getEventInfo() {
        return this.eventInfo;
    }

    public final String getSendType() {
        return this.sendType;
    }

    public final List<LynxCardInfo> getTargetCard() {
        return this.targetCard;
    }

    public GrouponLynxEvent() {
        this(null, null, null);
    }

    public GrouponLynxEvent(List<LynxCardInfo> list, String str, LynxEventInfo lynxEventInfo) {
        this.targetCard = list;
        this.sendType = str;
        this.eventInfo = lynxEventInfo;
    }
}
