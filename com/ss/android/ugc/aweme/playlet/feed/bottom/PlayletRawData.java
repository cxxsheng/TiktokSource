package com.ss.android.ugc.aweme.playlet.feed.bottom;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.feed.lynx.bottom.BaseRawData;

/* loaded from: classes28.dex */
public final class PlayletRawData extends BaseRawData {

    @SerializedName("current_page")
    public String currentPage;

    @SerializedName("enter_method")
    public String enterMethod;

    @SerializedName("entrance")
    public String entrance;

    @SerializedName("first_page")
    public String firstPage;

    @SerializedName("from_group_id")
    public String fromGroupId;

    @SerializedName("hide_panel")
    public Integer hidePanel;

    @SerializedName("is_trailer")
    public String isTrailer;

    @SerializedName("log_extra")
    public String logExtra;

    @SerializedName("play_video_method")
    public String playSlideMethod;

    @SerializedName("rank_num")
    public String rankNum;

    @SerializedName("series_info")
    public Object seriesInfo;

    @SerializedName("sub_enter_method")
    public String subEnterMethod;

    @SerializedName("try_endtime")
    public String tryEndTime;

    @SerializedName("try_starttime")
    public String tryStartTime;

    @SerializedName("trytime")
    public String tryTime;

    public final String getCurrentPage() {
        return this.currentPage;
    }

    public final String getEnterMethod() {
        return this.enterMethod;
    }

    public final String getEntrance() {
        return this.entrance;
    }

    public final String getFirstPage() {
        return this.firstPage;
    }

    public final String getFromGroupId() {
        return this.fromGroupId;
    }

    public final Integer getHidePanel() {
        return this.hidePanel;
    }

    public final String getLogExtra() {
        return this.logExtra;
    }

    public final String getPlaySlideMethod() {
        return this.playSlideMethod;
    }

    public final String getRankNum() {
        return this.rankNum;
    }

    public final Object getSeriesInfo() {
        return this.seriesInfo;
    }

    public final String getSubEnterMethod() {
        return this.subEnterMethod;
    }

    public final String getTryEndTime() {
        return this.tryEndTime;
    }

    public final String getTryStartTime() {
        return this.tryStartTime;
    }

    public final String getTryTime() {
        return this.tryTime;
    }

    public final String isTrailer() {
        return this.isTrailer;
    }

    public PlayletRawData() {
        super(null, null, null, false, null, null, null, 0);
        this.hidePanel = 0;
        this.currentPage = "";
    }

    public final void setCurrentPage(String str) {
        this.currentPage = str;
    }

    public final void setEnterMethod(String str) {
        this.enterMethod = str;
    }

    public final void setEntrance(String str) {
        this.entrance = str;
    }

    public final void setFirstPage(String str) {
        this.firstPage = str;
    }

    public final void setFromGroupId(String str) {
        this.fromGroupId = str;
    }

    public final void setHidePanel(Integer num) {
        this.hidePanel = num;
    }

    public final void setLogExtra(String str) {
        this.logExtra = str;
    }

    public final void setPlaySlideMethod(String str) {
        this.playSlideMethod = str;
    }

    public final void setRankNum(String str) {
        this.rankNum = str;
    }

    public final void setSeriesInfo(Object obj) {
        this.seriesInfo = obj;
    }

    public final void setSubEnterMethod(String str) {
        this.subEnterMethod = str;
    }

    public final void setTrailer(String str) {
        this.isTrailer = str;
    }

    public final void setTryEndTime(String str) {
        this.tryEndTime = str;
    }

    public final void setTryStartTime(String str) {
        this.tryStartTime = str;
    }

    public final void setTryTime(String str) {
        this.tryTime = str;
    }
}
