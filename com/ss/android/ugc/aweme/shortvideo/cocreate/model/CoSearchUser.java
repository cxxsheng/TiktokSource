package com.ss.android.ugc.aweme.shortvideo.cocreate.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.shortvideo.cocreate.model.CoSearchUser;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class CoSearchUser implements Parcelable {
    public static final Parcelable.Creator<CoSearchUser> CREATOR = new Parcelable.Creator<CoSearchUser>() { // from class: X.0Ft3
        @Override // android.os.Parcelable.Creator
        public final CoSearchUser[] newArray(int i) {
            return new CoSearchUser[i];
        }

        @Override // android.os.Parcelable.Creator
        public final CoSearchUser createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            parcel.readInt();
            return new CoSearchUser();
        }
    };

    @SerializedName("fans_num")
    public long c;

    @SerializedName("avatar")
    public UrlModel d;

    @SerializedName("ban_be_coCreator")
    public int e;

    @SerializedName("verify_type")
    public int g;

    @SerializedName("role_info")
    public CoCreatorRoleStruct j;

    @SerializedName("uid")
    public String a = "";

    @SerializedName("user_name")
    public String b = "";

    @SerializedName("ban_reason")
    public String f = "";

    @SerializedName("account_cert_info")
    public final String h = "";

    @SerializedName("verify_content")
    public String i = "";

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeInt(1);
    }

    public final String LIZ() {
        return this.h;
    }

    public final UrlModel LIZIZ() {
        return this.d;
    }

    public final int LIZJ() {
        return this.e;
    }

    public final String LIZLLL() {
        return this.f;
    }

    public final long LJ() {
        return this.c;
    }

    public final String LJFF() {
        return this.b;
    }

    public final CoCreatorRoleStruct LJI() {
        return this.j;
    }

    public final String LJII() {
        return this.a;
    }
}
