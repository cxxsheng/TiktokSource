package com.ss.android.ugc.aweme.effect;

import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.effect.AIEffectCaptionModel;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes9.dex */
public final class AIEffectCaptionModel implements Parcelable, Serializable {
    public static final Parcelable.Creator<AIEffectCaptionModel> CREATOR = new Parcelable.Creator<AIEffectCaptionModel>() { // from class: X.0RRH
        @Override // android.os.Parcelable.Creator
        public final AIEffectCaptionModel[] newArray(int i) {
            return new AIEffectCaptionModel[i];
        }

        @Override // android.os.Parcelable.Creator
        public final AIEffectCaptionModel createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new AIEffectCaptionModel(parcel.readString(), parcel.readString(), parcel.readDouble(), parcel.readDouble(), parcel.readDouble(), parcel.readDouble(), parcel.readString());
        }
    };

    @SerializedName("center_x")
    public double centerX;

    @SerializedName("center_y")
    public double centerY;

    @SerializedName("effect_id")
    public final String effectId;

    @SerializedName("end_time")
    public double endTime;

    @SerializedName("segment_flag")
    public String segmentFlag;

    @SerializedName("start_time")
    public double startTime;

    @SerializedName("text_content")
    public final String textContent;

    public final AIEffectCaptionModel copy(String str, String str2, double d, double d2, double d3, double d4, String str3) {
        return new AIEffectCaptionModel(str, str2, d, d2, d3, d4, str3);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AIEffectCaptionModel)) {
            return false;
        }
        AIEffectCaptionModel aIEffectCaptionModel = (AIEffectCaptionModel) obj;
        return Intrinsics.areEqual(this.textContent, aIEffectCaptionModel.textContent) && Intrinsics.areEqual(this.effectId, aIEffectCaptionModel.effectId) && Double.compare(this.startTime, aIEffectCaptionModel.startTime) == 0 && Double.compare(this.endTime, aIEffectCaptionModel.endTime) == 0 && Double.compare(this.centerX, aIEffectCaptionModel.centerX) == 0 && Double.compare(this.centerY, aIEffectCaptionModel.centerY) == 0 && Intrinsics.areEqual(this.segmentFlag, aIEffectCaptionModel.segmentFlag);
    }

    public int hashCode() {
        String str = this.textContent;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.effectId;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        long jDoubleToLongBits = Double.doubleToLongBits(this.startTime);
        int i = (iHashCode2 + ((int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32)))) * 31;
        long jDoubleToLongBits2 = Double.doubleToLongBits(this.endTime);
        int i2 = (i + ((int) (jDoubleToLongBits2 ^ (jDoubleToLongBits2 >>> 32)))) * 31;
        long jDoubleToLongBits3 = Double.doubleToLongBits(this.centerX);
        int i3 = (i2 + ((int) (jDoubleToLongBits3 ^ (jDoubleToLongBits3 >>> 32)))) * 31;
        long jDoubleToLongBits4 = Double.doubleToLongBits(this.centerY);
        int i4 = (i3 + ((int) (jDoubleToLongBits4 ^ (jDoubleToLongBits4 >>> 32)))) * 31;
        String str3 = this.segmentFlag;
        return i4 + (str3 != null ? str3.hashCode() : 0);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.textContent);
        dest.writeString(this.effectId);
        dest.writeDouble(this.startTime);
        dest.writeDouble(this.endTime);
        dest.writeDouble(this.centerX);
        dest.writeDouble(this.centerY);
        dest.writeString(this.segmentFlag);
    }

    public final double getCenterX() {
        return this.centerX;
    }

    public final double getCenterY() {
        return this.centerY;
    }

    public final String getEffectId() {
        return this.effectId;
    }

    public final double getEndTime() {
        return this.endTime;
    }

    public final String getSegmentFlag() {
        return this.segmentFlag;
    }

    public final double getStartTime() {
        return this.startTime;
    }

    public final String getTextContent() {
        return this.textContent;
    }

    public AIEffectCaptionModel() {
        this(null, null, -1.0d, -1.0d, -1.0d, -1.0d, null);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("textContent: ");
        sb.append(this.textContent);
        sb.append(", effectId: ");
        sb.append(this.effectId);
        sb.append(", startTime: ");
        sb.append(this.startTime);
        sb.append(", endTime: ");
        sb.append(this.endTime);
        sb.append(", centerX: ");
        sb.append(this.centerX);
        sb.append(", centerY: ");
        sb.append(this.centerY);
        sb.append(", segmentFlag: ");
        sb.append(this.segmentFlag);
        return StringBuilderCache.release(sb);
    }

    public final void setCenterX(double d) {
        this.centerX = d;
    }

    public final void setCenterY(double d) {
        this.centerY = d;
    }

    public final void setEndTime(double d) {
        this.endTime = d;
    }

    public final void setSegmentFlag(String str) {
        this.segmentFlag = str;
    }

    public final void setStartTime(double d) {
        this.startTime = d;
    }

    public AIEffectCaptionModel(String str, String str2, double d, double d2, double d3, double d4, String str3) {
        this.textContent = str;
        this.effectId = str2;
        this.startTime = d;
        this.endTime = d2;
        this.centerX = d3;
        this.centerY = d4;
        this.segmentFlag = str3;
    }
}
