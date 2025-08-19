package com.ss.android.ugc.aweme.services.composer.feature.camera.features;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.services.composer.feature.EnableMode;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public class FeatureCameraSettings implements Parcelable, Serializable {
    public static final Parcelable.Creator<FeatureCameraSettings> CREATOR = new Creator();

    @SerializedName("enable")
    public EnableMode enable;

    @SerializedName("tabs")
    public FeatureCameraSettingsTabs tabs;

    public static final class Creator implements Parcelable.Creator<FeatureCameraSettings> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final FeatureCameraSettings createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new FeatureCameraSettings(parcel.readInt() == 0 ? null : EnableMode.valueOf(parcel.readString()), (FeatureCameraSettingsTabs) parcel.readParcelable(FeatureCameraSettings.class.getClassLoader()));
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final FeatureCameraSettings[] newArray(int i) {
            return new FeatureCameraSettings[i];
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        EnableMode enableMode = this.enable;
        if (enableMode == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeString(enableMode.name());
        }
        dest.writeParcelable(this.tabs, i);
    }

    public final EnableMode getEnable() {
        return this.enable;
    }

    public final FeatureCameraSettingsTabs getTabs() {
        return this.tabs;
    }

    public FeatureCameraSettings() {
        this(null, null);
    }

    public final void setEnable(EnableMode enableMode) {
        this.enable = enableMode;
    }

    public final void setTabs(FeatureCameraSettingsTabs featureCameraSettingsTabs) {
        this.tabs = featureCameraSettingsTabs;
    }

    public FeatureCameraSettings(EnableMode enableMode, FeatureCameraSettingsTabs featureCameraSettingsTabs) {
        this.enable = enableMode;
        this.tabs = featureCameraSettingsTabs;
    }
}
