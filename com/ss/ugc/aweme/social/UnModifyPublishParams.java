package com.ss.ugc.aweme.social;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.ugc.aweme.social.UnModifyPublishParams;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public class UnModifyPublishParams implements Parcelable, Serializable {
    public static final Parcelable.Creator<UnModifyPublishParams> CREATOR = new Parcelable.Creator<UnModifyPublishParams>() { // from class: X.0LKM
        @Override // android.os.Parcelable.Creator
        public final UnModifyPublishParams[] newArray(int i) {
            return new UnModifyPublishParams[i];
        }

        @Override // android.os.Parcelable.Creator
        public final UnModifyPublishParams createFromParcel(Parcel parcel) {
            Integer numValueOf;
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            String string = parcel.readString();
            if (parcel.readInt() == 0) {
                numValueOf = null;
            } else {
                numValueOf = Integer.valueOf(parcel.readInt());
            }
            return new UnModifyPublishParams(string, numValueOf, parcel.readString(), parcel.readString());
        }
    };

    @SerializedName("related_review_content")
    public String relatedReviewContent;

    @SerializedName("share_from")
    public String shareFrom;

    @SerializedName("story_source_type")
    public Integer storySourceType;

    @SerializedName("vs_extra")
    public String vsExtra;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int i) {
        int iIntValue;
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.relatedReviewContent);
        Integer num = this.storySourceType;
        if (num == null) {
            iIntValue = 0;
        } else {
            dest.writeInt(1);
            iIntValue = num.intValue();
        }
        dest.writeInt(iIntValue);
        dest.writeString(this.shareFrom);
        dest.writeString(this.vsExtra);
    }

    public final String getRelatedReviewContent() {
        return this.relatedReviewContent;
    }

    public final String getShareFrom() {
        return this.shareFrom;
    }

    public final Integer getStorySourceType() {
        return this.storySourceType;
    }

    public final String getVsExtra() {
        return this.vsExtra;
    }

    public UnModifyPublishParams() {
        this(null, null, null, null);
    }

    public final void setRelatedReviewContent(String str) {
        this.relatedReviewContent = str;
    }

    public final void setShareFrom(String str) {
        this.shareFrom = str;
    }

    public final void setStorySourceType(Integer num) {
        this.storySourceType = num;
    }

    public final void setVsExtra(String str) {
        this.vsExtra = str;
    }

    public UnModifyPublishParams(String str, Integer num, String str2, String str3) {
        this.relatedReviewContent = str;
        this.storySourceType = num;
        this.shareFrom = str2;
        this.vsExtra = str3;
    }
}
