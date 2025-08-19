package com.ss.android.ugc.aweme.image.experiment;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import java.util.Map;

/* loaded from: classes2.dex */
public final class ReplaceImageHostConfig implements Parcelable {
    public static final Parcelable.Creator<ReplaceImageHostConfig> CREATOR = new C445510HSg(ReplaceImageHostConfig.class);

    @SerializedName("need_replace")
    public boolean a;

    @SerializedName("replace_hosts")
    public Map<String, String> b;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeByte(this.a ? (byte) 1 : (byte) 0);
        parcel.writeMap(this.b);
    }

    public ReplaceImageHostConfig() {
    }

    public final boolean LIZ() {
        return this.a;
    }

    public final Map<String, String> LIZIZ() {
        return this.b;
    }

    public ReplaceImageHostConfig(Parcel parcel) {
        boolean z;
        if (parcel.readByte() != 0) {
            z = true;
        } else {
            z = false;
        }
        this.a = z;
        this.b = parcel.readHashMap(ReplaceImageHostConfig.class.getClassLoader());
    }
}
