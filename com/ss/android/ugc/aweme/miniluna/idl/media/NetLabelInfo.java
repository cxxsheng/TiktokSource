package com.ss.android.ugc.aweme.miniluna.idl.media;

import com.google.gson.annotations.SerializedName;
import java.util.List;

/* loaded from: classes42.dex */
public final class NetLabelInfo {

    @SerializedName("is_original")
    public final Boolean isOriginal;

    @SerializedName("new_release_label")
    public final LabelDetail newReleaseLabel;

    @SerializedName("on_sale")
    public final Boolean onSale;

    @SerializedName("only_vip_download")
    public final Boolean onlyVipDownload;

    @SerializedName("only_vip_playable")
    public final Boolean onlyVipPlayable;

    @SerializedName("quality_only_vip_can_download")
    public final List<String> qualityOnlyVipCanDownload;

    @SerializedName("quality_only_vip_can_play")
    public final List<String> qualityOnlyVipCanPlay;

    public final LabelDetail getNewReleaseLabel() {
        return this.newReleaseLabel;
    }

    public final Boolean getOnSale() {
        return this.onSale;
    }

    public final Boolean getOnlyVipDownload() {
        return this.onlyVipDownload;
    }

    public final Boolean getOnlyVipPlayable() {
        return this.onlyVipPlayable;
    }

    public final List<String> getQualityOnlyVipCanDownload() {
        return this.qualityOnlyVipCanDownload;
    }

    public final List<String> getQualityOnlyVipCanPlay() {
        return this.qualityOnlyVipCanPlay;
    }

    public final Boolean isOriginal() {
        return this.isOriginal;
    }
}
