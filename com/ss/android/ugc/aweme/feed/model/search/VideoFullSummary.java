package com.ss.android.ugc.aweme.feed.model.search;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.List;

/* loaded from: classes15.dex */
public final class VideoFullSummary implements Serializable, Parcelable {
    public static final Parcelable.Creator<VideoFullSummary> CREATOR = new C445510HSg(VideoFullSummary.class);

    @SerializedName("content_text")
    public String contentText;

    @SerializedName("prefix")
    public Prefix prefix;

    @SerializedName("sections")
    public List<VideoAbstractSections> sections;

    @SerializedName("short_answer")
    public final ShortAnswer shortAnswer;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.contentText);
        parcel.writeParcelable(this.prefix, i);
        parcel.writeTypedList(this.sections);
        parcel.writeParcelable(this.shortAnswer, i);
    }

    public VideoFullSummary() {
    }

    public final String getContentText() {
        return this.contentText;
    }

    public final Prefix getPrefix() {
        return this.prefix;
    }

    public final List<VideoAbstractSections> getSections() {
        return this.sections;
    }

    public final ShortAnswer getShortAnswer() {
        return this.shortAnswer;
    }

    public final void setContentText(String str) {
        this.contentText = str;
    }

    public final void setPrefix(Prefix prefix) {
        this.prefix = prefix;
    }

    public final void setSections(List<VideoAbstractSections> list) {
        this.sections = list;
    }

    public VideoFullSummary(Parcel parcel) {
        this.contentText = parcel.readString();
        this.prefix = (Prefix) parcel.readParcelable(Prefix.class.getClassLoader());
        this.sections = parcel.createTypedArrayList(VideoAbstractSections.CREATOR);
        this.shortAnswer = (ShortAnswer) parcel.readParcelable(ShortAnswer.class.getClassLoader());
    }
}
