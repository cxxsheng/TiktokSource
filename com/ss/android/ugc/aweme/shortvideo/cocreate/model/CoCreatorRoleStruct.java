package com.ss.android.ugc.aweme.shortvideo.cocreate.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.shortvideo.cocreate.model.CoCreatorRoleStruct;
import com.xiaomi.mipush.sdk.MiPushMessage;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class CoCreatorRoleStruct implements Parcelable {
    public static final Parcelable.Creator<CoCreatorRoleStruct> CREATOR = new Parcelable.Creator<CoCreatorRoleStruct>() { // from class: X.0Gnc
        @Override // android.os.Parcelable.Creator
        public final CoCreatorRoleStruct[] newArray(int i) {
            return new CoCreatorRoleStruct[i];
        }

        @Override // android.os.Parcelable.Creator
        public final CoCreatorRoleStruct createFromParcel(Parcel parcel) {
            Integer numValueOf;
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            int i = parcel.readInt();
            String string = parcel.readString();
            if (parcel.readInt() == 0) {
                numValueOf = null;
            } else {
                numValueOf = Integer.valueOf(parcel.readInt());
            }
            return new CoCreatorRoleStruct(i, string, numValueOf, parcel.readString());
        }
    };

    @SerializedName("id")
    public int a;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public String b;

    @SerializedName("max_num")
    public Integer c;

    @SerializedName("desc")
    public String d;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CoCreatorRoleStruct)) {
            return false;
        }
        CoCreatorRoleStruct coCreatorRoleStruct = (CoCreatorRoleStruct) obj;
        return this.a == coCreatorRoleStruct.a && Intrinsics.areEqual(this.b, coCreatorRoleStruct.b) && Intrinsics.areEqual(this.c, coCreatorRoleStruct.c) && Intrinsics.areEqual(this.d, coCreatorRoleStruct.d);
    }

    public final int hashCode() {
        int i = this.a * 31;
        String str = this.b;
        int iHashCode = (i + (str == null ? 0 : str.hashCode())) * 31;
        Integer num = this.c;
        return ((iHashCode + (num != null ? num.hashCode() : 0)) * 31) + this.d.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CoCreatorRoleStruct(id=");
        sb.append(this.a);
        sb.append(", title=");
        sb.append(this.b);
        sb.append(", max=");
        sb.append(this.c);
        sb.append(", desc=");
        sb.append(this.d);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        int iIntValue;
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeInt(this.a);
        dest.writeString(this.b);
        Integer num = this.c;
        if (num == null) {
            iIntValue = 0;
        } else {
            dest.writeInt(1);
            iIntValue = num.intValue();
        }
        dest.writeInt(iIntValue);
        dest.writeString(this.d);
    }

    public final String LIZ() {
        return this.d;
    }

    public final int LIZIZ() {
        return this.a;
    }

    public final Integer LIZJ() {
        return this.c;
    }

    public final String LIZLLL() {
        return this.b;
    }

    public CoCreatorRoleStruct() {
        this(0, "", null, "");
    }

    public CoCreatorRoleStruct(int i, String str, Integer num, String desc) {
        Intrinsics.checkNotNullParameter(desc, "desc");
        this.a = i;
        this.b = str;
        this.c = num;
        this.d = desc;
    }
}
