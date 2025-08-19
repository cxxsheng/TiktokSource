package com.ss.android.ugc.aweme.teen;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class TeenInteractSticker implements Serializable, Parcelable {
    public static final Parcelable.Creator<TeenInteractSticker> CREATOR = new C445510HSg(TeenInteractSticker.class);

    @SerializedName("minor_creation_sticker")
    public final TeenCreationSticker teenCreationSticker;

    @SerializedName("track_info")
    public final String trackList;

    @SerializedName("minor_sticker_type")
    public final Integer type;

    public final TeenInteractSticker copy(Integer num, String str, TeenCreationSticker teenCreationSticker) {
        return new TeenInteractSticker(num, str, teenCreationSticker);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof TeenInteractSticker)) {
            return false;
        }
        TeenInteractSticker teenInteractSticker = (TeenInteractSticker) obj;
        return Intrinsics.areEqual(this.type, teenInteractSticker.type) && Intrinsics.areEqual(this.trackList, teenInteractSticker.trackList) && Intrinsics.areEqual(this.teenCreationSticker, teenInteractSticker.teenCreationSticker);
    }

    public int hashCode() {
        Integer num = this.type;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        String str = this.trackList;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        TeenCreationSticker teenCreationSticker = this.teenCreationSticker;
        return iHashCode2 + (teenCreationSticker != null ? teenCreationSticker.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TeenInteractSticker(type=");
        sb.append(this.type);
        sb.append(", trackList=");
        sb.append(this.trackList);
        sb.append(", teenCreationSticker=");
        sb.append(this.teenCreationSticker);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        if (this.type == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeInt(this.type.intValue());
        }
        parcel.writeString(this.trackList);
        parcel.writeParcelable(this.teenCreationSticker, i);
    }

    public final TeenCreationSticker getTeenCreationSticker() {
        return this.teenCreationSticker;
    }

    public final String getTrackList() {
        return this.trackList;
    }

    public final Integer getType() {
        return this.type;
    }

    public TeenInteractSticker() {
        this(0, null, null);
    }

    public TeenInteractSticker(Parcel parcel) {
        Integer numValueOf;
        this(0, null, null);
        if (parcel.readByte() == 0) {
            numValueOf = null;
        } else {
            numValueOf = Integer.valueOf(parcel.readInt());
        }
        this.type = numValueOf;
        this.trackList = parcel.readString();
        this.teenCreationSticker = (TeenCreationSticker) parcel.readParcelable(TeenCreationSticker.class.getClassLoader());
    }

    public TeenInteractSticker(Integer num, String str, TeenCreationSticker teenCreationSticker) {
        this.type = num;
        this.trackList = str;
        this.teenCreationSticker = teenCreationSticker;
    }
}
