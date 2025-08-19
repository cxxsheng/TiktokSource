package com.ss.android.ugc.aweme.miniluna.idl.base;

import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.miniluna.idl.base.DailyPlaylistInfo;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public final class DailyPlaylistInfo implements Parcelable, Serializable {
    public static final Parcelable.Creator<DailyPlaylistInfo> CREATOR = new Parcelable.Creator<DailyPlaylistInfo>() { // from class: X.0zyB
        @Override // android.os.Parcelable.Creator
        public final DailyPlaylistInfo[] newArray(int i) {
            return new DailyPlaylistInfo[i];
        }

        @Override // android.os.Parcelable.Creator
        public final DailyPlaylistInfo createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new DailyPlaylistInfo(parcel.readString(), parcel.readString());
        }
    };

    @SerializedName("date")
    public String date;

    @SerializedName("sub_title")
    public String subTitle;

    public final DailyPlaylistInfo copy(String str, String str2) {
        return new DailyPlaylistInfo(str, str2);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof DailyPlaylistInfo)) {
            return false;
        }
        DailyPlaylistInfo dailyPlaylistInfo = (DailyPlaylistInfo) obj;
        return Intrinsics.areEqual(this.date, dailyPlaylistInfo.date) && Intrinsics.areEqual(this.subTitle, dailyPlaylistInfo.subTitle);
    }

    public int hashCode() {
        String str = this.date;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.subTitle;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("DailyPlaylistInfo(date=");
        sb.append(this.date);
        sb.append(", subTitle=");
        sb.append(this.subTitle);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.date);
        dest.writeString(this.subTitle);
    }

    public final String getDate() {
        return this.date;
    }

    public final String getSubTitle() {
        return this.subTitle;
    }

    public DailyPlaylistInfo() {
        this("", null);
    }

    public final void setDate(String str) {
        this.date = str;
    }

    public final void setSubTitle(String str) {
        this.subTitle = str;
    }

    public DailyPlaylistInfo(String str, String str2) {
        this.date = str;
        this.subTitle = str2;
    }
}
