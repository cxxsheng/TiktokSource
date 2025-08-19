package com.ss.android.vesdk.filterparam;

import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.vesdk.filterparam.VEVideoTransformFilterParam;

/* loaded from: classes19.dex */
public class VEVideoTransformFilterParam extends VEBaseFilterParam {
    public static final Parcelable.Creator<VEVideoTransformFilterParam> CREATOR = new Parcelable.Creator<VEVideoTransformFilterParam>() { // from class: X.0eWa
        @Override // android.os.Parcelable.Creator
        public final VEVideoTransformFilterParam[] newArray(int i) {
            return new VEVideoTransformFilterParam[i];
        }

        @Override // android.os.Parcelable.Creator
        public final VEVideoTransformFilterParam createFromParcel(Parcel parcel) {
            return new VEVideoTransformFilterParam(parcel);
        }
    };
    public float alpha;
    public long animComboEndTime;
    public String animComboPath;
    public long animComboStartTime;
    public int animEndTime;
    public long animInEndTime;
    public String animInPath;
    public long animInStartTime;
    public String animJsonParam;
    public long animOutEndTime;
    public String animOutPath;
    public long animOutStartTime;
    public String animPath;
    public int animStartTime;
    public String blendModePath;
    public int borderColor;
    public int borderWidth;
    public float degree;
    public boolean disableInsideScale;
    public int mirror;
    public float scaleFactor;
    public float transX;
    public float transY;
    public int transformType;

    public enum paramType {
        UPDATE_VIDEO_TRANSFORM,
        UPDATE_VIDEO_ANIMATION,
        UPDATE_VIDEO_ANIMATION_AND_ANIMATION,
        UPDATE_VIDEO_ANIMATION_NEW
    }

    @Override // com.ss.android.vesdk.filterparam.VEBaseFilterParam, android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public VEVideoTransformFilterParam() {
        this.animInPath = "";
        this.animOutPath = "";
        this.animComboPath = "";
        this.filterName = "canvas blend";
        this.filterType = 15;
        this.filterDurationType = 1;
        this.scaleFactor = 1.0f;
        this.alpha = 1.0f;
        this.animPath = "";
        this.blendModePath = "";
        this.animJsonParam = "";
        this.transformType = paramType.UPDATE_VIDEO_TRANSFORM.ordinal();
        this.borderColor = -1;
        this.borderWidth = 0;
    }

    @Override // com.ss.android.vesdk.filterparam.VEBaseFilterParam
    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("VEVideoTransformFilterParam{scaleFactor=");
        sb.append(this.scaleFactor);
        sb.append(", disableInsideScale=");
        sb.append(this.disableInsideScale);
        sb.append(", degree=");
        sb.append(this.degree);
        sb.append(", transX=");
        sb.append(this.transX);
        sb.append(", transY=");
        sb.append(this.transY);
        sb.append(", mirror=");
        sb.append(this.mirror);
        sb.append(", blendModePath='");
        sb.append(this.blendModePath);
        sb.append('\'');
        sb.append(", alpha=");
        sb.append(this.alpha);
        sb.append(", animPath='");
        sb.append(this.animPath);
        sb.append('\'');
        sb.append(", animStartTime=");
        sb.append(this.animStartTime);
        sb.append(", animEndTime=");
        sb.append(this.animEndTime);
        sb.append(", animInPath='");
        sb.append(this.animInPath);
        sb.append('\'');
        sb.append(", animInStartTime='");
        sb.append(this.animInStartTime);
        sb.append('\'');
        sb.append(", animInEndTime='");
        sb.append(this.animInEndTime);
        sb.append('\'');
        sb.append(", animOutPath='");
        sb.append(this.animOutPath);
        sb.append('\'');
        sb.append(", animOutStartTime='");
        sb.append(this.animOutStartTime);
        sb.append('\'');
        sb.append(", animOutEndTime='");
        sb.append(this.animOutEndTime);
        sb.append('\'');
        sb.append(", animComboPath='");
        sb.append(this.animComboPath);
        sb.append('\'');
        sb.append(", animComboStartTime='");
        sb.append(this.animComboStartTime);
        sb.append('\'');
        sb.append(", animComboEndTime='");
        sb.append(this.animComboEndTime);
        sb.append('\'');
        sb.append(", animJsonParam=");
        sb.append(this.animJsonParam);
        sb.append(", transformType=");
        sb.append(this.transformType);
        sb.append(", filterType=");
        sb.append(this.filterType);
        sb.append(", filterName='");
        sb.append(this.filterName);
        sb.append('\'');
        sb.append(", filterDurationType=");
        sb.append(this.filterDurationType);
        sb.append('\'');
        sb.append(", borderColor =");
        sb.append(this.borderColor);
        sb.append('\'');
        sb.append(", borderWidth =");
        sb.append(this.borderWidth);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public VEVideoTransformFilterParam(Parcel parcel) {
        boolean z;
        super(parcel);
        this.animInPath = "";
        this.animOutPath = "";
        this.animComboPath = "";
        this.scaleFactor = parcel.readFloat();
        if (parcel.readByte() != 0) {
            z = true;
        } else {
            z = false;
        }
        this.disableInsideScale = z;
        this.degree = parcel.readFloat();
        this.transX = parcel.readFloat();
        this.transY = parcel.readFloat();
        this.mirror = parcel.readInt();
        this.blendModePath = parcel.readString();
        this.alpha = parcel.readFloat();
        this.animPath = parcel.readString();
        this.animStartTime = parcel.readInt();
        this.animEndTime = parcel.readInt();
        this.animJsonParam = parcel.readString();
        this.transformType = parcel.readInt();
        this.borderColor = parcel.readInt();
        this.borderWidth = parcel.readInt();
        this.animInPath = parcel.readString();
        this.animInStartTime = parcel.readLong();
        this.animInEndTime = parcel.readLong();
        this.animOutPath = parcel.readString();
        this.animOutStartTime = parcel.readLong();
        this.animOutEndTime = parcel.readLong();
        this.animComboPath = parcel.readString();
        this.animComboStartTime = parcel.readLong();
        this.animComboEndTime = parcel.readLong();
    }

    @Override // com.ss.android.vesdk.filterparam.VEBaseFilterParam, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeFloat(this.scaleFactor);
        parcel.writeByte(this.disableInsideScale ? (byte) 1 : (byte) 0);
        parcel.writeFloat(this.degree);
        parcel.writeFloat(this.transX);
        parcel.writeFloat(this.transY);
        parcel.writeInt(this.mirror);
        parcel.writeString(this.blendModePath);
        parcel.writeFloat(this.alpha);
        parcel.writeString(this.animPath);
        parcel.writeInt(this.animStartTime);
        parcel.writeInt(this.animEndTime);
        parcel.writeString(this.animJsonParam);
        parcel.writeInt(this.transformType);
        parcel.writeInt(this.borderColor);
        parcel.writeInt(this.borderWidth);
        parcel.writeString(this.animInPath);
        parcel.writeLong(this.animInStartTime);
        parcel.writeLong(this.animInEndTime);
        parcel.writeString(this.animOutPath);
        parcel.writeLong(this.animOutStartTime);
        parcel.writeLong(this.animOutEndTime);
        parcel.writeString(this.animComboPath);
        parcel.writeLong(this.animComboStartTime);
        parcel.writeLong(this.animComboEndTime);
    }
}
