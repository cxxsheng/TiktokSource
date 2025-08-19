package com.ss.android.ugc.aweme.profile.model;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.utils.JsonToStringAdapter;
import java.io.Serializable;

/* loaded from: classes28.dex */
public class UserAwemeCover implements Serializable, Parcelable {
    public static final Parcelable.Creator<UserAwemeCover> CREATOR = new C445510HSg(UserAwemeCover.class);

    @SerializedName("aweme_info")
    @JsonAdapter(JsonToStringAdapter.class)
    public String awemeInfo;

    @SerializedName("preview_end")
    public int previewEnd;

    @SerializedName("preview_start")
    public int previewStart;

    @SerializedName("pull_text")
    public String pullText;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.awemeInfo);
        parcel.writeString(this.pullText);
        parcel.writeInt(this.previewStart);
        parcel.writeInt(this.previewEnd);
    }

    public UserAwemeCover() {
    }

    public String getAwemeInfo() {
        return this.awemeInfo;
    }

    public int getPreviewEnd() {
        return this.previewEnd;
    }

    public int getPreviewStart() {
        return this.previewStart;
    }

    public String getPullText() {
        return this.pullText;
    }

    public void setAwemeInfo(String str) {
        this.awemeInfo = str;
    }

    public void setPreviewEnd(int i) {
        this.previewEnd = i;
    }

    public void setPreviewStart(int i) {
        this.previewStart = i;
    }

    public void setPullText(String str) {
        this.pullText = str;
    }

    public UserAwemeCover(Parcel parcel) {
        this.awemeInfo = parcel.readString();
        this.pullText = parcel.readString();
        this.previewStart = parcel.readInt();
        this.previewEnd = parcel.readInt();
    }
}
