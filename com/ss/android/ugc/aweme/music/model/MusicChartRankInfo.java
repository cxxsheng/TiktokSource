package com.ss.android.ugc.aweme.music.model;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes22.dex */
public final class MusicChartRankInfo implements Serializable, Parcelable {
    public static final Parcelable.Creator<MusicChartRankInfo> CREATOR = new C445510HSg(MusicChartRankInfo.class);

    @SerializedName("desc")
    public String rankDesc;

    @SerializedName("detail_url")
    public String rankDetailUrl;

    @SerializedName("id")
    public String rankId;

    @SerializedName("rank")
    public int rankNum;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.rankId);
        parcel.writeString(this.rankDesc);
        parcel.writeString(this.rankDetailUrl);
        parcel.writeInt(this.rankNum);
    }

    public MusicChartRankInfo() {
    }

    public final String getRankDesc() {
        return this.rankDesc;
    }

    public final String getRankDetailUrl() {
        return this.rankDetailUrl;
    }

    public final String getRankId() {
        return this.rankId;
    }

    public final int getRankNum() {
        return this.rankNum;
    }

    public final boolean checkInfo() {
        if (!TextUtils.isEmpty(this.rankDesc) && !TextUtils.isEmpty(this.rankDesc) && !TextUtils.isEmpty(this.rankDetailUrl) && !TextUtils.isEmpty(this.rankId)) {
            return true;
        }
        return false;
    }

    public final void setRankDesc(String str) {
        this.rankDesc = str;
    }

    public final void setRankDetailUrl(String str) {
        this.rankDetailUrl = str;
    }

    public final void setRankId(String str) {
        this.rankId = str;
    }

    public final void setRankNum(int i) {
        this.rankNum = i;
    }

    public MusicChartRankInfo(Parcel parcel) {
        this.rankId = parcel.readString();
        this.rankDesc = parcel.readString();
        this.rankDetailUrl = parcel.readString();
        this.rankNum = parcel.readInt();
    }
}
