package com.ss.ugc.aweme.pixelplastic;

import X.C1HDE;
import android.os.Parcel;
import android.os.Parcelable;
import com.ss.ugc.aweme.pixelplastic.ItemCrop;
import com.ss.ugc.aweme.pixelplastic.LivePhotoInfo;
import com.ss.ugc.aweme.pixelplastic.MediaItem;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes48.dex */
public final class MediaItem implements Parcelable, Serializable {
    public final String alignMode;
    public final ItemCrop crop;
    public final float cropScale;
    public final long duration;
    public final int height;
    public final LivePhotoInfo livePhotoInfo;
    public final String materialId;
    public final String materialPath;
    public final long slotDuration;
    public final int slotHeight;
    public final int slotWidth;
    public final long sourceStartTime;
    public final String type;
    public final int width;
    public static final C1HDE Companion = new Object() { // from class: X.1HDE
    };
    public static final Parcelable.Creator<MediaItem> CREATOR = new Parcelable.Creator<MediaItem>() { // from class: X.0QPz
        @Override // android.os.Parcelable.Creator
        public final MediaItem[] newArray(int i) {
            return new MediaItem[i];
        }

        @Override // android.os.Parcelable.Creator
        public final MediaItem createFromParcel(Parcel parcel) {
            LivePhotoInfo livePhotoInfoCreateFromParcel;
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            String string = parcel.readString();
            String string2 = parcel.readString();
            int i = parcel.readInt();
            int i2 = parcel.readInt();
            int i3 = parcel.readInt();
            int i4 = parcel.readInt();
            long j = parcel.readLong();
            long j2 = parcel.readLong();
            long j3 = parcel.readLong();
            float f = parcel.readFloat();
            ItemCrop itemCropCreateFromParcel = ItemCrop.CREATOR.createFromParcel(parcel);
            String string3 = parcel.readString();
            String string4 = parcel.readString();
            if (parcel.readInt() == 0) {
                livePhotoInfoCreateFromParcel = null;
            } else {
                livePhotoInfoCreateFromParcel = LivePhotoInfo.CREATOR.createFromParcel(parcel);
            }
            return new MediaItem(string, string2, i, i2, i3, i4, j, j2, j3, f, itemCropCreateFromParcel, string3, string4, livePhotoInfoCreateFromParcel);
        }
    };

