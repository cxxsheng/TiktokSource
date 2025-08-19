package com.bytedance.im.core.client;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;

/* loaded from: classes2.dex */
public final class IMSdkOptionsHttpHostConfig implements Parcelable {
    public static final Parcelable.Creator<IMSdkOptionsHttpHostConfig> CREATOR = new C445510HSg(IMSdkOptionsHttpHostConfig.class);

    @SerializedName("black_enable")
    public Boolean blackEnable;

    @SerializedName("black_host")
    public String blackHost;

    @SerializedName("host_black_list")
    public ArrayList<CmdHostConfig> blackList;

    @SerializedName("host_white_list")
    public ArrayList<CmdHostConfig> whiteList;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        byte b;
        parcel.writeList(this.whiteList);
        if (this.blackEnable == null) {
            b = 0;
        } else {
            parcel.writeByte((byte) 1);
            b = this.blackEnable.booleanValue() ? (byte) 1 : (byte) 0;
        }
        parcel.writeByte(b);
        parcel.writeList(this.blackList);
        parcel.writeString(this.blackHost);
    }

    public final Boolean getBlackEnable() {
        return this.blackEnable;
    }

    public final String getBlackHost() {
        return this.blackHost;
    }

    public final ArrayList<CmdHostConfig> getBlackList() {
        return this.blackList;
    }

    public final ArrayList<CmdHostConfig> getWhiteList() {
        return this.whiteList;
    }

    public IMSdkOptionsHttpHostConfig() {
        this.whiteList = new ArrayList<>();
        this.blackEnable = Boolean.FALSE;
        this.blackList = new ArrayList<>();
    }

    public final void setBlackEnable(Boolean bool) {
        this.blackEnable = bool;
    }

    public final void setBlackHost(String str) {
        this.blackHost = str;
    }

    public final void setBlackList(ArrayList<CmdHostConfig> arrayList) {
        this.blackList = arrayList;
    }

    public final void setWhiteList(ArrayList<CmdHostConfig> arrayList) {
        this.whiteList = arrayList;
    }

    public IMSdkOptionsHttpHostConfig(Parcel parcel) {
        boolean z;
        Boolean boolValueOf;
        this.whiteList = new ArrayList<>();
        this.blackEnable = Boolean.FALSE;
        this.blackList = new ArrayList<>();
        this.whiteList = parcel.readArrayList(IMSdkOptionsHttpHostConfig.class.getClassLoader());
        if (parcel.readByte() == 0) {
            boolValueOf = null;
        } else {
            if (parcel.readByte() != 0) {
                z = true;
            } else {
                z = false;
            }
            boolValueOf = Boolean.valueOf(z);
        }
        this.blackEnable = boolValueOf;
        this.blackList = parcel.readArrayList(IMSdkOptionsHttpHostConfig.class.getClassLoader());
        this.blackHost = parcel.readString();
    }
}
