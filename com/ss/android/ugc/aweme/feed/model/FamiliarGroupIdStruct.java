package com.ss.android.ugc.aweme.feed.model;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class FamiliarGroupIdStruct implements Serializable, Parcelable {
    public static final Parcelable.Creator<FamiliarGroupIdStruct> CREATOR = new C445510HSg(FamiliarGroupIdStruct.class);

    @SerializedName("id")
    public String id;

    @SerializedName("offset")
    public Integer offset;

    public final FamiliarGroupIdStruct copy(String str, Integer num) {
        return new FamiliarGroupIdStruct(str, num);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof FamiliarGroupIdStruct)) {
            return false;
        }
        FamiliarGroupIdStruct familiarGroupIdStruct = (FamiliarGroupIdStruct) obj;
        return Intrinsics.areEqual(this.id, familiarGroupIdStruct.id) && Intrinsics.areEqual(this.offset, familiarGroupIdStruct.offset);
    }

    public int hashCode() {
        String str = this.id;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Integer num = this.offset;
        return iHashCode + (num != null ? num.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FamiliarGroupIdStruct(id=");
        sb.append(this.id);
        sb.append(", offset=");
        sb.append(this.offset);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.id);
        if (this.offset == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeInt(this.offset.intValue());
        }
    }

    public final String getId() {
        return this.id;
    }

    public final Integer getOffset() {
        return this.offset;
    }

    public FamiliarGroupIdStruct() {
        this("", 0);
    }

    public final void setId(String str) {
        this.id = str;
    }

    public final void setOffset(Integer num) {
        this.offset = num;
    }

    public FamiliarGroupIdStruct(Parcel parcel) {
        this("", 0);
        this.id = parcel.readString();
        if (parcel.readByte() == 0) {
            this.offset = null;
        } else {
            this.offset = Integer.valueOf(parcel.readInt());
        }
    }

    public FamiliarGroupIdStruct(String str, Integer num) {
        this.id = str;
        this.offset = num;
    }
}
