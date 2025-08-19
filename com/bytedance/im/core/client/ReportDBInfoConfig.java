package com.bytedance.im.core.client;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes2.dex */
public class ReportDBInfoConfig implements Serializable, Parcelable {
    public static final Parcelable.Creator<ReportDBInfoConfig> CREATOR = new C445510HSg(ReportDBInfoConfig.class);

    @SerializedName("enable")
    public int enable;

    @SerializedName("report_duration_days")
    public int reportDurationDays;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.enable);
        parcel.writeInt(this.reportDurationDays);
    }

    public ReportDBInfoConfig() {
        this.reportDurationDays = 1;
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ReportDBInfoConfig{enable:");
        sb.append(this.enable);
        sb.append(", reportDurationDays:");
        sb.append(this.reportDurationDays);
        sb.append("}");
        return StringBuilderCache.release(sb);
    }

    public ReportDBInfoConfig(Parcel parcel) {
        this.reportDurationDays = 1;
        this.enable = parcel.readInt();
        this.reportDurationDays = parcel.readInt();
    }
}
