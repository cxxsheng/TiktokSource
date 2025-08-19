package com.ss.android.ugc.aweme.im.sdk.module.session.rips.sessionheader.tips;

import X.C1856340yIX;
import android.os.Parcel;
import android.os.Parcelable;
import com.ss.android.ugc.aweme.im.sdk.module.session.rips.sessionheader.tips.DuoShanNoticePushBannerState;
import com.ss.android.ugc.aweme.rips.State;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public final class DuoShanNoticePushBannerState implements State, Parcelable {
    public static final C1856340yIX CREATOR = new Parcelable.Creator<DuoShanNoticePushBannerState>() { // from class: X.0yIX
        @Override // android.os.Parcelable.Creator
        public final DuoShanNoticePushBannerState[] newArray(int i) {
            return new DuoShanNoticePushBannerState[i];
        }

        @Override // android.os.Parcelable.Creator
        public final DuoShanNoticePushBannerState createFromParcel(Parcel parcel) {
            boolean z;
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            if (parcel.readByte() != 0) {
                z = true;
            } else {
                z = false;
            }
            return new DuoShanNoticePushBannerState(z);
        }
    };
    public final boolean a;

    public final Object[] LIZ() {
        return new Object[]{Boolean.valueOf(this.a)};
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof DuoShanNoticePushBannerState) {
            return CheckNpe.checkEqual(((DuoShanNoticePushBannerState) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("DuoShanNoticePushBannerState:%s", LIZ());
    }

    public DuoShanNoticePushBannerState() {
        this(false);
    }

    public DuoShanNoticePushBannerState(boolean z) {
        this.a = z;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeByte(this.a ? (byte) 1 : (byte) 0);
    }
}
