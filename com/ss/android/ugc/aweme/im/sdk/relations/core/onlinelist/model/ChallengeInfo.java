package com.ss.android.ugc.aweme.im.sdk.relations.core.onlinelist.model;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes54.dex */
public final class ChallengeInfo implements Parcelable {
    public static final Parcelable.Creator<ChallengeInfo> CREATOR = new C445510HSg(ChallengeInfo.class);

    @SerializedName("cid")
    public String a;

    @SerializedName("cha_name")
    public String b;

    @SerializedName("cover_item")
    public UrlModel c;

    @SerializedName("schema")
    public String d;

    @SerializedName("last_visit_time")
    public long e;

    @SerializedName("view_count")
    public long f;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.a);
        parcel.writeString(this.b);
        parcel.writeParcelable(this.c, i);
        parcel.writeString(this.d);
        parcel.writeLong(this.e);
        parcel.writeLong(this.f);
    }

    public ChallengeInfo() {
    }

    public final int hashCode() {
        int iHashCode;
        int iHashCode2;
        int iHashCode3;
        int iHashCode4;
        String str = this.b;
        UrlModel urlModel = this.c;
        String str2 = this.a;
        String str3 = this.d;
        Long lValueOf = Long.valueOf(this.e);
        int iHashCode5 = 0;
        if (str == null) {
            iHashCode = 0;
        } else {
            iHashCode = str.hashCode();
        }
        if (urlModel == null) {
            iHashCode2 = 0;
        } else {
            iHashCode2 = urlModel.hashCode();
        }
        if (str2 == null) {
            iHashCode3 = 0;
        } else {
            iHashCode3 = str2.hashCode();
        }
        if (str3 == null) {
            iHashCode4 = 0;
        } else {
            iHashCode4 = str3.hashCode();
        }
        if (lValueOf != null) {
            iHashCode5 = lValueOf.hashCode();
        }
        return ((((((((iHashCode + 31) * 31) + iHashCode2) * 31) + iHashCode3) * 31) + iHashCode4) * 31) + iHashCode5;
    }

    public ChallengeInfo(Parcel parcel) {
        this.a = parcel.readString();
        this.b = parcel.readString();
        this.c = (UrlModel) parcel.readParcelable(UrlModel.class.getClassLoader());
        this.d = parcel.readString();
        this.e = parcel.readLong();
        this.f = parcel.readLong();
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof ChallengeInfo) {
            ChallengeInfo challengeInfo = (ChallengeInfo) obj;
            if (Intrinsics.areEqual(this.b, challengeInfo.b) && Intrinsics.areEqual(this.c, challengeInfo.c) && Intrinsics.areEqual(this.a, challengeInfo.a) && Intrinsics.areEqual(this.d, challengeInfo.d) && this.e == challengeInfo.e) {
                return true;
            }
        }
        return super.equals(obj);
    }
}
