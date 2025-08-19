package com.ss.android.ugc.aweme.feed.model.search;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes15.dex */
public final class VideoSummary implements Serializable, Parcelable {
    public static final Parcelable.Creator<VideoSummary> CREATOR = new C445510HSg(VideoSummary.class);

    @SerializedName("content_text")
    public String content;

    @SerializedName("prefix")
    public VideoSummaryPrefix prefix;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.content);
        parcel.writeParcelable(this.prefix, i);
    }

    public VideoSummary() {
    }

    public final String getContent() {
        return this.content;
    }

    public final VideoSummaryPrefix getPrefix() {
        return this.prefix;
    }

    public final void setContent(String str) {
        this.content = str;
    }

    public final void setPrefix(VideoSummaryPrefix videoSummaryPrefix) {
        this.prefix = videoSummaryPrefix;
    }

    public VideoSummary(Parcel parcel) {
        this.content = parcel.readString();
        this.prefix = (VideoSummaryPrefix) parcel.readParcelable(VideoSummaryPrefix.class.getClassLoader());
    }
}
