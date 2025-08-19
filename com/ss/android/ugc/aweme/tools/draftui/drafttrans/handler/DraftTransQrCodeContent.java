package com.ss.android.ugc.aweme.tools.draftui.drafttrans.handler;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.tools.draftui.drafttrans.handler.DraftTransQrCodeContent;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import com.xiaomi.mipush.sdk.Constants;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes24.dex */
public final class DraftTransQrCodeContent implements Parcelable {
    public static final Parcelable.Creator<DraftTransQrCodeContent> CREATOR = new Parcelable.Creator<DraftTransQrCodeContent>() { // from class: X.0lyG
        @Override // android.os.Parcelable.Creator
        public final DraftTransQrCodeContent[] newArray(int i) {
            return new DraftTransQrCodeContent[i];
        }

        @Override // android.os.Parcelable.Creator
        public final DraftTransQrCodeContent createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new DraftTransQrCodeContent(parcel.readString(), parcel.readInt(), parcel.readLong(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readInt());
        }
    };

    @SerializedName("ip")
    public final String a;

    @SerializedName("port")
    public final int b;

    @SerializedName(Constants.EXTRA_KEY_APP_VERSION)
    public final long c;

    @SerializedName("sec_uid")
    public final String d;

    @SerializedName("platform")
    public final String e;

    @SerializedName("secret_key")
    public final String f;

    @SerializedName("api_version")
    public final int g;

    public final Object[] LIZLLL() {
        return new Object[]{this.a, Integer.valueOf(this.b), Long.valueOf(this.c), this.d, this.e, this.f, Integer.valueOf(this.g)};
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof DraftTransQrCodeContent) {
            return CheckNpe.checkEqual(((DraftTransQrCodeContent) obj).LIZLLL(), LIZLLL());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZLLL());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("DraftTransQrCodeContent:%s,%s,%s,%s,%s,%s,%s", LIZLLL());
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.a);
        dest.writeInt(this.b);
        dest.writeLong(this.c);
        dest.writeString(this.d);
        dest.writeString(this.e);
        dest.writeString(this.f);
        dest.writeInt(this.g);
    }

    public final int LIZ() {
        return this.g;
    }

    public final long LIZIZ() {
        return this.c;
    }

    public final String LIZJ() {
        return this.a;
    }

    public final int LJ() {
        return this.b;
    }

    public final String LJFF() {
        return this.d;
    }

    public final String LJI() {
        return this.f;
    }

    public DraftTransQrCodeContent() {
        this("", -1, -1L, "", "", "", DraftTransAPIVersion.ONE.getFlag());
    }

    public final boolean LJII() {
        if (this.a.length() > 0 && this.b > 0 && this.c >= 0 && this.d.length() > 0 && this.e.length() > 0 && this.f.length() > 0) {
            return true;
        }
        return false;
    }

    public DraftTransQrCodeContent(String ip, int i, long j, String secUid, String platform, String secretKey, int i2) {
        Intrinsics.checkNotNullParameter(ip, "ip");
        Intrinsics.checkNotNullParameter(secUid, "secUid");
        Intrinsics.checkNotNullParameter(platform, "platform");
        Intrinsics.checkNotNullParameter(secretKey, "secretKey");
        this.a = ip;
        this.b = i;
        this.c = j;
        this.d = secUid;
        this.e = platform;
        this.f = secretKey;
        this.g = i2;
    }
}
