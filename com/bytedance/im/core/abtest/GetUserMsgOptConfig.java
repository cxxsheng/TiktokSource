package com.bytedance.im.core.abtest;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;

/* loaded from: classes2.dex */
public final class GetUserMsgOptConfig implements Parcelable {
    public static final Parcelable.Creator<GetUserMsgOptConfig> CREATOR = new C445510HSg(GetUserMsgOptConfig.class);

    @SerializedName("enable_recent_link_new_to_old")
    public boolean a;

    @SerializedName("pull_TimesFromNewToOld")
    public int b;

    public final void LIZJ() {
        this.a = true;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeByte(this.a ? (byte) 1 : (byte) 0);
        parcel.writeInt(this.b);
    }

    public final boolean LIZ() {
        return this.a;
    }

    public final int LIZIZ() {
        return this.b;
    }

    public GetUserMsgOptConfig() {
        this.b = 1;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("GetUserMsgOptConfig(enableRecentLinkNewToOld=");
        sb.append(this.a);
        sb.append(", pullTimesFromNewToOld=");
        sb.append(this.b);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public GetUserMsgOptConfig(Parcel parcel) {
        this.b = 1;
        this.a = parcel.readByte() != 0;
        this.b = parcel.readInt();
    }
}
