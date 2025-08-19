package com.ss.ugc.aweme;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.squareup.wire.ProtoAdapter;
import java.io.Serializable;
import java.util.List;

/* loaded from: classes40.dex */
public class ChapterInfo implements Serializable, Parcelable {
    public boolean addByClient;

    @SerializedName("desc")
    public String desc;

    @SerializedName("detail")
    public String detail;

    @SerializedName("ecom_word")
    public int ecomWord;

    @SerializedName("end_time")
    public int endTime;

    @SerializedName("key_word")
    public String keyWord;

    @SerializedName("points")
    public List<ChapterPoint> points;

    @SerializedName("desc_for_search")
    public String searchDesc;

    @SerializedName("timestamp")
    public int timestamp;

    @SerializedName("url")
    public String url;
    public static final Parcelable.Creator<ChapterInfo> CREATOR = new C445510HSg(ChapterInfo.class);
    public static final ProtoAdapter<ChapterInfo> ADAPTER = new ProtobufChapterInfoV2Adapter();

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.searchDesc);
        parcel.writeString(this.keyWord);
        parcel.writeString(this.desc);
        parcel.writeInt(this.timestamp);
        parcel.writeInt(this.ecomWord);
        parcel.writeString(this.url);
        parcel.writeString(this.detail);
        parcel.writeInt(this.endTime);
        parcel.writeByte(this.addByClient ? (byte) 1 : (byte) 0);
        parcel.writeTypedList(this.points);
    }

    public ChapterInfo() {
    }

    public ChapterInfo(Parcel parcel) {
        boolean z;
        this.searchDesc = parcel.readString();
        this.keyWord = parcel.readString();
        this.desc = parcel.readString();
        this.timestamp = parcel.readInt();
        this.ecomWord = parcel.readInt();
        this.url = parcel.readString();
        this.detail = parcel.readString();
        this.endTime = parcel.readInt();
        if (parcel.readByte() != 0) {
            z = true;
        } else {
            z = false;
        }
        this.addByClient = z;
        this.points = parcel.createTypedArrayList(ChapterPoint.CREATOR);
    }
}
