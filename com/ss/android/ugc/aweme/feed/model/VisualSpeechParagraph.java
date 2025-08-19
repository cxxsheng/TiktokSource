package com.ss.android.ugc.aweme.feed.model;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.List;

/* loaded from: classes5.dex */
public final class VisualSpeechParagraph implements Serializable, Parcelable {
    public static final Parcelable.Creator<VisualSpeechParagraph> CREATOR = new C445510HSg(VisualSpeechParagraph.class);

    @SerializedName("end_time")
    public final long endTime;

    @SerializedName("paragraph_title")
    public final String paragraphTitle;

    @SerializedName("sentences")
    public final List<VisualSpeechSentence> sentences;

    @SerializedName("start_time")
    public final long startTime;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeTypedList(this.sentences);
        parcel.writeLong(this.startTime);
        parcel.writeLong(this.endTime);
        parcel.writeString(this.paragraphTitle);
    }

    public VisualSpeechParagraph() {
    }

    public final long getEndTime() {
        return this.endTime;
    }

    public final String getParagraphTitle() {
        return this.paragraphTitle;
    }

    public final List<VisualSpeechSentence> getSentences() {
        return this.sentences;
    }

    public final long getStartTime() {
        return this.startTime;
    }

    public VisualSpeechParagraph(Parcel parcel) {
        this.sentences = parcel.createTypedArrayList(VisualSpeechSentence.CREATOR);
        this.startTime = parcel.readLong();
        this.endTime = parcel.readLong();
        this.paragraphTitle = parcel.readString();
    }
}