    public final MediaItem copy(String materialId, String alignMode, int i, int i2, int i3, int i4, long j, long j2, long j3, float f, ItemCrop crop, String type, String materialPath, LivePhotoInfo livePhotoInfo) {
        Intrinsics.checkNotNullParameter(materialId, "materialId");
        Intrinsics.checkNotNullParameter(alignMode, "alignMode");
        Intrinsics.checkNotNullParameter(crop, "crop");
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(materialPath, "materialPath");
        return new MediaItem(materialId, alignMode, i, i2, i3, i4, j, j2, j3, f, crop, type, materialPath, livePhotoInfo);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MediaItem)) {
            return false;
        }
        MediaItem mediaItem = (MediaItem) obj;
        return Intrinsics.areEqual(this.materialId, mediaItem.materialId) && Intrinsics.areEqual(this.alignMode, mediaItem.alignMode) && this.width == mediaItem.width && this.height == mediaItem.height && this.slotWidth == mediaItem.slotWidth && this.slotHeight == mediaItem.slotHeight && this.duration == mediaItem.duration && this.slotDuration == mediaItem.slotDuration && this.sourceStartTime == mediaItem.sourceStartTime && Float.compare(this.cropScale, mediaItem.cropScale) == 0 && Intrinsics.areEqual(this.crop, mediaItem.crop) && Intrinsics.areEqual(this.type, mediaItem.type) && Intrinsics.areEqual(this.materialPath, mediaItem.materialPath) && Intrinsics.areEqual(this.livePhotoInfo, mediaItem.livePhotoInfo);
    }

    public int hashCode() {
        int iHashCode = ((((((((((this.materialId.hashCode() * 31) + this.alignMode.hashCode()) * 31) + this.width) * 31) + this.height) * 31) + this.slotWidth) * 31) + this.slotHeight) * 31;
        long j = this.duration;
        int i = (iHashCode + ((int) (j ^ (j >>> 32)))) * 31;
        long j2 = this.slotDuration;
        int i2 = (i + ((int) (j2 ^ (j2 >>> 32)))) * 31;
        long j3 = this.sourceStartTime;
        int iFloatToIntBits = (((((((((i2 + ((int) (j3 ^ (j3 >>> 32)))) * 31) + Float.floatToIntBits(this.cropScale)) * 31) + this.crop.hashCode()) * 31) + this.type.hashCode()) * 31) + this.materialPath.hashCode()) * 31;
        LivePhotoInfo livePhotoInfo = this.livePhotoInfo;
        return iFloatToIntBits + (livePhotoInfo == null ? 0 : livePhotoInfo.hashCode());
    }

    public String toString() {
        return "MediaItem(materialId=" + this.materialId + ", alignMode=" + this.alignMode + ", width=" + this.width + ", height=" + this.height + ", slotWidth=" + this.slotWidth + ", slotHeight=" + this.slotHeight + ", duration=" + this.duration + ", slotDuration=" + this.slotDuration + ", sourceStartTime=" + this.sourceStartTime + ", cropScale=" + this.cropScale + ", crop=" + this.crop + ", type=" + this.type + ", materialPath=" + this.materialPath + ", livePhotoInfo=" + this.livePhotoInfo + ')';
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.materialId);
        dest.writeString(this.alignMode);
        dest.writeInt(this.width);
        dest.writeInt(this.height);
        dest.writeInt(this.slotWidth);
        dest.writeInt(this.slotHeight);
        dest.writeLong(this.duration);
        dest.writeLong(this.slotDuration);
        dest.writeLong(this.sourceStartTime);
        dest.writeFloat(this.cropScale);
        this.crop.writeToParcel(dest, i);
        dest.writeString(this.type);
        dest.writeString(this.materialPath);
        LivePhotoInfo livePhotoInfo = this.livePhotoInfo;
        if (livePhotoInfo == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            livePhotoInfo.writeToParcel(dest, i);
        }
    }

    public final String getAlignMode() {
        return this.alignMode;
    }

    public final ItemCrop getCrop() {
        return this.crop;
    }

    public final float getCropScale() {
        return this.cropScale;
    }

    public final long getDuration() {
        return this.duration;
    }

    public final int getHeight() {
        return this.height;
    }

    public final LivePhotoInfo getLivePhotoInfo() {
        return this.livePhotoInfo;
    }

    public final String getMaterialId() {
        return this.materialId;
    }

    public final String getMaterialPath() {
        return this.materialPath;
    }

    public final long getSlotDuration() {
        return this.slotDuration;
    }

    public final int getSlotHeight() {
        return this.slotHeight;
    }

    public final int getSlotWidth() {
        return this.slotWidth;
    }

    public final long getSourceStartTime() {
        return this.sourceStartTime;
    }

    public final String getType() {
        return this.type;
    }

    public final int getWidth() {
        return this.width;
    }

    public final long slotDuration() {
        long j = this.slotDuration;
        long j2 = this.duration;
        if (j > j2) {
            return j2;
        }
        return j;
    }

    public MediaItem(String materialId, String alignMode, int i, int i2, int i3, int i4, long j, long j2, long j3, float f, ItemCrop crop, String type, String materialPath, LivePhotoInfo livePhotoInfo) {
        Intrinsics.checkNotNullParameter(materialId, "materialId");
        Intrinsics.checkNotNullParameter(alignMode, "alignMode");
        Intrinsics.checkNotNullParameter(crop, "crop");
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(materialPath, "materialPath");
        this.materialId = materialId;
        this.alignMode = alignMode;
        this.width = i;
        this.height = i2;
        this.slotWidth = i3;
        this.slotHeight = i4;
        this.duration = j;
        this.slotDuration = j2;
        this.sourceStartTime = j3;
        this.cropScale = f;
        this.crop = crop;
        this.type = type;
        this.materialPath = materialPath;
        this.livePhotoInfo = livePhotoInfo;
    }
}
