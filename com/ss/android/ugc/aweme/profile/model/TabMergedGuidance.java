package com.ss.android.ugc.aweme.profile.model;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes54.dex */
public final class TabMergedGuidance implements Serializable, Parcelable {
    public static final Parcelable.Creator<TabMergedGuidance> CREATOR = new C445510HSg(TabMergedGuidance.class);

    @SerializedName("bubble_guidance")
    public Boolean bubbleGuidance;

    @SerializedName("tab_guidance")
    public Boolean tabGuidance;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        if (this.bubbleGuidance == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeByte(this.bubbleGuidance.booleanValue() ? (byte) 1 : (byte) 0);
        }
        if (this.tabGuidance == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeByte(this.tabGuidance.booleanValue() ? (byte) 1 : (byte) 0);
        }
    }

    public TabMergedGuidance() {
    }

    public final Boolean getBubbleGuidance() {
        return this.bubbleGuidance;
    }

    public final Boolean getTabGuidance() {
        return this.tabGuidance;
    }

    public final void setBubbleGuidance(Boolean bool) {
        this.bubbleGuidance = bool;
    }

    public final void setTabGuidance(Boolean bool) {
        this.tabGuidance = bool;
    }

    public TabMergedGuidance(Parcel parcel) {
        boolean z;
        if (parcel.readByte() == 0) {
            this.bubbleGuidance = null;
        } else {
            if (parcel.readByte() != 0) {
                z = true;
            } else {
                z = false;
            }
            this.bubbleGuidance = Boolean.valueOf(z);
        }
        if (parcel.readByte() == 0) {
            this.tabGuidance = null;
        } else {
            this.tabGuidance = Boolean.valueOf(parcel.readByte() != 0);
        }
    }
}
