package com.ss.android.ugc.aweme.videoquality.watch;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.videoquality.watch.VideoQualityPublishABTestParams;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes19.dex */
public final class VideoQualityPublishABTestParams implements Parcelable, Serializable {
    public static final Parcelable.Creator<VideoQualityPublishABTestParams> CREATOR = new Parcelable.Creator<VideoQualityPublishABTestParams>() { // from class: X.0eXo
        @Override // android.os.Parcelable.Creator
        public final VideoQualityPublishABTestParams[] newArray(int i) {
            return new VideoQualityPublishABTestParams[i];
        }

        @Override // android.os.Parcelable.Creator
        public final VideoQualityPublishABTestParams createFromParcel(Parcel parcel) {
            boolean z;
            boolean z2;
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            String string = parcel.readString();
            String string2 = parcel.readString();
            if (parcel.readInt() != 0) {
                z = true;
            } else {
                z = false;
            }
            String string3 = parcel.readString();
            int i = parcel.readInt();
            if (parcel.readInt() != 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            return new VideoQualityPublishABTestParams(string, string2, z, string3, i, z2, parcel.readFloat(), parcel.readString(), parcel.readString());
        }
    };

    @SerializedName("abtest_enable_hd")
    public boolean abtestEnableHD;

    @SerializedName("abtest_enable_set_fps")
    public boolean abtestEnableSetFps;

    @SerializedName("abtest_fps")
    public int abtestFps;

    @SerializedName("abtest_hd_output_resolution")
    public String abtestHDOutputResolution;

    @SerializedName("abtest_hd_synthesis_setting")
    public String abtestHDSynthesisSetting;

    @SerializedName("abtest_hw_bitrate")
    public float abtestHWBitrate;

    @SerializedName("abtest_output_resolution")
    public String abtestOutputResolution;

    @SerializedName("abtest_synthesis_setting")
    public String abtestSynthesisSetting;

    @SerializedName("abtest_watermark_resolution")
    public String abtestWatermarkResolutionSetting;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.abtestOutputResolution);
        dest.writeString(this.abtestHDOutputResolution);
        dest.writeInt(this.abtestEnableHD ? 1 : 0);
        dest.writeString(this.abtestWatermarkResolutionSetting);
        dest.writeInt(this.abtestFps);
        dest.writeInt(this.abtestEnableSetFps ? 1 : 0);
        dest.writeFloat(this.abtestHWBitrate);
        dest.writeString(this.abtestSynthesisSetting);
        dest.writeString(this.abtestHDSynthesisSetting);
    }

    public final boolean getAbtestEnableHD() {
        return this.abtestEnableHD;
    }

    public final boolean getAbtestEnableSetFps() {
        return this.abtestEnableSetFps;
    }

    public final int getAbtestFps() {
        return this.abtestFps;
    }

    public final String getAbtestHDOutputResolution() {
        return this.abtestHDOutputResolution;
    }

    public final String getAbtestHDSynthesisSetting() {
        return this.abtestHDSynthesisSetting;
    }

    public final float getAbtestHWBitrate() {
        return this.abtestHWBitrate;
    }

    public final String getAbtestOutputResolution() {
        return this.abtestOutputResolution;
    }

    public final String getAbtestSynthesisSetting() {
        return this.abtestSynthesisSetting;
    }

    public final String getAbtestWatermarkResolutionSetting() {
        return this.abtestWatermarkResolutionSetting;
    }

    public VideoQualityPublishABTestParams() {
        this(null, null, false, null, -1, false, -1.0f, null, null);
    }

    public final void setAbtestEnableHD(boolean z) {
        this.abtestEnableHD = z;
    }

    public final void setAbtestEnableSetFps(boolean z) {
        this.abtestEnableSetFps = z;
    }

    public final void setAbtestFps(int i) {
        this.abtestFps = i;
    }

    public final void setAbtestHDOutputResolution(String str) {
        this.abtestHDOutputResolution = str;
    }

    public final void setAbtestHDSynthesisSetting(String str) {
        this.abtestHDSynthesisSetting = str;
    }

    public final void setAbtestHWBitrate(float f) {
        this.abtestHWBitrate = f;
    }

    public final void setAbtestOutputResolution(String str) {
        this.abtestOutputResolution = str;
    }

    public final void setAbtestSynthesisSetting(String str) {
        this.abtestSynthesisSetting = str;
    }

    public final void setAbtestWatermarkResolutionSetting(String str) {
        this.abtestWatermarkResolutionSetting = str;
    }

    public VideoQualityPublishABTestParams(String str, String str2, boolean z, String str3, int i, boolean z2, float f, String str4, String str5) {
        this.abtestOutputResolution = str;
        this.abtestHDOutputResolution = str2;
        this.abtestEnableHD = z;
        this.abtestWatermarkResolutionSetting = str3;
        this.abtestFps = i;
        this.abtestEnableSetFps = z2;
        this.abtestHWBitrate = f;
        this.abtestSynthesisSetting = str4;
        this.abtestHDSynthesisSetting = str5;
    }
}
