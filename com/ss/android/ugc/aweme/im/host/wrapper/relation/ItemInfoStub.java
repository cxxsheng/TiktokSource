package com.ss.android.ugc.aweme.im.host.wrapper.relation;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes30.dex */
public final class ItemInfoStub implements Parcelable {
    public static final Parcelable.Creator<ItemInfoStub> CREATOR = new C445510HSg(ItemInfoStub.class);

    @SerializedName("item_id")
    public final String a;

    @SerializedName("create_time")
    public final long b;

    @SerializedName("read_status")
    public final boolean c;

    @SerializedName("scope")
    public final int d;

    @SerializedName("cf_item_type")
    public final Integer e;

    @SerializedName("story_item_type")
    public final Integer f;

    @SerializedName("content_type")
    public final Integer g;

    @SerializedName("is_stranger_story")
    public final Boolean h;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ItemInfoStub)) {
            return false;
        }
        ItemInfoStub itemInfoStub = (ItemInfoStub) obj;
        return Intrinsics.areEqual(this.a, itemInfoStub.a) && this.b == itemInfoStub.b && this.c == itemInfoStub.c && this.d == itemInfoStub.d && Intrinsics.areEqual(this.e, itemInfoStub.e) && Intrinsics.areEqual(this.f, itemInfoStub.f) && Intrinsics.areEqual(this.g, itemInfoStub.g) && Intrinsics.areEqual(this.h, itemInfoStub.h);
    }

    public final int hashCode() {
        String str = this.a;
        int iHashCode = str == null ? 0 : str.hashCode();
        long j = this.b;
        int i = ((((((iHashCode * 31) + ((int) (j ^ (j >>> 32)))) * 31) + (this.c ? 1231 : 1237)) * 31) + this.d) * 31;
        Integer num = this.e;
        int iHashCode2 = (i + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.f;
        int iHashCode3 = (iHashCode2 + (num2 == null ? 0 : num2.hashCode())) * 31;
        Integer num3 = this.g;
        int iHashCode4 = (iHashCode3 + (num3 == null ? 0 : num3.hashCode())) * 31;
        Boolean bool = this.h;
        return iHashCode4 + (bool != null ? bool.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ItemInfoStub(itemId=");
        sb.append(this.a);
        sb.append(", createTime=");
        sb.append(this.b);
        sb.append(", readStatus=");
        sb.append(this.c);
        sb.append(", scope=");
        sb.append(this.d);
        sb.append(", cfItemType=");
        sb.append(this.e);
        sb.append(", storyItemType=");
        sb.append(this.f);
        sb.append(", contentType=");
        sb.append(this.g);
        sb.append(", isStrangerStory=");
        sb.append(this.h);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.a);
        parcel.writeLong(this.b);
        parcel.writeByte(this.c ? (byte) 1 : (byte) 0);
        parcel.writeInt(this.d);
        if (this.e == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeInt(this.e.intValue());
        }
        if (this.f == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeInt(this.f.intValue());
        }
        if (this.g == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeInt(this.g.intValue());
        }
        if (this.h == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeByte(this.h.booleanValue() ? (byte) 1 : (byte) 0);
        }
    }

    public final Integer LIZ() {
        return this.e;
    }

    public final Integer LIZIZ() {
        return this.g;
    }

    public final long LIZJ() {
        return this.b;
    }

    public final String LIZLLL() {
        return this.a;
    }

    public final boolean LJ() {
        return this.c;
    }

    public final int LJFF() {
        return this.d;
    }

    public final Integer LJI() {
        return this.f;
    }

    public final Boolean LJII() {
        return this.h;
    }

    public ItemInfoStub() {
        this("", 0L, false, 0, null, null, null, null);
    }

    public ItemInfoStub(Parcel parcel) {
        boolean z;
        this("", 0L, false, 0, null, null, null, null);
        this.a = parcel.readString();
        this.b = parcel.readLong();
        if (parcel.readByte() != 0) {
            z = true;
        } else {
            z = false;
        }
        this.c = z;
        this.d = parcel.readInt();
        if (parcel.readByte() == 0) {
            this.e = null;
        } else {
            this.e = Integer.valueOf(parcel.readInt());
        }
        if (parcel.readByte() == 0) {
            this.f = null;
        } else {
            this.f = Integer.valueOf(parcel.readInt());
        }
        if (parcel.readByte() == 0) {
            this.g = null;
        } else {
            this.g = Integer.valueOf(parcel.readInt());
        }
        if (parcel.readByte() == 0) {
            this.h = null;
        } else {
            this.h = Boolean.valueOf(parcel.readByte() != 0);
        }
    }

    public ItemInfoStub(String str, long j, boolean z, int i, Integer num, Integer num2, Integer num3, Boolean bool) {
        this.a = str;
        this.b = j;
        this.c = z;
        this.d = i;
        this.e = num;
        this.f = num2;
        this.g = num3;
        this.h = bool;
    }
}
