package com.ss.android.ugc.aweme.services.composer.feature.edit.features;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.services.composer.feature.EnableMode;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public class FeatureEditorSticker implements Parcelable, Serializable {
    public static final Parcelable.Creator<FeatureEditorSticker> CREATOR = new Creator();

    @SerializedName("custom_sticker")
    public FeatureEditorCustomSticker customSticker;

    @SerializedName("enable")
    public EnableMode enable;

    @SerializedName("flash_mob")
    public FeatureEditorFlashMobSticker flashMob;

    @SerializedName("hashtag_sticker")
    public FeatureEditorHashTagSticker hashtagSticker;

    @SerializedName("info_sticker")
    public FeatureEditorInfoSticker infoSticker;

    @SerializedName("lyric_sticker")
    public FeatureEditorLyricSticker lyricSticker;

    @SerializedName("mention_sticker")
    public FeatureEditorMentionSticker mentionSticker;

    @SerializedName("new_hashtag_sticker")
    public FeatureEditorNewHashtagSticker newHashtagSticker;

    @SerializedName("poi_sticker")
    public FeatureEditorPoiSticker poiSticker;

    @SerializedName("sticker_common")
    public FeatureEditorStickerCommon stickerCommon;

    @SerializedName("text_sticker")
    public FeatureEditorTextSticker textSticker;

    @SerializedName("vote_sticker")
    public FeatureEditorVoteSticker voteSticker;

    public static final class Creator implements Parcelable.Creator<FeatureEditorSticker> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final FeatureEditorSticker createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new FeatureEditorSticker(parcel.readInt() == 0 ? null : EnableMode.valueOf(parcel.readString()), (FeatureEditorStickerCommon) parcel.readParcelable(FeatureEditorSticker.class.getClassLoader()), (FeatureEditorInfoSticker) parcel.readParcelable(FeatureEditorSticker.class.getClassLoader()), (FeatureEditorCustomSticker) parcel.readParcelable(FeatureEditorSticker.class.getClassLoader()), (FeatureEditorTextSticker) parcel.readParcelable(FeatureEditorSticker.class.getClassLoader()), (FeatureEditorHashTagSticker) parcel.readParcelable(FeatureEditorSticker.class.getClassLoader()), (FeatureEditorMentionSticker) parcel.readParcelable(FeatureEditorSticker.class.getClassLoader()), (FeatureEditorPoiSticker) parcel.readParcelable(FeatureEditorSticker.class.getClassLoader()), (FeatureEditorLyricSticker) parcel.readParcelable(FeatureEditorSticker.class.getClassLoader()), (FeatureEditorFlashMobSticker) parcel.readParcelable(FeatureEditorSticker.class.getClassLoader()), (FeatureEditorVoteSticker) parcel.readParcelable(FeatureEditorSticker.class.getClassLoader()), (FeatureEditorNewHashtagSticker) parcel.readParcelable(FeatureEditorSticker.class.getClassLoader()));
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final FeatureEditorSticker[] newArray(int i) {
            return new FeatureEditorSticker[i];
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        EnableMode enableMode = this.enable;
        if (enableMode == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeString(enableMode.name());
        }
        dest.writeParcelable(this.stickerCommon, i);
        dest.writeParcelable(this.infoSticker, i);
        dest.writeParcelable(this.customSticker, i);
        dest.writeParcelable(this.textSticker, i);
        dest.writeParcelable(this.hashtagSticker, i);
        dest.writeParcelable(this.mentionSticker, i);
        dest.writeParcelable(this.poiSticker, i);
        dest.writeParcelable(this.lyricSticker, i);
        dest.writeParcelable(this.flashMob, i);
        dest.writeParcelable(this.voteSticker, i);
        dest.writeParcelable(this.newHashtagSticker, i);
    }

    public final FeatureEditorCustomSticker getCustomSticker() {
        return this.customSticker;
    }

    public final EnableMode getEnable() {
        return this.enable;
    }

    public final FeatureEditorFlashMobSticker getFlashMob() {
        return this.flashMob;
    }

    public final FeatureEditorHashTagSticker getHashtagSticker() {
        return this.hashtagSticker;
    }

    public final FeatureEditorInfoSticker getInfoSticker() {
        return this.infoSticker;
    }

    public final FeatureEditorLyricSticker getLyricSticker() {
        return this.lyricSticker;
    }

    public final FeatureEditorMentionSticker getMentionSticker() {
        return this.mentionSticker;
    }

    public final FeatureEditorNewHashtagSticker getNewHashtagSticker() {
        return this.newHashtagSticker;
    }

    public final FeatureEditorPoiSticker getPoiSticker() {
        return this.poiSticker;
    }

    public final FeatureEditorStickerCommon getStickerCommon() {
        return this.stickerCommon;
    }

    public final FeatureEditorTextSticker getTextSticker() {
        return this.textSticker;
    }

    public final FeatureEditorVoteSticker getVoteSticker() {
        return this.voteSticker;
    }

    public FeatureEditorSticker() {
        this(null, null, null, null, null, null, null, null, null, null, null, null);
    }

    public final void setCustomSticker(FeatureEditorCustomSticker featureEditorCustomSticker) {
        this.customSticker = featureEditorCustomSticker;
    }

    public final void setEnable(EnableMode enableMode) {
        this.enable = enableMode;
    }

    public final void setFlashMob(FeatureEditorFlashMobSticker featureEditorFlashMobSticker) {
        this.flashMob = featureEditorFlashMobSticker;
    }

    public final void setHashtagSticker(FeatureEditorHashTagSticker featureEditorHashTagSticker) {
        this.hashtagSticker = featureEditorHashTagSticker;
    }

    public final void setInfoSticker(FeatureEditorInfoSticker featureEditorInfoSticker) {
        this.infoSticker = featureEditorInfoSticker;
    }

    public final void setLyricSticker(FeatureEditorLyricSticker featureEditorLyricSticker) {
        this.lyricSticker = featureEditorLyricSticker;
    }

    public final void setMentionSticker(FeatureEditorMentionSticker featureEditorMentionSticker) {
        this.mentionSticker = featureEditorMentionSticker;
    }

    public final void setNewHashtagSticker(FeatureEditorNewHashtagSticker featureEditorNewHashtagSticker) {
        this.newHashtagSticker = featureEditorNewHashtagSticker;
    }

    public final void setPoiSticker(FeatureEditorPoiSticker featureEditorPoiSticker) {
        this.poiSticker = featureEditorPoiSticker;
    }

    public final void setStickerCommon(FeatureEditorStickerCommon featureEditorStickerCommon) {
        this.stickerCommon = featureEditorStickerCommon;
    }

    public final void setTextSticker(FeatureEditorTextSticker featureEditorTextSticker) {
        this.textSticker = featureEditorTextSticker;
    }

    public final void setVoteSticker(FeatureEditorVoteSticker featureEditorVoteSticker) {
        this.voteSticker = featureEditorVoteSticker;
    }

    public FeatureEditorSticker(EnableMode enableMode, FeatureEditorStickerCommon featureEditorStickerCommon, FeatureEditorInfoSticker featureEditorInfoSticker, FeatureEditorCustomSticker featureEditorCustomSticker, FeatureEditorTextSticker featureEditorTextSticker, FeatureEditorHashTagSticker featureEditorHashTagSticker, FeatureEditorMentionSticker featureEditorMentionSticker, FeatureEditorPoiSticker featureEditorPoiSticker, FeatureEditorLyricSticker featureEditorLyricSticker, FeatureEditorFlashMobSticker featureEditorFlashMobSticker, FeatureEditorVoteSticker featureEditorVoteSticker, FeatureEditorNewHashtagSticker featureEditorNewHashtagSticker) {
        this.enable = enableMode;
        this.stickerCommon = featureEditorStickerCommon;
        this.infoSticker = featureEditorInfoSticker;
        this.customSticker = featureEditorCustomSticker;
        this.textSticker = featureEditorTextSticker;
        this.hashtagSticker = featureEditorHashTagSticker;
        this.mentionSticker = featureEditorMentionSticker;
        this.poiSticker = featureEditorPoiSticker;
        this.lyricSticker = featureEditorLyricSticker;
        this.flashMob = featureEditorFlashMobSticker;
        this.voteSticker = featureEditorVoteSticker;
        this.newHashtagSticker = featureEditorNewHashtagSticker;
    }
}
