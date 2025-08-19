package com.ss.android.ugc.aweme.socialnotice.bean;

import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.socialnotice.bean.MessageExtraStruct;
import com.xiaomi.mipush.sdk.Constants;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes37.dex */
public final class MessageExtraStruct implements Parcelable {
    public static final Parcelable.Creator<MessageExtraStruct> CREATOR = new Parcelable.Creator<MessageExtraStruct>() { // from class: X.0eaO
        @Override // android.os.Parcelable.Creator
        public final MessageExtraStruct[] newArray(int i) {
            return new MessageExtraStruct[i];
        }

        @Override // android.os.Parcelable.Creator
        public final MessageExtraStruct createFromParcel(Parcel parcel) {
            Long lValueOf;
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            String string = parcel.readString();
            String string2 = parcel.readString();
            String string3 = parcel.readString();
            String string4 = parcel.readString();
            String string5 = parcel.readString();
            if (parcel.readInt() == 0) {
                lValueOf = null;
            } else {
                lValueOf = Long.valueOf(parcel.readLong());
            }
            return new MessageExtraStruct(string, string2, string3, string4, string5, lValueOf, parcel.readString(), parcel.readString(), parcel.readString());
        }
    };

    @SerializedName("account_type")
    public String a;

    @SerializedName("message_extra")
    public String b;

    @SerializedName("notice_type")
    public String c;

    @SerializedName("order_id")
    public String d;

    @SerializedName("template_id")
    public String e;

    @SerializedName("group_id")
    public Long f;

    @SerializedName(Constants.APP_ID)
    public String g;

    @SerializedName("app_name")
    public String h;

    @SerializedName("mp_msg_id")
    public String i;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MessageExtraStruct)) {
            return false;
        }
        MessageExtraStruct messageExtraStruct = (MessageExtraStruct) obj;
        return Intrinsics.areEqual(this.a, messageExtraStruct.a) && Intrinsics.areEqual(this.b, messageExtraStruct.b) && Intrinsics.areEqual(this.c, messageExtraStruct.c) && Intrinsics.areEqual(this.d, messageExtraStruct.d) && Intrinsics.areEqual(this.e, messageExtraStruct.e) && Intrinsics.areEqual(this.f, messageExtraStruct.f) && Intrinsics.areEqual(this.g, messageExtraStruct.g) && Intrinsics.areEqual(this.h, messageExtraStruct.h) && Intrinsics.areEqual(this.i, messageExtraStruct.i);
    }

    public final int hashCode() {
        String str = this.a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.b;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.c;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.d;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.e;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        Long l = this.f;
        int iHashCode6 = (iHashCode5 + (l == null ? 0 : l.hashCode())) * 31;
        String str6 = this.g;
        int iHashCode7 = (iHashCode6 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.h;
        int iHashCode8 = (iHashCode7 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.i;
        return iHashCode8 + (str8 != null ? str8.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MessageExtraStruct(accountType=");
        sb.append(this.a);
        sb.append(", messageExtra=");
        sb.append(this.b);
        sb.append(", noticeType=");
        sb.append(this.c);
        sb.append(", orderId=");
        sb.append(this.d);
        sb.append(", templateId=");
        sb.append(this.e);
        sb.append(", groupId=");
        sb.append(this.f);
        sb.append(", appId=");
        sb.append(this.g);
        sb.append(", appName=");
        sb.append(this.h);
        sb.append(", mpMessageId=");
        sb.append(this.i);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.a);
        dest.writeString(this.b);
        dest.writeString(this.c);
        dest.writeString(this.d);
        dest.writeString(this.e);
        Long l = this.f;
        if (l == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeLong(l.longValue());
        }
        dest.writeString(this.g);
        dest.writeString(this.h);
        dest.writeString(this.i);
    }

    public final String LIZ() {
        return this.a;
    }

    public final String LIZIZ() {
        return this.g;
    }

    public final String LIZJ() {
        return this.h;
    }

    public final Long LIZLLL() {
        return this.f;
    }

    public final String LJ() {
        return this.i;
    }

    public final String LJFF() {
        return this.d;
    }

    public final String LJI() {
        return this.e;
    }

    public MessageExtraStruct() {
        this(null, null, null, null, null, null, null, null, null);
    }

    public MessageExtraStruct(String str, String str2, String str3, String str4, String str5, Long l, String str6, String str7, String str8) {
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = str4;
        this.e = str5;
        this.f = l;
        this.g = str6;
        this.h = str7;
        this.i = str8;
    }
}
