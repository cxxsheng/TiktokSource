package com.ss.android.ugc.aweme.hotspot.hotflow.data.model;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.HashMap;

/* loaded from: classes14.dex */
public final class AdditionalInfoStruct implements Serializable {

    @SerializedName("billboard_header")
    public String billBoardHeader;

    @SerializedName("comment_user_tag_map")
    public HashMap<String, String> commentUserTagMap;

    @SerializedName("discussing_pv")
    public Long discussingPV;

    @SerializedName("hotlist_param")
    public String hotlistParam;

    @SerializedName("hotspot_desc")
    public String hotspotDesc;

    @SerializedName("show_loading")
    public Boolean showLoading;

    @SerializedName("vote_tags")
    public HashMap<String, String> voteTags;

    public final String getBillBoardHeader() {
        return this.billBoardHeader;
    }

    public final HashMap<String, String> getCommentUserTagMap() {
        return this.commentUserTagMap;
    }

    public final Long getDiscussingPV() {
        return this.discussingPV;
    }

    public final String getHotlistParam() {
        return this.hotlistParam;
    }

    public final String getHotspotDesc() {
        return this.hotspotDesc;
    }

    public final Boolean getShowLoading() {
        return this.showLoading;
    }

    public final HashMap<String, String> getVoteTags() {
        return this.voteTags;
    }

    public final void setBillBoardHeader(String str) {
        this.billBoardHeader = str;
    }

    public final void setCommentUserTagMap(HashMap<String, String> map) {
        this.commentUserTagMap = map;
    }

    public final void setDiscussingPV(Long l) {
        this.discussingPV = l;
    }

    public final void setHotlistParam(String str) {
        this.hotlistParam = str;
    }

    public final void setHotspotDesc(String str) {
        this.hotspotDesc = str;
    }

    public final void setShowLoading(Boolean bool) {
        this.showLoading = bool;
    }

    public final void setVoteTags(HashMap<String, String> map) {
        this.voteTags = map;
    }
}
