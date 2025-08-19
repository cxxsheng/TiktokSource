package com.ss.android.ugc.aweme.poi.model;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.io.Serializable;
import java.util.Objects;

/* loaded from: classes54.dex */
public final class RankInfoStruct implements Serializable, Parcelable {
    public static final Parcelable.Creator<RankInfoStruct> CREATOR = new C445510HSg(RankInfoStruct.class);

    @SerializedName("bottom_bar_text")
    public final String rankEntranceName;

    @SerializedName("rank_icon")
    public final UrlModel rankIcon;

    @SerializedName("rank_name")
    public final String rankName;

    @SerializedName("rank_name_v2")
    public final String rankNameWithCity;

    @SerializedName("rank_position")
    public final String rankPosition;

    @SerializedName("rank_scheme")
    public final String rankScheme;

    public final Object[] LIZ() {
        return new Object[]{this.rankName, this.rankScheme, this.rankPosition, this.rankNameWithCity, this.rankIcon, this.rankEntranceName};
    }

    public final RankInfoStruct copy(String str, String str2, String str3, String str4, UrlModel urlModel, String str5) {
        return new RankInfoStruct(str, str2, str3, str4, urlModel, str5);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof RankInfoStruct) {
            return CheckNpe.checkEqual(((RankInfoStruct) obj).LIZ(), LIZ());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(LIZ());
    }

    public String toString() {
        return CheckNpe.toStringFormat("RankInfoStruct:%s,%s,%s,%s,%s,%s", LIZ());
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.rankName);
        parcel.writeString(this.rankScheme);
        parcel.writeString(this.rankPosition);
        parcel.writeString(this.rankNameWithCity);
        parcel.writeParcelable(this.rankIcon, i);
        parcel.writeString(this.rankEntranceName);
    }

    public final String getRankEntranceName() {
        return this.rankEntranceName;
    }

    public final UrlModel getRankIcon() {
        return this.rankIcon;
    }

    public final String getRankName() {
        return this.rankName;
    }

    public final String getRankNameWithCity() {
        return this.rankNameWithCity;
    }

    public final String getRankPosition() {
        return this.rankPosition;
    }

    public final String getRankScheme() {
        return this.rankScheme;
    }

    public RankInfoStruct() {
        this(null, null, null, null, null, null);
    }

    public RankInfoStruct(Parcel parcel) {
        this(null, null, null, null, null, null);
        this.rankName = parcel.readString();
        this.rankScheme = parcel.readString();
        this.rankPosition = parcel.readString();
        this.rankNameWithCity = parcel.readString();
        this.rankIcon = (UrlModel) parcel.readParcelable(UrlModel.class.getClassLoader());
        this.rankEntranceName = parcel.readString();
    }

    public RankInfoStruct(String str, String str2, String str3, String str4, UrlModel urlModel, String str5) {
        this.rankName = str;
        this.rankScheme = str2;
        this.rankPosition = str3;
        this.rankNameWithCity = str4;
        this.rankIcon = urlModel;
        this.rankEntranceName = str5;
    }
}
