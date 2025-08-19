package com.ss.android.ugc.aweme.feed.model.search;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.feed.model.VisualSpeechParagraph;
import java.io.Serializable;
import java.util.List;

/* loaded from: classes15.dex */
public final class VideoFullText implements Serializable, Parcelable {
    public static final Parcelable.Creator<VideoFullText> CREATOR = new C445510HSg(VideoFullText.class);

    @SerializedName("button_text")
    public String buttonText;

    @SerializedName("display_title")
    public String displayTitle;

    @SerializedName("video_full_data_para")
    public List<VisualSpeechParagraph> fullTextParagraph;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.displayTitle);
        parcel.writeString(this.buttonText);
        parcel.writeTypedList(this.fullTextParagraph);
    }

    public final String getButtonText() {
        return this.buttonText;
    }

    public final String getDisplayTitle() {
        return this.displayTitle;
    }

    public final List<VisualSpeechParagraph> getFullTextParagraph() {
        return this.fullTextParagraph;
    }

    public VideoFullText() {
        this.displayTitle = "";
        this.buttonText = "";
    }

    public final void setButtonText(String str) {
        this.buttonText = str;
    }

    public final void setDisplayTitle(String str) {
        this.displayTitle = str;
    }

    public final void setFullTextParagraph(List<VisualSpeechParagraph> list) {
        this.fullTextParagraph = list;
    }

    public VideoFullText(Parcel parcel) {
        this.displayTitle = "";
        this.buttonText = "";
        this.displayTitle = parcel.readString();
        this.buttonText = parcel.readString();
        this.fullTextParagraph = parcel.createTypedArrayList(VisualSpeechParagraph.CREATOR);
    }
}
