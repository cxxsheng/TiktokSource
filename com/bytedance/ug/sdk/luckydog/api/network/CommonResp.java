package com.bytedance.ug.sdk.luckydog.api.network;

import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.ug.sdk.luckydog.api.network.CommonResp;
import com.google.gson.annotations.SerializedName;
import java.util.List;

/* loaded from: classes3.dex */
public class CommonResp implements Parcelable {
    public static final Parcelable.Creator<CommonResp> CREATOR = new Parcelable.Creator<CommonResp>() { // from class: X.0Hx4
        @Override // android.os.Parcelable.Creator
        public final CommonResp[] newArray(int i) {
            return new CommonResp[i];
        }

        @Override // android.os.Parcelable.Creator
        public final CommonResp createFromParcel(Parcel parcel) {
            return new CommonResp(parcel);
        }
    };

    @SerializedName("sdk_version")
    public String a;

    @SerializedName("settings_version")
    public int b;

    @SerializedName("act_base")
    public String c;

    @SerializedName("act_data")
    public String d;

    @SerializedName("act_token")
    public String e;

    @SerializedName("activity_infos")
    public List<ActivityInfo> f;

    @SerializedName("is_app_login")
    public boolean g;

    @SerializedName("static_settings_version")
    public long h;

    @SerializedName("dynamic_settings_version")
    public long i;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public static class ActivityInfo implements Parcelable {
        public static final Parcelable.Creator<ActivityInfo> CREATOR = new Parcelable.Creator<ActivityInfo>() { // from class: X.0Hx3
            @Override // android.os.Parcelable.Creator
            public final CommonResp.ActivityInfo[] newArray(int i) {
                return new CommonResp.ActivityInfo[i];
            }

            @Override // android.os.Parcelable.Creator
            public final CommonResp.ActivityInfo createFromParcel(Parcel parcel) {
                return new CommonResp.ActivityInfo(parcel);
            }
        };

        @SerializedName("activity_id")
        public String a;

        @SerializedName("act_hash")
        public String b;

        @SerializedName("is_union_login")
        public boolean c;

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public ActivityInfo(Parcel parcel) {
            boolean z;
            this.a = parcel.readString();
            this.b = parcel.readString();
            if (parcel.readByte() != 0) {
                z = true;
            } else {
                z = false;
            }
            this.c = z;
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i) {
            parcel.writeString(this.a);
            parcel.writeString(this.b);
            parcel.writeByte(this.c ? (byte) 1 : (byte) 0);
        }
    }

    public CommonResp(Parcel parcel) {
        boolean z;
        this.a = parcel.readString();
        this.b = parcel.readInt();
        this.c = parcel.readString();
        this.d = parcel.readString();
        this.e = parcel.readString();
        this.f = parcel.createTypedArrayList(ActivityInfo.CREATOR);
        if (parcel.readByte() != 0) {
            z = true;
        } else {
            z = false;
        }
        this.g = z;
        this.h = parcel.readLong();
        this.i = parcel.readLong();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.a);
        parcel.writeInt(this.b);
        parcel.writeString(this.c);
        parcel.writeString(this.d);
        parcel.writeString(this.e);
        parcel.writeTypedList(this.f);
        parcel.writeByte(this.g ? (byte) 1 : (byte) 0);
        parcel.writeLong(this.h);
        parcel.writeLong(this.i);
    }
}
