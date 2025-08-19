package com.ss.android.ugc.aweme.videoquality.watch;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.videoquality.watch.VideoQualityCanvasABTestParams;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public final class VideoQualityCanvasABTestParams implements Parcelable, Serializable {
    public static final Parcelable.Creator<VideoQualityCanvasABTestParams> CREATOR = new Parcelable.Creator<VideoQualityCanvasABTestParams>() { // from class: X.0zy3
        @Override // android.os.Parcelable.Creator
        public final VideoQualityCanvasABTestParams[] newArray(int i) {
            return new VideoQualityCanvasABTestParams[i];
        }

        @Override // android.os.Parcelable.Creator
        public final VideoQualityCanvasABTestParams createFromParcel(Parcel parcel) {
            boolean z;
            boolean z2;
            boolean z3;
            boolean z4;
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            if (parcel.readInt() != 0) {
                z = true;
            } else {
                z = false;
            }
            if (parcel.readInt() != 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            String string = parcel.readString();
            if (parcel.readInt() != 0) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (parcel.readInt() != 0) {
                z4 = true;
            } else {
                z4 = false;
            }
            return new VideoQualityCanvasABTestParams(z, z2, string, z3, z4);
        }
    };

    @SerializedName("abtest_enable_1080p")
    public boolean abtestEnable1080p;

    @SerializedName("abtest_enable_canvas_adapt")
    public boolean abtestEnableCanvasAdapt;

    @SerializedName("abtest_enable_dynamic_res")
    public boolean abtestEnableDynamicRes;

    @SerializedName("abtest_enable_opti_shoot_hd")
    public boolean abtestEnableOptiShootHD;

    @SerializedName("abtest_opti_shoot_max_resolution")
    public String abtestOptiShootMaxResolution;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeInt(this.abtestEnable1080p ? 1 : 0);
        dest.writeInt(this.abtestEnableOptiShootHD ? 1 : 0);
        dest.writeString(this.abtestOptiShootMaxResolution);
        dest.writeInt(this.abtestEnableCanvasAdapt ? 1 : 0);
        dest.writeInt(this.abtestEnableDynamicRes ? 1 : 0);
    }

    public final boolean getAbtestEnable1080p() {
        return this.abtestEnable1080p;
    }

    public final boolean getAbtestEnableCanvasAdapt() {
        return this.abtestEnableCanvasAdapt;
    }

    public final boolean getAbtestEnableDynamicRes() {
        return this.abtestEnableDynamicRes;
    }

    public final boolean getAbtestEnableOptiShootHD() {
        return this.abtestEnableOptiShootHD;
    }

    public final String getAbtestOptiShootMaxResolution() {
        return this.abtestOptiShootMaxResolution;
    }

    public VideoQualityCanvasABTestParams() {
        this(false, false, null, false, false);
    }

    public final void setAbtestEnable1080p(boolean z) {
        this.abtestEnable1080p = z;
    }

    public final void setAbtestEnableCanvasAdapt(boolean z) {
        this.abtestEnableCanvasAdapt = z;
    }

    public final void setAbtestEnableDynamicRes(boolean z) {
        this.abtestEnableDynamicRes = z;
    }

    public final void setAbtestEnableOptiShootHD(boolean z) {
        this.abtestEnableOptiShootHD = z;
    }

    public final void setAbtestOptiShootMaxResolution(String str) {
        this.abtestOptiShootMaxResolution = str;
    }

    public VideoQualityCanvasABTestParams(boolean z, boolean z2, String str, boolean z3, boolean z4) {
        this.abtestEnable1080p = z;
        this.abtestEnableOptiShootHD = z2;
        this.abtestOptiShootMaxResolution = str;
        this.abtestEnableCanvasAdapt = z3;
        this.abtestEnableDynamicRes = z4;
    }
}
