package com.ss.android.ugc.aweme.commerce;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.io.Serializable;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class ProfileEditButton implements Serializable, Parcelable {
    public static final Parcelable.Creator<ProfileEditButton> CREATOR = new C445510HSg(ProfileEditButton.class);

    @SerializedName("cert_show")
    public final CertShow certShow;

    public final ProfileEditButton copy(CertShow certShow) {
        return new ProfileEditButton(certShow);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof ProfileEditButton) && Intrinsics.areEqual(this.certShow, ((ProfileEditButton) obj).certShow);
    }

    public int hashCode() {
        CertShow certShow = this.certShow;
        if (certShow == null) {
            return 0;
        }
        return certShow.hashCode();
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ProfileEditButton(certShow=");
        sb.append(this.certShow);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeParcelable(this.certShow, i);
    }

    public static final class CertShow implements Serializable, Parcelable {
        public static final Parcelable.Creator<CertShow> CREATOR = new C445510HSg(CertShow.class);

        @SerializedName("Show")
        public final boolean show;

        public final Object[] LIZ() {
            return new Object[]{Boolean.valueOf(this.show)};
        }

        public final CertShow copy(boolean z) {
            return new CertShow(z);
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj instanceof CertShow) {
                return CheckNpe.checkEqual(((CertShow) obj).LIZ(), LIZ());
            }
            return false;
        }

        public int hashCode() {
            return Objects.hash(LIZ());
        }

        public String toString() {
            return CheckNpe.toStringFormat("ProfileEditButton$CertShow:%s", LIZ());
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            parcel.writeByte(this.show ? (byte) 1 : (byte) 0);
        }

        public final boolean getShow() {
            return this.show;
        }

        public CertShow() {
            this(false);
        }

        public CertShow(boolean z) {
            this.show = z;
        }

        public CertShow(Parcel parcel) {
            this(false);
            this.show = parcel.readByte() != 0;
        }
    }

    public final CertShow getCertShow() {
        return this.certShow;
    }

    public ProfileEditButton() {
        this((CertShow) null);
    }

    public ProfileEditButton(CertShow certShow) {
        this.certShow = certShow;
    }

    public ProfileEditButton(Parcel parcel) {
        this((CertShow) null);
        this.certShow = (CertShow) parcel.readParcelable(CertShow.class.getClassLoader());
    }
}
