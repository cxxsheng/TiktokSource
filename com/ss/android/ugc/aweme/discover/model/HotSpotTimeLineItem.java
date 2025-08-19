package com.ss.android.ugc.aweme.discover.model;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes22.dex */
public final class HotSpotTimeLineItem implements Serializable {

    @SerializedName("cover")
    public String cover;

    @SerializedName("event_time")
    public long eventTime;

    @SerializedName("hotspot_info")
    public HotSearchItem hotspotInfo;

    @SerializedName("hotspot_word")
    public String hotspotWord;

    @SerializedName("id")
    public long itemId;

    @SerializedName("item_id_str")
    public String itemIdStr;

    @SerializedName("schema")
    public final String schema;

    @SerializedName("video_info")
    public HotSpotTimeLineItemVideo timeLineItemVideo;

    @SerializedName("type")
    public int type;

    @SerializedName("label")
    public String label = "";

    @SerializedName("desc")
    public String desc = "";

    public final String getCover() {
        return this.cover;
    }

    public final String getDesc() {
        return this.desc;
    }

    public final long getEventTime() {
        return this.eventTime;
    }

    public final HotSearchItem getHotspotInfo() {
        return this.hotspotInfo;
    }

    public final String getHotspotWord() {
        return this.hotspotWord;
    }

    public final long getItemId() {
        return this.itemId;
    }

    public final String getItemIdStr() {
        return this.itemIdStr;
    }

    public final String getLabel() {
        return this.label;
    }

    public final String getSchema() {
        return this.schema;
    }

    public final HotSpotTimeLineItemVideo getTimeLineItemVideo() {
        return this.timeLineItemVideo;
    }

    public final int getType() {
        return this.type;
    }

    public final void setCover(String str) {
        this.cover = str;
    }

    public final void setDesc(String str) {
        this.desc = str;
    }

    public final void setEventTime(long j) {
        this.eventTime = j;
    }

    public final void setHotspotInfo(HotSearchItem hotSearchItem) {
        this.hotspotInfo = hotSearchItem;
    }

    public final void setHotspotWord(String str) {
        this.hotspotWord = str;
    }

    public final void setItemId(long j) {
        this.itemId = j;
    }

    public final void setItemIdStr(String str) {
        this.itemIdStr = str;
    }

    public final void setLabel(String str) {
        this.label = str;
    }

    public final void setTimeLineItemVideo(HotSpotTimeLineItemVideo hotSpotTimeLineItemVideo) {
        this.timeLineItemVideo = hotSpotTimeLineItemVideo;
    }

    public final void setType(int i) {
        this.type = i;
    }
}
