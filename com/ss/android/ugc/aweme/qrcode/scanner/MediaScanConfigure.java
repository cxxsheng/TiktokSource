package com.ss.android.ugc.aweme.qrcode.scanner;

import android.os.Parcel;
import android.os.Parcelable;
import com.ss.android.ugc.aweme.qrcode.scanner.MediaScanConfigure;
import com.ss.android.ugc.aweme.qrcode.scanner.VideoScanStrategy;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes40.dex */
public final class MediaScanConfigure implements Parcelable {
    public static final Parcelable.Creator<MediaScanConfigure> CREATOR = new Parcelable.Creator<MediaScanConfigure>() { // from class: X.18JG
        @Override // android.os.Parcelable.Creator
        public final MediaScanConfigure[] newArray(int i) {
            return new MediaScanConfigure[i];
        }

        @Override // android.os.Parcelable.Creator
        public final MediaScanConfigure createFromParcel(Parcel parcel) {
            boolean z;
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            int i = parcel.readInt();
            VideoScanStrategy videoScanStrategyValueOf = VideoScanStrategy.valueOf(parcel.readString());
            int i2 = parcel.readInt();
            int i3 = parcel.readInt();
            int i4 = parcel.readInt();
            if (parcel.readInt() != 0) {
                z = true;
            } else {
                z = false;
            }
            return new MediaScanConfigure(i, videoScanStrategyValueOf, i2, i3, i4, z);
        }
    };
    public final int a;
    public final VideoScanStrategy b;
    public final int c;
    public final int d;
    public final int e;
    public final boolean f;

    public MediaScanConfigure() {
        this(0);
    }

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.a), this.b, Integer.valueOf(this.c), Integer.valueOf(this.d), Integer.valueOf(this.e), Boolean.valueOf(this.f)};
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof MediaScanConfigure) {
            return CheckNpe.checkEqual(((MediaScanConfigure) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("MediaScanConfigure:%s,%s,%s,%s,%s,%s", LIZ());
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeInt(this.a);
        dest.writeString(this.b.name());
        dest.writeInt(this.c);
        dest.writeInt(this.d);
        dest.writeInt(this.e);
        dest.writeInt(this.f ? 1 : 0);
    }

    public /* synthetic */ MediaScanConfigure(int i) {
        this(CameraPositionSearchWaitTime.DEFAULT, VideoScanStrategy.BothCodeScan, 5000, 0, 3000, true);
    }

    public MediaScanConfigure(int i, VideoScanStrategy scanStrategy, int i2, int i3, int i4, boolean z) {
        Intrinsics.checkNotNullParameter(scanStrategy, "scanStrategy");
        this.a = i;
        this.b = scanStrategy;
        this.c = i2;
        this.d = i3;
        this.e = i4;
        this.f = z;
    }
}
