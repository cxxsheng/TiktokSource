package com.ss.ugc.aweme.creation.camera;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.ugc.aweme.creation.camera.DuetSwitchMain;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public class DuetSwitchMain implements Parcelable, Serializable {
    public static final Parcelable.Creator<DuetSwitchMain> CREATOR = new Parcelable.Creator<DuetSwitchMain>() { // from class: X.0LBl
        @Override // android.os.Parcelable.Creator
        public final DuetSwitchMain[] newArray(int i) {
            return new DuetSwitchMain[i];
        }

        @Override // android.os.Parcelable.Creator
        public final DuetSwitchMain createFromParcel(Parcel parcel) {
            boolean z;
            Boolean boolValueOf;
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            Integer numValueOf = null;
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
            if (parcel.readInt() != 0) {
                numValueOf = Integer.valueOf(parcel.readInt());
            }
            return new DuetSwitchMain(boolValueOf, numValueOf);
        }
    };

    @SerializedName("default_mode")
    public Integer defaultMode;

    @SerializedName("support")
    public Boolean support;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        Boolean bool = this.support;
        if (bool == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(bool.booleanValue() ? 1 : 0);
        }
        Integer num = this.defaultMode;
        if (num == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(num.intValue());
        }
    }

    public final Integer getDefaultMode() {
        return this.defaultMode;
    }

    public final Boolean getSupport() {
        return this.support;
    }

    public DuetSwitchMain() {
        this(null, null);
    }

    public final void setDefaultMode(Integer num) {
        this.defaultMode = num;
    }

    public final void setSupport(Boolean bool) {
        this.support = bool;
    }

    public DuetSwitchMain(Boolean bool, Integer num) {
        this.support = bool;
        this.defaultMode = num;
    }
}
