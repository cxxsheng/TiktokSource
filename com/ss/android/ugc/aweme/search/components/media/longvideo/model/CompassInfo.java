package com.ss.android.ugc.aweme.search.components.media.longvideo.model;

import X.C1069750dpq;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.ArrayList;

/* loaded from: classes18.dex */
public final class CompassInfo {
    public static final C1069750dpq Companion = new Object() { // from class: X.0dpq
    };

    @SerializedName("album_group_id")
    public String albumGroupId;

    @SerializedName("album_id")
    public String albumId;

    @SerializedName("casts")
    public String casts;

    @SerializedName("compass_id")
    public String compassId;

    @SerializedName("album_cover")
    public UrlModel coverUrl;

    @SerializedName("is_updating")
    public boolean isUpdating;

    @SerializedName("play_forbidden_reason")
    public String playForbiddenReason;

    @SerializedName("selections")
    public ArrayList<SelectionStruct> selection;

    @SerializedName("series_id")
    public String seriesId;

    @SerializedName("tag")
    public String tag;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public String title;

    @SerializedName("total")
    public Integer total = 0;

    @SerializedName("cur_total")
    public Integer curTotal = 0;

    @SerializedName("album_type")
    public Integer albumType = 1;

    @SerializedName("play_count")
    public Long playCount = 0L;

    @SerializedName("status")
    public Integer status = 0;

    @SerializedName("play_forbidden_code")
    public Integer playForbiddenCode = 0;

    public final String getAlbumGroupId() {
        return this.albumGroupId;
    }

    public final String getAlbumId() {
        return this.albumId;
    }

    public final Integer getAlbumType() {
        return this.albumType;
    }

    public final String getCasts() {
        return this.casts;
    }

    public final String getCompassId() {
        return this.compassId;
    }

    public final UrlModel getCoverUrl() {
        return this.coverUrl;
    }

    public final Integer getCurTotal() {
        return this.curTotal;
    }

    public final Long getPlayCount() {
        return this.playCount;
    }

    public final Integer getPlayForbiddenCode() {
        return this.playForbiddenCode;
    }

    public final String getPlayForbiddenReason() {
        return this.playForbiddenReason;
    }

    public final ArrayList<SelectionStruct> getSelection() {
        return this.selection;
    }

    public final String getSeriesId() {
        return this.seriesId;
    }

    public final Integer getStatus() {
        return this.status;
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

    public final boolean isUpdating() {
        return this.isUpdating;
    }

    public final void setAlbumGroupId(String str) {
        this.albumGroupId = str;
    }

    public final void setAlbumId(String str) {
        this.albumId = str;
    }

    public final void setAlbumType(Integer num) {
        this.albumType = num;
    }

    public final void setCasts(String str) {
        this.casts = str;
    }

    public final void setCompassId(String str) {
        this.compassId = str;
    }

    public final void setCoverUrl(UrlModel urlModel) {
        this.coverUrl = urlModel;
    }

    public final void setCurTotal(Integer num) {
        this.curTotal = num;
    }

    public final void setPlayCount(Long l) {
        this.playCount = l;
    }

    public final void setPlayForbiddenCode(Integer num) {
        this.playForbiddenCode = num;
    }

    public final void setPlayForbiddenReason(String str) {
        this.playForbiddenReason = str;
    }

    public final void setSelection(ArrayList<SelectionStruct> arrayList) {
        this.selection = arrayList;
    }

    public final void setSeriesId(String str) {
        this.seriesId = str;
    }

    public final void setStatus(Integer num) {
        this.status = num;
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

    public final void setUpdating(boolean z) {
        this.isUpdating = z;
    }
}
