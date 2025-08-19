package com.ss.android.ugc.aweme.feed.model.comment;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.List;

/* loaded from: classes18.dex */
public final class ConvertFeedbackDetailModel implements Serializable, Parcelable {
    public static final Parcelable.Creator<ConvertFeedbackDetailModel> CREATOR = new C445510HSg(ConvertFeedbackDetailModel.class);

    @SerializedName("applause_rate")
    public final double applauseRate;

    @SerializedName("desc")
    public final String desc;

    @SerializedName("feedback_count")
    public final long feedbackCount;

    @SerializedName("feedback_tag")
    public final List<String> feedbackTag;

    @SerializedName("icon_url")
    public final String iconUrl;

    @SerializedName("negative_rate")
    public final double negativeRate;

    @SerializedName("tip")
    public final String tip;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeStringList(this.feedbackTag);
        parcel.writeLong(this.feedbackCount);
        parcel.writeDouble(this.applauseRate);
        parcel.writeString(this.iconUrl);
        parcel.writeString(this.desc);
        parcel.writeDouble(this.negativeRate);
        parcel.writeString(this.tip);
    }

    public ConvertFeedbackDetailModel() {
    }

    public final double getApplauseRate() {
        return this.applauseRate;
    }

    public final String getDesc() {
        return this.desc;
    }

    public final long getFeedbackCount() {
        return this.feedbackCount;
    }

    public final List<String> getFeedbackTag() {
        return this.feedbackTag;
    }

    public final String getIconUrl() {
        return this.iconUrl;
    }

    public final double getNegativeRate() {
        return this.negativeRate;
    }

    public final String getTip() {
        return this.tip;
    }

    public ConvertFeedbackDetailModel(Parcel parcel) {
        this.feedbackTag = parcel.createStringArrayList();
        this.feedbackCount = parcel.readLong();
        this.applauseRate = parcel.readDouble();
        this.iconUrl = parcel.readString();
        this.desc = parcel.readString();
        this.negativeRate = parcel.readDouble();
        this.tip = parcel.readString();
    }
}
