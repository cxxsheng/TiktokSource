package com.ss.android.ugc.aweme.dsp.anchor;

import android.os.Parcel;
import android.os.Parcelable;
import com.ss.android.ugc.aweme.dsp.anchor.PublishPlaylistAnchorUserInfo;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes42.dex */
public final class PublishPlaylistAnchorUserInfo implements Parcelable {
    public static final Parcelable.Creator<PublishPlaylistAnchorUserInfo> CREATOR = new Parcelable.Creator<PublishPlaylistAnchorUserInfo>() { // from class: X.1AhD
        @Override // android.os.Parcelable.Creator
        public final PublishPlaylistAnchorUserInfo[] newArray(int i) {
            return new PublishPlaylistAnchorUserInfo[i];
        }

        @Override // android.os.Parcelable.Creator
        public final PublishPlaylistAnchorUserInfo createFromParcel(Parcel parcel) {
            boolean z;
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            boolean z2 = true;
            if (parcel.readInt() != 0) {
                z = true;
            } else {
                z = false;
            }
            if (parcel.readInt() == 0) {
                z2 = false;
            }
            return new PublishPlaylistAnchorUserInfo(z, z2);
        }
    };
    public final boolean a;
    public final boolean b;

    public final Object[] LIZ() {
        return new Object[]{Boolean.valueOf(this.a), Boolean.valueOf(this.b)};
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof PublishPlaylistAnchorUserInfo) {
            return CheckNpe.checkEqual(((PublishPlaylistAnchorUserInfo) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("PublishPlaylistAnchorUserInfo:%s,%s", LIZ());
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeInt(this.a ? 1 : 0);
        dest.writeInt(this.b ? 1 : 0);
    }

    public PublishPlaylistAnchorUserInfo() {
        this(false, false);
    }

    public PublishPlaylistAnchorUserInfo(boolean z, boolean z2) {
        this.a = z;
        this.b = z2;
    }
}
