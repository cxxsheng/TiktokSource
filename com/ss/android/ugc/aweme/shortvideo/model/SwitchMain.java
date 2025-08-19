package com.ss.android.ugc.aweme.shortvideo.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public final class SwitchMain implements Parcelable, Serializable {
    public static final Parcelable.Creator<SwitchMain> CREATOR = new Creator();

    @SerializedName("default_mode")
    public Integer defaultMode;

    @SerializedName("support")
    public Boolean support;

    public final SwitchMain copy(Boolean bool, Integer num) {
        return new SwitchMain(bool, num);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SwitchMain)) {
            return false;
        }
        SwitchMain switchMain = (SwitchMain) obj;
        return Intrinsics.areEqual(this.support, switchMain.support) && Intrinsics.areEqual(this.defaultMode, switchMain.defaultMode);
    }

    public int hashCode() {
        Boolean bool = this.support;
        int iHashCode = (bool == null ? 0 : bool.hashCode()) * 31;
        Integer num = this.defaultMode;
        return iHashCode + (num != null ? num.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SwitchMain(support=");
        sb.append(this.support);
        sb.append(", defaultMode=");
        sb.append(this.defaultMode);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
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

    public SwitchMain() {
        this(null, null);
    }

    public static final class Creator implements Parcelable.Creator<SwitchMain> {
        @Override // android.os.Parcelable.Creator
        public final SwitchMain[] newArray(int i) {
            return new SwitchMain[i];
        }

        @Override // android.os.Parcelable.Creator
        public final SwitchMain createFromParcel(Parcel parcel) {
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
            return new SwitchMain(boolValueOf, numValueOf);
        }
    }

    public final void setDefaultMode(Integer num) {
        this.defaultMode = num;
    }

    public final void setSupport(Boolean bool) {
        this.support = bool;
    }

    public SwitchMain(Boolean bool, Integer num) {
        this.support = bool;
        this.defaultMode = num;
    }
}
