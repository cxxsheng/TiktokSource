package com.ss.android.ugc.aweme.shortvideo;

import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.shortvideo.MagicReportData;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public final class MagicReportData implements Parcelable, Serializable {
    public static final Parcelable.Creator<MagicReportData> CREATOR = new Parcelable.Creator<MagicReportData>() { // from class: X.0TX0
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

    @SerializedName("magic_activityid")
    public String magicActivityId;

    @SerializedName("magic_compid")
    public String magicCompid;

    @SerializedName("magic_source")
    public String magicSource;

    public final MagicReportData copy(String str, String str2, String str3) {
        return new MagicReportData(str, str2, str3);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MagicReportData)) {
            return false;
        }
        MagicReportData magicReportData = (MagicReportData) obj;
        return Intrinsics.areEqual(this.magicCompid, magicReportData.magicCompid) && Intrinsics.areEqual(this.magicSource, magicReportData.magicSource) && Intrinsics.areEqual(this.magicActivityId, magicReportData.magicActivityId);
    }

    public int hashCode() {
        String str = this.magicCompid;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.magicSource;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.magicActivityId;
        return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MagicReportData(magicCompid=");
        sb.append(this.magicCompid);
        sb.append(", magicSource=");
        sb.append(this.magicSource);
        sb.append(", magicActivityId=");
        sb.append(this.magicActivityId);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.magicCompid);
        dest.writeString(this.magicSource);
        dest.writeString(this.magicActivityId);
    }

    public final String getMagicActivityId() {
        return this.magicActivityId;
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

    public final void setMagicActivityId(String str) {
        this.magicActivityId = str;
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
        this.magicActivityId = str3;
    }
}
