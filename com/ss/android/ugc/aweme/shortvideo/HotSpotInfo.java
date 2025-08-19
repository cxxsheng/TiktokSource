package com.ss.android.ugc.aweme.shortvideo;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.shortvideo.HotSpotInfo;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public final class HotSpotInfo implements Parcelable, Serializable {
    public static final Parcelable.Creator<HotSpotInfo> CREATOR = new Parcelable.Creator<HotSpotInfo>() { // from class: X.0U4U
        @Override // android.os.Parcelable.Creator
        public final HotSpotInfo[] newArray(int i) {
            return new HotSpotInfo[i];
        }

        @Override // android.os.Parcelable.Creator
        public final HotSpotInfo createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            parcel.readInt();
            return new HotSpotInfo();
        }
    };

    @SerializedName("header")
    public String header;

    @SerializedName("icon_text")
    public String iconText;

    @SerializedName("rank")
    public String rank;

    @SerializedName("sentence")
    public String sentence;

    @SerializedName("sentence_id")
    public String sentenceId;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeInt(1);
    }

    public final String getHeader() {
        return this.header;
    }

    public final String getIconText() {
        return this.iconText;
    }

    public final String getRank() {
        return this.rank;
    }

    public final String getSentence() {
        return this.sentence;
    }

    public final String getSentenceId() {
        return this.sentenceId;
    }

    public final void setHeader(String str) {
        this.header = str;
    }

    public final void setIconText(String str) {
        this.iconText = str;
    }

    public final void setRank(String str) {
        this.rank = str;
    }

    public final void setSentence(String str) {
        this.sentence = str;
    }

    public final void setSentenceId(String str) {
        this.sentenceId = str;
    }
}
