package com.ss.android.ugc.aweme.model.router;

import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.model.router.LongVideoRelatedParams;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public final class LongVideoRelatedParams implements Parcelable {
    public static final Parcelable.Creator<LongVideoRelatedParams> CREATOR = new Parcelable.Creator<LongVideoRelatedParams>() { // from class: X.0uHO
        @Override // android.os.Parcelable.Creator
        public final LongVideoRelatedParams[] newArray(int i) {
            return new LongVideoRelatedParams[i];
        }

        @Override // android.os.Parcelable.Creator
        public final LongVideoRelatedParams createFromParcel(Parcel parcel) {
            boolean z;
            Boolean boolValueOf;
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            String string = parcel.readString();
            String string2 = parcel.readString();
            String string3 = parcel.readString();
            String string4 = parcel.readString();
            String string5 = parcel.readString();
            if (parcel.readInt() == 0) {
                boolValueOf = null;
            } else {
                if (parcel.readInt() != 0) {
                    z = true;
                } else {
                    z = false;
                }
                boolValueOf = Boolean.valueOf(z);
            }
            return new LongVideoRelatedParams(string, string2, string3, string4, string5, boolValueOf, parcel.readString(), parcel.readString());
        }
    };

    @SerializedName("show_payment_mask")
    public String a;

    @SerializedName("show_tryend_page")
    public String b;

    @SerializedName("episode_id")
    public String c;

    @SerializedName("highlight_episode_id")
    public String d;

    @SerializedName("magic3_activityId")
    public String e;

    @SerializedName("refresh_aweme")
    public Boolean f;

    @SerializedName("comment_id")
    public String g;

    @SerializedName("enter_from_bar")
    public String h;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LongVideoRelatedParams)) {
            return false;
        }
        LongVideoRelatedParams longVideoRelatedParams = (LongVideoRelatedParams) obj;
        return Intrinsics.areEqual(this.a, longVideoRelatedParams.a) && Intrinsics.areEqual(this.b, longVideoRelatedParams.b) && Intrinsics.areEqual(this.c, longVideoRelatedParams.c) && Intrinsics.areEqual(this.d, longVideoRelatedParams.d) && Intrinsics.areEqual(this.e, longVideoRelatedParams.e) && Intrinsics.areEqual(this.f, longVideoRelatedParams.f) && Intrinsics.areEqual(this.g, longVideoRelatedParams.g) && Intrinsics.areEqual(this.h, longVideoRelatedParams.h);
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
        Boolean bool = this.f;
        int iHashCode6 = (iHashCode5 + (bool == null ? 0 : bool.hashCode())) * 31;
        String str6 = this.g;
        int iHashCode7 = (iHashCode6 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.h;
        return iHashCode7 + (str7 != null ? str7.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LongVideoRelatedParams(showPaymentMask=");
        sb.append(this.a);
        sb.append(", showTryEndPage=");
        sb.append(this.b);
        sb.append(", episodeId=");
        sb.append(this.c);
        sb.append(", highlightId=");
        sb.append(this.d);
        sb.append(", magicActivityId=");
        sb.append(this.e);
        sb.append(", refreshAweme=");
        sb.append(this.f);
        sb.append(", commentId=");
        sb.append(this.g);
        sb.append(", enterFromBarId=");
        sb.append(this.h);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        int iBooleanValue;
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.a);
        dest.writeString(this.b);
        dest.writeString(this.c);
        dest.writeString(this.d);
        dest.writeString(this.e);
        Boolean bool = this.f;
        if (bool == null) {
            iBooleanValue = 0;
        } else {
            dest.writeInt(1);
            iBooleanValue = bool.booleanValue();
        }
        dest.writeInt(iBooleanValue);
        dest.writeString(this.g);
        dest.writeString(this.h);
    }

    public final String LIZ() {
        return this.c;
    }

    public final void LIZLLL() {
        this.h = "related_aweme_long";
    }

    public LongVideoRelatedParams() {
        this(null, null, null, null, null, null, null, null);
    }

    public final void LIZJ(String str) {
        this.g = str;
    }

    public final void LJ(String str) {
        this.c = str;
    }

    public final void LJFF(String str) {
        this.d = str;
    }

    public final void LJI(String str) {
        this.a = str;
    }

    public final void LIZIZ(LongVideoRelatedParams params) {
        Intrinsics.checkNotNullParameter(params, "params");
        String str = params.a;
        if (str != null) {
            this.a = str;
        }
        String str2 = params.b;
        if (str2 != null) {
            this.b = str2;
        }
        String str3 = params.c;
        if (str3 != null) {
            this.c = str3;
        }
        String str4 = params.d;
        if (str4 != null) {
            this.d = str4;
        }
        String str5 = params.e;
        if (str5 != null) {
            this.e = str5;
        }
        Boolean bool = params.f;
        if (bool != null) {
            this.f = Boolean.valueOf(bool.booleanValue());
        }
    }

    public LongVideoRelatedParams(String str, String str2, String str3, String str4, String str5, Boolean bool, String str6, String str7) {
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = str4;
        this.e = str5;
        this.f = bool;
        this.g = str6;
        this.h = str7;
    }
}
