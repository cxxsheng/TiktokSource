package com.ss.android.ugc.aweme.services.social.memories.sharememories.model;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.sticker.data.InteractStickerStruct;
import java.io.Serializable;
import java.util.ArrayList;

/* loaded from: classes5.dex */
public final class PublishConfig implements Serializable {

    @SerializedName("activity_video_type")
    public String activityVideoType;

    @SerializedName("anchor")
    public Anchor anchor;

    @SerializedName("flash_sticker")
    public InteractStickerStruct flashSticker;

    @SerializedName("hashtag_list")
    public ArrayList<String> hashtagList;

    @SerializedName("info_stickers")
    public ArrayList<String> infoStickers;

    @SerializedName("music_ids")
    public ArrayList<String> musicIds;

    @SerializedName("sticker_x_offset")
    public Float stickerXOffset;

    @SerializedName("sticker_y_offset")
    public Float stickerYOffset;

    public final String getActivityVideoType() {
        return this.activityVideoType;
    }

    public final Anchor getAnchor() {
        return this.anchor;
    }

    public final InteractStickerStruct getFlashSticker() {
        return this.flashSticker;
    }

    public final ArrayList<String> getHashtagList() {
        return this.hashtagList;
    }

    public final ArrayList<String> getInfoStickers() {
        return this.infoStickers;
    }

    public final ArrayList<String> getMusicIds() {
        return this.musicIds;
    }

    public final Float getStickerXOffset() {
        return this.stickerXOffset;
    }

    public final Float getStickerYOffset() {
        return this.stickerYOffset;
    }

    public final void setActivityVideoType(String str) {
        this.activityVideoType = str;
    }

    public final void setAnchor(Anchor anchor) {
        this.anchor = anchor;
    }

    public final void setFlashSticker(InteractStickerStruct interactStickerStruct) {
        this.flashSticker = interactStickerStruct;
    }

    public final void setHashtagList(ArrayList<String> arrayList) {
        this.hashtagList = arrayList;
    }

    public final void setInfoStickers(ArrayList<String> arrayList) {
        this.infoStickers = arrayList;
    }

    public final void setMusicIds(ArrayList<String> arrayList) {
        this.musicIds = arrayList;
    }

    public final void setStickerXOffset(Float f) {
        this.stickerXOffset = f;
    }

    public final void setStickerYOffset(Float f) {
        this.stickerYOffset = f;
    }
}
