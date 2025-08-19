package com.bytedance.locallife.aweme.groupon.container.impl.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.locallife.aweme.groupon.container.impl.model.LaunchParams;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public final class LaunchParams implements Parcelable {
    public static final Parcelable.Creator<LaunchParams> CREATOR = new Parcelable.Creator<LaunchParams>() { // from class: X.0bsS
        @Override // android.os.Parcelable.Creator
        public final LaunchParams[] newArray(int i) {
            return new LaunchParams[i];
        }

        @Override // android.os.Parcelable.Creator
        public final LaunchParams createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new LaunchParams((NearbyPageType) parcel.readParcelable(LaunchParams.class.getClassLoader()));
        }
    };
    public final NearbyPageType a;

    public LaunchParams() {
        this(0);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeParcelable(this.a, i);
    }

    public final int hashCode() {
        return Objects.hash(this.a);
    }

    public final String toString() {
        return CheckNpe.toStringFormat("LaunchParams:%s", this.a);
    }

    public /* synthetic */ LaunchParams(int i) {
        this(NearbyPageType.TAB_NEARBY);
    }

    public LaunchParams(NearbyPageType pageStyle) {
        Intrinsics.checkNotNullParameter(pageStyle, "pageStyle");
        this.a = pageStyle;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LaunchParams)) {
            return false;
        }
        return CheckNpe.checkEqual(new Object[]{((LaunchParams) obj).a}, new Object[]{this.a});
    }
}
