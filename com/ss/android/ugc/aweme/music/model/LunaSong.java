package com.ss.android.ugc.aweme.music.model;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes54.dex */
public final class LunaSong implements Serializable, Parcelable {
    public static final Parcelable.Creator<LunaSong> CREATOR = new C445510HSg(LunaSong.class);

    @SerializedName("luna_copyright")
    public boolean lunaCopyright;

    @SerializedName("luna_song_id")
    public Long lunaSongId;

    @SerializedName("luna_song_id_str")
    public String lunaSongIdStr;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        if (this.lunaSongId == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeLong(this.lunaSongId.longValue());
        }
        parcel.writeString(this.lunaSongIdStr);
        parcel.writeByte(this.lunaCopyright ? (byte) 1 : (byte) 0);
    }

    public LunaSong() {
    }

    public final boolean getLunaCopyright() {
        return this.lunaCopyright;
    }

    public final Long getLunaSongId() {
        return this.lunaSongId;
    }

    public final String getLunaSongIdStr() {
        return this.lunaSongIdStr;
    }

    public final void setLunaCopyright(boolean z) {
        this.lunaCopyright = z;
    }

    public final void setLunaSongId(Long l) {
        this.lunaSongId = l;
    }

    public final void setLunaSongIdStr(String str) {
        this.lunaSongIdStr = str;
    }

    public LunaSong(Parcel parcel) {
        Long lValueOf;
        boolean z;
        if (parcel.readByte() == 0) {
            lValueOf = null;
        } else {
            lValueOf = Long.valueOf(parcel.readLong());
        }
        this.lunaSongId = lValueOf;
        this.lunaSongIdStr = parcel.readString();
        if (parcel.readByte() != 0) {
            z = true;
        } else {
            z = false;
        }
        this.lunaCopyright = z;
    }
}
