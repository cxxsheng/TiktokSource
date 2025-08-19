package com.ss.android.ugc.aweme.favorites.model;

import X.C1695740u7V;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.common.LogPbBean;
import com.ss.ugc.aweme.PayInfo;
import com.xiaomi.mipush.sdk.MiPushMessage;

/* loaded from: classes18.dex */
public final class CompassInfo {
    public static final C1695740u7V Companion = new C1695740u7V();

    @SerializedName("aweme_id")
    public String aid;

    @SerializedName("album_id")
    public String albumId;

    @SerializedName("casts")
    public String casts;

    @SerializedName("compass_id")
    public String compassId;

    @SerializedName("album_cover")
    public UrlModel coverUrl;

    @SerializedName("duration")
    public long duration;

    @SerializedName("episode_look_at")
    public String episodeLookAt;
    public boolean hasSendMob;

    @SerializedName("history_progress")
    public int historyProgress;

    @SerializedName("intro")
    public String intro;

    @SerializedName("label")
    public int label;

    @SerializedName("label_v2")
    public int labelV2;
    public LogPbBean logPb;

    @SerializedName("pay_info")
    public PayInfo payInfo;

    @SerializedName("scheme_url")
    public String schemeUrl;

    @SerializedName("score")
    public String score;

    @SerializedName("sub_title")
    public String subTitle;

    @SerializedName("tag")
    public String tag;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public String title;

    @SerializedName("updated_album")
    public String updatedAlbum;

    @SerializedName("total")
    public Integer total = 0;

    @SerializedName("cur_total")
    public Integer curTotal = 0;

    @SerializedName("album_type")
    public int albumType = -1;

    @SerializedName("copyright_restriction")
    public Integer copyrightRestriction = 0;

    @SerializedName("play_count")
    public Long playCount = 0L;

    @SerializedName("status")
    public int status = 1;

    @SerializedName("album_item_id")
    public String albumItemId = "";

    public final String getAid() {
        return this.aid;
    }

    public final String getAlbumId() {
        return this.albumId;
    }

    public final String getAlbumItemId() {
        return this.albumItemId;
    }

    public final int getAlbumType() {
        return this.albumType;
    }

    public final String getCasts() {
        return this.casts;
    }

    public final String getCompassId() {
        return this.compassId;
    }

    public final Integer getCopyrightRestriction() {
        return this.copyrightRestriction;
    }

    public final UrlModel getCoverUrl() {
        return this.coverUrl;
    }

    public final Integer getCurTotal() {
        return this.curTotal;
    }

    public final long getDuration() {
        return this.duration;
    }

    public final String getEpisodeLookAt() {
        return this.episodeLookAt;
    }

    public final boolean getHasSendMob() {
        return this.hasSendMob;
    }

    public final int getHistoryProgress() {
        return this.historyProgress;
    }

    public final String getIntro() {
        return this.intro;
    }

    public final int getLabel() {
        return this.label;
    }

    public final int getLabelV2() {
        return this.labelV2;
    }

    public final LogPbBean getLogPb() {
        return this.logPb;
    }

    public final PayInfo getPayInfo() {
        return this.payInfo;
    }

    public final Long getPlayCount() {
        return this.playCount;
    }

    public final String getSchemeUrl() {
        return this.schemeUrl;
    }

    public final String getScore() {
        return this.score;
    }

    public final int getStatus() {
        return this.status;
    }

    public final String getSubTitle() {
        return this.subTitle;
    }

    public final String getTag() {
        return this.tag;
    }

    public final String getTitle() {
        return this.title;
    }

    public final Integer getTotal() {
        return this.total;
    }

    public final String getUpdatedAlbum() {
        return this.updatedAlbum;
    }

    public final void setAid(String str) {
        this.aid = str;
    }

    public final void setAlbumId(String str) {
        this.albumId = str;
    }

    public final void setAlbumItemId(String str) {
        this.albumItemId = str;
    }

    public final void setAlbumType(int i) {
        this.albumType = i;
    }

    public final void setCasts(String str) {
        this.casts = str;
    }

    public final void setCompassId(String str) {
        this.compassId = str;
    }

    public final void setCopyrightRestriction(Integer num) {
        this.copyrightRestriction = num;
    }

    public final void setCoverUrl(UrlModel urlModel) {
        this.coverUrl = urlModel;
    }

    public final void setCurTotal(Integer num) {
        this.curTotal = num;
    }

    public final void setDuration(long j) {
        this.duration = j;
    }

    public final void setEpisodeLookAt(String str) {
        this.episodeLookAt = str;
    }

    public final void setHasSendMob(boolean z) {
        this.hasSendMob = z;
    }

    public final void setHistoryProgress(int i) {
        this.historyProgress = i;
    }

    public final void setIntro(String str) {
        this.intro = str;
    }

    public final void setLabel(int i) {
        this.label = i;
    }

    public final void setLabelV2(int i) {
        this.labelV2 = i;
    }

    public final void setLogPb(LogPbBean logPbBean) {
        this.logPb = logPbBean;
    }

    public final void setPayInfo(PayInfo payInfo) {
        this.payInfo = payInfo;
    }

    public final void setPlayCount(Long l) {
        this.playCount = l;
    }

    public final void setSchemeUrl(String str) {
        this.schemeUrl = str;
    }

    public final void setScore(String str) {
        this.score = str;
    }

    public final void setStatus(int i) {
        this.status = i;
    }

    public final void setSubTitle(String str) {
        this.subTitle = str;
    }

    public final void setTag(String str) {
        this.tag = str;
    }

    public final void setTitle(String str) {
        this.title = str;
    }

    public final void setTotal(Integer num) {
        this.total = num;
    }

    public final void setUpdatedAlbum(String str) {
        this.updatedAlbum = str;
    }
}
