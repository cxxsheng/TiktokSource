package com.ss.android.ugc.aweme.feed.model.live.vs;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.feed.model.live.LiveImageModel;
import java.io.Serializable;

/* loaded from: classes51.dex */
public class EpisodePreviewImage implements Serializable, Parcelable {
    public static final Parcelable.Creator<EpisodePreviewImage> CREATOR = new C445510HSg(EpisodePreviewImage.class);

    @SerializedName("preview_uri_down")
    public LiveImageModel previewImageDown;

    @SerializedName("preview_uri_up")
    public LiveImageModel previewImageUp;

    @SerializedName("preview_type")
    public int previewType;

    @SerializedName("preview_word_down")
    public String previewWordDown;

    @SerializedName("preview_word_up")
    public String previewWordUp;

    public static class EpisodePreviewType {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeParcelable(this.previewImageUp, i);
        parcel.writeParcelable(this.previewImageDown, i);
        parcel.writeInt(this.previewType);
        parcel.writeString(this.previewWordUp);
        parcel.writeString(this.previewWordDown);
    }

    public EpisodePreviewImage() {
    }

    public EpisodePreviewImage(Parcel parcel) {
        this.previewImageUp = (LiveImageModel) parcel.readParcelable(LiveImageModel.class.getClassLoader());
        this.previewImageDown = (LiveImageModel) parcel.readParcelable(LiveImageModel.class.getClassLoader());
        this.previewType = parcel.readInt();
        this.previewWordUp = parcel.readString();
        this.previewWordDown = parcel.readString();
    }
}
