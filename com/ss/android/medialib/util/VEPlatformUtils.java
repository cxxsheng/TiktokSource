package com.ss.android.medialib.util;

import android.os.Build;
import android.os.Parcel;
import android.os.Parcelable;
import com.ss.android.medialib.util.VEPlatformUtils;

/* loaded from: classes30.dex */
public final class VEPlatformUtils {
    public static VEPlatform LIZ() {
        VEPlatform vEPlatform = VEPlatform.PLATFORM_UNKNOWN;
        String str = Build.HARDWARE;
        if (str.matches("qcom")) {
            return VEPlatform.PLATFORM_QCOM;
        }
        if (str.matches("mt[0-9]*")) {
            return VEPlatform.PLATFORM_MTK;
        }
        if (!str.matches("kirin[0-9]*")) {
            return vEPlatform;
        }
        return VEPlatform.PLATFORM_HISI;
    }

    public enum VEPlatform implements Parcelable {
        PLATFORM_UNKNOWN,
        PLATFORM_QCOM,
        PLATFORM_MTK,
        PLATFORM_HISI,
        PLATFORM_EXYNOS;

        public static final Parcelable.Creator<VEPlatform> CREATOR = new Parcelable.Creator<VEPlatform>() { // from class: X.0vy2
            @Override // android.os.Parcelable.Creator
            public final VEPlatformUtils.VEPlatform[] newArray(int i) {
                return new VEPlatformUtils.VEPlatform[i];
            }

            @Override // android.os.Parcelable.Creator
            public final VEPlatformUtils.VEPlatform createFromParcel(Parcel parcel) {
                return VEPlatformUtils.VEPlatform.values()[parcel.readInt()];
            }
        };

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            parcel.writeInt(ordinal());
        }
    }
}
