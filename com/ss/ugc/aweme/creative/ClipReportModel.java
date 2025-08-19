package com.ss.ugc.aweme.creative;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.ugc.aweme.creative.ClipReportModel;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public class ClipReportModel implements Parcelable, Serializable {
    public static final Parcelable.Creator<ClipReportModel> CREATOR = new Parcelable.Creator<ClipReportModel>() { // from class: X.0TR8
        @Override // android.os.Parcelable.Creator
        public final ClipReportModel[] newArray(int i) {
            return new ClipReportModel[i];
        }

        @Override // android.os.Parcelable.Creator
        public final ClipReportModel createFromParcel(Parcel parcel) {
            Integer numValueOf;
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            String string = parcel.readString();
            if (parcel.readInt() == 0) {
                numValueOf = null;
            } else {
                numValueOf = Integer.valueOf(parcel.readInt());
            }
            return new ClipReportModel(string, numValueOf, parcel.readString());
        }
    };

    @SerializedName("count_down_by_hand")
    public String countDownByHand;

    @SerializedName("count_down_type")
    public Integer countDownType;

    @SerializedName("record_location")
    public String recordLocation;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int i) {
        int iIntValue;
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.recordLocation);
        Integer num = this.countDownType;
        if (num == null) {
            iIntValue = 0;
        } else {
            dest.writeInt(1);
            iIntValue = num.intValue();
        }
        dest.writeInt(iIntValue);
        dest.writeString(this.countDownByHand);
    }

    public final String getCountDownByHand() {
        return this.countDownByHand;
    }

    public final Integer getCountDownType() {
        return this.countDownType;
    }

    public final String getRecordLocation() {
        return this.recordLocation;
    }

    public ClipReportModel() {
        this(null, null, null);
    }

    public final void setCountDownByHand(String str) {
        this.countDownByHand = str;
    }

    public final void setCountDownType(Integer num) {
        this.countDownType = num;
    }

    public final void setRecordLocation(String str) {
        this.recordLocation = str;
    }

    public ClipReportModel(String str, Integer num, String str2) {
        this.recordLocation = str;
        this.countDownType = num;
        this.countDownByHand = str2;
    }
}
