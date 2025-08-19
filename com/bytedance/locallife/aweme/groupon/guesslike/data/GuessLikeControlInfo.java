package com.bytedance.locallife.aweme.groupon.guesslike.data;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import java.util.List;

/* loaded from: classes17.dex */
public final class GuessLikeControlInfo {

    @SerializedName("auto_play")
    public boolean autoPlay;

    @SerializedName("cover_height")
    public double coverHeight;

    @SerializedName("cover_ratio")
    public double coverRatio;

    @SerializedName("info_area_render_order")
    public List<String> infoAreaLoadOrder;

    @SerializedName("play_priority")
    public int playPriority;

    @SerializedName("preload_covers")
    public List<? extends UrlModel> preloadCovers;

    @SerializedName("rac_schema")
    public String racSchema;

    @SerializedName("title_limit_line")
    public int titleLimitLine = 2;

    @SerializedName("title_over_length_truncation")
    public int titleOverLengthTruncation;

    @SerializedName("ui_style")
    public Integer uiStyle;

    public final boolean getAutoPlay() {
        return this.autoPlay;
    }

    public final double getCoverHeight() {
        return this.coverHeight;
    }

    public final double getCoverRatio() {
        return this.coverRatio;
    }

    public final List<String> getInfoAreaLoadOrder() {
        return this.infoAreaLoadOrder;
    }

    public final int getPlayPriority() {
        return this.playPriority;
    }

    public final List<UrlModel> getPreloadCovers() {
        return this.preloadCovers;
    }

    public final String getRacSchema() {
        return this.racSchema;
    }

    public final int getTitleLimitLine() {
        return this.titleLimitLine;
    }

    public final int getTitleOverLengthTruncation() {
        return this.titleOverLengthTruncation;
    }

    public final Integer getUiStyle() {
        return this.uiStyle;
    }

    public final void setAutoPlay(boolean z) {
        this.autoPlay = z;
    }

    public final void setCoverHeight(double d) {
        this.coverHeight = d;
    }

    public final void setCoverRatio(double d) {
        this.coverRatio = d;
    }

    public final void setInfoAreaLoadOrder(List<String> list) {
        this.infoAreaLoadOrder = list;
    }

    public final void setPlayPriority(int i) {
        this.playPriority = i;
    }

    public final void setPreloadCovers(List<? extends UrlModel> list) {
        this.preloadCovers = list;
    }

    public final void setRacSchema(String str) {
        this.racSchema = str;
    }

    public final void setTitleLimitLine(int i) {
        this.titleLimitLine = i;
    }

    public final void setTitleOverLengthTruncation(int i) {
        this.titleOverLengthTruncation = i;
    }

    public final void setUiStyle(Integer num) {
        this.uiStyle = num;
    }
}
