package com.ss.android.ugc.aweme.openplatform.verifiedexchange.domain.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.openplatform.verifiedexchange.domain.model.VerifiedExchangeModel;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public final class VerifiedExchangeModel implements Parcelable {
    public static final Parcelable.Creator<VerifiedExchangeModel> CREATOR = new Parcelable.Creator<VerifiedExchangeModel>() { // from class: X.0LJu
        @Override // android.os.Parcelable.Creator
        public final VerifiedExchangeModel[] newArray(int i) {
            return new VerifiedExchangeModel[i];
        }

        @Override // android.os.Parcelable.Creator
        public final VerifiedExchangeModel createFromParcel(Parcel parcel) {
            VerifiedExchangeModel.VerifiedExchangeData verifiedExchangeDataCreateFromParcel;
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            if (parcel.readInt() == 0) {
                verifiedExchangeDataCreateFromParcel = null;
            } else {
                verifiedExchangeDataCreateFromParcel = VerifiedExchangeModel.VerifiedExchangeData.CREATOR.createFromParcel(parcel);
            }
            return new VerifiedExchangeModel(verifiedExchangeDataCreateFromParcel, parcel.readString(), parcel.readString(), parcel.readString());
        }
    };

    @SerializedName("data")
    public final VerifiedExchangeData a;

    @SerializedName("err_msg")
    public final String b;

    @SerializedName("err_no")
    public final String c;

    @SerializedName("log_id")
    public final String d;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof VerifiedExchangeModel)) {
            return false;
        }
        VerifiedExchangeModel verifiedExchangeModel = (VerifiedExchangeModel) obj;
        return Intrinsics.areEqual(this.a, verifiedExchangeModel.a) && Intrinsics.areEqual(this.b, verifiedExchangeModel.b) && Intrinsics.areEqual(this.c, verifiedExchangeModel.c) && Intrinsics.areEqual(this.d, verifiedExchangeModel.d);
    }

    public final int hashCode() {
        VerifiedExchangeData verifiedExchangeData = this.a;
        int iHashCode = (verifiedExchangeData == null ? 0 : verifiedExchangeData.hashCode()) * 31;
        String str = this.b;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.c;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.d;
        return iHashCode3 + (str3 != null ? str3.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("VerifiedExchangeModel(data=");
        sb.append(this.a);
        sb.append(", errMsg=");
        sb.append(this.b);
        sb.append(", errNo=");
        sb.append(this.c);
        sb.append(", logID=");
        sb.append(this.d);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        VerifiedExchangeData verifiedExchangeData = this.a;
        if (verifiedExchangeData == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            verifiedExchangeData.writeToParcel(dest, i);
        }
        dest.writeString(this.b);
        dest.writeString(this.c);
        dest.writeString(this.d);
    }

    public static final class VerifiedExchangeData implements Parcelable {
        public static final Parcelable.Creator<VerifiedExchangeData> CREATOR = new Parcelable.Creator<VerifiedExchangeData>() { // from class: X.0LJv
            @Override // android.os.Parcelable.Creator
            public final VerifiedExchangeModel.VerifiedExchangeData[] newArray(int i) {
                return new VerifiedExchangeModel.VerifiedExchangeData[i];
            }

            @Override // android.os.Parcelable.Creator
            public final VerifiedExchangeModel.VerifiedExchangeData createFromParcel(Parcel parcel) {
                boolean z;
                Intrinsics.checkNotNullParameter(parcel, "parcel");
                String string = parcel.readString();
                String string2 = parcel.readString();
                String string3 = parcel.readString();
                String string4 = parcel.readString();
                String string5 = parcel.readString();
                String string6 = parcel.readString();
                String string7 = parcel.readString();
                String string8 = parcel.readString();
                if (parcel.readInt() != 0) {
                    z = true;
                } else {
                    z = false;
                }
                return new VerifiedExchangeModel.VerifiedExchangeData(string, string2, string3, string4, string5, string6, string7, string8, z, parcel.createStringArrayList());
            }
        };

        @SerializedName("client_name")
        public final String a;

        @SerializedName("client_icon")
        public final String b;

        @SerializedName("source_name")
        public final String c;

        @SerializedName("source_icon")
        public final String d;

        @SerializedName("id_code")
        public final String e;

        @SerializedName("name")
        public final String f;

        @SerializedName("client_type")
        public final String g;

        @SerializedName("client_app_type")
        public final String h;

        @SerializedName("enable")
        public final boolean i;

        @SerializedName("desc")
        public final List<String> j;

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof VerifiedExchangeData)) {
                return false;
            }
            VerifiedExchangeData verifiedExchangeData = (VerifiedExchangeData) obj;
            return Intrinsics.areEqual(this.a, verifiedExchangeData.a) && Intrinsics.areEqual(this.b, verifiedExchangeData.b) && Intrinsics.areEqual(this.c, verifiedExchangeData.c) && Intrinsics.areEqual(this.d, verifiedExchangeData.d) && Intrinsics.areEqual(this.e, verifiedExchangeData.e) && Intrinsics.areEqual(this.f, verifiedExchangeData.f) && Intrinsics.areEqual(this.g, verifiedExchangeData.g) && Intrinsics.areEqual(this.h, verifiedExchangeData.h) && this.i == verifiedExchangeData.i && Intrinsics.areEqual(this.j, verifiedExchangeData.j);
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
            int iHashCode7 = (iHashCode6 + (str7 == null ? 0 : str7.hashCode())) * 31;
            String str8 = this.h;
            int iHashCode8 = (((iHashCode7 + (str8 == null ? 0 : str8.hashCode())) * 31) + (this.i ? 1231 : 1237)) * 31;
            List<String> list = this.j;
            return iHashCode8 + (list != null ? list.hashCode() : 0);
        }

        public final String toString() {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("VerifiedExchangeData(hostName=");
            sb.append(this.a);
            sb.append(", hostIconUrl=");
            sb.append(this.b);
            sb.append(", sourceName=");
            sb.append(this.c);
            sb.append(", sourceIconUrl=");
            sb.append(this.d);
            sb.append(", userID=");
            sb.append(this.e);
            sb.append(", userName=");
            sb.append(this.f);
            sb.append(", clientType=");
            sb.append(this.g);
            sb.append(", clientAppType=");
            sb.append(this.h);
            sb.append(", enable=");
            sb.append(this.i);
            sb.append(", desc=");
            sb.append(this.j);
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
            dest.writeString(this.h);
            dest.writeInt(this.i ? 1 : 0);
            dest.writeStringList(this.j);
        }

        public final String LIZ() {
            return this.h;
        }

        public final String LIZIZ() {
            return this.g;
        }

        public final List<String> LIZJ() {
            return this.j;
        }

        public final boolean LIZLLL() {
            return this.i;
        }

        public final String LJ() {
            return this.b;
        }

        public final String LJFF() {
            return this.a;
        }

        public final String LJI() {
            return this.e;
        }

        public final String LJII() {
            return this.f;
        }

        public VerifiedExchangeData(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, boolean z, List<String> list) {
            this.a = str;
            this.b = str2;
            this.c = str3;
            this.d = str4;
            this.e = str5;
            this.f = str6;
            this.g = str7;
            this.h = str8;
            this.i = z;
            this.j = list;
        }
    }

    public final VerifiedExchangeData LIZ() {
        return this.a;
    }

    public VerifiedExchangeModel(VerifiedExchangeData verifiedExchangeData, String str, String str2, String str3) {
        this.a = verifiedExchangeData;
        this.b = str;
        this.c = str2;
        this.d = str3;
    }
}
