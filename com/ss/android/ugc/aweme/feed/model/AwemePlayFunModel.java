package com.ss.android.ugc.aweme.feed.model;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes40.dex */
public final class AwemePlayFunModel implements Serializable, Parcelable {
    public static final Parcelable.Creator<AwemePlayFunModel> CREATOR = new C445510HSg(AwemePlayFunModel.class);

    @SerializedName("angle")
    public final int angle;

    @SerializedName("end_duration")
    public final float endDuration;

    @SerializedName("end_image")
    public final UrlModel endImage;

    @SerializedName("image_info")
    public final UrlModel imageInfo;

    @SerializedName("conversion_area")
    public final NewButtonInfo newButtonInfo;

    @SerializedName("position_x")
    public final float positionX;

    @SerializedName("position_y")
    public final float positionY;

    @SerializedName("show_duration")
    public final float showDuration;

    @SerializedName("show_time")
    public final float showTime;

    @SerializedName("size")
    public final float size;

    @SerializedName("start_duration")
    public final float startDuration;

    @SerializedName("start_image")
    public final UrlModel startImage;

    @SerializedName("tips")
    public final String tips;

    @SerializedName("type")
    public final int type;

    public AwemePlayFunModel(Parcel parcel) {
        this.imageInfo = (UrlModel) parcel.readParcelable(UrlModel.class.getClassLoader());
        this.tips = parcel.readString();
        this.startDuration = parcel.readFloat();
        this.endDuration = parcel.readFloat();
        this.showDuration = parcel.readFloat();
        this.showTime = parcel.readFloat();
        this.positionX = parcel.readFloat();
        this.positionY = parcel.readFloat();
        this.size = parcel.readFloat();
        this.angle = parcel.readInt();
        this.newButtonInfo = (NewButtonInfo) parcel.readParcelable(NewButtonInfo.class.getClassLoader());
        this.startImage = (UrlModel) parcel.readParcelable(UrlModel.class.getClassLoader());
        this.endImage = (UrlModel) parcel.readParcelable(UrlModel.class.getClassLoader());
        this.type = parcel.readInt();
    }

