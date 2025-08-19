package com.ss.android.ugc.aweme.services.composer.feature.publish.features;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.services.composer.feature.EnableMode;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public class FeaturePublishActionBar implements Parcelable, Serializable {
    public static final Parcelable.Creator<FeaturePublishActionBar> CREATOR = new Creator();

    @SerializedName("custom_editing_style")
    public String customEditingStyle;

    @SerializedName("enable")
    public EnableMode enable;

    public static final class Creator implements Parcelable.Creator<FeaturePublishActionBar> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final FeaturePublishActionBar createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new FeaturePublishActionBar(parcel.readInt() == 0 ? null : EnableMode.valueOf(parcel.readString()), parcel.readString());
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final FeaturePublishActionBar[] newArray(int i) {
            return new FeaturePublishActionBar[i];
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
        dest.writeString(this.customEditingStyle);
    }

    public final String getCustomEditingStyle() {
        return this.customEditingStyle;
    }

    public final EnableMode getEnable() {
        return this.enable;
    }

    public FeaturePublishActionBar() {
        this(null, null);
    }

    public final void setCustomEditingStyle(String str) {
        this.customEditingStyle = str;
    }

    public final void setEnable(EnableMode enableMode) {
        this.enable = enableMode;
    }

    public FeaturePublishActionBar(EnableMode enableMode, String str) {
        this.enable = enableMode;
        this.customEditingStyle = str;
    }
}
