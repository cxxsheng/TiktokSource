package com.ss.android.ugc.aweme.teen;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.profile.model.User;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.Serializable;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class TeenCreationSticker implements Serializable, Parcelable {
    public static final Parcelable.Creator<TeenCreationSticker> CREATOR = new C445510HSg(TeenCreationSticker.class);

    @SerializedName("authors")
    public List<? extends User> authors;

    @SerializedName("btn_desc")
    public final String btnDesc;

    @SerializedName("count")
    public final Long count;

    @SerializedName("effect_id")
    public final String effectId;

    @SerializedName("resource_id")
    public final String resourceId;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public final String title;

    @SerializedName("minor_creation_type")
    public final Integer type;

    public final TeenCreationSticker copy(String str, Integer num, String str2, String str3, List<? extends User> list, Long l, String str4) {
        return new TeenCreationSticker(str, num, str2, str3, list, l, str4);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof TeenCreationSticker)) {
            return false;
        }
        TeenCreationSticker teenCreationSticker = (TeenCreationSticker) obj;
        return Intrinsics.areEqual(this.resourceId, teenCreationSticker.resourceId) && Intrinsics.areEqual(this.type, teenCreationSticker.type) && Intrinsics.areEqual(this.title, teenCreationSticker.title) && Intrinsics.areEqual(this.btnDesc, teenCreationSticker.btnDesc) && Intrinsics.areEqual(this.authors, teenCreationSticker.authors) && Intrinsics.areEqual(this.count, teenCreationSticker.count) && Intrinsics.areEqual(this.effectId, teenCreationSticker.effectId);
    }

    public int hashCode() {
        String str = this.resourceId;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Integer num = this.type;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        String str2 = this.title;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.btnDesc;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        List<? extends User> list = this.authors;
        int iHashCode5 = (iHashCode4 + (list == null ? 0 : list.hashCode())) * 31;
        Long l = this.count;
        int iHashCode6 = (iHashCode5 + (l == null ? 0 : l.hashCode())) * 31;
        String str4 = this.effectId;
        return iHashCode6 + (str4 != null ? str4.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TeenCreationSticker(resourceId=");
        sb.append(this.resourceId);
        sb.append(", type=");
        sb.append(this.type);
        sb.append(", title=");
        sb.append(this.title);
        sb.append(", btnDesc=");
        sb.append(this.btnDesc);
        sb.append(", authors=");
        sb.append(this.authors);
        sb.append(", count=");
        sb.append(this.count);
        sb.append(", effectId=");
        sb.append(this.effectId);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.resourceId);
        if (this.type == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeInt(this.type.intValue());
        }
        parcel.writeString(this.title);
        parcel.writeString(this.btnDesc);
        parcel.writeTypedList(this.authors);
        if (this.count == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeLong(this.count.longValue());
        }
        parcel.writeString(this.effectId);
    }

    public final List<User> getAuthors() {
        return this.authors;
    }

    public final String getBtnDesc() {
        return this.btnDesc;
    }

    public final Long getCount() {
        return this.count;
    }

    public final String getEffectId() {
        return this.effectId;
    }

    public final String getResourceId() {
        return this.resourceId;
    }

    public final String getTitle() {
        return this.title;
    }

    public final Integer getType() {
        return this.type;
    }

    public TeenCreationSticker() {
        this("", 0, "", null, null, 0L, "");
    }

    public final void setAuthors(List<? extends User> list) {
        this.authors = list;
    }

    public TeenCreationSticker(Parcel parcel) {
        this("", 0, "", null, null, 0L, "");
        this.resourceId = parcel.readString();
        if (parcel.readByte() == 0) {
            this.type = null;
        } else {
            this.type = Integer.valueOf(parcel.readInt());
        }
        this.title = parcel.readString();
        this.btnDesc = parcel.readString();
        this.authors = parcel.createTypedArrayList(User.CREATOR);
        if (parcel.readByte() == 0) {
            this.count = null;
        } else {
            this.count = Long.valueOf(parcel.readLong());
        }
        this.effectId = parcel.readString();
    }

    public TeenCreationSticker(String str, Integer num, String str2, String str3, List<? extends User> list, Long l, String str4) {
        this.resourceId = str;
        this.type = num;
        this.title = str2;
        this.btnDesc = str3;
        this.authors = list;
        this.count = l;
        this.effectId = str4;
    }
}
