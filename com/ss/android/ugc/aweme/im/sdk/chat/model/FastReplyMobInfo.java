package com.ss.android.ugc.aweme.im.sdk.chat.model;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public final class FastReplyMobInfo implements Serializable {
    public transient Set<String> eventMsgIdSet = new LinkedHashSet();

    @SerializedName("event_track_source_list")
    public List<String> eventTrackSourceList;

    @SerializedName("send_message_mob_params")
    public Map<String, String> sendMessageMobParams;

    @SerializedName("send_message_response_mob_params")
    public Map<String, String> sendMessageResponseMobParams;

    @SerializedName("share_event_name")
    public String shareEventName;

    public final Set<String> getEventMsgIdSet() {
        return this.eventMsgIdSet;
    }

    public final List<String> getEventTrackSourceList() {
        return this.eventTrackSourceList;
    }

    public final Map<String, String> getSendMessageMobParams() {
        return this.sendMessageMobParams;
    }

    public final Map<String, String> getSendMessageResponseMobParams() {
        return this.sendMessageResponseMobParams;
    }

    public final String getShareEventName() {
        return this.shareEventName;
    }

    public final void setEventTrackSourceList(List<String> list) {
        this.eventTrackSourceList = list;
    }

    public final void setSendMessageMobParams(Map<String, String> map) {
        this.sendMessageMobParams = map;
    }

    public final void setSendMessageResponseMobParams(Map<String, String> map) {
        this.sendMessageResponseMobParams = map;
    }

    public final void setShareEventName(String str) {
        this.shareEventName = str;
    }

    public final void setEventMsgIdSet(Set<String> set) {
        Intrinsics.checkNotNullParameter(set, "<set-?>");
        this.eventMsgIdSet = set;
    }
}
