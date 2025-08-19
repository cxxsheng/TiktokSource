package com.ss.android.ugc.aweme.feed.model;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class FamiliarGroupStruct implements Serializable, Parcelable {
    public static final Parcelable.Creator<FamiliarGroupStruct> CREATOR = new C445510HSg(FamiliarGroupStruct.class);

    @SerializedName("cursor")
    public Long cursor;

    @SerializedName("folder_id")
    public String folderId;

    @SerializedName("id_list")
    public List<FamiliarGroupIdStruct> idList;

    @SerializedName("item_list")
    public List<FamiliarGroupItemStruct> itemList;

    @SerializedName("offset")
    public Integer offset;

    @SerializedName("total")
    public Integer total;

    public final FamiliarGroupStruct copy(List<FamiliarGroupItemStruct> list, Integer num, Integer num2, List<FamiliarGroupIdStruct> list2, Long l, String str) {
        return new FamiliarGroupStruct(list, num, num2, list2, l, str);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof FamiliarGroupStruct)) {
            return false;
        }
        FamiliarGroupStruct familiarGroupStruct = (FamiliarGroupStruct) obj;
        return Intrinsics.areEqual(this.itemList, familiarGroupStruct.itemList) && Intrinsics.areEqual(this.offset, familiarGroupStruct.offset) && Intrinsics.areEqual(this.total, familiarGroupStruct.total) && Intrinsics.areEqual(this.idList, familiarGroupStruct.idList) && Intrinsics.areEqual(this.cursor, familiarGroupStruct.cursor) && Intrinsics.areEqual(this.folderId, familiarGroupStruct.folderId);
    }

    public int hashCode() {
        List<FamiliarGroupItemStruct> list = this.itemList;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        Integer num = this.offset;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.total;
        int iHashCode3 = (iHashCode2 + (num2 == null ? 0 : num2.hashCode())) * 31;
        List<FamiliarGroupIdStruct> list2 = this.idList;
        int iHashCode4 = (iHashCode3 + (list2 == null ? 0 : list2.hashCode())) * 31;
        Long l = this.cursor;
        int iHashCode5 = (iHashCode4 + (l == null ? 0 : l.hashCode())) * 31;
        String str = this.folderId;
        return iHashCode5 + (str != null ? str.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FamiliarGroupStruct(itemList=");
        sb.append(this.itemList);
        sb.append(", offset=");
        sb.append(this.offset);
        sb.append(", total=");
        sb.append(this.total);
        sb.append(", idList=");
        sb.append(this.idList);
        sb.append(", cursor=");
        sb.append(this.cursor);
        sb.append(", folderId=");
        sb.append(this.folderId);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeTypedList(this.itemList);
        if (this.offset == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeInt(this.offset.intValue());
        }
        if (this.total == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeInt(this.total.intValue());
        }
        parcel.writeTypedList(this.idList);
        if (this.cursor == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeLong(this.cursor.longValue());
        }
        parcel.writeString(this.folderId);
    }

    public final Long getCursor() {
        return this.cursor;
    }

    public final String getFolderId() {
        return this.folderId;
    }

    public final List<FamiliarGroupIdStruct> getIdList() {
        return this.idList;
    }

    public final List<FamiliarGroupItemStruct> getItemList() {
        return this.itemList;
    }

    public final Integer getOffset() {
        return this.offset;
    }

    public final Integer getTotal() {
        return this.total;
    }

    public FamiliarGroupStruct() {
        this(null, 0, 0, null, 0L, "");
    }

    public final void setCursor(Long l) {
        this.cursor = l;
    }

    public final void setFolderId(String str) {
        this.folderId = str;
    }

    public final void setIdList(List<FamiliarGroupIdStruct> list) {
        this.idList = list;
    }

    public final void setItemList(List<FamiliarGroupItemStruct> list) {
        this.itemList = list;
    }

    public final void setOffset(Integer num) {
        this.offset = num;
    }

    public final void setTotal(Integer num) {
        this.total = num;
    }

    public FamiliarGroupStruct(Parcel parcel) {
        this(null, 0, 0, null, 0L, "");
        this.itemList = parcel.createTypedArrayList(FamiliarGroupItemStruct.CREATOR);
        if (parcel.readByte() == 0) {
            this.offset = null;
        } else {
            this.offset = Integer.valueOf(parcel.readInt());
        }
        if (parcel.readByte() == 0) {
            this.total = null;
        } else {
            this.total = Integer.valueOf(parcel.readInt());
        }
        this.idList = parcel.createTypedArrayList(FamiliarGroupIdStruct.CREATOR);
        if (parcel.readByte() == 0) {
            this.cursor = null;
        } else {
            this.cursor = Long.valueOf(parcel.readLong());
        }
        this.folderId = parcel.readString();
    }

    public FamiliarGroupStruct(List<FamiliarGroupItemStruct> list, Integer num, Integer num2, List<FamiliarGroupIdStruct> list2, Long l, String str) {
        this.itemList = list;
        this.offset = num;
        this.total = num2;
        this.idList = list2;
        this.cursor = l;
        this.folderId = str;
    }
}
