package com.tt.miniapp.debug.push;

import android.os.Parcel;
import android.os.Parcelable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class PushRoomParams implements Parcelable {
    public static final CREATOR CREATOR = new CREATOR();
    public final int appType;
    public final String appid;
    public final String developer;
    public final String localServer;
    public final String server;
    public final int type;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public static final class CREATOR implements Parcelable.Creator<PushRoomParams> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public PushRoomParams[] newArray(int i) {
            return new PushRoomParams[i];
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public PushRoomParams createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            String string = parcel.readString();
            Intrinsics.checkNotNull(string);
            return new PushRoomParams(string, parcel.readString(), parcel.readString(), parcel.readString(), parcel.readInt(), parcel.readInt());
        }
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        Intrinsics.checkNotNullParameter(parcel, "parcel");
        parcel.writeString(this.server);
        parcel.writeString(this.localServer);
        parcel.writeString(this.developer);
        parcel.writeString(this.appid);
        parcel.writeInt(this.type);
        parcel.writeInt(this.appType);
    }

    public PushRoomParams(String server, String str, String str2, String str3, int i, int i2) {
        Intrinsics.checkNotNullParameter(server, "server");
        this.server = server;
        this.localServer = str;
        this.developer = str2;
        this.appid = str3;
        this.type = i;
        this.appType = i2;
    }
}
