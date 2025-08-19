package com.ss.android.ugc.aweme.closefriends.api.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.closefriends.api.model.FakeDualCameraConfig;
import com.ss.android.ugc.aweme.closefriends.api.model.SizeParams;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes30.dex */
public final class FakeDualCameraConfig implements Parcelable {
    public static final Parcelable.Creator<FakeDualCameraConfig> CREATOR = new Parcelable.Creator<FakeDualCameraConfig>() { // from class: X.0w4h
        @Override // android.os.Parcelable.Creator
        public final FakeDualCameraConfig[] newArray(int i) {
            return new FakeDualCameraConfig[i];
        }

        @Override // android.os.Parcelable.Creator
        public final FakeDualCameraConfig createFromParcel(Parcel parcel) {
            SizeParams sizeParamsCreateFromParcel;
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            if (parcel.readInt() == 0) {
                sizeParamsCreateFromParcel = null;
            } else {
                sizeParamsCreateFromParcel = SizeParams.CREATOR.createFromParcel(parcel);
            }
            return new FakeDualCameraConfig(sizeParamsCreateFromParcel, parcel.readInt(), parcel.readInt(), parcel.readInt(), parcel.readInt());
        }
    };

    @SerializedName("camera_resolution_size")
    public final SizeParams a;

    @SerializedName("camera_render_width")
    public final int b;

    @SerializedName("camera_shot_screen_width")
    public final int c;

    @SerializedName("camera_take_photo_width")
    public final int d;

    @SerializedName("camera_take_photo_max_width")
    public final int e;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof FakeDualCameraConfig)) {
            return false;
        }
        FakeDualCameraConfig fakeDualCameraConfig = (FakeDualCameraConfig) obj;
        return Intrinsics.areEqual(this.a, fakeDualCameraConfig.a) && this.b == fakeDualCameraConfig.b && this.c == fakeDualCameraConfig.c && this.d == fakeDualCameraConfig.d && this.e == fakeDualCameraConfig.e;
    }

    public final int hashCode() {
        SizeParams sizeParams = this.a;
        return ((((((((sizeParams == null ? 0 : sizeParams.hashCode()) * 31) + this.b) * 31) + this.c) * 31) + this.d) * 31) + this.e;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FakeDualCameraConfig(cameraResolutionSize=");
        sb.append(this.a);
        sb.append(", cameraRenderWidth=");
        sb.append(this.b);
        sb.append(", cameraShotScreenWidth=");
        sb.append(this.c);
        sb.append(", cameraTakePhotoWidth=");
        sb.append(this.d);
        sb.append(", cameraTakePhotoMaxWidth=");
        sb.append(this.e);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        SizeParams sizeParams = this.a;
        if (sizeParams == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            sizeParams.writeToParcel(dest, i);
        }
        dest.writeInt(this.b);
        dest.writeInt(this.c);
        dest.writeInt(this.d);
        dest.writeInt(this.e);
    }

    public final int LIZ() {
        return this.b;
    }

    public final SizeParams LIZIZ() {
        return this.a;
    }

    public final int LIZJ() {
        return this.c;
    }

    public final int LIZLLL() {
        return this.d;
    }

    public FakeDualCameraConfig() {
        this(FakeDualCameraConfigKt.LIZ(), 1080, 1080, 1500, 2560);
    }

    public FakeDualCameraConfig(SizeParams sizeParams, int i, int i2, int i3, int i4) {
        this.a = sizeParams;
        this.b = i;
        this.c = i2;
        this.d = i3;
        this.e = i4;
    }
}
