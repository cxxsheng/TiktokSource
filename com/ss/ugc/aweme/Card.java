package com.ss.ugc.aweme;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.Serializable;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class Card implements Serializable, Parcelable {
    public static final Parcelable.Creator<Card> CREATOR = new C445510HSg(Card.class);

    @SerializedName("entry_list")
    public List<Entry> entryList;

    @SerializedName("id")
    public Integer id;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public String title;

    @SerializedName("type")
    public Integer type;

    public final Card copy(String str, List<Entry> list, Integer num, Integer num2) {
        return new Card(str, list, num, num2);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Card)) {
            return false;
        }
        Card card = (Card) obj;
        return Intrinsics.areEqual(this.title, card.title) && Intrinsics.areEqual(this.entryList, card.entryList) && Intrinsics.areEqual(this.type, card.type) && Intrinsics.areEqual(this.id, card.id);
    }

    public int hashCode() {
        String str = this.title;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        List<Entry> list = this.entryList;
        int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
        Integer num = this.type;
        int iHashCode3 = (iHashCode2 + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.id;
        return iHashCode3 + (num2 != null ? num2.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Card(title=");
        sb.append(this.title);
        sb.append(", entryList=");
        sb.append(this.entryList);
        sb.append(", type=");
        sb.append(this.type);
        sb.append(", id=");
        sb.append(this.id);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.title);
        parcel.writeTypedList(this.entryList);
        if (this.type == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeInt(this.type.intValue());
        }
        if (this.id == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeInt(this.id.intValue());
        }
    }

    public final List<Entry> getEntryList() {
        return this.entryList;
    }

    public final Integer getId() {
        return this.id;
    }

    public final String getTitle() {
        return this.title;
    }

    public final Integer getType() {
        return this.type;
    }

    public Card() {
        this(null, null, null, null);
    }

    public final void setEntryList(List<Entry> list) {
        this.entryList = list;
    }

    public final void setId(Integer num) {
        this.id = num;
    }

    public final void setTitle(String str) {
        this.title = str;
    }

    public final void setType(Integer num) {
        this.type = num;
    }

    public Card(Parcel parcel) {
        this(null, null, null, null);
        this.title = parcel.readString();
        this.entryList = parcel.createTypedArrayList(Entry.CREATOR);
        if (parcel.readByte() == 0) {
            this.type = null;
        } else {
            this.type = Integer.valueOf(parcel.readInt());
        }
        if (parcel.readByte() == 0) {
            this.id = null;
        } else {
            this.id = Integer.valueOf(parcel.readInt());
        }
    }

    public Card(String str, List<Entry> list, Integer num, Integer num2) {
        this.title = str;
        this.entryList = list;
        this.type = num;
        this.id = num2;
    }
}
