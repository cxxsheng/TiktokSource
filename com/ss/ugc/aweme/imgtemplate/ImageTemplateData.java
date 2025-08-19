package com.ss.ugc.aweme.imgtemplate;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.ugc.aweme.imgtemplate.ImageTemplateData;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public class ImageTemplateData implements Parcelable, Serializable {
    public static final Parcelable.Creator<ImageTemplateData> CREATOR = new Parcelable.Creator<ImageTemplateData>() { // from class: X.0TPw
        @Override // android.os.Parcelable.Creator
        public final ImageTemplateData[] newArray(int i) {
            return new ImageTemplateData[i];
        }

        @Override // android.os.Parcelable.Creator
        public final ImageTemplateData createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new ImageTemplateData(parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString());
        }
    };

    @SerializedName("edit_data_path")
    public String editDataPath;

    @SerializedName("image_template_id")
    public String imageTemplateId;

    @SerializedName("media_id")
    public String mediaId;

    @SerializedName("origin_img_path")
    public String originImgPath;

    @SerializedName("uniqueId")
    public String uniqueid;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.uniqueid);
        dest.writeString(this.originImgPath);
        dest.writeString(this.editDataPath);
        dest.writeString(this.imageTemplateId);
        dest.writeString(this.mediaId);
    }

    public final String getEditDataPath() {
        return this.editDataPath;
    }

    public final String getImageTemplateId() {
        return this.imageTemplateId;
    }

    public final String getMediaId() {
        return this.mediaId;
    }

    public final String getOriginImgPath() {
        return this.originImgPath;
    }

    public final String getUniqueid() {
        return this.uniqueid;
    }

    public ImageTemplateData() {
        this("", "", "", "", "");
    }

    public final void setEditDataPath(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.editDataPath = str;
    }

    public final void setImageTemplateId(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.imageTemplateId = str;
    }

    public final void setMediaId(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.mediaId = str;
    }

    public final void setOriginImgPath(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.originImgPath = str;
    }

    public final void setUniqueid(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.uniqueid = str;
    }

    public ImageTemplateData(String uniqueid, String originImgPath, String editDataPath, String imageTemplateId, String mediaId) {
        Intrinsics.checkNotNullParameter(uniqueid, "uniqueid");
        Intrinsics.checkNotNullParameter(originImgPath, "originImgPath");
        Intrinsics.checkNotNullParameter(editDataPath, "editDataPath");
        Intrinsics.checkNotNullParameter(imageTemplateId, "imageTemplateId");
        Intrinsics.checkNotNullParameter(mediaId, "mediaId");
        this.uniqueid = uniqueid;
        this.originImgPath = originImgPath;
        this.editDataPath = editDataPath;
        this.imageTemplateId = imageTemplateId;
        this.mediaId = mediaId;
    }
}
