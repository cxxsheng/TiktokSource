package com.ss.android.ugc.aweme.homepage.api.data;

import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.homepage.api.data.NearbyFeedStyleConfig;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public final class NearbyFeedStyleConfig implements Parcelable {
    public static final Parcelable.Creator<NearbyFeedStyleConfig> CREATOR = new Parcelable.Creator<NearbyFeedStyleConfig>() { // from class: X.0bYi
        @Override // android.os.Parcelable.Creator
        public final NearbyFeedStyleConfig[] newArray(int i) {
            return new NearbyFeedStyleConfig[i];
        }

        @Override // android.os.Parcelable.Creator
        public final NearbyFeedStyleConfig createFromParcel(Parcel parcel) {
            Integer numValueOf;
            boolean z;
            Boolean boolValueOf;
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            Boolean boolValueOf2 = null;
            if (parcel.readInt() == 0) {
                numValueOf = null;
            } else {
                numValueOf = Integer.valueOf(parcel.readInt());
            }
            boolean z2 = true;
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
                if (parcel.readInt() == 0) {
                    z2 = false;
                }
                boolValueOf2 = Boolean.valueOf(z2);
            }
            return new NearbyFeedStyleConfig(numValueOf, boolValueOf, boolValueOf2);
        }
    };

    @SerializedName("feed_style")
    public final Integer a;

    @SerializedName("dual_has_search")
    public final Boolean b;

    @SerializedName("enable_switch_feed_style")
    public final Boolean c;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof NearbyFeedStyleConfig)) {
            return false;
        }
        NearbyFeedStyleConfig nearbyFeedStyleConfig = (NearbyFeedStyleConfig) obj;
        return Intrinsics.areEqual(this.a, nearbyFeedStyleConfig.a) && Intrinsics.areEqual(this.b, nearbyFeedStyleConfig.b) && Intrinsics.areEqual(this.c, nearbyFeedStyleConfig.c);
    }

    public final int hashCode() {
        Integer num = this.a;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        Boolean bool = this.b;
        int iHashCode2 = (iHashCode + (bool == null ? 0 : bool.hashCode())) * 31;
        Boolean bool2 = this.c;
        return iHashCode2 + (bool2 != null ? bool2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("NearbyFeedStyleConfig(feedStyle=");
        sb.append(this.a);
        sb.append(", dualHasSearch=");
        sb.append(this.b);
        sb.append(", enableSwitchFeedStyle=");
        sb.append(this.c);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        Integer num = this.a;
        if (num == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(num.intValue());
        }
        Boolean bool = this.b;
        if (bool == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(bool.booleanValue() ? 1 : 0);
        }
        Boolean bool2 = this.c;
        if (bool2 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(bool2.booleanValue() ? 1 : 0);
        }
    }

    public final Boolean LIZ() {
        return this.b;
    }

    public final Boolean LIZIZ() {
        return this.c;
    }

    public final Integer LIZJ() {
        return this.a;
    }

    public NearbyFeedStyleConfig() {
        this(null, null, null);
    }

    public NearbyFeedStyleConfig(Parcel parcel) {
        boolean z;
        this(null, null, null);
        if (parcel.readByte() == 0) {
            this.a = null;
        } else {
            this.a = Integer.valueOf(parcel.readInt());
        }
        if (parcel.readByte() == 0) {
            this.b = null;
        } else {
            if (parcel.readByte() != 0) {
                z = true;
            } else {
                z = false;
            }
            this.b = Boolean.valueOf(z);
        }
        if (parcel.readByte() == 0) {
            this.c = null;
        } else {
            this.c = Boolean.valueOf(parcel.readByte() != 0);
        }
    }

    public NearbyFeedStyleConfig(Integer num, Boolean bool, Boolean bool2) {
        this.a = num;
        this.b = bool;
        this.c = bool2;
    }
}
