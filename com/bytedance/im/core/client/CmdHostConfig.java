package com.bytedance.im.core.client;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;

/* loaded from: classes12.dex */
public final class CmdHostConfig implements Parcelable {
    public static final Parcelable.Creator<CmdHostConfig> CREATOR = new C445510HSg(CmdHostConfig.class);

    @SerializedName("cmd_list")
    public ArrayList<Integer> cmdList;

    @SerializedName("http_host")
    public String httpHost;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeList(this.cmdList);
        parcel.writeString(this.httpHost);
    }

    public final ArrayList<Integer> getCmdList() {
        return this.cmdList;
    }

    public final String getHttpHost() {
        return this.httpHost;
    }

    public CmdHostConfig() {
        this.cmdList = new ArrayList<>();
    }

    public final void setCmdList(ArrayList<Integer> arrayList) {
        this.cmdList = arrayList;
    }

    public final void setHttpHost(String str) {
        this.httpHost = str;
    }

    public CmdHostConfig(Parcel parcel) {
        this.cmdList = new ArrayList<>();
        this.cmdList = parcel.readArrayList(CmdHostConfig.class.getClassLoader());
        this.httpHost = parcel.readString();
    }
}
