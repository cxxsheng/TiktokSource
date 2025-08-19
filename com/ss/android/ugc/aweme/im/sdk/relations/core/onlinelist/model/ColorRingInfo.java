package com.ss.android.ugc.aweme.im.sdk.relations.core.onlinelist.model;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.im.platform.aweme.moment.wrapper.NotesInfoStub;
import com.ss.android.ugc.aweme.im.host.wrapper.relation.ItemInfoStub;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes30.dex */
public final class ColorRingInfo implements Parcelable {
    public static final Parcelable.Creator<ColorRingInfo> CREATOR = new C445510HSg(ColorRingInfo.class);

    @SerializedName("unread_item_list")
    public final List<String> a;

    @SerializedName("read_item")
    public final String b;

    @SerializedName("user_status")
    public final Boolean c;

    @SerializedName("items")
    public final List<ItemInfoStub> d;

    @SerializedName("notes")
    public final NotesInfoStub e;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ColorRingInfo)) {
            return false;
        }
        ColorRingInfo colorRingInfo = (ColorRingInfo) obj;
        return Intrinsics.areEqual(this.a, colorRingInfo.a) && Intrinsics.areEqual(this.b, colorRingInfo.b) && Intrinsics.areEqual(this.c, colorRingInfo.c) && Intrinsics.areEqual(this.d, colorRingInfo.d) && Intrinsics.areEqual(this.e, colorRingInfo.e);
    }

    public final int hashCode() {
        List<String> list = this.a;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        String str = this.b;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        Boolean bool = this.c;
        int iHashCode3 = (iHashCode2 + (bool == null ? 0 : bool.hashCode())) * 31;
        List<ItemInfoStub> list2 = this.d;
        int iHashCode4 = (iHashCode3 + (list2 == null ? 0 : list2.hashCode())) * 31;
        NotesInfoStub notesInfoStub = this.e;
        return iHashCode4 + (notesInfoStub != null ? notesInfoStub.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ColorRingInfo(unReadItemList=");
        sb.append(this.a);
        sb.append(", readItem=");
        sb.append(this.b);
        sb.append(", userStatus=");
        sb.append(this.c);
        sb.append(", items=");
        sb.append(this.d);
        sb.append(", notesInfo=");
        sb.append(this.e);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        byte b;
        parcel.writeStringList(this.a);
        parcel.writeString(this.b);
        if (this.c == null) {
            b = 0;
        } else {
            parcel.writeByte((byte) 1);
            b = this.c.booleanValue() ? (byte) 1 : (byte) 0;
        }
        parcel.writeByte(b);
        parcel.writeTypedList(this.d);
        parcel.writeParcelable(this.e, i);
    }

    public final List<ItemInfoStub> LIZ() {
        return this.d;
    }

    public final NotesInfoStub LIZIZ() {
        return this.e;
    }

    public final String LIZJ() {
        return this.b;
    }

    public final List<String> LIZLLL() {
        return this.a;
    }

    public final Boolean LJ() {
        return this.c;
    }

    public ColorRingInfo() {
        this(null, null, Boolean.FALSE, null, null);
    }

    public ColorRingInfo(Parcel parcel) {
        boolean z;
        Boolean boolValueOf;
        this(null, null, Boolean.FALSE, null, null);
        this.a = parcel.createStringArrayList();
        this.b = parcel.readString();
        if (parcel.readByte() == 0) {
            boolValueOf = null;
        } else {
            if (parcel.readByte() != 0) {
                z = true;
            } else {
                z = false;
            }
            boolValueOf = Boolean.valueOf(z);
        }
        this.c = boolValueOf;
        this.d = parcel.createTypedArrayList(ItemInfoStub.CREATOR);
        this.e = (NotesInfoStub) parcel.readParcelable(NotesInfoStub.class.getClassLoader());
    }

    public ColorRingInfo(List<String> list, String str, Boolean bool, List<ItemInfoStub> list2, NotesInfoStub notesInfoStub) {
        this.a = list;
        this.b = str;
        this.c = bool;
        this.d = list2;
        this.e = notesInfoStub;
    }
}
