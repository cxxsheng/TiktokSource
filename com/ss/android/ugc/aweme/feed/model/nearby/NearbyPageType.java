package com.ss.android.ugc.aweme.feed.model.nearby;

import android.os.Parcel;
import android.os.Parcelable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public enum NearbyPageType implements Parcelable {
    TAB_NEARBY(0, "homepage_fresh", null),
    PAGE_GROUP_BUY(2, "life_dual_idpt", "dual_idpt"),
    TAB_GROUP_BUY(1, "homepage_life", "life");

    public static final CREATOR CREATOR = new Parcelable.Creator<NearbyPageType>() { // from class: com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType.CREATOR
        @Override // android.os.Parcelable.Creator
        public final NearbyPageType[] newArray(int i) {
            return new NearbyPageType[i];
        }

        @Override // android.os.Parcelable.Creator
        public final NearbyPageType createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return NearbyPageType.values()[parcel.readInt()];
        }
    };
    public final String enterFrom;
    public final String freshType;
    public final int serverCode;

    /* loaded from: classes50.dex */
    public static final class ServerCodeConst {
        public static final Companion Companion = new Companion();

        public static final class Companion {
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public final String getEnterFrom() {
        return this.enterFrom;
    }

    public final String getFreshType() {
        return this.freshType;
    }

    public final int getServerCode() {
        return this.serverCode;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        Intrinsics.checkNotNullParameter(parcel, "parcel");
        parcel.writeInt(ordinal());
    }

    NearbyPageType(int i, String str, String str2) {
        this.serverCode = i;
        this.enterFrom = str;
        this.freshType = str2;
    }
}
