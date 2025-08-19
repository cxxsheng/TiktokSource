package com.ss.ugc.aweme.creative;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.ugc.aweme.creative.MagicReportData;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public class MagicReportData implements Parcelable, Serializable {
    public static final Parcelable.Creator<MagicReportData> CREATOR = new Parcelable.Creator<MagicReportData>() { // from class: X.0TWz
        @Override // android.os.Parcelable.Creator
        public final MagicReportData[] newArray(int i) {
            return new MagicReportData[i];
        }

        @Override // android.os.Parcelable.Creator
        public final MagicReportData createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new MagicReportData(parcel.readString(), parcel.readString(), parcel.readString());
        }
    };

    @SerializedName("magic_activityId")
    public String magicActivityid;

    @SerializedName("magic_compid")
    public String magicCompid;

    @SerializedName("magic_source")
    public String magicSource;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.magicCompid);
        dest.writeString(this.magicSource);
        dest.writeString(this.magicActivityid);
    }

    public final String getMagicActivityid() {
        return this.magicActivityid;
    }

    public final String getMagicCompid() {
        return this.magicCompid;
    }

    public final String getMagicSource() {
        return this.magicSource;
    }

    public MagicReportData() {
        this(null, null, null);
    }

    public final void setMagicActivityid(String str) {
        this.magicActivityid = str;
    }

    public final void setMagicCompid(String str) {
        this.magicCompid = str;
    }

    public final void setMagicSource(String str) {
        this.magicSource = str;
    }

    public MagicReportData(String str, String str2, String str3) {
        this.magicCompid = str;
        this.magicSource = str2;
        this.magicActivityid = str3;
    }
}
