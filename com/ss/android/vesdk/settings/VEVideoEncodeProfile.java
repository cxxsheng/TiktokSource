package com.ss.android.vesdk.settings;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import com.ss.android.vesdk.settings.VEVideoEncodeProfile;

/* loaded from: classes49.dex */
public enum VEVideoEncodeProfile implements Parcelable {
    ENCODE_PROFILE_UNKNOWN,
    ENCODE_PROFILE_BASELINE,
    ENCODE_PROFILE_MAIN,
    ENCODE_PROFILE_HIGH;

    public static final Parcelable.Creator<VEVideoEncodeProfile> CREATOR = new Parcelable.Creator<VEVideoEncodeProfile>() { // from class: X.1IAe
        @Override // android.os.Parcelable.Creator
        public final VEVideoEncodeProfile[] newArray(int i) {
            return new VEVideoEncodeProfile[i];
        }

        @Override // android.os.Parcelable.Creator
        public final VEVideoEncodeProfile createFromParcel(Parcel parcel) {
            return VEVideoEncodeProfile.values()[parcel.readInt()];
        }
    };

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public static VEVideoEncodeProfile valueOfString(String str) {
        VEVideoEncodeProfile vEVideoEncodeProfile = ENCODE_PROFILE_UNKNOWN;
        if (!TextUtils.isEmpty(str)) {
            if ("baseline".equals(str)) {
                return ENCODE_PROFILE_BASELINE;
            }
            if ("main".equals(str)) {
                return ENCODE_PROFILE_MAIN;
            }
            if (!"high".equals(str)) {
                return vEVideoEncodeProfile;
            }
            return ENCODE_PROFILE_HIGH;
        }
        return vEVideoEncodeProfile;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(ordinal());
    }
}
