package com.ss.android.ugc.aweme.smartvideo;

import X.C1097510eYc;
import android.os.Parcel;
import android.os.Parcelable;
import com.amap.api.col.s.cj;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.draft.DraftTransMark;
import com.ss.android.ugc.aweme.smartvideo.SVMediaItem;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes19.dex */
public final class SVMediaItem implements Parcelable {
    public static final C1097510eYc CREATOR = new Parcelable.Creator<SVMediaItem>() { // from class: X.0eYc
        @Override // android.os.Parcelable.Creator
        public final SVMediaItem[] newArray(int i) {
            return new SVMediaItem[i];
        }

        @Override // android.os.Parcelable.Creator
        public final SVMediaItem createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new SVMediaItem(parcel);
        }
    };

    @SerializedName("aiMatting")
    public final int aiMatting;

    @SerializedName(alternate = {"LIZLLL", "e"}, value = "alignMode")
    public final String alignMode;

    @SerializedName(alternate = {"LJI", "h"}, value = "cartoonType")
    public final int cartoonType;

    @SerializedName(alternate = {"LJIILIIL", "o"}, value = "crop")
    public final SVItemCrop crop;

    @SerializedName(alternate = {"LJIIL", "n"}, value = "cropScale")
    public final float cropScale;

    @SerializedName(alternate = {"LJIIIZ", cj.k}, value = "duration")
    public long duration;

    @SerializedName("gamePlayAlgorithm")
    public final String gamePlayAlgorithm;

    @SerializedName(alternate = {"LJIIIIZZ", "j"}, value = "height")
    public final int height;

    @SerializedName(alternate = {"LIZJ", "d"}, value = "isMutable")
    public final boolean isMutable;

    @SerializedName(alternate = {"LJFF", "g"}, value = "isReverse")
    public final boolean isReverse;

    @SerializedName(alternate = {"LJ", "f"}, value = "isSubVideo")
    public final boolean isSubVideo;

    @SerializedName(alternate = {"LIZ", "b"}, value = "materialId")
    public final String materialId;

    @SerializedName(alternate = {"LJIILL", "q"}, value = "mediaSrcPath")
    public final String mediaSrcPath;

    @SerializedName(alternate = {"LJIIJ", "l"}, value = "source")
    @DraftTransMark
    public String source;

    @SerializedName(alternate = {"LJIIJJI", "m"}, value = "sourceStartTime")
    public final long sourceStartTime;

    @SerializedName("targetEndTime")
    public final long targetEndTime;

    @SerializedName(alternate = {"LIZIZ", "c"}, value = "targetStartTime")
    public long targetStartTime;

    @SerializedName(alternate = {"LJIILJJIL", "p"}, value = "type")
    public final String type;

    @SerializedName("volume")
    public final float volume;

    @SerializedName(alternate = {"LJII", "i"}, value = "width")
    public final int width;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public final int getAiMatting() {
        return this.aiMatting;
    }

    public final String getAlignMode() {
        return this.alignMode;
    }

    public final int getCartoonType() {
        return this.cartoonType;
    }

    public final SVItemCrop getCrop() {
        return this.crop;
    }

    public final float getCropScale() {
        return this.cropScale;
    }

    public final long getDuration() {
        return this.duration;
    }

    public final String getGamePlayAlgorithm() {
        return this.gamePlayAlgorithm;
    }

    public final int getHeight() {
        return this.height;
    }

    public final String getMaterialId() {
        return this.materialId;
    }

    public final String getMediaSrcPath() {
        return this.mediaSrcPath;
    }

    public final String getSource() {
        return this.source;
    }

    public final long getSourceStartTime() {
        return this.sourceStartTime;
    }

    public final long getTargetEndTime() {
        return this.targetEndTime;
    }

    public final long getTargetStartTime() {
        return this.targetStartTime;
    }

    public final String getType() {
        return this.type;
    }

    public final float getVolume() {
        return this.volume;
    }

    public final int getWidth() {
        return this.width;
    }

    public final boolean isMutable() {
        return this.isMutable;
    }

    public final boolean isReverse() {
        return this.isReverse;
    }

    public final boolean isSubVideo() {
        return this.isSubVideo;
    }

    public SVMediaItem() {
        this("", 0L, false, "", false, false, 0, 0, 0, 0L, "", 0L, 0.0f, new SVItemCrop(0.0f, 0.0f, 0.0f, 0.0f), "", "", "", 0L, 0.0f, 0);
    }

    public final void setDuration(long j) {
        this.duration = j;
    }

    public final void setSource(String str) {
        this.source = str;
    }

    public final void setTargetStartTime(long j) {
        this.targetStartTime = j;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public SVMediaItem(Parcel parcel) {
        boolean z;
        boolean z2;
        boolean z3;
        Intrinsics.checkNotNullParameter(parcel, "parcel");
        String string = parcel.readString();
        string = string == null ? "" : string;
        long j = parcel.readLong();
        if (parcel.readByte() != 0) {
            z = true;
        } else {
            z = false;
        }
        String string2 = parcel.readString();
        string2 = string2 == null ? "" : string2;
        if (parcel.readByte() != 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (parcel.readByte() != 0) {
            z3 = true;
        } else {
            z3 = false;
        }
        int i = parcel.readInt();
        int i2 = parcel.readInt();
        int i3 = parcel.readInt();
        long j2 = parcel.readLong();
        String string3 = parcel.readString();
        long j3 = parcel.readLong();
        float f = parcel.readFloat();
        SVItemCrop sVItemCrop = (SVItemCrop) parcel.readParcelable(SVMediaItem.class.getClassLoader());
        sVItemCrop = sVItemCrop == null ? new SVItemCrop(0.0f, 0.0f, 1.0f, 1.0f) : sVItemCrop;
        String string4 = parcel.readString();
        string4 = string4 == null ? "" : string4;
        String string5 = parcel.readString();
        string5 = string5 == null ? "" : string5;
        String string6 = parcel.readString();
        this(string, j, z, string2, z2, z3, i, i2, i3, j2, string3, j3, f, sVItemCrop, string4, string5, string6 != null ? string6 : "", parcel.readLong(), parcel.readFloat(), parcel.readInt());
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.materialId);
        dest.writeLong(this.targetStartTime);
        dest.writeByte(this.isMutable ? (byte) 1 : (byte) 0);
        dest.writeString(this.alignMode);
        dest.writeByte(this.isSubVideo ? (byte) 1 : (byte) 0);
        dest.writeByte(this.isReverse ? (byte) 1 : (byte) 0);
        dest.writeInt(this.cartoonType);
        dest.writeInt(this.width);
        dest.writeInt(this.height);
        dest.writeLong(this.duration);
        dest.writeString(this.source);
        dest.writeLong(this.sourceStartTime);
        dest.writeFloat(this.cropScale);
        dest.writeParcelable(this.crop, i);
        dest.writeString(this.type);
        dest.writeString(this.mediaSrcPath);
        dest.writeString(this.gamePlayAlgorithm);
        dest.writeLong(this.targetEndTime);
        dest.writeFloat(this.volume);
        dest.writeInt(this.aiMatting);
    }

    public SVMediaItem(String materialId, long j, boolean z, String alignMode, boolean z2, boolean z3, int i, int i2, int i3, long j2, String str, long j3, float f, SVItemCrop crop, String type, String mediaSrcPath, String str2, long j4, float f2, int i4) {
        Intrinsics.checkNotNullParameter(materialId, "materialId");
        Intrinsics.checkNotNullParameter(alignMode, "alignMode");
        Intrinsics.checkNotNullParameter(crop, "crop");
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(mediaSrcPath, "mediaSrcPath");
        this.materialId = materialId;
        this.targetStartTime = j;
        this.isMutable = z;
        this.alignMode = alignMode;
        this.isSubVideo = z2;
        this.isReverse = z3;
        this.cartoonType = i;
        this.width = i2;
        this.height = i3;
        this.duration = j2;
        this.source = str;
        this.sourceStartTime = j3;
        this.cropScale = f;
        this.crop = crop;
        this.type = type;
        this.mediaSrcPath = mediaSrcPath;
        this.gamePlayAlgorithm = str2;
        this.targetEndTime = j4;
        this.volume = f2;
        this.aiMatting = i4;
    }
}
