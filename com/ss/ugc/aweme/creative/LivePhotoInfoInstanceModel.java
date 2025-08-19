package com.ss.ugc.aweme.creative;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.ugc.aweme.creative.LivePhotoInfoInstanceModel;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public class LivePhotoInfoInstanceModel implements Parcelable, Serializable {
    public static final Parcelable.Creator<LivePhotoInfoInstanceModel> CREATOR = new Parcelable.Creator<LivePhotoInfoInstanceModel>() { // from class: X.0FoR
        @Override // android.os.Parcelable.Creator
        public final LivePhotoInfoInstanceModel[] newArray(int i) {
            return new LivePhotoInfoInstanceModel[i];
        }

        @Override // android.os.Parcelable.Creator
        public final LivePhotoInfoInstanceModel createFromParcel(Parcel parcel) {
            boolean z;
            boolean z2;
            boolean z3;
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            int i = parcel.readInt();
            String string = parcel.readString();
            String string2 = parcel.readString();
            if (parcel.readInt() != 0) {
                z = true;
            } else {
                z = false;
            }
            if (parcel.readInt() != 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (parcel.readInt() != 0) {
                z3 = true;
            } else {
                z3 = false;
            }
            return new LivePhotoInfoInstanceModel(i, string, string2, z, z2, z3, parcel.readString(), parcel.readString(), parcel.readDouble(), parcel.readDouble(), parcel.readDouble(), parcel.readDouble());
        }
    };

    @SerializedName("compressed_image_file_path")
    public String compressedImageFilePath;

    @SerializedName("did_handle_live_photo_to_image_album")
    public boolean didHandleLivePhotoToImageAlbum;

    @SerializedName("disable_cache_live_mode")
    public boolean disableCacheLiveMode;

    @SerializedName("image_album_live_photoMode")
    public int imageAlbumLivePhotomode;

    @SerializedName("image_duration")
    public double imageDuration;

    @SerializedName("image_height")
    public double imageHeight;

    @SerializedName("image_scale")
    public double imageScale;

    @SerializedName("image_width")
    public double imageWidth;

    @SerializedName("is_multi_live_photo")
    public boolean isMultiLivePhoto;

    @SerializedName("live_photo_image_sourceUrl")
    public String livePhotoImageSourceurl;

    @SerializedName("live_photo_video_sourceUrl")
    public String livePhotoVideoSourceurl;

    @SerializedName("phAsset_local_identifier")
    public String phassetLocalIdentifier;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeInt(this.imageAlbumLivePhotomode);
        dest.writeString(this.livePhotoVideoSourceurl);
        dest.writeString(this.livePhotoImageSourceurl);
        dest.writeInt(this.didHandleLivePhotoToImageAlbum ? 1 : 0);
        dest.writeInt(this.disableCacheLiveMode ? 1 : 0);
        dest.writeInt(this.isMultiLivePhoto ? 1 : 0);
        dest.writeString(this.phassetLocalIdentifier);
        dest.writeString(this.compressedImageFilePath);
        dest.writeDouble(this.imageWidth);
        dest.writeDouble(this.imageHeight);
        dest.writeDouble(this.imageScale);
        dest.writeDouble(this.imageDuration);
    }

    public final String getCompressedImageFilePath() {
        return this.compressedImageFilePath;
    }

    public final boolean getDidHandleLivePhotoToImageAlbum() {
        return this.didHandleLivePhotoToImageAlbum;
    }

    public final boolean getDisableCacheLiveMode() {
        return this.disableCacheLiveMode;
    }

    public final int getImageAlbumLivePhotomode() {
        return this.imageAlbumLivePhotomode;
    }

    public final double getImageDuration() {
        return this.imageDuration;
    }

    public final double getImageHeight() {
        return this.imageHeight;
    }

    public final double getImageScale() {
        return this.imageScale;
    }

    public final double getImageWidth() {
        return this.imageWidth;
    }

    public final String getLivePhotoImageSourceurl() {
        return this.livePhotoImageSourceurl;
    }

    public final String getLivePhotoVideoSourceurl() {
        return this.livePhotoVideoSourceurl;
    }

    public final String getPhassetLocalIdentifier() {
        return this.phassetLocalIdentifier;
    }

    public final boolean isMultiLivePhoto() {
        return this.isMultiLivePhoto;
    }

    public LivePhotoInfoInstanceModel() {
        this(0, "", "", false, false, false, "", "", 0.0d, 0.0d, 0.0d, 0.0d);
    }

    public final void setDidHandleLivePhotoToImageAlbum(boolean z) {
        this.didHandleLivePhotoToImageAlbum = z;
    }

    public final void setDisableCacheLiveMode(boolean z) {
        this.disableCacheLiveMode = z;
    }

    public final void setImageAlbumLivePhotomode(int i) {
        this.imageAlbumLivePhotomode = i;
    }

    public final void setImageDuration(double d) {
        this.imageDuration = d;
    }

    public final void setImageHeight(double d) {
        this.imageHeight = d;
    }

    public final void setImageScale(double d) {
        this.imageScale = d;
    }

    public final void setImageWidth(double d) {
        this.imageWidth = d;
    }

    public final void setMultiLivePhoto(boolean z) {
        this.isMultiLivePhoto = z;
    }

    public final void setCompressedImageFilePath(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.compressedImageFilePath = str;
    }

    public final void setLivePhotoImageSourceurl(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.livePhotoImageSourceurl = str;
    }

    public final void setLivePhotoVideoSourceurl(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.livePhotoVideoSourceurl = str;
    }

    public final void setPhassetLocalIdentifier(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.phassetLocalIdentifier = str;
    }

    public LivePhotoInfoInstanceModel(int i, String livePhotoVideoSourceurl, String livePhotoImageSourceurl, boolean z, boolean z2, boolean z3, String phassetLocalIdentifier, String compressedImageFilePath, double d, double d2, double d3, double d4) {
        Intrinsics.checkNotNullParameter(livePhotoVideoSourceurl, "livePhotoVideoSourceurl");
        Intrinsics.checkNotNullParameter(livePhotoImageSourceurl, "livePhotoImageSourceurl");
        Intrinsics.checkNotNullParameter(phassetLocalIdentifier, "phassetLocalIdentifier");
        Intrinsics.checkNotNullParameter(compressedImageFilePath, "compressedImageFilePath");
        this.imageAlbumLivePhotomode = i;
        this.livePhotoVideoSourceurl = livePhotoVideoSourceurl;
        this.livePhotoImageSourceurl = livePhotoImageSourceurl;
        this.didHandleLivePhotoToImageAlbum = z;
        this.disableCacheLiveMode = z2;
        this.isMultiLivePhoto = z3;
        this.phassetLocalIdentifier = phassetLocalIdentifier;
        this.compressedImageFilePath = compressedImageFilePath;
        this.imageWidth = d;
        this.imageHeight = d2;
        this.imageScale = d3;
        this.imageDuration = d4;
    }
}
