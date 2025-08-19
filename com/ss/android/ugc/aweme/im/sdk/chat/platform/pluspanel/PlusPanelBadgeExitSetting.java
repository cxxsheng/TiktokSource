package com.ss.android.ugc.aweme.im.sdk.chat.platform.pluspanel;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes12.dex */
public final class PlusPanelBadgeExitSetting implements Serializable, Parcelable {
    public static final Parcelable.Creator<PlusPanelBadgeExitSetting> CREATOR = new C445510HSg(PlusPanelBadgeExitSetting.class);

    @SerializedName("identifier")
    public final String identifier;

    @SerializedName("value")
    public final Integer value;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.identifier);
        if (this.value == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeInt(this.value.intValue());
        }
    }

    public PlusPanelBadgeExitSetting() {
    }

    public final String getIdentifier() {
        return this.identifier;
    }

    public final Integer getValue() {
        return this.value;
    }

    public PlusPanelBadgeExitSetting(Parcel parcel) {
        Integer numValueOf;
        this.identifier = parcel.readString();
        if (parcel.readByte() == 0) {
            numValueOf = null;
        } else {
            numValueOf = Integer.valueOf(parcel.readInt());
        }
        this.value = numValueOf;
    }
}
