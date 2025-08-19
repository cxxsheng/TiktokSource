package com.bytedance.im.core.abtest;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;

/* loaded from: classes2.dex */
public class InitUnreadConfig implements Parcelable {
    public static final Parcelable.Creator<InitUnreadConfig> CREATOR = new C445510HSg(InitUnreadConfig.class);

    @SerializedName("enable")
    public boolean a;

    @SerializedName("async_calculate")
    public boolean b;

    @SerializedName("update_version")
    public int c;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeByte(this.a ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.b ? (byte) 1 : (byte) 0);
        parcel.writeInt(this.c);
    }

    public InitUnreadConfig() {
        this.a = true;
        this.b = true;
        this.c = 3;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("InitUnreadConfig{enable=");
        sb.append(this.a);
        sb.append(", async=");
        sb.append(this.b);
        sb.append(", version=");
        sb.append(this.c);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public InitUnreadConfig(Parcel parcel) {
        boolean z;
        this.a = true;
        this.b = true;
        this.c = 3;
        if (parcel.readByte() != 0) {
            z = true;
        } else {
            z = false;
        }
        this.a = z;
        this.b = parcel.readByte() != 0;
        this.c = parcel.readInt();
    }
}
