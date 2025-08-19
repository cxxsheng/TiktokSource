package com.bytedance.livesdk.profile.model;

import X.C0UUM;
import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.livesdkapi.depend.model.live.episode.AlbumItem;
import com.bytedance.common.utility.collection.CollectionUtils;
import com.google.gson.annotations.SerializedName;

/* loaded from: classes16.dex */
public final class VSProfileHeadInfoData {

    @SerializedName("dark_cover")
    public ImageModel darkCover;

    @SerializedName("light_cover")
    public ImageModel lightCover;

    @SerializedName("multi_season_label")
    public C0UUM mMultiSeasonLabel;

    @SerializedName("profile_card")
    public AlbumItem profileCard;

    public final ImageModel getDarkCover() {
        return this.darkCover;
    }

    public final ImageModel getLightCover() {
        return this.lightCover;
    }

    public final C0UUM getMMultiSeasonLabel() {
        return this.mMultiSeasonLabel;
    }

    public final AlbumItem getProfileCard() {
        return this.profileCard;
    }

    public final boolean isMultiSeasonAvailable() {
        C0UUM c0uum = this.mMultiSeasonLabel;
        if (c0uum != null && !CollectionUtils.isEmpty(c0uum.LIZ())) {
            return true;
        }
        return false;
    }

    public final void setDarkCover(ImageModel imageModel) {
        this.darkCover = imageModel;
    }

    public final void setLightCover(ImageModel imageModel) {
        this.lightCover = imageModel;
    }

    public final void setMMultiSeasonLabel(C0UUM c0uum) {
        this.mMultiSeasonLabel = c0uum;
    }

    public final void setProfileCard(AlbumItem albumItem) {
        this.profileCard = albumItem;
    }
}
