package com.ss.android.ugc.aweme.experiment;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;

/* loaded from: classes33.dex */
public final class CommentPreloadConfig implements Parcelable {
    public static final Parcelable.Creator<CommentPreloadConfig> CREATOR = new C445510HSg(CommentPreloadConfig.class);

    @SerializedName("enable")
    public boolean a;

    @SerializedName("delay")
    public long b;

    @SerializedName("valid_duration")
    public long c;

    @SerializedName("wait_duration")
    public long d;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeByte(this.a ? (byte) 1 : (byte) 0);
        parcel.writeLong(this.b);
        parcel.writeLong(this.c);
        parcel.writeLong(this.d);
    }

    public final long LIZ() {
        return this.b;
    }

    public final boolean LIZIZ() {
        return this.a;
    }

    public final long LIZJ() {
        return this.c;
    }

    public final long LIZLLL() {
        return this.d;
    }

    public CommentPreloadConfig() {
        this.b = 4000L;
        this.c = 120000L;
        this.d = 15000L;
    }

    public CommentPreloadConfig(Parcel parcel) {
        boolean z;
        this.b = 4000L;
        this.c = 120000L;
        this.d = 15000L;
        if (parcel.readByte() != 0) {
            z = true;
        } else {
            z = false;
        }
        this.a = z;
        this.b = parcel.readLong();
        this.c = parcel.readLong();
        this.d = parcel.readLong();
    }
}
