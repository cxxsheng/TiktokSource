package com.ss.android.ugc.aweme.im.sdk.chat.playpanel;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes51.dex */
public final class FeaturePanelItemBadge implements Serializable, Parcelable {
    public static final Parcelable.Creator<FeaturePanelItemBadge> CREATOR = new C445510HSg(FeaturePanelItemBadge.class);

    @SerializedName("enabled")
    public Boolean enabled;

    @SerializedName("kind")
    public String kind;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        byte b;
        if (this.enabled == null) {
            b = 0;
        } else {
            parcel.writeByte((byte) 1);
            b = this.enabled.booleanValue() ? (byte) 1 : (byte) 0;
        }
        parcel.writeByte(b);
        parcel.writeString(this.kind);
    }

    public FeaturePanelItemBadge() {
    }

    public final Boolean getEnabled() {
        return this.enabled;
    }

    public final String getKind() {
        return this.kind;
    }

    public final void setEnabled(Boolean bool) {
        this.enabled = bool;
    }

    public final void setKind(String str) {
        this.kind = str;
    }

    public FeaturePanelItemBadge(Parcel parcel) {
        boolean z;
        Boolean boolValueOf;
        if (parcel.readByte() == 0) {
            boolValueOf = null;
        } else {
            if (parcel.readByte() != 0) {
                z = true;
            } else {
                z = false;
            }
            boolValueOf = Boolean.valueOf(z);
        }
        this.enabled = boolValueOf;
        this.kind = parcel.readString();
    }
}
