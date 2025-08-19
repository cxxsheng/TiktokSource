package com.ss.android.vesdk.settings;

import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.vesdk.settings.VEVideoHWEncodeSettings;

/* loaded from: classes30.dex */
public class VEVideoHWEncodeSettings implements Parcelable {
    public static final Parcelable.Creator<VEVideoHWEncodeSettings> CREATOR = new Parcelable.Creator<VEVideoHWEncodeSettings>() { // from class: X.0vh4
        @Override // android.os.Parcelable.Creator
        public final VEVideoHWEncodeSettings[] newArray(int i) {
            return new VEVideoHWEncodeSettings[i];
        }

        @Override // android.os.Parcelable.Creator
        public final VEVideoHWEncodeSettings createFromParcel(Parcel parcel) {
            return new VEVideoHWEncodeSettings(parcel);
        }
    };
    public double m2K_bitrate_ratio;
    public double m4K_bitrate_ratio;
    public long mBitrate;
    public int mCodecType;
    public double mFullHd_bitrate_ratio;
    public int mGop;
    public double mH_fps_bitrate_ratio;
    public double mHevc_bitrate_ratio;
    public double mHp_bitrate_ratio;
    public int mProfile;
    public double mSd_bitrate_ratio;
    public double transition_bitrate_ratio;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public VEVideoHWEncodeSettings() {
        this.mBitrate = 6000000L;
        this.mProfile = VEVideoEncodeProfile.ENCODE_PROFILE_UNKNOWN.ordinal();
        this.mHp_bitrate_ratio = 0.75d;
        this.mFullHd_bitrate_ratio = 1.0d;
        this.mSd_bitrate_ratio = 1.0d;
        this.mH_fps_bitrate_ratio = 1.0d;
        this.transition_bitrate_ratio = 1.0d;
        this.m2K_bitrate_ratio = 1.0d;
        this.m4K_bitrate_ratio = 1.0d;
        this.mHevc_bitrate_ratio = 1.0d;
        this.mGop = 35;
        this.mCodecType = 0;
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("VEVideoHWEncodeSettings{mBitrate=");
        sb.append(this.mBitrate);
        sb.append(", mProfile=");
        sb.append(this.mProfile);
        sb.append(", mHp_bitrate_ratio=");
        sb.append(this.mHp_bitrate_ratio);
        sb.append(", mFullHd_bitrate_ratio=");
        sb.append(this.mFullHd_bitrate_ratio);
        sb.append(", mSd_bitrate_ratio=");
        sb.append(this.mSd_bitrate_ratio);
        sb.append(", mH_fps_bitrate_ratio=");
        sb.append(this.mH_fps_bitrate_ratio);
        sb.append(", transition_bitrate_ratio=");
        sb.append(this.transition_bitrate_ratio);
        sb.append(", m2KbitrateRatio=");
        sb.append(this.m2K_bitrate_ratio);
        sb.append(", m4KbiterateRatio=");
        sb.append(this.m4K_bitrate_ratio);
        sb.append(", mHevc_bitrate_ratio=");
        sb.append(this.mHevc_bitrate_ratio);
        sb.append(", mGop=");
        sb.append(this.mGop);
        sb.append(", mCodecType=");
        sb.append(this.mCodecType);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public VEVideoHWEncodeSettings(Parcel parcel) {
        this.mBitrate = 6000000L;
        this.mProfile = VEVideoEncodeProfile.ENCODE_PROFILE_UNKNOWN.ordinal();
        this.mHp_bitrate_ratio = 0.75d;
        this.mFullHd_bitrate_ratio = 1.0d;
        this.mSd_bitrate_ratio = 1.0d;
        this.mH_fps_bitrate_ratio = 1.0d;
        this.transition_bitrate_ratio = 1.0d;
        this.m2K_bitrate_ratio = 1.0d;
        this.m4K_bitrate_ratio = 1.0d;
        this.mHevc_bitrate_ratio = 1.0d;
        this.mGop = 35;
        this.mCodecType = 0;
        this.mBitrate = parcel.readLong();
        this.mProfile = parcel.readInt();
        this.mHp_bitrate_ratio = parcel.readDouble();
        this.mFullHd_bitrate_ratio = parcel.readDouble();
        this.mSd_bitrate_ratio = parcel.readDouble();
        this.mH_fps_bitrate_ratio = parcel.readDouble();
        this.mHevc_bitrate_ratio = parcel.readDouble();
        this.mGop = parcel.readInt();
        this.transition_bitrate_ratio = parcel.readDouble();
        this.m2K_bitrate_ratio = parcel.readDouble();
        this.m4K_bitrate_ratio = parcel.readDouble();
        this.mCodecType = parcel.readInt();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeLong(this.mBitrate);
        parcel.writeInt(this.mProfile);
        parcel.writeDouble(this.mHp_bitrate_ratio);
        parcel.writeDouble(this.mFullHd_bitrate_ratio);
        parcel.writeDouble(this.mSd_bitrate_ratio);
        parcel.writeDouble(this.mH_fps_bitrate_ratio);
        parcel.writeDouble(this.mHevc_bitrate_ratio);
        parcel.writeInt(this.mGop);
        parcel.writeDouble(this.transition_bitrate_ratio);
        parcel.writeDouble(this.m2K_bitrate_ratio);
        parcel.writeDouble(this.m4K_bitrate_ratio);
        parcel.writeInt(this.mCodecType);
    }
}
