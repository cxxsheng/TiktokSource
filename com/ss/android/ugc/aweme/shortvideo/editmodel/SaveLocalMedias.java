package com.ss.android.ugc.aweme.shortvideo.editmodel;

import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.shortvideo.editmodel.SaveLocalMedias;
import java.io.Serializable;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class SaveLocalMedias implements Parcelable, Serializable {
    public static final Parcelable.Creator<SaveLocalMedias> CREATOR = new Parcelable.Creator<SaveLocalMedias>() { // from class: X.0GFk
        @Override // android.os.Parcelable.Creator
        public final SaveLocalMedias[] newArray(int i) {
            return new SaveLocalMedias[i];
        }

        @Override // android.os.Parcelable.Creator
        public final SaveLocalMedias createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new SaveLocalMedias(parcel.createStringArrayList(), parcel.createStringArrayList(), parcel.createStringArrayList(), parcel.createStringArrayList());
        }
    };

    @SerializedName("image_paths")
    public List<String> imagePaths;

    @SerializedName("live_photo_image")
    public List<String> livePhotoImagePaths;

    @SerializedName("live_photo_video")
    public List<String> livePhotoVideoPaths;

    @SerializedName("video_paths")
    public List<String> videoPaths;

    public final SaveLocalMedias copy(List<String> list, List<String> list2, List<String> list3, List<String> list4) {
        return new SaveLocalMedias(list, list2, list3, list4);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SaveLocalMedias)) {
            return false;
        }
        SaveLocalMedias saveLocalMedias = (SaveLocalMedias) obj;
        return Intrinsics.areEqual(this.imagePaths, saveLocalMedias.imagePaths) && Intrinsics.areEqual(this.videoPaths, saveLocalMedias.videoPaths) && Intrinsics.areEqual(this.livePhotoImagePaths, saveLocalMedias.livePhotoImagePaths) && Intrinsics.areEqual(this.livePhotoVideoPaths, saveLocalMedias.livePhotoVideoPaths);
    }

    public int hashCode() {
        List<String> list = this.imagePaths;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        List<String> list2 = this.videoPaths;
        int iHashCode2 = (iHashCode + (list2 == null ? 0 : list2.hashCode())) * 31;
        List<String> list3 = this.livePhotoImagePaths;
        int iHashCode3 = (iHashCode2 + (list3 == null ? 0 : list3.hashCode())) * 31;
        List<String> list4 = this.livePhotoVideoPaths;
        return iHashCode3 + (list4 != null ? list4.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SaveLocalMedias(imagePaths=");
        sb.append(this.imagePaths);
        sb.append(", videoPaths=");
        sb.append(this.videoPaths);
        sb.append(", livePhotoImagePaths=");
        sb.append(this.livePhotoImagePaths);
        sb.append(", livePhotoVideoPaths=");
        sb.append(this.livePhotoVideoPaths);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeStringList(this.imagePaths);
        dest.writeStringList(this.videoPaths);
        dest.writeStringList(this.livePhotoImagePaths);
        dest.writeStringList(this.livePhotoVideoPaths);
    }

    public final List<String> getImagePaths() {
        return this.imagePaths;
    }

    public final List<String> getLivePhotoImagePaths() {
        return this.livePhotoImagePaths;
    }

    public final List<String> getLivePhotoVideoPaths() {
        return this.livePhotoVideoPaths;
    }

    public final List<String> getVideoPaths() {
        return this.videoPaths;
    }

    public SaveLocalMedias() {
        this(null, null, null, null);
    }

    public final void setImagePaths(List<String> list) {
        this.imagePaths = list;
    }

    public final void setLivePhotoImagePaths(List<String> list) {
        this.livePhotoImagePaths = list;
    }

    public final void setLivePhotoVideoPaths(List<String> list) {
        this.livePhotoVideoPaths = list;
    }

    public final void setVideoPaths(List<String> list) {
        this.videoPaths = list;
    }

    public SaveLocalMedias(List<String> list, List<String> list2, List<String> list3, List<String> list4) {
        this.imagePaths = list;
        this.videoPaths = list2;
        this.livePhotoImagePaths = list3;
        this.livePhotoVideoPaths = list4;
    }
}
