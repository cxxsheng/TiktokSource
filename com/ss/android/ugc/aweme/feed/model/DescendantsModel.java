package com.ss.android.ugc.aweme.feed.model;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.squareup.wire.ProtoAdapter;
import java.io.Serializable;
import java.util.List;

/* loaded from: classes2.dex */
public class DescendantsModel implements Serializable, Parcelable {

    @SerializedName("notify_msg")
    public String notifyMsg;

    @SerializedName("platforms")
    public List<String> platforms;
    public static final Parcelable.Creator<DescendantsModel> CREATOR = new C445510HSg(DescendantsModel.class);
    public static final ProtoAdapter<DescendantsModel> ADAPTER = new ProtobufDescendantStructV2Adapter();

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeStringList(this.platforms);
        parcel.writeString(this.notifyMsg);
    }

    public DescendantsModel() {
    }

    public String getNotifyMsg() {
        return this.notifyMsg;
    }

    public List<String> getPlatforms() {
        return this.platforms;
    }

    public void setNotifyMsg(String str) {
        this.notifyMsg = str;
    }

    public void setPlatforms(List<String> list) {
        this.platforms = list;
    }

    public DescendantsModel(Parcel parcel) {
        this.platforms = parcel.createStringArrayList();
        this.notifyMsg = parcel.readString();
    }
}
