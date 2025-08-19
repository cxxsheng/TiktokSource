package com.ss.android.ugc.aweme.longervideo.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.ss.android.ugc.aweme.longervideo.model.LandscapeEnterPlayerParams;
import com.ss.android.ugc.aweme.utils.StatusBarUtil;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes30.dex */
public final class LandscapeEnterPlayerParams implements Parcelable {
    public static final Parcelable.Creator<LandscapeEnterPlayerParams> CREATOR = new Parcelable.Creator<LandscapeEnterPlayerParams>() { // from class: X.0vnm
        @Override // android.os.Parcelable.Creator
        public final LandscapeEnterPlayerParams[] newArray(int i) {
            return new LandscapeEnterPlayerParams[i];
        }

        @Override // android.os.Parcelable.Creator
        public final LandscapeEnterPlayerParams createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new LandscapeEnterPlayerParams(parcel.readInt(), parcel.readInt(), parcel.createIntArray(), parcel.readInt());
        }
    };
    public final int a;
    public final int b;
    public final int[] c;
    public final int d;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeInt(this.a);
        dest.writeInt(this.b);
        dest.writeIntArray(this.c);
        dest.writeInt(this.d);
    }

    public LandscapeEnterPlayerParams() {
        this(0, 0, new int[2], StatusBarUtil.getStatusBarHeight());
    }

    public LandscapeEnterPlayerParams(int i, int i2, int[] location, int i3) {
        Intrinsics.checkNotNullParameter(location, "location");
        this.a = i;
        this.b = i2;
        this.c = location;
        this.d = i3;
    }
}
