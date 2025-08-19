package com.ss.android.ugc.aweme.lvideo.theater.newui.model;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.feed.model.LogPbBean;
import com.ss.android.ugc.aweme.lvideo.EntTheaterBlockStruct;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.List;

/* loaded from: classes45.dex */
public final class EntTheaterResp extends BaseResponse {

    @SerializedName("block_list")
    public List<EntTheaterBlockStruct> blockList;

    @SerializedName("guide_bar_config")
    public TheaterGuidBarConfig guideBarConfig;

    @SerializedName("log_pb")
    public LogPbBean logPB;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public String pageTitle;

    @SerializedName("skin_config")
    public EntTheaterSkinConfig skinConfig;

    public final List<EntTheaterBlockStruct> getBlockList() {
        return this.blockList;
    }

    public final TheaterGuidBarConfig getGuideBarConfig() {
        return this.guideBarConfig;
    }

    public final LogPbBean getLogPB() {
        return this.logPB;
    }

    public final String getPageTitle() {
        return this.pageTitle;
    }

    public final EntTheaterSkinConfig getSkinConfig() {
        return this.skinConfig;
    }

    public final void setBlockList(List<EntTheaterBlockStruct> list) {
        this.blockList = list;
    }

    public final void setGuideBarConfig(TheaterGuidBarConfig theaterGuidBarConfig) {
        this.guideBarConfig = theaterGuidBarConfig;
    }

    public final void setLogPB(LogPbBean logPbBean) {
        this.logPB = logPbBean;
    }

    public final void setPageTitle(String str) {
        this.pageTitle = str;
    }

    public final void setSkinConfig(EntTheaterSkinConfig entTheaterSkinConfig) {
        this.skinConfig = entTheaterSkinConfig;
    }
}
