package com.ss.android.ugc.aweme.im.sdk.chat.platform;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.PushMessageHelper;
import java.util.List;

/* loaded from: classes31.dex */
public final class MessageMenuConf implements Parcelable {
    public static final Parcelable.Creator<MessageMenuConf> CREATOR = new C445510HSg(MessageMenuConf.class);

    @SerializedName(PushMessageHelper.MESSAGE_TYPE)
    public Integer a;

    @SerializedName("awe_type")
    public Integer b;

    @SerializedName("min_support_version")
    public String c;

    @SerializedName("message_menu_list")
    public List<Integer> d;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        if (this.a == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeInt(this.a.intValue());
        }
        if (this.b == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeInt(this.b.intValue());
        }
        parcel.writeString(this.c);
        parcel.writeList(this.d);
    }

    public MessageMenuConf() {
    }

    public final Integer LIZ() {
        return this.b;
    }

    public final List<Integer> LIZIZ() {
        return this.d;
    }

    public final Integer LIZJ() {
        return this.a;
    }

    public final String LIZLLL() {
        return this.c;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[message_type:");
        sb.append(this.a);
        sb.append(", awe_type:");
        sb.append(this.b);
        sb.append(", min_support_version:");
        sb.append(this.c);
        sb.append(", menuList:");
        sb.append(this.d);
        sb.append("]\n");
        return StringBuilderCache.release(sb);
    }

    public final void LJ(Integer num) {
        this.b = num;
    }

    public final void LJFF(List<Integer> list) {
        this.d = list;
    }

    public final void LJI(Integer num) {
        this.a = num;
    }

    public final void LJII(String str) {
        this.c = str;
    }

    public MessageMenuConf(Parcel parcel) {
        if (parcel.readByte() == 0) {
            this.a = null;
        } else {
            this.a = Integer.valueOf(parcel.readInt());
        }
        if (parcel.readByte() == 0) {
            this.b = null;
        } else {
            this.b = Integer.valueOf(parcel.readInt());
        }
        this.c = parcel.readString();
        this.d = parcel.readArrayList(MessageMenuConf.class.getClassLoader());
    }
}
