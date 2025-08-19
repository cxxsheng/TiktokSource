package com.ss.ugc.aweme;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class DigitalArea implements Serializable, Parcelable {
    public static final Parcelable.Creator<DigitalArea> CREATOR = new C445510HSg(DigitalArea.class);

    @SerializedName(MiPushMessage.KEY_CONTENT)
    public final String content;

    @SerializedName("count")
    public final Long count;

    @SerializedName("extra_param")
    public final String extraParam;

    @SerializedName("id")
    public final Integer id;

    @SerializedName("mob_param")
    public final String mobParam;

    @SerializedName("schema")
    public final String schema;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public final String title;

    public final DigitalArea copy(Integer num, String str, String str2, Long l, String str3, String str4, String str5) {
        return new DigitalArea(num, str, str2, l, str3, str4, str5);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof DigitalArea)) {
            return false;
        }
        DigitalArea digitalArea = (DigitalArea) obj;
        return Intrinsics.areEqual(this.id, digitalArea.id) && Intrinsics.areEqual(this.title, digitalArea.title) && Intrinsics.areEqual(this.content, digitalArea.content) && Intrinsics.areEqual(this.count, digitalArea.count) && Intrinsics.areEqual(this.schema, digitalArea.schema) && Intrinsics.areEqual(this.extraParam, digitalArea.extraParam) && Intrinsics.areEqual(this.mobParam, digitalArea.mobParam);
    }

    public int hashCode() {
        Integer num = this.id;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        String str = this.title;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.content;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        Long l = this.count;
        int iHashCode4 = (iHashCode3 + (l == null ? 0 : l.hashCode())) * 31;
        String str3 = this.schema;
        int iHashCode5 = (iHashCode4 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.extraParam;
        int iHashCode6 = (iHashCode5 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.mobParam;
        return iHashCode6 + (str5 != null ? str5.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("DigitalArea(id=");
        sb.append(this.id);
        sb.append(", title=");
        sb.append(this.title);
        sb.append(", content=");
        sb.append(this.content);
        sb.append(", count=");
        sb.append(this.count);
        sb.append(", schema=");
        sb.append(this.schema);
        sb.append(", extraParam=");
        sb.append(this.extraParam);
        sb.append(", mobParam=");
        sb.append(this.mobParam);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        if (this.id == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeInt(this.id.intValue());
        }
        parcel.writeString(this.title);
        parcel.writeString(this.content);
        if (this.count == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeLong(this.count.longValue());
        }
        parcel.writeString(this.schema);
        parcel.writeString(this.extraParam);
        parcel.writeString(this.mobParam);
    }

    public final String getContent() {
        return this.content;
    }

    public final Long getCount() {
        return this.count;
    }

    public final String getExtraParam() {
        return this.extraParam;
    }

    public final Integer getId() {
        return this.id;
    }

    public final String getMobParam() {
        return this.mobParam;
    }

    public final String getSchema() {
        return this.schema;
    }

    public final String getTitle() {
        return this.title;
    }

    public DigitalArea() {
        this(null, null, null, null, null, null, null);
    }

    public DigitalArea(Parcel parcel) {
        this(null, null, null, null, null, null, null);
        if (parcel.readByte() == 0) {
            this.id = null;
        } else {
            this.id = Integer.valueOf(parcel.readInt());
        }
        this.title = parcel.readString();
        this.content = parcel.readString();
        if (parcel.readByte() == 0) {
            this.count = null;
        } else {
            this.count = Long.valueOf(parcel.readLong());
        }
        this.schema = parcel.readString();
        this.extraParam = parcel.readString();
        this.mobParam = parcel.readString();
    }

    public DigitalArea(Integer num, String str, String str2, Long l, String str3, String str4, String str5) {
        this.id = num;
        this.title = str;
        this.content = str2;
        this.count = l;
        this.schema = str3;
        this.extraParam = str4;
        this.mobParam = str5;
    }
}
