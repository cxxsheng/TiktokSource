package com.ss.android.ugc.aweme.feed.model.nearby;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class NearbyChannelGuideStruct implements Serializable, Parcelable {
    public static final Parcelable.Creator<NearbyChannelGuideStruct> CREATOR = new C445510HSg(NearbyChannelGuideStruct.class);

    @SerializedName("bottom_bar")
    public final BottomBar bottomBar;

    @SerializedName("skylight_capsule")
    public final SkylightCapsule skylightCapsule;

    public final NearbyChannelGuideStruct copy(SkylightCapsule skylightCapsule, BottomBar bottomBar) {
        return new NearbyChannelGuideStruct(skylightCapsule, bottomBar);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof NearbyChannelGuideStruct)) {
            return false;
        }
        NearbyChannelGuideStruct nearbyChannelGuideStruct = (NearbyChannelGuideStruct) obj;
        return Intrinsics.areEqual(this.skylightCapsule, nearbyChannelGuideStruct.skylightCapsule) && Intrinsics.areEqual(this.bottomBar, nearbyChannelGuideStruct.bottomBar);
    }

    public int hashCode() {
        SkylightCapsule skylightCapsule = this.skylightCapsule;
        int iHashCode = (skylightCapsule == null ? 0 : skylightCapsule.hashCode()) * 31;
        BottomBar bottomBar = this.bottomBar;
        return iHashCode + (bottomBar != null ? bottomBar.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("NearbyChannelGuideStruct(skylightCapsule=");
        sb.append(this.skylightCapsule);
        sb.append(", bottomBar=");
        sb.append(this.bottomBar);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeParcelable(this.skylightCapsule, i);
        parcel.writeParcelable(this.bottomBar, i);
    }

    public final BottomBar getBottomBar() {
        return this.bottomBar;
    }

    public final SkylightCapsule getSkylightCapsule() {
        return this.skylightCapsule;
    }

    public NearbyChannelGuideStruct() {
        this(null, null);
    }

    public NearbyChannelGuideStruct(Parcel parcel) {
        this(null, null);
        this.skylightCapsule = (SkylightCapsule) parcel.readParcelable(SkylightCapsule.class.getClassLoader());
        this.bottomBar = (BottomBar) parcel.readParcelable(BottomBar.class.getClassLoader());
    }

    public NearbyChannelGuideStruct(SkylightCapsule skylightCapsule, BottomBar bottomBar) {
        this.skylightCapsule = skylightCapsule;
        this.bottomBar = bottomBar;
    }
}
