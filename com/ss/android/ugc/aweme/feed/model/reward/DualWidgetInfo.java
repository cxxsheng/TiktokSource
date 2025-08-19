package com.ss.android.ugc.aweme.feed.model.reward;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes40.dex */
public class DualWidgetInfo implements Serializable, Parcelable {
    public static final Parcelable.Creator<DualWidgetInfo> CREATOR = new C445510HSg(DualWidgetInfo.class);
    public static final Companion Companion = new Companion();

    @SerializedName("benefit_time")
    public final int benefitTime;

    @SerializedName("benefit_type")
    public final int benefitType;

    @SerializedName("benefit_value")
    public final int benefitValue;

    @SerializedName("enable_mask_guide")
    public final boolean enableMaskGuide;

    @SerializedName("log_id")
    public final String logId;

    @SerializedName("mask_guide_main_text")
    public final String maskGuideMainText;

    @SerializedName("mask_guide_sub_text")
    public final String maskGuideSubText;

    @SerializedName("style_type")
    public final int styleType;

    public static final class Companion {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.styleType);
        parcel.writeString(this.logId);
        parcel.writeInt(this.benefitType);
        parcel.writeInt(this.benefitValue);
        parcel.writeInt(this.benefitTime);
        parcel.writeByte(this.enableMaskGuide ? (byte) 1 : (byte) 0);
        parcel.writeString(this.maskGuideMainText);
        parcel.writeString(this.maskGuideSubText);
    }

    public final int getBenefitTime() {
        return this.benefitTime;
    }

    public final int getBenefitType() {
        return this.benefitType;
    }

    public final int getBenefitValue() {
        return this.benefitValue;
    }

    public final boolean getEnableMaskGuide() {
        return this.enableMaskGuide;
    }

    public final String getLogId() {
        return this.logId;
    }

    public final String getMaskGuideMainText() {
        return this.maskGuideMainText;
    }

    public final String getMaskGuideSubText() {
        return this.maskGuideSubText;
    }

    public final int getStyleType() {
        return this.styleType;
    }

    public DualWidgetInfo() {
        this(0, null, 0, 0, 0, true, null, null);
    }

    public boolean isValid() {
        String str;
        int i = this.benefitType;
        if (i == 10011) {
            if (this.styleType == 4 && this.benefitValue > 0 && this.benefitTime > 0 && (str = this.logId) != null && str.length() > 0) {
                return true;
            }
            return false;
        }
        if (this.styleType == 4 && i > 0 && this.benefitValue > 0) {
            return true;
        }
        return false;
    }

    public DualWidgetInfo(Parcel parcel) {
        boolean z;
        this(0, null, 0, 0, 0, true, null, null);
        this.styleType = parcel.readInt();
        this.logId = parcel.readString();
        this.benefitType = parcel.readInt();
        this.benefitValue = parcel.readInt();
        this.benefitTime = parcel.readInt();
        if (parcel.readByte() != 0) {
            z = true;
        } else {
            z = false;
        }
        this.enableMaskGuide = z;
        this.maskGuideMainText = parcel.readString();
        this.maskGuideSubText = parcel.readString();
    }

    public DualWidgetInfo(int i, String str, int i2, int i3, int i4, boolean z, String str2, String str3) {
        this.styleType = i;
        this.logId = str;
        this.benefitType = i2;
        this.benefitValue = i3;
        this.benefitTime = i4;
        this.enableMaskGuide = z;
        this.maskGuideMainText = str2;
        this.maskGuideSubText = str3;
    }
}