    public final AwemePlayFunModel copy(UrlModel urlModel, String str, float f, float f2, float f3, float f4, float f5, float f6, float f7, int i, NewButtonInfo newButtonInfo, UrlModel urlModel2, UrlModel urlModel3, int i2) {
        return new AwemePlayFunModel(urlModel, str, f, f2, f3, f4, f5, f6, f7, i, newButtonInfo, urlModel2, urlModel3, i2);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AwemePlayFunModel)) {
            return false;
        }
        AwemePlayFunModel awemePlayFunModel = (AwemePlayFunModel) obj;
        return Intrinsics.areEqual(this.imageInfo, awemePlayFunModel.imageInfo) && Intrinsics.areEqual(this.tips, awemePlayFunModel.tips) && Float.compare(this.startDuration, awemePlayFunModel.startDuration) == 0 && Float.compare(this.endDuration, awemePlayFunModel.endDuration) == 0 && Float.compare(this.showDuration, awemePlayFunModel.showDuration) == 0 && Float.compare(this.showTime, awemePlayFunModel.showTime) == 0 && Float.compare(this.positionX, awemePlayFunModel.positionX) == 0 && Float.compare(this.positionY, awemePlayFunModel.positionY) == 0 && Float.compare(this.size, awemePlayFunModel.size) == 0 && this.angle == awemePlayFunModel.angle && Intrinsics.areEqual(this.newButtonInfo, awemePlayFunModel.newButtonInfo) && Intrinsics.areEqual(this.startImage, awemePlayFunModel.startImage) && Intrinsics.areEqual(this.endImage, awemePlayFunModel.endImage) && this.type == awemePlayFunModel.type;
    }

    public int hashCode() {
        UrlModel urlModel = this.imageInfo;
        int iHashCode = (urlModel == null ? 0 : urlModel.hashCode()) * 31;
        String str = this.tips;
        int iHashCode2 = (((((((((((((((((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + Float.floatToIntBits(this.startDuration)) * 31) + Float.floatToIntBits(this.endDuration)) * 31) + Float.floatToIntBits(this.showDuration)) * 31) + Float.floatToIntBits(this.showTime)) * 31) + Float.floatToIntBits(this.positionX)) * 31) + Float.floatToIntBits(this.positionY)) * 31) + Float.floatToIntBits(this.size)) * 31) + this.angle) * 31;
        NewButtonInfo newButtonInfo = this.newButtonInfo;
        int iHashCode3 = (iHashCode2 + (newButtonInfo == null ? 0 : newButtonInfo.hashCode())) * 31;
        UrlModel urlModel2 = this.startImage;
        int iHashCode4 = (iHashCode3 + (urlModel2 == null ? 0 : urlModel2.hashCode())) * 31;
        UrlModel urlModel3 = this.endImage;
        return ((iHashCode4 + (urlModel3 != null ? urlModel3.hashCode() : 0)) * 31) + this.type;
    }

    public String toString() {
        return "AwemePlayFunModel(imageInfo=" + this.imageInfo + ", tips=" + this.tips + ", startDuration=" + this.startDuration + ", endDuration=" + this.endDuration + ", showDuration=" + this.showDuration + ", showTime=" + this.showTime + ", positionX=" + this.positionX + ", positionY=" + this.positionY + ", size=" + this.size + ", angle=" + this.angle + ", newButtonInfo=" + this.newButtonInfo + ", startImage=" + this.startImage + ", endImage=" + this.endImage + ", type=" + this.type + ')';
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeParcelable(this.imageInfo, i);
        parcel.writeString(this.tips);
        parcel.writeFloat(this.startDuration);
        parcel.writeFloat(this.endDuration);
        parcel.writeFloat(this.showDuration);
        parcel.writeFloat(this.showTime);
        parcel.writeFloat(this.positionX);
        parcel.writeFloat(this.positionY);
        parcel.writeFloat(this.size);
        parcel.writeInt(this.angle);
        parcel.writeParcelable(this.newButtonInfo, i);
        parcel.writeParcelable(this.startImage, i);
        parcel.writeParcelable(this.endImage, i);
        parcel.writeInt(this.type);
    }

    public final int getAngle() {
        return this.angle;
    }

    public final float getEndDuration() {
        return this.endDuration;
    }

    public final UrlModel getEndImage() {
        return this.endImage;
    }

    public final UrlModel getImageInfo() {
        return this.imageInfo;
    }

    public final NewButtonInfo getNewButtonInfo() {
        return this.newButtonInfo;
    }

    public final float getPositionX() {
        return this.positionX;
    }

    public final float getPositionY() {
        return this.positionY;
    }

    public final float getShowDuration() {
        return this.showDuration;
    }

    public final float getShowTime() {
        return this.showTime;
    }

    public final float getSize() {
        return this.size;
    }

    public final float getStartDuration() {
        return this.startDuration;
    }

    public final UrlModel getStartImage() {
        return this.startImage;
    }

    public final String getTips() {
        return this.tips;
    }

    public final int getType() {
        return this.type;
    }

    public AwemePlayFunModel(UrlModel urlModel, String str, float f, float f2, float f3, float f4, float f5, float f6, float f7, int i, NewButtonInfo newButtonInfo, UrlModel urlModel2, UrlModel urlModel3, int i2) {
        this.imageInfo = urlModel;
        this.tips = str;
        this.startDuration = f;
        this.endDuration = f2;
        this.showDuration = f3;
        this.showTime = f4;
        this.positionX = f5;
        this.positionY = f6;
        this.size = f7;
        this.angle = i;
        this.newButtonInfo = newButtonInfo;
        this.startImage = urlModel2;
        this.endImage = urlModel3;
        this.type = i2;
    }
}
