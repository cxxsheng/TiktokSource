package com.ss.android.ugc.aweme.search.caption;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.squareup.wire.ProtoAdapter;
import java.io.Serializable;

/* loaded from: classes18.dex */
public class MatchInfo implements Serializable, Parcelable {

    @SerializedName("begin")
    public int begin;

    @SerializedName("end")
    public int end;

    @SerializedName("link")
    public String link;

    @SerializedName("query")
    public String query;
    public static final Parcelable.Creator<MatchInfo> CREATOR = new C445510HSg(MatchInfo.class);
    public static final ProtoAdapter<MatchInfo> ADAPTER = new ProtobufMatchInfoStructV2Adapter();

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.query);
        parcel.writeString(this.link);
        parcel.writeInt(this.begin);
        parcel.writeInt(this.end);
    }

    public MatchInfo() {
    }

    public int getBegin() {
        return this.begin;
    }

    public int getEnd() {
        return this.end;
    }

    public String getLink() {
        return this.link;
    }

    public String getQuery() {
        return this.query;
    }

    public void setBegin(int i) {
        this.begin = i;
    }

    public void setEnd(int i) {
        this.end = i;
    }

    public void setLink(String str) {
        this.link = str;
    }

    public void setQuery(String str) {
        this.query = str;
    }

    public MatchInfo(Parcel parcel) {
        this.query = parcel.readString();
        this.link = parcel.readString();
        this.begin = parcel.readInt();
        this.end = parcel.readInt();
    }
}
