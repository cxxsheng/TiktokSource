package com.ss.android.ugc.aweme.shortvideo.newcover;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.shortvideo.newcover.NCChooseEditActivityParams;
import com.ss.ugc.aweme.creative.CoverClipParams;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public final class NCChooseEditActivityParams implements Serializable, Parcelable {
    public static final Parcelable.Creator<NCChooseEditActivityParams> CREATOR = new Parcelable.Creator<NCChooseEditActivityParams>() { // from class: X.0Ryr
        @Override // android.os.Parcelable.Creator
        public final NCChooseEditActivityParams[] newArray(int i) {
            return new NCChooseEditActivityParams[i];
        }

        @Override // android.os.Parcelable.Creator
        public final NCChooseEditActivityParams createFromParcel(Parcel parcel) {
            boolean z;
            boolean z2;
            boolean z3;
            boolean z4;
            boolean z5;
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            CoverClipParams coverClipParams = (CoverClipParams) parcel.readParcelable(NCChooseEditActivityParams.class.getClassLoader());
            String string = parcel.readString();
            if (parcel.readInt() != 0) {
                z = true;
            } else {
                z = false;
            }
            if (parcel.readInt() != 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            String string2 = parcel.readString();
            String string3 = parcel.readString();
            int i = parcel.readInt();
            int i2 = parcel.readInt();
            if (parcel.readInt() != 0) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (parcel.readInt() != 0) {
                z4 = true;
            } else {
                z4 = false;
            }
            if (parcel.readInt() != 0) {
                z5 = true;
            } else {
                z5 = false;
            }
            return new NCChooseEditActivityParams(coverClipParams, string, z, z2, string2, string3, i, i2, z3, z4, z5);
        }
    };

    @SerializedName("clipCoverParams")
    public CoverClipParams coverClipParams;

    @SerializedName("cover_timestamp")
    public String coverTimestamp;

    @SerializedName("enter_from")
    public String enterFrom;

    @SerializedName("from_change_cover")
    public boolean fromChangeCover;

    @SerializedName("has_sticker")
    public boolean hasSticker;

    @SerializedName("is_slides_big_cover")
    public boolean isNewSlidesBigCover;

    @SerializedName("is_pic_adjust")
    public boolean isPicAdjust;

    @SerializedName("is_recommend_pic")
    public boolean isRecommendPic;

    @SerializedName("pack_index")
    public int packIndex;

    @SerializedName("recommend_cover_index")
    public int recommendCoverIndex;

    @SerializedName("video_cover_source")
    public String videoCoverSource;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeParcelable(this.coverClipParams, i);
        dest.writeString(this.enterFrom);
        dest.writeInt(this.isPicAdjust ? 1 : 0);
        dest.writeInt(this.isRecommendPic ? 1 : 0);
        dest.writeString(this.videoCoverSource);
        dest.writeString(this.coverTimestamp);
        dest.writeInt(this.recommendCoverIndex);
        dest.writeInt(this.packIndex);
        dest.writeInt(this.fromChangeCover ? 1 : 0);
        dest.writeInt(this.isNewSlidesBigCover ? 1 : 0);
        dest.writeInt(this.hasSticker ? 1 : 0);
    }

    public final CoverClipParams getCoverClipParams() {
        return this.coverClipParams;
    }

    public final String getCoverTimestamp() {
        return this.coverTimestamp;
    }

    public final String getEnterFrom() {
        return this.enterFrom;
    }

    public final boolean getFromChangeCover() {
        return this.fromChangeCover;
    }

    public final boolean getHasSticker() {
        return this.hasSticker;
    }

    public final int getPackIndex() {
        return this.packIndex;
    }

    public final int getRecommendCoverIndex() {
        return this.recommendCoverIndex;
    }

    public final String getVideoCoverSource() {
        return this.videoCoverSource;
    }

    public final boolean isNewSlidesBigCover() {
        return this.isNewSlidesBigCover;
    }

    public final boolean isPicAdjust() {
        return this.isPicAdjust;
    }

    public final boolean isRecommendPic() {
        return this.isRecommendPic;
    }

    public final boolean isNormalTwicePublish() {
        return Intrinsics.areEqual(this.enterFrom, "twice_publish");
    }

    public NCChooseEditActivityParams() {
        this(null, null, false, false, "", "", -1, 0, false, false, false);
    }

    public final void setCoverClipParams(CoverClipParams coverClipParams) {
        this.coverClipParams = coverClipParams;
    }

    public final void setEnterFrom(String str) {
        this.enterFrom = str;
    }

    public final void setFromChangeCover(boolean z) {
        this.fromChangeCover = z;
    }

    public final void setHasSticker(boolean z) {
        this.hasSticker = z;
    }

    public final void setNewSlidesBigCover(boolean z) {
        this.isNewSlidesBigCover = z;
    }

    public final void setPackIndex(int i) {
        this.packIndex = i;
    }

    public final void setPicAdjust(boolean z) {
        this.isPicAdjust = z;
    }

    public final void setRecommendCoverIndex(int i) {
        this.recommendCoverIndex = i;
    }

    public final void setRecommendPic(boolean z) {
        this.isRecommendPic = z;
    }

    public final void setCoverTimestamp(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.coverTimestamp = str;
    }

    public final void setVideoCoverSource(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.videoCoverSource = str;
    }

    public NCChooseEditActivityParams(CoverClipParams coverClipParams, String str, boolean z, boolean z2, String videoCoverSource, String coverTimestamp, int i, int i2, boolean z3, boolean z4, boolean z5) {
        Intrinsics.checkNotNullParameter(videoCoverSource, "videoCoverSource");
        Intrinsics.checkNotNullParameter(coverTimestamp, "coverTimestamp");
        this.coverClipParams = coverClipParams;
        this.enterFrom = str;
        this.isPicAdjust = z;
        this.isRecommendPic = z2;
        this.videoCoverSource = videoCoverSource;
        this.coverTimestamp = coverTimestamp;
        this.recommendCoverIndex = i;
        this.packIndex = i2;
        this.fromChangeCover = z3;
        this.isNewSlidesBigCover = z4;
        this.hasSticker = z5;
    }
}
