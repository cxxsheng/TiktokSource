package com.ss.android.ugc.aweme.homepage.api.data;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* loaded from: classes2.dex */
public final class NearbyRebootRecoverDotConfig implements Parcelable {
    public static final Parcelable.Creator<NearbyRebootRecoverDotConfig> CREATOR = new C445510HSg(NearbyRebootRecoverDotConfig.class);

    @SerializedName("reboot_recover_dot_downgrade")
    public final int rebootRecoverDotDowngrade;

    private Object[] getObjects() {
        return new Object[]{Integer.valueOf(this.rebootRecoverDotDowngrade)};
    }

    public final NearbyRebootRecoverDotConfig copy(int i) {
        return new NearbyRebootRecoverDotConfig(i);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof NearbyRebootRecoverDotConfig) {
            return CheckNpe.checkEqual(((NearbyRebootRecoverDotConfig) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("NearbyRebootRecoverDotConfig:%s", getObjects());
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.rebootRecoverDotDowngrade);
    }

    public final int getRebootRecoverDotDowngrade() {
        return this.rebootRecoverDotDowngrade;
    }

    public NearbyRebootRecoverDotConfig() {
        this(0);
    }

    public NearbyRebootRecoverDotConfig(Parcel parcel) {
        this(0);
        this.rebootRecoverDotDowngrade = parcel.readInt();
    }

    public NearbyRebootRecoverDotConfig(int i) {
        this.rebootRecoverDotDowngrade = i;
    }
}
