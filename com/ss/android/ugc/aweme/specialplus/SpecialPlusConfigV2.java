package com.ss.android.ugc.aweme.specialplus;

import com.google.gson.annotations.SerializedName;

/* loaded from: classes47.dex */
public final class SpecialPlusConfigV2 {

    @SerializedName("enable")
    public boolean enable;

    @SerializedName("forbid_activity")
    public boolean forbidActivity;

    @SerializedName("forbid_random_sticker")
    public boolean forbidRandomSticker;

    @SerializedName("static_img_mask_on")
    public boolean staticImgMaskOn;

    @SerializedName("version")
    public int version;

    @SerializedName("valid_times")
    public SpecialPlusTimePeriod[] validTime = new SpecialPlusTimePeriod[0];

    @SerializedName("show_count_everyday")
    public int showCountEveryday = 3;

    @SerializedName("show_count_activity_duration")
    public int showCountActivity = -1;

    @SerializedName("cold_start_delay_show")
    public long coldStartDelayShow = 5000;

    @SerializedName("animation_url")
    public String animUrl = "";

    @SerializedName("static_img_url")
    public String imgUrl = "";

    @SerializedName("static_img_duration")
    public long staticImgDuration = 5000;

    @SerializedName("random_sticker_ids")
    public String[] stickerIds = new String[0];

    @SerializedName("static_sticker_id")
    public String staticStickerId = "";

    @SerializedName("schema")
    public String schema = "aweme://studio/create?type=use_sticker&enter_from=direct_shoot&enter_method=click_plus_landing";

    @SerializedName("max_skip_times")
    public int maxSkipTimes = 7;

    @SerializedName("suppression_days")
    public int suppressionDays = 3;

    public final String getAnimUrl() {
        return this.animUrl;
    }

    public final long getColdStartDelayShow() {
        return this.coldStartDelayShow;
    }

    public final boolean getEnable() {
        return this.enable;
    }

    public final boolean getForbidActivity() {
        return this.forbidActivity;
    }

    public final boolean getForbidRandomSticker() {
        return this.forbidRandomSticker;
    }

    public final String getImgUrl() {
        return this.imgUrl;
    }

    public final int getMaxSkipTimes() {
        return this.maxSkipTimes;
    }

    public final String getSchema() {
        return this.schema;
    }

    public final int getShowCountActivity() {
        return this.showCountActivity;
    }

    public final int getShowCountEveryday() {
        return this.showCountEveryday;
    }

    public final long getStaticImgDuration() {
        return this.staticImgDuration;
    }

    public final boolean getStaticImgMaskOn() {
        return this.staticImgMaskOn;
    }

    public final String getStaticStickerId() {
        return this.staticStickerId;
    }

    public final String[] getStickerIds() {
        return this.stickerIds;
    }

    public final int getSuppressionDays() {
        return this.suppressionDays;
    }

    public final SpecialPlusTimePeriod[] getValidTime() {
        return this.validTime;
    }

    public final int getVersion() {
        return this.version;
    }

    public final void setAnimUrl(String str) {
        this.animUrl = str;
    }

    public final void setColdStartDelayShow(long j) {
        this.coldStartDelayShow = j;
    }

    public final void setEnable(boolean z) {
        this.enable = z;
    }

    public final void setForbidActivity(boolean z) {
        this.forbidActivity = z;
    }

    public final void setForbidRandomSticker(boolean z) {
        this.forbidRandomSticker = z;
    }

    public final void setImgUrl(String str) {
        this.imgUrl = str;
    }

    public final void setMaxSkipTimes(int i) {
        this.maxSkipTimes = i;
    }

    public final void setSchema(String str) {
        this.schema = str;
    }

    public final void setShowCountActivity(int i) {
        this.showCountActivity = i;
    }

    public final void setShowCountEveryday(int i) {
        this.showCountEveryday = i;
    }

    public final void setStaticImgDuration(long j) {
        this.staticImgDuration = j;
    }

    public final void setStaticImgMaskOn(boolean z) {
        this.staticImgMaskOn = z;
    }

    public final void setStaticStickerId(String str) {
        this.staticStickerId = str;
    }

    public final void setStickerIds(String[] strArr) {
        this.stickerIds = strArr;
    }

    public final void setSuppressionDays(int i) {
        this.suppressionDays = i;
    }

    public final void setValidTime(SpecialPlusTimePeriod[] specialPlusTimePeriodArr) {
        this.validTime = specialPlusTimePeriodArr;
    }

    public final void setVersion(int i) {
        this.version = i;
    }
}
