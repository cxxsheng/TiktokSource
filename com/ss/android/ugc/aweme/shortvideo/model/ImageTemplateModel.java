package com.ss.android.ugc.aweme.shortvideo.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public final class ImageTemplateModel implements Parcelable, Serializable {
    public static final Parcelable.Creator<ImageTemplateModel> CREATOR = new Creator();

    @SerializedName("media_id")
    public String mediaId;

    @SerializedName("origin_image_path")
    public String originImagePath;

    @SerializedName("prev_edit_data_path")
    public String prevEditDataPath;

    @SerializedName("template_dir")
    public String templateDir;

    @SerializedName("template_id")
    public String templateId;

    @SerializedName("unique_id")
    public String uniqueId;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.templateId);
        dest.writeString(this.mediaId);
        dest.writeString(this.originImagePath);
        dest.writeString(this.uniqueId);
        dest.writeString(this.prevEditDataPath);
        dest.writeString(this.templateDir);
    }

    public final String getMediaId() {
        return this.mediaId;
    }

    public final String getOriginImagePath() {
        return this.originImagePath;
    }

    public final String getPrevEditDataPath() {
        return this.prevEditDataPath;
    }

    public final String getTemplateDir() {
        return this.templateDir;
    }

    public final String getTemplateId() {
        return this.templateId;
    }

    public final String getUniqueId() {
        return this.uniqueId;
    }

    public ImageTemplateModel() {
        this(null, null, null, null, null, null);
    }

    public static final class Creator implements Parcelable.Creator<ImageTemplateModel> {
        @Override // android.os.Parcelable.Creator
        public final ImageTemplateModel[] newArray(int i) {
            return new ImageTemplateModel[i];
        }

        @Override // android.os.Parcelable.Creator
        public final ImageTemplateModel createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new ImageTemplateModel(parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString());
        }
    }

    public final void setMediaId(String str) {
        this.mediaId = str;
    }

    public final void setOriginImagePath(String str) {
        this.originImagePath = str;
    }

    public final void setPrevEditDataPath(String str) {
        this.prevEditDataPath = str;
    }

    public final void setTemplateDir(String str) {
        this.templateDir = str;
    }

    public final void setTemplateId(String str) {
        this.templateId = str;
    }

    public final void setUniqueId(String str) {
        this.uniqueId = str;
    }

    public ImageTemplateModel(String str, String str2, String str3, String str4, String str5, String str6) {
        this.templateId = str;
        this.mediaId = str2;
        this.originImagePath = str3;
        this.uniqueId = str4;
        this.prevEditDataPath = str5;
        this.templateDir = str6;
    }
}
