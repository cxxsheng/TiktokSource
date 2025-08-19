package com.ss.android.ugc.aweme.services.composer.common;

import android.os.Parcel;
import android.os.Parcelable;
import com.ss.ugc.aweme.creation.publish.DualCamera;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public class DualCameraCompat extends DualCamera {
    public static final Parcelable.Creator<DualCameraCompat> CREATOR = new Creator();
    public Integer nowPostType;

    public static final class Creator implements Parcelable.Creator<DualCameraCompat> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final DualCameraCompat createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            parcel.readInt();
            return new DualCameraCompat();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final DualCameraCompat[] newArray(int i) {
            return new DualCameraCompat[i];
        }
    }

    @Override // com.ss.ugc.aweme.creation.publish.DualCamera, android.os.Parcelable
    public void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeInt(1);
    }

    public final Integer getNowPostType() {
        return this.nowPostType;
    }

    public DualCameraCompat() {
        super(false);
    }

    public final void setNowPostType(Integer num) {
        this.nowPostType = num;
    }
}
