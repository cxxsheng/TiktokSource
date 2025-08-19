package com.ss.android.ugc.aweme.shortvideo.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes9.dex */
public final class LivePhotoModel implements Parcelable, Serializable {
    public static final long serialVersionUID = 1;
    public int currentMotionPhotoDuration;
    public Effect effect;
    public volatile boolean isOpen;
    public boolean isRecordMp4;
    public int photoHeight;
    public String photoPath;
    public int photoWidth;
    public int videoHeight;
    public String videoPath;
    public int videoWidth;
    public static final Companion Companion = new Companion();
    public static final Parcelable.Creator<LivePhotoModel> CREATOR = new Creator();

    public static final class Companion {
    }

    public final LivePhotoModel copy(boolean z, Effect effect, String videoPath, int i, int i2, String photoPath, int i3, int i4, boolean z2, int i5) {
        Intrinsics.checkNotNullParameter(videoPath, "videoPath");
        Intrinsics.checkNotNullParameter(photoPath, "photoPath");
        return new LivePhotoModel(z, effect, videoPath, i, i2, photoPath, i3, i4, z2, i5);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LivePhotoModel)) {
            return false;
        }
        LivePhotoModel livePhotoModel = (LivePhotoModel) obj;
        return this.isOpen == livePhotoModel.isOpen && Intrinsics.areEqual(this.effect, livePhotoModel.effect) && Intrinsics.areEqual(this.videoPath, livePhotoModel.videoPath) && this.videoWidth == livePhotoModel.videoWidth && this.videoHeight == livePhotoModel.videoHeight && Intrinsics.areEqual(this.photoPath, livePhotoModel.photoPath) && this.photoWidth == livePhotoModel.photoWidth && this.photoHeight == livePhotoModel.photoHeight && this.isRecordMp4 == livePhotoModel.isRecordMp4 && this.currentMotionPhotoDuration == livePhotoModel.currentMotionPhotoDuration;
    }

    public int hashCode() {
        int i = (this.isOpen ? 1231 : 1237) * 31;
        Effect effect = this.effect;
        return ((((((((((((((((i + (effect == null ? 0 : effect.hashCode())) * 31) + this.videoPath.hashCode()) * 31) + this.videoWidth) * 31) + this.videoHeight) * 31) + this.photoPath.hashCode()) * 31) + this.photoWidth) * 31) + this.photoHeight) * 31) + (this.isRecordMp4 ? 1231 : 1237)) * 31) + this.currentMotionPhotoDuration;
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LivePhotoModel(isOpen=");
        sb.append(this.isOpen);
        sb.append(", effect=");
        sb.append(this.effect);
        sb.append(", videoPath=");
        sb.append(this.videoPath);
        sb.append(", videoWidth=");
        sb.append(this.videoWidth);
        sb.append(", videoHeight=");
        sb.append(this.videoHeight);
        sb.append(", photoPath=");
        sb.append(this.photoPath);
        sb.append(", photoWidth=");
        sb.append(this.photoWidth);
        sb.append(", photoHeight=");
        sb.append(this.photoHeight);
        sb.append(", isRecordMp4=");
        sb.append(this.isRecordMp4);
        sb.append(", currentMotionPhotoDuration=");
        sb.append(this.currentMotionPhotoDuration);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeInt(this.isOpen ? 1 : 0);
        dest.writeParcelable(this.effect, i);
        dest.writeString(this.videoPath);
        dest.writeInt(this.videoWidth);
        dest.writeInt(this.videoHeight);
        dest.writeString(this.photoPath);
        dest.writeInt(this.photoWidth);
        dest.writeInt(this.photoHeight);
        dest.writeInt(this.isRecordMp4 ? 1 : 0);
        dest.writeInt(this.currentMotionPhotoDuration);
    }

    public final int getCurrentMotionPhotoDuration() {
        return this.currentMotionPhotoDuration;
    }

    public final Effect getEffect() {
        return this.effect;
    }

    public final int getPhotoHeight() {
        return this.photoHeight;
    }

    public final String getPhotoPath() {
        return this.photoPath;
    }

    public final int getPhotoWidth() {
        return this.photoWidth;
    }

    public final int getVideoHeight() {
        return this.videoHeight;
    }

    public final String getVideoPath() {
        return this.videoPath;
    }

    public final int getVideoWidth() {
        return this.videoWidth;
    }

    public final boolean isOpen() {
        return this.isOpen;
    }

    public final boolean isRecordMp4() {
        return this.isRecordMp4;
    }

    public LivePhotoModel() {
        this(false, null, "", 0, 0, "", 0, 0, false, 0);
    }

    /* loaded from: classes2.dex */
    public static final class Creator implements Parcelable.Creator<LivePhotoModel> {
        @Override // android.os.Parcelable.Creator
        public final LivePhotoModel[] newArray(int i) {
            return new LivePhotoModel[i];
        }

        @Override // android.os.Parcelable.Creator
        public final LivePhotoModel createFromParcel(Parcel parcel) {
            boolean z;
            boolean z2;
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            if (parcel.readInt() != 0) {
                z = true;
            } else {
                z = false;
            }
            Effect effect = (Effect) parcel.readParcelable(LivePhotoModel.class.getClassLoader());
            String string = parcel.readString();
            int i = parcel.readInt();
            int i2 = parcel.readInt();
            String string2 = parcel.readString();
            int i3 = parcel.readInt();
            int i4 = parcel.readInt();
            if (parcel.readInt() != 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            return new LivePhotoModel(z, effect, string, i, i2, string2, i3, i4, z2, parcel.readInt());
        }
    }

    public final void setCurrentMotionPhotoDuration(int i) {
        this.currentMotionPhotoDuration = i;
    }

    public final void setEffect(Effect effect) {
        this.effect = effect;
    }

    public final void setOpen(boolean z) {
        this.isOpen = z;
    }

    public final void setPhotoHeight(int i) {
        this.photoHeight = i;
    }

    public final void setPhotoWidth(int i) {
        this.photoWidth = i;
    }

    public final void setRecordMp4(boolean z) {
        this.isRecordMp4 = z;
    }

    public final void setVideoHeight(int i) {
        this.videoHeight = i;
    }

    public final void setVideoWidth(int i) {
        this.videoWidth = i;
    }

    public final void setPhotoPath(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.photoPath = str;
    }

    public final void setVideoPath(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.videoPath = str;
    }

    public LivePhotoModel(boolean z, Effect effect, String videoPath, int i, int i2, String photoPath, int i3, int i4, boolean z2, int i5) {
        Intrinsics.checkNotNullParameter(videoPath, "videoPath");
        Intrinsics.checkNotNullParameter(photoPath, "photoPath");
        this.isOpen = z;
        this.effect = effect;
        this.videoPath = videoPath;
        this.videoWidth = i;
        this.videoHeight = i2;
        this.photoPath = photoPath;
        this.photoWidth = i3;
        this.photoHeight = i4;
        this.isRecordMp4 = z2;
        this.currentMotionPhotoDuration = i5;
    }
}
