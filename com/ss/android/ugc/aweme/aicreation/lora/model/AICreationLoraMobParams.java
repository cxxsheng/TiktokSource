package com.ss.android.ugc.aweme.aicreation.lora.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.aicreation.lora.model.AICreationLoraMobParams;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class AICreationLoraMobParams implements Parcelable {
    public static final Parcelable.Creator<AICreationLoraMobParams> CREATOR = new Parcelable.Creator<AICreationLoraMobParams>() { // from class: X.0GOd
        @Override // android.os.Parcelable.Creator
        public final AICreationLoraMobParams[] newArray(int i) {
            return new AICreationLoraMobParams[i];
        }

        @Override // android.os.Parcelable.Creator
        public final AICreationLoraMobParams createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new AICreationLoraMobParams(parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readInt());
        }
    };
    public final String a;
    public final String b;
    public final String c;
    public final String d;
    public final String e;
    public final String f;
    public final String g;
    public final int h;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AICreationLoraMobParams)) {
            return false;
        }
        AICreationLoraMobParams aICreationLoraMobParams = (AICreationLoraMobParams) obj;
        return Intrinsics.areEqual(this.a, aICreationLoraMobParams.a) && Intrinsics.areEqual(this.b, aICreationLoraMobParams.b) && Intrinsics.areEqual(this.c, aICreationLoraMobParams.c) && Intrinsics.areEqual(this.d, aICreationLoraMobParams.d) && Intrinsics.areEqual(this.e, aICreationLoraMobParams.e) && Intrinsics.areEqual(this.f, aICreationLoraMobParams.f) && Intrinsics.areEqual(this.g, aICreationLoraMobParams.g) && this.h == aICreationLoraMobParams.h;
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
        String str6 = this.f;
        int iHashCode6 = (iHashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.g;
        return ((iHashCode6 + (str7 != null ? str7.hashCode() : 0)) * 31) + this.h;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AICreationLoraMobParams(tabName=");
        sb.append(this.a);
        sb.append(", forceEnterFrom=");
        sb.append(this.b);
        sb.append(", aigcType=");
        sb.append(this.c);
        sb.append(", originalPropId=");
        sb.append(this.d);
        sb.append(", aiEntrance=");
        sb.append(this.e);
        sb.append(", aiCreatePage=");
        sb.append(this.f);
        sb.append(", aiRoleEnterMethod=");
        sb.append(this.g);
        sb.append(", aiLoraMaterialType=");
        sb.append(this.h);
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
        dest.writeString(this.f);
        dest.writeString(this.g);
        dest.writeInt(this.h);
    }

    public /* synthetic */ AICreationLoraMobParams(String str, String str2, String str3, String str4, String str5, String str6) {
        this(str, str2, str3, str4, str5, "", str6, 1);
    }

    public AICreationLoraMobParams(String str, String str2, String str3, String str4, String str5, String str6, String str7, int i) {
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = str4;
        this.e = str5;
        this.f = str6;
        this.g = str7;
        this.h = i;
    }
}
